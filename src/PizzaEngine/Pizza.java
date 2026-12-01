package PizzaEngine;

import java.awt.Graphics;
import java.util.ArrayList;

import Engine.Input;
import Engine.ResourceLoader;

public class Pizza implements Cloneable{

	public Pizza(int width, int height, int ingredients_x, int ingredients_y) {
		this.width = width;
		this.height = height;
		this.ingredients_x = ingredients_x;
		this.ingredients_y = ingredients_y;
	}
	
	public Pizza(ArrayList<Ingredient> ingredients) {
		this.width = ResourceLoader.base_pizza.width;
		this.height = ResourceLoader.base_pizza.height;
		this.ingredients_x = ResourceLoader.base_pizza.ingredients_x;
		this.ingredients_y = ResourceLoader.base_pizza.ingredients_y;
		for(Ingredient ing : ingredients) {
			addIngredient(ing.name);
		}
		this.cooked = true;
	}
	
	public int width, height;
	public int x,y;
	public int ingredients_x, ingredients_y;
	
	public void renderPizza(Graphics g) {
		if(!cooked) {
			g.drawImage(ResourceLoader.dough.uncooked, x, y, null);
			for(Ingredient ing : ingredients) {
				g.drawImage(ing.uncooked_tex, x + ingredients_x, y + ingredients_y, null);
			}
		}
		else {
			g.drawImage(ResourceLoader.dough.cooked, x, y, null);
			for(Ingredient ing : ingredients) {
				g.drawImage(ing.cooked_tex, x + ingredients_x, y + ingredients_y, null);
			}
		}
	}
	
	public void renderPizzaAbove(Graphics g) {
		g.drawImage(ResourceLoader.dough.from_above, 80, 240, null);
		for(Ingredient ingredient : ingredients) {
			g.drawImage(ingredient.from_above, 80, 240, null);
		}
	}
	
	public ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
	public boolean cooked = false;
	public boolean is_carried = false;
	public boolean is_cooking = false;
	public boolean on_front_desk = false;
	public boolean in_box = false;
	
	public void move_pizza() {
		if(is_carried) {
			this.x = Input.mouse_x - this.width/2;
			this.y = Input.mouse_y - this.height/2;
			if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 7 && ResourceLoader.tutorial.currentTask.completed == false) {
				ResourceLoader.tutorial.currentTask.completed = true;
			}
		}
	}
	
	public void addIngredient(IngredientName name) {
		for(Ingredient ing : this.ingredients) {
			if(ing.name == name) {
				return;
			}
		}
		
		for(Ingredient ing : IngredientManager.ingredients) {
			if(ing.name == name) {
				this.ingredients.add(ing);
				return;
			}
		}
	}
	
	public int calculate_price() {
		int res = 5;
		for(Ingredient ing : ingredients) {
			res += ing.price;
		}
		return res;
	}
	
	@Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

}
