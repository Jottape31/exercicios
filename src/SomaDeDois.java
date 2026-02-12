import java.util.Scanner;

public class SomaDeDois {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o primeiro numero
        System.out.println("Digite o primeiro numero inteirio: ");
        int numero1 =scanner.nextInt();

        // Solicita o segundo numero
        System.out.println("Digite o segundo numero inteiro: ");
        int numero2 = scanner.nextInt();

        // Calcula a soma
        int soma = numero1 + numero2;

        // Exibe o resultado
        System.out.println("A soma dos dois numeros é: " + soma);
        scanner.close();
    }
}
