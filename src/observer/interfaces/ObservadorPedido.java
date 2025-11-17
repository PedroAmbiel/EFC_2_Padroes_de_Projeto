package observer.interfaces;

import model.Pedido;

public interface ObservadorPedido {
    void atualizar(Pedido pedido, String novoStatus);
}
