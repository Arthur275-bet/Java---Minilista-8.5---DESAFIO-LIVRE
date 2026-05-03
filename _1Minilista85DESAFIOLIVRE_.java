import java.util.Scanner;

public class _1Minilista85DESAFIOLIVRE_ {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Digite um número inteiro positivo: ");
            int n = sc.nextInt();

            int passos = 0;

            while (n != 1) {
                if (n % 2 == 0) {
                    n = n / 2;
                } else {
                    n = 3 * n + 1;
                }
                passos++;
            }

            System.out.println("Quantidade de passos: " + passos);
        }
    }
