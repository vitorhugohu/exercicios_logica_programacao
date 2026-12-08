
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int anoAtual = 2026;
        int mesAtual = 12;
        int diaAtual = 8;

        System.out.print("Digite o ano que voce nasceu: ");
        int anoNascimento = teclado.nextInt();

        System.out.print("Digite o mes que voce nasceu: ");
        int mesNascimento = teclado.nextInt();

        System.out.print("Digite o dia que voce nasceu: ");
        int diaNascimento = teclado.nextInt();

        int diasNascimento = (anoNascimento * 365)
                + (mesNascimento * 30) + diaNascimento;

        int diasAtuais = (anoAtual * 365)
                + (mesAtual * 30) + diaAtual;

        int diasVividos = diasAtuais - diasNascimento;

        int qtdeAnos = diasVividos / 365;
        int qtdeMeses = (diasVividos % 365) / 30;
        int qtdeDias = (diasVividos % 365) % 30;

        System.out.println("Você viveu " + qtdeAnos + " anos, "
                + qtdeMeses + " meses e " + qtdeDias + " dias de vida.");

        teclado.close();
    }
}
