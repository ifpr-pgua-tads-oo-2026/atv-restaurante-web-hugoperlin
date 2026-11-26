package br.edu.ifpr.pgua.eic.tads.models.daos;

import com.github.hugoperlin.results.Resultado;

import br.edu.ifpr.pgua.eic.tads.models.entities.Funcionario;

public interface FuncionarioDao {
    
    public Resultado<Funcionario> criar(Funcionario f);
    public Resultado<Funcionario> atualizar(int id, Funcionario f);
    public Resultado<Funcionario> buscarPorId(int id);
    public Resultado<Funcionario> listar();
    public Resultado<Funcionario> remover(int id);

}
