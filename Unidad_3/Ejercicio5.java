//package Unidad_2_Graficacion_2D.src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*; 
import java.util.ArrayList;

public class Ejercicio5 extends JPanel implements KeyListener {
    private double posX = 200, posY = 200;
    private final double PASO = 25.0;
    private ArrayList<Point2D.Double> historial = new ArrayList<>();

    public Ejercicio5() {
        setFocusable(true);
        addKeyListener(this);
        historial.add(new Point2D.Double(posX, posY));
    }

    private Shape crearNave() {
        Path2D nave = new Path2D.Double();
        nave.moveTo(0, -30);
        nave.lineTo(15, 0);
        nave.lineTo(15, 20);
        nave.lineTo(-15, 20);
        nave.lineTo(-15, 0);
        nave.closePath();
        return nave;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dibujar rastro de traslaciones
        g2d.setColor(new Color(200, 200, 200, 120));
        for (Point2D.Double p : historial) {
            AffineTransform atRastro = AffineTransform.getTranslateInstance(p.x, p.y);
            g2d.draw(atRastro.createTransformedShape(crearNave()));
        }

        // Aplicar traslación actual mediante matriz afín
        AffineTransform transform = new AffineTransform();
        transform.translate(posX, posY);

        g2d.setColor(new Color(231, 76, 60));
        g2d.fill(transform.createTransformedShape(crearNave()));
        
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawString("Usa las FLECHAS para trasladar | Posición: (" + posX + ", " + posY + ")", 15, 25);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> posY -= PASO;
            case KeyEvent.VK_DOWN -> posY += PASO;
            case KeyEvent.VK_LEFT -> posX -= PASO;
            case KeyEvent.VK_RIGHT -> posX += PASO;
        }
        historial.add(new Point2D.Double(posX, posY));
        repaint();
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("2.1.1 Traslación - Nivel Complejo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new Ejercicio5());
        frame.setSize(600, 450);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}