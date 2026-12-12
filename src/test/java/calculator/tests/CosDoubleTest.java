package calculator.tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CosDoubleTest extends BaseTest{

    @Tag("trigonometry")
    @ParameterizedTest(name = "[{index}] cos({0}) = {1}")
    @CsvFileSource(resources = "/cases/cos-double.csv")

    void returnsExpectedCos(double a, double expected) {
        double actual = calculator.cos(a);
        assertEquals(expected, actual, 1e-9, "Incorrect cosine for " + a + " radians");

    }

}
