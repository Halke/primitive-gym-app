package PrimitiveGymApp.model;

import PrimitiveGymApp.constants.Gender;

public class Gymster extends Person {
    float bmi;
    int height;
    float weight;

    static int numberOfGymsters = 0;

    public Gymster(String firstName, String lastName, String dateOfBirth, Gender gender, int height, float weight) {
        super(firstName, lastName, dateOfBirth, gender);

        this.height = height;
        this.weight = weight;

        float heightInMeters = height / 100f;
        bmi = weight / (float) Math.sqrt(heightInMeters);

        numberOfGymsters++;

        id = java.util.UUID.randomUUID().toString();
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        {
            String personDetails = "---GYMSTER DETAILS---\n";
            personDetails += "ID: " + id + "\n";
            personDetails += "NAME: " + firstName + " " + lastName + "\n";
            personDetails += "GENDER: " + gender.toString() + "\n";
            personDetails += "DATE OF BIRTH: " + dateOfBirth + "\n";
            personDetails += "HEIGHT: " + height + "cm\n" +
                    "WEIGHT: " + String.format("%.2f", weight) + "kg\n" +
                    "BMI: " + String.format("%.2f", bmi) + "\n";

            return personDetails;
        }
    }
}
