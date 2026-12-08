import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        final double SALARIO_MINIMO = 1621;

        System.out.print("Digite o seu salário minímo: ");
        double salarioUsuario = teclado.nextDouble();

        int qtdeSalMinQueUsuGanha = (int) (salarioUsuario / SALARIO_MINIMO);

        System.out.println("Você ganha " + qtdeSalMinQueUsuGanha + " salários minímos");

        teclado.close();
    }
}
