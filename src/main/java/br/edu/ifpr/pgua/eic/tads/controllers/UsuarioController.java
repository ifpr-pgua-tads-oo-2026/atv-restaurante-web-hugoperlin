package br.edu.ifpr.pgua.eic.tads.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.github.hugoperlin.results.Resultado;

import br.edu.ifpr.pgua.eic.tads.models.Restaurante;
import br.edu.ifpr.pgua.eic.tads.models.entities.Usuario;
import br.edu.ifpr.pgua.eic.tads.models.repositories.UsuarioRepository;
import io.javalin.http.Context;

public class UsuarioController {
    

    private UsuarioRepository repositorio;

    public UsuarioController(UsuarioRepository repositorio){
        this.repositorio = repositorio;
    }

    public void getCadastrar(Context ctx){
        System.out.println("Renderizando cadastro.html");
        ctx.render("/usuarios/cadastro.html");
    }

    public void postCadastrar(Context ctx){
        String nome = ctx.formParam("nome");
        String cpf = ctx.formParam("cpf");
        String email = ctx.formParam("email");
        String telefone = ctx.formParam("telefone");


        Resultado<Usuario> res = repositorio.criar(nome, cpf, email, telefone);

        String mensagem;
        String tipoMensagem;
        if(res.foiSucesso()){
            Usuario u = res.comoSucesso().getObj();
            mensagem = res.getMsg();
            tipoMensagem = "sucesso";
        }else{
            mensagem = res.getMsg();
            tipoMensagem = "erro";
        }


        Map<String,Object> dados = new HashMap<>();

        dados.put("mensagem",mensagem);
        dados.put("tipoMensagem",tipoMensagem);

        ctx.render("/usuarios/cadastro.html",dados);
    }

    public void getAtualizar(Context ctx){

        int id = Integer.valueOf(ctx.pathParam("id"));

        Resultado<Usuario> resultado = repositorio.buscarId(id);

        Map<String,Object> dados = new HashMap<>();

        if(resultado.foiSucesso()){
            Usuario usuario = resultado.comoSucesso().getObj();
            
            dados.put("usuario", usuario);


        }
        
        ctx.render("/usuarios/cadastro.html",dados); 
    }

    public void postAtualizar(Context ctx){
        int id = Integer.valueOf(ctx.pathParam("id"));
        String nome = ctx.formParam("nome");
        String cpf = ctx.formParam("cpf");
        String email = ctx.formParam("email");
        String telefone = ctx.formParam("telefone");


        Resultado<Usuario> res = repositorio.atualizar(id,nome, cpf, email, telefone);

        String mensagem;
        String tipoMensagem;
        if(res.foiSucesso()){
            Usuario u = res.comoSucesso().getObj();
            mensagem = res.getMsg();
            tipoMensagem = "sucesso";
        }else{
            mensagem = res.getMsg();
            tipoMensagem = "erro";
        }


        Map<String,Object> dados = new HashMap<>();

        dados.put("mensagem",mensagem);
        dados.put("tipoMensagem",tipoMensagem);

        ctx.redirect("/usuarios/listar");
    }

    public void getListar(Context ctx){

        Resultado<List<Usuario>> res = repositorio.listar();

        Map<String,Object> dados = new HashMap<>();

        
        if(res.foiSucesso()){
            List<Usuario> lista = res.comoSucesso().getObj();
            dados.put("usuarios", lista);
        }else{
            dados.put("mensagem",res.getMsg());
        }
        
        
        ctx.render("/usuarios/lista.html",dados);
    }

}
