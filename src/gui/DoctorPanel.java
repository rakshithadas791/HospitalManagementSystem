package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
public class DoctorPanel extends JPanel {
    private JTextField name, specialization, contact, shift;
    private JTextArea display;

    public DoctorPanel(JFrame parent) {
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(5,2,8,8));
        form.add(new JLabel("Name:")); name = new JTextField(); form.add(name);
        form.add(new JLabel("Specialization:")); specialization = new JTextField(); form.add(specialization);
        form.add(new JLabel("Contact:")); contact = new JTextField(); form.add(contact);
        form.add(new JLabel("Shift Time:")); shift = new JTextField(); form.add(shift);

        JButton addBtn = new JButton("Add Doctor");
        JButton viewBtn = new JButton("View Doctors");
        form.add(addBtn); form.add(viewBtn);

        add(form, BorderLayout.NORTH);

        display = new JTextArea(); display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addDoctor());
        viewBtn.addActionListener(e -> viewDoctors());
    }

    private void addDoctor() {
        String sql = "INSERT INTO Doctors (name, specialization, contact, shift_time) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.getText().trim());
            ps.setString(2, specialization.getText().trim());
            ps.setString(3, contact.getText().trim());
            ps.setString(4, shift.getText().trim());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor added successfully!");
            name.setText(""); specialization.setText(""); contact.setText(""); shift.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void viewDoctors() {
        String sql = "SELECT * FROM Doctors ORDER BY doctor_id DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-20s %-15s %s\n","ID","Name","Specialization","Contact","Shift"));
            sb.append("-------------------------------------------------------------------------------\n");
            while (rs.next()) {
                sb.append(String.format("%-5d %-20s %-20s %-15s %s\n",
                        rs.getInt("doctor_id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getString("contact"),
                        rs.getString("shift_time")
                ));
            }
            display.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
