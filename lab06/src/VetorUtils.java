import java.util.Arrays;

public class VetorUtils {

    // Construtor privado impede que alguém dê "new VetorUtils()"
    private VetorUtils() {}

    public static double[] soma(double[] vetorA, double[] vetorB) {
        validarTamanho(vetorA, vetorB);
        double[] resultado = new double[vetorA.length];
        for (int i = 0; i < vetorA.length; i++) {
            resultado[i] = vetorA[i] + vetorB[i];
        }
        return resultado;
    }

    public static double[] subtracao(double[] vetorA, double[] vetorB) {
        validarTamanho(vetorA, vetorB);
        double[] resultado = new double[vetorA.length];
        for (int i = 0; i < vetorA.length; i++) {
            resultado[i] = vetorA[i] - vetorB[i];
        }
        return resultado;
    }

    public static double produtoEscalar(double[] vetorA, double[] vetorB) {
        validarTamanho(vetorA, vetorB);
        double soma = 0;
        for (int i = 0; i < vetorA.length; i++) {
            soma += vetorA[i] * vetorB[i];
        }
        return soma;
    }

    // Método auxiliar para evitar repetição de código (Clean Code)
    private static void validarTamanho(double[] v1, double[] v2) {
        if (v1.length != v2.length) {
            throw new IllegalArgumentException("Os vetores devem ter o mesmo comprimento.");
        }
    }
}