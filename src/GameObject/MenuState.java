/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GameObject;

import Control.RectangleButton;
import UserInterface.GameFrame;
import UserInterface.GamePanel;
import Control.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

/**
 *
 * @author ADMIN
 */
public class MenuState extends State {
    
    public final int NUMBER_OF_BUTTON = 3;
    private BufferedImage bufferedImage;
    Graphics graphicsPaint;

    private Button[] buttons;
    private int buttonSelected = 0;
    private boolean canContinueGame = false;
    
    // Animation variables
    private float titleGlow = 0;
    private boolean glowIncreasing = true;
    private int animationTick = 0;
    
    // Screen dimensions (for resizing)
    private int screenWidth;
    private int screenHeight;
        
    public MenuState(GamePanel gamePanel) {
        super(gamePanel);
        screenWidth = GameFrame.SCREEN_WIDTH;
        screenHeight = GameFrame.SCREEN_HEIGHT;
        bufferedImage = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        
        buttons = new Button[NUMBER_OF_BUTTON];
        initButtons();
    }
    
    private void initButtons() {
        // Center the buttons on screen
        int buttonWidth = 200;
        int buttonHeight = 50;
        int buttonX = (screenWidth - buttonWidth) / 2;
        int startY = screenHeight / 2;
        int buttonGap = 70;
        
        // START GAME button
        buttons[0] = new RectangleButton("START GAME", buttonX, startY, buttonWidth, buttonHeight, 45, 32, new Color(30, 60, 120));
        buttons[0].setHoverBgColor(new Color(50, 100, 180));
        buttons[0].setPressedBgColor(new Color(70, 130, 220));

        // HOW TO PLAY button
        buttons[1] = new RectangleButton("HOW TO PLAY", buttonX, startY + buttonGap, buttonWidth, buttonHeight, 40, 32, new Color(30, 60, 120));
        buttons[1].setHoverBgColor(new Color(50, 100, 180));
        buttons[1].setPressedBgColor(new Color(70, 130, 220));

        // EXIT button
        buttons[2] = new RectangleButton("EXIT", buttonX, startY + buttonGap * 2, buttonWidth, buttonHeight, 75, 32, new Color(120, 30, 30));
        buttons[2].setHoverBgColor(new Color(180, 50, 50));
        buttons[2].setPressedBgColor(new Color(220, 70, 70));
    }
    
    @Override
    public void onResize(int width, int height) {
        screenWidth = width;
        screenHeight = height;
        // Create new buffer with new size
        bufferedImage = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        // Recalculate button positions
        initButtons();
    }
    
    @Override
    public void Update() {
        // Update button states
        for(int i = 0; i < NUMBER_OF_BUTTON; i++) {
            if(i == buttonSelected) {
                buttons[i].setState(Button.HOVER);
            } else {
                buttons[i].setState(Button.NONE);
            }
        }
        
        // Update title glow animation
        animationTick++;
        if (glowIncreasing) {
            titleGlow += 0.03f;
            if (titleGlow >= 1.0f) {
                titleGlow = 1.0f;
                glowIncreasing = false;
            }
        } else {
            titleGlow -= 0.03f;
            if (titleGlow <= 0.0f) {
                titleGlow = 0.0f;
                glowIncreasing = true;
            }
        }
    }

    @Override
    public void Render() {
        if(bufferedImage == null || bufferedImage.getWidth() != screenWidth || bufferedImage.getHeight() != screenHeight) {
            bufferedImage = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        }
        Graphics2D g2d = (Graphics2D) bufferedImage.getGraphics();
        if(g2d == null) {
            return;
        }
        
        // Enable anti-aliasing for smoother text
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        // Draw gradient background
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(10, 20, 40),
            0, screenHeight, new Color(30, 50, 80)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, screenWidth, screenHeight);
        
        // Draw decorative stars/particles in background
        drawStars(g2d);
        
        // Draw game title with glow effect
        drawTitle(g2d);
        
        // Draw subtitle

        // Draw buttons
        for (Button bt : buttons) {
            bt.draw(g2d);
        }
        
        // Draw instructions at bottom
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.setColor(new Color(100, 130, 170));
        String instructions = "Use UP/DOWN arrows to navigate, ENTER to select";
        FontMetrics fmInstr = g2d.getFontMetrics();
        int instrX = (screenWidth - fmInstr.stringWidth(instructions)) / 2;
        g2d.drawString(instructions, instrX, screenHeight - 50);
        
        // Draw copyright/version
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.setColor(new Color(80, 100, 130));
        String version = "v1.0 - OOP Project";
        g2d.drawString(version, 20, screenHeight - 20);
    }
    
    private void drawStars(Graphics2D g2d) {
        // Draw some decorative dots/stars
        g2d.setColor(new Color(100, 150, 200, 100));
        for (int i = 0; i < 50; i++) {
            int x = (int)(Math.sin(i * 0.5 + animationTick * 0.01) * 100 + (i * 20) % screenWidth);
            int y = (int)(Math.cos(i * 0.3 + animationTick * 0.005) * 50 + (i * 15) % screenHeight);
            int size = (i % 3) + 1;
            g2d.fillOval(x, y, size, size);
        }
    }
    
    private void drawTitle(Graphics2D g2d) {
        String title = "MEGA MAN";
        Font titleFont = new Font("Impact", Font.BOLD, 72);
        g2d.setFont(titleFont);
        FontMetrics fm = g2d.getFontMetrics();
        int titleX = (screenWidth - fm.stringWidth(title)) / 2;
        int titleY = screenHeight / 5 + 30;
        
        // Draw glow effect behind title
        int glowAlpha = (int)(100 * titleGlow);
        g2d.setColor(new Color(0, 150, 255, glowAlpha));
        for (int i = 5; i > 0; i--) {
            g2d.drawString(title, titleX - i, titleY);
            g2d.drawString(title, titleX + i, titleY);
            g2d.drawString(title, titleX, titleY - i);
            g2d.drawString(title, titleX, titleY + i);
        }
        
        // Draw title shadow
        g2d.setColor(new Color(0, 30, 60));
        g2d.drawString(title, titleX + 4, titleY + 4);
        
        // Draw main title with gradient
        GradientPaint titleGradient = new GradientPaint(
            titleX, titleY - 50, new Color(100, 200, 255),
            titleX, titleY + 20, new Color(0, 100, 200)
        );
        g2d.setPaint(titleGradient);
        g2d.drawString(title, titleX, titleY);
        
        // Draw title outline
        g2d.setColor(Color.WHITE);
        g2d.setFont(titleFont);
    }

    @Override
    public BufferedImage getBufferedImage() {
        return bufferedImage;
    }

    @Override
    public void setPressedButton(int code) {
        switch(code) {
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                buttonSelected++;
                if(buttonSelected >= NUMBER_OF_BUTTON) {
                    buttonSelected = 0;
                }
                break;
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                buttonSelected--;
                if(buttonSelected < 0) {
                    buttonSelected = NUMBER_OF_BUTTON - 1;
                }
                break;
            case KeyEvent.VK_ENTER:
            case KeyEvent.VK_SPACE:
                actionMenu();
                break;
        }
    }

    @Override
    public void setReleasedButton(int code) {}
    
    private void actionMenu() {
        switch(buttonSelected) {
            case 0: // START GAME
                gamePanel.setState(new GameWorld(gamePanel));
                break;
            case 1: // HOW TO PLAY
                gamePanel.setState(new HowToPlayState(gamePanel));
                break;
            case 2: // EXIT
                System.exit(0);
                break;
        }
    }
}
