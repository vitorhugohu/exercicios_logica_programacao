import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = teclado.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = teclado.nextInt();

        int resultado;

        if(num1 == num2) {
            resultado = num1 + num2;
        } else {
            resultado = num1 * num2;
        }

        System.out.println("O resultado final é: " + resultado);
        teclado.close();
    }
}
