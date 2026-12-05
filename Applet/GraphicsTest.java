import java.awt.*;
import javax.swing.*;

public class GraphicsTest extends JFrame
{
    String Result = "0";

    public GraphicsTest()
    {

        //initialization of the window
        setTitle("Display of Graphics");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);    

        JPanel panel = new JPanel()
        {
            @Override 
            protected void paintComponent (Graphics g)
            {
                super.paintComponent(g);
                g.drawRect(100, 100, 100, 200);
                g.drawRoundRect(300, 300, 300, 200, 200, 200);
            }
        };

        add(panel);
        setVisible(true);
    }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {new GraphicsTest();});
        }
}