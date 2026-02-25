public class ContaCorrente {

    private String nomeTitular;
    private String cpf;
    private int numeroConta;
    private String agencia;
    private double saldo;

    public ContaCorrente(String nomeTitular, String cpf, int numeroConta, String agencia, double saldoInicial) {
        this.nomeTitular = nomeTitular;
        this.cpf = cpf;
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.saldo = saldoInicial;
    }

    // Método para sacar
    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
            return true;
        } else {
            System.out.println("Saque não realizado. Saldo insuficiente ou valor inválido.");
            return false;
        }
    }

    // Método para depositar
    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para transferir
    public boolean transferir(ContaCorrente contaDestino, double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo = saldo - valor;
            contaDestino.saldo = contaDestino.saldo + valor;
            System.out.println("Transferência de R$ " + valor + " realizada com sucesso!");
            return true;
        } else {
            System.out.println("Transferência não realizada. Saldo insuficiente ou valor inválido.");
            return false;
        }
    }

    // Método para exibir informações da conta
    public void exibirInformacoes() {
        System.out.println("\n--- Informações da Conta ---");
        System.out.println("Titular: " + nomeTitular);
        System.out.println("CPF: " + cpf);
        System.out.println("Conta: " + numeroConta);
        System.out.println("Agência: " + agencia);
        System.out.println("Saldo: R$ " + saldo);
        System.out.println("---------------------------\n");
    }

    // Método para consultar saldo
    public double getSaldo() {
        return saldo;
    }

    // Método para obter número da conta
    public int getNumeroConta() {
        return numeroConta;
    }
}