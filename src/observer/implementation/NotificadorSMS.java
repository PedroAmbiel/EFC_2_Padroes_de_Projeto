package observer.implementation;

import model.Pedido;
import observer.interfaces.ObservadorPedido;

public class NotificadorSMS implements ObservadorPedido {
    @Override
    public void atualizar(Pedido pedido, String novoStatus) {
        System.out.println("\n\n---------------------ENVIANDO SMS---------------------");
        System.out.println("SMS enviado: Pedido de N." + pedido.getId() + " criado com sucesso!");

    }
}
