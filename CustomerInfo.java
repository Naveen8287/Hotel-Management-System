package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class CustomerInfo  extends JFrame {

    CustomerInfo(){
        JPanel panel =  new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{

            conn c = new conn();
            String q = "select * from Customer";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));



        }catch (Exception e){
            e.printStackTrace();
        }

        JLabel id =  new JLabel("ID");
        id.setBounds(31,11,100,14);
        id.setFont( new Font("Tahoma", Font.BOLD,16));
        id.setForeground(Color.WHITE);
        panel.add(id);

        JLabel number =  new JLabel("Number");
        number.setBounds(150,11,100,14);
        number.setFont( new Font("Tahoma", Font.BOLD,16));
        number.setForeground(Color.WHITE);
        panel.add(number);

        JLabel name =  new JLabel("Name");
        name.setBounds(270,11,100,14);
        name.setFont( new Font("Tahoma", Font.BOLD,16));
        name.setForeground(Color.WHITE);
        panel.add(name);

        JLabel gender =  new JLabel("Gender");
        gender.setBounds(360,11,100,14);
        gender.setFont( new Font("Tahoma", Font.BOLD,16));
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        JLabel Country =  new JLabel("Country");
        Country.setBounds(480,11,100,24);
        Country.setFont( new Font("Tahoma", Font.BOLD,16));
        Country.setForeground(Color.WHITE);
        panel.add(Country);

        JLabel room =  new JLabel("Room");
        room.setBounds(600,11,100,24);
        room.setFont( new Font("Tahoma", Font.BOLD,16));
        room.setForeground(Color.WHITE);
        panel.add(room);

        JLabel Time =  new JLabel("CI Time");
        Time.setBounds(700,11,100,25);
        Time.setFont( new Font("Tahoma", Font.BOLD,16));
        Time.setForeground(Color.WHITE);
        panel.add(Time);

        JLabel deposit =  new JLabel("Deposit");
        deposit.setBounds(820,11,100,24);
        deposit.setFont( new Font("Tahoma", Font.BOLD,16));
        deposit.setForeground(Color.WHITE);
        panel.add(deposit);

        JButton back = new JButton("BACK");
        back.setBounds(450,510,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });




        setUndecorated(true);
        setLocation(500,100);
        setLayout(null);
        setSize(900, 600);
        setVisible(true);


    }

    @Override
    public boolean action(Event evt, Object what) {
        return super.action(evt, what);
    }

    public static void main(String[] args) {
        new CustomerInfo();
    }
}
