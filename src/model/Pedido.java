package model;

import observer.interfaces.ObservadorPedido;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<ObservadorPedido> observadores = new ArrayList<>();
    private String status;
    private Long id;
    private Float valorTotal;
    private Float peso;
    private Integer qtdPedido;
    private Double valorFrete;
    private String codProduto;

    public Pedido(Float valorTotal, Float peso, Integer qtdPedido) {
        this.id = id;
        this.valorTotal = valorTotal;
        this.peso = peso;
        this.qtdPedido = qtdPedido;
    }

    public void adicionarObservador(ObservadorPedido obs) {
        observadores.add(obs);
    }

    private void notificarObservadores() {
        for (ObservadorPedido obs : observadores) {
            obs.atualizar(this, status);
        }
    }

    public void setStatus(String novoStatus) {
        this.status = novoStatus;
        //Aplicando Observer
        notificarObservadores();
    }

    public String getStatus() {
        return status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Float getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Float valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Float getPeso() {
        return peso;
    }

    public void setPeso(Float peso) {
        this.peso = peso;
    }

    public Integer getQtdPedido() {
        return qtdPedido;
    }

    public void setQtdPedido(Integer qtdPedido) {
        this.qtdPedido = qtdPedido;
    }

    public Double getValorFrete() {
        return valorFrete;
    }

    public void setValorFrete(Double valorFrete) {
        this.valorFrete = valorFrete;
    }

    public String getCodProduto() {
        return codProduto;
    }

    public void setCodProduto(String codProduto) {
        this.codProduto = codProduto;
    }

    @Override
    public String toString() {
        System.out.println("\n\n-------------------DADOS DO PEDIDO-------------------");
        return "Pedido n." + id + "\n" +
                "Status: " + status                     + '\n' +
                "Valor Total: R$ " + valorTotal         + '\n' +
                "Peso: " + peso + "Kg"                  + '\n' +
                "Quantidade do Pedido: " + qtdPedido    + '\n' +
                "Valor do Frete: R$ " + valorFrete;
    }
}
