package model;

public class Patient extends Person {

    private int age;
    private String gender;

    public Patient() {
    }

    public Patient(int id, String name, int age, String gender) {
        super(id, name);
        this.age = age;
        this.gender = gender;
    }

    @Override
    public void displayDetails() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}