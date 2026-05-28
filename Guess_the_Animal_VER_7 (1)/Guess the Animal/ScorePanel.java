import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;

public class ScorePanel extends JPanel {

    private JLabel scoreLabel;
    private JLabel playerNameLabel;
    private ScoreManager scoreManager;

    public ScorePanel(ScoreManager scoreManager, Runnable onRestart) {
        this.scoreManager = scoreManager;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.BLACK);
        setBorder(new EmptyBorder(60, 40, 60, 40));
    

        JLabel title = new JLabel("Quiz Complete!");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        playerNameLabel = new JLabel();
        playerNameLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        playerNameLabel.setForeground(new Color(180, 180, 180));
        playerNameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        scoreLabel = new JLabel();
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(new Color(46, 200, 120));
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton restartBtn = new JButton("Play Again");
        restartBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        restartBtn.setFont(new Font("Arial", Font.BOLD, 16));
        restartBtn.setBackground(new Color(46, 139, 87));
        restartBtn.setForeground(Color.WHITE);
        restartBtn.setFocusPainted(false);
        restartBtn.setMaximumSize(new Dimension(180, 46));
        restartBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        restartBtn.setBorder(BorderFactory.createLineBorder(new Color(34, 100, 64), 2));
        restartBtn.addActionListener(e -> onRestart.run());

        add(Box.createVerticalGlue());
        add(title);
        add(Box.createVerticalStrut(16));
        add(playerNameLabel);
        add(Box.createVerticalStrut(8));
        add(scoreLabel);
        add(Box.createVerticalStrut(30));
        add(restartBtn);
        add(Box.createVerticalGlue());
    }

    public void refresh(String playerName, int score, int total) {
        playerNameLabel.setText("Player: " + playerName);
        scoreLabel.setText("Score " + score + " out of " + total);
        try {
            scoreManager.saveScore(playerName, score, total);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save score: " + ex.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    
}
