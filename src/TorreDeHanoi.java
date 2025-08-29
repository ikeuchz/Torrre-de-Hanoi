import java.util.Scanner;

public class TorreDeHanoi {

    private static int movimentos = 0;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        char opcao;

        do {
            System.out.print("Digite o número de discos: ");
            int numDiscos = entrada.nextInt();
            movimentos = 0;

            long inicio = System.currentTimeMillis();
            moverDiscos(numDiscos, 'A', 'B', 'C');
            long fim = System.currentTimeMillis();

            int segundos = (int) ((fim - inicio) / 1000);
            int minutos = segundos / 60;
            segundos = segundos % 60;
            int milissegundos = (int) (fim - inicio) % 1000;


            long formula = (long) Math.pow(2, numDiscos) - 1;

            System.out.printf("Tempo gasto: %02d:%02d.%03d%n", minutos, segundos, milissegundos);
            System.out.printf("Movimentos realizados (recursão): %d%n", movimentos);
            System.out.printf("Movimentos mínimos pela fórmula (2^n - 1): %d%n", formula);

            System.out.println("Deseja tentar novamente com outro número de discos? (s/n)");
            opcao = entrada.next().toLowerCase().charAt(0);
            System.out.println(opcao);
        } while (opcao == 's');

        entrada.close();
        System.out.println("Programa finalizado.");
    }

    private static void moverDiscos(int numDiscos, char torreOrigem, char torreAuxiliar, char torreDestino) {
        if (numDiscos == 1) {
            System.out.printf("Mover disco 1 da torre %c para a torre %c%n", torreOrigem, torreDestino);
            movimentos++;
        } else {
            moverDiscos(numDiscos - 1, torreOrigem, torreDestino, torreAuxiliar);
            System.out.printf("Mover disco %d da torre %c para a torre %c%n", numDiscos, torreOrigem, torreDestino);
            movimentos++;
            moverDiscos(numDiscos - 1, torreAuxiliar, torreOrigem, torreDestino);
        }
    }
}

