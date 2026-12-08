import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o seu peso: ");
        double peso = teclado.nextDouble();

        System.out.print("Digite a sua altura ");
        double altura = teclado.nextDouble();

        double imc = peso / (altura * altura);

        if(imc < 18.5) {
            System.out.println("Abaixo do peso");
        }else if(imc <= 24.9) {
            System.out.println("Peso ideal (parabéns)");
        }else if(imc <= 29.9) {
            System.out.println("Levemente acima do peso");
        }else if(imc <= 34.9) {
            System.out.println("Obesidade grau 1");
        }else if(imc <= 39.9) {
            System.out.println("Obesidade grau 2 (severa)");
        }else {
            System.out.println("Obesidade grau 3 (mórbida)");
        }

        teclado.close();
    }
}
