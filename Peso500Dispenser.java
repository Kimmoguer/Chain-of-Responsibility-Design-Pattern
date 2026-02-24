public class Peso500Dispenser implements DispenseChain {
    private DispenseChain nextChain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        if (amount >= 500) {
            int count = amount / 500;
            int remainder = amount % 500;
            System.out.println("Dispensing " + count + " 500 peso bills");
            if (remainder != 0 && nextChain != null) nextChain.dispense(new Currency(remainder));
        } else if (nextChain != null) {
            nextChain.dispense(currency);
        }
    }
}