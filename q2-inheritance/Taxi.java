// Name: Asante Cynthia | Student ID: 22480266 | Question 2
public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double normal = super.calculateFare(km);
        double multiplier = airConditioned ? 1.20 : 1.00;
        return normal * multiplier;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
