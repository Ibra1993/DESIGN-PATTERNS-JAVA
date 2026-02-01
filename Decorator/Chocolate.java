

public class Chocolate extends BebidaDecorator {

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String descricao() {
        return bebida.descricao() + " com Chocolate";
    }

    @Override
    public double custo() {
        return bebida.custo() + 2.00;
    }
}
