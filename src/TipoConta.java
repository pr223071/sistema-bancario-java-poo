import java.util.Scanner;

public class TipoConta extends dadosDaConta {

    public int tipo; // 1 = corrente | 2 = poupanca
    public boolean usaCheque;
    public double rendimento;

    Scanner sc = new Scanner(System.in);

    public void escolherTipo() {

        System.out.println("Escolha o tipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupanca");
        tipo = sc.nextInt();

        if (tipo == 1) {
            System.out.print("Usa cheque? (1-Sim / 0-Nao): ");
            int op = sc.nextInt();
            usaCheque = (op == 1);

        } else if (tipo == 2) {
            System.out.print("Informe o rendimento (%): ");
            rendimento = sc.nextDouble();
        } else {
            System.out.println("Tipo invalido!");
        }
    }

    public void aplicarRendimento() {
        if (tipo == 2) {
            saldoAtual += saldoAtual * (rendimento / 100);
            System.out.println("Rendimento aplicado!");
        } else {
            System.out.println("Conta nao e poupanca!");
        }
    }


}