import java.util.Arrays;

public class TesteCalculadoraVetores {
    public static void main(String[] args) {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {4.0, 5.0, 6.0};
        double[] vCurto = {7.0, 8.0};

        System.out.println("Vetor 1: " + Arrays.toString(v1));
        System.out.println("Vetor 2: " + Arrays.toString(v2));

        // Operações normais
        double[] resultadoSoma = VetorUtils.soma(v1, v2);
        System.out.println("Soma: " + Arrays.toString(resultadoSoma));

        double[] resultadoSub = VetorUtils.subtracao(v1, v2);
        System.out.println("Subtração: " + Arrays.toString(resultadoSub));

        double resultadoEscalar = VetorUtils.produtoEscalar(v1, v2);
        System.out.println("Produto Escalar: " + resultadoEscalar);

        // Testando a validação de erro
        System.out.println("\nTestando exceção com vetores de tamanhos diferentes...");
        try {
            VetorUtils.soma(v1, vCurto);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao tentar somar vetores: " + e.getMessage());
        }
    }
}
