import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MouseCoordinateTracker {

    private static int x = 0, y = 0;

    public static void main(String[] args) {
        JFrame frame = new JFrame("MouseCoordinateTracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setBackground(Color.BLUE);
        JPanel panel = new JPanel();
        panel.setBackground(Color.GRAY);

        frame.add(panel, BorderLayout.CENTER);


        panel.addMouseMotionListener(new MouseMotionListener() {

            @Override
            public void mouseDragged(MouseEvent e) {
                System.out.println("mouseDragged" + e.getX() + "," + e.getY());
            }

            @Override
            public void mouseMoved(MouseEvent e) {
                x = e.getX();
                y = e.getY();

                frame.setTitle("X: " + x + ", Y: " + y);
            }
        });

        frame.setVisible(true);
    }

}
