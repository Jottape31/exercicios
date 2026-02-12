import java.util.Scanner;
 
public class IdadeMinima {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        // Solicita a idade
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();
 
        // Verifica se pode votar
        if (idade >= 16) {
            System.out.println("Você pode votar.");
        } else {
            System.out.println("Você ainda não pode votar.");
        }
        scanner.close();
    }
}
