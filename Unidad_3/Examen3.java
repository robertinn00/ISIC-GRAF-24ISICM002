
import java.awt.*;
import javax.swing.*;

public class Examen3 extends JFrame {

    private static final String MATRICULA = "24ISICM002";

    private final int[] xOrig = {200, 300, 300, 200};
    private final int[] yOrig = {200, 200, 300, 300};

    private final int xp = 250;
    private final int yp = 250;
    private final double anguloGrados = 45.0;

    public Examen3() {
        setTitle("Examen 3 - Gráficos 2D");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 540);
        setLayout(new BorderLayout());

        JPanel lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                setBackground(new Color(255, 255, 255));

                g2d.setColor(Color.decode("#FF6600"));
                g2d.fillPolygon(xOrig, yOrig, 4);

                g2d.setColor(Color.decode("#888888"));
                g2d.drawLine(0, 250, getWidth(), 250);
                g2d.drawLine(250, 0, 250, getHeight());

                double rad = Math.toRadians(anguloGrados);
                double cos = Math.cos(rad);
                double sin = Math.sin(rad);

                int[] xRot = new int[4];
                int[] yRot = new int[4];

                for (int i = 0; i < 4; i++) {
                    int dx = xOrig[i] - xp;
                    int dy = yOrig[i] - yp;
                    xRot[i] = (int) Math.round(xp + (dx * cos - dy * sin));
                    yRot[i] = (int) Math.round(yp + (dx * sin + dy * cos));
                }

                g2d.setColor(new Color(41, 128, 185));
                g2d.drawPolygon(xRot, yRot, 4);

                g2d.setColor(Color.BLACK);
                g2d.setFont(new Font("SansSerif", Font.BOLD, 14));
                g2d.drawString(MATRICULA, 350, 480);
            }
        };

        add(lienzo, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Examen3().setVisible(true));
    }
}
