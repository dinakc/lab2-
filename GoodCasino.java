import java.util.Scanner;

/**
 * Casino driver program.
 */
public class GoodCasino {

    /**
     * Play one round: customer spends money, slot machine pulls lever.
     *
     * @param c      the Customer
     * @param s      the SlotMachine
     * @param amount amount the customer wants to bet
     * @return amount of money returned by the slot machine
     */
    public static double play(Customer c, SlotMachine s, double amount) {
        double moneyToBet = c.spend(amount);
        double winnings = s.pullLever(moneyToBet);
        return winnings;
    }

    public static void main(String[] args) {
        Customer customer = new Customer("customer.txt");
        SlotMachine machine = new SlotMachine("slot-machine.txt");

        Scanner scanner = new Scanner(System.in);

        while (customer.checkWallet() > 0 && machine.getMoneyPot() > 0) {
            System.out.println("\nYour wallet: $" + customer.checkWallet());
            System.out.println("Casino pot: $" + machine.getMoneyPot());
            System.out.print("Enter bet amount (or type 'quit'): ");

            if (scanner.hasNextDouble()) {
                double amount = scanner.nextDouble();

                double winnings = play(customer, machine, amount);
                customer.receive(winnings);

                System.out.println("Reels: " + machine.toString());
                System.out.println("You won: $" + winnings);
            } else {
                String word = scanner.next();
                if (word.equalsIgnoreCase("quit")) {
                    break;
                } else {
                    System.out.println("Invalid input, try again.");
                }
            }
        }

        // Save final amounts
        customer.save("customer.txt");
        machine.save("slot-machine.txt");

        System.out.println("Game over. Goodbye!");
        scanner.close();
    }
}
