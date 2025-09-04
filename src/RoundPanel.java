
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class RoundPanel extends JPanel {
    private int cornerRadius;
    private Color borderColor = new Color(180, 180, 180);
    private Color shadowColor = new Color(0, 0, 0, 50); // semi-transparent black for shadow
    private boolean hovered = false;

    public RoundPanel(int radius) {
        this.cornerRadius = radius;
        setOpaque(false);

        // Add mouse listener for hover effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                borderColor = new Color(100, 149, 237); // cornflower blue
                shadowColor = new Color(0, 0, 0, 100); // stronger shadow
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                borderColor = new Color(180, 180, 180);
                shadowColor = new Color(0, 0, 0, 50);
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        int shadowGap = 5;
        int width = getWidth() - shadowGap;
        int height = getHeight() - shadowGap;

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw shadow
        g2.setColor(shadowColor);
        g2.fillRoundRect(shadowGap, shadowGap, width, height, cornerRadius, cornerRadius);

        // Draw background
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

        // Draw border
        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(0, 0, width, height, cornerRadius, cornerRadius);

        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    public boolean isOpaque() {
        return false;
    }
}
