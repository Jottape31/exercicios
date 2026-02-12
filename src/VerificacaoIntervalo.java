import java.util.Scanner;
 
public class VerificacaoIntervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Solicita o número
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();
 
        // Verifica se está no intervalo entre 10 e 100
        if (numero >= 10 && numero <= 100) {
            System.out.println("O número está entre 10 e 100.");
        } else {
            System.out.println("O número está fora do intervalo entre 10 e 100.");
        }
 
        scanner.close();
    }
}
