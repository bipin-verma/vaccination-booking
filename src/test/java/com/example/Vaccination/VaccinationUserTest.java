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
        Father father = new Father();
        father.setTimeAndLocation(new TimeAndLocation());
        father.setVaccine(new Covid());

        Mother mother = new Mother();
        mother.setTimeAndLocation(new TimeAndLocation());
        mother.setVaccine(new Polio());

        Self self = new Self();
        self.setTimeAndLocation(new TimeAndLocation());
        self.setVaccine(new Typhoid());

        Spouse spouse = new Spouse();
        spouse.setTimeAndLocation(new TimeAndLocation());
        spouse.setVaccine(new Covid());

        return Stream.of(
                Arguments.of(father, "Covid"),
                Arguments.of(mother, "Polio"),
                Arguments.of(self, "Typhoid"),
                Arguments.of(spouse, "Covid")
        );
    }
}
