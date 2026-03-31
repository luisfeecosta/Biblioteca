package br.edu.ifgoiano.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {

    private int id;
    private int idLivro;
    private String nomeLeitor;
    private String dataEmprestimo;

    public Emprestimo() {}

    public Emprestimo(int idLivro, String nomeLeitor) {
        this.idLivro = idLivro;
        this.nomeLeitor = nomeLeitor;
        this.dataEmprestimo = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdLivro() { return idLivro; }
    public void setIdLivro(int idLivro) { this.idLivro = idLivro; }
    public String getNomeLeitor() { return nomeLeitor; }
    public void setNomeLeitor(String nomeLeitor) { this.nomeLeitor = nomeLeitor; }
    public String getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(String dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    @Override
    public String toString() {
        return "Empréstimo ID: " + id + " | Livro ID: " + idLivro
             + " | Leitor: " + nomeLeitor + " | Data: " + dataEmprestimo;
    }
}
