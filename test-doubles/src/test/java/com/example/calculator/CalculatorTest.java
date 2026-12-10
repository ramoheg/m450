package com.example.calculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorTest {
    // create mock
    @Mock
    private Calculate calculateMock;

    // create spy
    @Spy
    private Calculate calculateSpy = new Calculate();

    @Test
    void shouldAddWhenOperationIsAdd() {
        Calculator calculator =  new Calculator(calculateMock);

        // define what mocked add returns (stubbing)
        when(calculateMock.add(2, 3)).thenReturn(5);

        int result = calculator.calculate(2, 3, Operation.Add);

        assertEquals(5, result);
        verify(calculateMock, times(1)).add(2, 3);
        verify(calculateMock, never()).subtract(anyInt(), anyInt());
    }

    @Test
    void shouldSubtractWhenOperationIsSubtract() {
        Calculator calculator =  new Calculator(calculateSpy);

        // no stubbing needed, spy executes the real subtract method
        int result = calculator.calculate(10, 4, Operation.Subtract);

        assertEquals(6, result);
        // check spy calls
        verify(calculateSpy).subtract(10, 4);
        verify(calculateSpy, never()).add(anyInt(), anyInt());
    }

    @Test
    void shouldThrowExceptionWhenOperationIsNull() {
        // create dummy
        Calculate calculateDummy = mock(Calculate.class);
        Calculator calculator = new Calculator(calculateDummy);

        // exception is thrown before calculateDummy is ever called
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(2, 3, null);
        });
    }
}
