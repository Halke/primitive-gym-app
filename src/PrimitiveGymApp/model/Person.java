package PrimitiveGymApp.model;

import PrimitiveGymApp.constants.Gender;

public abstract class Person {
    String id;
    String firstName;
    String lastName;
    String dateOfBirth;
    Gender gender;

    static int numberOfPeople = 0;

    public Person(String firstName, String lastName, String dateOfBirth, Gender gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        numberOfPeople++;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void showPersonWithIds() {
        System.out.println(String.format("%s - %s %s", firstName, lastName, dateOfBirth));
    }

    public abstract String toString();
}
