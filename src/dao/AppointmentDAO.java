package dao;

import config.DBConnection;
import model.Appointment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AppointmentDAO {

    public boolean bookAppointment(Appointment appointment) {

        String query =
                "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            pst.setInt(1, appointment.getPatientId());
            pst.setInt(2, appointment.getDoctorId());

            pst.setDate(
                    3,
                    new java.sql.Date(
                            appointment.getAppointmentDate().getTime()
                    )
            );

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch(Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public void viewAppointments() {

        String query = "SELECT * FROM appointments";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement pst =
                    connection.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            System.out.println("\n===== APPOINTMENTS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getInt("patient_id") + " | " +
                                rs.getInt("doctor_id") + " | " +
                                rs.getDate("appointment_date")
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public boolean cancelAppointment(int id) {

        String query =
                "DELETE FROM appointments WHERE id=?";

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
}