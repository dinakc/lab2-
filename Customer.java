import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Represents a casino customer with a wallet of money.
 */
public class Customer {

    /** Amount of money in the customer's wallet. */
    private double wallet;

    /**
     * No-arg constructor.
     * Initializes wallet to $500.00.
     */
    public Customer() {
        this.wallet = 500.00;
    }

    /**
     * Constructor that loads wallet value from a file.
     *
     * @param filename file containing a single number (wallet amount)
     */
    public Customer(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            if (scanner.hasNextDouble()) {
                this.wallet = scanner.nextDouble();
            } else {
                this.wallet = 500.00; // fallback
            }
        } catch (FileNotFoundException e) {
            // If file missing, default to 500.00
            this.wallet = 500.00;
        }
    }

    /**
     * Spend an amount of money from the wallet.
     *
     * @param amount the requested amount to spend
     * @return the actual amount taken from wallet
     */
    public double spend(double amount) {
        if (amount <= wallet) {
            wallet -= amount;
            return amount;
        } else {
            double temp = wallet;
            wallet = 0.0;
            return temp;
        }
    }

    /**
     * Add money to the wallet.
     *
     * @param amount amount to add
     */
    public void receive(double amount) {
        wallet += amount;
    }

    /**
     * @return current amount of money in the wallet
     */
    public double checkWallet() {
        return wallet;
    }

    /**
     * Save the wallet amount to a file.
     *
     * @param filename output filename
     */
    public void save(String filename) {
        try (PrintWriter out = new PrintWriter(filename)) {
            out.println(wallet);
        } catch (FileNotFoundException e) {
            System.err.println("Could not save customer wallet: " + e.getMessage());
        }
    }
}
