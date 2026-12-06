# Customizing Coffee Orders

## Problem Statement

**Customizing Coffee Orders**

**Background:** A popular coffee shop, "Brewtiful," wants a flexible way to calculate the cost and list the ingredients of customized coffee orders. Customers choose a basic coffee type, then add various toppings or flavor shots. The system must allow for any combination of additions.

**Scenario Description:** The system comprises a basic coffee and a set of additions that can be applied on top of it.

- **Basic coffee:** The original item with a base cost (e.g., Black Coffee).
- **Additions:** Extras such as Milk, Sugar, Caramel Syrup, or Whipped Cream that add to the description and the price.

**Requirements:**

1. **Core Component:**
   - A basic coffee (e.g., Espresso, Black Coffee) with a base cost.
2. **Dynamic Enhancements:**
   - Additions like Milk, Sugar, Caramel Syrup, or Whipped Cream must be applied on top of the basic coffee.
3. **Combinability:**
   - Customers should be able to combine multiple additions (e.g., an Espresso with Milk and Caramel).
4. **Interface Consistency:**
   - All components (basic coffee and additions) share a common interface so that additions can wrap other additions or the base coffee.

**Expected Behavior:**

- A plain Black Coffee costs PHP 100.00.
- Milk adds PHP 25.00 and ", Milk" to the description.
- Caramel Syrup adds PHP 40.00 and ", Caramel Syrup" to the description.
- Any combination of additions can be stacked, in any order.

---

## Solution: Decorator Pattern

`BlackCoffee` is the **Concrete Component**, `Coffee` is the **Component interface**, and `CoffeeDecorator` is the **Decorator**. Each addition (`Milk`, `CaramelSyrup`) wraps a `Coffee`, and because it is also a `Coffee`, it can be wrapped again. New toppings can be added without touching any existing class.

```
CaramelSyrup( Milk( BlackCoffee ) )
```

When the outer wrapper is asked for its cost, it asks the coffee inside, then adds its own price.

## UML Class Diagram

```mermaid
classDiagram
    direction LR

    class Coffee {
        <<interface>>
        +getDescription() String
        +getCost() double
    }

    class BlackCoffee {
        +getDescription() String
        +getCost() double
    }

    class CoffeeDecorator {
        <<abstract>>
        -Coffee wrappedCoffee
        +CoffeeDecorator(Coffee)
        +getDescription() String
        +getCost() double
    }

    class Milk {
        +Milk(Coffee)
        +getDescription() String
        +getCost() double
    }

    class CaramelSyrup {
        +CaramelSyrup(Coffee)
        +getDescription() String
        +getCost() double
    }

    Coffee <|.. BlackCoffee : implements
    Coffee <|.. CoffeeDecorator : implements
    CoffeeDecorator <|-- Milk : extends
    CoffeeDecorator <|-- CaramelSyrup : extends
    CoffeeDecorator o-- Coffee : wraps
```

## How the Requirements Are Met

| Requirement | How |
| --- | --- |
| Core component | `BlackCoffee` returns "Black Coffee" and PHP 100.00 |
| Dynamic enhancements | `Milk` and `CaramelSyrup` wrap a `Coffee` at runtime, so additions are applied on top without changing `BlackCoffee` |
| Combinability | Decorators can wrap other decorators, e.g. `new CaramelSyrup(new Milk(new BlackCoffee()))` |
| Interface consistency | `BlackCoffee` and `CoffeeDecorator` both implement `Coffee`, so the caller treats every order the same way |
| Easy to extend | A new topping is one new class that extends `CoffeeDecorator`; no existing code changes |

## Project Structure

```
brewtiful/
├── Coffee.java            (component interface)
├── BlackCoffee.java       (concrete component)
├── CoffeeDecorator.java   (abstract decorator)
├── Milk.java              (concrete decorator)
├── CaramelSyrup.java      (concrete decorator)
├── Main.java              (test driver)
└── README.md
```

## Run

Requires JDK 8 or newer.

```
javac *.java
java Main
```

## Sample Output

```
Black Coffee = PHP 100.00
Black Coffee, Milk = PHP 125.00
Black Coffee, Milk, Caramel Syrup = PHP 165.00
```

## Adding a New Topping

1. Create a new class that `extends CoffeeDecorator`.
2. Add a constructor that calls `super(coffee)`.
3. Override `getDescription()` and `getCost()`, calling `super.` first, then adding your text and price.
4. Wrap it in `Main`: `new WhippedCream(new Milk(new BlackCoffee()))`.
