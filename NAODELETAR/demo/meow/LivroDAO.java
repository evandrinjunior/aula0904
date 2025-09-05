import java.sql.*;
import java.util.List;

String url = "jdbc:mysql://localhost:3306/umnome";
String user = "root";
String password = "minhasenha123";
try (Connection connection = DriverManager.getConnection(url, user, password)) {
    // seu código aqui

public class LivroDAO {
    private Connection connection;

    public LivroDAO(Connection connection) {
        this.connection = connection;
    }

    public void cadastrarLivroComCategorias(String titulo, String autor, List<Integer> categoriasIds)
            throws SQLException {
        // Inserir livro
        String sqlLivro = "INSERT INTO livros (titulo, autor) VALUES (?, ?)";
        PreparedStatement psLivro = null;
        ResultSet rs = null;

        try {
            connection.setAutoCommit(false); // iniciar transação

            psLivro = connection.prepareStatement(sqlLivro, Statement.RETURN_GENERATED_KEYS);
            psLivro.setString(1, titulo);
            psLivro.setString(2, autor);
            psLivro.executeUpdate();

            rs = psLivro.getGeneratedKeys();
            int livroId = -1;
            if (rs.next()) {
                livroId = rs.getInt(1);
            } else {
                throw new SQLException("Falha ao obter ID do livro inserido.");
            }

            // Inserir relacionamentos livro-categoria
            String sqlLivroCategoria = "INSERT INTO livro_categoria (livro_id, categoria_id) VALUES (?, ?)";
            PreparedStatement psLivroCategoria = connection.prepareStatement(sqlLivroCategoria);

            for (Integer categoriaId : categoriasIds) {
                psLivroCategoria.setInt(1, livroId);
                psLivroCategoria.setInt(2, categoriaId);
                psLivroCategoria.addBatch();
            }

            psLivroCategoria.executeBatch();

            connection.commit(); // confirmar transação
            System.out.println("Livro cadastrado com sucesso!");

        } catch (SQLException e) {
            connection.rollback(); // desfazer transação em caso de erro
            throw e;
        } finally {
            if (rs != null)
                rs.close();
            if (psLivro != null)
                psLivro.close();
            connection.setAutoCommit(true);
        }
    }
}
}