package br.edu.ifpr.pgua.eic.tads.models.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.github.hugoperlin.results.Resultado;

import br.edu.ifpr.pgua.eic.tads.models.FabricaConexoes;
import br.edu.ifpr.pgua.eic.tads.models.entities.Operacao;

public class OperacaoDaoImpl implements OperacaoDao {

    private FabricaConexoes fabrica;

    public OperacaoDaoImpl(FabricaConexoes fabrica){
        this.fabrica = fabrica;
    }

    @Override
    public Resultado<Operacao> criar(Operacao op) {
        String sql = "INSERT INTO oo_operacoes(tipoOperacao,dataHora,valor,idUsuario) VALUES (?,?,?,?)";

        try(Connection con = fabrica.getConnection()){
            
            PreparedStatement pstm = con.prepareStatement(sql);

            pstm.setString(1, op.getTipoOperacao());
            pstm.setTimestamp(2, Timestamp.valueOf(op.getDataHora()));
            pstm.setDouble(3, op.getValor());
            pstm.setInt(4, op.getUsuario().getId());

            int res = pstm.executeUpdate();

            if(res == 1){
                return Resultado.sucesso("Operacao registrada!", op);
            }

            return Resultado.erro("Erro ao registrar operação!");


        }catch(SQLException e){
            return Resultado.erro(e.getMessage());
        }
    }

    @Override
    public Resultado<List<Operacao>> listarOperacoesUsuario(int idUsuario) {
        
        String sql = "SELECT * FROM oo_operacoes WHERE idUsuario=?";
        ArrayList<Operacao> lista = new ArrayList<>();

        try(Connection con = fabrica.getConnection()){
            PreparedStatement pstm = con.prepareStatement(sql);

            pstm.setInt(1,idUsuario);

            ResultSet rs = pstm.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                String tipoOperacao = rs.getString("tipoOperacao");
                double valor = rs.getDouble("valor");
                LocalDateTime dataHora = rs.getTimestamp("dataHora").toLocalDateTime();

                Operacao op = new Operacao(id, tipoOperacao, valor, dataHora, null);
                lista.add(op);
            }

            return Resultado.sucesso("Operacoes Carregadas", lista);
        }catch(SQLException e){
            return Resultado.erro(e.getMessage());
        }
    
    }
    
}
