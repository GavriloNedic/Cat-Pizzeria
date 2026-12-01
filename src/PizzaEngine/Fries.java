package PizzaEngine;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Engine.Input;
import Engine.ResourceLoader;

public class Fries implements Cloneable{

	public Fries(int width, int height, BufferedImage tex, int price, int width_above, int height_above, int width_held, int height_held) {
		this.width = width;
		this.height = height;
		this.tex = ResourceLoader.resize(tex, width, height);
		this.price = price;
		this.width_above = width_above;
		this.height_above = height_above;
		this.tex_above = ResourceLoader.resize(tex, width_above, height_above);
		this.tex_held = ResourceLoader.resize(tex, width_held, height_held);
	}
	
	public int width, height;
	public int width_above, height_above;
	public int x, y;
	public int x_above, y_above;
	public BufferedImage tex;
	public BufferedImage tex_above;
	public BufferedImage tex_held;
	public int price;
	public boolean on_front_desk = false;
	public boolean held = false;
	
	public boolean player_held = false;
	
	public void move_fries() {
		if(player_held) {
			x = Input.mouse_x - width/2;
			y = Input.mouse_y - height/2;
		}
	}
	
	public boolean check_click_above() {
		if(Input.mouse_x > x_above && Input.mouse_x < x_above + width_above && Input.mouse_y > y_above && Input.mouse_y < y_above + height_above && Input.LEFT) {
			return true;
		}
		return false;
	}
	
	public void render(Graphics g) {
		g.drawImage(tex, x, y, null);
	}
	
	 public Object clone() throws CloneNotSupportedException 
	    { 
	        return super.clone(); 
	    } 
}
