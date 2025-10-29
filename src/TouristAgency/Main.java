package TouristAgency;

import TouristAgency.Menu.CommandMenu;
import TouristAgency.Menu.Commands.AddTourCommand;
import TouristAgency.Menu.Commands.ShowToursCommand;
import TouristAgency.Model.Agency;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agency agency = new Agency();
        CommandMenu menu = new CommandMenu();

        // Додаємо команди в меню
        menu.setCommand("add", new AddTourCommand());
        menu.setCommand("show", new ShowToursCommand());

        while (true) {
            System.out.println("\n=== МЕНЮ ТУРИСТИЧНОЇ АГЕНЦІЇ ===");
            System.out.println("1. Додати тур");
            System.out.println("2. Показати всі тури");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> menu.runCommand("add", agency);
                case 2 -> menu.runCommand("show", agency);
                case 0 -> {
                    System.out.println("Вихід із програми...");
                    return;
                }
                default -> System.out.println("Невірний вибір!");
            }
        }
    }
}
