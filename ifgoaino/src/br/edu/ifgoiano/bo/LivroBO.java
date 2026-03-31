package br.edu.ifgoiano.bo;

import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.dao.LivroMemoryDAO;
import br.edu.ifgoiano.model.Livro;
import java.util.ArrayList;
import java.util.List;

public class LivroBO {

    private LivroDAO livroDAO;

    public LivroBO() {
        this.livroDAO = new LivroMemoryDAO();
    }

    public void cadastrarLivro(String titulo, String autor) throws Exception {
        if (titulo == null || titulo.trim().isEmpty())
            throw new Exception("O título do livro não pode ser vazio!");
        if (autor == null || autor.trim().isEmpty())
            throw new Exception("O autor do livro não pode ser vazio!");
        livroDAO.salvar(new Livro(titulo.trim(), autor.trim()));
    }

    public List<Livro> listarLivrosDisponiveis() {
        List<Livro> disponiveis = new ArrayList<>();
        for (Livro livro : livroDAO.listarTodos())
            if (livro.isDisponivel()) disponiveis.add(livro);
        return disponiveis;
    }

    public List<Livro> listarTodosLivros() {
        return livroDAO.listarTodos();
    }

    public Livro buscarLivroPorId(int id) {
        return livroDAO.buscarPorId(id);
    }

    public void excluirLivro(int id) throws Exception {
        Livro livro = livroDAO.buscarPorId(id);
        if (livro == null)
            throw new Exception("Livro com ID " + id + " não encontrado!");
        if (!livro.isDisponivel())
            throw new Exception("Não é possível excluir o livro '" + livro.getTitulo()
                + "' pois ele está atualmente emprestado!");
        livroDAO.remover(id);
    }
}
