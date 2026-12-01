package Entities;

import java.util.ArrayList;

import Engine.ResourceLoader;
import PizzaEngine.PizzaPlace;

public class Queue {

	public Queue() {
		queue.add(new QueuePosition(600, 490, Direction.up));
		queue.add(new QueuePosition(600, 600, Direction.up));
		for(int i = 0; i < 4; i ++) {
			queue.add(new QueuePosition(500 - 100*i, 600, Direction.right));
		}
	}
	
	public static void decode(String encoded, int index) {
		if(encoded.equals("null")) {
			return;
		}
		String[] keywords = encoded.split(" ");
		ResourceLoader.spawnAndAdd(Integer.parseInt(keywords[0]), Integer.parseInt(keywords[1]), Integer.parseInt(keywords[2]));
	}
	
	public static void addToQueue(NPC customer) {
		DialogeBox box = ResourceLoader.dialogeBox;
		if(full) {
			return;
		}
		queue.get(queueSize).addCustomer(customer);
		queueSize ++;
		if(queueSize == queue.size()) {
			full = true;
		}
		if(queueSize == 1) {
			if(customer.pizza_wish == null) {
				customer.generate_pizza();
			}
			box.update_order(customer.pizza_wish, customer.fries_wish);
			box.visible = true;
			empty = false;
		}
	}
	
	public static void popQueue() {
		if(empty) {
			return;
		}
		DialogeBox box = ResourceLoader.dialogeBox;
		queue.get(0).customer.going_to_pizza = true;
		queue.get(0).customer.setTargetCoords(PizzaPlace.npc_pickup_x, PizzaPlace.npc_pickup_y, Direction.up);
		ResourceLoader.going_for_pizza = queue.get(0).customer;
		queueSize --;
		for(int i = 1; i < queue.size(); i ++) {
			if(queue.get(i).customer == null) {
				break;
			}
			queue.get(i - 1).addCustomer(queue.get(i).customer);
			queue.get(i).customer = null;
		}
		if(queueSize > 0) {
			queue.get(0).customer.generate_pizza();
			box.update_order(queue.get(0).customer.pizza_wish, queue.get(0).customer.fries_wish);
			box.visible = true;
			full = false;
		}
		else {
			empty = true;
		}
	}
	
	public static ArrayList<QueuePosition> queue = new ArrayList<QueuePosition>();
	private static int queueSize = 0;
	public static boolean full = false;
	public static boolean empty = true;
	
}
