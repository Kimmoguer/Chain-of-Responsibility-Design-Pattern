public class ATMDispenseChain implements DispenseChain {
    private DispenseChain chain;

    public ATMDispenseChain() {
        // Create all dispensers
        DispenseChain peso1000 = new Peso1000Dispenser();
        DispenseChain peso500  = new Peso500Dispenser();
        DispenseChain peso200  = new Peso200Dispenser();
        DispenseChain peso100  = new Peso100Dispenser();
        DispenseChain peso50   = new Peso50Dispenser();
        DispenseChain peso20   = new Peso20Dispenser();

        // Set up the chain
        peso1000.setNextChain(peso500);
        peso500.setNextChain(peso200);
        peso200.setNextChain(peso100);
        peso100.setNextChain(peso50);
        peso50.setNextChain(peso20);

        this.chain = peso1000; // Entry point
    }

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.chain = nextChain;
    }

    @Override
    public void dispense(Currency currency) {
        chain.dispense(currency);
    }
}