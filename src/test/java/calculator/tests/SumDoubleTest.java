package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;


@Tag("arithmetic")
public class SumDoubleTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] {0} + {1} = {2}")
    @CsvFileSource(resources = "/cases/sum-double.csv")

    void returnsExpectedSum(double a,double b, double expected) {
        double actual = calculator.sum(a, b);
        assertEquals(expected, actual, "Incorrect sum for " + a + " + " + b);

    }
}
