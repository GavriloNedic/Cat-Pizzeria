package Tutorial;

import java.awt.Color;
import java.awt.Graphics;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import Engine.Graph;
import Engine.ResourceLoader;
import Engine.SoundManager;
import Entities.Direction;

public class Tutorial {

	public Tutorial() {
		try {
			tutor = new Tutor(140, 140, ImageIO.read(this.getClass().getResourceAsStream("/cat7.png")));
		} catch (IOException e) {
			e.printStackTrace();
		}
		textBlock = new TextBlock(Graph.width - 30, 100, new Color(227, 225, 218), new Color(194, 183, 143));
		
		tasks.add(new Task(line1));
		tasks.add(new Task(line2));
		tasks.add(new Task(line3));
		tasks.add(new Task(line4));
		tasks.add(new Task(line5));
		tasks.add(new Task(line6));
		tasks.add(new Task(line7));
		tasks.add(new Task(line8));
		tasks.add(new Task(line9));
		tasks.add(new Task(line10));
		tasks.add(new Task(line11));
		tasks.add(new Task(line12));
		tasks.add(new Task(line13));
		
		currentTask = tasks.get(0);
		textBlock.setText(currentTask.text);
	}
	
	public Task currentTask;
	private int task_counter = 0;
	
	public void nextTask() {
		task_counter ++;
		if(task_counter > tasks.size()) {
			return;
		}
		currentTask.completed = true;
		currentTask = tasks.get(task_counter);
		textBlock.setText(currentTask.text);
	}
	
	public Tutor tutor;
	TextBlock textBlock;
	public boolean active = false;
	public boolean completed = false;
	
	public ArrayList<Task> tasks = new ArrayList<Task>();
	
	String line1 = "Hello there, Welcome to CatPizzeria!";
	String line2 = "I will be your guide here, and I'll show you how to make this place work!";
	String line3 = "This is where pizza dough is made, so whenever you need it, this is where you'll find it.";
	String line4 = "Oh there's a customer who wants pizza";
	String line5 = "Left-click on the dough to add ingredients";
	String line6 = "Whenever you want to move something (like dough or pizza boxes), right-click on it";
	String line7 = "Right-click on the dough";
	String line8 = "Move uncooked pizza into the oven. Right-click the oven to drop it";
	String line9 = "Right-click cooked pizza and move it into the box";
	String line10 = "Move the box into the designated area on the front counter";
	String line11 = "Click the READY button to mark the pizza as ready";
	String line12 = "You just got the money from the customer. You can use it to buy more ingredients or upgrades";
	String line13 = "That's about it, good luck!!";
	
	//Task 1
	private int task1_counter = 360;
	//Task 2
	private int task2_counter = 420;
	//Task 3
	private int task3_counter = 480;
	//Task 4
	private boolean spawned = false;
	private void spawn_first_customer() {
		if(spawned) {
			return;
		}
		spawned = true;
		ResourceLoader.spawnAndAdd(200, 900, (int)(Math.random() * (6 - 1) + 1));
		SoundManager.bell.playSound();
	}
	private int task4_counter = 360;
	//Task 5
	//Task 6
	private int task6_counter = 360;
	//Task 7
	//Task 8
	//Task 9
	//Task 10
	//Task 11
	//Task 12
	private int task12_counter = 360;
	//Task 13
	private int task13_counter = 240;
	
	public void do_stuff() {
		tutor.move();
		textBlock.update_textbox();
		task_changer(currentTask);
	}
	
	public void task_changer(Task task) {
		switch(task.id) {
		case 1:
			if(task1_counter > 0) {
				task1_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 2:
			if(task2_counter > 0) {
				task2_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 3:
			tutor.setTargetCoords(252, 90, Direction.up);
			if(task3_counter > 0) {
				task3_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 4:
			spawn_first_customer();
			tutor.setTargetCoords(165, 200, Direction.down);
			if(task4_counter > 0) {
				task4_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 5:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 6:
			if(task6_counter > 0) {
				task6_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 7:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 8:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 9:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 10:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 11:
			if(currentTask.completed) {
				nextTask();
			}
			break;
		case 12:
			if(task12_counter > 0) {
				task12_counter --;
				return;
			}
			else {
				nextTask();
			}
			break;
		case 13:
			tutor.setTargetCoords(-200,  200, Direction.down);
			if(task13_counter > 0) {
				task13_counter --;
				return;
			}
			else {
				stop();
			}
			break;
		}
		
	}
	
	public void start() {
		if(completed) {
			return;
		}
		active = true;
		tutor.spawn_tutor(-200, 200);
		tutor.setTargetCoords(165, 200, Direction.down);
	}
	
	public void stop() {
		active = false;
		completed = true;
	}
	
	public void render_textbox(Graphics g) {
		if(!active) {
			return;
		}
		textBlock.render(g);
	}
	
	public void render_tutor(Graphics g) {
		if(!active) {
			return;
		}
		g.drawImage(tutor.active_tex, tutor.x, tutor.y, null);
	}
	
	public void render(Graphics g) {
		if(!active) {
			return;
		}
		g.drawImage(tutor.active_tex, tutor.x, tutor.y, null);
		textBlock.render(g);
	}
	
}
