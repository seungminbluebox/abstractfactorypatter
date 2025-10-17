package pizzaAbstractFactory;

public interface APizzaIngredientFactory {
    CCheese createCheese();

    CVeggies[] createVeggies();

    CPepperoni createPepperoni();
}