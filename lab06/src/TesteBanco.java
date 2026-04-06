public class TesteBanco {
    public static void main(String[] args) {
        // 1. Criando contas (Instanciação)
        ContaBancaria c1 = new ContaBancaria(101, "Joao");
        ContaBancaria c2 = new ContaBancaria(102, "Maria");

        // 2. Operações individuais
        c1.depositar(100.0);
        c1.sacar(50.0); // Vai tirar 50 + 1.50 de taxa

        c2.depositar(200.0);
        c2.sacar(300.0); // Deve dar erro de saldo insuficiente

        // 3. Exibindo dados de cada uma
        c1.exibirDados();
        c2.exibirDados();

        // 4. Usando métodos Estáticos (Chamamos pelo nome da CLASSE)
        System.out.println("\n--- Informações do Sistema ---");
        System.out.println("Total de contas no banco: " + ContaBancaria.getTotalContas());

        // Simulando rendimento sem mexer nas contas
        double rendimento = ContaBancaria.simularRendimento(1000.0, 5.0);
        System.out.println("Simulação: R$1000 renderiam R$" + rendimento + " a 5%");

        // Mudando a taxa para todos
        ContaBancaria.ajustarTaxa(2.00);
        c1.sacar(10.0); // Agora vai cobrar 2.00 de taxa automaticamente
    }
}
