// Name: Asante Cynthia | Student ID: 22480266 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[5];
        vehicles[0] = new Trotro("GG-5120-24", 14, 2.20, "Adenta - Madina");
        vehicles[1] = new Taxi("GE-3377-23", 9.00, true);
        vehicles[2] = new Taxi("GE-3378-23", 9.00, false);
        vehicles[3] = new IntercityBus("BA-4102-22", 52, 50.00, "Intercity STC");
        vehicles[4] = new VipBus("GW-2299-25", 30, 90.00, "Neoplan Royal", true);

        double trip = 20.0;
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            System.out.println(v.getDetails());
            System.out.println("    Fare for " + trip + " km: GHS " + String.format("%.2f", v.calculateFare(trip)));
        }
        System.out.println("Registration of vehicle 4: " + vehicles[4].getRegistrationNumber());
        System.out.println("Capacity of the taxi: " + vehicles[1].getCapacity());
    }
}
