package dao;

import config.DBConnection;
import model.Rating;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RatingDAO {

    public boolean addRating(Rating rating) {

        String query =
                "INSERT INTO ratings(patient_id, hospital_id, rating, review) VALUES (?, ?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setInt(1, rating.getPatientId());
            pst.setInt(2, rating.getHospitalId());
            pst.setInt(3, rating.getRating());
            pst.setString(4, rating.getReview());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public void viewRatings() {

        String query = "SELECT * FROM ratings";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== RATINGS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getInt("patient_id") + " | " +
                                rs.getInt("hospital_id") + " | " +
                                rs.getInt("rating") + " | " +
                                rs.getString("review")
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}