import java.util.Scanner;

public class _5Milista85DESAFIOLIVRE_ {

    public class Populacao {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            double cidadeA = 50000;
            double cidadeB = 150000;

            System.out.print("Digite a taxa de crescimento da cidade A (%): ");
            double taxaA = sc.nextDouble() / 100;

            int anos = 0;

            while (cidadeA < cidadeB) {
                cidadeA += cidadeA * taxaA;
                cidadeB += cidadeB * 0.015;

                anos++;

                if ((Math.abs(cidadeB - cidadeA) < 10000) || (anos % 5 == 0)) {
                    System.out.println("Atenção: Cidades se aproximando em tamanho!");
                }
            }

            System.out.println("Cidade A ultrapassou B em " + anos + " anos.");
        }
    }
}
