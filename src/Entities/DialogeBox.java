package Entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Engine.ResourceLoader;
import PizzaEngine.Fries;
import PizzaEngine.Pizza;

public class DialogeBox {

	public DialogeBox(int width_s, int height_s, int x_s, int y_s, BufferedImage tex_s, int pizza_x_s, int pizza_y_s, int width_l, int height_l, int x_l, int y_l, BufferedImage tex_l, int pizza_x_l, int pizza_y_l, int fries_x, int fries_y) {
		this.x_short = x_s;
		this.y_short = y_s;
		this.tex_short = ResourceLoader.resize(tex_s, width_s, height_s);
		this.pizza_x_short = x_s + pizza_x_s;
		this.pizza_y_short = y_s + pizza_y_s;
		this.x_long = x_l;
		this.y_long = y_l;
		this.tex_long = ResourceLoader.resize(tex_l, width_l, height_l);
		this.pizza_x_long = x_l + pizza_x_l;
		this.pizza_y_long = y_l + pizza_y_l;
		try {
			fries = (Fries) ResourceLoader.base_fries.clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		this.fries.x = x_l + fries_x;
		this.fries.y = y_l + fries_y;
	}
	
	int x_short, y_short;
	int pizza_x_short, pizza_y_short;
	BufferedImage tex_short;
	int x_long, y_long;
	int pizza_x_long, pizza_y_long;
	BufferedImage tex_long;
	Pizza pizza;
	Fries fries;
	public boolean visible = false;
	public boolean single;
	
	public void update_order(Pizza pizza, boolean fries) {
		this.pizza = pizza;
		if(!fries) {
			single = true;
			pizza.x = pizza_x_short;
			pizza.y = pizza_y_short;
		}
		else {
			single = false;
			pizza.x = pizza_x_long;
			pizza.y = pizza_y_long;
		}
	}
	
	public void render_box(Graphics g) {
		if(Queue.empty) {
			return;
		}
		if(Queue.queue.get(0).in_position() == false) {
			return;
		}
		if(single) {
			g.drawImage(tex_short, x_short, y_short, null);
			pizza.renderPizza(g);
		}
		else {
			g.drawImage(tex_long, x_long, y_long, null);
			fries.render(g);
			pizza.renderPizza(g);
		}
	}
	
}
