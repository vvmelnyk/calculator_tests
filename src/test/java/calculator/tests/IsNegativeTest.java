package calculator.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IsNegativeTest extends BaseTest{

    @ParameterizedTest(name = "[{index}] isNegative({0}) = {1}")
    @CsvFileSource(resources = "/cases/is-negative.csv")

    void returnsExpectedIsNegative(long a, boolean expected) {
        boolean actual = calculator.isNegative(a);
        assertEquals(expected, actual, "Incorrect isNegative result for " + a);

    }
}
