package PizzaEngine;

import java.awt.image.BufferedImage;

import Engine.Input;
import Engine.ResourceLoader;
public class PizzaBox {

	public PizzaBox(int width_table, int height_table, int width_held, int height_held, BufferedImage tex_table, BufferedImage tex_held) {
		this.width_table = width_table;
		this.height_table = height_table;
		this.width_held = width_held;
		this.height_held = height_held;
		this.tex_table = ResourceLoader.resize(tex_table, width_table, height_table);
		this.tex_held = ResourceLoader.resize(tex_held, width_held, height_held);
	}
	
	public PizzaBox(int x, int y) {
		this.width_table = ResourceLoader.base_box.width_table;
		this.height_table = ResourceLoader.base_box.height_table;
		this.width_held = ResourceLoader.base_box.width_held;
		this.height_held = ResourceLoader.base_box.height_held;
		this.tex_table = ResourceLoader.base_box.tex_table;
		this.tex_held = ResourceLoader.base_box.tex_held;
		this.x = x;
		this.y = y;
	}
	
	public void put_pizza(Pizza pizza) {
		full = true;
		this.pizza = pizza;
		this.pizza.in_box = true;
	}
	
	public void move_box() {
		if(player_held) {
			this.x = Input.mouse_x - this.width_table/2;
			this.y = Input.mouse_y - this.height_table/2;
		}
	}
	
	public int x,y;
	public int width_table, height_table;
	public int width_held, height_held;
	public BufferedImage tex_table;
	public BufferedImage tex_held;
	public Pizza pizza;
	public boolean held = false; //Nosi je npc
	public boolean full = false;
	public boolean player_held = false; //Nosi je cursor (player)
	public boolean on_front_desk = false;
	
}
