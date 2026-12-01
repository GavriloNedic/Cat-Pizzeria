package Objects;

import java.awt.image.BufferedImage;

import Engine.ResourceLoader;

public class Furniture {

	public Furniture(int width, int height, int x, int y, BufferedImage tex, boolean interactable, Position pos) {
		this.width = width;
		this.height = height;
		this.tex = ResourceLoader.resize(tex, width, height);
		this.interactable = interactable;
		this.position = pos;
		
		this.x = x;
		this.y = y;
	}
	
	public int width, height;
	public BufferedImage tex;
	public int x,y;
	
	public boolean interactable;
	public Position position;
	
	
}
