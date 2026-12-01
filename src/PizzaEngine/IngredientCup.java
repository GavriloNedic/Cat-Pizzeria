package PizzaEngine;

import java.awt.image.BufferedImage;

import Engine.ResourceLoader;

public class IngredientCup {

	public IngredientCup(int width, int height, int x, int y, BufferedImage tex, IngredientName name, int price) {
		this.x = x;
		this.y = y;
		this.tex = ResourceLoader.resize(tex, width, height);
		this.name = name;
		this.width = width;
		this.height = height;
		this.price = price;
	}
	
	public int width, height;
	public BufferedImage tex;
	public int x, y;
	public IngredientName name;
	public int price;
}
