import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite um valor: ");
        double valor = teclado.nextDouble();

        double reajuste = ( valor * 5 / 100 ) + valor;

        System.out.println("O valor de " + valor + " com o reajuste de 5% ficou " + reajuste);

        teclado.close();
    }
}
