/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package customcontrols;

// Import the required packages
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/**
 *
 * @author Obaidullah
 */
// Let's extends CustomRadioButton class from the JRadioButton class
public class CustomRadioButton extends JRadioButton {
    
    // Create and initalize essential variables for customizable properties.
    private Color backgroundColor = new Color (200, 230, 250);
    private Color hoverBackgroundColor = new Color (180, 210, 240);
    private Color selectedBackgroundColor = new Color(150, 200, 255);
    private Color textColor = Color.BLACK;
    
    int borderRadius = 10; // Initial radius of a button
    private Color radioOutlineColor = new Color(102, 153, 255);
    private Color borderColor = new Color(102, 153, 255);
    private int borderThickness = 1;
    
    private Color radioFillColor = new Color (70, 100, 250);
    private int radioSize = 22; // Outer circle diameter
    private int innerCircleSize = 11; // Inner circle diameter
    
    // Internal state of a button
    private boolean hovered = false;
    
    // Default Construction: creates a button with the default text "Option"
    public CustomRadioButton() {
        this("Option");
    }
    
    // Overloaded Constructor: creates a button with custom text passed as argument
    public CustomRadioButton(String text)
    {
        // Calls the constructor of the parent class "JRadioButton"
        super(text);
        
        // Let's add some properties to radio button
        this.setFocusPainted(false);
        this.setOpaque(false);
        this.setFont(new Font("Segeo UI", Font.BOLD, 14));
        this.setForeground(textColor);
        
        // Add mouse events for button mouse detection
        addMouseListener(new MouseAdapter() {
            
            // Now, we want to override methods one by one
            
            @Override
            public void mouseEntered(MouseEvent e)
            {
                hovered = true;
                repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e)
            {
                hovered = false;
                repaint();
            }
        });
    }
    
    // Custom painting of the radio button component
    @Override
    protected void paintComponent(Graphics g)
    {
        // Create a instance of Graphics2D
        Graphics2D g2 = (Graphics2D) g.create();
        // Enable anti-aliasing for smoother graphics and rounded shapes
        // This improves the visual quality by reducing bad edges from the created object
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        
        int w = getWidth(); // Component width
        int h = getHeight(); // Component Height
        
        // Background
        // Decide background color based on state: hover, selected, normal
        Color bg;
        if(hovered)
        {
            bg = hoverBackgroundColor;
        }
        else if(isSelected())
        {
            bg = selectedBackgroundColor;
        }
        else
        {
            bg = backgroundColor;
        }
        
        // Draw the rounded background
        g2.setColor(bg);
        g2.fillRoundRect(0, 0, w - 1, h - 1, borderRadius, borderRadius);
        
        
        // Draw border around the background
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(borderThickness));
        g2.drawRoundRect(0, 0, w - 1, h - 1, borderRadius, borderRadius);
        
        // Radio circle
        int circleX = 10; // Left padding
        int circleY = (h - radioSize) / 2; // Verticle center
        
        // Outer cirlce (radio button base - white fill)
        g2.setColor(Color.WHITE);
        g2.fillOval(circleX, circleY, radioSize, radioSize);
        
        // Circle border out line of radio button
        g2.setColor(radioOutlineColor);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawOval(circleX, circleY, radioSize, radioSize);
        
        // Inner circle (dot shown when selected
        if(isSelected())
        {
            g2.setColor(radioFillColor);
            
            // Find the center of the outer circle
            int centerX = circleX + radioSize / 2;
            int centerY = circleY + radioSize / 2;
            
            // Place inner dot exactly in the middle
            int innerX = centerX - innerCircleSize / 2;
            int innerY = centerY - innerCircleSize / 2;
            
            g2.fillOval(innerX, innerY, innerCircleSize, innerCircleSize);
        }
        
        // Text Label
        g2.setFont(getFont());
        g2.setColor(textColor);
        
        
        FontMetrics fm = g2.getFontMetrics();
        int textX = circleX + radioSize + 10; // Text starts after the circle
        int textY = (h - fm.getHeight()) / 2 + fm.getAscent(); // Vertical centering of text
        
        // Draw the label (button text)
        g2.drawString(getText(), textX, textY);
        
        // Clean up graphics object to realse the resource
        g2.dispose();
    }
    
    // Override the getPreferredSize() method to provide default size for the component
    
    @Override
    public Dimension getPreferredSize()
    {
        return new Dimension(140, 40);
    }
    
    // Bean properties (UI Customization using getters and setters methods
    // This means you can customize properties using netbeans or other IDE
    
    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
        repaint();
    }

    public Color getHoverBackgroundColor() {
        return hoverBackgroundColor;
    }

    public void setHoverBackgroundColor(Color hoverBackgroundColor) {
        this.hoverBackgroundColor = hoverBackgroundColor;
        repaint();
    }

    public Color getSelectedBackgroundColor() {
        return selectedBackgroundColor;
    }

    public void setSelectedBackgroundColor(Color selectedBackgroundColor) {
        this.selectedBackgroundColor = selectedBackgroundColor;
        repaint();
    }

    public Color getTextColor() {
        return textColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
        setForeground(textColor);
        repaint();
    }

    public int getBorderRadius() {
        return borderRadius;
    }

    public void setBorderRadius(int borderRadius) {
        this.borderRadius = borderRadius;
        repaint();
    }

    public Color getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor;
        repaint();
    }

    public int getBorderThickness() {
        return borderThickness;
    }

    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint();
    }

    public Color getRadioOutlineColor() {
        return radioOutlineColor;
    }

    public void setRadioOutlineColor(Color radioOutlineColor) {
        this.radioOutlineColor = radioOutlineColor;
        repaint();
    }

    public Color getRadioFillColor() {
        return radioFillColor;
    }

    public void setRadioFillColor(Color radioFillColor) {
        this.radioFillColor = radioFillColor;
        repaint();
    }

    public int getRadioSize() {
        return radioSize;
    }

    public void setRadioSize(int radioSize) {
        this.radioSize = radioSize;
        repaint();
    }

    public int getInnerCircleSize() {
        return innerCircleSize;
    }

    public void setInnerCircleSize(int innerCircleSize) {
        this.innerCircleSize = innerCircleSize;
        repaint();
    }
}
