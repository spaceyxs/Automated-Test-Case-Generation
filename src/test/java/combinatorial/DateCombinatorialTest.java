// AI Use: ChatGPT assisted with SUT execution count instrumentation.
package combinatorial;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import generator.CombinatorialGenerator;
import dateconverter.DateFormatConverter;

public class DateCombinatorialTest {

    // Shared objects
    private CombinatorialGenerator generator;
    private DateFormatConverter converter;
    private List<List<String>> dateParams;
    private int sutCalls;

    @BeforeEach
    void setUp() {
        sutCalls = 0;
        generator = new CombinatorialGenerator();
        converter = new DateFormatConverter();
        dateParams = List.of(
                List.of("1000", "2023", "2024", "2099", "abcd"), // lower bound, normal, leap, future, invalid
                List.of("00", "01", "02", "04", "13"), // lower invalid, 31-day, February, 30-day, upper invalid
                List.of("00", "01", "29", "30", "31"), // lower invalid, lower valid, leap bound, 30 day bound, 31d
                                                       // bound
                List.of("-", "/")); // valid, invalid
    }

    // Helper methods
    private void verifyTests(List<List<String>> tests) {
        for (List<String> combo : tests) {
            sutCalls++;
            String dateStr = combo.get(0) + combo.get(3) + combo.get(1) + combo.get(3) + combo.get(2);

            if (isValidDate(dateStr)) {
                String expected = combo.get(2) + "/" + combo.get(1) + "/" + combo.get(0);
                assertEquals(expected, converter.convert(dateStr));
            } else {
                assertThrows(IllegalArgumentException.class, () -> converter.convert(dateStr));
            }
        }
    }

    private boolean isValidDate(String dateStr) {
        if (!dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return false;
        }
        try {
            LocalDate.parse(dateStr);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    @Test
    void testACoC() {
        List<List<String>> tests = generator.allCombinations(dateParams);
        assertEquals(250, tests.size());
        verifyTests(tests);
    }

    @Test
    void testECC() {
        List<List<String>> tests = generator.eachChoice(dateParams);
        assertEquals(5, tests.size());
        verifyTests(tests);
    }

    @Test
    void testPWC() {
        List<List<String>> tests = generator.pairwise(dateParams);
        assertTrue(tests.size() > 0 && tests.size() < 250);
        verifyTests(tests);
    }

    @Test
    void testBCC() {
        List<List<String>> tests = generator.baseChoice(dateParams, List.of("2023", "04", "30", "-"));
        assertEquals(14, tests.size());
        verifyTests(tests);
    }

    @Test
    void testTWise3() {
        List<List<String>> tests = generator.tWise(dateParams, 3);
        assertTrue(tests.size() > 9 && tests.size() < 250);
        verifyTests(tests);
    }

    @Test
    void testTWise4() {
        List<List<String>> tests = generator.tWise(dateParams, 4);
        assertEquals(250, tests.size());
        verifyTests(tests);
    }

    @Test
    void testNullInput() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert(null));
    }

    @Test
    void testEmptyInput() {
        sutCalls++;
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> converter.convert(""));
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }
    

    @AfterEach
    void reportCount(TestInfo testInfo) {
        if ("1".equals(System.getenv("COUNT_CASES"))) {
            System.out.println(
                    "CASE_COUNT: "
                            + testInfo.getTestMethod().get().getName()
                            + " = " + sutCalls);
        }
    }
}