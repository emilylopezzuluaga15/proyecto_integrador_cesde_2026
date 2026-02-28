package model;

public class Teacher {
    private int teacherId;
    private int userId;
    private String code;
    private String documentNumber;
    private String firstName;
    private String lastName;
    private String status;

    public Teacher() {}

    public Teacher(int teacherId, int userId, String code, String documentNumber, String firstName, String lastName, String status) {
        this.teacherId = teacherId;
        this.userId = userId;
        this.code = code;
        this.documentNumber = documentNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.status = status;
    }

    // Getters y Setters... (Generar en IntelliJ con Alt+Insert)
}