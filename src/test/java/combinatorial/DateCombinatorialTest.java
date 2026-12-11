// AI Use: ChatGPT assisted with SUT execution count instrumentation.
package combinatorial;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
                List.of("2023", "2024", "1900", "2000", "abcd"),
                List.of("00", "01", "02", "04", "12", "13"),
                List.of("00", "01", "28", "29", "30", "31", "32"),
                List.of("-", "/")); // valid, invalid
    }

    // Helper methods
    private void verifyTests(List<List<String>> tests) {
        for (List<String> combo : tests) {
            sutCalls++;
            String dateStr = combo.get(0) + combo.get(3) + combo.get(1) + combo.get(3) + combo.get(2);

            if (expectedValid(combo.get(0), combo.get(1), combo.get(2), combo.get(3))) {
                String expected = combo.get(2) + "/" + combo.get(1) + "/" + combo.get(0);
                assertEquals(expected, converter.convert(dateStr));
            } else {
                assertThrows(IllegalArgumentException.class, () -> converter.convert(dateStr));
            }
        }
    }

    private static boolean isLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    private static int daysInMonth(int month, int year) {
        switch (month) {
            case 2:
                return isLeap(year) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    private static boolean isDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9')
                return false;
        }
        return !s.isEmpty();
    }

    private static boolean expectedValid(String year, String month, String day, String sep) {
        if (!sep.equals("-") || !isDigits(year))
            return false;
        int y = Integer.parseInt(year);
        int m = Integer.parseInt(month);
        int d = Integer.parseInt(day);
        if (m < 1 || m > 12)
            return false;
        return d >= 1 && d <= daysInMonth(m, y);
    }

    @Test
    void testACoC() {
        List<List<String>> tests = generator.allCombinations(dateParams);
        assertEquals(420, tests.size());
        verifyTests(tests);
    }

    @Test
    void testECC() {
        List<List<String>> tests = generator.eachChoice(dateParams);
        assertEquals(7, tests.size());
        verifyTests(tests);
    }

    @Test
    void testPWC() {
        List<List<String>> tests = generator.pairwise(dateParams);
        assertTrue(tests.size() > 0 && tests.size() < 420);
        verifyTests(tests);
    }

    @Test
    void testBCC() {
        List<List<String>> tests = generator.baseChoice(dateParams, List.of("2023", "04", "30", "-"));
        assertEquals(17, tests.size());
        verifyTests(tests);
    }

    @Test
    void testTWise3() {
        List<List<String>> tests = generator.tWise(dateParams, 3);
        assertTrue(tests.size() > 9 && tests.size() < 420);
        verifyTests(tests);
    }

    @Test
    void testTWise4() {
        List<List<String>> tests = generator.tWise(dateParams, 4);
        assertEquals(420, tests.size());
        verifyTests(tests);
    }

    @Test
    void testNullInput() {
        sutCalls++;
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> converter.convert(null));
        assertTrue(exception.getMessage().contains("Invalid date format"));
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