package facade;

import model.Pedido;

public class GeradorNotaFiscal {
    public void emitir(Pedido pedido) {
        System.out.println("\n\n---------------------GERANDO NOTA FISCAL---------------------");

        System.out.println("Emitindo Nota Fiscal!"
                + " com valor total: R$ " + pedido.getValorTotal());
    }
}
