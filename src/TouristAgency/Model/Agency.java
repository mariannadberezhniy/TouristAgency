package TouristAgency.Model;

import java.util.ArrayList;

public class Agency {
    private ArrayList<Tour> tours = new ArrayList<>();

    public void addTour(Tour t) {
        tours.add(t);
        System.out.println("Тур додано успішно!");
    }

    public void showTours() {
        if (tours.isEmpty()) {
            System.out.println("Немає жодного туру!");
            return;
        }

        System.out.println("\n=== СПИСОК ТУРІВ ===");
        for (Tour t : tours)
            System.out.println(t.getInfo());
    }
}
