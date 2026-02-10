/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package customcontrols;

/**
 *
 * @author Obaidullah
 */
// Import required Swing and AWT packages
import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

// CustomTextBox class extends JTextField to create a modern rounded text field
public class CustomTextBox extends JTextField {

    // ---------- Properties ----------
    private int radius = 8;                            // Corner roundness
    private Color normalBorderColor = new Color(173,181,189); // Border color when not focused
    private Color focusBorderColor = new Color(30,150,252);   // Border color when focused
    private int borderThickness = 1;                   // Border line thickness
    private boolean focused = false;                   // Focus state flag

    // ---------- Default Constructor ----------
    public CustomTextBox() {
        super();
        setOpaque(false); // Make background transparent so we can draw it manually
        setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8)); // Add internal padding

        // Add focus listener to change border color when the field gains or loses focus
        this.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                focused = true;   // Set focused state to true
                repaint();        // Repaint component to update border color
            }

            @Override
            public void focusLost(FocusEvent e) {
                focused = false;  // Set focused state to false
                repaint();        // Repaint component to update border color
            }
        });
    }

    // ---------- Constructor with radius parameter ----------
    public CustomTextBox(int radius) {
        this();               // Call default constructor
        this.radius = radius; // Set custom corner radius
    }

    // ---------- Paint background with rounded corners ----------
    @Override
    protected void paintComponent(Graphics g) {
       // Create a copy of the Graphics object with advanced 2D drawing features
       Graphics2D g2 = (Graphics2D) g.create();
       // Enable anti-aliasing for smoother and less jagged edges when drawing shapes and text
       g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fill background with component's background color
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Draw the text and caret normally
        super.paintComponent(g2);
        g2.dispose();
    }

    // ---------- Paint custom border ----------
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Use focus color if focused, otherwise normal border color
        g2.setColor(focused ? focusBorderColor : normalBorderColor);
        g2.setStroke(new BasicStroke(borderThickness));

        // Draw rounded border
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
    }

    // ---------- Setter Methods ----------
    public void setRadius(int radius) { 
        this.radius = radius; 
        repaint(); 
    }

    public void setNormalBorderColor(Color color) { 
        this.normalBorderColor = color; 
        repaint(); 
    }

    public void setFocusBorderColor(Color color) { 
        this.focusBorderColor = color; 
        repaint(); 
    }

    public void setBorderThickness(int thickness) { 
        this.borderThickness = thickness; 
        repaint(); 
    }

    // ---------- Getter Methods ----------
    public int getRadius() { return this.radius; }
    public Color getNormalBorderColor() { return this.normalBorderColor; }
    public Color getFocusBorderColor() { return this.focusBorderColor; }
    public int getBorderThickness() { return this.borderThickness; }
}