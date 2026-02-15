package view;
import model.FontLoader;
import controller.MenuButtons;
import model.DatabaseHelper;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;

public class LeaderboardPanel extends JPanel {

    private final JLabel bestChefs = new JLabel(" Best Chefs ");
    private MainFrame mainFrame;
    private JTable leaderboardTable;
    private DefaultTableModel leaderboardModel;
    private Image backgroundImage;

    private final MenuButtons backBtn = new MenuButtons("Back");

    public LeaderboardPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        try{
            backgroundImage = ImageIO.read(new File("src/resources/LoginBackground.png"));
        } catch (IOException e) {
            System.out.println("Error loading background image");
            e.printStackTrace();
            this.setBackground(Color.PINK);
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        bestChefs.setFont(FontLoader.loadBukhari(50f));
        bestChefs.setForeground(new Color(255, 234, 199));
        bestChefs.setPreferredSize(new Dimension(530, 80));
        bestChefs.setHorizontalAlignment(JTextField.CENTER);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.insets = new Insets(34, 0, 20, 0);
        add(bestChefs, gbc);

        String[] columns = {"Rank", "Chef name", "Score"};

        leaderboardModel = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        leaderboardTable = new JTable(leaderboardModel);
        styleTable(leaderboardTable);

        JScrollPane scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setPreferredSize(new Dimension(1300, 800));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0, 0)));

        gbc.gridy = 1;
        gbc.insets = new Insets(20, 0, 0, 0);
        add(scrollPane, gbc);

        backBtn.setPreferredSize(new Dimension(120, 60));
        backBtn.setBorder(BorderFactory.createLineBorder(new Color(86, 0, 0), 3));
        backBtn.setFont(FontLoader.loadBukhari(30f));
        backBtn.addActionListener(e -> mainFrame.showPanel("MENU"));

        gbc.gridy = 2;
        gbc.insets = new Insets(34, 0, 20, 1605);
        add(backBtn, gbc);
    }

    public void refreshTable() {
        leaderboardModel.setRowCount(0);    //reseting table

        DatabaseHelper db = new DatabaseHelper();       //get data
        ArrayList<String[]> scores = db.showPlayer();

        //adding data to leaderboard
        int rank = 1;
        for (String[] row : scores) {
            // row[0] is Name, row[1] is Score
            leaderboardModel.addRow(new Object[]{ "#" + rank, row[0], row[1] });
            rank++;
        }
    }

    private void styleTable(JTable table) {
        //sizing
        table.setFont(FontLoader.loadBukhari(40f));
        table.setRowHeight(70);
        table.getTableHeader().setFont(FontLoader.loadBukhari(55));

        //settings for a static table
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.setRowSelectionAllowed(false);
        table.setColumnSelectionAllowed(false);
        table.setCellSelectionEnabled(false);
        table.setFocusable(false);
        table.setEnabled(false);
        table.setFocusable(false);
        table.setRowSelectionAllowed(false);

        //table style
        table.setBackground(new Color(0, 0, 0, 120));
        table.setForeground(Color.WHITE);
        table.setShowGrid(false);
        table.setBorder(BorderFactory.createLineBorder(new Color(252, 82, 155), 3));

        //table header style
        table.getTableHeader().setBackground(new Color(244, 124, 78));
        table.getTableHeader().setForeground(new Color(86, 0, 0));
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(252, 82, 155), 5));

        //so cell contents are alligned to center
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }

}
