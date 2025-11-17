package facade;

public class ProcessadorPagamento {
    public boolean processar(double valor) {
        System.out.println("\n\n---------------------PROCESSANDO PAGAMENTO---------------------");
        System.out.println("Processando pagamento no valor de R$ " + valor);
        System.out.println("Pagamento processado!");

        return true;
    }
}
