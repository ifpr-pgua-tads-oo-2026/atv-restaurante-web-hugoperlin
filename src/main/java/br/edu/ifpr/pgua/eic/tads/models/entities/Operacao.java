package br.edu.ifpr.pgua.eic.tads.models.entities;
import java.time.LocalDateTime;

public class Operacao {
    
    private int id;
    private LocalDateTime dataHora;
    private double valor;
    private String tipoOperacao;
    private Usuario usuario;
    
    public Operacao(String tipoOperacao, double valor, Usuario usuario){
        this.valor = valor;
        this.tipoOperacao = tipoOperacao;
        this.dataHora = LocalDateTime.now();
        this.usuario = usuario;
    }

    public Operacao(int id, String tipoOperacao, double valor, LocalDateTime dataHora, Usuario usuario){
        this.id = id;
        this.tipoOperacao = tipoOperacao;
        this.valor = valor;
        this.dataHora = dataHora;
        this.usuario = usuario;
    }

    public String toString(){
        return this.dataHora+"-"+this.tipoOperacao+" R$ "+this.valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipoOperacao() {
        return tipoOperacao;
    }

    public void setTipoOperacao(String tipoOperacao) {
        this.tipoOperacao = tipoOperacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    


}
