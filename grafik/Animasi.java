package grafik;

import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class Animasi extends JPanel {
    private float xpos1 = 20f;
    private float ypos1 = 20f;
    private float xpos2 = 450f;
    private float ypos2 = 20f;
    private float diff1 = 1.0f;
    private float diff2 = 1.0f;

    public Animasi() {
        new AnimasiRunnable();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        Rectangle2D rect1 = new Rectangle2D.Float(xpos1, ypos1, 80f, 40f);
        g2d.fill(rect1);

        Rectangle2D rect2 = new Rectangle2D.Float(xpos2, ypos2, 80f, 40f);
        g2d.fill(rect2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Animasi");
        frame.add(new Animasi());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public class AnimasiRunnable implements Runnable {

        private Thread runner;

        public AnimasiRunnable() {
            runner = new Thread(this);
            runner.start();
        }

        @Override
        public void run() {
            while (true) {
                moveObject1();
                moveObject2();
                repaint();

                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        private void moveObject1() {
            // Objek 1 (kotak) bergerak horizontal
            if (xpos1 > 350.0f || xpos1 < 20f) {
                diff1 = -diff1;
            }
            xpos1 += diff1;
            ypos1 += diff1;
        }

        private void moveObject2() {
            // Objek 2 (oval) bergerak diagonal dari kanan atas ke kiri bawah
            if (xpos2 > 450.0f || ypos2 > 450.0f) {
                diff2 = -diff2;
            }
            xpos2 -= diff2;
            ypos2 += diff2;
        }
    }
}
