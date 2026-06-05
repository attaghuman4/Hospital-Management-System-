package dao;

import config.DBConnection;
import model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    public boolean addPatient(Patient patient) {

        String query =
                "INSERT INTO patients(name, age, gender) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setString(1, patient.getName());
            pst.setInt(2, patient.getAge());
            pst.setString(3, patient.getGender());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public void viewPatients() {

        String query = "SELECT * FROM patients";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== PATIENTS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("gender")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean deletePatient(int id) {

        String query =
                "DELETE FROM patients WHERE id=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePatient(Patient patient) {

        String query =
                "UPDATE patients SET name=?, age=?, gender=? WHERE id=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setString(1, patient.getName());
            pst.setInt(2, patient.getAge());
            pst.setString(3, patient.getGender());
            pst.setInt(4, patient.getId());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}