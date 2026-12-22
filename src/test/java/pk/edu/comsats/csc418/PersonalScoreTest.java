package pk.edu.comsats.csc418;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PersonalScoreTest {

    private final Calculator calculator = new Calculator();

    @Test
    void scoreForFive() {
        assertEquals(44, calculator.personalScore(5));
    }

    @Test
    void scoreForSeven() {
        assertEquals(59, calculator.personalScore(7));
    }

    @Test
    void scoreForZero() {
        assertEquals(3, calculator.personalScore(0));
    }

    @Test
    void scoreForNegativeInput() {
        assertEquals(-13, calculator.personalScore(-2));
    }
}
