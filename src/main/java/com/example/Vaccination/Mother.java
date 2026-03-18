package com.example.Vaccination;

import com.example.Vaccination.User;

/**
 * This class is an implementation of a User Interface based on the selection
 * in the console the user type is selected.You need to complete this class
 * based on the following tasks.
 * <p>
 * Tasks:
 * a.Override the methods of User Interface.
 * b.Adding common attributes:
 * 1. String name
 * 2. Integer age
 * 3. boolean isVaccinated
 * 4. TimeAndLocation(class), vaccine(interface), both are injected by the constructor method.
 * 5. The arguments of the constructor for all users should be like "public User(TimeAndLocation timeAndLocation, Vaccine vaccine)"
 * c.Build the logic for all the methods based on the description mentioned in the User Interface.
 **/
public class Mother extends VaccinationUser {

    public Mother(TimeAndLocation timeAndLocation, Vaccine vaccine) {
        super("mother", timeAndLocation, vaccine);
    }
}

