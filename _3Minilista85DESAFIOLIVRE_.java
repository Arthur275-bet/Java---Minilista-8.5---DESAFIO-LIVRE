import java.util.Arrays;
import java.util.Scanner;
import java.util.Arrays;

public class _3Minilista85DESAFIOLIVRE_ {

            public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

                while (true) {
                    double[] notas = new double[3];

                    System.out.print("Digite a primeira nota: ");
                    notas[0] = sc.nextDouble();

                    if (notas[0] < 0) break;

                    System.out.print("Digite a segunda nota: ");
                    notas[1] = sc.nextDouble();

                    System.out.print("Digite a terceira nota: ");
                    notas[2] = sc.nextDouble();

                    Arrays.sort(notas); // ordena

                    double media = (notas[2] * 5 + notas[1] * 3 + notas[0] * 2) / 10;

                    if (media >= 7 && notas[0] >= 4) {
                        System.out.println("Aprovado Especial");
                    } else {
                        System.out.println("Não se qualificou");
                    }
                }
            }
        }
