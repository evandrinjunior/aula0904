package umnomeuwu.demo.com.exemplos.livrosapi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Indica que é um controlador de API
@RequestMapping("/livros") // O endereço que a API vai responder
public class LivroController {

    @PostMapping("/livros")
    public ResponseEntity<String> cadastrarLivro(@RequestBody Livro livro) {
        // salvar livro no banco
        return ResponseEntity.ok("Livro cadastrado: " + livro.getTitulo());

    @Autowired // Pede ao Spring para cuidar do "garçom"
    private LivroRepository livroRepository;

    @GetMapping // Responde a pedidos que querem pegar dados
    public List<Livro> getAllLivros() {
        return livroRepository.findAll(); // Pede ao garçom para buscar todos os livros
    }

    @PostMapping // Responde a pedidos para adicionar dados
    public Livro createLivro(@RequestBody Livro livro) {
        return livroRepository.save(livro); // Pede ao garçom para salvar um novo livro
    }
}
