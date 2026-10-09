package net.vinograd.technicalserviceapi.request.dto.filter;

import net.vinograd.technicalserviceapi.request.dto.filter.validation.ValidDataRange;
import org.jspecify.annotations.NullMarked;

import java.time.LocalDate;

@NullMarked
@ValidDataRange
public record DateRange(LocalDate from, LocalDate to) {

    @Override
    public String toString() {
        return from + "-" + to;
    }

}