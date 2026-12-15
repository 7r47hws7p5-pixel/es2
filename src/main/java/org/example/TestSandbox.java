package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestSandbox {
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