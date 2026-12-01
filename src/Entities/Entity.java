package Entities;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class Entity {

	public Entity(int width, int height, BufferedImage sprite) {
		this.width = width;
		this.height = height;
		
		for(int i = 0; i < 4; i ++) {
			for(int j = 0; j < 3; j ++) {
				switch(i) {
				case 0:
					down_tex.add(resize(sprite.getSubimage(32*j, 32*i, 32, 32), width, height));
					break;
				case 1:
					left_tex.add(resize(sprite.getSubimage(32*j, 32*i, 32, 32), width, height));
					break;
				case 2:
					right_tex.add(resize(sprite.getSubimage(32*j, 32*i, 32, 32), width, height));
					break;
				case 3:
					up_tex.add(resize(sprite.getSubimage(32*j, 32*i, 32, 32), width, height));
					break;	
				}
			}
		}
		
		last_direction = Direction.down;
		active_tex = down_tex.get(0);
	}
	
	public int width, height;
	public int x, y;
	
	ArrayList<BufferedImage> left_tex = new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> right_tex = new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> up_tex = new ArrayList<BufferedImage>();
	ArrayList<BufferedImage> down_tex = new ArrayList<BufferedImage>();
	
	public BufferedImage active_tex;
	
	private int change_rate = 12;
	private int max_counter = change_rate * 3;
	private int counter = 0;
	protected Direction last_direction = Direction.down;
	
	private int ms = 3;
	
	protected void change_tex(Direction d) {
		if(d == Direction.none) {
			if(last_direction == Direction.none) {
				return;
			}
			
			switch(last_direction) {
				case left:
					active_tex = left_tex.get(1);
					break;
				case right:
					active_tex = right_tex.get(1);
					break;
				case up:
					active_tex = up_tex.get(1);
					break;
				case down:
					active_tex = down_tex.get(1);
					break;
				default:
					break;
			}
			
			last_direction = Direction.none;
			counter = 0;
			return;
		}
		
		counter ++;
		if(counter == max_counter) {
			counter = 0;
		}
		
		int i = counter / change_rate;
		
		if(d == Direction.left) {
			active_tex = left_tex.get(i);
			last_direction = d;
		}
		else if(d == Direction.right) {
			active_tex = right_tex.get(i);
			last_direction = d;
		}
		else if(d == Direction.up) {
			active_tex = up_tex.get(i);
			last_direction = d;
		}
		else if(d == Direction.down) {
			active_tex = down_tex.get(i);
			last_direction = d;
		}
	}
	
	protected void up() {
		y -= ms;
		change_tex(Direction.up);
	}
	protected void down() {
		y += ms;
		change_tex(Direction.down);
	}
	protected void left() {
		x -= ms;
		change_tex(Direction.left);
	}
	protected void right() {
		x += ms;
		change_tex(Direction.right);
	}
	protected void stop() {
		change_tex(Direction.none);
	}
	
	public void move() {
		
	}
	
	
	private BufferedImage resize(BufferedImage img, int newW, int newH) { 
	    Image tmp = img.getScaledInstance(newW, newH, Image.SCALE_SMOOTH);
	    BufferedImage dimg = new BufferedImage(newW, newH, BufferedImage.TYPE_INT_ARGB);

	    Graphics2D g2d = dimg.createGraphics();
	    g2d.drawImage(tmp, 0, 0, null);
	    g2d.dispose();

	    return dimg;
	}
}
