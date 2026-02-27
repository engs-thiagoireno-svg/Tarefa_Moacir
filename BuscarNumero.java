import java.util.Scanner;

public class BuscarNumero {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = {5, 8, 12, 3, 20, 7, 15, 1, 9, 14};

        System.out.print("Digite um número para buscar: ");
        int busca = sc.nextInt();

        boolean encontrado = false;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == busca) {
                encontrado = true;
                break; 
            }
        }

        if (encontrado) {
            System.out.println("Achado");
        } else {
            System.out.println("Errou Feio");
        }

        sc.close();
    }
}