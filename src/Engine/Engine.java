package Engine;

import Entities.CustomerTimer;
import Entities.NPC;
import Entities.Queue;
import Money.CashRegister;
import PizzaEngine.Fries;
import PizzaEngine.IngredientCup;
import PizzaEngine.IngredientManager;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;
import PizzaEngine.PizzaPlace;

public class Engine implements Runnable{

	static Thread thread;
	static boolean running;
	Graph graphics;
	ResourceLoader rl;
	public static State state = State.menu;
	
	Queue queue;
	void tick() {
		if(ResourceLoader.loaded) {
			
			if(state == State.menu) {
				ResourceLoader.menu.update();
			}
			
			else if(state == State.ingame || state == State.pizza || state == State.fryer) {
				if(state == State.ingame || state == State.fryer) {
					ResourceLoader.fryer.enter_exit_fryer();
				}
				if(state == State.fryer) {
					ResourceLoader.fryer.start_frying();
					ResourceLoader.fryer.fries_click();
					ResourceLoader.fryer.buy_fryer();
				}
				ResourceLoader.player.move();
				for(NPC npc : ResourceLoader.customers) {
					npc.move();
				}
				for(Pizza pizza : ResourceLoader.pizzas) {
					pizza.move_pizza();
				}
				for(PizzaBox box : ResourceLoader.boxes) {
					box.move_box();
				}
				for(Fries fries : ResourceLoader.fries) {
					fries.move_fries();
				}
				ResourceLoader.oven.cook();
				ResourceLoader.fryer.fry();
				if(ResourceLoader.going_for_pizza != null) {
					NPC customer = ResourceLoader.going_for_pizza;
					if(Math.abs(PizzaPlace.npc_pickup_x - customer.x) <= 4 && Math.abs(PizzaPlace.npc_pickup_y - customer.y) <= 4) {
						customer.carryBox(ResourceLoader.pizzaPlace.box);
						customer.carryFries(ResourceLoader.pizzaPlace.fries);
						ResourceLoader.going_for_pizza = null;
					}
				}
				
				ResourceLoader.pizzaPlace.check_hover(Input.mouse_x, Input.mouse_y);
				box_spawner();
				pizza_spawner();
				if(ResourceLoader.tutorial.active == false) {
					CustomerTimer.spawnCustomer();
				}
				else {
					ResourceLoader.tutorial.do_stuff();
				}
			}
			
			if(state == State.ingame || state == State.settings) {
				ResourceLoader.settingsWindow.change_state();
				if(state == State.settings) {
					ResourceLoader.settingsWindow.button_click();
					ResourceLoader.settingsWindow.button_hover();
				}
			}
			
			player_click();
			player_key();
		}
	}
	
	private int click_cd = 0;
	
	public static int box_timer = 0;
	void box_spawner() {
		if(box_timer == 0) {
			ResourceLoader.spawnBox();
		}
		if(box_timer >= 0) {
			box_timer --;
		}
	}
	
	public static int pizza_timer = 0;
	void pizza_spawner() {
		if(pizza_timer == 0) {
			ResourceLoader.spawnPizza(270, 75);
		}
		if(pizza_timer >= 0) {
			pizza_timer --;
		}
	}
	
	void player_key() {
		if(state == State.pizza) {
			if(Input.SPACE) {
				state = State.ingame;
				ResourceLoader.player.selectedPizza = null;
				if(ResourceLoader.tutorial.active && ResourceLoader.tutorial.currentTask.id == 5 && ResourceLoader.tutorial.currentTask.completed == false) {
					ResourceLoader.tutorial.currentTask.completed = true;
				}
			}
		}
		else {
			if(Input.F) {
				
			}
		}
	}
	
