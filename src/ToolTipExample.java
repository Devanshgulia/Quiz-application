import javax.swing.*;
import java.awt.*;

public class ToolTipExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Tooltip Demo");
        JButton button = new JButton("Hover me");

        // Set tooltip text
        button.setToolTipText("Click to perform an action");
        button.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        frame.add(button);
        frame.setSize(300, 200);
        frame.setLayout(null);
        button.setBounds(100, 80, 200, 40);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}