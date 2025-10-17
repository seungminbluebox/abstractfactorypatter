package pizzaAbstractFactory;

public class SChicagoPizzaStore extends SPizzaStore {

	@Override
	public PPizza createPizza(String type) {
		PPizza pizza = null;
		APizzaIngredientFactory ingredientFactory = new BChicagoPizzaIngredientFactory();
		if (type.equals("cheese")) {
			pizza = new PCheesePizza(ingredientFactory);
			pizza.setName("Chicago Cheese Pizza");
		} else if (type.equals("veggie")) {
			pizza = new PVeggiePizza(ingredientFactory);
			pizza.setName("Chicago Veggie Pizza");
		}
		return pizza;
	}

}
