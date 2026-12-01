package Entities;

import PizzaEngine.Ingredient;
import PizzaEngine.IngredientManager;

public class QueuePosition {

	public QueuePosition(int x, int y, Direction direction) {
		this.x = x;
		this.y = y;
		this.direction = direction;
	}
	
	public String encode() {
		String res = "";
		if(customer == null || customer.going_to_pizza) {
			res += "null";
			return res;
		}
		res += customer.x + " " + customer.y + " ";
		res += customer.id + " ";
		if(customer.pizza_wish == null) {
			return res;
		}
 		for(Ingredient ing : IngredientManager.ingredients) {
 			if(customer.in_pizza(customer.pizza_wish, ing)) {
 				res += "y ";
 			}else {
 				res += "n ";
 			}
 		}
 		return res;
	}
	
	public void addCustomer(NPC customer) {
		this.customer = customer;
		customer.setTargetCoords(x, y, direction);
	}
	
	int x, y;
	Direction direction;
	public NPC customer;
	
	public boolean in_position() {
		return Math.abs(x - customer.x) <= 4 && Math.abs(y - customer.y) <= 4;
	}
	
}
