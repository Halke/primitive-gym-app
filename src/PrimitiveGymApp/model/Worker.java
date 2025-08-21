package PrimitiveGymApp.model;

import PrimitiveGymApp.constants.Gender;

public class Worker extends Person {
    static int numberOfWorkers = 0;

    public Worker(String firstName, String lastName, String dateOfBirth, Gender gender) {
        super(firstName, lastName, dateOfBirth, gender);

        numberOfWorkers++;

        id = java.util.UUID.randomUUID().toString();
    }

    @Override
    public String toString()  {
        String personDetails = "---WORKER DETAILS---\n";
        personDetails += "ID: " + id + "\n";
        personDetails += "NAME: " + firstName + " " + lastName + "\n";
        personDetails += "GENDER: " + gender.toString() + "\n";
        personDetails += "DATE OF BIRTH: " + dateOfBirth + "\n";

        return personDetails;
    }
}
