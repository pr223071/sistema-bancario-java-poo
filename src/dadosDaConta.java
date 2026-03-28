import java.util.Scanner;

public class dadosDaConta {

    Scanner scanner = new Scanner(System.in);
    public int numeroConta;
    public String nomeDoCliente;
    double saldoAtual;


    public void receberDadosDaConta(){
        System.out.println("informe o numero da conta:\t");
        this.numeroConta = scanner.nextInt();
        scanner.nextLine();
        System.out.println("informe o nome do cliente:\t" );
       this.nomeDoCliente= scanner.nextLine();
        System.out.println("informe o saldo da conta:\t");
        this.saldoAtual = scanner.nextDouble();
    }

    public double sacarDinheiro(double saldoAtual){

        this.saldoAtual -= saldoAtual;
        return saldoAtual;
    }

    public double depositarDinheiro (double saldoAtual){
        this.saldoAtual += saldoAtual;
        return saldoAtual;
    }

    public double mostrarSaldo(){

        System.out.println();
        System.out.println("Saldo atual: " + this.saldoAtual);
        return saldoAtual;
    }



}

