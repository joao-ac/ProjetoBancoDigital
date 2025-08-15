public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco Digital");

        Cliente joao = new Cliente("João Antônio", "12345678900");
        ContaCorrente cc = new ContaCorrente(1, 101, joao, 500);
        ContaPoupanca cp = new ContaPoupanca(2, 101, joao, 0.01);

        joao.adicionarConta(cc);
        joao.adicionarConta(cp);
        banco.adicionarCliente(joao);

        cc.depositar(1000);
        cc.sacar(200);
        cc.transferir(300, cc, cp);

        cp.renderJuros();
    }
}
