// algoritmo di rle (compressione e decompressione di una stringa)

package rlepackage;

import java.util.Scanner;
import java.util.Arrays;  // per visualizzare il contenuto dell'array

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci del testo che verrà compresso: ");
        String stringa = scanner.nextLine();
        System.out.println();

        byte[] bytes = CodecRLE.convertiBytes(stringa);

        System.out.println("Il testo che hai inserito occupa " + CodecRLE.calcoloMemoria(bytes) + " bytes nella RAM.");

        byte[] bytesCompresso = CodecRLE.metodoEncoding(bytes);
        System.out.println("Testo compresso: " + Arrays.toString(bytesCompresso).replace("[", "").replace("]", "").replace(", ", ""));

        System.out.println("Il testo compresso ora occupa " + CodecRLE.calcoloMemoria(bytesCompresso) + " bytes nella RAM.");

        System.out.print("\nVuoi decomprimere il tuo testo? (s|n): ");
        String risposta = scanner.nextLine();

        if (!risposta.equals("s")) {
            System.out.print("\nUscita dal programma...");
            return;  // termina il programma
        }

        System.out.print("Il testo decompresso è: " + CodecRLE.metodoDecoding(bytesCompresso) + "\n");

        System.out.print("\nUscita dal programma...");

        scanner.close();
    }
}