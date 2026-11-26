package br.edu.ifpr.pgua.eic.tads.models.repositories;

import java.util.List;

import com.github.hugoperlin.results.Resultado;

import br.edu.ifpr.pgua.eic.tads.models.daos.OperacaoDao;
import br.edu.ifpr.pgua.eic.tads.models.daos.UsuarioDao;
import br.edu.ifpr.pgua.eic.tads.models.entities.Operacao;
import br.edu.ifpr.pgua.eic.tads.models.entities.Usuario;

public class UsuarioRepositoryImpl implements UsuarioRepository{

    private UsuarioDao dao;
    private OperacaoDao operacaoDao;

    public UsuarioRepositoryImpl(UsuarioDao dao, OperacaoDao operacaoDao){
        this.dao = dao;
        this.operacaoDao = operacaoDao;
    }

    @Override
    public Resultado<Usuario> criar(String nome, String cpf, String email, String telefone) {
        if(nome.isEmpty() || nome.isBlank()){
            return Resultado.erro("Nome de usuário inválido!");
        }

        if(email.isEmpty() || email.isBlank() || !email.contains("@")){
            return Resultado.erro("E-mail de usuário inválido!");
        }

        Usuario u = new Usuario(cpf, nome, email, telefone, 0);
        return dao.criar(u);
    
    }

    @Override
    public Resultado<List<Usuario>> listar() {
        Resultado<List<Usuario>> resDaoUsuario =  dao.listar();

        if(resDaoUsuario.foiSucesso()){
            List<Usuario> lista = resDaoUsuario.comoSucesso().getObj();

            for(Usuario u:lista){
                Resultado<List<Operacao>> resDaoOperacao = operacaoDao.listarOperacoesUsuario(u.getId());
                
                if(resDaoOperacao.foiSucesso()){
                    List<Operacao> listaOperacoes = resDaoOperacao.comoSucesso().getObj();
                    for(Operacao op:listaOperacoes){
                        op.setUsuario(u);
                    }
                    u.setMovimentacoes(listaOperacoes);
                }else{
                    return Resultado.erro(resDaoOperacao.getMsg());
                }
            }
        }


        return resDaoUsuario;
    }

    @Override
    public Resultado<Usuario> atualizar(int id, String nome, String cpf, String email, String telefone) {
        if(nome.isEmpty() || nome.isBlank()){
            return Resultado.erro("Nome de usuário inválido!");
        }

        if(email.isEmpty() || email.isBlank() || !email.contains("@")){
            return Resultado.erro("E-mail de usuário inválido!");
        }

        Usuario u = new Usuario(cpf, nome, email, telefone, 0);
        return dao.atualizar(id,u);
    }

    @Override
    public Resultado<Usuario> buscarId(int id) {
        return dao.buscarId(id);
    }
    
}
