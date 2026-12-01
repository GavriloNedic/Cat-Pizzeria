package Entities;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Engine.ResourceLoader;
import Engine.SoundManager;
import Money.CashRegister;
import PizzaEngine.Fries;
import PizzaEngine.Ingredient;
import PizzaEngine.IngredientManager;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;

public class NPC extends Entity implements Cloneable{

	public NPC(int width, int height, BufferedImage sprite) {
		super(width, height, sprite);
	}

	int target_x, target_y;
	Direction target_direction;
	
	public ArrayList<Ingredient> ingredient_list = new ArrayList<Ingredient>();
	public Pizza pizza_wish;
	public boolean fries_wish;
	
	public PizzaBox box_held;
	public Fries fries_held;
	public boolean carrying_box = false;
	public boolean carrying_fries = false;
	public boolean going_to_pizza = false;
	
	public static int pizza_x = 20;
	public static int pizza_y = 105;
	public static int fries_x = 42;
	public static int fries_y = 72;
	
	public int id;
	
	public void carryBox(PizzaBox box) {
		SoundManager.cash_register.playSound();
		if(box == null) {
			return;
		}
		carrying_box = true;
		box_held = box;
		box.held = true;
		setTargetCoords(80, 800, Direction.down);
		pay(box.pizza);
	}
	
	public void carryFries(Fries fries) {
		if(fries == null) {
			return;
		}
		carrying_fries = true;
		fries_held = fries;
		fries.held = true;
		setTargetCoords(80, 800, Direction.down);
		pay(fries);
		ResourceLoader.fries.remove(fries);
	}
	
	public float check_pizza(Pizza pizza) {
		if(pizza.ingredients.size() == 0 && ingredient_list.size() == 0) {
			return 1;
		}
		float res = 0;
		for(Ingredient ing1: ingredient_list) {
			for(Ingredient ing2: pizza.ingredients) {
				if(ing1.name == ing2.name) {
					res += 1.0 / ingredient_list.size();
				}
			}
		}
		
		for(Ingredient ing : IngredientManager.ingredients) {
			if(in_pizza(pizza, ing) && !in_list(ing, ingredient_list)) {
				res -= 0.2;
			}
		}
		return res;
	}
	
	public void pay(Pizza pizza) {
		CashRegister.addMoney((int)(pizza.calculate_price() * check_pizza(pizza)));
		ResourceLoader.pizzaPlace.take_box();
		if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 11 && ResourceLoader.tutorial.currentTask.completed == false) {
			ResourceLoader.tutorial.currentTask.completed = true;
		}
	}
	
	public void pay(Fries fries) {
		ResourceLoader.pizzaPlace.take_fries();
		if(fries_wish == true) {
			CashRegister.addMoney(fries.price);
		}
	}
	
	private boolean in_list(Ingredient ing, ArrayList<Ingredient> ings) {
		for(Ingredient i : ings) {
			if(i.name == ing.name) {
				return true;
			}
		}
		return false;
	}
	
	public boolean in_pizza(Pizza pizza, Ingredient ingredient) {
		for(Ingredient ing : pizza.ingredients) {
			if(ing.name == ingredient.name) {
				return true;
			}
		}
		return false;
	}
	
	public void generate_ingredients() {
		ArrayList<Ingredient> res = new ArrayList<Ingredient>();
		for(Ingredient ing : IngredientManager.ingredients) {
			if(ResourceLoader.tutorial.active) {
				res.add(ing);
			}
			else {
				int c = (int) ((Math.random() * 100));
				if(c <= 67) {
					res.add(ing);
				}
			}
		}
		ingredient_list = res;
		
		int c = (int) ((Math.random() * 100));
		if(c <= 50 && IngredientManager.fries_available) {
			fries_wish = true;
		}
		else {
			fries_wish = false;
		}
	}
	
	public void read_pizza(String[] s) {
		for(int i = 0; i < s.length; i ++) {
			if(s[i].equals("y")) {
				ingredient_list.add(IngredientManager.ingredients.get(i));
			}
		}
		pizza_wish = new Pizza(ingredient_list);
	}
	
	public void generate_pizza() {
		generate_ingredients();
		pizza_wish = new Pizza(ingredient_list);
	}
	
	
	
	@Override
	public void move() {
		goToCoords();
	}
	
	private void goToCoords() {
		if(Math.abs(y - target_y) > 4) {
			if(target_y > y) {
				down();
			}
			else {
				up();
			}
			return;
		}
		else if(Math.abs(x - target_x) > 4) {
			if(target_x > x) {
				right();
			}
			else {
				left();
			}
			return;
		}
		else {
			last_direction = target_direction;
			stop();
		}
	}
	
	public void setTargetCoords(int x, int y, Direction target_direction) {
		this.target_x = x;
		this.target_y = y;
		this.target_direction = target_direction;
	}
	
	public void setCoords(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	@Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
	
}
