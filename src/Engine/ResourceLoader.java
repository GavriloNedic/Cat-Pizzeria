package Engine;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import Entities.DialogeBox;
import Entities.NPC;
import Entities.Player;
import Entities.Queue;
import Menu.Button;
import Menu.ButtonType;
import Menu.MainMenu;
import Objects.Fryer;
import Objects.Furniture;
import Objects.Oven;
import Objects.Position;
import Objects.Trash;
import PizzaEngine.Dough;
import PizzaEngine.Fries;
import PizzaEngine.IngredientManager;
import PizzaEngine.Pizza;
import PizzaEngine.PizzaBox;
import PizzaEngine.PizzaPlace;
import Settings.SettingsWindow;
import Tutorial.Tutorial;

public class ResourceLoader implements Runnable{
	
	public static boolean loaded = false;
	Thread thread;
	
	//
	public static BufferedImage floor;
	public static Player player;
	public static ArrayList<Furniture> furniture = new ArrayList<Furniture>();
	static ArrayList<NPC> npcs = new ArrayList<NPC>();
	public static ArrayList<NPC> customers = new ArrayList<NPC>();
	public static Dough dough;
	public static ArrayList<Pizza> pizzas = new ArrayList<Pizza>();
	public static ArrayList<Fries> fries = new ArrayList<Fries>();
	public static Pizza base_pizza;
	public static BufferedImage subBg;
	public static Oven oven;
	public static DialogeBox dialogeBox;
	public static PizzaBox base_box;
	public static ArrayList<PizzaBox> boxes = new ArrayList<PizzaBox>();
	public static MainMenu menu;
	public static Trash trash;
	public static PizzaPlace pizzaPlace;
	public static Fries base_fries;
	public static IngredientManager ingredientManager;
	public static SettingsWindow settingsWindow;
	public static Fryer fryer;
	public static Tutorial tutorial;
	
	public static NPC going_for_pizza = null;
	//
	
	public ResourceLoader() {
		thread = new Thread(this);
		thread.start();
	}
	
	public static void spawnBox() {
		boxes.add(new PizzaBox(390, 60));
	}
	
	public static void spawnAndAdd(int x, int y, int index) {
		Queue.addToQueue(customers.get(spawnCustomer(x, y, index)));
	}
	
	public static Pizza spawnPizza(int x, int y) {
		pizzas.add(new Pizza(base_pizza.width, base_pizza.height, base_pizza.ingredients_x, base_pizza.ingredients_y));
		pizzas.get(pizzas.size() - 1).x = x;
		pizzas.get(pizzas.size() - 1).y = y;
		
		return pizzas.get(pizzas.size() - 1);
	}
	
