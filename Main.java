// algoritmo di encoding (compressione di una stringa)

import java.util.Scanner;
// la libreria jol facilita il calcolo dell'occupazione in memoria degli oggetti in java
import org.openjdk.jol.info.GraphLayout;

public class Main {
    public static long calcoloMemoria(String str) {
        // calcolo dell'occupazione della stringa nella ram
        return GraphLayout.parseInstance(str).totalSize();
    }

    public static String encoding(char[] v) {
        // comodo per lavorare con le stringhe
        StringBuilder sb = new StringBuilder();
        int conta = 1;

        for (int i = 0; i < v.length; i++) {
            if (i < v.length - 1 && v[i] == v[i + 1]) {
                conta++;
            } else {
                if (conta >= 3) {
                    sb.append(v[i]);
                    sb.append(conta);
                } else {
                    // ripete il carattere 1 o 2 volte in base a quanto vale conta
                    for (int j = 0; j < conta; j++) {
                        sb.append(v[i]);
                    }
                }
                conta = 1;
            }
        }
        // conversione dell'oggetto di tipo "stringbuilder" in stringa per restituirlo
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci del testo che verrà compresso:");
        String stringa = scanner.nextLine();
        char[] stringaArray = stringa.toCharArray();
        System.out.println();

        System.out.println("\nIl testo che hai inserito occupa " + calcoloMemoria(stringa) + " bytes nella RAM.");

        String stringaCompressa = encoding(stringaArray);
        System.out.println("Testo compresso: " + stringaCompressa);
        System.out.println("Il testo compresso ora occupa " + calcoloMemoria(stringaCompressa) + " bytes nella RAM.");

        scanner.close();
    }
}
