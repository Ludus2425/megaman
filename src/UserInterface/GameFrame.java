
package UserInterface;
import GameEffect.CacheDataLoader;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.border.Border;
/**
 *
 * @author ADMIN
 */
public class GameFrame extends JFrame{
    public static int SCREEN_WIDTH = 1000;
    public static int SCREEN_HEIGHT = 600;

    GamePanel gamePanel;

    public GameFrame() {
        Toolkit toolkit = this.getToolkit();
        Dimension dimension = toolkit.getScreenSize();
        
        // Set initial size and position
        this.setBounds((dimension.width - SCREEN_WIDTH)/2, (dimension.height - SCREEN_HEIGHT)/2, SCREEN_WIDTH, SCREEN_HEIGHT);
        
        // Make the window resizable
        this.setResizable(true);
        
        // Set minimum size to prevent too small window
        this.setMinimumSize(new Dimension(800, 500));

        try {
            CacheDataLoader.getInstance().LoadData();
        } catch (IOException ex) {
           ex.printStackTrace();
        }
        
        gamePanel = new GamePanel();
        
        // Create a custom border for the game panel
        Border outerBorder = BorderFactory.createLineBorder(new Color(0, 150, 255), 3); // Blue outer border
        Border innerBorder = BorderFactory.createLineBorder(new Color(50, 50, 50), 2);  // Dark inner border
        Border compoundBorder = BorderFactory.createCompoundBorder(outerBorder, innerBorder);
        gamePanel.setBorder(compoundBorder);
        
        add(gamePanel);
        this.addKeyListener(gamePanel);
        
        // Add resize listener to update screen dimensions
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                SCREEN_WIDTH = getContentPane().getWidth();
                SCREEN_HEIGHT = getContentPane().getHeight();
                gamePanel.onResize(SCREEN_WIDTH, SCREEN_HEIGHT);
            }
        });

    }

    public void startGame(){
        gamePanel.startGame();
    }

    public static void main(String[] args) {
        // hien thi giao dien 
        GameFrame gameFrame = new GameFrame();
        gameFrame.setTitle("MEGAMAN");
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setVisible(true);
        gameFrame.startGame();
        
    }

}
