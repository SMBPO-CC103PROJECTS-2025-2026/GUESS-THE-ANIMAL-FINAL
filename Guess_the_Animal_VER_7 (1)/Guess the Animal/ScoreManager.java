import java.io.*;
import java.util.*;

public class ScoreManager {

    private static final String FILE_NAME = "scores.txt";

    public void saveScore(String playerName, int score, int total) throws IOException {
        int gameNumber = getGameCount() + 1;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write("Game " + gameNumber + ": Player " + playerName + " Score " + score + " out of " + total);
            writer.newLine();
        }
    }

    public List<String> loadScores() {
        List<String> scores = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return scores;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(line);
            }
        } catch (IOException e) {
            // return whatever we have
        }
        return scores;
    }

    private int getGameCount() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) return 0;
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            while (reader.readLine() != null) count++;
        }
        return count;
    }
}
