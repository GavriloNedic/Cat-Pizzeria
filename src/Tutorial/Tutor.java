package Tutorial;

import java.awt.image.BufferedImage;

import Entities.NPC;

public class Tutor extends NPC{

	public Tutor(int width, int height, BufferedImage sprite) {
		super(width, height, sprite);
	}
	
	public void spawn_tutor(int x, int y) {
		this.x = x;
		this.y = y;
	}
}
