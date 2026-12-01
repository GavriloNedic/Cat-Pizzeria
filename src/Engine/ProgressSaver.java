package Engine;

import java.util.prefs.Preferences;

import Entities.CustomerTimer;
import Entities.Queue;
import Money.CashRegister;
import PizzaEngine.Ingredient;
import PizzaEngine.IngredientManager;
import PizzaEngine.IngredientName;

public class ProgressSaver {

	public ProgressSaver() {
		pref = Preferences.userRoot().node(this.getClass().getName());
	}
	
	static Preferences pref;
	
	public static void saveProgress() {
		if(pref == null) {
			return;
		}
		savePlayer();
		saveCustomers();
		saveIngredients();
	}
	
	public static void loadProgress() {
		loadPlayer();
		loadCustomers();
		loadIngredients();
	}
	
	public static void deleteProgress() {
		deletePlayer();
		deleteCustomers();
		deleteIngredients();
	}
	
	private static void savePlayer() {
		pref.putInt("playerX", ResourceLoader.player.x);
		pref.putInt("playerY", ResourceLoader.player.y);
		pref.putInt("money", CashRegister.wallet);
		pref.putBoolean("tutorialCompleted", ResourceLoader.tutorial.completed);
	}
	private static void saveCustomers() {
		pref.putInt("customerTimer", CustomerTimer.counter);
		for(int i = 0; i < Queue.queue.size(); i++) {
			pref.put("customer" + i, Queue.queue.get(i).encode());
		}
	}
	private static void saveIngredients() {
		String res = "";
		for(Ingredient ing : IngredientManager.ingredients) {
			res += ing.name.toString() + "-";
		}
		pref.put("ingredients", res);
		pref.putBoolean("fries", IngredientManager.fries_available);
	}
	private static void loadPlayer() {
		ResourceLoader.player.x = pref.getInt("playerX", 400);
		ResourceLoader.player.y = pref.getInt("playerY", 185);
		CashRegister.addMoney(pref.getInt("money", 0));
		ResourceLoader.tutorial.completed = pref.getBoolean("tutorialCompleted", false);
	}
	
	private static void loadCustomers() {
		CustomerTimer.counter = pref.getInt("customerTimer", 120);
		if(ResourceLoader.tutorial.completed == false) {
			return;
		}
		for(int i = 0; i < Queue.queue.size(); i++) {
			Queue.decode(pref.get("customer" + i, "null"), i);
		}
	}
	private static void loadIngredients() {
		String[] res = pref.get("ingredients", "").split("-");
		if(res[0].equals("")) {
			return;
		}
		for(String s : res) {
			IngredientManager.unlock_ingredient(IngredientName.valueOf(s.trim()));
		}
		if(pref.getBoolean("fries", false)) {
			IngredientManager.unlock_fryer();
		}
	}
	
	private static void deletePlayer() {
		pref.putInt("playerX", 400);
		pref.putInt("playerY", 185);
		pref.putInt("money", 0);
		pref.putBoolean("tutorialCompleted", false);
	}
	private static void deleteCustomers() {
		pref.putInt("customerTimer", 120);
		for(int i = 0; i < Queue.queue.size(); i++) {
			pref.put("customer" + i, "null");
		}
	}
	private static void deleteIngredients() {
		pref.put("ingredients", "");
		pref.putBoolean("fries", false);
	}
}
