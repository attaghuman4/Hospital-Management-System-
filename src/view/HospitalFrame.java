package view;

import dao.HospitalDAO;
import model.Hospital;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HospitalFrame extends JFrame implements ActionListener {

    private JTextField nameField;
    private JTextField locationField;
    private JTextField ratingField;

    private JButton addButton;

    public HospitalFrame() {

        setTitle("Hospital Management");

        setSize(400, 300);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new GridLayout(4, 2, 10, 10));

        add(new JLabel("Hospital Name"));

        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Location"));

        locationField = new JTextField();
        add(locationField);

        add(new JLabel("Rating"));

        ratingField = new JTextField();
        add(ratingField);

        addButton = new JButton("Add Hospital");

        addButton.addActionListener(this);

        add(new JLabel());
        add(addButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            String name = nameField.getText();
            String location = locationField.getText();
            double rating =
                    Double.parseDouble(ratingField.getText());

            Hospital hospital =
                    new Hospital(
                            0,
                            name,
                            location,
                            rating
                    );

            HospitalDAO dao =
                    new HospitalDAO();

            if(dao.addHospital(hospital)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Hospital Added Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed To Add Hospital!"
                );
            }

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input!"
            );
        }
    }
}