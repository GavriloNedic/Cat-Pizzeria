package PizzaEngine;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import Engine.ResourceLoader;
import Engine.SoundManager;
import Money.CashRegister;

public class IngredientManager {

	public IngredientManager() {
		try {
			locked_ingredients.add(new Ingredient(85, 25, IngredientName.tomato, ImageIO.read(this.getClass().getResourceAsStream("/tomato_uncooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/tomato_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/tomato_up.png")), 320, 320, 5));
			locked_ingredients.add(new Ingredient(85, 25, IngredientName.ham, ImageIO.read(this.getClass().getResourceAsStream("/ham_uncooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/ham_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/ham_up.png")), 320, 320, 15));
			locked_ingredients.add(new Ingredient(85, 25, IngredientName.cheese, ImageIO.read(this.getClass().getResourceAsStream("/cheese_uncooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/cheese_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/cheese_up.png")), 320, 320, 10));
			locked_ingredients.add(new Ingredient(85, 25, IngredientName.mushroomes, ImageIO.read(this.getClass().getResourceAsStream("/shroomes_uncooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/shroomes_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/shroomes_up.png")), 320, 320, 20));
			locked_ingredients.add(new Ingredient(85, 25, IngredientName.pepper, ImageIO.read(this.getClass().getResourceAsStream("/pepper_uncooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/pepper_cooked.png")), ImageIO.read(this.getClass().getResourceAsStream("/pepper_up.png")), 320, 320, 40));
			locked_cups.add(new IngredientCup(125, 95, 485, 175, ImageIO.read(this.getClass().getResourceAsStream("/tomato_cup.png")), IngredientName.tomato, 0));
			locked_cups.add(new IngredientCup(125, 95, 485, 290, ImageIO.read(this.getClass().getResourceAsStream("/cheese_cup.png")), IngredientName.cheese, 30));
			locked_cups.add(new IngredientCup(125, 95, 485, 405, ImageIO.read(this.getClass().getResourceAsStream("/ham_cup.png")), IngredientName.ham, 80));
			locked_cups.add(new IngredientCup(125, 95, 485, 520, ImageIO.read(this.getClass().getResourceAsStream("/shroomes_cup.png")), IngredientName.mushroomes, 150));
			locked_cups.add(new IngredientCup(125, 95, 640, 175, ImageIO.read(this.getClass().getResourceAsStream("/pepper_cup.png")), IngredientName.pepper, 250));
			
			cup_cover = ResourceLoader.resize(ImageIO.read(this.getClass().getResourceAsStream("/cup_cover.png")), 125, 95);
			
			unlock_ingredient(IngredientName.tomato);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private static BufferedImage cup_cover;
	
	public static void buy_fryer() {
		CashRegister.subtractMoney(ResourceLoader.fryer.price);
		SoundManager.cash_register.playSound();
		unlock_fryer();
	}
	
	public static void unlock_fryer() {
		fries_available = true;
	}
	
	public static void unlock_ingredient(IngredientName name) {
		for(Ingredient ing : locked_ingredients) {
			if(ing.name == name) {
				ingredients.add(ing);
				locked_ingredients.remove(ing);
				break;
			}
		}
		for(IngredientCup cup : locked_cups) {
			if(cup.name == name) {
				cups.add(cup);
				locked_cups.remove(cup);
				CashRegister.subtractMoney(cup.price);
				return;
			}
		}
	}
	
	public static void renderCups(Graphics g) {
		for(IngredientCup cup : cups) {
			g.drawImage(cup.tex, cup.x, cup.y, null);
		}
		for(IngredientCup cup : locked_cups) {
			g.drawImage(cup.tex, cup.x, cup.y, null);
			g.drawImage(cup_cover, cup.x, cup.y, null);
			if(CashRegister.wallet >= cup.price) {
				g.setColor(new Color(44, 122, 65));
			}
			else {
				g.setColor(new Color(227, 43, 30));
			}
			g.setFont(new Font("Courier", Font.PLAIN, 20));
			g.drawString(Integer.toString(cup.price) + "$", cup.x + (cup.width - g.getFontMetrics().stringWidth(Integer.toString(cup.price) + "$"))/2, cup.y + 57);
		}
	}
	
	public static ArrayList<Ingredient> ingredients = new ArrayList<Ingredient>();
	public static ArrayList<IngredientCup> cups = new ArrayList<IngredientCup>();
	public static boolean fries_available = false;
	
	public static ArrayList<Ingredient> locked_ingredients = new ArrayList<Ingredient>();
	public static ArrayList<IngredientCup> locked_cups = new ArrayList<IngredientCup>();
	
}
