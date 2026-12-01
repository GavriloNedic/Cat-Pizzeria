package Entities;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Engine.Engine;
import Engine.Graph;
import Engine.Input;
import Engine.ResourceLoader;
import Engine.State;
import Objects.Furniture;
import Objects.Oven;
import Objects.Position;
import Objects.Trash;
import PizzaEngine.Fries;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;
import PizzaEngine.PizzaPlace;

public class Player extends Entity{

	public Player(int width, int height, BufferedImage sprite) {
		super(width, height, sprite);
	}
	
	public Pizza selectedPizza = null;
	public boolean carrying_pizza = false;
	public Pizza carriedPizza = null;
	
	public boolean carrying_box = false;
	public PizzaBox carriedBox = null;
	
	public boolean carrying_fries = false;
	public Fries carriedFries = null;
	
	public void carry_fries(Fries fries) {
		if(carrying_pizza || carrying_box) {
			return;
		}
		carrying_fries = true;
		carriedFries = fries;
		fries.player_held = true;
	}
	
	public void drop_fries(int x, int y) {
		carrying_fries = false;
		carriedFries.player_held = false;
		Furniture desk = ResourceLoader.furniture.get(0);
		Trash trash = ResourceLoader.trash;
		PizzaPlace pizzaPlace = ResourceLoader.pizzaPlace;
		
		if(x >= trash.x && x <= trash.x + trash.width && y >= trash.y && y <= trash.y + trash.height) {
			trash.delete(carriedBox);
		}
		else if(x >= pizzaPlace.x_fries && x <= pizzaPlace.x_fries + pizzaPlace.width_fries && y >= pizzaPlace.y_fries && y <= pizzaPlace.y_fries + pizzaPlace.height_fries) {
			pizzaPlace.put_fries(carriedFries);
			carriedFries.on_front_desk = true;
		}
		else if(x >= desk.x && x <= desk.x + desk.width && y >= desk.y && y <= desk.y + desk.height) {
			carriedFries.on_front_desk = true;
		}
		else {
			carriedFries.on_front_desk = false;
		}
		carriedFries = null;
	}
	
	public void carry_box(PizzaBox box) {
		if(!box.full || carrying_pizza || carrying_fries) {
			return;
		}
		if(box.x == 390 && box.y == 60) {
			Engine.box_timer = 120;
		}
		if(box.x == ResourceLoader.pizzaPlace.x_pizza && box.y == ResourceLoader.pizzaPlace.y_pizza) {
			ResourceLoader.pizzaPlace.take_box();
		}
		carrying_box = true;
		carriedBox = box;
		box.player_held = true;
	}
	
	public void drop_box(int x, int y) {
		carrying_box = false;
		carriedBox.player_held = false;
		Furniture desk = ResourceLoader.furniture.get(0);
		Trash trash = ResourceLoader.trash;
		PizzaPlace pizzaPlace = ResourceLoader.pizzaPlace;
		
		if(x >= trash.x && x <= trash.x + trash.width && y >= trash.y && y <= trash.y + trash.height) {
			trash.delete(carriedBox);
		}
		else if(x >= pizzaPlace.x_pizza && x <= pizzaPlace.x_pizza + pizzaPlace.width_pizza && y >= pizzaPlace.y_pizza && y <= pizzaPlace.y_pizza + pizzaPlace.height_pizza) {
			pizzaPlace.put_box(carriedBox);
			carriedBox.on_front_desk = true;
		}
		else if(x >= desk.x && x <= desk.x + desk.width && y >= desk.y && y <= desk.y + desk.height) {
			carriedBox.on_front_desk = true;
		}
		else {
			carriedBox.on_front_desk = false;
		}
		carriedBox = null;
	}
	
