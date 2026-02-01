

public class Acucar extends BebidaDecorator {

    public Acucar(Bebida bebida) {

        super(bebida);
    }

    @Override
    public String descricao() {
        return bebida.descricao() + " com Açúcar";
    }

    @Override
    public double custo() {
        return bebida.custo() + 0.50;
    }
    
}
