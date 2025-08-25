public class Scoreboard {
    private int score;

    public Scoreboard() {
        this.score = 0;
    }

    public void incrementScore() {
        score += 10;
    }

    public void deductScore() {
        score -= 5;
    }

    public int getScore() {
        return score;
    }
}