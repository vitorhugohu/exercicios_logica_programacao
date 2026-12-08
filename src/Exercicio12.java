
import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o valor do produto: ");
        double valor = teclado.nextDouble();

        System.out.println("\nEscolha a forma de pagamento:");
        System.out.println("1 - À vista em dinheiro ou Pix");
        System.out.println("2 - À vista no cartão de crédito");
        System.out.println("3 - Parcelado em duas vezes");
        System.out.println("4 - Parcelado em três vezes ou mais");

        System.out.print("Forma de pagamento: ");
        int formaPagamento = teclado.nextInt();

        switch (formaPagamento) {
            case 1:
                valor = valor - (valor * 15 / 100);
                break;

            case 2:
                valor = valor - (valor * 10 / 100);
                break;

            case 3:
                break;

            case 4:
                valor = valor + (valor * 10 / 100);
                break;

            default:
                System.out.println("Opção inválida!");
                teclado.close();
                return;
        }

        System.out.printf("Valor final: R$ %.2f%n", valor);

        teclado.close();
    }
}
