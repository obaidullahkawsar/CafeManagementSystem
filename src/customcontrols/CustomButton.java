/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package customcontrols;

/**
 *
 * @author Obaidullah
 */
// Import the required packages
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// Extends customButton class from JButton class
public class CustomButton extends JButton {

    // Let's create and initialize essential variables.
    private Color defaultBg   = new Color(227,242,253);  
    private Color hoverBg     = new Color(227,242,253);  
    private Color activeBg    = new Color(30,136,229);    
    private Color borderColor = new Color(209,233,250);  
    private Color hoverBorder = new Color(144,202,249);  
    private Color defaultText = new Color(33,150,243);    
    private Color activeText = new Color(255, 255, 255);
    private int radius = 10; // default border radius

    // Default constructor: creates a button with the default text "Unique Button"
    public CustomButton() {
        // Calls JButton constructor with default label
        super("Uniqe Button"); 
        // Calls your custom initialization method
        init();             
    }

    // Overloaded constructor: creates a button with custom text passed as argument
    public CustomButton(String text) {
        super(text); // Calls JButton constructor with the provided label
        init();      // Calls your custom initialization method
    }

    // Method to add some properties to button.
    private void init() {
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setForeground(defaultText);
        setFont(getFont().deriveFont(Font.BOLD, 16f));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setMargin(new Insets(2, 5, 2, 5));

        // Add mouse events for button mouse effects
        addMouseListener(new MouseAdapter() {
            
            // Now, we want to override methods one by one
            @Override
            public void mouseEntered(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                repaint();
            }
        });
    }

    // Let's draw the graphic using the paintComponent() method
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- Background color ---
        if (getModel().isPressed()) {
            g2.setColor(activeBg);
        } else if (getModel().isRollover()) {
            g2.setColor(hoverBg);
        } else {
            g2.setColor(defaultBg);
        }
        // Draw a filled rounded rectangle as the button background
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // --- Border color ---
        if (getModel().isPressed()) {
            g2.setColor(activeBg.darker());
        } else if (getModel().isRollover()) {
            g2.setColor(hoverBorder);
        } else {
            g2.setColor(borderColor);
        }
        g2.setStroke(new BasicStroke(1f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

        // --- Text color ---
        if (getModel().isPressed()) {
            setForeground(activeText);
        } else {
            setForeground(defaultText);
        }
        // Dispse of the Graphic2D object to release system resource
        g2.dispose();

        // Draw the button text
        super.paintComponent(g);
    }

    // === Bean Properties (UI customization using getters and setters methods ===
    // This means you can customize properties using netbeans
    public Color getDefaultBg() {
        return defaultBg;
    }

    public void setDefaultBg(Color defaultBg) {
        this.defaultBg = defaultBg;
        repaint();
    }

    public Color getHoverBg() {
        return hoverBg;
    }

    public void setHoverBg(Color hoverBg) {
        this.hoverBg = hoverBg;
        repaint();
    }

    public Color getActiveBg() {
        return activeBg;
    }

    public void setActiveBg(Color activeBg) {
        this.activeBg = activeBg;
        repaint();
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }

    public Color getHoverBorder() {
        return hoverBorder;
    }

    public void setHoverBorder(Color hoverBorder) {
        this.hoverBorder = hoverBorder;
        repaint();
    }

    public Color getDefaultText() {
        return defaultText;
    }

    public void setDefaultText(Color defaultText) {
        this.defaultText = defaultText;
        setForeground(defaultText);
        repaint();
    }

    public Color getActiveText() {
        return activeText;
    }

    public void setActiveText(Color activeText) {
        this.activeText = activeText;
        repaint();
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint(); // Redraw paint again
    }
    
    @Override
    public boolean isOpaque() {
        return false; // allow rounded corners
    }
}
