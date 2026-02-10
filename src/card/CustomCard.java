package card;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.net.URL;

public class CustomCard extends JPanel {

    private JLabel lblImage;
    private JLabel lblId;
    private JLabel lblName;
    private JLabel lblPrice;
    private JButton btnEdit;
    private JButton btnDelete;

    private final Color PRIMARY_COLOR = new Color(93, 63, 255);
    private final Color BACKGROUND = new Color(248, 248, 252);
    private final Color HOVER_BACKGROUND = new Color(242, 240, 255);
    private final Color HOVER_BORDER = new Color(180, 170, 255);

    private final int IMG_W = 130;
    private final int IMG_H = 140;
    private final int IMG_RADIUS = 12;

    private boolean isHovered = false;

    public CustomCard() {
        setOpaque(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(320, 180));

        addHoverEffect();
        initComponents();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Soft shadow
        for (int i = 0; i < 2; i++) {
            g2.setColor(new Color(0, 0, 0, 10 - i * 4));
            g2.fillRoundRect(1 + i, 1 + i, getWidth() - 2 - i * 2, getHeight() - 2 - i * 2, 15, 15);
        }

        Color bg1, bg2, borderColor;

        if (isHovered) {
            bg1 = HOVER_BACKGROUND;
            bg2 = new Color(235, 230, 255);
            borderColor = HOVER_BORDER;
        } else {
            bg1 = Color.WHITE;
            bg2 = BACKGROUND;
            borderColor = new Color(220, 220, 230);
        }

        GradientPaint gp = new GradientPaint(0, 0, bg1, 0, getHeight(), bg2);
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

        g2.setColor(borderColor);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

        g2.dispose();
        super.paintComponent(g);
    }

    private void addHoverEffect() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
            @Override
            public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
        });
    }

    private void initComponents() {
        // ----- IMAGE PANEL -----
        lblImage = new JLabel();
        lblImage.setHorizontalAlignment(JLabel.CENTER);
        lblImage.setPreferredSize(new Dimension(IMG_W, IMG_H));

        JPanel imgPanel = new JPanel(new GridBagLayout());
        imgPanel.setOpaque(false);
        imgPanel.add(lblImage);

        add(imgPanel, BorderLayout.WEST);

        // ----- RIGHT PANEL (Text + Buttons) -----
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        // Top glue (half space above)
        gbc.gridy = 0;
        gbc.weighty = 0.5;
        content.add(Box.createVerticalGlue(), gbc);

        // Labels panel
        JPanel labelsPanel = new JPanel();
        labelsPanel.setOpaque(false);
        labelsPanel.setLayout(new BoxLayout(labelsPanel, BoxLayout.Y_AXIS));

        lblId = new JLabel("ID: 0");
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblId.setForeground(new Color(90, 90, 90));

        lblName = new JLabel("Product Name");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblName.setForeground(new Color(45, 45, 45));

        lblPrice = new JLabel("Price: 0 AFN");
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPrice.setForeground(PRIMARY_COLOR);

        labelsPanel.add(lblId);
        labelsPanel.add(Box.createVerticalStrut(5));
        labelsPanel.add(lblName);
        labelsPanel.add(Box.createVerticalStrut(5));
        labelsPanel.add(lblPrice);

        gbc.gridy = 1;
        gbc.weighty = 0;
        content.add(labelsPanel, gbc);

        // Bottom glue (half space below)
        gbc.gridy = 2;
        gbc.weighty = 0.5;
        content.add(Box.createVerticalGlue(), gbc);

        // ----- Buttons panel at bottom-right -----
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setOpaque(false);

        btnEdit = new JButton("Edit");
        btnEdit.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnEdit.setBackground(new Color(76, 175, 80));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);

        btnDelete = new JButton("Delete");
        btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnDelete.setBackground(new Color(220, 53, 69));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);

        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);

        gbc.gridy = 3;
        gbc.weighty = 0;
        gbc.anchor = GridBagConstraints.SOUTHEAST;
        content.add(buttonPanel, gbc);

        add(content, BorderLayout.CENTER);
    }

    // ----- Image loader -----
    public void setImage(String path) {
        try {
            URL url = getClass().getResource(path);
            if (url == null) { lblImage.setIcon(createPlaceholderIcon()); return; }

            BufferedImage original = ImageIO.read(url);
            BufferedImage scaled = new BufferedImage(IMG_W, IMG_H, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2 = scaled.createGraphics();
            g2.drawImage(original, 0, 0, IMG_W, IMG_H, null);
            g2.dispose();

            lblImage.setIcon(new ImageIcon(makeRoundedImage(scaled, IMG_RADIUS)));
        } catch (Exception e) {
            lblImage.setIcon(createPlaceholderIcon());
        }
    }

    private BufferedImage makeRoundedImage(BufferedImage src, int radius) {
        int w = src.getWidth(), h = src.getHeight();
        BufferedImage output = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = output.createGraphics();
        g2.setComposite(AlphaComposite.Clear);
        g2.fillRect(0, 0, w, h);
        g2.setComposite(AlphaComposite.SrcOver);
        g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, radius, radius));
        g2.drawImage(src, 0, 0, null);
        g2.dispose();
        return output;
    }

    private Icon createPlaceholderIcon() {
        return new ImageIcon(new BufferedImage(IMG_W, IMG_H, BufferedImage.TYPE_INT_ARGB));
    }

    // ----- Setters -----
    public void setId(int id) { lblId.setText("ID: " + id); }
    public void setName(String name) { lblName.setText(name); }
    public void setPrice(double price) { lblPrice.setText("Price: " + price + " AFN"); }
    public JButton getEditButton() { return btnEdit; }
    public JButton getDeleteButton() { return btnDelete; }
}
