public class _2Minilista85DESAFIOLIVRE_ {
        public static void main(String[] args) {

            int a = 0, b = 1;
            int soma = 0;

            while (b < 50000) {
                int proximo = a + b;

                if (proximo % 2 != 0 && proximo % 3 == 0) {
                    soma += proximo;
                }

                a = b;
                b = proximo;
            }

            System.out.println("Soma final: " + soma);
        }
    }
