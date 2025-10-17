package pizzaAbstractFactory;

public class PCheesePizza extends PPizza {
	APizzaIngredientFactory ingredientFactory;

	public PCheesePizza(APizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
	}

	@Override
	public void prepare() {
		System.out.println("Preparing " + name);
		cheese = ingredientFactory.createCheese();
		System.out.println("Adding cheese: " + cheese);
	}

}
