package _09_LeagueInvader;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel  implements ActionListener, KeyListener{
//	JPanel panel= new JPanel();
    final int MENU = 0;
    final int GAME = 1;
    final int END = 2;
    int currentState = MENU;
    Font titleFont = new Font("Arial", Font.PLAIN, 48);
    Font enterFont = new Font("Arial", Font.PLAIN, 20);
    Font gaverFont = new Font("Arial", Font.PLAIN, 50);
    GameObject rocketship = new Rocketship(250,700,50,50);



    void updateMenuState() {  }
    void updateGameState() {  }
    void updateEndState()  {  }
        	Timer frameDraw = new Timer(1000/60,this);
    	
    	void startGame() {
    		frameDraw.start();
    	}
    void drawMenuState(Graphics g) {    
		g.setColor(Color.blue);
		g.fillRect(0, 0, leaguelnvader.WIDTH, leaguelnvader.HEIGHT);
    	g.setFont(titleFont);
    	g.setColor(Color.YELLOW);
    	g.drawString("LEAGUE INVADERS", 15, 70);
    	g.setFont(enterFont);
    	g.drawString("Press ENTER to start", 150, 335);
    	g.drawString("Press SPACE for instructions", 120, 450);
    }
    void drawGameState(Graphics g) {
    	g.setColor(Color.gray);
    	g.fillRect(0,0, leaguelnvader.WIDTH, leaguelnvader.HEIGHT);
    	rocketship.draw(g);
    	System.out.println("i'm here");

    }
    void drawEndState(Graphics g)  { 
    	g.setFont(gaverFont);
    	g.setColor(Color.RED);
    	g.drawString("Your ship explited", 10, 300);
    }
    
	@Override
	public void paintComponent(Graphics g){
		if(currentState == MENU){
		    drawMenuState(g);
		}else if(currentState == GAME){
			System.out.println("running");
		    drawGameState(g);
		}else if(currentState == END){
		    drawEndState(g);
		}

	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(currentState == MENU){
		    updateMenuState();
		}else if(currentState == GAME){
		    updateGameState();
		}else if(currentState == END){
		    updateEndState();
		}
		repaint();
	}
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void keyPressed(KeyEvent e ) {
		// TODO Auto-generated method stub
		if (e.getKeyCode()==KeyEvent.VK_ENTER) {
			System.out.println(currentState);
		    if (currentState == END) {
		        currentState = MENU;
		        System.out.println("Why are y");
		    } else {
		        currentState++;
		    }
		}
		if (e.getKeyCode()==KeyEvent.VK_UP) {
		    System.out.println("UP");
		    rocketship.e.up();
		}
		if (e.getKeyCode()==KeyEvent.VK_DOWN) {
		    System.out.println("DOWN");
		}
		if (e.getKeyCode()==KeyEvent.VK_RIGHT) {
		    System.out.println("RIGHT");
		    
		}
		if (e.getKeyCode()==KeyEvent.VK_LEFT) {
		    System.out.println("LEFT");
		}
	}
	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
