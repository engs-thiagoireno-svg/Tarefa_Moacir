import java.util.Scanner;

public class SomaEMaiorNumero {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int soma = 0;
        int maior;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite Qualquer número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        maior = numeros[0];

        for (int i = 0; i < 5; i++) {
            soma += numeros[i];

            if (numeros[i] > maior) {
                maior = numeros[i];
            }
        }

        System.out.println("\nSoma total = " + soma);
        System.out.println("Maior número = " + maior);

        sc.close();
    }
}