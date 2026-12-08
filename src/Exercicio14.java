import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digete o valor de A: ");
        String a = teclado.nextLine();

        System.out.print("Digete o valor de B: ");
        String b = teclado.nextLine();

        String temporario = a;

        a = b;
        b = temporario;

        System.out.println("O valor de A é: " + a + " o valor de B é: " + b);
        teclado.close();
    }
}
