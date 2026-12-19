package Java_Working_Files;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Update {
    public static void update() {
        JFrame f = new JFrame("Update a Student Record");
        f.setSize(400, 350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Enter ID to target:");
        l1.setBounds(50, 30, 120, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(175, 30, 150, 30);

        JLabel l2 = new JLabel("Enter New Name:");
        l2.setBounds(50, 80, 120, 30);
        JTextField t2 = new JTextField();
        t2.setBounds(175, 80, 150, 30);

        JLabel l3 = new JLabel("Enter New Course:");
        l3.setBounds(50, 130, 120, 30);
        JTextField t3 = new JTextField();
        t3.setBounds(175, 130, 150, 30);

        JLabel l4 = new JLabel("Enter New City:");
        l4.setBounds(50, 180, 120, 30);
        JTextField t4 = new JTextField();
        t4.setBounds(175, 180, 150, 30);

        JButton b = new JButton("Click to Update");
        b.setBounds(150, 240, 130, 30);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bca_db", "root", "");
                    String id = t1.getText();
                    String name = t2.getText();
                    String course = t3.getText();
                    String city = t4.getText();
                    int rows = 0;

                    if (!name.isEmpty()) {
                        PreparedStatement ps = con.prepareStatement("update students set name = ? where id = ?");
                        ps.setString(1, name);
                        ps.setString(2, id);
                        rows = ps.executeUpdate();
                    }

                    if (!course.isEmpty()) {
                        PreparedStatement ps = con.prepareStatement("update students set course = ? where id = ?");
                        ps.setString(1, course);
                        ps.setString(2, id);
                        rows = ps.executeUpdate();
                    }

                    if (!city.isEmpty()) {
                        PreparedStatement ps = con.prepareStatement("update students set city = ? where id = ?");
                        ps.setString(1, city);
                        ps.setString(2, id);
                        rows = ps.executeUpdate();
                    }

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(f, "Record Updated!");
                    } else {
                        JOptionPane.showMessageDialog(f, "ID not found or no fields entered.");
                    }
                    con.close();
                } catch (Exception ef) {
                    JOptionPane.showMessageDialog(f, "Error: " + ef.getMessage());
                }
            }
        });

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(t3);
        f.add(l4);
        f.add(t4);
        f.add(b);
        f.setVisible(true);
    }
}
