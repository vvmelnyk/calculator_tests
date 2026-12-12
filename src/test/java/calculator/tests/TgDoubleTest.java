package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TgDoubleTest extends BaseTest{

    @Tag("trigonometry")
    @ParameterizedTest(name = "[{index}] tg({0}) = {1}")
    @CsvFileSource(resources = "/cases/tg-double.csv")

    void returnsExpectedTg(double a, double expected) {
        double actual = calculator.tg(a);
        assertEquals(expected, actual, 1e-9, "Incorrect tangent for " + a + " radians");

    }
}
