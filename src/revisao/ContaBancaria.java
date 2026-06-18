package revisao;

public class ContaBancaria {

    private int numeroConta;
    private String titular;
    private double saldo;

    public ContaBancaria() {
        this.saldo = 0;
    }

    public ContaBancaria(int numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // ❌ NÃO usar setSaldo no sistema bancário (boa prática)
    
    public void Depositar(double valor) throws ValorInvalidoException {

        if (valor <= 0) {
            throw new ValorInvalidoException("Valor de depósito inválido");
        }

        saldo += valor;
    }

    public void Sacar(double valor)
            throws ValorInvalidoException, SaldoInsuficienteException {

        if (valor <= 0) {
            throw new ValorInvalidoException("Valor de saque inválido");
        }

        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }

        saldo -= valor;
    }
}