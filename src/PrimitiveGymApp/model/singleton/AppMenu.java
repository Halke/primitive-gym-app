package PrimitiveGymApp.model.singleton;

import PrimitiveGymApp.model.Gymster;
import PrimitiveGymApp.model.LocalRepository;
import PrimitiveGymApp.model.Worker;

import java.util.Scanner;

public class AppMenu {
    private final LocalRepository localRepository;
    private static boolean appRunning;

    private static final Scanner scanner = new Scanner(System.in);

    private AppMenu() {
        localRepository = new LocalRepository();
        appRunning = true;
    }

    private static class AppMenuHelper {
        private static final AppMenu INSTANCE = new AppMenu();
    }

    public static AppMenu getInstance() {
        return AppMenuHelper.INSTANCE;
    }

    public static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");

            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                // For Linux/Mac
                Runtime.getRuntime().exec("clear");
            }
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }

    public static String getMenu() {
        StringBuilder menu = new StringBuilder();

        menu.append("---MENU---\n");
        menu.append("1) Show all workers\n");
        menu.append("2) Show all gymsters\n");
        menu.append("3) Add worker\n");
        menu.append("4) Add gymster\n");
        menu.append("5) Remove worker\n");
        menu.append("6) Remove gymster\n");
        menu.append("0) EXIT\n");

        return menu.toString();
    }

    static void pressEnterAndClearConsole() {
        System.out.println("Press ENTER to continue...");
        String choice = scanner.nextLine();

        System.out.println();

        clearConsole();
    }

    public void selectMenuOption() {
        int selectedOption = -1;

        while (appRunning || selectedOption < 0 || selectedOption > 6) {
            System.out.print(getMenu());

            System.out.println();

            System.out.print("Select an option: ");
            selectedOption = scanner.nextInt();

            performAction(selectedOption);

            pressEnterAndClearConsole();
        }
    }

    private void performAction(int option) {
        switch (option) {
            case 0:
                appRunning = false;
                break;
            case 1:
                showAllWorkers();
                break;
            case 2:
                showAllGymsters();
                break;
            case 3:
                addWorker();
                break;
            case 4:
                addGymster();
                break;
            case 5:
                removeWorker();
                break;
            case 6:
                removeGymster();
                break;
            default:
                break;
        }
    }

    private void showAllWorkers() {
        for (Worker w : localRepository.getWorkers()) {
            System.out.println(w.toString());
            System.out.println();
        }
    }

    private void addWorker() {
        System.out.println("---ADDING NEW WORKER---\n");

        localRepository.addWorker();
    }

    private void removeWorker() {
        System.out.println("---REMOVING WORKER---\n");

        System.out.print("Remove worker with ID: ");
        String userInputId = scanner.next();

        System.out.println();

        boolean isRemoved = localRepository.removeWorker(userInputId);

        if (isRemoved) {
            System.out.println("Worker with ID: " + userInputId + " has been removed.");
        } else {
            System.out.println("Worker with ID: " + userInputId + " cannot be found.");
        }
    }

    private void showAllGymsters() {
        for (Gymster g : localRepository.getGymsters()) {
            System.out.println(g.toString());
            System.out.println();
        }
    }

    private void addGymster() {
        System.out.println("---ADDING NEW GYMSTER---\n");
        localRepository.addGymster();
    }

    private void removeGymster() {
        System.out.println("---REMOVING GYMSTER---\n");

        System.out.print("Remove gymster with ID: ");
        String userInputId = scanner.next();

        System.out.println();

        boolean isRemoved = localRepository.removeGymster(userInputId);

        if (isRemoved) {
            System.out.println("Gymster with ID: " + userInputId + " has been removed.");
        } else {
            System.out.println("Gymster with ID: " + userInputId + " cannot be found.");
        }
    }
}
