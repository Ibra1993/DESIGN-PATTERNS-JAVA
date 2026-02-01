
public class MercadoPagoAdapter implements Pagamento {

    private final MercadoPagoAPI api;

    public MercadoPagoAdapter() {
        this.api = new MercadoPagoAPI();
    }

    @Override
    public void pagar(double valor) {
        api.efetuarPagamento(valor);
    }
    
}
