package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestSandbox {

    public static void main(String[] args) {
        System.out.println("=== Avvio test ===");

        // Esempio 1: test di una funzione
        int[] numeri = {1, 2, 3, 4, 5};
        int somma = sommaPari(numeri);
        assertEquals(6, somma, "Somma numeri pari");

        // Esempio 2: test su stringhe o liste
        List<String> parole = new ArrayList<>(Arrays.asList("java", "test", "codice"));
        parole.replaceAll(String::toUpperCase);
        System.out.println("Lista maiuscola: " + parole);

        // Inserisci qui il codice che vuoi provare
    }

    // --- Metodi di supporto da testare ---

    public static int sommaPari(int[] array) {
        if (array == null) return 0;
        int totale = 0;
        for (int n : array) {
            if (n % 2 == 0) {
                totale += n;
            }
        }
        return totale;
    }

    // --- Piccola utility per verificare i risultati ---

    private static void assertEquals(Object atteso, Object attuale, String nomeTest) {
        if ((atteso == null && attuale == null) || (atteso != null && atteso.equals(attuale))) {
            System.out.println("[OK] " + nomeTest + " -> " + attuale);
        } else {
            System.err.println("[ERRORE] " + nomeTest + " | Atteso: " + atteso + ", Ottenuto: " + attuale);
        }
    }
}