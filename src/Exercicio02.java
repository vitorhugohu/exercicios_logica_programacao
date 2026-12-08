import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um número: ");
        double numero = teclado.nextDouble();

        if(numero % 2 == 0 && numero > 0) {
            System.out.println("Esse número par e positivo");
        } else if(numero % 2 == 0 && numero < 0) {
            System.out.println("Esse número par e negativo");
        } else if(numero % 2 != 0 && numero > 0) {
            System.out.println("Esse número ímpar e positivo");
        } else {
            System.out.println("Esse número ímpar e negativo");
        }

        teclado.close();
    }
}
