import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor do lado A: ");
        double a = teclado.nextDouble();

        System.out.print("Digite o valor do lado B: ");
        double b = teclado.nextDouble();

        System.out.print("Digite o valor do lado C: ");
        double c = teclado.nextDouble();

        boolean condicaoExistencia = a < b + c
                && b < a + c
                && c < a + b;

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Os valores informados são inválidos.");

        } else if (condicaoExistencia) {

            if (a == b && b == c) {
                System.out.println("Esse triângulo existe e é equilátero");

            } else if (a == b || a == c || b == c) {
                System.out.println("Esse triângulo existe e é isósceles");

            } else {
                System.out.println("Esse triângulo existe e é escaleno");
            }

        } else {
            System.out.println("Esse triângulo não existe");
        }

        teclado.close();
    }
}
