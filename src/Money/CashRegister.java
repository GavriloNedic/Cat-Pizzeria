package Money;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class CashRegister {

	public static int wallet = 0;
	private static String wallet_string = "0 $";
	
	public static void addMoney(int money) {
		wallet += money;
		wallet_string = Integer.toString(wallet) + " $";
	}
	
	public static boolean subtractMoney(int money) {
		if(wallet < money) {
			return false;
		}
		wallet -= money;
		wallet_string = Integer.toString(wallet) + " $";
		return true;
	}
	
	public static void displayMoney(Graphics g) {
		g.setFont(new Font("Courier", Font.BOLD, 30));
		g.setColor(new Color(44, 122, 65));
		g.drawString(wallet_string, 20, 40);
	}
}
