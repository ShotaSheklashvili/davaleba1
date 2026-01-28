public class USDDecorator extends Decorator {
    Currency currency;

    public USDDecorator(Currency currency) {
        this.currency = currency;
    }

    @Override
    public String getCurrencyDescription() {
        return currency.getCurrencyDescription() + " (Decorated USD)";
    }

    public double cost(double c) {
        return currency.cost(c);
    }
}
