import PrimitiveGymApp.model.singleton.AppMenu;

public class Main {


    public static void main(String[] args) {
        System.out.println("Hello Gymsters!");

        AppMenu appMenu = AppMenu.getInstance();

        appMenu.selectMenuOption();
    }
}