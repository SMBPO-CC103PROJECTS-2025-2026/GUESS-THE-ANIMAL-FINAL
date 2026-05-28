import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;

import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;

public class QuestionPanel2 extends JPanel {

    private JLabel feedbackLabel;
    private JButton[] choiceButtons;
    private JButton nextButton;
    private boolean answered;
    private boolean answeredCorrectly;
    private final String[] choices = {"Armadillo", "Anteater", "Pangolin", "Porcupine"};
    private final int correctIndex = 2;
    private final String imagePath = "/Images/pangolin.jpeg";

    public QuestionPanel2(Runnable onNext) {
        answered = false;
        answeredCorrectly = false;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        setBorder(new EmptyBorder(16, 24, 16, 24));

        feedbackLabel = new JLabel(" ");
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 20));
        feedbackLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        feedbackLabel.setForeground(Color.WHITE);

        JLabel imageLabel = new JLabel();
        imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        imageLabel.setMaximumSize(new Dimension(500, 300));
        try {
            InputStream is = getClass().getResourceAsStream(imagePath);
            if (is == null) throw new IOException("Resource not found: " + imagePath);
            BufferedImage img = ImageIO.read(is);
            imageLabel.setIcon(new ImageIcon(img.getScaledInstance(500, 300, Image.SCALE_SMOOTH)));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not load image: " + imagePath, "Image Error", JOptionPane.ERROR_MESSAGE);
        }

        JLabel questionLabel = new JLabel("Which animal is this?");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionLabel.setForeground(Color.black);
        questionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        choiceButtons = new JButton[4];
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setOpaque(false);
        buttonPanel.setMaximumSize(new Dimension(500, 130));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            choiceButtons[i] = new JButton(choices[i]);
            choiceButtons[i].setFont(new Font("Arial", Font.PLAIN, 15));
            choiceButtons[i].setBackground(new Color(60, 60, 60));
            choiceButtons[i].setForeground(Color.WHITE);
            choiceButtons[i].setFocusPainted(false);
            choiceButtons[i].setBorder(BorderFactory.createLineBorder(new Color(90, 90, 90), 1));
            choiceButtons[i].setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            choiceButtons[i].addActionListener(e -> handleAnswer(idx));
            buttonPanel.add(choiceButtons[i]);
        }

        nextButton = new JButton("Next →");
        nextButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        nextButton.setBackground(new Color(70, 70, 70));
        nextButton.setForeground(new Color(150, 150, 150));
        nextButton.setFocusPainted(false);
        nextButton.setBorder(BorderFactory.createLineBorder(new Color(90, 90, 90), 1));
        nextButton.setEnabled(false);
        nextButton.setMaximumSize(new Dimension(160, 44));
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        nextButton.addActionListener(e -> onNext.run());

        add(feedbackLabel);
        add(Box.createVerticalStrut(8));
        add(imageLabel);
        add(Box.createVerticalStrut(12));
        add(questionLabel);
        add(Box.createVerticalStrut(14));
        add(buttonPanel);
        add(Box.createVerticalStrut(14));
        add(nextButton);
    }

    private void handleAnswer(int selected) {
        if (answered) {
            JOptionPane.showMessageDialog(this, "You already answered this question!", "Hold on", JOptionPane.WARNING_MESSAGE);
            return;
        }
        answered = true;
        answeredCorrectly = (selected == correctIndex);

        for (int i = 0; i < 4; i++) choiceButtons[i].setEnabled(false);
        choiceButtons[correctIndex].setBackground(new Color(46, 139, 87));

        if (!answeredCorrectly) {
            choiceButtons[selected].setBackground(new Color(180, 40, 40));
            feedbackLabel.setText(" Wrong!");
            feedbackLabel.setForeground(new Color(220, 80, 80));
        } else {
            feedbackLabel.setText(" Correct!");
            feedbackLabel.setForeground(new Color(46, 200, 120));
        }

        nextButton.setEnabled(true);
        nextButton.setBackground(new Color(46, 139, 87));
        nextButton.setForeground(Color.WHITE);
    }

    public boolean isAnsweredCorrectly() { return answeredCorrectly; }
    public boolean isAnswered() { return answered; }


    @Override
    public void paintComponent(Graphics g){
      super.paintComponent(g);
      try { java.io.InputStream bgIs = getClass().getResourceAsStream("/Images/zoo.jpeg"); if (bgIs != null) { BufferedImage bg = ImageIO.read(bgIs); g.drawImage(bg, 0, 0, getWidth(), getHeight(), this); } } catch (IOException e2) { /* ignore */ }
    }
}
