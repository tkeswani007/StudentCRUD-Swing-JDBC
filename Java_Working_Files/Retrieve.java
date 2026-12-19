package Java_Working_Files;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Retrieve {
    public static void retrieve() {
        JFrame f = new JFrame("Retrieve a Student Record");
        f.setSize(450, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Enter ID to retrieve:");
        l1.setBounds(50, 30, 130, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(185, 30, 150, 30);

        JButton b = new JButton("Search a student");
        b.setBounds(150, 80, 150, 30);

        JLabel result = new JLabel("");
        result.setBounds(50, 140, 370, 40);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bca_db", "root", "");
                    PreparedStatement ps = con.prepareStatement("select * from students where id = ?");

                    ps.setString(1, t1.getText());
                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        result.setText("ID: " + rs.getString("id") +
                                " | Name: " + rs.getString("name") +
                                " | Course: " + rs.getString("course") +
                                " | City: " + rs.getString("city"));
                    } else {
                        result.setText("Record not found!");
                    }
                    con.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
                }
            }
        });

        f.add(l1);
        f.add(t1);
        f.add(b);
        f.add(result);
        f.setVisible(true);
    }
}
