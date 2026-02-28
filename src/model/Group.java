package model;

public class Group {
    private int groupId;
    private String code;
    private int programId;
    private int periodId;
    private String shift; // Jornada

    public Group() {}

    public Group(int groupId, String code, int programId, int periodId, String shift) {
        this.groupId = groupId;
        this.code = code;
        this.programId = programId;
        this.periodId = periodId;
        this.shift = shift;
    }

    // Getters y Setters...
}