package com.example;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FussballStatistikTest {

    // ligapunkte

    @Test
    public void ligapunkteSiegTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{3, 0});

        int resultat = FussballStatistik.ligapunkte(spiele);

        assertEquals(3, resultat);
    }

    @Test
    public void ligapunkteUnentschiedenTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 0});

        int resultat = FussballStatistik.ligapunkte(spiele);

        assertEquals(1, resultat);
    }

    @Test
    public void ligapunkteNiederlageTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 3});

        int resultat = FussballStatistik.ligapunkte(spiele);

        assertEquals(0, resultat);
    }

    @Test
    public void ligapunkteLeereListeTest() {
        List<int[]> spiele = new ArrayList<>();

        int resultat = FussballStatistik.ligapunkte(spiele);

        assertEquals(0, resultat);
    }

    @Test
    public void ligapunkteNegativeToreWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{-1, 0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.ligapunkte(spiele));
    }

    @Test
    public void ligapunkteNegativeGegentoreWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, -1});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.ligapunkte(spiele));
    }

    @Test
    public void ligapunkteZuGrosserArrayWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 0, 0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.ligapunkte(spiele));
    }

    @Test
    public void ligapunkteZuKleinerArrayWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.ligapunkte(spiele));
    }

    // tordifferenz

    @Test
    public void tordifferenzPositivTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{1, 0});

        int resultat = FussballStatistik.tordifferenz(spiele);

        assertEquals(1, resultat);
    }

    @Test
    public void tordifferenzNeutralTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 0});

        int resultat = FussballStatistik.tordifferenz(spiele);

        assertEquals(0, resultat);
    }

    @Test
    public void tordifferenzNegativTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 1});

        int resultat = FussballStatistik.tordifferenz(spiele);

        assertEquals(-1, resultat);
    }

    @Test
    public void tordifferenzMehrSpieleTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{1, 0});
        spiele.add(new int[]{0, 1});

        int resultat = FussballStatistik.tordifferenz(spiele);

        assertEquals(0, resultat);
    }

    @Test
    public void tordifferenzLeereListeTest() {
        List<int[]> spiele = new ArrayList<>();

        int resultat = FussballStatistik.tordifferenz(spiele);

        assertEquals(0, resultat);
    }

    @Test
    public void tordifferenzNegativeToreWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{-1, 0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.tordifferenz(spiele));
    }

    @Test
    public void tordifferenzNegativeGegentoreWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, -1});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.tordifferenz(spiele));
    }

    @Test
    public void tordifferenzZuGrosserArrayWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0, 0, 0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.tordifferenz(spiele));
    }

    @Test
    public void tordifferenzZuKleinerArrayWirftTest() {
        List<int[]> spiele = new ArrayList<>();
        spiele.add(new int[]{0});

        assertThrows(IllegalArgumentException.class, () -> FussballStatistik.tordifferenz(spiele));
    }
}