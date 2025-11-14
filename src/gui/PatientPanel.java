package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class PatientPanel extends JPanel {
    private JTextField name, age, gender, contact, address;
    private JTextArea display;

    public PatientPanel(JFrame parent) {
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; form.add(new JLabel("Name:"), gbc);
        name = new JTextField(20); gbc.gridx = 1; form.add(name, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(new JLabel("Age:"), gbc);
        age = new JTextField(5); gbc.gridx = 1; form.add(age, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(new JLabel("Gender:"), gbc);
        gender = new JTextField(10); gbc.gridx = 1; form.add(gender, gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(new JLabel("Contact:"), gbc);
        contact = new JTextField(15); gbc.gridx = 1; form.add(contact, gbc);

        gbc.gridx = 0; gbc.gridy = 4; form.add(new JLabel("Address:"), gbc);
        address = new JTextField(30); gbc.gridx = 1; form.add(address, gbc);

        JButton addBtn = new JButton("Add Patient");
        JButton viewBtn = new JButton("View Patients");
        gbc.gridx = 0; gbc.gridy = 5; form.add(addBtn, gbc);
        gbc.gridx = 1; gbc.gridy = 5; form.add(viewBtn, gbc);

        add(form, BorderLayout.NORTH);

        display = new JTextArea();
        display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addPatient());
        viewBtn.addActionListener(e -> viewPatients());
    }

    private void addPatient() {
        String sql = "INSERT INTO Patients (name, age, gender, contact, address) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.getText().trim());
            ps.setInt(2, Integer.parseInt(age.getText().trim()));
            ps.setString(3, gender.getText().trim());
            ps.setString(4, contact.getText().trim());
            ps.setString(5, address.getText().trim());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Patient added successfully!");

            // clear fields
            name.setText(""); age.setText(""); gender.setText(""); contact.setText(""); address.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void viewPatients() {
        String sql = "SELECT * FROM Patients ORDER BY patient_id DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-5s %-8s %-15s %s\n","ID","Name","Age","Gender","Contact","Address"));
            sb.append("--------------------------------------------------------------------------------\n");
            while (rs.next()) {
                sb.append(String.format("%-5d %-20s %-5d %-8s %-15s %s\n",
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("contact"),
                        rs.getString("address")
                ));
            }
            display.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
