public class ContaPoupanca extends Conta {
 public ContaPoupanca(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Extrato Conta Poupança ===");
        super.imprimirInfosComuns();
    }

    // Rendimento da poupança
    public void renderJuros(double taxa) {
        if (saldo > 0) {
            double rendimento = saldo * taxa;
            saldo += rendimento;
            historico.add("Rendimento aplicado de " + (taxa * 100) + "%: +R$ " + rendimento);
        } else {
            System.out.println("⚠️ Não há saldo para aplicar rendimento.");
        }
    }
}
