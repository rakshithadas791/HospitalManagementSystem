package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TreatmentPanel extends JPanel {
    private JTextField patientId, diagnosis, prescription, date;
    private JTextArea display;

    public TreatmentPanel(JFrame parent) {
        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridLayout(5,2,8,8));
        form.add(new JLabel("Patient ID:")); patientId = new JTextField(); form.add(patientId);
        form.add(new JLabel("Diagnosis:")); diagnosis = new JTextField(); form.add(diagnosis);
        form.add(new JLabel("Prescription:")); prescription = new JTextField(); form.add(prescription);
        form.add(new JLabel("Date (YYYY-MM-DD):")); date = new JTextField(); form.add(date);

        JButton addBtn = new JButton("Add Treatment");
        JButton viewBtn = new JButton("View Treatments");
        form.add(addBtn); form.add(viewBtn);

        add(form, BorderLayout.NORTH);
        display = new JTextArea(); display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addTreatment());
        viewBtn.addActionListener(e -> viewTreatments());
    }

    private void addTreatment() {
        String sql = "INSERT INTO Treatments (patient_id, diagnosis, prescription, date) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(patientId.getText().trim()));
            ps.setString(2, diagnosis.getText().trim());
            ps.setString(3, prescription.getText().trim());
            ps.setDate(4, Date.valueOf(date.getText().trim()));

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Treatment added. Billing trigger should run automatically.");
            patientId.setText(""); diagnosis.setText(""); prescription.setText(""); date.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void viewTreatments() {
        String sql = "SELECT t.treat_id, p.name AS patient, t.diagnosis, t.prescription, t.date " +
                     "FROM Treatments t LEFT JOIN Patients p ON t.patient_id = p.patient_id ORDER BY t.date DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-20s %-20s %s\n","ID","Patient","Diagnosis","Prescription","Date"));
            sb.append("--------------------------------------------------------------------------------\n");
            while (rs.next()) {
                sb.append(String.format("%-5d %-20s %-20s %-20s %s\n",
                        rs.getInt("treat_id"),
                        rs.getString("patient"),
                        rs.getString("diagnosis"),
                        rs.getString("prescription"),
                        rs.getDate("date").toString()
                ));
            }
            display.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
