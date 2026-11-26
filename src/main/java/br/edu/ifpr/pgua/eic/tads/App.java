package br.edu.ifpr.pgua.eic.tads;

import br.edu.ifpr.pgua.eic.tads.controllers.FuncionarioController;
import br.edu.ifpr.pgua.eic.tads.controllers.IndexController;
import br.edu.ifpr.pgua.eic.tads.controllers.UsuarioController;
import br.edu.ifpr.pgua.eic.tads.models.FabricaConexoes;
import br.edu.ifpr.pgua.eic.tads.models.Restaurante;
import br.edu.ifpr.pgua.eic.tads.models.daos.OperacaoDao;
import br.edu.ifpr.pgua.eic.tads.models.daos.OperacaoDaoImpl;
import br.edu.ifpr.pgua.eic.tads.models.daos.UsuarioDao;
import br.edu.ifpr.pgua.eic.tads.models.daos.UsuarioDaoImpl;
import br.edu.ifpr.pgua.eic.tads.models.repositories.UsuarioRepository;
import br.edu.ifpr.pgua.eic.tads.models.repositories.UsuarioRepositoryImpl;
import br.edu.ifpr.pgua.eic.tads.utils.JavalinUtils;
import io.javalin.Javalin;

/**
 * Hello world!
 *
 */
public class App {

    private static void povoarUsuarios(Restaurante restaurante){
        for(int i=0;i<10;i++){
            String nome = "Usuario "+i;
            String email = "usuario"+i+"@teste.com";
            String cpf = "123.456.789-"+i;
            String telefone = "123-11"+i;

            restaurante.cadastrarUsuario(nome, email, telefone, cpf);
        }
    }


    public static void main( String[] args ){
        var app = JavalinUtils.makeApp(8181);
        
        Restaurante restaurante = new Restaurante();
        //povoarUsuarios(restaurante);

        OperacaoDao operacaoDao = new OperacaoDaoImpl(FabricaConexoes.getInstance());
        UsuarioDao usuarioDao = new UsuarioDaoImpl(FabricaConexoes.getInstance());
        UsuarioRepository usuarioRepository = new UsuarioRepositoryImpl(usuarioDao,operacaoDao);


        IndexController indexController = new IndexController();
        UsuarioController usuariosController = new UsuarioController(usuarioRepository);
        FuncionarioController funcionariosController = new FuncionarioController(restaurante);
        
        app.get("/", indexController::get);

        app.get("/usuarios/cadastro",usuariosController::getCadastrar);
        app.post("/usuarios/cadastro",usuariosController::postCadastrar);
        app.get("/usuarios/listar",usuariosController::getListar);
        
        app.get("/usuarios/atualizar/{id}",usuariosController::getAtualizar);
        app.post("/usuarios/atualizar/{id}",usuariosController::postAtualizar);
        
        

        app.get("/funcionarios/cadastro",funcionariosController::get);
        app.post("/funcionarios/cadastro",funcionariosController::post);

        
    }
}
