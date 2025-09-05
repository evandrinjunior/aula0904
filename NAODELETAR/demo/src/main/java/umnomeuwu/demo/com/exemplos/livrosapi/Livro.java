package umnomeuwu.demo.com.exemplos.livrosapi;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Indica que é uma tabela do banco de dados
public class Livro {
    @Id // Indica que é a chave principal
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String autor;

    // Crie os métodos Getters e Setters para cada campo.
    // O VS Code tem atalhos para isso! Clique com o direito dentro da classe >
    // Source Action > Generate Getters and Setters
}