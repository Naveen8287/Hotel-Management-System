package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {
    JTable table;
    JButton back;

    Room(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,890,590);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);




        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label1 = new JLabel(imageIcon1);
        label1.setBounds(600,200,200,200);
        panel.add(label1);


        table = new JTable();
        table.setBounds(10,40,500,400);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            conn c = new conn();
            String RoomInfo = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(RoomInfo);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }

        back= new JButton("BACK");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(200,500,120,30);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });



        JLabel Room = new JLabel("Room no.");
        Room.setBounds(12,15,80,19);
        Room.setFont(new Font("Tahoma", Font.BOLD, 12));
        Room.setForeground(Color.WHITE);
        panel.add(Room);


        JLabel availability = new JLabel("Availability");
        availability.setBounds(119,15,80,19);
        availability.setFont(new Font("Tahoma", Font.BOLD, 14));
        availability.setForeground(Color.WHITE);
        panel.add(availability);

        JLabel Clean = new JLabel("CLEAN STATUS");
        Clean.setBounds(216,15,150,19);
        Clean.setFont(new Font("Tahoma", Font.BOLD, 12));
        Clean.setForeground(Color.WHITE);
        panel.add(Clean);

        JLabel Price = new JLabel("PRICE");
        Price.setBounds(330,15,80,19);
        Price.setFont(new Font("Tahoma", Font.BOLD, 12));
        Price.setForeground(Color.WHITE);
        panel.add(Price);

        JLabel Bed = new JLabel("BED");
        Bed.setBounds(417,15,80,19);
        Bed.setFont(new Font("Tahoma", Font.BOLD, 12));
        Bed.setForeground(Color.WHITE);
        panel.add(Bed);



        setUndecorated(true);
        setLayout(null);
        setLocation(500, 100);
        setSize(900 , 600);
        setVisible(true);



    }


    public static void main(String[] args) {
        new Room();

    }
}
