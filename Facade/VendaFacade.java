

public class VendaFacade {

    private final Estoque estoque = new Estoque();
    private final Pagamento pagamento = new Pagamento();
    private final NotaFiscal notaFiscal = new NotaFiscal();
    private final Email email = new Email();

    public void realizarVenda() {
        estoque.verificar();
        pagamento.processar();
        notaFiscal.gerar();
        email.enviar();
    }
}

