import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroGerado = new Random().nextInt(100);
        int tentativas = 0;
        int numeroDigitado = 0;

        while (tentativas < 5) {
            System.out.print("Digite um numero entre 0 e 100:");
            numeroDigitado = leitor.nextInt();
            tentativas++;

            if (numeroDigitado == numeroGerado) {
                System.out.println("Parabéns, você acertou o numero em " + tentativas + " tentativas");
                break;
            } else if (numeroDigitado < numeroGerado) {
                System.out.println("O numero digitado é menor que numero gerado.");
            } else {
                System.out.println("O numero digitado é maior que numero gerado.");
            }
        }
        if (tentativas == 5 && numeroDigitado !=numeroGerado) {
            System.out.println("Voce nao conseguiu acertar o numero em 5 tentaivas. O numero secreto é " + numeroGerado);
        }
    }
}
