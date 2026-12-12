package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("arithmetic")
public class DivDoubleTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] {0} / {1} = {2}")
    @CsvFileSource(resources = "/cases/div-double.csv")
    void returnsExpectedDiv(double a,double b, double expected) {
        double actual = calculator.div(a, b);
        assertEquals(expected, actual, "Incorrect division result for " + a + " / " + b);

    }

    @Tag("negative")
    @ParameterizedTest(name = "[{index}] {0} / {1} = {2}")
    @CsvFileSource(resources = "/cases/div-double-by-zero.csv")
    void returnsExpectedResultWhenDividingByZero(double a,double b, double expected) {
        double actual = calculator.div(a, b);
        assertEquals(expected, actual, "Incorrect division result for " + a + " / " + b);

    }

}
