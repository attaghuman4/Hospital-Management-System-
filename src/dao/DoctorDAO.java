package dao;

import config.DBConnection;
import model.Doctor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DoctorDAO {

    public boolean addDoctor(Doctor doctor) {

        String query =
                "INSERT INTO doctors(name, specialization, hospital_id) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setString(1, doctor.getName());
            pst.setString(2, doctor.getSpecialization());

            //  hospital id
            pst.setInt(3, doctor.getHospitalId());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public void viewDoctors() {

        String query = "SELECT * FROM doctors";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== DOCTORS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("specialization")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public boolean deleteDoctor(int id) {

        String query =
                "DELETE FROM doctors WHERE id=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}