package model;

public class Estoque {
    private Long id;
    private String nomeProduto;
    private Integer quantidadeDisponivel;
    private Float preco;
    private String codProduto;

    public Estoque(Long id, String nomeProduto, Integer quantidadeDisponivel, Float preco, String codProduto) {
        this.id = id;
        this.nomeProduto = nomeProduto;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.preco = preco;
        this.codProduto = codProduto;
    }

    public Estoque(String nomeProduto, Integer quantidadeDisponivel, Float preco, String codProduto) {
        this.nomeProduto = nomeProduto;
        this.quantidadeDisponivel = quantidadeDisponivel;
        this.preco = preco;
        this.codProduto = codProduto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public Float getPreco() {
        return preco;
    }

    public void setPreco(Float preco) {
        this.preco = preco;
    }

    public String getCodProduto() {
        return codProduto;
    }

    public void setCodProduto(String codProduto) {
        this.codProduto = codProduto;
    }

    @Override
    public String toString() {
        return "Estoque{" +
                "id=" + id +
                ", nomeProduto='" + nomeProduto + '\'' +
                ", quantidadeDisponivel=" + quantidadeDisponivel +
                ", preco=" + preco +
                ", codProduto='" + codProduto + '\'' +
                '}';
    }
}
