import java.util.Scanner;

public class _4Milista84DESAFIOLIVRE_ {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.print("Digite o consumo (m³): ");
                int consumo = sc.nextInt();

                if (consumo == 0) break;

                double valor;

                if (consumo <= 15) {
                    valor = 35.0;
                } else if (consumo <= 30) {
                    valor = 35.0 + (consumo - 15) * 4.5;
                } else {
                    valor = 35.0 + (15 * 4.5) + (consumo - 30) * 7.0;
                }

                System.out.println("Valor da conta: R$ " + valor);
            }
        }
    }
