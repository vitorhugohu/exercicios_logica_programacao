import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a sua primeira nota: ");
        double nota1 = teclado.nextDouble();

        System.out.print("Digite a sua segunda nota: ");
        double nota2 = teclado.nextDouble();

        System.out.print("Digite a sua terceira nota: ");
        double nota3 = teclado.nextDouble();

        double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("A sua média é " + media);

        teclado.close();
    }
}
