package br.edu.ifgoiano.bo;

import br.edu.ifgoiano.dao.EmprestimoDAO;
import br.edu.ifgoiano.dao.EmprestimoMemoryDAO;
import br.edu.ifgoiano.dao.LivroDAO;
import br.edu.ifgoiano.dao.LivroMemoryDAO;
import br.edu.ifgoiano.model.Emprestimo;
import br.edu.ifgoiano.model.Livro;
import java.util.List;

public class EmprestimoBO {

    private EmprestimoDAO emprestimoDAO;
    private LivroDAO livroDAO;

    public EmprestimoBO() {
        this.emprestimoDAO = new EmprestimoMemoryDAO();
        this.livroDAO = new LivroMemoryDAO();
    }

    public void realizarEmprestimo(int idLivro, String nomeLeitor) throws Exception {
        if (nomeLeitor == null || nomeLeitor.trim().isEmpty())
            throw new Exception("O nome do leitor não pode ser vazio!");

        Livro livro = livroDAO.buscarPorId(idLivro);
        if (livro == null)
            throw new Exception("Livro com ID " + idLivro + " não encontrado!");
        if (!livro.isDisponivel())
            throw new Exception("O livro '" + livro.getTitulo() + "' não está disponível!");

        livro.setDisponivel(false);
        livroDAO.atualizar(livro);
        emprestimoDAO.salvar(new Emprestimo(idLivro, nomeLeitor.trim()));
    }

    public void devolverLivro(int idLivro) throws Exception {
        Emprestimo emprestimo = emprestimoDAO.buscarPorIdLivro(idLivro);
        if (emprestimo == null)
            throw new Exception("Nenhum empréstimo ativo encontrado para o livro ID " + idLivro + "!");

        Livro livro = livroDAO.buscarPorId(idLivro);
        if (livro != null) {
            livro.setDisponivel(true);
            livroDAO.atualizar(livro);
        }

        emprestimoDAO.remover(emprestimo.getId());
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimoDAO.listarTodos();
    }
}
