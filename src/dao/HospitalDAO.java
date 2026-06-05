package dao;

import config.DBConnection;
import model.Hospital;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class HospitalDAO {

    public boolean addHospital(Hospital hospital) {

        String query =
                "INSERT INTO hospitals(name, location, rating) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setString(1, hospital.getName());
            pst.setString(2, hospital.getLocation());
            pst.setDouble(3, hospital.getRating());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
    public void viewHospitals() {

        String query = "SELECT * FROM hospitals";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            var rs = pst.executeQuery();

            System.out.println("\n===== HOSPITAL LIST =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("location") + " | " +
                                rs.getDouble("rating")
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    public boolean deleteHospital(int id) {

        String query =
                "DELETE FROM hospitals WHERE id=?";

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
    public boolean updateHospital(Hospital hospital) {

        String query =
                "UPDATE hospitals SET name=?, location=?, rating=? WHERE id=?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setString(1, hospital.getName());
            pst.setString(2, hospital.getLocation());
            pst.setDouble(3, hospital.getRating());
            pst.setInt(4, hospital.getId());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}