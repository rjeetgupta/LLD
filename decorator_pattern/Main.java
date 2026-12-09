

interface Pizza {
    String getDescription();
    double getCost();
}


// Concrete Components
class MargheritaPizza implements Pizza {
    @Override
    public String getDescription() {
        return "Margherita Pizza";
    }

    @Override
    public double getCost() {
        return 200.0;
    }
}

// Decorator Abstract Class
abstract class PizzaDecorator implements Pizza {
    protected Pizza pizza; // HAS-A relationship

    public PizzaDecorator(Pizza pizza) {
        this.pizza = pizza;
    }
}

// Concrete Decorators

class ExtraCheese extends PizzaDecorator {
    public ExtraCheese(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Extra Cheese";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 40.0;
    }
}

class Olives extends PizzaDecorator {
    public Olives(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Olives";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 30.0;
    }
}

class StuffedCrust extends PizzaDecorator {
    public StuffedCrust(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Stuffed Crust";
    }

    @Override
    public double getCost() {
        return pizza.getCost() + 50.0;
    }
}


public class Main {
    public static void main(String[] args) {
        Pizza margheritaCheesePizza = new ExtraCheese(new MargheritaPizza());
        Pizza oliveCheese = new Olives(margheritaCheesePizza);
        Pizza stuffedCrust = new StuffedCrust(margheritaCheesePizza);
        System.out.println(oliveCheese.getDescription());
        System.out.println(oliveCheese.getCost());
        System.out.println(stuffedCrust.getDescription());
        System.out.println(stuffedCrust.getCost());
    }
}