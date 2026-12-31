import javax.swing.*;
import Java_Working_Files.*;

public class Main{
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Management System");
        frame.setSize(400, 380);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Main Menu");
        title.setBounds(20, 20, 200, 20);
        frame.add(title);

        JButton insertBtn = new JButton("1. Insert");
        insertBtn.setBounds(20, 70, 200, 40);
        frame.add(insertBtn);

        JButton retrieveBtn = new JButton("2. Retrieve");
        retrieveBtn.setBounds(20, 120, 200, 40);
        frame.add(retrieveBtn);

        JButton updateBtn = new JButton("3. Update");
        updateBtn.setBounds(20, 170, 200, 40);
        frame.add(updateBtn);

        JButton deleteBtn = new JButton("4. Delete");
        deleteBtn.setBounds(20, 220, 200, 40);
        frame.add(deleteBtn);

        JButton exitBtn = new JButton("5. Exit");
        exitBtn.setBounds(20, 270, 200, 40);
        frame.add(exitBtn);

        insertBtn.addActionListener(e->Insert.insert());
        retrieveBtn.addActionListener(e->Retrieve.retrieve());
        updateBtn.addActionListener(e->Update.update());
        deleteBtn.addActionListener(e->Delete.delete());
        exitBtn.addActionListener(e->System.exit(0));
        frame.setVisible(true);
    }
}
