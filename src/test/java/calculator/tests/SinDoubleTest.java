package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SinDoubleTest extends BaseTest{

    @Tag("trigonometry")
    @ParameterizedTest(name = "[{index}] sin({0}) = {1}")
    @CsvFileSource(resources = "/cases/sin-double.csv")

    void returnsExpectedSin(double a, double expected) {
        double actual = calculator.sin(a);
        assertEquals(expected, actual, 1e-9, "Incorrect sine for " + a + " radians");

    }
}
