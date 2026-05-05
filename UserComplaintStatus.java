import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;

public class UserComplaintStatus extends JFrame {

    JTable table;
    DefaultTableModel model;

    public UserComplaintStatus(String username) {

        setTitle("My Complaint Status");
        setSize(800, 400);
        setLayout(null);

        String columns[] = {
            "Name", "Type", "Description", "Location",
            "Status", "Date", "Time"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 740, 300);
        add(sp);

        loadUserData(username);

        setVisible(true);
    }

    public void loadUserData(String username) {

        try {
            BufferedReader br = new BufferedReader(new FileReader("complaints.txt"));
            String line;

            while ((line = br.readLine()) != null) {

                // ✅ IMPORTANT FIX (use |)
                String data[] = line.split("\\|");

                if (data[0].equalsIgnoreCase(username)) {
                    model.addRow(data);
                }
            }

            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No data found!");
        }
    }
}