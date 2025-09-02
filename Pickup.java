package Hotel.Management.System;

import com.mysql.cj.xdevapi.Table;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.jar.JarFile;

public class Pickup extends JFrame {

    Pickup(){


        JPanel panel =  new JPanel();
        panel.setBounds(5, 5, 790, 590);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JLabel pus = new JLabel("Pick up Service");
        pus.setBounds(90,11,180,25);
        pus.setFont( new Font("Tahoma", Font.BOLD,17));
        pus.setForeground(Color.WHITE);
        panel.add(pus);

        JLabel toc = new JLabel("Type Of Car :");
        toc.setBounds(32,97,89,14);
        toc.setFont( new Font("Tahoma", Font.BOLD,14));
        toc.setForeground(Color.WHITE);
        panel.add(toc);

        Choice c = new Choice();
        c.setBounds(123,94,150,25);
        panel.add(c);


        try {

            conn C =  new conn();
            ResultSet resultSet = C.statement.executeQuery("select * from driver");
            while(resultSet.next()){
                c.add(resultSet.getString("carname"));
            }

        }catch (Exception e){

        }

        JTable table=  new JTable();
        table.setBounds(10,233,800,250);
        table.setBackground(new Color(3,45,48));
        table.setForeground(Color.WHITE);
        panel.add(table);

        try{
            conn C = new conn();
            String q = "select * from driver";
            ResultSet resultSet = C.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));



        }catch (Exception e){
            e.printStackTrace();
        }



        JLabel name =  new JLabel("NAME");
        name.setBounds(24,208,46,14);
        name.setFont( new Font("Tahoma", Font.BOLD,15));
        name.setForeground(Color.WHITE);
        panel.add(name);

        JLabel age =  new JLabel("AGE");
        age.setBounds(165,208,46,14);
        age.setFont( new Font("Tahoma", Font.BOLD,15));
        age.setForeground(Color.WHITE);
        panel.add(age);

        JLabel gender =  new JLabel("GENDER");
        gender.setBounds(250,208,80,14);
        gender.setFont( new Font("Tahoma", Font.BOLD,15));
        gender.setForeground(Color.WHITE);
        panel.add(gender);


        JLabel company =  new JLabel("COMPANY");
        company.setBounds(360,208,80,14);
        company.setFont( new Font("Tahoma", Font.BOLD,15));
        company.setForeground(Color.WHITE);
        panel.add(company);

        JLabel carname =  new JLabel("CAR NAME");
        carname.setBounds(470,208,100,14);
        carname.setFont( new Font("Tahoma", Font.BOLD,15));
        carname.setForeground(Color.WHITE);
        panel.add(carname);


        JLabel avilable =  new JLabel(" AVAILABLE");
        avilable.setBounds(580,208,100,14);
        avilable.setFont( new Font("Tahoma", Font.BOLD,15));
        avilable.setForeground(Color.WHITE);
        panel.add(avilable);


        JLabel location =  new JLabel(" LOCATION");
        location.setBounds(690,208,100,14);
        location.setFont( new Font("Tahoma", Font.BOLD,15));
        location.setForeground(Color.WHITE);
        panel.add(location);

        JButton display = new JButton("Display");
        display.setBounds(200,500,120,30);
        display.setBackground(Color.BLACK);
        display.setForeground(Color.WHITE);
        panel.add(display);
        display.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String q = "select * from driver where carname= '"+c.getSelectedItem()+"'";
                try{
                    conn c= new conn();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));

                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });

        JButton back = new JButton("BACK");
        back.setBounds(410,500,120,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });



//        setUndecorated(true);
        setLocation(500,100);
        setLayout(null);
        setSize(800, 600);
        setVisible(true);


    }


    public static void main(String[] args) {
        new Pickup();
    }
}
