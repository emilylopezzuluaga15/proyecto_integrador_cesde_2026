package model;

public class GroupSubject {
    private int groupSubjectId;
    private int groupId;
    private int subjectId;
    private int teacherId;

    public GroupSubject() {}

    public GroupSubject(int groupSubjectId, int groupId, int subjectId, int teacherId) {
        this.groupSubjectId = groupSubjectId;
        this.groupId = groupId;
        this.subjectId = subjectId;
        this.teacherId = teacherId;
    }

    // Getters y Setters (Alt + Insert en IntelliJ)
}
