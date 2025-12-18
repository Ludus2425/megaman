/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GameObject;

import UserInterface.GameFrame;
import UserInterface.GamePanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

/**
 * How To Play screen showing game controls and instructions
 * @author ADMIN
 */
public class HowToPlayState extends State {
    
    private BufferedImage bufferedImage;
    
    // Control instructions
    private String[][] controls = {
        {"←  →  or  A  D", "Move left/right"},
        {"↑  or  W", "Jump"},
        {"↓  or  S", "Duck/Crouch"},
        {"J  or  SPACE", "Shoot"},
        {"K", "Special Attack"},
        {"ESC", "Pause Game"}
    };
    
    // Tips for the game
    private String[] tips = {
        "• Defeat all enemies to progress through the level",
        "• Watch out for enemy projectiles and avoid taking damage",
        "• Collect power-ups to restore health",
        "• Face the Final Boss at the end of the stage"
    };
    
    public HowToPlayState(GamePanel gamePanel) {
        super(gamePanel);
        bufferedImage = new BufferedImage(GameFrame.SCREEN_WIDTH, GameFrame.SCREEN_HEIGHT, BufferedImage.TYPE_INT_ARGB);
    }
    
    @Override
    public void Update() {
        // No animation updates needed for this screen
    }

    @Override
    public void Render() {
        if(bufferedImage == null) {
            bufferedImage = new BufferedImage(GameFrame.SCREEN_WIDTH, GameFrame.SCREEN_HEIGHT, BufferedImage.TYPE_INT_ARGB);
            return;
        }
        Graphics2D g2d = (Graphics2D) bufferedImage.getGraphics();
        if(g2d == null) {
            return;
        }
        
        // Enable anti-aliasing
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        // Draw gradient background (same as menu for consistency)
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(10, 20, 40),
            0, GameFrame.SCREEN_HEIGHT, new Color(30, 50, 80)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight());
        
        // Draw title
        drawTitle(g2d);
        
        // Draw controls section
        drawControlsSection(g2d);
        
        // Draw tips section
        drawTipsSection(g2d);
        
        // Draw back instruction
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(new Color(255, 200, 100));
        String backText = "Press ENTER or ESC to return to menu";
        FontMetrics fm = g2d.getFontMetrics();
        int textX = (GameFrame.SCREEN_WIDTH - fm.stringWidth(backText)) / 2;
        g2d.drawString(backText, textX, GameFrame.SCREEN_HEIGHT - 40);
    }
    
    private void drawTitle(Graphics2D g2d) {
        String title = "HOW TO PLAY";
        Font titleFont = new Font("Impact", Font.BOLD, 48);
        g2d.setFont(titleFont);
        FontMetrics fm = g2d.getFontMetrics();
        int titleX = (GameFrame.SCREEN_WIDTH - fm.stringWidth(title)) / 2;
        int titleY = 70;
        
        // Draw shadow
        g2d.setColor(new Color(0, 30, 60));
        g2d.drawString(title, titleX + 3, titleY + 3);
        
        // Draw title with gradient
        GradientPaint titleGradient = new GradientPaint(
            titleX, titleY - 30, new Color(100, 200, 255),
            titleX, titleY + 10, new Color(0, 100, 200)
        );
        g2d.setPaint(titleGradient);
        g2d.drawString(title, titleX, titleY);
    }
    
    private void drawControlsSection(Graphics2D g2d) {
        int startX = 150;
        int startY = 130;
        int rowHeight = 45;
        
        // Section title
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.setColor(new Color(255, 200, 100));
        g2d.drawString("CONTROLS", startX, startY);
        
        // Draw control box background
        g2d.setColor(new Color(20, 40, 70, 180));
        g2d.fillRoundRect(startX - 20, startY + 10, 700, controls.length * rowHeight + 20, 15, 15);
        g2d.setColor(new Color(60, 100, 150));
        g2d.drawRoundRect(startX - 20, startY + 10, 700, controls.length * rowHeight + 20, 15, 15);
        
        // Draw each control
        Font keyFont = new Font("Consolas", Font.BOLD, 18);
        Font descFont = new Font("Arial", Font.PLAIN, 16);
        
        for (int i = 0; i < controls.length; i++) {
            int y = startY + 45 + (i * rowHeight);
            
            // Draw key
            g2d.setFont(keyFont);
            g2d.setColor(new Color(150, 220, 255));
            g2d.drawString(controls[i][0], startX + 10, y);
            
            // Draw description
            g2d.setFont(descFont);
            g2d.setColor(new Color(200, 200, 200));
            g2d.drawString(controls[i][1], startX + 250, y);
        }
    }
    
    private void drawTipsSection(Graphics2D g2d) {
        int startX = 150;
        int startY = 420;
        int rowHeight = 30;
        
        // Section title
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        g2d.setColor(new Color(255, 200, 100));
        g2d.drawString("TIPS", startX, startY);
        
        // Draw tips box background
        g2d.setColor(new Color(20, 40, 70, 180));
        g2d.fillRoundRect(startX - 20, startY + 10, 700, tips.length * rowHeight + 20, 15, 15);
        g2d.setColor(new Color(60, 100, 150));
        g2d.drawRoundRect(startX - 20, startY + 10, 700, tips.length * rowHeight + 20, 15, 15);
        
        // Draw each tip
        Font tipFont = new Font("Arial", Font.PLAIN, 15);
        g2d.setFont(tipFont);
        g2d.setColor(new Color(180, 200, 220));
        
        for (int i = 0; i < tips.length; i++) {
            int y = startY + 40 + (i * rowHeight);
            g2d.drawString(tips[i], startX + 10, y);
        }
    }

    @Override
    public BufferedImage getBufferedImage() {
        return bufferedImage;
    }

    @Override
    public void setPressedButton(int code) {
        switch(code) {
            case KeyEvent.VK_ENTER:
            case KeyEvent.VK_ESCAPE:
            case KeyEvent.VK_SPACE:
                // Return to main menu
                gamePanel.setState(new MenuState(gamePanel));
                break;
        }
    }

    @Override
    public void setReleasedButton(int code) {
        // Not needed for this screen
    }
}
