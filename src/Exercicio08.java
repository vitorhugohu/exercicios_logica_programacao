import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        int num1 = teclado.nextInt();

        System.out.print("Digite o segundo valor: ");
        int num2 = teclado.nextInt();

        System.out.print("Digite o terceiro valor: ");
        int num3 = teclado.nextInt();

        Integer[] numeros = {num1, num2, num3};
        Arrays.sort(numeros, Collections.reverseOrder());
        System.out.println("Os números ordenados em ordem decrescente fica: " + Arrays.toString(numeros));
        
    }
}
