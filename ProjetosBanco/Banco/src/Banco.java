
import java.time.LocalDateTime;

public class Banco {

    public static void main(String[] args) {

        // Criando cliente
        Cliente cliente = new Cliente(
                "Lucas Cunha",
                "123.456.789-00",
                "Rua A, 123"
        );

        // Criando contas
        ContaCorrente cc = new ContaCorrente("001", "0001", 500);
        ContaPoupanca cp = new ContaPoupanca("002", "0001", 0.02);

        // Vinculando contas ao cliente
        cliente.vincularNovaConta(cc);
        cliente.vincularNovaConta(cp);

        // =========================
        // Testando Conta Corrente
        // =========================
        System.out.println("=== CONTA CORRENTE ===");

        cc.depositar(1000);
        System.out.println("Saldo após depósito: " + cc.getSaldo());

        cc.sacar(1200); // usa limite
        System.out.println("Saldo após saque com limite: " + cc.getSaldo());

        cc.debitarTaxaManutencao(20);
        System.out.println("Saldo após taxa: " + cc.getSaldo());


        // =========================
        // Testando Conta Poupança
        // =========================
        System.out.println("\n=== CONTA POUPANÇA ===");

        cp.depositar(2000);
        System.out.println("Saldo após depósito: " + cp.getSaldo());

        cp.aplicarJuros();
        System.out.println("Saldo após juros: " + cp.getSaldo());


        // =========================
        // Testando Transferência
        // =========================
        System.out.println("\n=== TRANSFERÊNCIA ===");

        boolean transferiu = cc.transferir(200, cp);

        if (transferiu) {
            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Falha na transferência.");
        }

        System.out.println("Saldo CC: " + cc.getSaldo());
        System.out.println("Saldo CP: " + cp.getSaldo());


        // =========================
        // Testando Extrato
        // =========================
        System.out.println("\n=== EXTRATO CONTA CORRENTE ===");

        LocalDateTime inicio = LocalDateTime.now().minusDays(1);
        LocalDateTime fim = LocalDateTime.now().plusDays(1);

        for (Transacao t : cc.gerarExtrato(inicio, fim)) {
            System.out.println(t);
        }


        // =========================
        // Atualização de cadastro
        // =========================
        cliente.atualizarCadastro("Rua B, 456");
        System.out.println("\nCadastro atualizado com sucesso!");

        // =========================
        // Cartão de Débito
        // =========================
        System.out.println("\n=== CARTÃO DE DÉBITO ===");

        Cartao cartaoDebito = new Cartao(
                "1111 2222 3333 4444",
                "VISA",
                "123",
                "1234",
                cc
        );

        boolean pagamentoDebito = cartaoDebito.processarPagamento(200, "1234");

        if (pagamentoDebito) {
            System.out.println("Pagamento no débito aprovado!");
        } else {
            System.out.println("Pagamento no débito recusado!");
        }

        System.out.println("Saldo CC após débito: " + cc.getSaldo());

        // Teste senha incorreta
        boolean pagamentoErro = cartaoDebito.processarPagamento(100, "9999");
        System.out.println("Pagamento com senha errada: " + pagamentoErro);


        // =========================
        // Alteração de senha
        // =========================
        System.out.println("\n=== ALTERAÇÃO DE SENHA ===");

        boolean senhaAlterada = cartaoDebito.alterarSenha("1234", "4321");

        System.out.println("Senha alterada: " + senhaAlterada);

        // Testando com nova senha
        boolean pagamentoNovaSenha = cartaoDebito.processarPagamento(50, "4321");
        System.out.println("Pagamento com nova senha: " + pagamentoNovaSenha);


        // =========================
        // Cartão de Crédito
        // =========================
        System.out.println("\n=== CARTÃO DE CRÉDITO ===");

        CartaoCredito cartaoCredito = new CartaoCredito(
                "5555 6666 7777 8888",
                "MASTERCARD",
                "456",
                "9999",
                cc,
                1000 // limite
        );

        boolean compraCredito1 = cartaoCredito.processarPagamento(300, "9999");
        System.out.println("Compra 1 aprovada: " + compraCredito1);

        boolean compraCredito2 = cartaoCredito.processarPagamento(800, "9999");
        System.out.println("Compra 2 (excede limite) aprovada: " + compraCredito2);


        // =========================
        // Ajuste de limite
        // =========================
        System.out.println("\n=== AJUSTE DE LIMITE ===");

        cartaoCredito.ajustarLimite(2000, true); // cliente com bom score

        boolean compraCredito3 = cartaoCredito.processarPagamento(800, "9999");
        System.out.println("Compra após aumento de limite: " + compraCredito3);


        // =========================
        // Resumo final
        // =========================
        System.out.println("\n=== RESUMO FINAL ===");
        System.out.println("Saldo Conta Corrente: " + cc.getSaldo());
        System.out.println("Saldo Conta Poupança: " + cp.getSaldo());
    }
}