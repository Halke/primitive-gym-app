package PrimitiveGymApp.model;

import PrimitiveGymApp.constants.Gender;

import java.util.ArrayList;
import java.util.Scanner;

public class LocalRepository {
    private final ArrayList<Gymster> gymsters;
    private final ArrayList<Worker> workers;
    private final Scanner scanner = new Scanner(System.in);

    public LocalRepository() {
        gymsters = new ArrayList<>();
        workers = new ArrayList<>();
    }

    public ArrayList<Gymster> getGymsters() {
        return gymsters;
    }

    public ArrayList<Worker> getWorkers() {
        return workers;
    }

    public void addGymster() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Date of Birth: ");
        String dateOfBirth = scanner.nextLine();

        System.out.print("Gender[M/F/O]: ");
        char genderChar = scanner.next().charAt(0);
        Gender gender;

        if (genderChar == 'M') {
            gender = Gender.Male;
        } else if (genderChar == 'F') {
            gender = Gender.Female;
        } else {
            gender = Gender.Other;
        }

        System.out.print("Height: ");
        int height = scanner.nextInt();

        System.out.print("Weight: ");
        float weight = scanner.nextFloat();

        var newGymster = new Gymster(firstName, lastName, dateOfBirth, gender, height, weight);

        gymsters.add(newGymster);
    }

    public void addWorker() {
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Date of Birth: ");
        String dateOfBirth = scanner.nextLine();

        System.out.print("Gender[M/F/O]: ");
        char genderChar = scanner.next().charAt(0);
        Gender gender;

        if (genderChar == 'M') {
            gender = Gender.Male;
        } else if (genderChar == 'F') {
            gender = Gender.Female;
        } else {
            gender = Gender.Other;
        }

        var newWorker = new Worker(firstName, lastName, dateOfBirth, gender);

        workers.add(newWorker);
    }

    public boolean removeGymster(String gymsterId) {
        return gymsters.removeIf(g -> g.getId().equals(gymsterId));
    }

    public boolean removeWorker(String workerId) {
        return workers.removeIf(w -> w.getId().equals(workerId));
    }
}
