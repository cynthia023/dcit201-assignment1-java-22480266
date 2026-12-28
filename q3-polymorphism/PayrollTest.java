// Name: Asante Cynthia | Student ID: 22480266 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] team = new Employee[4];
        team[0] = new Employee("Kojo Appiah", "C401", 4300);
        team[1] = new HourlyEmployee("Mariam Salifu", "C402", 21, 164);
        team[2] = new CommissionEmployee("Joseph Tagoe", "C403", 1900, 31000, 0.045);
        team[3] = new Intern("Gifty Ankrah", "C404");

        System.out.println("PAYROLL");
        for (Employee e : team) {
            System.out.println(e);
        }

        System.out.println();
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(team));
        System.out.printf("%s bonus at the default rate: GHS %.2f%n",
                team[0].getName(), Payroll.calculateBonus(team[0]));
        System.out.printf("%s bonus at 20%%: GHS %.2f%n",
                team[0].getName(), Payroll.calculateBonus(team[0], 20));

        System.out.println();
        for (Employee e : team) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println();
        System.out.println(new HourlyEmployee("Kweku Sam", "C405", 21, 90));
        System.out.println(new HourlyEmployee("Abla Dei", "C406", 21, 160));
    }
}
