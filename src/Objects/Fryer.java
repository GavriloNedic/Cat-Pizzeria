package Objects;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import Engine.Engine;
import Engine.Graph;
import Engine.Input;
import Engine.ResourceLoader;
import Engine.State;
import Money.CashRegister;
import PizzaEngine.Fries;
import PizzaEngine.IngredientManager;

public class Fryer extends Furniture{

	public Fryer(int width, int height, int x, int y, BufferedImage tex, boolean interactable, Position pos, BufferedImage tex_above, int width_above, int height_above, int x_above, int y_above, int price) {
		super(width, height, x, y, tex, interactable, pos);
		this.width_above = width_above;
		this.height_above = height_above;
		this.x_above = x_above;
		this.y_above = y_above;
		this.tex_above = ResourceLoader.resize(tex_above, width_above, height_above);
		this.price = price;
		this.buy_button_width = 390;
		this.buy_button_height = 130;
		try {
			this.buy_button = ResourceLoader.resize(ImageIO.read(this.getClass().getResource("/buy_frier.png")), buy_button_width, buy_button_height);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int price;
	
	int buy_button_width, buy_button_height;
	int buy_button_x = 205;
	int buy_button_y = 335;
	BufferedImage buy_button;
	
	BufferedImage tex_above;
	int width_above, height_above, x_above, y_above;
	
	int timer = 0;
	boolean on = false;
	Fries f1, f2;
	
	int fries_x1 = 400;
	int fries_x2 = 600;
	int fries_y1 = 320;
	int fries_y2 = 320;
	
	int signal_x = 279;
	int signal_y = 203;
	int signal_width = 12;
	int signal_height = 12;
	
	int button_x = 70;
	int button_y = 203;
	int button_width = 20;
	int button_height = 17;
	
	public void buy_fryer() {
		if(IngredientManager.fries_available) {
			return;
		}
		if(CashRegister.wallet < price) {
			return;
		}
		if(Input.mouse_x > buy_button_x && Input.mouse_x < buy_button_x + buy_button_width && Input.mouse_y > buy_button_y && Input.mouse_y < buy_button_y + buy_button_height && Input.LEFT) {
			IngredientManager.buy_fryer();
		}
	}
	
	public void fries_click() {
		if(IngredientManager.fries_available == false) {
			return;
		}
		if(f1 != null) {
			if(f1.check_click_above()) {
				f1 = null;
				ResourceLoader.player.carry_fries(ResourceLoader.spawnFries(0, 0));
				Engine.state = State.ingame;
			}
		}
		if(f2 != null) {
			if(f2.check_click_above()) {
				f2 = null;
				ResourceLoader.player.carry_fries(ResourceLoader.spawnFries(0, 0));
				Engine.state = State.ingame;
			}
		}
	}
	
	public void start_frying() {
		if(IngredientManager.fries_available == false) {
			return;
		}
		if(timer != 0) {
			return;
		}
		if(Input.mouse_x > button_x && Input.mouse_x < button_x + button_width && Input.mouse_y > button_y && Input.mouse_y < button_y + button_height && Input.LEFT) {
			timer = 1200;
			on = true;
		}
	}
	
	public void fry() {
		if(IngredientManager.fries_available == false) {
			return;
		}
		if(!on) {
			return;
		}
		if(timer > 0) {
			timer --;
		}
		if(timer == 0) {
			on = false;
			if(f1 == null) {
				try {
					f1 = (Fries) ResourceLoader.base_fries.clone();
					f1.x_above = fries_x1;
					f1.y_above = fries_y1;
				} catch (CloneNotSupportedException e) {
					e.printStackTrace();
				}
			}
			if(f2 == null) {
				try {
					f2 = (Fries) ResourceLoader.base_fries.clone();
					f2.x_above = fries_x2;
					f2.y_above = fries_y2;
				} catch (CloneNotSupportedException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	public void enter_exit_fryer() {
		if(Engine.state == State.fryer) {
			if(Input.SPACE) {
				Engine.state = State.ingame;
				return;
			}
		}
		else if(Engine.state == State.ingame) {
			if(Input.mouse_x > x && Input.mouse_x < x + width && Input.mouse_y > y && Input.mouse_y < y + height && Input.LEFT) {
				Engine.state = State.fryer;
			}
		}
	}
	
	public void render_above(Graphics g) {
		g.setColor(Color.black);
		g.setFont(new Font("Courier", Font.PLAIN, 22));
		g.drawImage(tex_above, x_above, y_above, null);
		g.drawString(Integer.toString(timer / 60), x_above + width_above/2 - g.getFontMetrics().stringWidth((Integer.toString(timer / 60)))/2, y_above + 29);
		if(on) {
			g.setColor(Color.GREEN);
		}
		else {
			g.setColor(Color.RED);
		}
		g.fillRect(signal_x, signal_y, signal_width, signal_height);
		if(f1 != null) {
			g.drawImage(f1.tex_above, f1.x_above, f1.y_above, null);
		}
		if(f2 != null) {
			g.drawImage(f2.tex_above, f2.x_above, f2.y_above, null);
		}
		if(IngredientManager.fries_available == false) {
			g.drawImage(buy_button, buy_button_x, buy_button_y, null);
			g.setColor(new Color(0,0,0, 200));
			g.fillRect(0, 160, Graph.width, 480);
			if(CashRegister.wallet >= price) {
				g.setColor(new Color(44, 122, 65));
			}
			else {
				g.setColor(new Color(227, 43, 30));
			}
			g.setFont(new Font("Courier", Font.PLAIN, 25));
			g.drawString(Integer.toString(this.price) + "$", buy_button_x + buy_button_width/2 - g.getFontMetrics().stringWidth(Integer.toString(this.price) + "$")/2, buy_button_y + buy_button_height/2);
		}
	}
	
}