	public void carry_pizza(Pizza pizza) {
		if(pizza.is_cooking || pizza.in_box || carrying_box || carrying_fries) {
			return;
		}
		if(pizza.x == 270 && pizza.y == 75) {
			Engine.pizza_timer = 120;
			if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 7 && ResourceLoader.tutorial.currentTask.completed == false) {
				ResourceLoader.tutorial.currentTask.completed = true;
			}
		}
		carriedPizza = pizza;
		carrying_pizza = true;
		carriedPizza.is_carried = true;
	}
	
	public void drop_pizza(int x, int y) {
		carrying_pizza = false;
		carriedPizza.is_carried = false;
		Oven oven = ResourceLoader.oven;
		Furniture desk = ResourceLoader.furniture.get(0);
		Trash trash = ResourceLoader.trash;
		ArrayList<PizzaBox> boxes = ResourceLoader.boxes;
		
		if(carriedPizza.cooked) {
			for(PizzaBox box : boxes) {
				if(box.held || box.full) {
					continue;
				}
				if(x >= box.x && x <= box.x + box.width_table && y >= box.y && y <= box.y + box.height_table) {
					box.put_pizza(carriedPizza);
					carriedPizza = null;
					if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 9 && ResourceLoader.tutorial.currentTask.completed == false) {
						ResourceLoader.tutorial.currentTask.completed = true;
					}
					return;
				}
			}
		}
		
		if(x >= oven.x && x <= oven.x + oven.width && y >= oven.y && y <= oven.y + oven.height) {
			oven.putPizza(carriedPizza);
			if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 8 && ResourceLoader.tutorial.currentTask.completed == false) {
				ResourceLoader.tutorial.currentTask.completed = true;
			}
		}
		else if(x >= trash.x && x <= trash.x + trash.width && y >= trash.y && y <= trash.y + trash.height) {
			trash.delete(carriedPizza);
		}
		else if(x >= desk.x && x <= desk.x + desk.width && y >= desk.y && y <= desk.y + desk.height) {
			carriedPizza.on_front_desk = true;
		}
		else {
			carriedPizza.on_front_desk = false;
		}
		carriedPizza = null;
	}
	
	public boolean selectPizza(int x, int y) {
		for(Pizza pizza : ResourceLoader.pizzas) {
			if(x >= pizza.x && x <= pizza.x + pizza.width && y >= pizza.y && y <= pizza.y + pizza.height) {
				if(pizza.cooked) {
					return false;
				}
				selectedPizza = pizza;
				return true;
			}
		}
		return false;
	}
	
	@Override
	public void move() {
		if(Engine.state == State.pizza) {
			return;
		}
		if(Input.W) {
			if(!canUp()) {
				last_direction = Direction.up;
				return;
			}
			super.up();
		}
		if(Input.A) {
			if(!canLeft()) {
				last_direction = Direction.left;
				return;
			}
			super.left();
		}
		if(Input.S) {
			if(!canDown()) {
				last_direction = Direction.down;
				return;
			}
			super.down();
		}
		if(Input.D) {
			if(!canRight()) {
				last_direction = Direction.right;
				return;
			}
			super.right();
		}
		if(!Input.A && !Input.W && !Input.S && !Input.D) {
			super.stop();
		}
	}
	
	private boolean canUp() {
		for(Furniture f : ResourceLoader.furniture) {
			if(f.x >= x + width || f.x + f.width <= x) {
				continue;
			}
			if(f.position == Position.back) {
				if(y <= f.y + f.height - height/3*2) {
					return false;
				}
			}
		}
		return true;
	}
	
	private boolean canDown() {
		for(Furniture f : ResourceLoader.furniture) {
			if(f.x >= x + width || f.x + f.width <= x) {
				continue;
			}
			if(f.position == Position.front) {
				if(y + height >= f.y + height/4) {
					return false;
				}
			}
		}
		return true;
	}
	
	private boolean canLeft() {
		if(x <= -16) {
			return false;
		}
		for(Furniture f : ResourceLoader.furniture) {
			if(f.position == Position.back || f.position == Position.front) {
				continue;
			}
			if(f.y + f.height < y || f.y > y + height) {
				continue;
			}
			if(x <= f.x + f.width) {
				return false;
			}
		}
		return true;
	}
	
	private boolean canRight() {
		if(x + width >= Graph.width + 16) {
			return false;
		}
		for(Furniture f : ResourceLoader.furniture) {
			if(f.position == Position.back || f.position == Position.front) {
				continue;
			}
			if(f.y + f.height < y || f.y > y + height) {
				continue;
			}
			if(x + width >= f.x) {
				return false;
			}
		}
		return true;
	}
}
