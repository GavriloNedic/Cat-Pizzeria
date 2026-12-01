package Objects;

import java.awt.image.BufferedImage;

import Engine.SoundManager;
import PizzaEngine.Pizza;

public class Oven extends Furniture{

	public Oven(int width, int height, int x, int y, BufferedImage tex, boolean interactable, Position pos, int pizza_x1, int pizza_y1, int pizza_x2, int pizza_y2) {
		super(width, height, x, y, tex, interactable, pos);
		this.pizza_x1 = x + pizza_x1;
		this.pizza_x2 = x + pizza_x2;
		this.pizza_y1 = y + pizza_y1;
		this.pizza_y2 = y + pizza_y2;
	}
	
	public Pizza pizza;
	
	private int pizza_x1, pizza_x2, pizza_y1, pizza_y2;
	
	private int timer = 0;
	
	private boolean cooking = false;
	
	public void cook() {
		if(!cooking) {
			return;
		}
		if(timer < 600) {
			timer ++;
		}
		if(timer == 600) {
			this.pizza.cooked = true;
			pizza.x = pizza_x2;
			pizza.y = pizza_y2;
			SoundManager.cooking.stopSound();
			cooking = false;
			pizza.is_cooking = false;
			timer = 0;
		}
	}
	
	public void putPizza(Pizza pizza) {
		this.pizza = pizza;
		pizza.x = pizza_x1;
		pizza.y = pizza_y1;
		cooking = true;
		pizza.is_cooking = true;
		SoundManager.cooking.playSound();
	}


}
