package model;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String illness;

    // Parameterized Constructor
    public Patient(int patientId, String name, int age, String illness) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.illness = illness;
    }

    // Getter Methods
    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getIllness() {
        return illness;
    }
}