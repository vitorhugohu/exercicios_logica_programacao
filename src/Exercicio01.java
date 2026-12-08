import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        double num1 = teclado.nextDouble();

        System.out.print("Digite o segundo valor: ");
        double num2 = teclado.nextDouble(); 
        
        System.out.print("Digite o terceiro valor: ");
        double num3 = teclado.nextDouble();

        double soma = num1 + num2;
        
        if (soma > num3) {
            System.out.println("A soma entre o primeiro e o segundo valores é maior do que o valor do terceiro");
        } else if (soma == num3){
            System.out.println("A soma entre o primeiro e o segundo valores é igual do que o valor do terceiro");
        } else {
             System.out.println("A soma entre o primeiro e o segundo valores é menor do que o valor do terceiro");
        }

        teclado.close();
    }
}