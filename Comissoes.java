import java.util.ArrayList;
import java.util.Scanner;

public class Comissoes {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<Double> vendas = new ArrayList<>();
        int[] contadores = new int[9];

        while (true) {
            System.out.print("Digite o valor das vendas do vendedor (ou -1 para encerrar): ");
            double valor = ler.nextDouble();
            if (valor == -1) {
                break;
            }
            vendas.add(valor);
        }

        for (double venda : vendas) {
            double salario = 200 + (venda * 0.09);

            if (salario >= 200 && salario < 300) contadores[0]++;
            else if (salario < 400) contadores[1]++;
            else if (salario < 500) contadores[2]++;
            else if (salario < 600) contadores[3]++;
            else if (salario < 700) contadores[4]++;
            else if (salario < 800) contadores[5]++;
            else if (salario < 900) contadores[6]++;
            else if (salario < 1000) contadores[7]++;
            else contadores[8]++;
        }

        System.out.println("\nDistribuição dos salários:");
        System.out.println("$200 - $299 : " + contadores[0]);
        System.out.println("$300 - $399 : " + contadores[1]);
        System.out.println("$400 - $499 : " + contadores[2]);
        System.out.println("$500 - $599 : " + contadores[3]);
        System.out.println("$600 - $699 : " + contadores[4]);
        System.out.println("$700 - $799 : " + contadores[5]);
        System.out.println("$800 - $899 : " + contadores[6]);
        System.out.println("$900 - $999 : " + contadores[7]);
        System.out.println("$1000 em diante : " + contadores[8]);

        System.out.println("\nPrograma encerrado.");
    }
}
