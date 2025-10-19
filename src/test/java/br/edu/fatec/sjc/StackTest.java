package br.edu.fatec.sjc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class StackTest {

    private CustomStack<Double> stack;
    @Mock
    CalculableStrategy<Double> calculableStrategy;

    @BeforeEach
    public void setup() {
        stack = new CustomStack<>(5, calculableStrategy);
    }

    @Test
    public void validatePushOneElementInStack() {
        Double elementValue = 5.0;
        Double value = 0.0;
        Mockito.when(
                calculableStrategy.calculateValue(Mockito.anyDouble())
        ).thenReturn(5.0);
        try {
            stack.push(elementValue);
            assertFalse(stack.isEmpty());
            assertEquals(elementValue, stack.top());
            assertEquals(1, stack.size());
            value = stack.pop();
        } catch(StackEmptyException | StackFullException ex) {
            fail();
        }
        assertEquals(elementValue, value);
        assertEquals(0.0, stack.size());
        Mockito.verify(calculableStrategy, Mockito.times(1))
                .calculateValue(Mockito.anyDouble());
    }

    @Test
    public void validatePushOneElementWithNullValueInStack() {
        Mockito.when(calculableStrategy.calculateValue(Mockito.isNull()))
                .thenThrow((NullPointerException.class));

        Assertions.assertThrows(NullPointerException.class, () -> stack.push(null));

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());

        Mockito.verify(calculableStrategy, Mockito.times(1))
                .calculateValue(Mockito.isNull());
    }

    @Test
    public void validatePushTwoElementAndRemoveOneOfThenInStack() {
        Double secondElementValue = 10.0;
        Double value = 0.0;
        Mockito.when(
                calculableStrategy.calculateValue(Mockito.anyDouble())
        ).thenReturn(10.0);
        try {
            stack.push(5.0);
            stack.push(secondElementValue);
            assertFalse(stack.isEmpty());
            assertEquals(secondElementValue, stack.top());
            assertEquals(2, stack.size());
            value = stack.pop();
        } catch(StackEmptyException | StackFullException ex) {
            fail();
        }
        assertEquals(secondElementValue, value);
        assertEquals(1, stack.size());
    }

    @Test
    public void validatePushOneElementAndRemoveTwoElementsInStack() {
        Double secondElementValue = 10.0;
        Mockito.when(
                calculableStrategy.calculateValue(Mockito.anyDouble())
        ).thenReturn(10.0);
        try {
            stack.push(secondElementValue);
            stack.pop();
        } catch(StackEmptyException | StackFullException ex) {
            fail();
        }
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
        assertThrows(StackEmptyException.class, () -> {
            stack.pop();
        });
    }

    @Test
    public void validatePushTwoElementForStackWithLimitSizeEqualOne() {
        this.stack = new CustomStack<>(1, calculableStrategy);
        Mockito.when(
                calculableStrategy.calculateValue(Mockito.anyDouble())
        ).thenReturn(20.0);
        try {
            stack.push(5.0);
        } catch(StackFullException ex) {
            fail();
        }
        assertThrows(StackFullException.class, () -> {
            stack.push(10.0);
        });
    }

    @Test
    public void validateSortNumberAsc(){
        try {
            @SuppressWarnings("unchecked")
            CalculableStrategy<Integer> strategy = mock(CalculableStrategy.class);
            when(strategy.calculateValue(anyInt())).thenAnswer(invocation -> invocation.getArgument(0));

            CustomStack<Integer> stack = new CustomStack<>(6, strategy);
            stack.push(12);
            stack.push(11);
            stack.push(14);
            stack.push(13);
            stack.push(16);
            stack.push(15);

            NumberAscOrder numberAscOrder = new NumberAscOrder(stack);

            List<Integer> sortedNumbers = numberAscOrder.sort();

            assertEquals(List.of(11, 12, 13, 14, 15, 16), sortedNumbers);
            
            CustomStack<Integer> emptyStack = new CustomStack<>(6, strategy);
            NumberAscOrder emptyOrder = new NumberAscOrder(emptyStack);
            List<Integer> emptySorted = emptyOrder.sort();

            assertTrue(emptySorted.isEmpty());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
