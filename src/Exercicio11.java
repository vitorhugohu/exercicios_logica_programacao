import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = teclado.nextLine();

        System.out.print("Digite a sua primeira nota: ");
        double nota1 = teclado.nextDouble();

        System.out.print("Digite a sua segunda nota: ");
        double nota2 = teclado.nextDouble();

        System.out.print("Digite a sua terceira nota: ");
        double nota3 = teclado.nextDouble();

        System.out.print("Digite a sua quarta: ");
        double nota4 = teclado.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        if(media >= 7) {
            System.out.println("A média do(a) " + nome + " é " + media + " ,logo você está aprovado(a)");
        }else { 
            System.out.println("A média do(a) " + nome + " é " + media + ", logo você está reprovado(a)");
        }

        teclado.close();
    }
}
