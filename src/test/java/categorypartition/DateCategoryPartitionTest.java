// AI Use: ChatGPT assisted with SUT execution count instrumentation.
package categorypartition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;
import static org.junit.jupiter.api.Assertions.*;

import dateconverter.DateFormatConverter;

public class DateCategoryPartitionTest {

    private DateFormatConverter converter;
    private int sutCalls;

    @BeforeEach
    void setUp() {
        sutCalls = 0;
        converter = new DateFormatConverter();
    }

    // Error frames (TF1 - TF6)
    @Test
    void testTF1() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert(null));
    }

    @Test
    void testTF2() {
        sutCalls++;
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> converter.convert(""));
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testTF3() {
        sutCalls++;
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> converter.convert("2024/01/15"));
        assertTrue(exception.getMessage().contains("Invalid date format"));
    }

    @Test
    void testTF4() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-13-15"));
    }

    @Test
    void testTF5() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-01-00"));
    }

    @Test
    void testTF6() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-01-32"));
    }

    // 31-day month (TF7 - TF10)
    @Test
    void testTF7() {
        sutCalls++;
        assertEquals("15/01/2024", converter.convert("2024-01-15"));
    }

    @Test
    void testTF8() {
        sutCalls++;
        assertEquals("29/01/2024", converter.convert("2024-01-29"));
    }

    @Test
    void testTF9() {
        sutCalls++;
        assertEquals("30/01/2024", converter.convert("2024-01-30"));
    }

    @Test
    void testTF10() {
        sutCalls++;
        assertEquals("31/01/2024", converter.convert("2024-01-31"));
    }

    // 30-day month (TF11 - TF14)
    @Test
    void testTF11() {
        sutCalls++;
        assertEquals("15/04/2024", converter.convert("2024-04-15"));
    }

    @Test
    void testTF12() {
        sutCalls++;
        assertEquals("29/04/2024", converter.convert("2024-04-29"));
    }

    @Test
    void testTF13() {
        sutCalls++;
        assertEquals("30/04/2024", converter.convert("2024-04-30"));
    }

    @Test
    void testTF14() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-04-31"));
    }

    // February, Leap year (TF15 - TF18)
    @Test
    void testTF15() {
        sutCalls++;
        assertEquals("28/02/2024", converter.convert("2024-02-28"));
    }

    @Test
    void testTF16() {
        sutCalls++;
        assertEquals("29/02/2024", converter.convert("2024-02-29"));
    }

    @Test
    void testTF17() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-02-30"));
    }

    @Test
    void testTF18() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-02-31"));
    }

    // February, Non-leap year (TF19 - TF22)
    @Test
    void testTF19() {
        sutCalls++;
        assertEquals("28/02/2023", converter.convert("2023-02-28"));
    }

    @Test
    void testTF20() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-29"));
    }

    @Test
    void testTF21() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-30"));
    }

    @Test
    void testTF22() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-31"));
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