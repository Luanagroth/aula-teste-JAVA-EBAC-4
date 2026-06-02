import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero para calcular a tabuada: ");
        int numero = scanner.nextInt();

        int contador = 1;
        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        }

        int opcao;
        do {
            System.out.println("\nMenu de opcoes:");
            System.out.println("Opcao 1: Continuar");
            System.out.println("Opcao 2: Sair");
            System.out.print("Escolha uma opcao: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Escreva uma palavra ou frase: ");
                String frase = scanner.nextLine();
                System.out.println(frase);
            } else if (opcao == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            } else {
                System.out.println("Opcao invalida. Escolha 1 para continuar ou 2 para sair.");
            }
        } while (opcao != 2);

        scanner.close();
    }
}
