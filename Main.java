// algoritmo di encoding

import java.util.Scanner;

public class Main {
    public static void encoding(char[] txtArr) {
        int conta = 1;

        for (int i = 0; i < txtArr.length; i++) {
            if (i < txtArr.length - 1 && txtArr[i] == txtArr[i + 1]) {
                conta++;
            } else {
                if (conta > 1) {
                    System.out.print("" + txtArr[i] + conta);
                } else {
                    System.out.print("" + txtArr[i]);
                }

                conta = 1;
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci del testo che verrà compresso:");
        String testo = scanner.nextLine();

        char[] testoArray = testo.toCharArray();

        encoding(testoArray);

        scanner.close();
    }
}