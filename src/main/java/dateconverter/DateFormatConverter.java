// AI Use: ChatGPT provided Java date format concept explanations.

package dateconverter;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DateFormatConverter {

    public String convert(String dateStr) {
        if (dateStr == null || !dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Invalid date format. Expected YYYY-MM-DD: " + dateStr);
        }

        try {
            LocalDate date = LocalDate.parse(dateStr);
            return String.format("%02d/%02d/%04d",
                    date.getDayOfMonth(),
                    date.getMonthValue(),
                    date.getYear());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid calendar date: " + dateStr, e);
        }
    }
}