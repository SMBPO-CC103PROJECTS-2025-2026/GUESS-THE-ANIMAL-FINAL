public class GameLogic {

    public static final String[][] QUESTIONS = {
        {
            "Which animal is this?",
            "Lemur", "Aye-aye", "Tarsier", "Slow loris",
            "1",
            "images/aye_aye.jpeg"
        },
        {
            "Which animal is this?",
            "Armadillo", "Anteater", "Pangolin", "Porcupine",
            "2",
            "images/pangolin.jpeg"
        },
        {
            "Which animal is this?",
            "Gecko", "Iguana", "Chameleon", "Komodo dragon",
            "2",
            "images/chameleon.jpeg"
        },
        {
            "Which animal is this?",
            "Beaver", "Capybara", "Otter", "Guinea pig",
            "1",
            "images/capybara.jpeg"
        },
        {
            "Which animal is this?",
            "Wombat", "Sloth", "Koala", "Red panda",
            "2",
            "images/koala.jpeg"
        }
    };

    private int score = 0;
    private int currentQuestion = 0;
    private boolean answered = false;

    public int getScore() { return score; }
    public int getCurrentQuestion() { return currentQuestion; }
    public int getTotalQuestions() { return QUESTIONS.length; }
    public boolean isAnswered() { return answered; }

    public String getQuestion() { return QUESTIONS[currentQuestion][0]; }
    public String getChoice(int i) { return QUESTIONS[currentQuestion][1 + i]; }
    public int getCorrectIndex() { return Integer.parseInt(QUESTIONS[currentQuestion][5]); }
    public String getImagePath() { return QUESTIONS[currentQuestion][6]; }

    public boolean checkAnswer(int selected) {
        if (answered) {
            throw new IllegalStateException("You already answered this question!");
        }
        answered = true;
        boolean correct = selected == getCorrectIndex();
        if (correct) score++;
        return correct;
    }

    public void nextQuestion() {
        currentQuestion++;
        answered = false;
    }
}