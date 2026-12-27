// Priscilla Adzoa Yeboah, 22437370, Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0207654321", "4321");

        System.out.println("Valid deposit: " + ama.deposit(10000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Withdraw more than balance: " + kofi.withdraw(5000, "4321"));
        System.out.println("Withdraw over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN with bad new PIN: " + ama.changePin("1234", "56"));
        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad Pin", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
