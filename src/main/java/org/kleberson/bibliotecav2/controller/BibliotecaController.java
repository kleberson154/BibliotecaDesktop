package org.kleberson.bibliotecav2.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import org.kleberson.bibliotecav2.model.Emprestimo;
import org.kleberson.bibliotecav2.model.Livro;


import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BibliotecaController {
    @FXML
    private ListView<Livro> livrosListView;
    private ArrayList<Livro> livros = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();
    public static double valorMulta = 2.0;
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }

    public void carregarLivros(List<Livro> livros) {
        livrosListView.getItems().addAll(livros);
        livrosListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Livro livro, boolean empty) {
                super.updateItem(livro, empty);
                if (empty || livro == null) {
                    setText(null);
                } else {
                    setText("Título: " + livro.getTitulo() +
                            ", Autor: " + livro.getAutor() +
                            ", ISBN: " + livro.getIsbn() +
                            ", Edição: " + livro.getEdicao());
                }
            }
        });
    }

    public void listarLivros() {
        livrosListView.getItems().clear();
        carregarLivros(livros);
    }

    // --------- INICIO - cadastro de livros ------------
    public TextField tituloField;
    public TextField autorField;
    public TextField isbnField;
    public TextField edicaoField;
    public Label resultadoCadastro;

    public void onCadastrarLivro(ActionEvent actionEvent) {
        cadastrarLivro(livros);
        listarLivros();
    }

    public boolean verificarIbsn(ArrayList<Livro> livros) {
        String isbn = isbnField.getText().trim();
        if (!isbn.matches("\\d{3}-\\d-\\d{2}-\\d{6}-\\d")) {
            resultadoCadastro.setText("ISBN com padrao inválido!");
            return false;
        }

        for (Livro livro : livros) {
            if (livro.getIsbn().equals(isbn)) {
                resultadoCadastro.setText("ISBN já cadastrado: " + isbn);
                return false ;
            }
        }
        System.out.println("ISBN disponível: " + isbn);
        return true;
    }

    public void cadastrarLivro(ArrayList<Livro> livros) {
        String titulo = tituloField.getText().trim();
        String autor = autorField.getText().trim();
        String isbn = isbnField.getText().trim();
        String edicao = edicaoField.getText().trim();
        if(verificarIbsn(livros)){
            livros.add(new Livro(titulo, autor, isbn, edicao));
            resultadoCadastro.setText("Livro cadastrado com sucesso!");
        }
    }
    // --------- FIM - cadastro de livros ------------

    // --------- INICIO - emprestimo de livros ------------
    public TextField indiceField;
    public TextField usuarioField;
    public TextField tipoUsuarioField;
    public Label resultadoEmprestimo;

    public void onEmprestarLivro(ActionEvent actionEvent) {
        emprestarLivro(livros, emprestimos);
    }

    public void onListarLivros(ActionEvent actionEvent) {
        listarLivros();
    }

    public void emprestarLivro(ArrayList<Livro> livros, ArrayList<Emprestimo> emprestimos) {
        int indiceLivro = Integer.parseInt(indiceField.getText().trim());
        String nome = usuarioField.getText().trim();
        String tipoPessoa = tipoUsuarioField.getText().trim().toUpperCase();

        if (indiceLivro < 0 || indiceLivro >= livros.size()) {
            resultadoEmprestimo.setText("Índice de livro inválido!");
            return;
        }

        if (nome.isEmpty()) {
            resultadoEmprestimo.setText("Nome do usuario inválido!");
            return;
        }

        if (!tipoPessoa.isEmpty() && !tipoPessoa.equalsIgnoreCase("ALUNO") && !tipoPessoa.equalsIgnoreCase("PROFESSOR")) {
            resultadoEmprestimo.setText("Tipo de pessoa inválido! Deve ser 'Aluno' ou 'Professor'.");
            return;
        }

        for (Emprestimo e : emprestimos) {
            if (e.getIndiceLivro() == indiceLivro) {
                resultadoEmprestimo.setText("Livro já emprestado: " + livros.get(indiceLivro).getTitulo());
                return;
            }
        }

        Date dataAtual = new Date();
        livros.get(indiceLivro).setQuantidadeEmprestimos(livros.get(indiceLivro).getQuantidadeEmprestimos() + 1);
        emprestimos.add(new Emprestimo(indiceLivro, nome, tipoPessoa, dateFormat.format(dataAtual)));
        resultadoEmprestimo.setText("Livro emprestado com sucesso!");
    }
    // --------- FIM - emprestimo de livros ------------

    // --------- INICIO - emprestimo de livros ------------
    public TextField indiceDevolucaoField;
    public TextField usuarioDevolucaoField;
    public Label resultadoDevolucao;

    public void onDevolverLivro(ActionEvent actionEvent) {
        devolverLivro(livros, emprestimos);
    }

    public void devolverLivro(ArrayList<Livro> livros, ArrayList<Emprestimo> emprestimos){
        int indiceLivro = Integer.parseInt(indiceDevolucaoField.getText().trim());
        String nome = usuarioDevolucaoField.getText().trim();

        if (indiceLivro < 0 || indiceLivro >= livros.size()) {
            resultadoDevolucao.setText("Índice de livro inválido!");
            return;
        }
        if (nome.isEmpty()) {
            resultadoDevolucao.setText("Nome do usuario inválido!");
            return;
        }

        Emprestimo emprestimoEncontrado = null;
        for (Emprestimo e : emprestimos) {
            if (e.getIndiceLivro() == indiceLivro && e.getNome().equalsIgnoreCase(nome)) {
                emprestimoEncontrado = e;
                break;
            }
        }

        if (emprestimoEncontrado == null) {
            resultadoDevolucao.setText("Empréstimo não encontrado para o livro: " + livros.get(indiceLivro).getTitulo());
            return;
        }

        verificarDataDevolucao(emprestimoEncontrado);

        emprestimos.remove(emprestimoEncontrado);
    }

    public void verificarDataDevolucao(Emprestimo emprestimoEncontrado) {
        Date dataEmprestimo;
        try {
            dataEmprestimo = dateFormat.parse(emprestimoEncontrado.getDataEmprestimo());
        } catch (Exception e) {
            System.out.println("Erro ao converter data de empréstimo.\n");
            return;
        }

        Date dataAtual = new Date();
        long diferencaDias = (dataAtual.getTime() - dataEmprestimo.getTime()) / (1000 * 60 * 60 * 24);

        if (emprestimoEncontrado.getTipoPessoa().equalsIgnoreCase("ALUNO")) {
            if (emprestimoEncontrado.getDataEmprestimo() != null) {
                if (diferencaDias > 7) {
                    double multa = (diferencaDias - 7) * valorMulta;
                    resultadoDevolucao.setText("Livro devolvido com multa de: R$ " + multa);
                } else {
                    resultadoDevolucao.setText("Livro devolvido dentro do prazo.");
                }
            }
        } else {
            if (emprestimoEncontrado.getDataEmprestimo() != null) {
                if (diferencaDias > 15) {
                    double multa = (diferencaDias - 15) * valorMulta;
                    resultadoDevolucao.setText("Livro devolvido com multa de: R$ " + multa);
                } else {
                    resultadoDevolucao.setText("Livro devolvido dentro do prazo.");
                }
            }
        }
    }
    // --------- FIM - devolucao de livros ------------

    // --------- INICIO - relatorio ------------
    public Label tituloRelatorio;

    public void onGerarRelatorio(ActionEvent actionEvent) {
        livrosListView.getItems().clear();
        relatorioEmprestimos(livros);
    }

    public void relatorioEmprestimos( ArrayList<Livro> livros) {
        int maiorQuantidadeDeEmprestimos = 0;
        ArrayList<Livro> livrosMaisEmprestados = new ArrayList<>();
        if (livros.isEmpty()) {
            tituloRelatorio.setText("Nenhum livro cadastrado.");
            return;
        }

        for(Livro livro : livros) {
            if(livro.getQuantidadeEmprestimos() > maiorQuantidadeDeEmprestimos) {
                maiorQuantidadeDeEmprestimos = livro.getQuantidadeEmprestimos();
            }
        }
        tituloRelatorio.setText("Relatório de livros mais emprestados");
        System.out.println("\nRelatório de livros mais emprestados:\n");
        for(Livro livro : livros) {
            if(livro.getQuantidadeEmprestimos() == maiorQuantidadeDeEmprestimos) {
                livrosMaisEmprestados.add(livro);
            }
        }
        livrosListView.getItems().addAll(livrosMaisEmprestados);
        livrosListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Livro livro, boolean empty) {
                super.updateItem(livro, empty);
                if (empty || livro == null) {
                    setText(null);
                } else {
                    setText("Título: " + livro.getTitulo() +
                            ", Autor: " + livro.getAutor() +
                            ", ISBN: " + livro.getIsbn() +
                            ", Edição: " + livro.getEdicao()+
                            ", Quantidade de Empréstimos: " + livro.getQuantidadeEmprestimos());
                }
            }
        });
        System.out.println();
    }
    // --------- FIM - relatorio ------------
}