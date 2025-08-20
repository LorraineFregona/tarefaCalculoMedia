import java.util.Scanner;

public class CalculadoraMedia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a primeira nota:");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota:");
        double nota2 = scanner.nextDouble();

        System.out.print("Digite a terceira nota:");
        double nota3 = scanner.nextDouble();

        System.out.print("Digite a quarta nota:");
        double nota4 = scanner.nextDouble();

        double media = (nota1 + nota2 + nota3 + nota4) / 4;

        System.out.println("\n=== RESULTADO ===");
        System.out.printf("Nota 1: %.2f\n", nota1);
        System.out.printf("Nota 2: %.2f\n", nota2);
        System.out.printf("Nota 3: %.2f\n", nota3);
        System.out.printf("Nota 4: %.2f\n", nota4);
        System.out.printf("Média 1: %.2f\n", media);

        scanner.close();
    }
}