	void player_click() {
		if(click_cd > 0) {
			click_cd --;
			return;
		}
		if(click_cd == 0) {
			if(Input.LEFT) {
				click_cd = 30;
				//
				if(state == State.ingame) {
					if(ResourceLoader.player.selectPizza(Input.mouse_x, Input.mouse_y)) {
						state = State.pizza;
					}
					if(ResourceLoader.pizzaPlace.hovered && ResourceLoader.pizzaPlace.button_visible) {
						if(!Queue.empty) {
							Queue.popQueue();
							ResourceLoader.pizzaPlace.button_visible = false;
						}
					}
				}
				else if(state == State.pizza) {
					for(IngredientCup cup : IngredientManager.cups) {
						if(Input.mouse_x >= cup.x && Input.mouse_x <= cup.x + cup.width && Input.mouse_y >= cup.y && Input.mouse_y <= cup.y + cup.height) {
							ResourceLoader.player.selectedPizza.addIngredient(cup.name);
							break;
						}
					}
					for(IngredientCup cup : IngredientManager.locked_cups) {
						if(Input.mouse_x >= cup.x && Input.mouse_x <= cup.x + cup.width && Input.mouse_y >= cup.y && Input.mouse_y <= cup.y + cup.height) {
							if(CashRegister.wallet >= cup.price) {
								IngredientManager.unlock_ingredient(cup.name);
								SoundManager.cash_register.playSound();
							}
							break;
						}
					}
				}
				//
			}	
			if(Input.RIGHT) {
				click_cd = 30;
				//
				if(state == State.ingame) {
					if(ResourceLoader.player.carrying_pizza) {
						ResourceLoader.player.drop_pizza(Input.mouse_x, Input.mouse_y);
					}
					else {
						for(Pizza pizza : ResourceLoader.pizzas) {
							if(Input.mouse_x >= pizza.x && Input.mouse_x <= pizza.x + pizza.width && Input.mouse_y >= pizza.y && Input.mouse_y <= pizza.y + pizza.height) {
								ResourceLoader.player.carry_pizza(pizza);
								break;
							}
						}
					}
					if(ResourceLoader.player.carrying_box) {
						ResourceLoader.player.drop_box(Input.mouse_x, Input.mouse_y);
					}
					else {
						for(PizzaBox box : ResourceLoader.boxes) {
							if(Input.mouse_x >= box.x && Input.mouse_x <= box.x + box.width_table && Input.mouse_y >= box.y && Input.mouse_y <= box.y + box.height_table) {
								ResourceLoader.player.carry_box(box);
								break;
							}
						}
					}
					if(ResourceLoader.player.carrying_fries) {
						ResourceLoader.player.drop_fries(Input.mouse_x, Input.mouse_y);
					}
					else {
						for(Fries fries : ResourceLoader.fries) {
							if(Input.mouse_x >= fries.x && Input.mouse_x <= fries.x + fries.width && Input.mouse_y >= fries.y && Input.mouse_y <= fries.y + fries.height) {
								ResourceLoader.player.carry_fries(fries);
								break;
							}
						}
					}
				}
				else if(state == State.pizza) {

				}
				//
			}
			if(Input.MIDDLE) {
				click_cd = 30;
				//

				//
			}
		}
	}
	
	void init() {
		graphics = new Graph(800, 800, "CatShop!");
		rl = new ResourceLoader();
		queue = new Queue();
	}
	
	public synchronized void start() {
		if(running) {
			return;
		}
		thread = new Thread(this);
		thread.start();
		running = true;
	}
	
	public static synchronized void stop() {
		if(!running) {
			return;
		}
		try {
			thread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		running = false;
	}
	
	@Override
	public void run() {
		
		init();
		
		int fps = 60;
		double timePerTick = 1000000000 / fps;
		double delta = 0;
		long now;
		long lastTime = System.nanoTime();
		
		while(running) {
			now = 	System.nanoTime();
			delta += (now - lastTime) / timePerTick;
			lastTime = now;
			
			if(delta >= 1) {
				tick();
				graphics.render();
				delta --;
			}
		}
		
	}
}
