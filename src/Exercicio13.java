import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = teclado.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = teclado.nextInt();

        System.out.print("Digite seu peso: ");
        double peso = teclado.nextDouble();

        if(idade >= 18) {
            System.out.println(nome + " você é maior de idade");
        }else{
            System.out.println(nome + " você é menor de idade");
        }

        teclado.close();
    }
}
