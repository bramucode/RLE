// la libreria jol facilita il calcolo dell'occupazione in memoria degli oggetti in java

import org.openjdk.jol.info.GraphLayout;

public class CodecRLE {
    // questo metodo aggiunge zeri a sinistra per raggiungere 8 bit
    public static String aggiungiZeri(String str) {
        StringBuilder sb = new StringBuilder();
        int contaZeri = 8 - str.length();

        for (int i = 0; i < contaZeri; i++) {
            sb.append('0');
        }
        sb.append(str);

        return sb.toString();
    }

    // conversione della stringa in codice binario per rendere l'algoritmo rle maggiormente efficace
    public static String calcoloBinario(String str) {
        StringBuilder binario = new StringBuilder();

        for (char c : str.toCharArray()) {
            // converte il singolo carattere
            String binSingolo = Integer.toBinaryString(c);
            // aggiunge gli zeri al singolo carattere
            binario.append(aggiungiZeri(binSingolo));
        }
        return binario.toString();
    }

    public static long calcoloMemoria(String b) {
        // calcolo dell'occupazione della stringa nella ram
        return GraphLayout.parseInstance(b).totalSize();
    }

    public static String metodoEncoding(char[] v) {
        if (v.length == 0) {
            return "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(v[0]);
            sb.append(':');

            int conta = 1;
            for (int i = 0; i < v.length; i++) {
                if (i < v.length - 1 && v[i] == v[i + 1]) {
                    if (conta == 9) {
                        sb.append(90);
                        conta = 1;
                    } else {
                        conta++;
                    }
                } else {
                    sb.append(conta);
                    conta = 1;
                }
            }
            return sb.toString();
        }
    }
}
