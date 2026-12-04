package Bai2;

public class StudentGrade {
    private String name;
    private int score;

    public int getScore() {
        return score;
    }

    public boolean updateScore(int value) {
        if (value < 0 || value > 100)
            return false;
        score = value;
        return true;
    }

    public StudentGrade(String name) {
        this.name = name;
        this.score = 0;
    }

    public boolean isPassed() {
        return score >= 50 ? true : false;
    }
}
