// Name: Asante Cynthia | Student ID: 22480266 | Question 2
public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km) {
        double distanceCharge = 0.80 * km;
        return baseFare + distanceCharge;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
