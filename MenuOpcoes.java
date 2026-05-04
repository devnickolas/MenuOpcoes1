import java.util.Scanner;


public class MenuOpcoes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Menu de opções ===");
        System.out.println("= Escolha o seu prato =");
        System.out.println("1 - Pizza");
        System.out.println("2 - Hamburguer");
        System.out.println("3 - Sushi");

        int escolha = scanner.nextInt();

        switch (escolha) {
            case 1 -> System.out.println("Voce esolheu a pizza");
            case 2 -> System.out.println("Voce escolheu o hamburguer");
            case 3 -> System.out.println("Voce escolheu o sushi");
            default -> System.out.println("Opção invalida");
        }
    } 
}