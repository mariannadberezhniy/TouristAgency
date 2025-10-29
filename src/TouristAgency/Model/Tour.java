package TouristAgency.Model;

public class Tour {
    private String type, country, transport, food;
    private int days;
    private double price;

    public Tour(String type, String country, String transport, String food, int days, double price) {
        this.type = type;
        this.country = country;
        this.transport = transport;
        this.food = food;
        this.days = days;
        this.price = price;
    }

    public String getInfo() {
        return type + " тур у " + country + " (" + transport + ", " + food + ", " + days + " дня, " + price + "баксів)";
    }
}
