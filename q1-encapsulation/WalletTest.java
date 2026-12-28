// Name: Asante Cynthia | Student ID: 22480266 | Question 1
public class WalletTest {
    private static void line(String title) {
        System.out.println("\n### " + title);
    }

    private static void result(String what, boolean ok) {
        System.out.println("  " + what + ": " + (ok ? "true" : "false"));
    }

    public static void main(String[] args) {
        MoMoWallet efua = new MoMoWallet("Efua Boakye", "0244998877", "1928");
        MoMoWallet yaw = new MoMoWallet("Yaw Nketia", "0509124455", "6543");

        line("Deposits");
        result("Efua deposits 2200", efua.deposit(2200));
        result("Efua deposits 0", efua.deposit(0));
        result("Efua deposits -40", efua.deposit(-40));

        line("Withdrawals");
        result("Efua withdraws 100 with PIN 0000", efua.withdraw(100, "0000"));
        result("Efua withdraws 300 with PIN 1928", efua.withdraw(300, "1928"));
        result("Efua withdraws 0", efua.withdraw(0, "1928"));

        line("Transfers");
        result("Efua sends 400 to Yaw", efua.transfer(yaw, 400, "1928"));
        result("Efua sends 10 to herself", efua.transfer(efua, 10, "1928"));
        result("Efua sends 10 to null", efua.transfer(null, 10, "1928"));
        result("Yaw withdraws 1000 (he has 400)", yaw.withdraw(1000, "6543"));

        line("Daily limit of GHS 5000");
        efua.deposit(7500);
        System.out.println("  Efua has withdrawn 700 today and has GHS " + efua.getBalance());
        result("Efua withdraws 4400 (total 5100)", efua.withdraw(4400, "1928"));
        result("Efua withdraws 4300 (total exactly 5000)", efua.withdraw(4300, "1928"));
        result("Efua withdraws 1 more", efua.withdraw(1, "1928"));
        result("Efua transfers 50 to Yaw (counts towards the limit)", efua.transfer(yaw, 50, "1928"));

        line("PIN change");
        result("Wrong old PIN", efua.changePin("1111", "2468"));
        result("New PIN has 3 digits", efua.changePin("1928", "246"));
        result("New PIN has a letter", efua.changePin("1928", "24x8"));
        result("Change to 2468", efua.changePin("1928", "2468"));

        line("Invalid wallets");
        try {
            new MoMoWallet("A", "024499887", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("B", "1244998877", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("C", "0244998877", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("  Caught: " + e.getMessage());
        }

        line("Final wallets");
        System.out.println("  " + efua + " | transactions: " + efua.getTransactionCount());
        System.out.println("  " + yaw + " | transactions: " + yaw.getTransactionCount());
    }
}
