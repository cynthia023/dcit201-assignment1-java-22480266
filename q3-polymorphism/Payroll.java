// Name: Asante Cynthia | Student ID: 22480266 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double sum = 0;
        for (int i = 0; i < staff.length; i++) {
            sum += staff[i].calculatePay();
        }
        return sum;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return (percent / 100.0) * e.calculatePay();
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours";
        }
        if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount";
    }
}
