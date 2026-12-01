package Settings;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Engine.Input;
import Engine.ResourceLoader;

public abstract class Button {

	public Button(int x, int y, int width, int height, BufferedImage tex, BufferedImage tex_hovered) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.tex = ResourceLoader.resize(tex, width, height);
		this.tex_hovered = ResourceLoader.resize(tex_hovered, width, height);
	}
	
	BufferedImage tex, tex_hovered;
	int x, y;
	int width, height;
	public boolean hovered = false;
	
	public void render(Graphics g) {
		if(!hovered) {
			g.drawImage(tex, x, y, null);
		}
		else {
			g.drawImage(tex_hovered, x, y, null);
		}
	}
	
	public void check_hover() {
		if(Input.mouse_x > x && Input.mouse_x < x + width && Input.mouse_y > y && Input.mouse_y < y + height) {
			hovered = true;
		}
		else {
			hovered = false;
		}
	}
	
	public void check_click() {
		if(hovered && Input.LEFT) {
			click();
		}
	}
	
	protected void click() {
		
	}
	
}
