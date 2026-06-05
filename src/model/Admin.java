package model;

public class Admin extends Person {

    public Admin() {
    }

    public Admin(int id, String name) {
        super(id, name);
    }

    @Override
    public void displayDetails() {
        System.out.println("Admin ID: " + id);
        System.out.println("Admin Name: " + name);
    }
}