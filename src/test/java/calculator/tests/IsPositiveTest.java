package calculator.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IsPositiveTest extends BaseTest{

    @ParameterizedTest(name = "[{index}] isPositive({0}) = {1}")
    @CsvFileSource(resources = "/cases/is-positive.csv")

    void returnsExpectedIsPositive(long a, boolean expected) {
        boolean actual = calculator.isPositive(a);
        assertEquals(expected, actual, "Incorrect isPositive result for " + a);

    }
}
