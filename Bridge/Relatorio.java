
public abstract class Relatorio {

    protected Formato formato;

    protected Relatorio(Formato formato) {
        this.formato = formato;
    }

    public abstract void gerar();
}


