//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Esse é o Screen Match");

        System.out.println("Filme: Top Gun: Maverick");

        int anoDeLncamento = 2022;
        System.out.println("Anoe de lançamento: " + anoDeLncamento);
        boolean incluidoNoPlano = false;
        double notaDoFilme = 8.1;

        double media = (9.8 + 6.3 + 8.0) / 3;

        System.out.println(media);
        System.out.printf("%.2f\n", media);

        String sinopse;

        sinopse =
                """
               Filme Top Gun 
               Filme de aventura com galâ dos anos 80
               muito bom!
               Ano de lançamento %d   
                """ .formatted(anoDeLncamento);

        System.out.print(sinopse);

        int clasificacao;
        clasificacao = (int) media / 2;

        System.out.println(clasificacao);



    }
}