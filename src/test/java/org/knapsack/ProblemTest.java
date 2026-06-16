package org.knapsack;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProblemTest {

    @Test
    void shouldReturnAtLeastOneItemWhenItemFits() {
        Problem problem = new Problem(10, 1, 1, 10);

        Result result = problem.solve(20);

        assertFalse(result.getItems().isEmpty());
    }

    @Test
    void shouldReturnEmptySolutionWhenNoItemFits() {
        Problem problem = new Problem(10, 1, 5, 10);

        Result result = problem.solve(1);

        assertTrue(result.getItems().isEmpty());
    }

    @Test
    void shouldGenerateItemsInRange() {
        Problem problem = new Problem(100, 1, 1, 10);

        for (Item item : problem.getItems()) {
            assertTrue(item.getValue() >= 1);
            assertTrue(item.getValue() <= 10);

            assertTrue(item.getWeight() >= 1);
            assertTrue(item.getWeight() <= 10);
        }
    }

    @Test
    void shouldCalculateCorrectResultForSpecificInstance() {
        Problem problem = new Problem(10, 1, 1, 10);

        Result result = problem.solve(15);

        assertEquals(15, result.getTotalWeight());
        assertEquals(33, result.getTotalValue());
    }
}