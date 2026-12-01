package Tutorial;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import Engine.Graph;

public class TextBlock {

	public TextBlock(int width, int height, Color color, Color edgeColor) {
		this.width = width;
		this.height = height;
		this.cover_width = width;
		this.bg = color;
		this.edge = edgeColor;
		this.bg_x = (Graph.width - width)/2;
		this.bg_y = Graph.height - height - 20;
	}
	
	public void setText(String text) {
		this.text = text;
		this.text_y = bg_y + height/2;
		this.text_x = bg_x + (width - Graph.g.getFontMetrics(font).stringWidth(text))/2;
		cover_width = width - 10;
		cover_x = bg_x + 5;
	}
	
	public void update_textbox() {
		if(cover_width > 0) {
			cover_width -= 5;
			cover_x += 5;
		}
	}
	
	public void render(Graphics g) {
		g.setColor(edge);
		g.fillRect(bg_x, bg_y, width, height);
		g.setColor(bg);
		g.fillRect(bg_x + 5, bg_y + 5, width - 10, height - 10);
		if(text != null) {
			g.setColor(Color.BLACK);
			g.setFont(font);
			g.drawString(text, text_x, text_y);
		}
		g.setColor(bg);
		g.fillRect(cover_x, bg_y + 5, cover_width, height - 10);
	}
	
	int text_x, text_y;
	String text;
	
	int bg_x, bg_y;
	int width, height;
	int cover_width;
	int cover_x;
	Color bg, edge;
	
	Font font = new Font("Courier", Font.ITALIC, 17);
}
