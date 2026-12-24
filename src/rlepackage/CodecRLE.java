package rlepackage;

import java.util.ArrayList;
import java.nio.charset.StandardCharsets;

public class CodecRLE {
    // metodo che converte la stringa in un array di byte (il byte corrisponde al codice ascii del char)
    public static byte[] convertiBytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    // calcolo dell'occupazione nella ram
    public static long calcoloMemoria(byte[] b) {
        // un elemento equivale a 1 byte, quindi .length indica la dimensione complessiva del testo
        return b.length;
    }

    // metodo di compressione
    public static byte[] metodoEncoding(byte[] b) {
        ArrayList<Byte> al = new ArrayList<>();

        if (b.length == 0) {
            // se l'utente non ha inserito nulla, lancio l'errore
            throw new IllegalArgumentException("Errore: testo non esistente.");
        } else {
            int conta = 1;

            for (int i = 0; i < b.length; i++) {
                if (i < b.length - 1 && b[i] == b[i + 1]) {
                    conta++;
                } else {
                    if (conta <= 127) {
                        al.add((byte) conta);
                        al.add(b[i]);
                        conta = 1;
                    } else {
                        throw new IllegalArgumentException("Errore: codice ASCII fuori dai limiti.");
                    }
                }
            }

            // conversione dell'arraylist in un array di byte
            byte[] compresso = new byte[al.size()];
            for (int i = 0; i < al.size(); i++) {
                compresso[i] = al.get(i);
            }

            return compresso;
        }
    }

    // metodo di decompressione
    public static String metodoDecoding(byte[] b) {
        if (b.length == 0) {
            throw new IllegalArgumentException("Errore: testo non esistente.");
        } else {
            ArrayList<Byte> bytesRicostruiti = new ArrayList<>();

            for (int i = 0; i < b.length; i++) {
                if (i % 2 == 0) {
                    for (int j = 0; j < b[i]; j++) {
                        bytesRicostruiti.add(b[i + 1]);
                    }
                }
            }

            byte[] arrayStr = new byte[bytesRicostruiti.size()];

            for (int i = 0; i < bytesRicostruiti.size(); i++) {
                arrayStr[i] = bytesRicostruiti.get(i);
            }

            return new String(arrayStr, StandardCharsets.UTF_8);
        }
    }
}