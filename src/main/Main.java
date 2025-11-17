package main;

import facade.ProcessadorPedidoFacade;
import model.Pedido;
import model.Estoque;
import observer.implementation.AtualizadorEstoque;
import observer.implementation.NotificadorEmail;
import observer.implementation.NotificadorSMS;
import singleton.ConexaoBancoDeDados;
import strategy.implementation.FreteEconomico;
import strategy.implementation.FreteExpresso;
import strategy.implementation.FreteNormal;
import strategy.interfaces.CalculoFreteStrategy;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("################# APLICANDO SINGLETON #################");
        //Aplicando o Singleton
        ConexaoBancoDeDados conexao = ConexaoBancoDeDados.getInstance();

        System.out.println("---------------------------------------------------");
        System.out.println("- SISTEMA DE GERAÇÃO E CALCULO DE FRETE DE PEDIDO -");
        System.out.println("---------------------------------------------------");

        while(true){
            int opcao = 0;

            printarMenuPrincipal();
            opcao = teclado.nextInt();

            if(opcao == 1) {
                conexao.listarTodoEstoque();
            } 
            else if(opcao == 2) {
                adicionarNovoPedido(teclado, conexao);
            }
            else if(opcao == 3) {
                conexao.listarTodosPedidos();
            }
            else if(opcao == 4) {
                System.out.println("\nEncerrando sistema...");
                ConexaoBancoDeDados.fecharConexao();
                System.exit(0);
            }
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    private static void adicionarNovoPedido(Scanner teclado, ConexaoBancoDeDados conexao) {
        System.out.println("\n\n------------------------- ADICIONANDO NOVO PEDIDO -------------------------");
        
        System.out.println("\nItens disponíveis no estoque:");
        conexao.listarTodoEstoque();

        System.out.print("Informe o Código do Produto desejado: ");
        teclado.nextLine();
        String codProduto = teclado.nextLine();

        Estoque estoque = conexao.buscarEstoquePorCodProduto(codProduto);
        
        if (estoque == null) {
            System.err.println("Produto com CodProduto '" + codProduto + "' não encontrado!");
            return;
        }

        System.out.println("\n  Produto selecionado: " + estoque.getNomeProduto());
        System.out.println("  Preço unitário: R$ " + estoque.getPreco());
        System.out.println("  Disponível: " + estoque.getQuantidadeDisponivel() + " unidades");

        System.out.print("\nInforme a quantidade desejada: ");
        int qtdSolicitada = teclado.nextInt();

        float valorTotal = estoque.getPreco() * qtdSolicitada;

        System.out.print("\nInforme o peso total do pedido (em kg): ");
        float pesoTotal = teclado.nextFloat();

        Pedido pedido = new Pedido(valorTotal, pesoTotal, qtdSolicitada);

        pedido.setCodProduto(codProduto);

        System.out.println("\n  Selecione o tipo de frete desejado:");
        System.out.println("---------------------------------------------------");
        System.out.println("|                   Tipo Frete                    |");
        System.out.println("|-------------------------------------------------|");
        System.out.println("|- * 1.                Normal                     |");
        System.out.println("|- * 2.                Expresso                   |");
        System.out.println("|- * 3.                Econômico                  |");
        System.out.println("---------------------------------------------------");
        System.out.print("Opção: ");
        int tipoFrete = teclado.nextInt();

        //Aplicando Stategy
        System.out.println("################# APLICANDO STRATEGY #################");
        CalculoFreteStrategy frete;
        switch(tipoFrete){
            case 2 -> frete = new FreteExpresso();
            case 3 -> frete = new FreteEconomico();
            default -> frete = new FreteNormal();
        }

        double valorFrete = frete.calcular(pedido.getPeso(), "13330-250");
        pedido.setValorFrete(valorFrete);

        System.out.println("\n  Resumo do pedido:");
        System.out.println("   Produto: " + estoque.getNomeProduto());
        System.out.println("   Quantidade: " + qtdSolicitada + " unidades");
        System.out.println("   Valor Total: R$ " + String.format("%.2f", valorTotal));
        System.out.println("   Valor Frete: R$ " + String.format("%.2f", valorFrete));
        System.out.println("   Total: R$ " + String.format("%.2f", valorTotal + valorFrete));

        //Adicionando os observadores do Pedido
        pedido.adicionarObservador(new NotificadorEmail());
        pedido.adicionarObservador(new NotificadorSMS());
        pedido.adicionarObservador(new AtualizadorEstoque());

        System.out.println("################# APLICANDO FACADE #################");
        ProcessadorPedidoFacade facade = new ProcessadorPedidoFacade();
        //Aplicando Facade
        if (facade.processarPedido(pedido, codProduto, qtdSolicitada)) {
            System.out.println("################# APLICANDO STRATEGY #################");
            //Ao setar o status aplicamos o observer dentro do setStatus
            pedido.setStatus("PROCESSADO");
            conexao.salvarPedido(pedido);
            System.out.println("\nPedido processado com sucesso!");
        } else {
            System.out.println("\nErro ao processar o pedido!");
        }
    }

    private static void printarMenuPrincipal(){
        System.out.println("\n\n---------------------------------------------------");
        System.out.println("|                 MENU PRINCIPAL                  |");
        System.out.println("|-------------------------------------------------|");
        System.out.println("|- * 1.         Visualizar Estoque                |");
        System.out.println("|- * 2.         Adicionar Novo Pedido             |");
        System.out.println("|- * 3.         Visualizar Pedidos                |");
        System.out.println("|- * 4.         Sair do Sistema                   |");
        System.out.println("---------------------------------------------------");
        System.out.print("Escolha uma opção: ");
    }

}