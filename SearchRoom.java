package Hotel.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RectangularShape;
import java.sql.ResultSet;

public class SearchRoom  extends JFrame  implements ActionListener {
    JCheckBox checkBox;
    Choice choice;

    JTable table;
    JButton add , back;



    SearchRoom(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);


        JLabel SearchRoom = new JLabel("SEARCH FOR ROOM");
        SearchRoom.setBounds(200,13,200,31);
        SearchRoom.setFont( new Font("Tahoma", Font.BOLD,20));
        SearchRoom.setForeground(Color.WHITE);
        panel.add(SearchRoom);

        JLabel rbt =  new JLabel("Room Bed Type: ");
        rbt.setBounds(50,66,130,25);
        rbt.setFont( new Font("Tahoma", Font.BOLD,14));
        rbt.setForeground(Color.WHITE);
        panel.add(rbt);

        JLabel rn =  new JLabel("Room Number : ");
        rn.setBounds(20,162,150,20);
        rn.setFont( new Font("Tahoma", Font.BOLD,14));
        rn.setForeground(Color.WHITE);
        panel.add(rn);

        JLabel available =  new JLabel("Availability : ");
        available.setBounds(175,162,150,20);
        available.setFont( new Font("Tahoma", Font.BOLD,14));
        available.setForeground(Color.WHITE);
        panel.add(available);

        JLabel price =  new JLabel("Price : ");
        price.setBounds(458,162,150,20);
        price.setFont( new Font("Tahoma", Font.BOLD,14));
        price.setForeground(Color.WHITE);
        panel.add(price);

        JLabel BT =  new JLabel("Bed Time : ");
        BT.setBounds(580,162,150,20);
        BT.setFont( new Font("Tahoma", Font.BOLD,14));
        BT.setForeground(Color.WHITE);
        panel.add(BT);

        JLabel SS =  new JLabel("Clean Status : ");
        SS.setBounds(306,162,150,20);
        SS.setFont( new Font("Tahoma", Font.BOLD,14));
        SS.setForeground(Color.WHITE);
        panel.add(SS);



        checkBox = new JCheckBox("Only Display Available");
        checkBox.setBounds(400,69,205,23);
        checkBox.setBackground(new Color(3,45,48));
        checkBox.setForeground(Color.white);
        panel.add(checkBox);

        choice = new Choice();
        choice.add("Single Bed");
        choice.add("Double Bed");
        choice.setBounds(190,70,120,20);
        panel.add(choice);

        table = new JTable();
        table.setBounds(0,187,700,150);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);


        try{
            conn c = new conn();
            String q ="select *from room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();

        }

        add = new JButton("Search");
        add.setBounds(200,400,120,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);

        back = new JButton("BACK");
        back.setBounds(380,400,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);




        setUndecorated(true);
        setLocation(500,200);
        setLayout(null);
        setSize(700, 500);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==add){
            String Q ="select *from room where bed_type = '"+choice.getSelectedItem()+"'";
            String Q1 = "select *from room where availability = 'Available' And  bed_type = '"+choice.getSelectedItem()+"'";
            try{
                conn c = new  conn();
                ResultSet resultSet= c.statement.executeQuery(Q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

                if(checkBox.isSelected()){
                    ResultSet resultSet1 = c.statement.executeQuery(Q1);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet1));
                }

            }catch (Exception E){
                E.printStackTrace();
            }
        }
        else {
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new SearchRoom();

    }
}
