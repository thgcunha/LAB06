public class ContaBancaria {
    // Atributos de Instância (Cada conta tem o seu)
    public int numero;
    public String titular;
    public double saldo;

    // Atributos Estáticos (Compartilhados por todas as contas)
    public static int totalContas = 0;
    public static double taxaOperacao = 1.50; // Taxa fixa para todos

    // Construtor
    public ContaBancaria(int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0; // Começa zerada
        totalContas++;    // Sempre que der "new", aumenta o contador geral
    }

    // --- MÉTODOS DE INSTÂNCIA (Ações da SUA conta) ---

    public void depositar(double valor) {
        this.saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado.");
    }

    public void sacar(double valor) {
        double valorTotal = valor + taxaOperacao; // Valor do saque + a taxa do banco
        if (this.saldo >= valorTotal) {
            this.saldo -= valorTotal;
            System.out.println("Saque de R$" + valor + " realizado (Taxa: R$" + taxaOperacao + ").");
        } else {
            System.out.println("ERRO: Saldo insuficiente para sacar R$" + valor + " + taxa.");
        }
    }

    public void exibirDados() {
        System.out.println("Conta: " + numero + " | Titular: " + titular + " | Saldo: R$" + saldo);
    }

    // --- MÉTODOS ESTÁTICOS (Ações do BANCO) ---

    public static int getTotalContas() {
        return totalContas;
    }

    public static void ajustarTaxa(double novaTaxa) {
        taxaOperacao = novaTaxa; // Muda a taxa para TODO MUNDO ao mesmo tempo
        System.out.println("Nova taxa bancária definida: R$" + taxaOperacao);
    }

    // Simula quanto um valor renderia (não mexe no saldo de ninguém)
    public static double simularRendimento(double valor, double porcentagem) {
        return valor + (valor * (porcentagem / 100));
    }
}