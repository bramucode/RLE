package rlepackage;

import org.openjdk.jol.info.GraphLayout;  // la libreria jol facilita il calcolo dell'occupazione in memoria degli oggetti in java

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

    // calcolo dell'occupazione della stringa nella ram
    public static long calcoloMemoria(String b) {
        return GraphLayout.parseInstance(b).totalSize();
    }

    // metodo di encoding
    public static String metodoEncoding(String str) {
        if (str.isEmpty()) {
            return "";
        } else {
            char[] v = str.toCharArray();
            StringBuilder sb = new StringBuilder();
            sb.append(v[0]);
            sb.append(':');

            int conta = 1;
            for (int i = 0; i < v.length; i++) {
                if (i < v.length - 1 && v[i] == v[i + 1]) {
                    if (conta > 9) {
                        sb.append('!' + conta);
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

    // metodo di decompressione
    public static String metodoDecoding(String str) {
        StringBuilder sbInput = new StringBuilder();
        sbInput.append(str);

        if (sbInput.charAt(0) == '0') {
            sbInput.deleteCharAt(0);  // elimino la prima cifra ('0' o '1')
            sbInput.deleteCharAt(0);  // elimino il carattere ':'

            for (int i = 0; i < sbInput.length(); i++) {
                if (sbInput.length() % 2 == 0) {
                    if (sbInput.charAt(i) != '!') {
                        for (int j = 0; j < Character.getNumericValue(sbInput.charAt(i)); j++) {
                            sbInput.setCharAt(j, '0');
                        }
                    } else {
                        for (int j = 0; j < 10; j++) {
                            sbInput.setCharAt(j, '0');
                            for (int k = 0; k < Character.getNumericValue(sbInput.charAt(i + 1)); k++) {
                                sbInput.setCharAt(k, '0');
                            }
                        }
                    }
                } else {
                    if (sbInput.charAt(i) != '!') {
                        for (int j = 0; j < Character.getNumericValue(sbInput.charAt(i)); j++) {
                            sbInput.setCharAt(j, '1');
                        }
                    } else {
                        for (int j = 0; j < 10; j++) {
                            sbInput.setCharAt(j, '1');
                            for (int k = 0; k < Character.getNumericValue(sbInput.charAt(i + 1)); k++) {
                                sbInput.setCharAt(k, '1');
                            }
                        }
                    }
                }
            }
        } else {
            sbInput.deleteCharAt(0);
            sbInput.deleteCharAt(0);

            for (int i = 0; i < sbInput.length(); i++) {
                if (sbInput.length() % 2 != 0) {
                    if (sbInput.charAt(i) != '!') {
                        for (int j = 0; j < Character.getNumericValue(sbInput.charAt(i)); j++) {
                            sbInput.setCharAt(j, '1');
                        }
                    } else {
                        for (int j = 0; j < 10; j++) {
                            sbInput.setCharAt(j, '1');
                            for (int k = 0; k < Character.getNumericValue(sbInput.charAt(i + 1)); k++) {
                                sbInput.setCharAt(k, '1');
                            }
                        }
                    }
                } else {
                    if (sbInput.charAt(i) != '!') {
                        for (int j = 0; j < Character.getNumericValue(sbInput.charAt(i)); j++) {
                            sbInput.setCharAt(j, '0');
                        }
                    } else {
                        for (int j = 0; j < 10; j++) {
                            sbInput.setCharAt(j, '0');
                            for (int k = 0; k < Character.getNumericValue(sbInput.charAt(i + 1)); k++) {
                                sbInput.setCharAt(k, '0');
                            }
                        }
                    }
                }
            }
        }

        StringBuilder sbOutput = new StringBuilder();

        // il ciclo legge la stringa a blocchi di 8 bit
        for (int i = 0; i + 8 <= sbInput.length(); i += 8) {
            String blocco = sbInput.substring(i, i + 8);

            //System.out.println("Blocco: [" + blocco + "]");

            char carattere = (char) Integer.parseInt(blocco, 2);
            sbOutput.append(carattere);
        }

        return sbOutput.toString();
    }
}