

public class Funcionario {
    private final String nome;
    private final String cpf;
    private final String cargo;
    private final double salario;

    // Construtor agora é PUBLIC para o Builder acessar de outro arquivo
    public Funcionario(FuncionarioBuilder builder) {
        this.nome = builder.getNome();
        this.cpf = builder.getCpf();
        this.cargo = builder.getCargo();
        this.salario = builder.getSalario();
    }

    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Funcionario: " + nome + " - CPF: " + cpf + " - " + cargo + " (R$ " + salario + ")";
    }
}
