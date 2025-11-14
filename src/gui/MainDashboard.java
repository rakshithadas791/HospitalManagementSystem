package gui;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    public MainDashboard() {
        setTitle("🏥 Hospital Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu patientMenu = new JMenu("Patients");
        JMenu doctorMenu = new JMenu("Doctors");
        JMenu apptMenu = new JMenu("Appointments");
        JMenu treatMenu = new JMenu("Treatments");
        JMenu billMenu = new JMenu("Billing");

        menuBar.add(patientMenu);
        menuBar.add(doctorMenu);
        menuBar.add(apptMenu);
        menuBar.add(treatMenu);
        menuBar.add(billMenu);

        setJMenuBar(menuBar);

        // Content area
        getContentPane().setLayout(new BorderLayout());

        // Menu actions
        JMenuItem m1 = new JMenuItem("Manage Patients");
        m1.addActionListener(e -> switchPanel(new PatientPanel(this)));
        patientMenu.add(m1);

        JMenuItem m2 = new JMenuItem("Manage Doctors");
        m2.addActionListener(e -> switchPanel(new DoctorPanel(this)));
        doctorMenu.add(m2);

        JMenuItem m3 = new JMenuItem("Manage Appointments");
        m3.addActionListener(e -> switchPanel(new AppointmentPanel(this)));
        apptMenu.add(m3);

        JMenuItem m4 = new JMenuItem("Manage Treatments");
        m4.addActionListener(e -> switchPanel(new TreatmentPanel(this)));
        treatMenu.add(m4);

        JMenuItem m5 = new JMenuItem("View Billing");
        m5.addActionListener(e -> switchPanel(new BillingPanel(this)));
        billMenu.add(m5);

        // default panel
        switchPanel(new PatientPanel(this));

        setVisible(true);
    }

    private void switchPanel(JPanel panel) {
        getContentPane().removeAll();
        getContentPane().add(panel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }
}
