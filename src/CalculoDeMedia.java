import java.util.Scanner;

public class CalculoDeMedia {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         System.out.println("Digite sua primeira media");
         float media1 = scanner.nextFloat();

         System.out.println("Digite sua segunda media");
          float media2 = scanner.nextFloat();

         System.out.println("Digite sua terceira media");
          float media3 = scanner.nextFloat();

          float soma = media1 + media2 + media3 / 3;

          System.out.println("A soma das medias é: " + soma);
         scanner.close();
    } 
}
