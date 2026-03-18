# Vaccination Booking

Vaccination Booking is a Java 17 console application that uses Spring XML bean configuration to schedule vaccine appointments for different family members. In `v2`, the project keeps the `v1` booking flow and moves the user-vaccine wiring to setter-based dependency injection.

## GitHub Metadata

- Suggested repository description: `Java 17 Spring console app for booking family vaccination appointments using Spring XML setter injection.`
- Suggested topics: `java`, `java-17`, `spring-framework`, `spring`, `maven`, `xml-configuration`, `dependency-injection`, `junit5`, `oop`, `console-application`, `vaccination-system`, `learning-project`, `portfolio-project`

## Tech Stack

- Java 17
- Maven
- Spring Framework XML configuration
- JUnit 5

## Project Overview

The application models a simple vaccination-booking workflow:

- `Covid`, `Polio`, and `Typhoid` implement the `Vaccine` interface.
- `Father`, `Mother`, `Self`, and `Spouse` represent the available user types.
- `TimeAndLocation` stores appointment scheduling details.
- `VaccinationWorkflow` manages console interaction, input validation, and duplicate-booking checks.
- `ApplicationContext.xml` wires user-vaccine combinations as Spring beans using setter injection in `v2`.

## Current Flow

1. The application starts in `VaccinationApplication`.
2. Spring loads `ApplicationContext.xml`.
3. The user selects a vaccine type.
4. The user selects which family member to vaccinate.
5. The application collects name, age, date, time, and location.
6. The selected user bean stores the appointment details and marks the booking as completed.
7. The application prints the booking summary.
8. If the same user-vaccine combination is chosen again in the same session, the app reports it as already vaccinated.
9. Spring injects `Vaccine` and `TimeAndLocation` into each user bean through XML property wiring.

## Flow Diagram

```mermaid
flowchart TD
    A["Start: VaccinationApplication.main()"] --> B["Load Spring XML context<br/>ApplicationContext.xml"]
    B --> C["Show vaccine selection menu"]
    C --> D["Show family member selection menu"]
    D --> E{"User choice"}
    E -->|"1-4"| F["Resolve user-vaccine bean"]
    E -->|"5"| M["Exit application"]
    F --> G{"Already booked in this session?"}
    G -->|"Yes"| H["Show already vaccinated message"]
    G -->|"No"| I["Collect name, age, date, time, and location"]
    I --> J["Set appointment details"]
    J --> K["Print booking summary"]
    H --> L{"Register another?"}
    K --> L
    L -->|"Yes"| C
    L -->|"No"| M
```

## How To Run

```bash
mvn test
mvn package
java -jar target/vaccination-booking-0.0.1-SNAPSHOT.jar
```

If you prefer the Maven Wrapper, use `mvnw.cmd` on Windows or `./mvnw` on Unix-like systems.

## Sample Output

```text
Welcome to the Vaccination Application
Please choose your vaccine preference:
1. Covid
2. Polio
3. Typhoid
Whom do you want to vaccinate:
1. Father
2. Mother
3. Self
4. Spouse
5. Exit
Hello Bipin, appointment booked for father with Covid vaccine on 10:00 AM at Pune on 2026-04-01
Thank you for using the vaccination booking system.
```

## Known Limitations

- The application is console-based and does not expose a REST API.
- Appointment data is stored only for the current runtime session.
- There is no persistent storage, cancellation flow, or slot capacity management.

## Why This Repo Exists

This repository is intended as a learning and portfolio project that shows:

- Spring XML bean wiring
- interface-based design
- console workflow handling
- appointment modeling with shared dependencies
- automated tests for wiring and runtime behavior
- progression from constructor injection in `v1` to setter injection in `v2`
