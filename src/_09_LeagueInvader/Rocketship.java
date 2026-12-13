package _09_LeagueInvader;

import java.awt.Color;
import java.awt.Graphics;

public class Rocketship extends GameObject  { 
	public Rocketship(int x, int y, int width, int height) {
		super(x, y, width, height);
		// TODO Auto-generated constructor stub
		Speed=10;
	}
	
	void drawRocket(Graphics g) {
		g.setColor(Color.BLUE);
	    g.fillRect(x, y, width, height);
	}
	
	@Override
	void draw(Graphics g) {
		drawRocket(g);
	}
	
	public void up() {
	    x+=Speed;
	    System.out.println("Why cant i pull");
	}
	public void down() {
	    x+=Speed;
	}
	public void left() {
	    x+=Speed;
	} 
	public void right() {
	    x+=Speed;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
