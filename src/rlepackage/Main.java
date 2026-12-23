// algoritmo di rle (compressione e decompressione di una stringa)

package rlepackage;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci del testo che verrà compresso: ");
        String stringa = scanner.nextLine();
        System.out.println();

        String codiceBinario = CodecRLE.calcoloBinario(stringa);
        System.out.println("\nIl testo che hai inserito occupa " + CodecRLE.calcoloMemoria(codiceBinario) + " bytes nella RAM.");
        System.out.println("Il codice binario corrispondente al testo inserito è: " + codiceBinario);

        String binarioCompresso = CodecRLE.metodoEncoding(codiceBinario);
        System.out.println("Testo compresso: " + binarioCompresso);
        System.out.println("Il testo compresso ora occupa " + CodecRLE.calcoloMemoria(binarioCompresso) + " bytes nella RAM.");

        System.out.print("\nVuoi decomprimere il tuo testo? (s|n): ");
        String risposta = scanner.nextLine();

        if (!risposta.equals("s")) {
            System.out.print("Uscita dal programma...");
            return;
        }

        System.out.print("Il testo decompresso è: " + CodecRLE.metodoDecoding(binarioCompresso));
        System.out.print("\nUscita dal programma...");

        scanner.close();
    }
}