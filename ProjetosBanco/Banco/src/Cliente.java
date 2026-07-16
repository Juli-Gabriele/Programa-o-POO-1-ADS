import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nomeCompleto;
    private String cpfCnpj;
    private String endereco;
    private List<Conta> contas;

    public Cliente(String nomeCompleto, String cpfCnpj, String endereco) {
        this.nomeCompleto = nomeCompleto;
        this.cpfCnpj = cpfCnpj;
        this.endereco = endereco;
        this.contas = new ArrayList<>();
    }

    public void vincularNovaConta(Conta conta) {
        this.contas.add(conta);
    }

    public void atualizarCadastro(String novoEndereco) {
        this.endereco = novoEndereco;
    }
}