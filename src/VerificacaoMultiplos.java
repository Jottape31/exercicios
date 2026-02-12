import java.util.Scanner;
 
public class VerificacaoMultiplos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Solicita o número
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
 
        // Verifica se é múltiplo de 3 ou de 5
        if (numero % 3 == 0 || numero % 5 == 0) {
            System.out.println("O número é múltiplo de 3 ou de 5.");
        } else {
            System.out.println("O número não é múltiplo de 3 nem de 5.");
        }
 
        scanner.close();
    }
}
