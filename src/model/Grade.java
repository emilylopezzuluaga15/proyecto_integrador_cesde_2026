package model;

public class Grade {
    private int gradeId;
    private int groupSubjectId;
    private int studentId;
    private double finalScore;
    private String observation;

    public Grade() {}

    public Grade(int gradeId, int groupSubjectId, int studentId, double finalScore, String observation) {
        this.gradeId = gradeId;
        this.groupSubjectId = groupSubjectId;
        this.studentId = studentId;
        this.finalScore = finalScore;
        this.observation = observation;
    }

    // Getters y Setters...
}
