import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite seu filme favorito: ");
        String filme = sc.nextLine();
        System.out.print("Qual o ano de lancamento? ");
        int anoDeLancamento = sc.nextInt();
        System.out.println("Diga sua avaliação para o filme: ");
        double avaliocao = sc.nextDouble();

        System.out.println(filme);
        System.out.println(anoDeLancamento);
        System.out.println(avaliocao);
    }
}
