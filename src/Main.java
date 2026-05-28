import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Localizador de Extremos ===");
        System.out.print("Informe o tamanho do vetor: ");

        int tamanho = scanner.nextInt();

        while (tamanho <= 0) {
            System.out.print("O tamanho deve ser maior que zero. Informe novamente: ");
            tamanho = scanner.nextInt();
        }

        int[] vetor = new int[tamanho];
        preencherVetorAleatorio(vetor);
        imprimirVetor(vetor);
        analisarVetor(vetor);

        scanner.close();
    }

    private static void preencherVetorAleatorio(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = (int) (Math.random() * 101); // numeros inteiros de 0 a 100
        }
    }

    private static void imprimirVetor(int[] vetor) {
        System.out.println("\nValores gerados:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();
    }

    private static void analisarVetor(int[] vetor) {
        int maior = vetor[0];
        int menor = vetor[0];
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] > maior) {
                maior = vetor[i];
            }

            if (vetor[i] < menor) {
                menor = vetor[i];
            }

            soma += vetor[i];
        }

        double media = (double) soma / vetor.length;

        System.out.println("\nResultado:");
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        System.out.printf("Media aritmetica: %.2f%n", media);
    }
}
