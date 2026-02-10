package customcontrols;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.*;
import java.awt.*;

public class CustomComboBox<E> extends JComboBox<E> {

    // ---------- Properties ----------
    private int radius = 8;
    private Color normalBorderColor = new Color(173, 181, 189);
    private Color focusBorderColor = new Color(30, 150, 252);
    private int borderThickness = 1;
    private boolean focused = false;
    private boolean popupVisible = false;
    private Color selectedItemColor = new Color(187, 222, 251);
    private Color selectedTextColor = Color.BLACK;
    private Color dropdownItemColor = Color.WHITE;
    private Color dropdownTextColor = Color.DARK_GRAY;
    private Color displayedItemBackground = new Color(255, 255, 255);
    private Color displayedItemTextColor = new Color(52, 58, 64);
    private Color scrollbarThumbColor = new Color(173, 181, 189);
    private Color scrollbarTrackColor = new Color(230, 230, 230);
    private int scrollbarWidth = 8;

    // ---------- Constructors ----------
    public CustomComboBox() {
        super();
        init();
    }

    public CustomComboBox(E[] items) {
        super(items);
        init();
    }

    // ---------- Initialization ----------
    private void init() {
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        setFont(new Font("Playfair Display", Font.PLAIN, 16));

        // Focus listener for border color
        this.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                focused = true;
                repaint();
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                focused = false;
                repaint();
            }
        });

        // Custom renderer for dropdown and displayed item
        setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setBorder(new EmptyBorder(10, 10, 10, 10));
                if (index == -1) { // displayed selected item in the closed combo box
                    label.setBackground(displayedItemBackground);
                    label.setForeground(displayedItemTextColor);
                } else if (isSelected) { // highlighted item in dropdown
                    label.setBackground(selectedItemColor);
                    label.setForeground(selectedTextColor);
                } else {
                    label.setBackground(dropdownItemColor);
                    label.setForeground(dropdownTextColor);
                }
                return label;
            }
        });

        // Custom arrow button & popup with modern scrollbar
        setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton("<html><center>&#9650;<br>&#9660;</center></html>");

                arrow.setBorder(BorderFactory.createEmptyBorder());
                arrow.setContentAreaFilled(false);
                arrow.setFocusPainted(false);
                arrow.setFont(new Font("Arial", Font.BOLD, 10));
                arrow.setForeground(Color.DARK_GRAY);
                return arrow;
            }

            @Override
            protected ComboPopup createPopup() {
                BasicComboPopup popup = new BasicComboPopup(comboBox) {

                    @Override
                    protected JScrollPane createScroller() {
                        JScrollPane scroll = super.createScroller();
                        scroll.setBorder(BorderFactory.createEmptyBorder());
                        JScrollBar vertical = scroll.getVerticalScrollBar();
                        vertical.setUI(new BasicScrollBarUI() {
                            @Override
                            protected void configureScrollBarColors() {
                                this.thumbColor = scrollbarThumbColor;
                                this.trackColor = scrollbarTrackColor;
                            }

                            @Override
                            protected JButton createDecreaseButton(int orientation) {
                                return createZeroButton();
                            }

                            @Override
                            protected JButton createIncreaseButton(int orientation) {
                                return createZeroButton();
                            }

                            private JButton createZeroButton() {
                                JButton btn = new JButton();
                                btn.setPreferredSize(new Dimension(0, 0));
                                btn.setMinimumSize(new Dimension(0, 0));
                                btn.setMaximumSize(new Dimension(0, 0));
                                return btn;
                            }

                            @Override
                            protected Dimension getMinimumThumbSize() {
                                return new Dimension(scrollbarWidth, 30);
                            }

                            @Override
                            protected Dimension getMaximumThumbSize() {
                                return new Dimension(scrollbarWidth, 1000);
                            }

                            @Override
                            protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
                                g.setColor(trackColor);
                                g.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
                            }

                            @Override
                            protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                                g2.setColor(thumbColor);
                                g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 10, 10);
                                g2.dispose();
                            }
                        });
                        vertical.setPreferredSize(new Dimension(scrollbarWidth, 0));
                        return scroll;
                    }

                    @Override
                    public void show() {
                        super.show();

                        // Maintain a small gap between combo box and popup
                        Point comboLoc = comboBox.getLocationOnScreen();
                        Point popupLoc = getLocationOnScreen();
                        if (popupLoc.y >= comboLoc.y + comboBox.getHeight()) {
                            setLocation(popupLoc.x, popupLoc.y + 5); // gap below
                        } else {
                            setLocation(popupLoc.x, popupLoc.y - 5); // gap above
                        }

                        // Set the popup border color to focusBorderColor
                        setBorder(BorderFactory.createLineBorder(focusBorderColor, borderThickness));

                        repaint(); // ensure combo box border updates
                    }
                };
                return popup;
            }
        });
    }

    // ---------- Override setPopupVisible to track dropdown ----------
    @Override
    public void setPopupVisible(boolean v) {
        popupVisible = v;
        repaint();
        super.setPopupVisible(v);
    }

    // ---------- Paint combo box ----------
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Paint background
        g2.setColor(displayedItemBackground);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Paint the selected item text manually
        Object selected = getSelectedItem();
        if (selected != null) {
            g2.setColor(displayedItemTextColor);
            FontMetrics fm = g2.getFontMetrics(getFont());
            String text = selected.toString();
            int x = 10; // padding left
            int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            g2.setFont(getFont());
            g2.drawString(text, x, y);
        }
        g2.dispose();
    }

    // ---------- Paint border ----------
    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color borderColor = (focused || popupVisible) ? focusBorderColor : normalBorderColor;
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(borderThickness));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
        g2.dispose();
    }

    // ---------- Getters & Setters ----------
    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
        repaint();
    }

    public Color getNormalBorderColor() {
        return normalBorderColor;
    }

    public void setNormalBorderColor(Color normalBorderColor) {
        this.normalBorderColor = normalBorderColor;
        repaint();
    }

    public Color getFocusBorderColor() {
        return focusBorderColor;
    }

    public void setFocusBorderColor(Color focusBorderColor) {
        this.focusBorderColor = focusBorderColor;
        repaint();
    }

    public int getBorderThickness() {
        return borderThickness;
    }

    public void setBorderThickness(int borderThickness) {
        this.borderThickness = borderThickness;
        repaint();
    }

    public Color getSelectedItemColor() {
        return selectedItemColor;
    }

    public void setSelectedItemColor(Color selectedItemColor) {
        this.selectedItemColor = selectedItemColor;
        repaint();
    }

    public Color getSelectedTextColor() {
        return selectedTextColor;
    }

    public void setSelectedTextColor(Color selectedTextColor) {
        this.selectedTextColor = selectedTextColor;
        repaint();
    }

    public Color getDropdownItemColor() {
        return dropdownItemColor;
    }

    public void setDropdownItemColor(Color dropdownItemColor) {
        this.dropdownItemColor = dropdownItemColor;
        repaint();
    }

    public Color getDropdownTextColor() {
        return dropdownTextColor;
    }

    public void setDropdownTextColor(Color dropdownTextColor) {
        this.dropdownTextColor = dropdownTextColor;
        repaint();
    }

    public Color getDisplayedItemBackground() {
        return displayedItemBackground;
    }

    public void setDisplayedItemBackground(Color displayedItemBackground) {
        this.displayedItemBackground = displayedItemBackground;
        repaint();
    }

    public Color getDisplayedItemTextColor() {
        return displayedItemTextColor;
    }

    public void setDisplayedItemTextColor(Color displayedItemTextColor) {
        this.displayedItemTextColor = displayedItemTextColor;
        repaint();
    }

    public Color getScrollbarThumbColor() {
        return scrollbarThumbColor;
    }

    public void setScrollbarThumbColor(Color scrollbarThumbColor) {
        this.scrollbarThumbColor = scrollbarThumbColor;
        repaint();
    }

    public Color getScrollbarTrackColor() {
        return scrollbarTrackColor;
    }

    public void setScrollbarTrackColor(Color scrollbarTrackColor) {
        this.scrollbarTrackColor = scrollbarTrackColor;
        repaint();
    }

    public int getScrollbarWidth() {
        return scrollbarWidth;
    }

    public void setScrollbarWidth(int scrollbarWidth) {
        this.scrollbarWidth = scrollbarWidth;
        repaint();
    }
}
