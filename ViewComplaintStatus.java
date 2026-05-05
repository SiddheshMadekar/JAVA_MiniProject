import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;

public class ViewComplaintStatus extends JFrame implements ActionListener {

    JTable table;
    DefaultTableModel model;
    JTextField searchField;
    JButton searchBtn, refreshBtn, deleteBtn, editBtn;

    public ViewComplaintStatus() {
        setTitle("Complaint Management");
        setSize(900, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String columns[] = {
            "Name", "Type", "Description", "Location",
            "Status", "Date", "Time"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 80, 850, 300);
        add(sp);

        searchField = new JTextField();
        searchField.setBounds(20, 20, 200, 30);
        add(searchField);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(230, 20, 100, 30);
        add(searchBtn);

        refreshBtn = new JButton("Refresh");
        refreshBtn.setBounds(340, 20, 100, 30);
        add(refreshBtn);

        editBtn = new JButton("Update Status");
        editBtn.setBounds(460, 20, 150, 30);
        add(editBtn);

        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(620, 20, 100, 30);
        add(deleteBtn);

        searchBtn.addActionListener(this);
        refreshBtn.addActionListener(this);
        editBtn.addActionListener(this);
        deleteBtn.addActionListener(this);

        loadData();

        setVisible(true);
    }

    public void loadData() {
        model.setRowCount(0);

        try {
            BufferedReader br = new BufferedReader(new FileReader("complaints.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                model.addRow(line.split("\\|")); // ✅ FIXED
            }

            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "No data found!");
        }
    }

    public void saveToFile() {
        try {
            FileWriter fw = new FileWriter("complaints.txt");

            for (int i = 0; i < model.getRowCount(); i++) {
                for (int j = 0; j < model.getColumnCount(); j++) {
                    fw.write(model.getValueAt(i, j).toString());

                    if (j != model.getColumnCount() - 1) {
                        fw.write("|"); // ✅ FIXED
                    }
                }
                fw.write("\n");
            }

            fw.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving data!");
        }
    }

    public void searchData(String name) {
        model.setRowCount(0);

        try {
            BufferedReader br = new BufferedReader(new FileReader("complaints.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String data[] = line.split("\\|"); // ✅ FIXED

                if (data[0].equalsIgnoreCase(name)) {
                    model.addRow(data);
                }
            }

            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error searching!");
        }
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchBtn) {
            String name = searchField.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter name!");
            } else {
                searchData(name);
            }
        }

        if (e.getSource() == refreshBtn) {
            searchField.setText("");
            loadData();
        }

        if (e.getSource() == deleteBtn) {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
            } else {
                model.removeRow(row);
                saveToFile();
                JOptionPane.showMessageDialog(this, "Deleted Successfully!");
            }
        }

        if (e.getSource() == editBtn) {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a row first!");
            } else {

                String[] options = {"Pending", "In Progress", "Resolved"};

                String status = (String) JOptionPane.showInputDialog(
                        this,
                        "Select Status:",
                        "Update Status",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]
                );

                if (status != null) {
                    model.setValueAt(status, row, 4);
                    saveToFile();
                    JOptionPane.showMessageDialog(this, "Status Updated!");
                }
            }
        }
    }

    public static void main(String[] args) {
        new ViewComplaintStatus();
    }
}