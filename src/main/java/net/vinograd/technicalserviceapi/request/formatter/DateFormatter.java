package net.vinograd.technicalserviceapi.request.formatter;

import net.vinograd.technicalserviceapi.request.dto.filter.DateRange;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class DateFormatter implements Formatter<DateRange> {

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    @Override
    public DateRange parse(String text, Locale locale) throws ParseException {
        String[] split = text.trim().split("(?<=\\d{4})-(?=\\d{2}-\\d{2}-\\d{4})");

        if (split.length != 2)
            throw new ParseException(text, 0);

        return new DateRange(LocalDate.parse(split[0], DATE_FORMATTER), LocalDate.parse(split[1], DATE_FORMATTER));
    }

    @Override
    public String print(DateRange object, Locale locale) {
        return object.toString();
    }

}