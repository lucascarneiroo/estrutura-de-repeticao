import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = input.nextLine();
        System.out.println("Digite um número positivo: ");
        int numero = input.nextInt();

        //CRESCENTE
        System.out.println("Ordem Crescente: ");
        for (int n1 = 0; n1 <= numero; n1++) {

            System.out.println(n1);
        }
        System.out.println("Ordem Decrescente: ");
        for (int n1 = numero; n1 >= 0; n1--) {
            System.out.println(n1);
        }

        int tamanho = nome.length();

        if (tamanho > 6) {
            for (int i = 0; i < tamanho; i++) {
                System.out.println(nome);
            }
        } else {
            System.out.println(nome);
        }
    }
}


