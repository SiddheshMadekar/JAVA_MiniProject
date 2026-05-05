import javax.swing.*;
import java.awt.event.*;

public class AdminHome extends JFrame implements ActionListener {

    JLabel title;
    JButton viewBtn, logoutBtn;

    public AdminHome() {
        setTitle("Admin Dashboard");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("Welcome Admin");
        title.setBounds(130, 30, 200, 30);
        add(title);

        viewBtn = new JButton("View Complaints");
        viewBtn.setBounds(100, 100, 200, 40);
        add(viewBtn);

        logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(100, 160, 200, 40);
        add(logoutBtn);

        viewBtn.addActionListener(this);
        logoutBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == viewBtn) {
            new ViewComplaintStatus(); // open complaint table
        }

        if (e.getSource() == logoutBtn) {
            new LoginPage(); // go back to login
            dispose(); // close current window
        }
    }

    public static void main(String[] args) {
        new AdminHome();
    }
}