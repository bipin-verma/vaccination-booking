package com.example.Vaccination;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.ClassPathXmlApplicationContext;

class VaccinationWorkflowTest {

    @Test
    void booksCovidAppointmentForFather() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
            VaccinationWorkflow workflow = new VaccinationWorkflow(
                    context,
                    scannerFor("1", "1", "Bipin", "52", "2026-04-01", "10:00 AM", "Pune", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Welcome to the Vaccination Application"));
            assertTrue(output.contains("Please choose your vaccine preference:"));
            assertTrue(output.contains("Whom do you want to vaccinate:"));
            assertTrue(output.contains("Hello Bipin, appointment booked for father with Covid vaccine"));
            assertTrue(output.contains("Thank you for using the vaccination booking system."));
        }
    }

    @Test
    void retriesInvalidAgeBeforeBooking() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
            VaccinationWorkflow workflow = new VaccinationWorkflow(
                    context,
                    scannerFor("2", "3", "Bipin", "-1", "25", "2026-04-02", "11:00 AM", "Delhi", "2")
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Please enter a valid positive number."));
            assertTrue(output.contains("Hello Bipin, appointment booked for self with Polio vaccine"));
        }
    }

    @Test
    void skipsDuplicateBookingForSameUserVaccineCombination() {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml")) {
            VaccinationWorkflow workflow = new VaccinationWorkflow(
                    context,
                    scannerFor(
                            "3", "4", "Anaya", "30", "2026-04-03", "09:00 AM", "Mumbai", "1",
                            "3", "4", "2"
                    )
            );

            String output = ConsoleTestSupport.captureOutput(workflow::run);

            assertTrue(output.contains("Hello Anaya, appointment booked for spouse with Typhoid vaccine"));
            assertTrue(output.contains("Spouse has already received the vaccine."));
        }
    }

    private Scanner scannerFor(String... lines) {
        String input = String.join(System.lineSeparator(), lines) + System.lineSeparator();
        return new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }
}
