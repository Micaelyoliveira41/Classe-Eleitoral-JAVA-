import java.util.Scanner;

public class ClasseEleitoral {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String entrada;

        while (true) {
            System.out.print("Digite a idade (ou 'sair' para encerrar): ");
            entrada = scanner.nextLine();

            if (entrada.equalsIgnoreCase("sair")) {
                System.out.println("Programa encerrado.");
                break; // sai do loop
            }

            try {
                int idade = Integer.parseInt(entrada);

                if (idade < 16) {
                    System.out.println("Não pode votar.");
                } else if ((idade >= 16 && idade < 18) || idade > 65) {
                    System.out.println("Voto facultativo.");
                } else {
                    System.out.println("Voto obrigatório.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número ou 'sair'.");
            }
        }

        scanner.close();
    }
}

