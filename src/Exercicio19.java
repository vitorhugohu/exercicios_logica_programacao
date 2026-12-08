import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o um número: ");
        int numero = teclado.nextInt();

        for (int i = 0; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + numero * i);
        }

        teclado.close();
    }
}
