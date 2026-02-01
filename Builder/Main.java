

public class Main {
    public static void main(String[] args) {

        FuncionarioBuilder builder = FuncionarioBuilder.getInstance();

        Funcionario diretor = builder
                .nome("Ana Beatriz")
                .cpf("123.456.789-00")
                .cargo("Diretora")
                .salario(15000.00)
                .build();

        Funcionario assistente = builder
                .nome("Joao de Souza")
                .cpf("987.654.321-00")
                .cargo("Assistente Administrativo")
                .salario(1000.00)
                .build();

        System.out.println(diretor);
        System.out.println(assistente);

       

    }
}

