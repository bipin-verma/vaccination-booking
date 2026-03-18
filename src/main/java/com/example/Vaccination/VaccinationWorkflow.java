package com.example.Vaccination;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;

public class VaccinationWorkflow {

    private final ApplicationContext context;
    private final Scanner scanner;
    private final Map<String, User> userCache = new HashMap<>();

    public VaccinationWorkflow(ApplicationContext context, Scanner scanner) {
        this.context = context;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Welcome to the Vaccination Application");

        while (true) {
            String vaccineType = getVaccineType();
            Integer userChoice = promptForMenuChoice(
                    "Whom do you want to vaccinate:",
                    "1. Father",
                    "2. Mother",
                    "3. Self",
                    "4. Spouse",
                    "5. Exit"
            );

            if (userChoice == 5) {
                System.out.println("Thank you for using the vaccination booking system.");
                return;
            }

            String beanId = getUserBeanId(userChoice, vaccineType);
            User user = userCache.get(beanId);

            if (user != null && user.IsVaccinated()) {
                System.out.println(capitalize(getUserLabel(userChoice)) + " has already received the vaccine.");
            } else {
                user = context.getBean(beanId, User.class);
                TimeAndLocation appointment = context.getBean("timeAndLocation", TimeAndLocation.class);

                String name = promptForNonBlank("Name:");
                Integer age = promptForPositiveInteger("Age:");
                String date = promptForNonBlank("Appointment date (YYYY-MM-DD):");
                String time = promptForNonBlank("Appointment time (HH:MM AM/PM):");
                String location = promptForNonBlank("Appointment location:");

                appointment.setDetails(time, location, date);
                user.setUserDetails(name, age, appointment);
                user.setAppointment();
                userCache.put(beanId, user);

                VaccinationUser vaccinationUser = (VaccinationUser) user;
                System.out.println(vaccinationUser.getBookingSummary());
            }

            Integer continueChoice = promptForMenuChoice(
                    "Do you want to register for someone else?",
                    "1. Yes",
                    "2. No"
            );

            if (continueChoice == 2) {
                System.out.println("Thank you for using the vaccination booking system.");
                return;
            }
        }
    }

    private String getVaccineType() {
        Integer vaccineChoice = promptForMenuChoice(
                "Please choose your vaccine preference:",
                "1. Covid",
                "2. Polio",
                "3. Typhoid"
        );

        return switch (vaccineChoice) {
            case 1 -> "covid";
            case 2 -> "polio";
            case 3 -> "typhoid";
            default -> throw new IllegalArgumentException("Unsupported vaccine choice: " + vaccineChoice);
        };
    }

    private String getUserBeanId(int userChoice, String vaccineType) {
        return getUserLabel(userChoice) + capitalize(vaccineType);
    }

    private String getUserLabel(int userChoice) {
        return switch (userChoice) {
            case 1 -> "father";
            case 2 -> "mother";
            case 3 -> "self";
            case 4 -> "spouse";
            default -> throw new IllegalArgumentException("Unsupported user choice: " + userChoice);
        };
    }

    private Integer promptForMenuChoice(String prompt, String... options) {
        while (true) {
            System.out.println(prompt);
            for (String option : options) {
                System.out.println(option);
            }

            Integer value = parseInteger(readLine());
            if (value != null && value >= 1 && value <= options.length) {
                return value;
            }

            System.out.println("Invalid choice.");
        }
    }

    private String promptForNonBlank(String prompt) {
        while (true) {
            System.out.println(prompt);
            String value = readLine();
            if (value != null && !value.isBlank()) {
                return value;
            }

            System.out.println("Value cannot be blank. Please try again.");
        }
    }

    private Integer promptForPositiveInteger(String prompt) {
        while (true) {
            System.out.println(prompt);
            Integer value = parseInteger(readLine());
            if (value != null && value > 0) {
                return value;
            }

            System.out.println("Please enter a valid positive number.");
        }
    }

    private String readLine() {
        if (!scanner.hasNextLine()) {
            return null;
        }

        return scanner.nextLine().trim();
    }

    private Integer parseInteger(String input) {
        if (input == null || input.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private String capitalize(String value) {
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }
}
