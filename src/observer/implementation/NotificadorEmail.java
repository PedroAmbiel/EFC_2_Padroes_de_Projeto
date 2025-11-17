package observer.implementation;

import model.Pedido;
import observer.interfaces.ObservadorPedido;

public class NotificadorEmail implements ObservadorPedido {

    @Override
    public void atualizar(Pedido pedido, String novoStatus) {
        System.out.println("\n\n---------------------ENVIANDO EMAIL---------------------");
        System.out.println("Email enviado: Pedido de N." + pedido.getId() + " criado com sucesso!");
    }
}
