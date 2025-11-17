package facade;

import model.Pedido;
import singleton.ConexaoBancoDeDados;

public class ValidadorEstoque {
    
    public boolean verificarDisponibilidade(Pedido pedido, String codProduto, Integer quantidade) {
        System.out.println("\n\n---------------------VALIDANDO ESTOQUE---------------------");
        System.out.println("Verificando disponibilidade em estoque!");
        System.out.println("Produto codProduto: " + codProduto);
        System.out.println("Quantidade solicitada: " + quantidade);

        ConexaoBancoDeDados conexao = ConexaoBancoDeDados.getInstance();
        
        boolean resultado = conexao.verificarDisponibilidadeEstoque(codProduto, quantidade);
        
        if (resultado) {
            System.out.println("Estoque disponível!");
        } else {
            System.out.println("Falha na verificação de estoque!");
        }
        
        return resultado;
    }
}

