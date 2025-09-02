package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class CheckOut extends JFrame {
    CheckOut(){


        JPanel panel = new JPanel();
        panel.setBackground(new Color(3,45,48));
        panel.setBounds(5,5,790,390);
        panel.setLayout(null);
        add(panel);


        JLabel label= new JLabel("Check_out");
        label.setBounds(100,20,100,30);
        label.setFont( new Font("Tahoma",Font.PLAIN,20));
        label.setForeground(Color.WHITE);
        panel.add(label);


        JLabel UserID= new JLabel("Customer ID");
        UserID.setBounds(30,80,100,30);
        UserID.setFont( new Font("Tahoma",Font.BOLD,14));
        UserID.setForeground(Color.WHITE);
        panel.add(UserID);

        Choice customer= new Choice();
        customer.setBounds(200,80,150,25);
        panel.add(customer);

        JLabel RoomNum= new JLabel("Room Number");
        RoomNum.setBounds(30,130,130,30);
        RoomNum.setFont( new Font("Tahoma",Font.BOLD,14));
        RoomNum.setForeground(Color.WHITE);
        panel.add(RoomNum);

        JLabel labelRoomnumber= new JLabel();
        labelRoomnumber.setBounds(200,130,100,30);
        labelRoomnumber.setFont( new Font("Tahoma",Font.BOLD,14));
        labelRoomnumber.setForeground(Color.WHITE);
        panel.add(labelRoomnumber);

        JLabel CheckInTime= new JLabel("Check_In_Time");
        CheckInTime.setBounds(30,180,150,30);
        CheckInTime.setFont( new Font("Tahoma",Font.BOLD,14));
        CheckInTime.setForeground(Color.WHITE);
        panel.add(CheckInTime);


        JLabel labelCheckInTime= new JLabel();
        labelCheckInTime.setBounds(200,180,200,30);
        labelCheckInTime.setFont( new Font("Tahoma",Font.BOLD,14));
        labelCheckInTime.setForeground(Color.WHITE);
        panel.add(labelCheckInTime);

        JLabel labelCheckouttime= new JLabel("Check_Out_Time");
        labelCheckouttime.setBounds(30,230,150,30);
        labelCheckouttime.setFont( new Font("Tahoma",Font.BOLD,14));
        labelCheckouttime.setForeground(Color.WHITE);
        panel.add(labelCheckouttime);

        Date date= new Date();

        JLabel labelcheckouttime= new JLabel(""+date);
        labelcheckouttime.setBounds(200,230,260,30);
        labelcheckouttime.setFont( new Font("Tahoma",Font.BOLD,14));
        labelcheckouttime.setForeground(Color.WHITE);
        panel.add(labelcheckouttime);

        try{
            conn c = new conn();
            ResultSet resultSet= c.statement.executeQuery("select *from customer");
            while(resultSet.next()){
                customer.add(resultSet.getString("number"));

            }

        }catch (Exception E){
            E.printStackTrace();
        }

        JButton checkout = new JButton("Check_out");
        checkout.setBounds(30,300,120,30);
        checkout.setForeground(Color.WHITE);
        checkout.setBackground(Color.BLACK);
        panel.add(checkout);
        checkout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    conn cv = new conn();

                    // delete customer
                    cv.statement.executeUpdate("delete from customer where number = '" + customer.getSelectedItem() + "'");

                    // update room availability
                    cv.statement.executeUpdate("update room set availability = 'Available' where roomnumber = '" + labelRoomnumber.getText() + "'");

                    JOptionPane.showMessageDialog(null, "Customer Checked Out Successfully!");
                    setVisible(false);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });


        JButton back = new JButton("Back");
        back.setBounds(165,300,120,30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.BLACK);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        JButton check = new JButton("check");
        check.setBounds(300,300,120,30);
        check.setForeground(Color.WHITE);
        check.setBackground(Color.BLACK);
        panel.add(check);

        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();
                try {
                    ResultSet resultSet = c.statement.executeQuery("select * from customer where number = '" + customer.getSelectedItem() + "'");

                    while (resultSet.next()) {
                        labelRoomnumber.setText(resultSet.getString("room"));
                        labelCheckInTime.setText(resultSet.getString("checkintime"));
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        setUndecorated(true);
        setLayout(null);
        setSize(800,400);
        setLocation(500,210);
        setVisible(true);

    }

    public static void main(String[] args) {
        new CheckOut();
    }

}

