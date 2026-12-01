package Menu;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import Engine.Engine;
import Engine.Graph;
import Engine.Input;
import Engine.ResourceLoader;
import Engine.State;

public class Button {

	public Button(BufferedImage tex, BufferedImage tex_hovered, int width, int height, int x, int y, ButtonType type) {
		this.tex_normal = ResourceLoader.resize(tex, width, height);
		this.tex_hovered = ResourceLoader.resize(tex_hovered, width, height);
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.active_tex = tex_normal;
		this.type = type;
	}
	
	public Button(BufferedImage tex, BufferedImage tex_hovered, int width, int height, int y, ButtonType type) {
		this(tex, tex_hovered, width, height, (Graph.width - width)/2, y, type);
	}
	
	private BufferedImage tex_normal, tex_hovered;
	private BufferedImage active_tex;
	private int x, y;
	private int width, height;
	private ButtonType type;
	
	public void check_hover() {
		if(Input.mouse_x > x && Input.mouse_x < x + width && Input.mouse_y > y && Input.mouse_y < y + height) {
			active_tex = tex_hovered;
			if(Input.LEFT) {
				click();
			}
		}
		else {
			active_tex = tex_normal;
		}
	}
	
	private void click() {
		if(type == ButtonType.play) {
			Engine.state = State.ingame;
		}
	}
	
	public void render(Graphics g) {
		g.drawImage(active_tex, x, y, null);
	}
	
}
