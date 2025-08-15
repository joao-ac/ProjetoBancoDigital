public class ContaPoupanca extends Conta {
    private final double rendimentoMensal;

    public ContaPoupanca(int numero, int agencia, Cliente cliente, double rendimentoMensal) {
        super(numero, agencia, cliente);
        this.rendimentoMensal = rendimentoMensal;
    }

    public void renderJuros() {
        double juros = saldo * (rendimentoMensal / 100);
        this.saldo += juros;
        System.out.println("Rendimento de R$ " + juros + " aplicado na conta poupança " + getNumero());
    }
}
