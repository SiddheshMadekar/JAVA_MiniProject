import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ComplaintForm extends JFrame implements ActionListener {

    String currentUser;

    JLabel title, typeLabel, descLabel, locLabel;
    JTextField locField, customField;
    JComboBox<String> typeBox, otherBox;
    JTextArea descArea;

    JButton submitBtn, logoutBtn, statusBtn;

    public ComplaintForm(String user) {

        this.currentUser = user;

        setTitle("Complaint Registration");
        setSize(500, 500);
        setLayout(null);

        title = new JLabel("Register Complaint");
        title.setBounds(170, 10, 200, 30);
        add(title);

        typeLabel = new JLabel("Type:");
        typeLabel.setBounds(50, 60, 120, 25);
        add(typeLabel);

        String types[] = {"Streetlight", "Water", "Garbage", "Other"};
        typeBox = new JComboBox<>(types);
        typeBox.setBounds(200, 60, 200, 25);
        add(typeBox);

        descLabel = new JLabel("Description:");
        descLabel.setBounds(50, 100, 120, 25);
        add(descLabel);

        descArea = new JTextArea();
        descArea.setBounds(200, 100, 200, 60);
        add(descArea);

        locLabel = new JLabel("Location:");
        locLabel.setBounds(50, 180, 120, 25);
        add(locLabel);

        locField = new JTextField();
        locField.setBounds(200, 180, 200, 25);
        add(locField);

        submitBtn = new JButton("Submit");
        submitBtn.setBounds(120, 250, 120, 30);
        add(submitBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(260, 250, 120, 30);
        add(logoutBtn);

        statusBtn = new JButton("Track Status");
        statusBtn.setBounds(180, 300, 150, 30);
        add(statusBtn);

        submitBtn.addActionListener(this);
        logoutBtn.addActionListener(this);
        statusBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == logoutBtn) {
            new LoginPage();
            dispose();
            return;
        }

        if (e.getSource() == statusBtn) {
            new UserComplaintStatus(currentUser); // ✅ FIXED
        }

        if (e.getSource() == submitBtn) {

            String name = currentUser; // ✅ FIXED
            String type = typeBox.getSelectedItem().toString();
            String desc = descArea.getText();
            String location = locField.getText();

            if (desc.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            String status = "Pending";
            String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
            String time = new SimpleDateFormat("hh:mm a").format(new Date());

            try {
                FileWriter fw = new FileWriter("complaints.txt", true);

                fw.write(name + "|" + type + "|" + desc + "|" + location + "|" +
                        status + "|" + date + "|" + time + "\n");

                fw.close();

                JOptionPane.showMessageDialog(this, "Complaint Submitted!");

                descArea.setText("");
                locField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error!");
            }
        }
    }
}