package _09_LeagueInvader;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionListener;
import java.awt.Font;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener{
//	JPanel panel= new JPanel();
    final int MENU = 0;
    final int GAME = 1;
    final int END = 2;
    Timer frameDraw = new Timer(END, null);
    int currentState = MENU;
    Font titleFont = new Font("Arial", Font.PLAIN, 48);
    Font enterFont = new Font("Arial", Font.PLAIN, 20);
    Font gaverFont = new Font("Arial", Font.PLAIN, 50);


    void updateMenuState() {  }
    void updateGameState() {  }
    void updateEndState()  {  }
    
    void drawMenuState(Graphics g) {
    	g.setFont(titleFont);
    	g.setColor(Color.YELLOW);
    	g.drawString("LEAGUE INVADERS", 15, 70);
    	g.setFont(enterFont);
    	g.drawString("Press ENTER to start", 150, 335);
    	g.drawString("Press SPACE for instructions", 120, 450);
    }
    void drawGameState(Graphics g) {  }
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
		    drawGameState(g);
		}else if(currentState == END){
		    drawEndState(g);
		}
		g.setColor(Color.blue);
		g.fillRect(0, 0, leaguelnvader.WIDTH, leaguelnvader.HEIGHT);
		drawMenuState(g);
	}
}
