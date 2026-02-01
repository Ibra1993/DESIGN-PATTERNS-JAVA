

public abstract class BebidaDecorator implements Bebida {

    protected Bebida bebida;

    protected BebidaDecorator(Bebida bebida) {
        this.bebida = bebida;
    }
}

