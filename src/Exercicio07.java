import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite true ou false: ");
        String valor1 = teclado.nextLine();

        System.out.print("Digite true ou false: ");
        String valor2 = teclado.nextLine();

        if(valor1.equalsIgnoreCase(valor2)) {
            System.out.println("Verdadeiro");
        }else{
            System.out.println("Falso");
        }

        teclado.close();
    }
}
