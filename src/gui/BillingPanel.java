package gui;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BillingPanel extends JPanel {
    private JTextArea display;
    private JTextField billIdField, statusField;

    public BillingPanel(JFrame parent) {
        setLayout(new BorderLayout(10,10));

        JPanel top = new JPanel(new GridLayout(2,3,8,8));
        top.add(new JLabel("Bill ID (to update):")); billIdField = new JTextField(); top.add(billIdField);
        top.add(new JLabel("New Status:")); statusField = new JTextField(); top.add(statusField);
        JButton updateBtn = new JButton("Update Status"); top.add(updateBtn);
        JButton viewBtn = new JButton("View Bills"); top.add(viewBtn);

        add(top, BorderLayout.NORTH);

        display = new JTextArea(); display.setEditable(false);
        add(new JScrollPane(display), BorderLayout.CENTER);

        updateBtn.addActionListener(e -> updateStatus());
        viewBtn.addActionListener(e -> viewBills());
    }

    private void viewBills() {
        String sql = "SELECT b.bill_id, p.name AS patient, b.amount, b.bill_date, b.payment_status " +
                     "FROM Billing b LEFT JOIN Patients p ON b.patient_id = p.patient_id ORDER BY b.bill_date DESC";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-10s %-12s %s\n","ID","Patient","Amount","Date","Status"));
            sb.append("------------------------------------------------------------------\n");
            while (rs.next()) {
                sb.append(String.format("%-5d %-20s %-10.2f %-12s %s\n",
                        rs.getInt("bill_id"),
                        rs.getString("patient"),
                        rs.getDouble("amount"),
                        rs.getDate("bill_date").toString(),
                        rs.getString("payment_status")
                ));
            }
            display.setText(sb.toString());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void updateStatus() {
        String sql = "UPDATE Billing SET payment_status = ? WHERE bill_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, statusField.getText().trim());
            ps.setInt(2, Integer.parseInt(billIdField.getText().trim()));
            int rows = ps.executeUpdate();
            JOptionPane.showMessageDialog(this, rows + " row(s) updated.");
            billIdField.setText(""); statusField.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
