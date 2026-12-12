package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CtgDoubleTest extends BaseTest{

    @Tag("trigonometry")
    @ParameterizedTest(name = "[{index}] ctg({0}) = {1}")
    @CsvFileSource(resources = "/cases/ctg-double.csv")

    void returnsExpectedCtg(double a, double expected) {
        double actual = calculator.ctg(a);
        assertEquals(expected, actual, 1e-9, "Incorrect cotangent for " + a + " radians");

    }
}
