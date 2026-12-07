package metamorphic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;

import dateconverter.DateFormatConverter;

public class DateMetamorphicTest {

    private DateFormatConverter converter;

    @BeforeEach
    void setUp() {
        converter = new DateFormatConverter();
    }

    // MR1: Shifts year by x years
    @Test
    void testMR1Year() {
        String seeds[] = { "2024-10-15", "2020-01-01", "2023-12-31" };
        int addedYears[] = { 1, 10, -4 };
        int executedCount = 0;

        for (String seed : seeds) {
            LocalDate date = LocalDate.parse(seed);
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedYears) {
                int targetYear = date.getYear() + x;
                boolean isFeb29 = date.getMonthValue() == 2 && date.getDayOfMonth() == 29;
                if (isFeb29 && !Year.isLeap(targetYear)) {
                    continue;
                }
                LocalDate followUp = date.plusYears(x);
                String[] followUpOut = converter.convert(followUp.toString()).split("/");
                
                assertEquals(seedOut[0], followUpOut[0]);
                assertEquals(seedOut[1], followUpOut[1]);
                assertEquals(Integer.parseInt(seedOut[2]) + x, Integer.parseInt(followUpOut[2]));
                executedCount++;
            }
        }
        assertTrue(executedCount > 0, "No valid MR1 tests were executed. Check seed and addedYears values.");
    }

    // MR2: Shifts day by x days
    @Test
    void testMR2Day() {
        String seeds[] = { "2023-10-07", "2023-10-14", "2023-10-27" };
        int addedDays[] = { 1, 10, -4 };
        int executedCount = 0;

        for (String seed : seeds) {
            LocalDate date = LocalDate.parse(seed);
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedDays) {
                int targetDay = date.getDayOfMonth() + x;
                if (targetDay < 1 || targetDay > date.lengthOfMonth()) {
                    continue;
                }
                LocalDate followUp = date.plusDays(x);
                String[] followUpOut = converter.convert(followUp.toString()).split("/");

                assertEquals(Integer.parseInt(seedOut[0]) + x, Integer.parseInt(followUpOut[0]));
                assertEquals(seedOut[1], followUpOut[1]);
                assertEquals(seedOut[2], followUpOut[2]);
                executedCount++;
            }
        }
        assertTrue(executedCount > 0, "No valid MR2 tests were executed. Check seed and addedDays values.");
    }

    // MR3: Shifts month by x months
    @Test
    void testMR3Month() {
        String seeds[] = { "2024-11-15", "2024-01-15", "2024-08-15"};
        int addedMonths[] = { 1, 10, -4 };
        int executedCount = 0;

        for (String seed : seeds) {
            LocalDate date = LocalDate.parse(seed);
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedMonths) {
                int targetMonth = date.getMonthValue() + x;
                if (targetMonth < 1 || targetMonth > 12) {
                    continue;
                }

                int maxDay = YearMonth.of(date.getYear(), targetMonth).lengthOfMonth();
                if (date.getDayOfMonth() > maxDay) {
                    continue;
                }
                LocalDate followUp = date.plusMonths(x);
                String[] followUpOut = converter.convert(followUp.toString()).split("/");

                assertEquals(seedOut[0], followUpOut[0]);
                assertEquals(Integer.parseInt(seedOut[1]) + x, Integer.parseInt(followUpOut[1]));
                assertEquals(seedOut[2], followUpOut[2]);
                executedCount++;
            }
        }
        assertTrue(executedCount > 0, "No valid MR3 tests were executed. Check seed and addedMonths values.");
    }
}