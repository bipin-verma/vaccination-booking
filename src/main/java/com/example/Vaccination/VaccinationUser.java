package com.example.Vaccination;

abstract class VaccinationUser implements User {

    private final String userType;
    private final Vaccine vaccine;
    private String name;
    private int age;
    private boolean vaccinated;
    private TimeAndLocation timeAndLocation;

    protected VaccinationUser(String userType, TimeAndLocation timeAndLocation, Vaccine vaccine) {
        this.userType = userType;
        this.timeAndLocation = timeAndLocation;
        this.vaccine = vaccine;
    }

    @Override
    public Vaccine getVaccineDetails() {
        return vaccine;
    }

    @Override
    public void setUserDetails(String name, int age, TimeAndLocation timeAndLocation) {
        this.name = name;
        this.age = age;
        this.timeAndLocation = timeAndLocation;
    }

    @Override
    public void setAppointment() {
        vaccinated = true;
    }

    @Override
    public boolean IsVaccinated() {
        return vaccinated;
    }

    String getBookingSummary() {
        return "Hello " + name + ", appointment booked for " + userType + " with " + vaccine.getType()
                + " vaccine on " + timeAndLocation.getDetails();
    }

    String getUserType() {
        return userType;
    }

    int getAge() {
        return age;
    }
}
