package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("arithmetic")
public class SqrtDoubleTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] sqrt({0}) = {1}")
    @CsvFileSource(resources = "/cases/sqrt-double.csv")
    void returnsExpectedSqrt(double a, double expected) {
        double actual = calculator.sqrt(a);
        assertEquals(expected, actual, "Incorrect square root result for " + a);

    }

    @Test
    @Tag("negative")
    void returnsNaNForNegativeInput() {
        double actual = calculator.sqrt(-9.0);
        assertEquals(Double.NaN, actual, "Incorrect square root result for -9.0");
    }
}
