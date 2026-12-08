import java.awt.*;
import javax.swing.*;

public class GraphicsTest extends JFrame
{
    public GraphicsTest()
    {

        //initialization of the window
        setTitle("Display of Graphics");
        setSize(400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);    

        JPanel panel = new JPanel()
        {
            @Override 
            protected void paintComponent (Graphics g)
            {
                super.paintComponent(g);
                g.drawOval(40,40,120,150);
                g.drawOval(57,75,30,20);
                g.drawOval(110,75,30,20);
                g.fillOval(68,81,10,10);
                g.fillOval(121,81,10,10);
                g.drawOval(85,100,30,30);
                g.fillArc(60, 125, 80, 40, 180, 180);
                g.drawOval(25, 92, 15, 30);
                g.drawOval(160,92,15,30);

                
            }
        };

        add(panel);
        setVisible(true);
    }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {new GraphicsTest();});
        }
}