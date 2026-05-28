import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class OpenPanel extends JPanel {

    private JTextField nameField;

    public OpenPanel(java.util.function.Consumer<String> onStart, ScoreManager scoreManager) {
        setLayout(new BorderLayout());
        setOpaque(false);

        // Left side: title, name input, start button
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setOpaque(false);
        leftPanel.setBorder(new EmptyBorder(60, 40, 60, 20));

        JLabel title = new JLabel("Wildlife Quiz");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(Color.white);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Can you identify these animals?");
        subtitle.setFont(new Font("Arial", Font.BOLD, 16));
        subtitle.setForeground(Color.white);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel nameLabel = new JLabel("Enter your name:");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(Color.white);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField();
        nameField.setMaximumSize(new Dimension(200, 34));
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton startBtn = new JButton("Start Quiz");
        startBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        startBtn.setFont(new Font("Arial", Font.BOLD, 18));
        startBtn.setBackground(new Color(46, 139, 87));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFocusPainted(false);
        startBtn.setMaximumSize(new Dimension(200, 50));
        startBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        startBtn.setBorder(BorderFactory.createLineBorder(new Color(34, 100, 64), 2));
        startBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name to start.", "Name Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            onStart.accept(name);
        });

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(title);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(subtitle);
        leftPanel.add(Box.createVerticalStrut(30));
        leftPanel.add(nameLabel);
        leftPanel.add(Box.createVerticalStrut(8));
        leftPanel.add(nameField);
        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(startBtn);
        leftPanel.add(Box.createVerticalGlue());

        // Right side: leaderboard
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setOpaque(false);
        rightPanel.setBorder(new EmptyBorder(60, 20, 60, 40));

        JLabel lbTitle = new JLabel("Leaderboard");
        lbTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lbTitle.setForeground(new Color(46, 200, 120));
        lbTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea lbArea = new JTextArea(10, 20);
        lbArea.setFont(new Font("Arial", Font.PLAIN, 13));
        lbArea.setBackground(new Color(45, 45, 45));
        lbArea.setForeground(Color.WHITE);
        lbArea.setEditable(false);
        lbArea.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));

        List<String> scores = scoreManager.loadScores();
        if (scores.isEmpty()) {
            lbArea.setText("No scores yet.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (String s : scores) sb.append(s).append("\n");
            lbArea.setText(sb.toString());
        }

        JScrollPane scrollPane = new JScrollPane(lbArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(260, 400));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));

        rightPanel.add(Box.createVerticalGlue());
        rightPanel.add(lbTitle);
        rightPanel.add(Box.createVerticalStrut(10));
        rightPanel.add(scrollPane);
        rightPanel.add(Box.createVerticalGlue());

        add(leftPanel, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        try {
            java.io.InputStream bgIs = getClass().getResourceAsStream("/Images/zoo.jpeg");
            if (bgIs != null) {
                java.awt.image.BufferedImage bg = javax.imageio.ImageIO.read(bgIs);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        } catch (Exception e2) { /* ignore */ }
    }
}
