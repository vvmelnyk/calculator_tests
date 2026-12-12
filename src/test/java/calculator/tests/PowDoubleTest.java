package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("arithmetic")
public class PowDoubleTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] {0} ^ {1} = {2}")
    @CsvFileSource(resources = "/cases/pow-double.csv")

    void returnsExpectedPow(double a,double b, double expected) {
        double actual = calculator.pow(a, b);
        assertEquals(expected, actual, "Incorrect result for pow(" + a + ", " + b + ")");

    }
}
