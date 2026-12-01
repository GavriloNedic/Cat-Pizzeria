package PizzaEngine;

import java.awt.image.BufferedImage;

import Engine.ResourceLoader;

public class Ingredient {

	public Ingredient(int width, int height, IngredientName name, BufferedImage uncooked_tex, BufferedImage cooked_tex, BufferedImage from_abouve, int above_width, int above_height, int price) {
		this.name = name;
		this.uncooked_tex = ResourceLoader.resize(uncooked_tex, width, height);
		this.cooked_tex = ResourceLoader.resize(cooked_tex, width, height);
		this.from_above = ResourceLoader.resize(from_abouve, above_width, above_height);
		this.price = price;
	}
	
	public IngredientName name;
	public BufferedImage uncooked_tex;
	public BufferedImage cooked_tex;
	public BufferedImage from_above;
	public int price;
	
}
