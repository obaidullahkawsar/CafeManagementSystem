/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package cafemanagementsystem;

import forms.DashboardPanel;
import forms.ManageItemPanel;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 *
 * @author Obaidullah
 */
public class Dashboard extends javax.swing.JFrame {

// Define essential colors for button states
    Color normalButtonBackColor = new Color(218, 223, 247);
    Color buttonHoverBackColor = new Color(199, 207, 245);
    Color selectedBackColor = new Color(147, 129, 255);
    Color selectedForgroundColor = new Color(255, 255, 255);
    Color normalForgroundColor = new Color(0, 0, 0);
    Color iconDeselectedColor = new Color(0, 0, 0);

// Define variables to store window position and size for maximize/resore
    private int originalX, originalY, originalWidth, originalHeight;

    public Dashboard() {
        initComponents();

        // Let's get x-axis, y-axis, window width and window height
        originalX = this.getX();
        originalY = this.getY();
        originalWidth = this.getWidth();
        originalHeight = this.getHeight();

        // Add resize listener to recalculate layout when resizing the main window
        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (currentPanel != null) {
                    showPanel(currentPanel); // Re-adjust panel layout dynamically
                }
            }
        });
        // Main background color
        this.getContentPane().setBackground(new Color(255, 255, 255));

        // Load circular image
        int width = 90;
        int height = 90;
        BufferedImage originalImage = null;
        try {
            originalImage = ImageIO.read(getClass().getResource("/images/default.jpg"));
        } catch (IOException ex) {
        }

        if (originalImage != null) {
            Image scaledImage = originalImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            lblImage.setIcon(getCircularIcon(scaledImage, width, height));
        }

        styleTabButton(btnDashboard, "src/cafeicons/dashboardicon.png");
        styleTabButton(btnManageItems, "src/cafeicons/menuItemIcon.png");
        styleTabButton(btnManageOrder, "src/cafeicons/orderIcon.png");
        styleTabButton(manageUsers, "src/cafeicons/usersIcon.png");
        styleTabButton(btnManageReport, "src/cafeicons/reportIcon.png");
        styleTabButton(btnSettings, "src/cafeicons/settingsIcon.png");
        styleTabButton(btnLogout, "src/cafeicons/logoutIcon.png");

        // Top bar buttons method calls
        styleTopBarButtons(btnClose, "src/cafeicons/closeappicon.png");
        styleTopBarButtons(btnMaximizeRestore, "src/cafeicons/maximizedappicon.png");
        styleTopBarButtons(btnMinimize1, "src/cafeicons/minimizeappicon.png");

        final int RESIZE_MARGIN = 5;
        final JFrame frame = this;
        final int MIN_WIDTH = 1000;
        final int MIN_HEIGHT = 568;
        MouseAdapter resizeListener = new MouseAdapter() {
            private Point clickPoint = null;
            private Cursor cursorType = Cursor.getDefaultCursor();

            @Override
            public void mouseMoved(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int w = frame.getWidth();
                int h = frame.getHeight();

                if (x < RESIZE_MARGIN && y < RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.NW_RESIZE_CURSOR);
                } else if (x > w - RESIZE_MARGIN && y < RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.NE_RESIZE_CURSOR);
                } else if (x < RESIZE_MARGIN && y > h - RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.SW_RESIZE_CURSOR);
                } else if (x > w - RESIZE_MARGIN && y > h - RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.SE_RESIZE_CURSOR);
                } else if (x < RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.W_RESIZE_CURSOR);
                } else if (x > w - RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.E_RESIZE_CURSOR);
                } else if (y < RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.N_RESIZE_CURSOR);
                } else if (y > h - RESIZE_MARGIN) {
                    cursorType = Cursor.getPredefinedCursor(Cursor.S_RESIZE_CURSOR);
                } else {
                    cursorType = Cursor.getDefaultCursor();
                }

                frame.setCursor(cursorType);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                clickPoint = e.getPoint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                if (cursorType != Cursor.getDefaultCursor()) {
                    int x = e.getXOnScreen();
                    int y = e.getYOnScreen();
                    Rectangle bounds = frame.getBounds();

                    switch (cursorType.getType()) {
                        case Cursor.NW_RESIZE_CURSOR -> {
                            int deltaX = x - bounds.x;
                            int deltaY = y - bounds.y;
                            int newWidth = bounds.width - deltaX;
                            int newHeight = bounds.height - deltaY;
                            if (newWidth >= MIN_WIDTH) {
                                bounds.x += deltaX;
                            } else {
                                newWidth = MIN_WIDTH;
                            }
                            if (newHeight >= MIN_HEIGHT) {
                                bounds.y += deltaY;
                            } else {
                                newHeight = MIN_HEIGHT;
                            }
                            bounds.width = newWidth;
                            bounds.height = newHeight;
                        }
                        case Cursor.NE_RESIZE_CURSOR -> {
                            int newWidth = x - bounds.x;
                            int deltaY = y - bounds.y;
                            int newHeight = bounds.height - deltaY;
                            if (newWidth < MIN_WIDTH) {
                                newWidth = MIN_WIDTH;
                            }
                            if (newHeight >= MIN_HEIGHT) {
                                bounds.y += deltaY;
                            } else {
                                newHeight = MIN_HEIGHT;
                            }
                            bounds.width = newWidth;
                            bounds.height = newHeight;
                        }
                        case Cursor.SW_RESIZE_CURSOR -> {
                            int deltaX = x - bounds.x;
                            int newWidth = bounds.width - deltaX;
                            int newHeight = y - bounds.y;
                            if (newWidth >= MIN_WIDTH) {
                                bounds.x += deltaX;
                            } else {
                                newWidth = MIN_WIDTH;
                            }
                            if (newHeight < MIN_HEIGHT) {
                                newHeight = MIN_HEIGHT;
                            }
                            bounds.width = newWidth;
                            bounds.height = newHeight;
                        }
                        case Cursor.SE_RESIZE_CURSOR -> {
                            int newWidth = x - bounds.x;
                            int newHeight = y - bounds.y;
                            if (newWidth < MIN_WIDTH) {
                                newWidth = MIN_WIDTH;
                            }
                            if (newHeight < MIN_HEIGHT) {
                                newHeight = MIN_HEIGHT;
                            }
                            bounds.width = newWidth;
                            bounds.height = newHeight;
                        }
                        case Cursor.W_RESIZE_CURSOR -> {
                            int deltaX = x - bounds.x;
                            int newWidth = bounds.width - deltaX;
                            if (newWidth >= MIN_WIDTH) {
                                bounds.x += deltaX;
                                bounds.width = newWidth;
                            } else {
                                bounds.width = MIN_WIDTH;
                            }
                        }
                        case Cursor.E_RESIZE_CURSOR -> {
                            int newWidth = x - bounds.x;
                            bounds.width = Math.max(newWidth, MIN_WIDTH);
                        }
                        case Cursor.N_RESIZE_CURSOR -> {
                            int deltaY = y - bounds.y;
                            int newHeight = bounds.height - deltaY;
                            if (newHeight >= MIN_HEIGHT) {
                                bounds.y += deltaY;
                                bounds.height = newHeight;
                            } else {
                                bounds.height = MIN_HEIGHT;
                            }
                        }
                        case Cursor.S_RESIZE_CURSOR -> {
                            int newHeight = y - bounds.y;
                            bounds.height = Math.max(newHeight, MIN_HEIGHT);
                        }
                    }

                    frame.setBounds(bounds);
                    frame.revalidate();
                }
            }
        };

        this.addMouseListener(resizeListener);
        this.addMouseMotionListener(resizeListener);
    }

    // Here first we will define a method to make image circle
    private ImageIcon getCircularIcon(Image img, int width, int height) {
        // space for border
        int padding = 3;

        // create BufferedImage object with ARGB type
        BufferedImage circleImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        // Create 2 D object
        Graphics2D g2 = circleImage.createGraphics();

        // Enable anti-alisasing for smooth and best quality
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);

        // Now let's set the clip for the graphic contect to the circle area
        g2.setClip(new Ellipse2D.Float(padding, padding, width - 2 * padding, height - 2 * padding));

        // Draw the image insdie the clipped circular area
        g2.drawImage(img, padding, padding, width - 2 * padding, height - 2 * padding, null);

        // Reset the clipping region to default  (no clipping)
        g2.setClip(null);

        // Draw a clean border
        g2.setStroke(new BasicStroke(3f));
        g2.setColor(new Color(193, 202, 249));
        g2.draw(new Ellipse2D.Float(padding, padding, width - 2 * padding, height - 2 * padding));

        // Dispose the graphics object to release system resource
        g2.dispose();

        // Return the circluar image
        return new ImageIcon(circleImage);
    }

    // Set rounded corners for all four sides individually
    public void setLabelRounded(JLabel label, int topLeft, int topRight, int bottomRight, int bottomLeft) {
        label.setOpaque(false);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0)); // 10px left padding

        label.setUI(new javax.swing.plaf.basic.BasicLabelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = c.getWidth();
                int h = c.getHeight();

                // Create custom path for all four corners
                Path2D path = new Path2D.Double();
                path.moveTo(0, topLeft); // start at left-top
                path.quadTo(0, 0, topLeft, 0); // top-left corner
                path.lineTo(w - topRight, 0);
                path.quadTo(w, 0, w, topRight); // top-right corner
                path.lineTo(w, h - bottomRight);
                path.quadTo(w, h, w - bottomRight, h); // bottom-right corner
                path.lineTo(bottomLeft, h);
                path.quadTo(0, h, 0, h - bottomLeft); // bottom-left corner
                path.closePath();

                g2.setColor(label.getBackground());
                g2.fill(path);

                super.paint(g2, c);
                g2.dispose();
            }
        });
    }

    // Let's define method to set Icon and color
    public static void setColoredIcon(JLabel lable, String path, Color color, int width, int height) {
        try {
            BufferedImage original = ImageIO.read(new File(path));
            if (original == null) {
                System.err.println("Image not found: " + path);
                return;
            }

            int w = (width > 0) ? width : original.getWidth();
            int h = (height > 0) ? height : original.getHeight();

            BufferedImage tinted = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = tinted.createGraphics();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.drawImage(original, 0, 0, w, h, null);

            if (color != null) {
                g2.setComposite(AlphaComposite.SrcAtop);
                g2.setColor(color);
                g2.fillRect(0, 0, w, h);
            }

            g2.dispose();

            lable.setIcon(new ImageIcon(tinted));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Define a method to set icon color
    public static void setIconColor(JLabel label, Color color) {
        if (label.getIcon() == null) {
            System.err.println("Label has no icon to tint!");
            return;
        }

        Icon icon = label.getIcon();
        int w = icon.getIconWidth();
        int h = icon.getIconHeight();

        // Create a BufferedImage from the Icon
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = image.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        icon.paintIcon(label, g2, 0, 0);

        // Apply color tint
        if (color != null) {
            g2.setComposite(AlphaComposite.SrcAtop);
            g2.setColor(color);
            g2.fillRect(0, 0, w, h);
        }

        g2.dispose();

        // Set tinted icon back to label
        label.setIcon(new ImageIcon(image));
    }

    private void styleTabButton(JLabel button, String iconPath) {
        button.setOpaque(true);
        button.setBackground(normalButtonBackColor);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        setLabelRounded(button, 5, 5, 5, 5);
        setColoredIcon(button, iconPath, normalForgroundColor, 24, 24);
    }

    // Define label "selectedTab"
    JLabel selectedTab = null;

    // Define a method to select tab
    private void selectTab(JLabel tabButton) {
        if (selectedTab != null && selectedTab != tabButton) {
            selectedTab.setBackground(normalButtonBackColor);
            selectedTab.setForeground(normalForgroundColor);
            setIconColor(selectedTab, iconDeselectedColor);
        }

        selectedTab = tabButton;
        tabButton.setBackground(selectedBackColor);
        tabButton.setForeground(selectedForgroundColor);
        setIconColor(tabButton, selectedForgroundColor);
    }

    // Define a method to add style to top-bar buttons
    private void styleTopBarButtons(JLabel button, String iconPath) {
        button.setOpaque(true);
        button.setBackground(new Color(218, 223, 247));
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        setLabelRounded(button, 5, 5);
        setColoredIcon(button, iconPath, new Color(0, 0, 0), 16, 16);
    }

    public void setLabelRounded(JLabel label, int topRadius, int bottomRadius) {
        label.setOpaque(false);
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.setUI(new javax.swing.plaf.basic.BasicLabelUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = c.getWidth();
                int h = c.getHeight();

                // Create custom path for different top and bottom radius
                Path2D path = new Path2D.Double();
                path.moveTo(0, topRadius);
                path.quadTo(0, 0, topRadius, 0);
                path.lineTo(w - topRadius, 0);
                path.quadTo(w, 0, w, topRadius);
                path.lineTo(w, h - bottomRadius);
                path.quadTo(w, h, w - bottomRadius, h);
                path.lineTo(bottomRadius, h);
                path.quadTo(0, h, 0, h - bottomRadius);
                path.closePath();;

                g2.setColor(label.getBackground());
                g2.fill(path);

                super.paint(g2, c);
                g2.dispose();
            }
        });
    }

    // Store the currently displayed/open panel
    private JPanel currentPanel = null;

    // Method to open another form in the container
    private void showPanel(JPanel panel) {
        // Remove previous panel if exists
        if (currentPanel != null) {
            panelContainer.remove(currentPanel);
        }

        // --- Calculate layout components ---
        int topHeight = topBar.getHeight();
        int sideWidth = leftSidebar.getWidth() + 10;
        int footerHeight = footer.getHeight();

        // --- Define padding ---
        int horizontalPadding = 2;
        int verticalPadding = 2;

        // --- Calculate available dimensions for the center content ---
        int availableWidth = panelContainer.getWidth() - sideWidth - (2 * horizontalPadding);
        int availableHeight = panelContainer.getHeight() - topHeight - footerHeight - (2 * verticalPadding);

        // --- Set panel bounds (below top bar and beside sidebar) ---
        panel.setBounds(
                sideWidth + horizontalPadding,
                topHeight + verticalPadding,
                availableWidth,
                availableHeight
        );

        // --- Add panel and refresh container ---
        panelContainer.add(panel);
        panelContainer.revalidate();
        panelContainer.repaint();
        currentPanel = panel;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelContainer = new javax.swing.JPanel();
        topBar = new javax.swing.JPanel();
        lblMainTitle = new javax.swing.JLabel();
        btnClose = new javax.swing.JLabel();
        btnMaximizeRestore = new javax.swing.JLabel();
        btnMinimize1 = new javax.swing.JLabel();
        roundedPanel1 = new customcontrols.RoundedPanel();
        jLabel1 = new javax.swing.JLabel();
        lblImage = new javax.swing.JLabel();
        leftSidebar = new customcontrols.RoundedPanel();
        btnManageItems = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JLabel();
        btnManageOrder = new javax.swing.JLabel();
        manageUsers = new javax.swing.JLabel();
        btnManageReport = new javax.swing.JLabel();
        btnSettings = new javax.swing.JLabel();
        btnLogout = new javax.swing.JLabel();
        footer = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        panelContainer.setBackground(new java.awt.Color(255, 255, 255));
        panelContainer.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204), 2));

        topBar.setBackground(new java.awt.Color(218, 223, 247));

        lblMainTitle.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        lblMainTitle.setText("Cafe Management System  | By Kawsar Technologies v-0.1");

        btnClose.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCloseMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCloseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCloseMouseExited(evt);
            }
        });

        btnMaximizeRestore.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnMaximizeRestoreMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMaximizeRestoreMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMaximizeRestoreMouseExited(evt);
            }
        });

        btnMinimize1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnMinimize1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMinimize1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMinimize1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout topBarLayout = new javax.swing.GroupLayout(topBar);
        topBar.setLayout(topBarLayout);
        topBarLayout.setHorizontalGroup(
            topBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, topBarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblMainTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnMinimize1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMaximizeRestore, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        topBarLayout.setVerticalGroup(
            topBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topBarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(topBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(topBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(topBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnMaximizeRestore, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnMinimize1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(lblMainTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        roundedPanel1.setBackground(new java.awt.Color(218, 223, 247));
        roundedPanel1.setCornerRadius(30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Welcome, Admin");

        javax.swing.GroupLayout roundedPanel1Layout = new javax.swing.GroupLayout(roundedPanel1);
        roundedPanel1.setLayout(roundedPanel1Layout);
        roundedPanel1Layout.setHorizontalGroup(
            roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundedPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundedPanel1Layout.createSequentialGroup()
                .addContainerGap(60, Short.MAX_VALUE)
                .addComponent(lblImage, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );
        roundedPanel1Layout.setVerticalGroup(
            roundedPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundedPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblImage, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(25, 25, 25))
        );

        leftSidebar.setBackground(new java.awt.Color(218, 223, 247));
        leftSidebar.setCornerRadius(30);

        btnManageItems.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnManageItems.setText("Manage Items");
        btnManageItems.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnManageItemsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnManageItemsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnManageItemsMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnManageItemsMouseReleased(evt);
            }
        });

        btnDashboard.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnDashboard.setText("Dashboard");
        btnDashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnDashboardMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDashboardMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDashboardMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnDashboardMouseReleased(evt);
            }
        });

        btnManageOrder.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnManageOrder.setText("Manage Order");
        btnManageOrder.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnManageOrderMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnManageOrderMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnManageOrderMouseReleased(evt);
            }
        });

        manageUsers.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        manageUsers.setText("Manage Users");
        manageUsers.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                manageUsersMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                manageUsersMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                manageUsersMouseReleased(evt);
            }
        });

        btnManageReport.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnManageReport.setText("Manage Report");
        btnManageReport.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnManageReportMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnManageReportMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnManageReportMouseReleased(evt);
            }
        });

        btnSettings.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnSettings.setText("Settings");
        btnSettings.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSettingsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSettingsMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnSettingsMouseReleased(evt);
            }
        });

        btnLogout.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnLogoutMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnLogoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnLogoutMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                btnLogoutMouseReleased(evt);
            }
        });

        javax.swing.GroupLayout leftSidebarLayout = new javax.swing.GroupLayout(leftSidebar);
        leftSidebar.setLayout(leftSidebarLayout);
        leftSidebarLayout.setHorizontalGroup(
            leftSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftSidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(leftSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnManageItems, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
                    .addComponent(btnManageOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(manageUsers, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnManageReport, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        leftSidebarLayout.setVerticalGroup(
            leftSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(leftSidebarLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnManageItems, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnManageOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(manageUsers, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnManageReport, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        footer.setBackground(new java.awt.Color(233, 236, 239));

        javax.swing.GroupLayout footerLayout = new javax.swing.GroupLayout(footer);
        footer.setLayout(footerLayout);
        footerLayout.setHorizontalGroup(
            footerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 973, Short.MAX_VALUE)
        );
        footerLayout.setVerticalGroup(
            footerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 37, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout panelContainerLayout = new javax.swing.GroupLayout(panelContainer);
        panelContainer.setLayout(panelContainerLayout);
        panelContainerLayout.setHorizontalGroup(
            panelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(topBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(leftSidebar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roundedPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(footer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        panelContainerLayout.setVerticalGroup(
            panelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelContainerLayout.createSequentialGroup()
                .addComponent(topBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roundedPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(leftSidebar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(4, 4, 4)
                .addComponent(footer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseEntered
        if (selectedTab != btnDashboard)
            btnDashboard.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnDashboardMouseEntered

    private void btnDashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseExited
        if (selectedTab != btnDashboard)
            btnDashboard.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnDashboardMouseExited

    private void btnDashboardMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseReleased
        selectTab(btnDashboard);
    }//GEN-LAST:event_btnDashboardMouseReleased

    private void btnManageItemsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageItemsMouseEntered
        if (selectedTab != btnManageItems)
            btnManageItems.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnManageItemsMouseEntered

    private void btnManageItemsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageItemsMouseExited
        if (selectedTab != btnManageItems)
            btnManageItems.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnManageItemsMouseExited

    private void btnManageItemsMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageItemsMouseReleased
        selectTab(btnManageItems);
    }//GEN-LAST:event_btnManageItemsMouseReleased

    private void btnManageOrderMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageOrderMouseEntered
        if (selectedTab != btnManageOrder)
            btnManageOrder.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnManageOrderMouseEntered

    private void btnManageOrderMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageOrderMouseExited
        if (selectedTab != btnManageOrder)
            btnManageOrder.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnManageOrderMouseExited

    private void btnManageOrderMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageOrderMouseReleased
        selectTab(btnManageOrder);
    }//GEN-LAST:event_btnManageOrderMouseReleased

    private void manageUsersMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageUsersMouseEntered
        if (selectedTab != manageUsers)
            manageUsers.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_manageUsersMouseEntered

    private void manageUsersMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageUsersMouseExited
        if (selectedTab != manageUsers)
            manageUsers.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_manageUsersMouseExited

    private void manageUsersMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageUsersMouseReleased
        selectTab(manageUsers);
    }//GEN-LAST:event_manageUsersMouseReleased

    private void btnManageReportMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageReportMouseEntered
        if (selectedTab != btnManageReport)
            btnManageReport.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnManageReportMouseEntered

    private void btnManageReportMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageReportMouseExited
        if (selectedTab != btnManageReport)
            btnManageReport.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnManageReportMouseExited

    private void btnManageReportMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageReportMouseReleased
        selectTab(btnManageReport);
    }//GEN-LAST:event_btnManageReportMouseReleased

    private void btnSettingsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSettingsMouseEntered
        if (selectedTab != btnSettings)
            btnSettings.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnSettingsMouseEntered

    private void btnSettingsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSettingsMouseExited
        if (selectedTab != btnSettings)
            btnSettings.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnSettingsMouseExited

    private void btnSettingsMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSettingsMouseReleased
        selectTab(btnSettings);
    }//GEN-LAST:event_btnSettingsMouseReleased

    private void btnLogoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseEntered
        if (selectedTab != btnLogout)
            btnLogout.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnLogoutMouseEntered

    private void btnCloseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseClicked
        System.exit(0);
    }//GEN-LAST:event_btnCloseMouseClicked

    private void btnCloseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseEntered
        btnClose.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnCloseMouseEntered

    private void btnCloseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCloseMouseExited
        btnClose.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnCloseMouseExited

    int status = 0;
    private void btnMaximizeRestoreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMaximizeRestoreMouseClicked

        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(btnMaximizeRestore);

        if (status == 0) {
            // Maximize respecting taskbar
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            GraphicsDevice gd = ge.getDefaultScreenDevice();
            Insets screenInsets = Toolkit.getDefaultToolkit().getScreenInsets(frame.getGraphicsConfiguration());
            Rectangle bounds = gd.getDefaultConfiguration().getBounds();

            int x = bounds.x + screenInsets.left;
            int y = bounds.y + screenInsets.top;
            int width = bounds.width - screenInsets.left - screenInsets.right;
            int height = bounds.height - screenInsets.top - screenInsets.bottom;

            frame.setBounds(x, y, width, height);

            // Update button icon
            setColoredIcon(btnMaximizeRestore, "src/cafeicons/restoreappicon.png", new Color(0, 0, 0), 16, 16);
            btnMaximizeRestore.setToolTipText("Restore");
            status = 1;
            panelContainer.setBorder(null);

        } else {
            // Restore window to normal size
            frame.setExtendedState(JFrame.NORMAL);
            frame.setBounds(originalX, originalY, originalWidth, originalHeight); // store these values when app starts
            panelContainer.setBorder(BorderFactory.createLineBorder(new java.awt.Color(218, 223, 247), 2));

            // Update button icon
            setColoredIcon(btnMaximizeRestore, "src/cafeicons/maximizedappicon.png", new Color(0, 0, 0), 16, 16);
            btnMaximizeRestore.setToolTipText("Maximize");
            status = 0;
        }
    }//GEN-LAST:event_btnMaximizeRestoreMouseClicked

    private void btnMaximizeRestoreMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMaximizeRestoreMouseEntered
        btnMaximizeRestore.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnMaximizeRestoreMouseEntered

    private void btnMaximizeRestoreMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMaximizeRestoreMouseExited
        btnMaximizeRestore.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnMaximizeRestoreMouseExited

    private void btnMinimize1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMinimize1MouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_btnMinimize1MouseClicked

    private void btnMinimize1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMinimize1MouseEntered
        btnMinimize1.setBackground(buttonHoverBackColor);
    }//GEN-LAST:event_btnMinimize1MouseEntered

    private void btnMinimize1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMinimize1MouseExited
        btnMinimize1.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnMinimize1MouseExited

    private void btnLogoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseExited
        if (selectedTab != btnLogout)
            btnLogout.setBackground(normalButtonBackColor);
    }//GEN-LAST:event_btnLogoutMouseExited

    private void btnLogoutMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseReleased
        selectTab(btnLogout);
    }//GEN-LAST:event_btnLogoutMouseReleased

    private void btnLogoutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnLogoutMouseClicked
        System.exit(0);
    }//GEN-LAST:event_btnLogoutMouseClicked

    private void btnDashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseClicked
        showPanel(new DashboardPanel());
    }//GEN-LAST:event_btnDashboardMouseClicked

    private void btnManageItemsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnManageItemsMouseClicked
        showPanel(new ManageItemPanel());
    }//GEN-LAST:event_btnManageItemsMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnClose;
    private javax.swing.JLabel btnDashboard;
    private javax.swing.JLabel btnLogout;
    private javax.swing.JLabel btnManageItems;
    private javax.swing.JLabel btnManageOrder;
    private javax.swing.JLabel btnManageReport;
    private javax.swing.JLabel btnMaximizeRestore;
    private javax.swing.JLabel btnMinimize1;
    private javax.swing.JLabel btnSettings;
    private javax.swing.JPanel footer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblImage;
    private javax.swing.JLabel lblMainTitle;
    private customcontrols.RoundedPanel leftSidebar;
    private javax.swing.JLabel manageUsers;
    private javax.swing.JPanel panelContainer;
    private customcontrols.RoundedPanel roundedPanel1;
    private javax.swing.JPanel topBar;
    // End of variables declaration//GEN-END:variables
}
