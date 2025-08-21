package org.kleberson.bibliotecav2.controller;

import org.kleberson.bibliotecav2.model.Emprestimo;
import org.kleberson.bibliotecav2.model.Livro;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Controller {
    private static double valorMulta = 2.0;
    private static SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");


    public static void listarLivros(ArrayList<Livro> livros) {
        System.out.println("Lista de livros disponíveis:\n");
        for (int i = 0; i < livros.size(); i++) {
            System.out.println(i + " - " + livros.get(i).getTitulo() + " | Autor: " + livros.get(i).getAutor() );
        }
        System.out.println();
    }


    public static void listarEmprestimos( ArrayList<Livro> livros, ArrayList<Emprestimo> emprestimos) {
        System.out.println("Empréstimos realizados: \n");
        for (Emprestimo e : emprestimos) {
            System.out.println(e.getTipoPessoa() + ": " + e.getNome() + " | Livro: " + livros.get(e.getIndiceLivro()).getTitulo());
        }
    }
}
