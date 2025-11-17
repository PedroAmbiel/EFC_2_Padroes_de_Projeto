package observer.implementation;

import model.Pedido;
import observer.interfaces.ObservadorPedido;
import singleton.ConexaoBancoDeDados;

public class AtualizadorEstoque implements ObservadorPedido {

    @Override
    public void atualizar(Pedido pedido, String novoStatus) {
        System.out.println("\n\n---------------------ATUALIZANDO ESTOQUE---------------------");
        System.out.println("Atualizando o estoque...");
        
        ConexaoBancoDeDados conexao = ConexaoBancoDeDados.getInstance();
        
        if (pedido.getCodProduto() != null) {
            boolean resultado = conexao.deduzirEstoque(pedido.getCodProduto(), pedido.getQtdPedido());
            if (resultado) {
                System.out.println("Estoque atualizado com sucesso!");
            } else {
                System.err.println("Erro ao atualizar estoque!");
            }
        } else {
            System.err.println("Código do produto (codProduto) não foi definido no pedido!");
        }
    }
}
