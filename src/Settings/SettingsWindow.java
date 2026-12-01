package Settings;

import java.awt.Graphics;
import java.io.IOException;

import javax.imageio.ImageIO;

import Engine.Graph;
import Engine.Input;
import Engine.State;
import Engine.Engine;

public class SettingsWindow {

	//Zavrsi ovo
	public SettingsWindow(int button_width, int button_height, int save_y) {
		try {
			saveButton = new SaveButton((Graph.width - button_width)/2, save_y, button_width, button_height, ImageIO.read(this.getClass().getResource("/save_button.png")), ImageIO.read(this.getClass().getResource("/save_button_hovered.png")));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	SaveButton saveButton;
	
	public boolean save_hovered = false;
	
	/*
	BufferedImage volume_slider_bg;
	BufferedImage volume_slider;
	public int volume_slider_bg_x, volume_slider_bg_y;
	public int volume_slider_x;
	public int volume_slider_width;
	public float volume_percentage;
	*/
	
	int cd_counter = 0;
	
	public void change_state() {
		if(cd_counter > 0) {
			cd_counter --;
		}
		else {
			if(Input.ESC) {
				cd_counter = 90;
				if(Engine.state == State.ingame) {
					Engine.state = State.settings;
				}
				else {
					Engine.state = State.ingame;
				}
			}
		}
	}
	
	public void renderSettings(Graphics g) {
		saveButton.render(g);
	}
	
	public void button_click() {
		saveButton.check_click();
	}
	
	public void button_hover() {
		saveButton.check_hover();
	}
	
}
