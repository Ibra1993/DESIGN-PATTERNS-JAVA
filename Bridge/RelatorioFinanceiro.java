

public class RelatorioFinanceiro extends Relatorio {

    public RelatorioFinanceiro(Formato formato) {
        super(formato);
    }

    @Override
    public void gerar() {
        formato.gerar("Relatorio Financeiro");
    }
}

