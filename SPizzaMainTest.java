package pizzaAbstractFactory;

public class SPizzaMainTest {

	public SPizzaMainTest() {
		SPizzaStore nyStore = new SNYPizzaStore();
		SPizzaStore chicagoStore = new SChicagoPizzaStore();

		String[] types = { "cheese", "veggie" };
		PPizza pizza = null;
		for (String type : types) {
			pizza = nyStore.orderPizza(type);
			System.out.println("Ethan ordered a " + pizza + "\n\n");

			pizza = chicagoStore.orderPizza(type);
			System.out.println("Joel ordered a " + pizza + "\n\n");
		}
	}

}
