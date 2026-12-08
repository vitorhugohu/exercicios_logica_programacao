import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        int a = teclado.nextInt();

        System.out.print("Digite o valor de B: ");
        int b = teclado.nextInt();

        int quociente = a / b;
        int resto = a % b;

        System.out.println("O quociente da divisão de A por B é: " + quociente + " e o resto é: " + resto);
        teclado.close();
    }
}
