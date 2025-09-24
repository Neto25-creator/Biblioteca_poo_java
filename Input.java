import java.util.Scanner;

public class Input {
    public static int lerInteiro(String mensagem, Scanner sc) {
        System.out.print(mensagem);
        while (!sc.hasNextInt()) {
            System.out.print("Valor inválido. " + mensagem);
            sc.next();
        }
        int valor = sc.nextInt();
        sc.nextLine();
        return valor;
    }

    public static String lerString(String mensagem, Scanner sc){
        while (true) {
            System.out.print(mensagem);
            String valor = sc.nextLine();
            valor = valor.trim();

            if (valor.isEmpty())
                System.out.println("Entrada Inválida!");
            else
                return valor;
        }
    }

    public static double lerDouble(String mensagem, Scanner sc) {
        System.out.print(mensagem);
        while (!sc.hasNextDouble()) {
            System.out.print("Valor inválido. " + mensagem);
            sc.next();
        }
        double valor = sc.nextDouble();
        sc.nextLine();
        return valor;
    }
}