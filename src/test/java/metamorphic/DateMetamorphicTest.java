// AI Use: ChatGPT assisted with SUT execution count instrumentation and error hahandling.
package metamorphic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;

import dateconverter.DateFormatConverter;

public class DateMetamorphicTest {

    private DateFormatConverter converter;
    private int seedCount;
    private int followUpCount;
    private int sutCalls;
    private int skippedCount;

    @BeforeEach
    void setUp() {
        seedCount = 0;
        followUpCount = 0;
        sutCalls = 0;
        skippedCount = 0;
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
            seedCount++;
            sutCalls++;
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedYears) {
                int targetYear = date.getYear() + x;
                boolean isFeb29 = date.getMonthValue() == 2 && date.getDayOfMonth() == 29;
                if (isFeb29 && !Year.isLeap(targetYear)) {
                    skippedCount++;
                    continue;
                }
                LocalDate followUp = date.plusYears(x);
                followUpCount++;
                sutCalls++;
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
            seedCount++;
            sutCalls++;
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedDays) {
                int targetDay = date.getDayOfMonth() + x;
                if (targetDay < 1 || targetDay > date.lengthOfMonth()) {
                    skippedCount++;
                    continue;
                }
                LocalDate followUp = date.plusDays(x);
                followUpCount++;
                sutCalls++;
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
        String seeds[] = { "2024-11-15", "2024-01-15", "2024-08-15" };
        int addedMonths[] = { 1, 10, -4 };
        int executedCount = 0;

        for (String seed : seeds) {
            LocalDate date = LocalDate.parse(seed);
            seedCount++;
            sutCalls++;
            String[] seedOut = converter.convert(seed).split("/");

            for (int x : addedMonths) {
                int targetMonth = date.getMonthValue() + x;
                if (targetMonth < 1 || targetMonth > 12) {
                    skippedCount++;
                    continue;
                }

                int maxDay = YearMonth.of(date.getYear(), targetMonth).lengthOfMonth();
                if (date.getDayOfMonth() > maxDay) {
                    skippedCount++;
                    continue;
                }
                LocalDate followUp = date.plusMonths(x);
                followUpCount++;
                sutCalls++;
                String[] followUpOut = converter.convert(followUp.toString()).split("/");

                assertEquals(seedOut[0], followUpOut[0]);
                assertEquals(Integer.parseInt(seedOut[1]) + x, Integer.parseInt(followUpOut[1]));
                assertEquals(seedOut[2], followUpOut[2]);
                executedCount++;
            }
        }
        assertTrue(executedCount > 0, "No valid MR3 tests were executed. Check seed and addedMonths values.");
    }
    // M4: Look up invalid format seperators and ensure the it throws an exception.
    @Test
    void testM4InvalidFormat() {
        String[] seeds= {"2024-10-15","2020-01-01"};
        String[] invalidSeps = {"/","."};
        for(int i = 0; i < seeds.length; i++){
            seedCount++;
            sutCalls++;
            assertNotNull(converter.convert(seeds[i]));

            for(int j = 0; j < invalidSeps.length; j++){

                String followUp = seeds[i].replace("-", invalidSeps[j]);
                followUpCount++;
                sutCalls++;
                IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> converter.convert(followUp));
                assertTrue(ex.getMessage().contains("Invalid date format"));
            }
        }
        // Null input should fail with the same format error
        seedCount++;
        sutCalls++;
        IllegalArgumentException nullEx = assertThrows(IllegalArgumentException.class, () -> converter.convert(null));
        assertTrue(nullEx.getMessage().contains("Invalid date format"));
    }
    // MR5: Shifting a valid leap day to a non-leap year. Make the calendar date invalid
    @Test
    void testMR5LeapDayToNonLeapYear() {
        String seed = "2020-02-29"; // Leap day
        int[] nonLeapShifts= {1, -1, 2 }; // Non-leap years

        seedCount++;
        sutCalls++;
        assertNotNull(converter.convert(seed));

        int baseYear = Integer.parseInt(seed.substring(0, 4));
        for (int i = 0; i < nonLeapShifts.length; i++) {
        
            String followUp = String.format("%04d-02-29", baseYear + nonLeapShifts[i]);
            followUpCount++;
            sutCalls++;
            assertThrows(IllegalArgumentException.class, () -> converter.convert(followUp));
        }
    }   

    @AfterEach
    void reportCount(TestInfo testInfo) {
        if ("1".equals(System.getenv("COUNT_CASES"))) {
            String name = testInfo.getTestMethod().get().getName();

            System.out.println("SEED_COUNT: " + name + " = " + seedCount);
            System.out.println("FOLLOW_UP_COUNT: " + name + " = " + followUpCount);
            System.out.println("SKIPPED_COUNT: " + name + " = " + skippedCount);
            System.out.println("CASE_COUNT: " + name + " = " + sutCalls);
        }
    }
}