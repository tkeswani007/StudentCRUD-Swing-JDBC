package Java_Working_Files;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Insert {
    public static void insert() {
        JFrame f = new JFrame("Insert a Student Record");
        f.setSize(400, 350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("ID:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Course:");
        JLabel l4 = new JLabel("City:");

        l1.setBounds(50, 30, 80, 30);
        l2.setBounds(50, 80, 80, 30);
        l3.setBounds(50, 130, 80, 30);
        l4.setBounds(50, 180, 80, 30);
        
        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField t3 = new JTextField();
        JTextField t4 = new JTextField();

        t1.setBounds(150, 30, 150, 30);
        t2.setBounds(150, 80, 150, 30);
        t3.setBounds(150, 130, 150, 30);
        t4.setBounds(150, 180, 150, 30);

        JButton b = new JButton("Click to Insert");
        b.setBounds(150, 240, 130, 30);

        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bca_db", "root", "");
                    PreparedStatement ps = con.prepareStatement("insert into students values (?,?,?,?)");
                    ps.setString(1, t1.getText());
                    ps.setString(2, t2.getText());
                    ps.setString(3, t3.getText());
                    ps.setString(4, t4.getText());

                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(f, "Record Inserted!");
                    con.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(f, "Error: " + ex.getMessage());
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
