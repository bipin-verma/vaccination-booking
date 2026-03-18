package com.example.Vaccination;

abstract class VaccinationUser implements User {

    private final String userType;
    private String name;
    private int age;
    private boolean vaccinated;
    private TimeAndLocation timeAndLocation;
    private Vaccine vaccine;

    protected VaccinationUser(String userType) {
        this.userType = userType;
    }

    @Override
    public void setTimeAndLocation(TimeAndLocation timeAndLocation) {
        this.timeAndLocation = timeAndLocation;
    }

    @Override
    public void setVaccine(Vaccine vaccine) {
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
