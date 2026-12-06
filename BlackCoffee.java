// The concrete component: the plain coffee that gets wrapped by decorators.
public class BlackCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "Black Coffee";
    }

    @Override
    public double getCost() {
        return 100.00;
    }
}
