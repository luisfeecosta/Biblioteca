package br.edu.ifgoiano.dao;

import br.edu.ifgoiano.model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoMemoryDAO implements EmprestimoDAO {

    private static List<Emprestimo> dados = new ArrayList<>();
    private static int contadorId = 0;

    @Override
    public void salvar(Emprestimo emprestimo) {
        contadorId++;
        emprestimo.setId(contadorId);
        dados.add(emprestimo);
    }

    @Override
    public Emprestimo buscarPorId(int id) {
        for (Emprestimo emp : dados)
            if (emp.getId() == id) return emp;
        return null;
    }

    @Override
    public Emprestimo buscarPorIdLivro(int idLivro) {
        for (Emprestimo emp : dados)
            if (emp.getIdLivro() == idLivro) return emp;
        return null;
    }

    @Override
    public List<Emprestimo> listarTodos() {
        return new ArrayList<>(dados);
    }

    @Override
    public void remover(int id) {
        dados.removeIf(emp -> emp.getId() == id);
    }
}
