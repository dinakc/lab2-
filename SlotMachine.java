import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

/**
 * Represents a slot machine with three reels and a money pot.
 */
public class SlotMachine {

    private char reel1;
    private char reel2;
    private char reel3;
    private double moneyPot;
    private Random random;

    /**
     * No-arg constructor.
     * Initializes moneyPot to $1,000,000.00.
     */
    public SlotMachine() {
        this.moneyPot = 1_000_000.00;
        this.random = new Random();
    }

    /**
     * Constructor that loads moneyPot from a file.
     *
     * @param filename file containing a single number (moneyPot)
     */
    public SlotMachine(String filename) {
        this.random = new Random();
        try (Scanner scanner = new Scanner(new File(filename))) {
            if (scanner.hasNextDouble()) {
                this.moneyPot = scanner.nextDouble();
            } else {
                this.moneyPot = 1_000_000.00;
            }
        } catch (FileNotFoundException e) {
            this.moneyPot = 1_000_000.00;
        }
    }

    /**
     * Pulls the lever with a given bet amount.
     * Randomly sets 3 reels to ☺, ♥, or '7'.
     * If all three match, pays out 10x the bet from moneyPot.
     *
     * @param amount amount of money bet
     * @return amount of money won (0 if no win)
     */
    public double pullLever(double amount) {
        // Randomly choose each reel
        reel1 = randomSymbol();
        reel2 = randomSymbol();
        reel3 = randomSymbol();

        // Check if all three match
        if (reel1 == reel2 && reel2 == reel3) {
            double payout = 10 * amount;
            moneyPot -= payout;
            return payout;
        } else {
            // Customer loses their bet; machine gains it
            moneyPot += amount;
            return 0.0;
        }
    }

    /**
     * Helper to get a random symbol: ☺, ♥, or '7'.
     */
    private char randomSymbol() {
        int r = random.nextInt(3); // 0, 1, or 2
        switch (r) {
            case 0:
                return '\u263A'; // ☺
            case 1:
                return '\u2764'; // ♥
            default:
                return '7';      // '7'
        }
    }

    /**
     * @return a String of the three reels, like "☺♥7"
     */
    @Override
    public String toString() {
        return "" + reel1 + reel2 + reel3;
    }

    /**
     * @return how much money is in the moneyPot
     */
    public double getMoneyPot() {
        return moneyPot;
    }

    /**
     * Save the moneyPot amount to a file.
     *
     * @param filename output filename
     */
    public void save(String filename) {
        try (PrintWriter out = new PrintWriter(filename)) {
            out.println(moneyPot);
        } catch (FileNotFoundException e) {
            System.err.println("Could not save slot machine: " + e.getMessage());
        }
    }
}
