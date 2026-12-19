package Java_Working_Files;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Delete {
    public static void delete() {
        JFrame f = new JFrame("Delete a Student Record");
        f.setSize(400, 220);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Enter ID to delete:");
        l1.setBounds(50, 40, 120, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(175, 40, 150, 30);

        JButton b = new JButton("Click to Delete");
        b.setBounds(150, 100, 130, 30);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bca_db", "root", "");

                    String id = t1.getText();
                    if (id.isEmpty()) {
                        JOptionPane.showMessageDialog(f, "Please enter an ID");
                        con.close();
                        return;
                    }
                    PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id = ?");
                    ps.setString(1, id);

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        JOptionPane.showMessageDialog(f, "Record Deleted");
                        t1.setText("");
                    } else {
                        JOptionPane.showMessageDialog(f, "ID not found");
                    }
                    con.close();
                } catch (Exception es) {
                    JOptionPane.showMessageDialog(f, "Error: " + es.getMessage());
                }
            }
        });

        f.add(l1);
        f.add(t1);
        f.add(b);
        f.setVisible(true);
    }
}
