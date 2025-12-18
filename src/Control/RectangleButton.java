/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 *
 * @author ADMIN
 */
public class RectangleButton extends Button {
	
	public RectangleButton(String text, int posX, int posY, int width, int height, int paddingTextX, int paddingTextY,
			Color bgColor) {
		super(text, posX, posY, width, height, paddingTextX, paddingTextY, bgColor);
	}

	@Override
	public boolean isInButton(int x, int y) {
		return (enabled && x >= posX && x <= posX + width && y >= posY && y <= posY + height);
	}
	
	@Override
	public void draw(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		Color currentBgColor;
		if(enabled) {
			switch (state) {
				case PRESSED: currentBgColor = pressedBgColor; break;
				case HOVER: currentBgColor = hoverBgColor; break;
				default: currentBgColor = bgColor; break;
			}
		} else {
			currentBgColor = Color.GRAY;
		}
		
		// Draw button shadow
		g2d.setColor(new Color(0, 0, 0, 80));
		g2d.fillRoundRect(posX + 3, posY + 3, width, height, 10, 10);
		
		// Draw button background with gradient
		GradientPaint gradient = new GradientPaint(
			posX, posY, currentBgColor.brighter(),
			posX, posY + height, currentBgColor.darker()
		);
		g2d.setPaint(gradient);
		g2d.fillRoundRect(posX, posY, width, height, 10, 10);
		
		// Draw border
		if (state == HOVER) {
			g2d.setColor(new Color(255, 255, 255, 200));
			g2d.drawRoundRect(posX, posY, width, height, 10, 10);
			g2d.drawRoundRect(posX + 1, posY + 1, width - 2, height - 2, 8, 8);
			
			// Draw selection indicator arrow
			g2d.setColor(new Color(255, 220, 100));
			int arrowX = posX - 25;
			int arrowY = posY + height / 2;
			int[] xPoints = {arrowX, arrowX + 15, arrowX};
			int[] yPoints = {arrowY - 8, arrowY, arrowY + 8};
			g2d.fillPolygon(xPoints, yPoints, 3);
		} else {
			g2d.setColor(new Color(100, 150, 200, 150));
			g2d.drawRoundRect(posX, posY, width, height, 10, 10);
		}
		
		// Draw text with shadow
		g2d.setFont(new Font("Arial", Font.BOLD, 18));
		FontMetrics fm = g2d.getFontMetrics();
		int textX = posX + (width - fm.stringWidth(text)) / 2;
		int textY = posY + (height + fm.getAscent() - fm.getDescent()) / 2;
		
		// Text shadow
		g2d.setColor(new Color(0, 0, 0, 150));
		g2d.drawString(text, textX + 2, textY + 2);
		
		// Main text
		g2d.setColor(Color.WHITE);
		g2d.drawString(text, textX, textY);
	}
}

