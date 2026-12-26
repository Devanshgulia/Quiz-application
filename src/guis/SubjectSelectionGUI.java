package guis;

import quiz.app.Rules;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SubjectSelectionGUI extends Form implements ActionListener {
    private JComboBox<String> subjectComboBox;
    private JButton nextButton;
    private String username;

    public SubjectSelectionGUI(String username) {
        super("Select Subject");
        this.username = username;
        addGuiComponents();
        setSize(520, 400);
    }

    private void addGuiComponents() {
        // Create heading label
        JLabel headingLabel = new JLabel("Select Quiz Subject");
        headingLabel.setBounds(0, 0, 520, 100);
        headingLabel.setForeground(new Color(255, 255, 255));
        headingLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headingLabel.setFont(new Font("Dialog", Font.BOLD, 40));
        add(headingLabel);

        // Create subject label
        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setBounds(30, 150, 400, 25);
        subjectLabel.setForeground(new Color(255, 255, 255));
        subjectLabel.setFont(new Font("Dialog", Font.PLAIN, 20));
        add(subjectLabel);

        // Create subject combo box
        String[] subjects = {"Java", "Physics", "Maths"};
        subjectComboBox = new JComboBox<>(subjects);
        subjectComboBox.setBounds(30, 185, 450, 55);
        subjectComboBox.setBackground(new Color(0x123456));
        subjectComboBox.setForeground(new Color(255, 255, 255));
        subjectComboBox.setFont(new Font("Dialog", Font.PLAIN, 24));
        subjectComboBox.setOpaque(true);
        subjectComboBox.setBorder(BorderFactory.createEmptyBorder());
        add(subjectComboBox);

        // Create next button
        nextButton = new JButton("Next");
        nextButton.setBounds(125, 300, 250, 50);
        nextButton.setFont(new Font("Dialog", Font.BOLD, 20));
        nextButton.setForeground(new Color(0x123456));
        nextButton.setBackground(new Color(255, 255, 255));
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.addActionListener(this);
        nextButton.setOpaque(true);
        nextButton.setBorderPainted(false);
        add(nextButton);

        // Create background
        JLabel background = new JLabel();
        background.setBounds(0, 0, 520, 400);
        background.setBackground(new Color(0x123456));
        background.setOpaque(true);
        add(background);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == nextButton) {
            String selectedSubject = (String) subjectComboBox.getSelectedItem();
            setVisible(false);
            new Rules(username, selectedSubject).setVisible(true);
        }
    }
} 