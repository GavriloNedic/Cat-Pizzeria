package Entities;

import Engine.ResourceLoader;
import Engine.SoundManager;

public class CustomerTimer {

	public static int counter = 120;
	
	public static void spawnCustomer() {
		counter --;
		if(counter > 0) {
			return;
		}
		if(counter == 0) {
			counter = (int)(Math.random() * (3000 - 1500) + 1500);
			if(Queue.full) {
				return;
			}
			else {
				ResourceLoader.spawnAndAdd(200, 900, (int)(Math.random() * (6 - 1) + 1));
				SoundManager.bell.playSound();
			}
		}
	}
	
}
