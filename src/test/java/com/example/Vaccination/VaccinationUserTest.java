package com.example.Vaccination;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class VaccinationUserTest {

    @ParameterizedTest
    @MethodSource("userCases")
    void storesAppointmentStateAndReturnsSelectedVaccine(User user, String expectedType) {
        TimeAndLocation timeAndLocation = new TimeAndLocation();
        timeAndLocation.setDetails("10:00 AM", "Pune", "2026-03-18");

        user.setUserDetails("Bipin", 25, timeAndLocation);

        assertFalse(user.IsVaccinated());
        assertEquals(expectedType, user.getVaccineDetails().getType());

        user.setAppointment();

        assertTrue(user.IsVaccinated());
    }

    private static Stream<Arguments> userCases() {
        return Stream.of(
                Arguments.of(new Father(new TimeAndLocation(), new Covid()), "Covid"),
                Arguments.of(new Mother(new TimeAndLocation(), new Polio()), "Polio"),
                Arguments.of(new Self(new TimeAndLocation(), new Typhoid()), "Typhoid"),
                Arguments.of(new Spouse(new TimeAndLocation(), new Covid()), "Covid")
        );
    }
}
