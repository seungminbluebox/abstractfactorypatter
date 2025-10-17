package pizzaAbstractFactory;

public class BChicagoPizzaIngredientFactory implements APizzaIngredientFactory {

	@Override
	public CCheese createCheese() {
		return new DMozzarellaCheese();
	}

	@Override
	public CVeggies[] createVeggies() {
		CVeggies[] veggies = { new DGarlic(), new DOnion() };
		return veggies;
	}

	@Override
	public CPepperoni createPepperoni() {
		return new DSlicedPepperoni();
	}

}
