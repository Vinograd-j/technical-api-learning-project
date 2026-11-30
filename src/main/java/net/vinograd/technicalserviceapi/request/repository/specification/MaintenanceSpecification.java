package net.vinograd.technicalserviceapi.request.repository.specification;

import net.vinograd.technicalserviceapi.request.dto.filter.DateRange;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.domain.PredicateSpecification;

import java.math.BigDecimal;
import java.time.ZoneOffset;

public class MaintenanceSpecification {

    public static PredicateSpecification<@NonNull MaintenanceRequest> hasStatus(MaintenanceRequest.Status status) {
        if (status == null)
            return PredicateSpecification.unrestricted();

        return (from, cb) -> cb.equal(from.get("status"), status);
    }

    public static PredicateSpecification<@NonNull MaintenanceRequest> minPrice(BigDecimal price) {
        if (price == null)
            return PredicateSpecification.unrestricted();

        return (from, cb) -> cb.greaterThanOrEqualTo(from.get("estimatedCost"), price);
    }

    public static PredicateSpecification<@NonNull MaintenanceRequest> maxPrice(BigDecimal price) {
        if (price == null)
            return PredicateSpecification.unrestricted();

        return (from, cb) -> cb.lessThanOrEqualTo(from.get("estimatedCost"), price);
    }

    public static PredicateSpecification<@NonNull MaintenanceRequest> createdBetween(DateRange range) {
        if (range == null)
            return PredicateSpecification.unrestricted();

        return (from, cb) ->
                (cb.and(
                        cb.greaterThanOrEqualTo(from.get("createdAt"),
                                range.from().atStartOfDay(ZoneOffset.UTC).toInstant()),
                        cb.lessThanOrEqualTo(from.get("createdAt"),
                                range.to().plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant()))
                );
    }

}