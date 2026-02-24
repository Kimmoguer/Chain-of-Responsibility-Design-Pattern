public class Peso1000Dispenser implements DispenseChain {
    private DispenseChain nextChain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        if (amount >= 1000) {
            int count = amount / 1000;
            int remainder = amount % 1000;
            System.out.println("Dispensing " + count + " 1000 peso bills");
            if (remainder != 0 && nextChain != null) nextChain.dispense(new Currency(remainder));
        } else if (nextChain != null) {
            nextChain.dispense(currency);
        }
    }
}