package TouristAgency.Menu.Commands;

import TouristAgency.Menu.Command;
import TouristAgency.Model.Agency;
import TouristAgency.Model.Tour;
import java.util.Scanner;

public class AddTourCommand implements Command {

    @Override
    public void execute(Agency agency) {
        agency.addTour(createTour());
    }

    private Tour createTour() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Оберіть тип туру:");
        showTourTypes();

        String type = getTourType(sc);
        System.out.print("Введіть країну: ");
        String country = sc.nextLine();

        System.out.print("Введіть транспорт (літак / автобус / потяг): ");
        String transport = sc.nextLine();

        System.out.print("Введіть тип харчування (все включено / сніданки / без харчування): ");
        String food = sc.nextLine();

        System.out.print("Введіть кількість днів: ");
        int days = sc.nextInt();

        System.out.print("Введіть ціну туру: ");
        double price = sc.nextDouble();

        return new Tour(type, country, transport, food, days, price);
    }

    private void showTourTypes() {
        System.out.println("""
            1 - Відпочинок
            2 - Екскурсія
            3 - Лікування
            4 - Шопінг
            5 - Круїз
            """);
    }

    private String getTourType(Scanner sc) {
        int choice;
        do {
            System.out.print("Оберіть пункт меню -> ");
            choice = sc.nextInt();
            sc.nextLine(); // прибрати \n
        } while (choice < 1 || choice > 5);

        return switch (choice) {
            case 1 -> "Відпочинок";
            case 2 -> "Екскурсія";
            case 3 -> "Лікування";
            case 4 -> "Шопінг";
            case 5 -> "Круїз";
            default -> "Інше";
        };
    }
}
