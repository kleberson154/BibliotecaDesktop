package org.kleberson.bibliotecav2.model;

public class Emprestimo {
    int indiceLivro;
    String nome;
    String tipoPessoa;
    String dataEmprestimo;

    public Emprestimo(int indiceLivro, String nome, String tipoPessoa, String dataEmprestimo) {
        this.indiceLivro = indiceLivro;
        this.nome = nome;
        this.tipoPessoa = tipoPessoa;
        this.dataEmprestimo = dataEmprestimo;
    }

    public int getIndiceLivro() {
        return indiceLivro;
    }

    public void setIndiceLivro(int indiceLivro) {
        this.indiceLivro = indiceLivro;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoPessoa() {
        return tipoPessoa;
    }

    public void setTipoPessoa(String tipoPessoa) {
        this.tipoPessoa = tipoPessoa;
    }

    public String getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(String dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }
}
