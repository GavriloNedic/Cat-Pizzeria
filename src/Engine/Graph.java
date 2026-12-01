package Engine;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;

import Entities.NPC;
import Money.CashRegister;
import Objects.Furniture;
import Objects.Position;
import PizzaEngine.Fries;
import PizzaEngine.IngredientManager;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;

@SuppressWarnings("unused")
public class Graph extends JFrame{
	
	private static final long serialVersionUID = 1L;

	Canvas canvas;
	BufferStrategy bs;
	public static Graphics g;
	public static int width, height;
	Input input;
	Font font = new Font("Courier", Font.PLAIN, 25);
	
	public Graph(int width, int height, String title) {
		
		input = new Input();
		
		Graph.width = width;
		Graph.height = height;
		this.frameInit();
		this.setSize(width, height);
		this.setTitle(title);
		this.setPreferredSize(new Dimension(width, height));
		this.setMaximumSize(new Dimension(width, height));
		this.setMinimumSize(new Dimension(width, height));
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		this.setUndecorated(true);
		this.setFocusable(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		canvas = new Canvas();
		
		canvas.addMouseListener(input);
		canvas.addKeyListener(input);
		canvas.addMouseMotionListener(input);
		this.addMouseListener(input);
		this.addKeyListener(input);
		this.addMouseMotionListener(input);
		
		this.add(canvas);
		this.pack();
		
		this.setVisible(true);
	}
	
	private int barLenght;
	private int maxBarLenght = width/3*2;
	
	private void loadingScreen() {
		g.setColor(new Color(245, 225, 179));
		g.fillRect(0, 0, width, height);
		g.setColor(Color.white);
		g.fillRect(width/6, height/2 - 10, barLenght, 20);
		if(barLenght < maxBarLenght) {
			barLenght ++;
		}
		
	}
	
	private void render_menu() {
		ResourceLoader.menu.render_menu(g);
	}
	
	private void render_background() {
		g.drawImage(ResourceLoader.floor, 0, 0, null);
	}
	
	private void render_player() {
		g.drawImage(ResourceLoader.player.active_tex, ResourceLoader.player.x, ResourceLoader.player.y, null);
	}
	
	private void render_furniture_front() {
		for(Furniture f : ResourceLoader.furniture) {
			if(f.position == Position.front) {
				g.drawImage(f.tex, f.x, f.y, null);
			}
		}
	}
	
	private void render_furniture_back() {
		for(Furniture f : ResourceLoader.furniture) {
			if(f.position == Position.back) {
				g.drawImage(f.tex, f.x, f.y, null);
			}
		}
	}
	
	private void render_NPCS() {
		for(NPC npc : ResourceLoader.customers) {
			g.drawImage(npc.active_tex, npc.x, npc.y, null);
			if(npc.carrying_box) {
				g.drawImage(npc.box_held.tex_held, npc.x + NPC.pizza_x, npc.y + NPC.pizza_y, null);
			}
			if(npc.carrying_fries) {
				g.drawImage(npc.fries_held.tex_held, npc.x + NPC.fries_x, npc.y + NPC.pizza_y, null);
			}
		}
	}
	
	private void render_pizzas() {
		for(Pizza p : ResourceLoader.pizzas) {
			if(p.in_box) {
				continue;
			}
			p.renderPizza(g);
		}
	}
	
	private void dimBg() {
		g.setColor(new Color(0,0,0, 170));
		g.fillRect(0, 0, width, height);
	}
	
	private void render_sub_bg() {
		g.drawImage(ResourceLoader.subBg, 0, 160, null);
	}
	
	private void render_cups() {
		IngredientManager.renderCups(g);
	}
	
	private void render_pizza_above() {
		ResourceLoader.player.selectedPizza.renderPizzaAbove(g);
	}
	
	private void render_carried_pizza() {
		if(ResourceLoader.player.carrying_pizza == false) {
			return;
		}
		ResourceLoader.player.carriedPizza.renderPizza(g);
	}
	
	private void render_pizza_on_desk() {
		for(Pizza p : ResourceLoader.pizzas) {
			if(p.in_box) {
				continue;
			}
			if(p.on_front_desk) {
				p.renderPizza(g);
			}
		}
	}

	private void render_dialoge_box() {
		if(ResourceLoader.dialogeBox.visible) {
			ResourceLoader.dialogeBox.render_box(g);
		}
	}
	
	private void render_pizza_box() {
		for(PizzaBox pizzaBox : ResourceLoader.boxes) {
			if(pizzaBox.on_front_desk) {
				continue;
			}
			if(pizzaBox.held == false) {
				g.drawImage(pizzaBox.tex_table, pizzaBox.x, pizzaBox.y, null);
			}
		}
	}
	
	private void render_carried_box() {
		if(!ResourceLoader.player.carrying_box) {
			return;
		}
		g.drawImage(ResourceLoader.player.carriedBox.tex_table, ResourceLoader.player.carriedBox.x, ResourceLoader.player.carriedBox.y, null);
	}
	
	private void render_pizza_box_on_desk() {
		for(PizzaBox pizzaBox : ResourceLoader.boxes) {
			if(!pizzaBox.on_front_desk) {
				continue;
			}
			if(pizzaBox.held == false) {
				g.drawImage(pizzaBox.tex_table, pizzaBox.x, pizzaBox.y, null);
			}
		}
	}
	
	private void render_box_outline() {
		ResourceLoader.pizzaPlace.render(g);
	}
	
	String exit_text = "Press SPACE to exit";
	private void render_exit_text() {
		g.setFont(font);
		g.setColor(Color.white);
		if(ResourceLoader.tutorial.active) {
			g.setColor(Color.black);
		}
		g.drawString(exit_text, 285, 700);
	}
	
	private void render_money() {
		CashRegister.displayMoney(g);
	}
	
	private void render_settings() {
		ResourceLoader.settingsWindow.renderSettings(g);
	}
	
	private void render_fryer() {
		ResourceLoader.fryer.render_above(g);
	}
	
	private void render_fries() {
		for(Fries fries : ResourceLoader.fries) {
			if(fries.player_held) {
				continue;
			}
			g.drawImage(fries.tex, fries.x, fries.y , null);
		}
	}
	
	private void render_carried_fries() {
		if(ResourceLoader.player.carrying_fries == false) {
			return;
		}
		g.drawImage(ResourceLoader.player.carriedFries.tex, ResourceLoader.player.carriedFries.x, ResourceLoader.player.carriedFries.y, null);
	}
	
	private void render_fries_on_desk() {
		for(Fries fries : ResourceLoader.fries) {
			if(fries.on_front_desk) {
				g.drawImage(fries.tex, fries.x, fries.y, null);
			}
		}
	}
	
	private void render_tutorial() {
		ResourceLoader.tutorial.render(g);
	}
	
	public void render() {
		bs = canvas.getBufferStrategy();
		if(bs == null) {
			canvas.createBufferStrategy(3);
			return;
		}
		g = bs.getDrawGraphics();
		//
		g.setFont(font);
		
		if(!ResourceLoader.loaded) {
			loadingScreen();	
		}
		else {
			if(Engine.state == State.menu) {
				render_menu();
			}
			else if(Engine.state == State.ingame) {
				render_background();
				render_furniture_back();
				render_pizzas();
				render_fries();
				render_pizza_box();
				render_player();
				render_furniture_front();
				render_NPCS();
				render_pizza_on_desk();
				render_pizza_box_on_desk();
				render_fries_on_desk();
				render_dialoge_box();
				render_box_outline();
				render_carried_pizza();
				render_carried_box();
				render_carried_fries();
				render_money();
				render_tutorial();
			}
			else if(Engine.state == State.pizza) {
				render_background();
				render_furniture_back();
				render_pizzas();
				render_fries();
				render_pizza_box();
				render_player();
				render_furniture_front();
				render_NPCS();
				render_pizza_on_desk();
				render_pizza_box_on_desk();
				render_fries_on_desk();
				render_dialoge_box();
				render_tutorial();
				
				dimBg();
				ResourceLoader.tutorial.render_textbox(g);;
				render_money();
				render_sub_bg();
				render_cups();
				render_pizza_above();
				render_exit_text();
			}
			else if(Engine.state == State.settings) {
				render_background();
				render_furniture_back();
				render_pizzas();
				render_fries();
				render_pizza_box();
				render_player();
				render_furniture_front();
				render_NPCS();
				render_pizza_on_desk();
				render_pizza_box_on_desk();
				render_fries_on_desk();
				render_dialoge_box();
				render_money();
				render_tutorial();
				
				dimBg();
				render_settings();
			}
			else if(Engine.state == State.fryer) {
				render_background();
				render_furniture_back();
				render_pizzas();
				render_fries();
				render_pizza_box();
				render_player();
				render_furniture_front();
				render_NPCS();
				render_pizza_on_desk();
				render_pizza_box_on_desk();
				render_fries_on_desk();
				render_dialoge_box();
				
				dimBg();
				render_money();
				render_sub_bg();
				render_fryer();
				render_exit_text();
			}
		}
		//
		bs.show();
		g.dispose();
		
	}
	
}
