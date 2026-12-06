// Test driver: builds a few orders and prints them.
public class Main {

    private static void print(Coffee coffee) {
        System.out.printf("%s = PHP %.2f%n", coffee.getDescription(), coffee.getCost());
    }

    public static void main(String[] args) {
        Coffee order1 = new BlackCoffee();
        Coffee order2 = new Milk(new BlackCoffee());
        Coffee order3 = new CaramelSyrup(new Milk(new BlackCoffee()));

        print(order1);
        print(order2);
        print(order3);
    }
}
