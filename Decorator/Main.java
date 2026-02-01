

public class Main {
    public static void main(String[] args) {

        Bebida bebida = new Cafe();

        bebida = new Leite(bebida);
        bebida = new Chocolate(bebida);
        bebida = new Acucar(bebida);

        System.out.println(bebida.descricao());
        System.out.println("Total: R$ " + bebida.custo());
        
    }

}


