package models;

public class Progress {
    private String username;
    private int score;

    public Progress(String username) {
        this.username = username;
        this.score = 0;
    }

    public void updateScore(int points) {
        score += points;
    }

    public void showProgress() {
        System.out.println("User: " + username + " | Score: " + score);
    }

    public int getScore() { return score; }
}

