
public class RelatorioTecnico extends Relatorio {

    public RelatorioTecnico(Formato formato) {
        super(formato);
    }

    @Override
    public void gerar() {
        formato.gerar("Relatorio Tecnico");
    }
}
