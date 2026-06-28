import java.util.Scanner;

public class DesafioBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldoInicial = 2500.00;
        int opcao = 0;


        String dadosIniciais = """
                **************************************************************************
                Dados iniciais do cliente:
                Nome:               Tiago Held
                Tipo de conta:      Corrente
                Saldo inicial:      %.2f      
                **************************************************************************
                """.formatted(saldoInicial);

        String menu = """
                Operaçoes
                
                1 - Consultar saldos
                2 - Receber valor
                3 - Transferir valor
                4 - Sair
                """;

        System.out.println(dadosIniciais);


        while (opcao != 4) {
            System.out.println(menu);
            System.out.println("Digite a opção desejada:");
            opcao = sc.nextInt();
            switch (opcao) {
                case 1:
                    consultarSaldo(saldoInicial);
                    break;
                case 2:
                    saldoInicial = receberValor(saldoInicial, sc);
                    break;
                case 3:
                    saldoInicial = transferir(saldoInicial, sc);
                    break;
                case 4:
                    System.out.println("Bye!!!");
                    break;
                default:
                    System.out.println("OPção invalida");
            }

        }

    }

    private static void consultarSaldo(double saldo){
        System.out.printf("Saldo atual %.2f\n\n", saldo);

    }

    private static double receberValor(double saldo, Scanner sc) {
        System.out.println("Informe o valor a receber");
        double valorDigitado =sc.nextDouble();
        if (valorDigitado <= 0) {
            System.out.println("Informe um valor valido");
            return saldo;
        }
        saldo += valorDigitado;
        System.out.println("Saldo atualizado R$" + saldo);
        return saldo;
    }

    private static double transferir(double saldo, Scanner sc) {
        System.out.println("Informe o valor a ser transferido");
        double valorDigitado = sc.nextDouble();
        if (valorDigitado <= 0) {
            System.out.println("Informe um valor valido");
            return saldo;
        }
        if (saldo < valorDigitado) {
            System.out.println("Saldo Insuficiente");
            return saldo;
        }
        saldo -= valorDigitado;
        System.out.println("Saldo atualizado R$" + saldo);
        return saldo;
    }




}
