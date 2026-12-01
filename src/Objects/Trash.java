package Objects;

import java.awt.image.BufferedImage;

import Engine.ResourceLoader;
import PizzaEngine.Fries;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;

public class Trash extends Furniture{

	public Trash(int width, int height, int x, int y, BufferedImage tex, Position pos) {
		super(width, height, x, y, tex, true, pos);
	}

	public void delete(Pizza p) {
		ResourceLoader.pizzas.remove(p);
	}
	
	public void delete(PizzaBox box) {
		ResourceLoader.boxes.remove(box);
	}
	
	public void delete(Fries fries) {
		ResourceLoader.fries.remove(fries);
	}
}
