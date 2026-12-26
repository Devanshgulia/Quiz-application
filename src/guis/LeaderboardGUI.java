package guis;

import constants.CommonConstants;
import db.MYJDBC;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.util.List;

public class LeaderboardGUI extends JFrame {
    private JTable leaderboardTable;
    private DefaultTableModel tableModel;

    public LeaderboardGUI(String username) {
        setTitle("Leaderboard");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(CommonConstants.BACKGROUND_COLOR);
        addGuiComponents();
        loadLeaderboard();
        setVisible(true);
    }

    private void addGuiComponents() {
        // Create table model
        String[] columnNames = {"Rank", "Username", "Score", "Date"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Create table
        leaderboardTable = new JTable(tableModel);
        leaderboardTable.setBackground(CommonConstants.SECONDARY_COLOR);
        leaderboardTable.setForeground(CommonConstants.TEXT_COLOR);
        leaderboardTable.setFont(new Font("Dialog", Font.PLAIN, 14));
        leaderboardTable.setRowHeight(30);
        leaderboardTable.getTableHeader().setBackground(CommonConstants.PRIMARY_COLOR);
        leaderboardTable.getTableHeader().setForeground(CommonConstants.TEXT_COLOR);
        leaderboardTable.getTableHeader().setFont(new Font("Dialog", Font.BOLD, 14));

        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setPreferredSize(new Dimension(500, 250));

        // Create panel for better layout control
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(CommonConstants.BACKGROUND_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Add scroll pane to center
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(CommonConstants.BACKGROUND_COLOR);

        // Add refresh button
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(CommonConstants.PRIMARY_COLOR);
        refreshButton.setForeground(CommonConstants.TEXT_COLOR);
        refreshButton.addActionListener(e -> loadLeaderboard());
        refreshButton.setOpaque(true);
        refreshButton.setBorderPainted(false);
        buttonPanel.add(refreshButton);

        // Add button panel to bottom
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add main panel to frame
        add(mainPanel);
    }

    private void loadLeaderboard() {
        System.out.println("Loading leaderboard data...");
        List<String[]> scores = MYJDBC.getLeaderboard(10);
        System.out.println("Retrieved " + scores.size() + " scores from database");
        
        // Create table model with column names
        String[] columnNames = {"Rank", "Username", "Score", "Date"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make cells non-editable
            }
        };
        
        // Add data to table model
        int rank = 1;
        for (String[] score : scores) {
            System.out.println("Adding score: Rank " + rank + ", User: " + score[0] + ", Score: " + score[1]);
            model.addRow(new Object[]{rank++, score[0], score[1], score[2]});
        }
        
        // Update table with new model
        leaderboardTable.setModel(model);
        
        // Adjust column widths
        TableColumnModel columnModel = leaderboardTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(50);  // Rank
        columnModel.getColumn(1).setPreferredWidth(150); // Username
        columnModel.getColumn(2).setPreferredWidth(100); // Score
        columnModel.getColumn(3).setPreferredWidth(200); // Date
        
        System.out.println("Leaderboard table updated");
    }
} 