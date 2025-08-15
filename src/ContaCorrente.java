public class ContaCorrente extends Conta {
    private final double limite;

    public ContaCorrente(int numero, int agencia, Cliente cliente, double limite) {
        super(numero, agencia, cliente);
        this.limite = limite;
    }

    public void aplicarTarifa() {
        double tarifa = 5.0; // Exemplo de tarifa fixa
        if (saldo + limite >= tarifa) {
            saldo -= tarifa;
            System.out.println("Tarifa de R$ " + tarifa + " aplicada na conta corrente " + getNumero());
        } else {
            throw new IllegalArgumentException("Saldo insuficiente para aplicar a tarifa.");
        }
    }
}
