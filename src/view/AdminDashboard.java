package view;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {

        setTitle("Admin Dashboard");

        setSize(500, 400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridLayout(6, 1, 10, 10));

        JButton hospitalButton =
                new JButton("Manage Hospitals");

        hospitalButton.addActionListener(e ->
                new HospitalFrame());

        JButton doctorButton =
                new JButton("Manage Doctors");

        JButton patientButton =
                new JButton("Manage Patients");

        JButton appointmentButton =
                new JButton("Appointments");

        JButton ratingButton =
                new JButton("Ratings");

        JButton logoutButton =
                new JButton("Logout");

        add(hospitalButton);
        add(doctorButton);
        add(patientButton);
        add(appointmentButton);
        add(ratingButton);
        add(logoutButton);

        setVisible(true);
    }
}