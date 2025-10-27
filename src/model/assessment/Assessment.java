package model.assessment;

public abstract class Assessment {
    protected static final double MINIMUM_SCORE = 0.0;
    protected static final double MAXIMUM_SCORE = 100.0;

    protected String courseCode;
    protected double score;

    public Assessment(String courseCode) {
        this.courseCode = courseCode;
        this.score = MINIMUM_SCORE;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < MINIMUM_SCORE || score > MAXIMUM_SCORE) {
            throw new IllegalArgumentException("Nilai harus 0-100");
        }
        this.score = score;
    }
}
