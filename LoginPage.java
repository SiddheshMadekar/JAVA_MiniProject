import java.awt.event.*;
import javax.swing.*;

public class LoginPage extends JFrame implements ActionListener {

    JLabel title, userLabel, passLabel, roleLabel;
    JTextField userField;
    JPasswordField passField;
    JComboBox<String> roleBox;
    JButton loginBtn;

    public LoginPage() {
        setTitle("Login Page");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title = new JLabel("Login System");
        title.setBounds(140, 20, 200, 30);
        add(title);

        roleLabel = new JLabel("Login As:");
        roleLabel.setBounds(50, 70, 100, 25);
        add(roleLabel);

        String roles[] = {"User", "Admin"};
        roleBox = new JComboBox<>(roles);
        roleBox.setBounds(150, 70, 150, 25);
        add(roleBox);

        userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 110, 100, 25);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150, 110, 150, 25);
        add(userField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 150, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 150, 150, 25);
        add(passField);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 200, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String role = roleBox.getSelectedItem().toString();
        String username = userField.getText();
        String password = new String(passField.getPassword());

        if (role.equals("User")) {
            if (username.equals("Siddhesh") && password.equals("67")) {
                JOptionPane.showMessageDialog(this, "User Login Successful");
                new ComplaintForm(username); // ✅ FIXED
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid User Credentials");
            }
        }

        if (role.equals("Admin")) {
            if (username.equals("Admin") && password.equals("67")) {
                JOptionPane.showMessageDialog(this, "Admin Login Successful");
                new AdminHome();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
            }
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}