package Engine;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


public class Input implements KeyListener, MouseListener, MouseMotionListener{
	
	public static boolean W,A,S,D,SPACE,F;
	public static boolean LEFT, RIGHT, MIDDLE;
	public static boolean ESC;
	
	public static int mouse_x, mouse_y = 0;
	private static boolean in_window;
	
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		int button = e.getButton();
		if(button == MouseEvent.BUTTON1) {
			LEFT = true;
		}
		if(button == MouseEvent.BUTTON3) {
			RIGHT = true;
		}
		if(button == MouseEvent.BUTTON2) {
			MIDDLE = true;
		}
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		int button = e.getButton();
		if(button == MouseEvent.BUTTON1) {
			LEFT = false;
		}
		if(button == MouseEvent.BUTTON3) {
			RIGHT = false;
		}
		if(button == MouseEvent.BUTTON2) {
			MIDDLE = false;
		}
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		in_window = true;
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		in_window = false;
		mouse_x = 99999;
		mouse_y = 99999;
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int key = e.getExtendedKeyCode();
		if(key == KeyEvent.VK_W) {
			W = true;
		}
		if(key == KeyEvent.VK_A) {
			A = true;
		}
		if(key == KeyEvent.VK_S) {
			S = true;
		}
		if(key == KeyEvent.VK_D) {
			D = true;
		}
		if(key == KeyEvent.VK_SPACE) {
			SPACE = true;
		}
		if(key == KeyEvent.VK_F) {
			F = true;
		}
		if(key == KeyEvent.VK_ESCAPE) {
			ESC = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		int key = e.getExtendedKeyCode();
		if(key == KeyEvent.VK_W) {
			W = false;
		}
		if(key == KeyEvent.VK_A) {
			A = false;
		}
		if(key == KeyEvent.VK_S) {
			S = false;
		}
		if(key == KeyEvent.VK_D) {
			D = false;
		}
		if(key == KeyEvent.VK_SPACE) {
			SPACE = false;
		}
		if(key == KeyEvent.VK_F) {
			F = false;
		}
		if(key == KeyEvent.VK_ESCAPE) {
			ESC = false;
		}
	}

	
	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void mouseMoved(MouseEvent e) {
		if(in_window) {
			mouse_x = e.getX();
			mouse_y = e.getY();
		}
	}

}
