package categorypartition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import dateconverter.DateFormatConverter;

public class DateCategoryPartitionTest {

    private DateFormatConverter converter;

    @BeforeEach
    void setUp() {
        converter = new DateFormatConverter();
    }

    // Error frames (TF1 - TF6)
    @Test void testTF1() { assertThrows(IllegalArgumentException.class, () -> converter.convert(null)); }
    @Test void testTF2() { assertThrows(IllegalArgumentException.class, () -> converter.convert("")); }
    @Test void testTF3() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024/01/15")); }
    @Test void testTF4() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-13-15")); }
    @Test void testTF5() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-01-00")); }
    @Test void testTF6() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-01-32")); }

    // 31-day month (TF7 - TF10)
    @Test void testTF7()  { assertEquals("15/01/2024", converter.convert("2024-01-15")); }
    @Test void testTF8()  { assertEquals("29/01/2024", converter.convert("2024-01-29")); }
    @Test void testTF9()  { assertEquals("30/01/2024", converter.convert("2024-01-30")); }
    @Test void testTF10() { assertEquals("31/01/2024", converter.convert("2024-01-31")); }

    // 30-day month (TF11 - TF14)
    @Test void testTF11() { assertEquals("15/04/2024", converter.convert("2024-04-15")); }
    @Test void testTF12() { assertEquals("29/04/2024", converter.convert("2024-04-29")); }
    @Test void testTF13() { assertEquals("30/04/2024", converter.convert("2024-04-30")); }
    @Test void testTF14() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-04-31")); }

    // February, Leap year (TF15 - TF18)
    @Test void testTF15() { assertEquals("28/02/2024", converter.convert("2024-02-28")); }
    @Test void testTF16() { assertEquals("29/02/2024", converter.convert("2024-02-29")); }
    @Test void testTF17() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-02-30")); }
    @Test void testTF18() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2024-02-31")); }

    // February, Non-leap year (TF19 - TF22)
    @Test void testTF19() { assertEquals("28/02/2023", converter.convert("2023-02-28")); }
    @Test void testTF20() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-29")); }
    @Test void testTF21() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-30")); }
    @Test void testTF22() { assertThrows(IllegalArgumentException.class, () -> converter.convert("2023-02-31")); }
}