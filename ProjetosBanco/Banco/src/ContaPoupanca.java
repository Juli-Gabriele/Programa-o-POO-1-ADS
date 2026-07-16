public class ContaPoupanca extends Conta {
    private double percentualRendimento;

    public ContaPoupanca(String numero, String agencia, double percentualRendimento) {
        super(numero, agencia);
        this.percentualRendimento = percentualRendimento;
    }

    public void aplicarJuros() {
        double juros = this.saldo * percentualRendimento;
        this.depositar(juros); // Reutiliza o depósito para registrar a transação
    }

    @Override
    public boolean sacar(double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            this.transacoes.add(new Transacao("SAQUE CP", valor, this.saldo));
            return true;
        }
        return false;
    }
}