	public static Fries spawnFries(int x, int y) {
		try {
			fries.add((Fries) base_fries.clone());
			fries.get(fries.size() - 1).x = x;
			fries.get(fries.size() - 1).y = y;
			return fries.get(fries.size() - 1);
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	
	@Override
	public void run() {
	
		load_menu();
		load_tutorial();
		load_bg();
		load_player();
		load_furniture();
		load_ingredients();
		load_NPCs();
		load_sounds();
		load_settings();
		
		afterLoad();
		loaded = true;
	}
	
	private void afterLoad() {
		tutorial.start();
	}
	
	public static int spawnCustomer(int x, int y, int index) {
		try {
			NPC t = (NPC) npcs.get(index).clone();
			t.setCoords(x, y);
			t.id = index;
			customers.add(t);
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		return customers.size() - 1;
	}
	
	private void load_tutorial() {
		tutorial = new Tutorial();
	}
	
	private void load_menu() {
		try {
			ArrayList<Button> buttons = new ArrayList<Button>();
			buttons.add(new Button(ImageIO.read(this.getClass().getResource("/play_button.png")), ImageIO.read(this.getClass().getResource("/play_button_hovered.png")), 280, 80, 380, ButtonType.play));
			menu = new MainMenu(ImageIO.read(this.getClass().getResource("/menu_bg.png")), ImageIO.read(this.getClass().getResource("/title.png")), 345, 142, buttons);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_furniture() {
		try {
			furniture.add(new Furniture(800, 120, 0, 420, ImageIO.read(this.getClass().getResource("/pult.png")), false, Position.front));
			furniture.add(new Furniture(130, 95, 600, 410, ImageIO.read(this.getClass().getResource("/kasa.png")), false, Position.front));
			furniture.add(new Furniture(430, 90, 120, 65, ImageIO.read(this.getClass().getResource("/kuhinja_pult.png")), false, Position.back));
			furniture.add(new Oven(255, 155, 545, 0, ImageIO.read(this.getClass().getResource("/oven.png")), true, Position.back, 80, 55, 80, 85));
			oven = (Oven)furniture.get(furniture.size() - 1);
			furniture.add(new Trash(85, 95, 20, 60, ImageIO.read(this.getClass().getResource("/trash.png")), Position.back));
			trash = (Trash)furniture.get(furniture.size() - 1);
			furniture.add(new Fryer(100, 80, 140, 45, ImageIO.read(this.getClass().getResource("/friteza.png")), true, Position.back, ImageIO.read(this.getClass().getResource("/fryer_above.png")), 260, 425, 50, 190, 1500));
			fryer = (Fryer)furniture.get(furniture.size() - 1);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_bg() {
		try {
			floor = resize(ImageIO.read(this.getClass().getResource("/bg1.png")), Graph.width, Graph.height);
			subBg = resize(ImageIO.read(this.getClass().getResource("/subwindow_bg.png")), Graph.width, 480);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_player() {
		try {
			player = new Player(140, 140, ImageIO.read(this.getClass().getResourceAsStream("/cat5.png")));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_NPCs() {
		for(int i = 1; i < 7; i ++) {
			try {
				npcs.add(new NPC(140, 140, ImageIO.read(this.getClass().getResourceAsStream("/cat" + i + ".png"))));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		try {
			dialogeBox = new DialogeBox(155, 105, 480, 450, ImageIO.read(this.getClass().getResourceAsStream("/dialoge_box.png")), 20, 20, 225, 105, 430, 450, ImageIO.read(this.getClass().getResourceAsStream("/dialoge_box_long.png")), 20, 20, 135, 10);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_sounds() {
		SoundManager.bell = new Sound("/bell.wav", false, (float)0.1);
		SoundManager.cooking = new Sound("/cooking_sound.wav", false, (float)0.01);
		SoundManager.cash_register = new Sound("/cash.wav", false, (float)0.1);
	}
	
	private void load_ingredients() {
		try {
			ingredientManager = new IngredientManager();
			ResourceLoader.pizzaPlace = new PizzaPlace(145, 70, 50, 430, 55, 65, 205, 430, ImageIO.read(this.getClass().getResourceAsStream("/box_outline.png")), ImageIO.read(this.getClass().getResourceAsStream("/fries_outline.png")), ImageIO.read(this.getClass().getResourceAsStream("/ready.png")), ImageIO.read(this.getClass().getResourceAsStream("/ready_hovered.png")), 69, 19, 130, 510);
			ResourceLoader.dough = new Dough(ImageIO.read(this.getClass().getResourceAsStream("/dough_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/dough_uncooked.png")), 105, 45, ImageIO.read(this.getClass().getResourceAsStream("/dough_above.png")), 320, 320);
			ResourceLoader.base_pizza = new Pizza(105, 45, 10, 10);
			ResourceLoader.base_box = new PizzaBox(145, 70, 105, 30, ImageIO.read(this.getClass().getResourceAsStream("/pizza_box_table.png")), ImageIO.read(this.getClass().getResourceAsStream("/pizza_box_held.png")));
			ResourceLoader.base_fries = new Fries(55, 65, ImageIO.read(this.getClass().getResourceAsStream("/fries.png")), 8, 110, 130, 33, 39);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void load_settings() {
		ResourceLoader.settingsWindow = new SettingsWindow(548, 64, 200);
	}

	public static BufferedImage resize(BufferedImage img, int newW, int newH) { 
	    Image tmp = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
	    BufferedImage dimg = new BufferedImage(newW, newH, BufferedImage.TYPE_INT_ARGB);

	    Graphics2D g2d = dimg.createGraphics();
	    g2d.drawImage(tmp, 0, 0, null);
	    g2d.dispose();

	    return dimg;
	} 
}
