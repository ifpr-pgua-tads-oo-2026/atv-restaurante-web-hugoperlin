package br.edu.ifpr.pgua.eic.tads;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.github.hugoperlin.results.Resultado;

import br.edu.ifpr.pgua.eic.tads.models.FabricaConexoes;
import br.edu.ifpr.pgua.eic.tads.models.daos.OperacaoDao;
import br.edu.ifpr.pgua.eic.tads.models.daos.OperacaoDaoImpl;
import br.edu.ifpr.pgua.eic.tads.models.daos.UsuarioDao;
import br.edu.ifpr.pgua.eic.tads.models.daos.UsuarioDaoImpl;
import br.edu.ifpr.pgua.eic.tads.models.entities.Operacao;
import br.edu.ifpr.pgua.eic.tads.models.entities.Usuario;
import br.edu.ifpr.pgua.eic.tads.models.repositories.UsuarioRepository;
import br.edu.ifpr.pgua.eic.tads.models.repositories.UsuarioRepositoryImpl;

public class TesteDB {
    
    public static void testaCriarOperacao(){
        UsuarioDao dao = new UsuarioDaoImpl(FabricaConexoes.getInstance());
        OperacaoDao operacaoDao = new OperacaoDaoImpl(FabricaConexoes.getInstance());


        Resultado<Usuario> resUsuario = dao.buscarId(2);
        
        if(resUsuario.foiSucesso()){
            Usuario u = resUsuario.comoSucesso().getObj();

            Operacao op = new Operacao("crédito", 100, u);

            Resultado<Operacao> resOp = operacaoDao.criar(op);

            System.out.println(resOp.getMsg());

        }

    }

    public static void testaListarOperacoes(){
        OperacaoDao operacaoDao = new OperacaoDaoImpl(FabricaConexoes.getInstance());

        Resultado<List<Operacao>> res = operacaoDao.listarOperacoesUsuario(3);

        if(res.foiSucesso()){
            List<Operacao> lista = res.comoSucesso().getObj();

            for(Operacao op:lista){
                System.out.println(op.toString());
            }

        }

    }

    public static void testarCarregarOperacoesUsuarios(){

        UsuarioDao usuarioDao = new UsuarioDaoImpl(FabricaConexoes.getInstance());
        OperacaoDao operacaoDao = new OperacaoDaoImpl(FabricaConexoes.getInstance());

        UsuarioRepository usuarioRepository = new UsuarioRepositoryImpl(usuarioDao, operacaoDao);

        Resultado<List<Usuario>> res = usuarioRepository.listar();

        System.out.println(res.getMsg());

        if(res.foiSucesso()){
            List<Usuario> lista = res.comoSucesso().getObj();

            for(Usuario u:lista){
                System.out.println(u.getNome()+" + "+u.getMovimentacoes().size());
            }
        }
    }

    public static void testarAtualizarUsuario(){
        UsuarioDao usuarioDao = new UsuarioDaoImpl(FabricaConexoes.getInstance());

        Resultado<Usuario> resultado = usuarioDao.buscarId(3);

        if(resultado.foiSucesso()){
            Usuario usuario = resultado.comoSucesso().getObj();

            usuario.setNome("Nome modificado!");
            usuario.setEmail("email@moficado.com");
            
            resultado = usuarioDao.atualizar(3,usuario);
            
        }

        System.out.println(resultado.getMsg());


    }



    public static void main(String[] args) {
        testarAtualizarUsuario();

    }

}
