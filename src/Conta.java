public class Conta {
    private final int numero;
    private final int agencia;
    protected double saldo;
    private final Cliente cliente;

    public Conta(int numero, int agencia, Cliente cliente) {
        this.numero = numero;
        this.agencia = agencia;
        this.cliente = cliente;
        this.saldo = 0.0; // Inicializa o saldo como zero
    }

    public int getNumero() {
        return numero;
    }

    public int getAgencia() {
        return agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso na conta " + numero);
        } else {
            throw new IllegalArgumentException("Valor de depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso na conta " + numero);
        } else {
            throw new IllegalArgumentException("Saldo insuficiente ou valor inválido para saque.");
        }
    }

    public void transferir(double valor, Conta contaOrigem, Conta contaDestino) {
        if (contaOrigem.getSaldo() >= valor && valor > 0) {
            contaOrigem.sacar(valor);
            contaDestino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " realizada com sucesso da conta " + contaOrigem.getNumero() + " para a conta " + contaDestino.getNumero());
        } else {
            throw new IllegalArgumentException("Saldo insuficiente ou valor inválido para transferência.");
        }
    }
}
