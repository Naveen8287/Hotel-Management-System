package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ManagerInfo extends JFrame {

    ManagerInfo(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,990,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);





        JTable table = new JTable();
        table.setBounds(10,34,980,450);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            conn c = new conn();
            String q = "select * from Employee where job = 'Manager'";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        JButton back= new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(440,500,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        JLabel name = new JLabel("NAME");
        name.setBounds(41, 11, 70, 20);
        name.setFont(new Font("Tahoma", Font.BOLD, 12));
        name.setForeground(Color.WHITE);
        panel.add(name);

        JLabel Age = new JLabel("AGE");
        Age.setBounds(159, 11, 70, 20);
        Age.setFont(new Font("Tahoma", Font.BOLD, 12));
        Age.setForeground(Color.WHITE);
        panel.add(Age);

        JLabel Gender = new JLabel("GENDER");
        Gender.setBounds(273, 11, 70, 20);
        Gender.setFont(new Font("Tahoma", Font.BOLD, 12));
        Gender.setForeground(Color.WHITE);
        panel.add(Gender);

        JLabel Job = new JLabel("JOB");
        Job.setBounds(416, 11, 70, 20);
        Job.setFont(new Font("Tahoma", Font.BOLD, 12));
        Job.setForeground(Color.WHITE);
        panel.add(Job);

        JLabel Selary = new JLabel("SALARY");
        Selary.setBounds(536, 11, 70, 20);
        Selary.setFont(new Font("Tahoma", Font.BOLD, 12));
        Selary.setForeground(Color.WHITE);
        panel.add(Selary);

        JLabel Phone = new JLabel("PHONE");
        Phone.setBounds(656, 11, 70, 20);
        Phone.setFont(new Font("Tahoma", Font.BOLD, 12));
        Phone.setForeground(Color.WHITE);
        panel.add(Phone);

        JLabel Gmail = new JLabel("GMAIL");
        Gmail.setBounds(786, 11, 70, 20);
        Gmail.setFont(new Font("Tahoma", Font.BOLD, 12));
        Gmail.setForeground(Color.WHITE);
        panel.add(Gmail);

        JLabel Aadhar = new JLabel("AADHAR");
        Aadhar.setBounds(896, 11, 70, 20);
        Aadhar.setFont(new Font("Tahoma", Font.BOLD, 12));
        Aadhar.setForeground(Color.WHITE);
        panel.add(Aadhar);


        setUndecorated(true);
        setLayout(null);
        setLocation(430, 100);
        setSize(1000 , 600);
        setVisible(true);





    }

    public static void main(String[] args) {
        new ManagerInfo();
    }
}
