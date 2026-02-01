

public class FuncionarioBuilder {

    private String nome;
    private String cpf;
    private String cargo;
    private double salario;

     // 🔒 Instância única (Singleton)
    private static FuncionarioBuilder instance;


    private FuncionarioBuilder() {}

    // 🔑 Método de acesso global
    public static FuncionarioBuilder getInstance() {
        if (instance == null) {
            instance = new FuncionarioBuilder();
        }
        return instance;
    }

    // 🔄 Reset para reutilizar o builder
    private void reset() {
        this.nome = null;
        this.cpf = null;
        this.cargo = null;
        this.salario = 0.0;
    }
    public FuncionarioBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public FuncionarioBuilder cpf(String cpf) {
        this.cpf = cpf;
        return this;
    }

    public FuncionarioBuilder cargo(String cargo) {
        this.cargo = cargo;
        return this;
    }

    public FuncionarioBuilder salario(double salario) {
        this.salario = salario;
        return this;
    }

    // Getters necessários para o Funcionario ler os dados
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getCargo() { return cargo; }
    public double getSalario() { return salario; }

    public Funcionario build() {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalStateException("Nome é obrigatório!");
        }
        Funcionario funcionario = new Funcionario(this);
        reset(); 
        return funcionario;
    }
}
