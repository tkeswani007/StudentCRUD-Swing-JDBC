import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;

public class Insert{
    public void insert(){
        JFrame f = new JFrame("Insert a Student");
        f.setSize(400,350);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("ID:");
        l1.setBounds(50, 30, 80, 30);
        JTextField t1 = new JTextField();
        t1.setBounds(150, 30, 150, 30);
        
        JLabel l2 = new JLabel("Name:");
        l2.setBounds(50, 80, 80, 30);
        JTextField t2 = new JTextField();
        t2.setBounds(150, 80, 150, 30);
        
        JLabel l3 = new JLabel("Course:");
        l3.setBounds(50, 130, 80, 30);
        JTextField t3 = new JTextField();
        t3.setBounds(150, 130, 150, 30);
        
        JLabel l4 = new JLabel("City:");
        l4.setBounds(50, 180, 80, 30);
        JTextField t4 = new JTextField();
        t4.setBounds(150, 180, 150, 30);

        JButton b = new JButton("Click to Insert");
        b.setBounds(150,240,100,30);
    }
}