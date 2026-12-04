package com.example;

public class Exam {
    public static float note(float erzielte_punktzahl, float mögliche_punktzahl) {
        if (mögliche_punktzahl <= 0) {
            throw new IllegalArgumentException("Mögliche Punktzahl muss grösser als 0 sein");
        }
        if (erzielte_punktzahl < 0) {
            throw new IllegalArgumentException("Erzielte Punktzahl darf nicht negativ sein");
        }
        if (erzielte_punktzahl > mögliche_punktzahl) {
            throw new IllegalArgumentException("Erzielte Punktzahl darf nicht grösser als die mögliche sein");
        }
        return (erzielte_punktzahl * 5) / mögliche_punktzahl + 1;
    }
}
