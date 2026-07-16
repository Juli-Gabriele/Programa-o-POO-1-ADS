import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transacao {
    private LocalDateTime dataHora;
    private String tipo;
    private double valor;
    private double saldoResultante;

    public Transacao(String tipo, double valor, double saldoResultante) {
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.valor = valor;
        this.saldoResultante = saldoResultante;
    }

    public LocalDateTime getDataHora() { return dataHora; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("[%s] %-15s | Valor: R$ %8.2f | Saldo: R$ %8.2f",
                dataHora.format(fmt), tipo, valor, saldoResultante);
    }
}