package pizzaAbstractFactory;

public abstract class SPizzaStore {
	public abstract PPizza createPizza(String type); // factory method

	public PPizza orderPizza(String type) {
		PPizza pizza = createPizza(type);
		System.out.println("---- Making a " + pizza.getName() + " ----");
		pizza.prepare();
		pizza.bake();
		pizza.cut();
		pizza.box();
		return pizza;
	}
}
