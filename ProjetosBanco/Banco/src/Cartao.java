public class Cartao {
    protected String numero;
    protected String bandeira;
    protected String cvv;
    protected String senha;
    protected Conta conta;

    public Cartao(String numero, String bandeira, String cvv, String senha, Conta conta) {
        this.numero = numero;
        this.bandeira = bandeira;
        this.cvv = cvv;
        this.senha = criptografar(senha);
        this.conta = conta;
    }

    public boolean processarPagamento(double valor, String senhaInformada) {
        if (validarSenha(senhaInformada)) {
            return conta.sacar(valor);
        }
        return false;
    }

    public boolean alterarSenha(String senhaAntiga, String senhaNova) {
        if (validarSenha(senhaAntiga)) {
            this.senha = criptografar(senhaNova);
            return true;
        }
        return false;
    }

    protected String criptografar(String senha) {
        return Integer.toHexString(senha.hashCode());
    }

    protected boolean validarSenha(String senhaInformada) {
        return this.senha.equals(criptografar(senhaInformada));
    }
}

// Subclasse para Crédito
class CartaoCredito extends Cartao {
    private double limiteTotal;
    private double faturaAtual;

    public CartaoCredito(String numero, String bandeira, String cvv, String senha, Conta conta, double limiteTotal) {
        super(numero, bandeira, cvv, senha, conta);
        this.limiteTotal = limiteTotal;
        this.faturaAtual = 0.0;
    }

    @Override
    public boolean processarPagamento(double valor, String senhaInformada) {
        if (validarSenha(senhaInformada) && (faturaAtual + valor <= limiteTotal)) {
            this.faturaAtual += valor;
            return true;
        }
        return false;
    }

    public void ajustarLimite(double novoLimite, boolean bomScore) {
        if (bomScore) this.limiteTotal = novoLimite;
    }
}