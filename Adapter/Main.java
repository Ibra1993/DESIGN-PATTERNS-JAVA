
public class Main {
    public static void main(String[] args) {

        Pagamento pagamento = new MercadoPagoAdapter();
        pagamento.pagar(250.00);
    }
}
