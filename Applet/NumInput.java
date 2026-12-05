import java.awt.*;
import javax.swing.*;

public class NumInput extends JFrame
{
    String Result = "0";

    public NumInput()
    {

        //initialization of the window
        setTitle("Sum of Numbers");
        setSize(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);    

        //Take numbers input
        JTextField text1 = new JTextField(10);
        JTextField text2 = new JTextField(10);
        JButton button = new JButton("Add");
        


        JPanel panel = new JPanel()
        {
            @Override 
            protected void paintComponent (Graphics g)
            {
                super.paintComponent(g);
                g.setFont(new Font("Arial", Font.PLAIN, 30));
                g.drawString("Sum of numbers: " + Result, 60, 200);
            }
        };

        panel.add(new JLabel("Num 1: "));
        panel.add(text1);
        panel.add(new JLabel("Num 2: "));
        panel.add(text2);
        panel.add(button);

        button.addActionListener(e -> {
            try 
            {
                int n1 = Integer.parseInt(text1.getText());
                int n2 = Integer.parseInt(text2.getText());
                Result = String.valueOf(n1 + n2);
            } 
            catch (NumberFormatException ex) 
            {
                Result = "Invalid input";
            }
            panel.repaint(); // Triggers paintComponent to update the screen
        });

        add(panel);
        setVisible(true);
    }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> {new NumInput();});
        }
}