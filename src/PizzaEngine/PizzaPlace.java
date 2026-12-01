package PizzaEngine;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Engine.ResourceLoader;

public class PizzaPlace {

	public PizzaPlace(int width_pizza, int height_pizza, int x_pizza, int y_pizza, int width_fries, int height_fries, int x_fries, int y_fries, BufferedImage outline_pizza, BufferedImage outline_fries, BufferedImage ready, BufferedImage ready_hovered, int button_width, int button_height, int button_x, int button_y) {
		this.width_pizza = width_pizza;
		this.height_pizza = height_pizza;
		this.x_pizza = x_pizza;
		this.y_pizza = y_pizza;
		this.width_fries = width_fries;
		this.height_fries = height_fries;
		this.x_fries = x_fries;
		this.y_fries = y_fries;
		this.tex_pizza = ResourceLoader.resize(outline_pizza, width_pizza, height_pizza);
		this.tex_fries = ResourceLoader.resize(outline_fries, width_fries, height_fries);
		this.ready = ResourceLoader.resize(ready, button_width, button_height);
		this.ready_hovered = ResourceLoader.resize(ready_hovered, button_width, button_height);
		this.button_x = button_x;
		this.button_y  = button_y;
		this.button_width = button_width;
		this.button_height = button_height;
	}
	
	public int width_pizza, height_pizza;
	public int x_pizza, y_pizza;
	public int width_fries, height_fries;
	public int x_fries, y_fries;
	private BufferedImage tex_pizza, tex_fries;
	public PizzaBox box;
	public Fries fries;
	private BufferedImage ready, ready_hovered;
	public boolean hovered = false;
	public int button_x, button_y;
	public int button_width, button_height;
	public boolean button_visible = false;
	
	public static int npc_pickup_x = 130;
	public static int npc_pickup_y = 470;
	
	public void check_hover(int x, int y) {
		if(box == null && fries == null) {
			return;
		}
		if(x >= button_x && x <= button_x + button_width && y >= button_y && y <= button_y + button_height) {
			hovered = true;
		}
		else {
			hovered = false;
		}
	}
	
	public void put_box(PizzaBox box) {
		this.box = box;
		box.x = x_pizza;
		box.y = y_pizza;
		button_visible = true;
		if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 10 && ResourceLoader.tutorial.currentTask.completed == false) {
			ResourceLoader.tutorial.currentTask.completed = true;
		}
	}
	
	public PizzaBox take_box() {
		PizzaBox tmp = box;
		box = null;
		return tmp;
	}
	
	public void put_fries(Fries fries) {
		this.fries = fries;
		fries.x = x_fries;
		fries.y = y_fries;
		button_visible = true;
	}
	
	public Fries take_fries() {
		Fries tmp = fries;
		fries = null;
		return tmp;
	}
	
	public void render(Graphics g) {
		if(box == null && ResourceLoader.player.carrying_box) {
			g.drawImage(tex_pizza, x_pizza, y_pizza, null);
		}
		if(fries == null && ResourceLoader.player.carrying_fries) {
			g.drawImage(tex_fries, x_fries, y_fries, null);
		}
		if(!button_visible) {
			return;
		}
		if(box != null || fries != null) {
			if(!hovered) {
				g.drawImage(ready, button_x, button_y, null);
			}
			else {
				g.drawImage(ready_hovered, button_x, button_y, null);
			}
		}
	}
	
}
