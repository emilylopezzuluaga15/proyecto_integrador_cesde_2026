package model;

public class Enrollment {

    private Student student;
    private Subject subject;
    private double grade;
    private boolean approved;

    public Enrollment(Student student, Subject subject, double grade) {
        this.student = student;
        this.subject = subject;
        this.grade = grade;
        this.approved = grade >= 3.0;
    }

    public Student getStudent() {
        return student;
    }

    public Subject getSubject() {
        return subject;
    }

    public double getGrade() {
        return grade;
    }

    public boolean isApproved() {
        return approved;
    }
}
