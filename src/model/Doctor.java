package model;

public class Doctor extends Person {
    private int hospitalId;
    private String specialization;

    public Doctor() {
    }

    public Doctor(int id,
                  String name,
                  String specialization,
                  int hospitalId) {

        super(id, name);

        this.specialization = specialization;
        this.hospitalId = hospitalId;
    }

    @Override
    public void displayDetails() {
        System.out.println("Doctor ID: " + id);
        System.out.println("Doctor Name: " + name);
        System.out.println("Specialization: " + specialization);
        System.out.println("Hospital ID: " + hospitalId);
    }

    public String getSpecialization() {
        return specialization;
    }
    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}