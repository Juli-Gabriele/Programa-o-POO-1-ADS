import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    protected String numero;
    protected String agencia;
    protected double saldo;
    protected List<Transacao> transacoes;

    public Conta(String numero, String agencia) {
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = 0.0;
        this.transacoes = new ArrayList<>();
    }

    public void depositar(double valor) {
        this.saldo += valor;
        this.transacoes.add(new Transacao("DEPÓSITO", valor, this.saldo));
    }

    public abstract boolean sacar(double valor);

    public boolean transferir(double valor, Conta destino) {
        if (this.sacar(valor)) {
            destino.depositar(valor);
            return true;
        }
        return false;
    }

    public List<Transacao> gerarExtrato(LocalDateTime inicio, LocalDateTime fim) {
        List<Transacao> filtradas = new ArrayList<>();
        for (Transacao t : transacoes) {
            if (!t.getDataHora().isBefore(inicio) && !t.getDataHora().isAfter(fim)) {
                filtradas.add(t);
            }
        }
        return filtradas;
    }

    public double getSaldo() { return saldo; }
}