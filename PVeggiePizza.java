package pizzaAbstractFactory;

import java.util.Arrays;

public class PVeggiePizza extends PPizza {
	APizzaIngredientFactory ingredientFactory;

	public PVeggiePizza(APizzaIngredientFactory ingredientFactory) {
		this.ingredientFactory = ingredientFactory;
	}

	@Override
	public void prepare() {
		System.out.println("Preparing " + name);
		cheese = ingredientFactory.createCheese();
		System.out.println("Adding cheese: " + cheese);
		veggies = ingredientFactory.createVeggies();
		System.out.println("Adding veggies: " + Arrays.toString(veggies));
	}

}
