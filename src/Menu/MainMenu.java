package Menu;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import Engine.Graph;
import Engine.ResourceLoader;

public class MainMenu {

	public MainMenu(BufferedImage bg, BufferedImage title, int title_width, int title_heigh, ArrayList<Button> buttons) {
		this.background = ResourceLoader.resize(bg, Graph.width, Graph.height);
		this.game_title = ResourceLoader.resize(title, title_width, title_heigh);
		this.title_x = (Graph.width - title_width)/2;
		this.title_y = 100;
		x1 = 0;
		x2 = Graph.width;
		x3 = Graph.width*2;
		this.buttons = buttons;
	}
	
	private BufferedImage background;
	private BufferedImage game_title;
	private int title_x;
	private int title_y;
	
	private int x1, x2, x3;
	
	private ArrayList<Button> buttons;
	
	public void update() {
		move_bg();
		for(Button b : buttons) {
			b.check_hover();
		}
	}
	
	private void move_bg() {
		x1 --;
		x2 --;
		x3 --;
		if(x1 == -Graph.width - 1) {
			x1 = Graph.width * 2;
		}
		else if(x2 == -Graph.width - 1) {
			x2 = Graph.width * 2;
		}
		else if(x3 == -Graph.width - 1) {
			x3 = Graph.width * 2;
		}
	}
	
	public void render_menu(Graphics g) {
		g.drawImage(background, x1, 0, null);
		g.drawImage(background, x2, 0, null);
		g.drawImage(background, x3, 0, null);
		g.drawImage(game_title, title_x, title_y, null);
		for(Button b : buttons) {
			b.render(g);
		}
	}
}
