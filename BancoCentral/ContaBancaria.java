public class ContaBancaria {
    private String nomeTitular;
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String nomeTitular, String numeroConta, double saldoInicial) {
        this.nomeTitular = nomeTitular;
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Erro: Valor de depósito deve ser positivo!");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso!");
        } else if (valor > saldo) {
            System.out.println("Erro: Saldo insuficiente! Saldo atual: R$ " + saldo);
        } else {
            System.out.println("Erro: Valor de saque deve ser positivo!");
        }
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Neymar", "123456-7", 1000.0);
        System.out.println("Titular: " + conta.getNomeTitular());
        System.out.println("Número da Conta: " + conta.getNumeroConta());
        System.out.println("Saldo Inicial: R$ " + conta.getSaldo());
        System.out.println();

        conta.depositar(500.0);
        System.out.println("Saldo após depósito: R$ " + conta.getSaldo());
        System.out.println();

        conta.sacar(200.0);
        System.out.println("Saldo após saque: R$ " + conta.getSaldo());
        System.out.println();

        conta.sacar(2000.0);
    }
}
