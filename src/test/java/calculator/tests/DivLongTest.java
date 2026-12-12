package calculator.tests;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@Tag("arithmetic")
public class DivLongTest extends BaseTest{


    @ParameterizedTest(name = "[{index}] {0} / {1} = {2}")
    @CsvFileSource(resources = "/cases/div-long.csv")

    void returnsExpectedDiv(long a,long b, long expected) {
        long actual = calculator.div(a, b);
        assertEquals(expected, actual, "Incorrect division result for " + a + " / " + b);

    }

    @Test
    @Tag("negative")
    void returnDivNull(){
        assertThrows(NumberFormatException.class, () -> calculator.div(5L, 0L),
                "Expected NumberFormatException when dividing 5 by zero");
    }
}
