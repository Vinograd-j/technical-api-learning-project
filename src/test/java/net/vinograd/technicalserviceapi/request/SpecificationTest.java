package net.vinograd.technicalserviceapi.request;

import net.vinograd.technicalserviceapi.equipment.model.Equipment;
import net.vinograd.technicalserviceapi.equipment.repository.EquipmentJpaRepository;
import net.vinograd.technicalserviceapi.request.dto.filter.DateRange;
import net.vinograd.technicalserviceapi.request.model.MaintenanceRequest;
import net.vinograd.technicalserviceapi.request.repository.MaintenanceRequestJpaRepository;
import net.vinograd.technicalserviceapi.request.repository.specification.MaintenanceSpecification;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.jpa.domain.PredicateSpecification;

import java.math.BigDecimal;
import java.time.*;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
public class SpecificationTest {

    @Autowired
    private MaintenanceRequestJpaRepository jpaRepository;

    @Autowired
    private EquipmentJpaRepository equipmentJpaRepository;

    @ParameterizedTest
    @MethodSource("dateRanges")
    void shouldFilterDateBetween(
            LocalDate from,
            LocalDate to,

            int hour,
            int minute,
            int second,

            int expectedSize
    ) {
        Equipment equipment = equipmentJpaRepository.save(
                new Equipment("", "")
        );

        MaintenanceRequest request = new MaintenanceRequest(
                equipment,
                new BigDecimal("123"),
                LocalDateTime.of(2026, 10, 10, hour, minute, second)
                        .toInstant(ZoneOffset.UTC)
        );

        jpaRepository.save(request);

        PredicateSpecification<@NonNull MaintenanceRequest> specs =
                PredicateSpecification.allOf(
                        MaintenanceSpecification.createdBetween(
                                new DateRange(from, to)
                        )
                );

        List<MaintenanceRequest> all = jpaRepository.findAll(specs);

        assertEquals(expectedSize, all.size());
    }

    static Stream<Arguments> dateRanges() {
        return Stream.of(
                Arguments.of(
                        LocalDate.of(2026, 10, 10),
                        LocalDate.of(2026, 10, 10),
                        23, 59, 59,
                        1
                ),
                Arguments.of(
                        LocalDate.of(2026, 10, 10),
                        LocalDate.of(2026, 12, 10),
                        0, 0, 0,
                        1
                ),
                Arguments.of(
                        LocalDate.of(2026, 9, 10),
                        LocalDate.of(2026, 10, 10),
                        23, 59, 59,
                        1
                ),
                Arguments.of(
                        LocalDate.of(2026, 8, 10),
                        LocalDate.of(2026, 9, 10),
                        0, 0, 0,
                        0
                ),
                Arguments.of(
                        LocalDate.of(2026, 8, 10),
                        LocalDate.of(2026, 9, 10),
                        0, 0, 0,
                        0
                )
        );
    }
}