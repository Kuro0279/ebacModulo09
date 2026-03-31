import java.util.Scanner;

public class repeticao {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira seu nome:");
        String nome = input.nextLine();
        int nomeLetras = nome.length();
        if (nomeLetras > 6) {
            for (int n1 = nomeLetras; n1 > 1; n1--) {
                System.out.println(nome);
            }
        }

        System.out.println("Insira um número para contar de forma regressiva até 1 e de forma progressiva até ele:");
        int numero = input.nextInt();
        for (int n1 = numero; n1 >= 0; n1--) {
            System.out.println(n1);
        }

        for (int n2 = 0; n2 < numero; n2++) {
            System.out.println(n2);
        }
    }
}
