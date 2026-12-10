package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CalculatorTest {
    @Mock
    private Calculate calculateMock;

    @InjectMocks
    private Calculator calculator;

    @Test
    void shouldAddWhenOperationIsAdd() {
        when(calculateMock.add(2, 3)).thenReturn(5);

        int result = calculator.calculate(2, 3, Operation.Add);

        assertEquals(5, result);
        verify(calculateMock, times(1)).add(2, 3);
        verify(calculateMock, never()).subtract(anyInt(), anyInt());
    }

    @Test
    void shouldSubtractWhenOperationIsSubtract() {
        when(calculateMock.subtract(10, 4)).thenReturn(6);

        int result = calculator.calculate(10, 4, Operation.Subtract);

        assertEquals(6, result);
        verify(calculateMock).subtract(10, 4); // times(1) is the default
        verify(calculateMock, never()).add(anyInt(), anyInt());
    }
}
