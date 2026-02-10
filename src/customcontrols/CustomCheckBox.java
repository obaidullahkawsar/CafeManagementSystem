/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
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
import java.awt.geom.RoundRectangle2D;

// Extends ModernCheckBox class from JCheckBox class using the "extends" keyword
public class CustomCheckBox extends JCheckBox {
    // Define variables to identify checkbox state
    private boolean selected = false; // is checkbox selected?
    private boolean hovered = false;  // is mouse hovering?
    private String text = "";         // label text for checkbox
    
    // Define customizable colors variables
    private Color borderColor = new Color(0,166,251);  
    private Color hoverColor = new Color(220, 230, 255);  
    private Color selectedColor = new Color(0,166,251);   
    private Color backgroundColor = Color.WHITE;         
    private Color checkColor = Color.WHITE;               
    private Color textColor = Color.BLACK; 
    private Color disabledColor = new Color(200, 200, 200);     
    private Color disabledTextColor = new Color(150, 150, 150);  
    
    // Define customizable sizes for checkbox
    private int boxSize = 20;        // size of checkbox square
    private int borderRadius = 4;    // rounded corner radius
    private int borderWidth = 1;     // border thickness
    private int textGap = 8;         // gap between box and text
    
    // Default constructor: creates a checkbox label with the default text "Option"
    public CustomCheckBox() {
        this("Option");
    }
    
    // Overloaded constructor: creates a checkbox label with custom text passed as argument
    public CustomCheckBox(String text) {
        this.text = text;
        setPreferredSize(new Dimension(calculateWidth(), boxSize + 10)); // set size
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));       // hand cursor
        setFont(new Font("Segoe UI", Font.PLAIN, 13));                   // font style
        // Add mouse events for click and hover
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (isEnabled()) {
                    setSelected(!isSelected()); // toggle selection on click
                }
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                if (isEnabled()) {
                    hovered = true;  // mark hovered
                    repaint();       // redraw
                }
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;     // remove hover
                repaint();
            }
        });
    }
    
    // Left's define a method to calculate width based on text length
    private int calculateWidth() {
        if (text.isEmpty()) {
            return boxSize + 10; // just box
        }
        FontMetrics fm = getFontMetrics(getFont());
        return boxSize + textGap + fm.stringWidth(text) + 15;
    }
    
    // Painting the component (box, checkmark, text)
    @Override
    protected void paintComponent(Graphics g) {
        // Create an instance of Graphics2D.
        Graphics2D g2d = (Graphics2D) g.create();
        // Enable anti-aliasing for smoother graphics and rounded shapes
        // This improves the visual quality by reducing bad edges from the created object
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Position of box
        int x = 5;
        int y = (getHeight() - boxSize) / 2;
        
        // Choose background color
        if (!isEnabled()) {
            g2d.setColor(disabledColor);
        } else if (hovered && !selected) {
            g2d.setColor(hoverColor);
        } else if (selected) {
            g2d.setColor(selectedColor);
        } else {
            g2d.setColor(backgroundColor);
        }
        
        // Draw checkbox background (rounded square)
        g2d.fill(new RoundRectangle2D.Float(x, y, boxSize, boxSize, borderRadius, borderRadius));
        // Draw border
        if (isEnabled()) {
            g2d.setColor(borderColor);
        } else {
            g2d.setColor(disabledColor);
        }
        g2d.setStroke(new BasicStroke(borderWidth));
        g2d.draw(new RoundRectangle2D.Float(x, y, boxSize, boxSize, borderRadius, borderRadius));
        
        // Draw checkmark if selected
        if (selected) {
            drawCheckMark(g2d, x, y);
        }
        
        // Draw text next to checkbox
        if (text != null && !text.isEmpty()) {
            if (isEnabled()) {
                g2d.setColor(textColor);
            } else {
                g2d.setColor(disabledTextColor);
            }
            g2d.setFont(getFont());
            FontMetrics fm = g2d.getFontMetrics();
            int textY = y + (boxSize - fm.getHeight()) / 2 + fm.getAscent();
            g2d.drawString(text, x + boxSize + textGap, textY);
        }
        
        // Clean up the resource
        g2d.dispose(); 
    }
    
    // Draw checkmark inside the box
    private void drawCheckMark(Graphics2D g2d, int x, int y) {
        if (!isEnabled()) {
            g2d.setColor(disabledColor);
        } else {
            g2d.setColor(checkColor);
        }
        g2d.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        // Create "tick" points
        int padding = 4;
        int[] xPoints = {
            x + padding, 
            x + boxSize / 2 - 1, 
            x + boxSize - padding
        };
        int[] yPoints = {
            y + boxSize / 2, 
            y + boxSize - padding - 1, 
            y + padding + 1
        };
        
        g2d.drawPolyline(xPoints, yPoints, 3);
    }
    
    // Change cursor when enabled/disabled
    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (enabled) {
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        } else {
            setCursor(Cursor.getDefaultCursor());
        }
        repaint();
    }
    
    // ------------------- Getters and Setters -------------------
    
    // Selection state
    public boolean isSelected() {
        return selected;
    }
    
    public void setSelected(boolean selected) {
        boolean oldValue = this.selected;
        this.selected = selected;
        repaint();
        
        // Notify listeners about change
        firePropertyChange("selected", oldValue, selected);
    }
    
    // Text label
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        this.text = text;
        setPreferredSize(new Dimension(calculateWidth(), boxSize + 10));
        revalidate();
        repaint();
    }
    
    // ---- Color setters/getters ----
    public Color getBorderColor() { return borderColor; }
    public void setBorderColor(Color borderColor) { this.borderColor = borderColor; repaint(); }
    
    public Color getHoverColor() { return hoverColor; }
    public void setHoverColor(Color hoverColor) { this.hoverColor = hoverColor; repaint(); }
    
    public Color getSelectedColor() { return selectedColor; }
    public void setSelectedColor(Color selectedColor) { this.selectedColor = selectedColor; repaint(); }
    
    public Color getBackgroundColor() { return backgroundColor; }
    public void setBackgroundColor(Color backgroundColor) { this.backgroundColor = backgroundColor; repaint(); }
    
    public Color getCheckColor() { return checkColor; }
    public void setCheckColor(Color checkColor) { this.checkColor = checkColor; repaint(); }
    
    public Color getTextColor() { return textColor; }
    public void setTextColor(Color textColor) { this.textColor = textColor; repaint(); }
    
    public Color getDisabledColor() { return disabledColor; }
    public void setDisabledColor(Color disabledColor) { this.disabledColor = disabledColor; repaint(); }
    
    public Color getDisabledTextColor() { return disabledTextColor; }
    public void setDisabledTextColor(Color disabledTextColor) { this.disabledTextColor = disabledTextColor; repaint(); }
    
    // ---- Size setters/getters ----
    public int getBoxSize() { return boxSize; }
    public void setBoxSize(int boxSize) {
        this.boxSize = boxSize;
        setPreferredSize(new Dimension(calculateWidth(), boxSize + 10));
        revalidate();
        repaint();
    }
    
    public int getBorderRadius() { return borderRadius; }
    public void setBorderRadius(int borderRadius) { this.borderRadius = borderRadius; repaint(); }
    
    public int getBorderWidth() { return borderWidth; }
    public void setBorderWidth(int borderWidth) { this.borderWidth = borderWidth; repaint(); }
    
    public int getTextGap() { return textGap; }
    public void setTextGap(int textGap) {
        this.textGap = textGap;
        setPreferredSize(new Dimension(calculateWidth(), boxSize + 10));
        revalidate();
        repaint();
    }
}
