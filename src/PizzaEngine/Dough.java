package PizzaEngine;

import java.awt.image.BufferedImage;

import Engine.ResourceLoader;

public class Dough {

	public Dough(BufferedImage cooked, BufferedImage uncooked, int width, int height, BufferedImage from_above, int above_width, int above_height) {
		this.cooked = ResourceLoader.resize(cooked, width, height);
		this.uncooked = ResourceLoader.resize(uncooked, width, height);
		this.from_above = ResourceLoader.resize(from_above, above_width, above_height);
	}
	
	public BufferedImage cooked;
	public BufferedImage uncooked;
	public BufferedImage from_above;
	
}
