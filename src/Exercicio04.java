import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = teclado.nextInt();

        int sucessor = num + 1;
        int antecessor = num - 1;

        System.out.println("O sucessor do número " + num + " é " + sucessor);
        System.out.println("O antecessor do número " + num + " é " + antecessor);
        teclado.close();
    }
}
