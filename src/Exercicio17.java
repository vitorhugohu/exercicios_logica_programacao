import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite a temperatura em Fahrenheit: ");
        double tempFah = teclado.nextDouble();

        double tempFahEmCelsius = (int) (5 * (tempFah - 32) / 9);

        System.out.println("A temperatura Fahrenheit " + tempFah + " convertida para Celsius fica " + tempFahEmCelsius);

        teclado.close();
    }
}
