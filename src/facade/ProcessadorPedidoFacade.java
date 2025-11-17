package facade;

import model.Pedido;

public class ProcessadorPedidoFacade {
    private ValidadorEstoque validador;
    private ProcessadorPagamento processador;
    private GeradorNotaFiscal gerador;

    public ProcessadorPedidoFacade() {
        this.validador = new ValidadorEstoque();
        this.processador = new ProcessadorPagamento();
        this.gerador = new GeradorNotaFiscal();
    }

    public boolean processarPedido(Pedido pedido, String codProduto, Integer quantidade) {
        // Validar e deduzir estoque
        if (!validador.verificarDisponibilidade(pedido, codProduto, quantidade)) {
            return false;
        }

        // Processar pagamento
        if (!processador.processar(pedido.getValorTotal())) {
            return false;
        }

        // Gerar nota fiscal
        gerador.emitir(pedido);

        return true;
    }
}