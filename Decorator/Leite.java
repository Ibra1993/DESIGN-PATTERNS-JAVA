
public class Leite extends BebidaDecorator {

    public Leite(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String descricao() {
        return bebida.descricao() + " com Leite";
    }

    @Override
    public double custo() {
        return bebida.custo() + 1.50;
    }
}
