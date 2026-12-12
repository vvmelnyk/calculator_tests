package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("arithmetic")
public class SubLongTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] {0} - {1} = {2}")
    @CsvFileSource(resources = "/cases/sub-long.csv")

    void returnsExpectedSub(long a,long b, long expected) {
        long actual = calculator.sub(a, b);
        assertEquals(expected, actual, "Incorrect difference for " + a + " - " + b);

    }
}
