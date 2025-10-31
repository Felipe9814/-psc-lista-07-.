import java.util.ArrayList;
import java.util.Scanner;

public class Listas {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();

        double soma = 0;
        double media = 0;
        double nota;

        // Leitura das notas
        while (true) {
            System.out.print("Digite uma nota (ou -1 para encerrar): ");
            nota = ler.nextDouble();
            if (nota == -1) {
                break; // encerra quando for -1
            }
            notas.add(nota);
        }

        // Caso não tenha nenhuma nota
        if (notas.isEmpty()) {
            System.out.println("\nNenhuma nota foi informada.");
            return;
        }

        // Quantidade de notas
        int quantidade = notas.size();

        // Soma das notas
        for (double n : notas) {
            soma += n;
        }

        // Média
        media = soma / quantidade;

        // Exibição dos resultados
        System.out.println("\nQuantidade de valores lidos: " + quantidade);

        System.out.print("Valores informados: ");
        for (double n : notas) {
            System.out.print(n + " ");
        }

        System.out.println("\n\nValores na ordem inversa:");
        for (int i = notas.size() - 1; i >= 0; i--) {
            System.out.println(notas.get(i));
        }

        System.out.println("\nSoma dos valores: " + soma);
        System.out.printf("Média dos valores: %.2f\n", media);

        // Quantos estão acima da média
        int acimaMedia = 0;
        int abaixoSete = 0;
        for (double n : notas) {
            if (n > media) {
                acimaMedia++;
            }
            if (n < 7) {
                abaixoSete++;
            }
        }

        System.out.println("Quantidade de valores acima da média: " + acimaMedia);
        System.out.println("Quantidade de valores abaixo de 7: " + abaixoSete);

        System.out.println("\nPrograma encerrado. Obrigado!");
    }
}
