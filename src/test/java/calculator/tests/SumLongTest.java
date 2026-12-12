package calculator.tests;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.api.Tag;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("arithmetic")
public class SumLongTest extends BaseTest {

    @Tag("smoke")
    @ParameterizedTest(name = "[{index}] {0} + {1} = {2}")
    @CsvFileSource(resources = "/cases/sum-long.csv")
    void returnsExpectedSum(long a,long b, long expected) {
        long actual = calculator.sum(a, b);
        assertEquals(expected, actual, "Incorrect sum for " + a + " + " + b);

}
}
