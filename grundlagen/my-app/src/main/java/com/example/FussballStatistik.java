package com.example;

import java.util.List;

/**
 * Testaufgabe zur Auswertung der Ligaspiele einer Fussballmannschaft.
 */
public class FussballStatistik {

    /**
     * Soll die Ligapunkte aller Spiele summieren. Ein Sieg zählt 3 Punkte,
     * ein Unentschieden 1 Punkt und eine Niederlage 0 Punkte.
     *
     * Jedes Spiel ist ein Array mit genau zwei Werten in der Reihenfolge
     * eigene Tore, Gegentore. Negative Torzahlen oder Arrays mit einer
     * anderen Länge lösen eine IllegalArgumentException aus.
     * Eine leere Liste ergibt 0 Punkte.
     */
    public static int ligapunkte(List<int[]> spiele) {
        int punkte = 0;

        for (int[] spiel : spiele) {
            if (spiel.length != 2 || (spiel[0] < 0 || spiel[1] < 0)) {
                throw new IllegalArgumentException("Ungültiges Spielergebnis");
            }

            if (spiel[0] > spiel[1]) {
                punkte += 3;
            } else if (spiel[0] == spiel[1]) {
                punkte++;
            }
        }

        return punkte;
    }

    /**
     * Soll über alle Spiele die Summe der eigenen Tore minus die Summe
     * der Gegentore berechnen. Die Differenz kann negativ sein.
     * Es gelten dieselben Anforderungen an Spielergebnisse wie bei
     * {@link #ligapunkte(List)}. Eine leere Liste ergibt 0.
     */
    public static int tordifferenz(List<int[]> spiele) {
        int differenz = 0;

        for (int[] spiel : spiele) {
            if (spiel.length != 2 || spiel[0] < 0 || spiel[1] < 0) {
                throw new IllegalArgumentException("Ungültiges Spielergebnis");
            }

            differenz += spiel[0] - spiel[1];
        }

        return differenz;
    }
}
