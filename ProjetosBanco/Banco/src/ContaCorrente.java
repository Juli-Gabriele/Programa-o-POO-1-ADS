public class ContaCorrente extends Conta {
    private double limiteCredito;

    public ContaCorrente(String numero, String agencia, double limiteCredito) {
        super(numero, agencia);
        this.limiteCredito = limiteCredito;
    }

    @Override
    public boolean sacar(double valor) {
        if (this.saldo + limiteCredito >= valor) {
            this.saldo -= valor;
            this.transacoes.add(new Transacao("SAQUE CC", valor, this.saldo));
            return true;
        }
        return false;
    }

    public void debitarTaxaManutencao(double taxa) {
        this.saldo -= taxa;
        this.transacoes.add(new Transacao("TAXA MANUT.", taxa, this.saldo));
    }
}