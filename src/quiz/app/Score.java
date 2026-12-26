package quiz.app;

import db.MYJDBC;
import guis.LeaderboardGUI;
import guis.LoginFormGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Score extends JFrame {

    Score(String name, int score) {
        // Check database structure
        MYJDBC.checkDatabase();
        
        // Save the score to database
        MYJDBC.addScore(name, score);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/award.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 150, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(60, 200, 200, 150);
        add(image);

        JLabel heading = new JLabel("Thank You " + name + " for Playing QUIZ Test ");
        heading.setBounds(100, 80, 700, 30);
        heading.setFont((new Font("Tahoma", Font.BOLD, 26)));
        add(heading);

        JLabel Score = new JLabel("Your score is " + score);
        Score.setBounds(350, 200, 300, 30);
        Score.setFont((new Font("Tahoma", Font.BOLD, 26)));
        add(Score);

        // Add leaderboard button
        JButton leaderboardButton = new JButton("View Leaderboard");
        leaderboardButton.setBounds(350, 270, 190, 30);
        leaderboardButton.setBackground(new Color(22, 99, 54));
        leaderboardButton.setForeground(Color.WHITE);
        leaderboardButton.setOpaque(true);
        leaderboardButton.setBorderPainted(false);
        leaderboardButton.addActionListener(_ -> {
            new LeaderboardGUI(name).setVisible(true);
        });
        add(leaderboardButton);

        JButton exit = new JButton("Exit");
        exit.setBounds(380, 320, 120, 30);
        exit.setBackground(new Color(22, 99, 54));
        exit.setForeground(Color.WHITE);
        exit.setOpaque(true);
        exit.setBorderPainted(false);
        add(exit);
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new LoginFormGUI().setVisible(true);
            }
        });

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/back.jpg"));
        Image i22 = i11.getImage().getScaledInstance(750, 550, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imagee = new JLabel(i33);
        imagee.setBounds(0, 0, 750, 550);
        add(imagee);

        setSize(750, 550);
        setLocation(400, 150);
        setVisible(true);
        setLayout(null);

        
    }

    public static void main(String[] args) {
        new Score("User", 0);
    }
}
