package pizzaAbstractFactory;

public class SNYPizzaStore extends SPizzaStore {

	@Override
	public PPizza createPizza(String type) {
		PPizza pizza = null;
		APizzaIngredientFactory ingredientFactory = new BNYPizzaIngredientFactory();
		if (type.equals("cheese")) {
			pizza = new PCheesePizza(ingredientFactory);
			pizza.setName("NY Style Cheese Pizza");
		} else if (type.equals("veggie")) {
			pizza = new PVeggiePizza(ingredientFactory);
			pizza.setName("NY Style Veggie Pizza");
		}
		return pizza;
	}

}
