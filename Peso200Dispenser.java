public class Peso200Dispenser implements DispenseChain {
    private DispenseChain nextChain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.nextChain = nextChain;
    }

    @Override
    public void dispense(Currency currency) {
        int amount = currency.getAmount();
        if (amount >= 200) {
            int count = amount / 200;
            int remainder = amount % 200;
            System.out.println("Dispensing " + count + " 200 peso bills");
            if (remainder != 0 && nextChain != null) nextChain.dispense(new Currency(remainder));
        } else if (nextChain != null) {
            nextChain.dispense(currency);
        }
    }
}