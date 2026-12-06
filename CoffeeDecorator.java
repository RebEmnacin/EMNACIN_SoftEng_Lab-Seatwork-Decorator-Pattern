// The decorator abstraction: it IS a Coffee, and it HAS a Coffee inside it.
public abstract class CoffeeDecorator implements Coffee {

    // private, as the PDF says. Subclasses reach it through super.getDescription()/getCost().
    private final Coffee wrappedCoffee;

    public CoffeeDecorator(Coffee wrappedCoffee) {
        this.wrappedCoffee = wrappedCoffee;
    }

    // By default, just pass the question to the coffee inside.
    @Override
    public String getDescription() {
        return wrappedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedCoffee.getCost();
    }
}
