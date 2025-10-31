import java.util.Scanner;
public class MesesAno {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril","Maio", "Junho", "Julho", "Agosto",
                "Setembro", "Outubro", "Novembro", "Dezembro"};
        double[] temp = new double[12];
        double media = 0;

        for(int i = 0 ; i < meses.length; i++){
            System.out.println("Digite a temperatura de " + meses[i] +": ");
            temp[i] = ler.nextDouble();

            media += temp[i] /12;
        }
        System.out.println("\n___Temperatura dos meses___ \n");
        for(int i = 0 ; i < meses.length; i++){
            System.out.println((i+1)+"_ "+ meses[i] + " a temperatura foi " + temp[i] + "°c ");
        }
        System.out.println("\n___Temperatura media do ano___\n ");
        System.out.printf("%.2f C° foi a media temperatura anual " , media );

    }
}