public class BPI_Atm {
    public static void main(String[] args) {
        ATMDispenseChain atmDispenser = new ATMDispenseChain();
        int amount = 2970; // Example amount

        if (amount % 10 != 0) {
            System.out.println("Amount should be in multiples of 10 pesos.");
        } else {
            atmDispenser.dispense(new Currency(amount));
        }
    }
}