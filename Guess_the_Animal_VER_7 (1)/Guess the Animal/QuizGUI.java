import javax.swing.*;
import java.awt.*;

public class QuizGUI extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private ScoreManager scoreManager;
    private int score;
    private String playerName;

    private static final String CARD_OPEN = "OPEN";
    private static final String CARD_Q1 = "Q1";
    private static final String CARD_Q2 = "Q2";
    private static final String CARD_Q3 = "Q3";
    private static final String CARD_Q4 = "Q4";
    private static final String CARD_Q5 = "Q5";
    private static final String CARD_SCORE = "SCORE";

    private ScorePanel scorePanel;
    private QuestionPanel1 q1;
    private QuestionPanel2 q2;
    private QuestionPanel3 q3;
    private QuestionPanel4 q4;
    private QuestionPanel5 q5;

    public QuizGUI() {
        scoreManager = new ScoreManager();

        setTitle("Wildlife Quiz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        buildPanels();

        add(mainPanel);
        cardLayout.show(mainPanel, CARD_OPEN);
        setVisible(true);
    }

    private void buildPanels() {
        score = 0;

        scorePanel = new ScorePanel(scoreManager, this::restartGame);

        q5 = new QuestionPanel5(() -> {
            if (q5.isAnsweredCorrectly()) score++;
            scorePanel.refresh(playerName, score, 5);
            cardLayout.show(mainPanel, CARD_SCORE);
        });

        q4 = new QuestionPanel4(() -> {
            if (q4.isAnsweredCorrectly()) score++;
            cardLayout.show(mainPanel, CARD_Q5);
        });

        q3 = new QuestionPanel3(() -> {
            if (q3.isAnsweredCorrectly()) score++;
            cardLayout.show(mainPanel, CARD_Q4);
        });

        q2 = new QuestionPanel2(() -> {
            if (q2.isAnsweredCorrectly()) score++;
            cardLayout.show(mainPanel, CARD_Q3);
        });

        q1 = new QuestionPanel1(() -> {
            if (q1.isAnsweredCorrectly()) score++;
            cardLayout.show(mainPanel, CARD_Q2);
        });

        OpenPanel openPanel = new OpenPanel(name -> {
            playerName = name;
            cardLayout.show(mainPanel, CARD_Q1);
        }, scoreManager);

        mainPanel.add(openPanel, CARD_OPEN);
        mainPanel.add(q1, CARD_Q1);
        mainPanel.add(q2, CARD_Q2);
        mainPanel.add(q3, CARD_Q3);
        mainPanel.add(q4, CARD_Q4);
        mainPanel.add(q5, CARD_Q5);
        mainPanel.add(scorePanel, CARD_SCORE);
    }

    private void restartGame() {
        mainPanel.removeAll();
        buildPanels();
        mainPanel.revalidate();
        mainPanel.repaint();
        cardLayout.show(mainPanel, CARD_OPEN);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(QuizGUI::new);
    }
}
