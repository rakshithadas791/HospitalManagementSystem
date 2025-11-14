package src.gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import db.DBConnection;

public class AppointmentPanel extends JPanel {
    private JTextField patientId, doctorId, date, time, status;
    private JTextArea display;

    public AppointmentPanel(JFrame parent) {
        setLayout(new BorderLayout(10,10));

        JPanel form = new JPanel(new GridLayout(6,2,8,8));
        form.add(new JLabel("Patient ID:")); patientId = new JTextField(); form.add(patientId);
        form.add(new JLabel("Doctor ID:")); doctorId = new JTextField(); form.add(doctorId);
        form.add(new JLabel("Date (YYYY-MM-DD):")); date = new JTextField(); form.add(date);
        form.add(new JLabel("Time (HH:MM:SS):")); time = new JTextField(); form.add(time);
        form.add(new JLabel("Status:")); status = new JTextField("Scheduled"); form.add(status);

        JButton addBtn = new JButton("Add Appointment");
        JButton viewBtn = new JButton("View Appointments");
        form.add(addBtn); form.add(viewBtn);

        add(form, BorderLayout.NORTH);
        display = new JTextArea(); display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        addBtn.addActionListener(e -> addAppointment());
        viewBtn.addActionListener(e -> viewAppointments());
    }

    private void addAppointment() {
        String sql = "INSERT INTO Appointments (patient_id, doctor_id, date, time, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(patientId.getText().trim()));
            ps.setInt(2, Integer.parseInt(doctorId.getText().trim()));
            ps.setDate(3, Date.valueOf(date.getText().trim()));
            ps.setTime(4, Time.valueOf(time.getText().trim()));
            ps.setString(5, status.getText().trim());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Appointment added successfully!");
            patientId.setText(""); doctorId.setText(""); date.setText(""); time.setText(""); status.setText("Scheduled");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void viewAppointments() {
        String sql = "SELECT a.appt_id, p.name AS patient, d.name AS doctor, a.date, a.time, a.status " +
                     "FROM Appointments a LEFT JOIN Patients p ON a.patient_id = p.patient_id " +
                     "LEFT JOIN Doctors d ON a.doctor_id = d.doctor_id ORDER BY a.date, a.time";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-20s %-12s %-10s %s\n","ID","Patient","Doctor","Date","Time","Status"));
            sb.append("-------------------------------------------------------------------------------\n");
            while (rs.next()) {
                sb.append(String.format("%-5d %-20s %-20s %-12s %-10s %s\n",
                        rs.getInt("appt_id"),
                        rs.getString("patient"),
                        rs.getString("doctor"),
                        rs.getDate("date").toString(),
                        rs.getTime("time").toString(),
                        rs.getString("status")
                ));
            }
            display.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
