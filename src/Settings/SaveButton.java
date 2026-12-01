package Settings;

import java.awt.image.BufferedImage;

public class SaveButton extends Button{

	public SaveButton(int x, int y, int width, int height, BufferedImage tex, BufferedImage tex_hovered) {
		super(x, y, width, height, tex, tex_hovered);
	}

	@Override
	public void click() {
		System.exit(0);
	}
	
}
