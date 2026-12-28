// Name: Asante Cynthia | Student ID: 22480266 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double normalHours = hoursWorked > 160 ? 160 : hoursWorked;
        double overtimeHours = hoursWorked > 160 ? hoursWorked - 160 : 0;
        double overtimeRate = hourlyRate * 1.5;
        return normalHours * hourlyRate + overtimeHours * overtimeRate;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
