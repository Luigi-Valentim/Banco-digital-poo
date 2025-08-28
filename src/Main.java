public class Main {
    public static void main(String[] args) throws Exception {
         Cliente venilton = new Cliente();
        venilton.setNome("Venilton");

        Conta cc = new ContaCorrente(venilton);
        ContaPoupanca poupanca = new ContaPoupanca(venilton);

        // Operações
        cc.depositar(100);
        cc.sacar(50);
        cc.transferir(40, poupanca);
        cc.sacar(30); // Vai falhar, saldo insuficiente

        // Rendimento na poupança (5%)
        poupanca.renderJuros(0.05);

        // Extratos
        cc.imprimirExtrato();
        System.out.println();
        poupanca.imprimirExtrato();
    }
}
    

