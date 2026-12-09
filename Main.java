// algoritmo di encoding (compressione di una stringa)

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci del testo che verrà compresso:");
        String stringa = scanner.nextLine();
        System.out.println();

        String codiceBinario = CodecRLE.calcoloBinario(stringa);
        System.out.println("\nIl testo che hai inserito occupa " + CodecRLE.calcoloMemoria(codiceBinario) + " bytes nella RAM.");
        System.out.println("Il codice binario corrispondente al testo inserito è: " + codiceBinario);

        char[] binarioArray = codiceBinario.toCharArray();
        String binarioCompresso = CodecRLE.metodoEncoding(binarioArray);
        System.out.println("Testo compresso: " + binarioCompresso);
        System.out.println("Il testo compresso ora occupa " + CodecRLE.calcoloMemoria(binarioCompresso) + " bytes nella RAM.");

        scanner.close();
    }
}
