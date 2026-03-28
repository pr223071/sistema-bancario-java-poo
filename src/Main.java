import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TipoConta conta = new TipoConta();

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Mostrar Saldo");
            System.out.println("5 - Aplicar Rendimento");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();

            switch(opcao) {

                case 1:
                    conta.receberDadosDaConta(); // dados da conta
                    conta.escolherTipo();        // tipo de conta
                    break;

                case 2:
                    System.out.print("Valor para depositar: ");
                    double dep = sc.nextDouble();
                    conta.depositarDinheiro(dep);
                    break;

                case 3:
                    System.out.print("Valor para sacar: ");
                    double saque = sc.nextDouble();
                    conta.sacarDinheiro(saque);
                    break;

                case 4:
                    conta.mostrarSaldo();
                    break;

                case 5:
                    conta.aplicarRendimento();
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while(opcao != 0);
    }
}