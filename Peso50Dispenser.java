public class Peso50Dispenser implements DispenseChain {
    private DispenseChain nextChain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        if (amount >= 50) {
            int count = amount / 50;
            int remainder = amount % 50;
            System.out.println("Dispensing " + count + " 50 peso bills");
            if (remainder != 0 && nextChain != null) nextChain.dispense(new Currency(remainder));
        } else if (nextChain != null) {
            nextChain.dispense(currency);
        }
    }
}