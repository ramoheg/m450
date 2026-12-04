package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class ExamTest {

    @Test
    public void durchNullTeilen() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(10, 0));
    }

    @Test
    public void punktzahlGroesserAls128() {
        assertEquals(6, Exam.note(150, 150), 0.001);
    }

    @Test
    public void negativeMaxPunktzahl() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(10, -20));
    }

    @Test
    public void negativeErzieltePunktzahl() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(-5, 20));
    }

    @Test
    public void keineNoteGroesserAls6() {
        assertThrows(IllegalArgumentException.class, () -> Exam.note(30, 20));
    }

    @Test
    public void keineNoteKleinerAls1() {
        assertEquals(1, Exam.note(0, 20));
    }


    @Test
    public void vollePunktzahlGibt6() {
        assertEquals(6, Exam.note(20, 20));
    }
}