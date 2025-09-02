package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NewCustomer extends JFrame  implements ActionListener {
    JComboBox comboBox;
    JTextField  textFieldNumber, TextName,TextDeposit,TextCountry;
    JRadioButton b1,b2;
    Choice c1;
    JLabel date;
    JButton add,back;



    NewCustomer(){


        JPanel panel = new JPanel();
        panel.setBounds(5,5,840,540);
        panel.setBackground(new Color(3,45,48));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/customer.png"));
        Image image = imageIcon.getImage().getScaledInstance(200,200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon( image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(550,150,200,200);
        panel.add(label);


        JLabel l1 = new JLabel("NEW CUSTOMER FORM");
        l1.setBounds(118,11,260,53);
        l1.setFont( new Font("Tahoma", Font.BOLD,20));
        l1.setForeground(Color.WHITE);
        panel.add(l1);


        JLabel l2 = new JLabel("ID : ");
        l2.setBounds(35,76,200,16);
        l2.setFont( new Font("Tahoma", Font.BOLD,16));
        l2.setForeground(Color.WHITE);
        panel.add(l2);

        comboBox = new JComboBox(new String[]{"Passpote ","Aadhar Card", "Voter Id","Driving License"});
        comboBox.setBounds(271,73,150,20);
        comboBox.setBackground(new Color(3,45,48));
        comboBox.setForeground(Color.WHITE);
        comboBox.setFont( new Font("Tahoma", Font.BOLD,14));
        panel.add(comboBox);

        JLabel l3 = new JLabel("NUMBER : ");
        l3.setBounds(35,111,200,16);
        l3.setFont( new Font("Tahoma", Font.BOLD,16));
        l3.setForeground(Color.WHITE);
        panel.add(l3);
        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271,111,150,20);
        panel.add(textFieldNumber);


        JLabel l4 = new JLabel("NAME : ");
        l4.setBounds(35,151,200,16);
        l4.setFont( new Font("Tahoma", Font.BOLD,16));
        l4.setForeground(Color.WHITE);
        panel.add(l4);
        TextName = new JTextField();
        TextName.setBounds(271,151,150,20);
        panel.add(TextName);

        JLabel l5 = new JLabel("GENDER : ");
        l5.setBounds(35,191,200,16);
        l5.setFont( new Font("Tahoma", Font.BOLD,16));
        l5.setForeground(Color.WHITE);
        panel.add(l5);

        b1 = new JRadioButton("Male");
        b1.setFont( new Font("Tahoma",Font.BOLD,14));
        b1.setForeground(Color.WHITE);
        b1.setBackground(new Color(3,45,48));
        b1.setBounds(271,191,80,12);
        panel.add(b1);

        b2 = new JRadioButton("Female");
        b2.setFont( new Font("Tahoma",Font.BOLD,14));
        b2.setForeground(Color.WHITE);
        b2.setBackground(new Color(3,45,48));
        b2.setBounds(350,191,80,12);
        panel.add(b2);


        JLabel country = new JLabel("COUNTRY : ");
        country.setBounds(35,231,200,14);
        country.setFont( new Font("Tahoma", Font.BOLD,14));
        country.setForeground(Color.WHITE);
        panel.add(country);
        TextCountry = new JTextField();
        TextCountry.setBounds(271,231,150,20);
        panel.add(TextCountry);


        JLabel room = new JLabel("Allocated Room Number : ");
        room.setBounds(35,274,200,14);
        room.setFont( new Font("Tahoma", Font.BOLD,14));
        room.setForeground(Color.WHITE);
        panel.add(room);

        c1 = new Choice();
        try{
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select *from room");
            while(resultSet.next()){
                c1.add(resultSet.getString("roomnumber"));

            }

        }catch(Exception e){
            e.printStackTrace();

        }
        c1.setBounds(271,274,150,20);
        c1.setFont(new Font("Tahoma" , Font.BOLD,14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3, 45,48));
        panel.add(c1);

        JLabel cis = new JLabel("CHACKED_IN: ");
        cis.setBounds(35,316,200,14);
        cis.setFont( new Font("Tahoma", Font.BOLD,14));
        cis.setForeground(Color.WHITE);
        panel.add(cis);



        Date date1 = new Date();

        date= new JLabel(" "+date1);
        date.setBounds(271,316,200,14);
        date.setFont( new Font("Tahoma", Font.PLAIN,14));
        date.setForeground(Color.WHITE);
        panel.add(date);

        JLabel l8 = new JLabel("DEPOSITE : ");
        l8.setBounds(35,359,200,14);
        l8.setFont( new Font("Tahoma", Font.BOLD,14));
        l8.setForeground(Color.WHITE);
        panel.add(l8);
        TextDeposit = new JTextField();
        TextDeposit.setBounds(271,359,150,20);
        panel.add(TextDeposit);




        add = new JButton("ADD");
        add.setBounds(80,450,120,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);



        back = new JButton("BACK");
        back.setBounds(240,450,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

//        setUndecorated(true);
        setLocation(500 , 150);
        setLayout(null);
        setSize(850, 550);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==add){
            conn c = new conn();
            String radioBTn = null;
            if(b1.isSelected()){
                radioBTn = "Male";
            } else if (b2.isSelected()) {
                radioBTn = "Female";
            }

            String s1 = (String)comboBox.getSelectedItem();
            String s2 = textFieldNumber.getText();
            String s3 = TextName.getText();
            String s4 = radioBTn;
            String s5 = TextCountry.getText();
            String s6 = c1.getSelectedItem();
            String s7 = date.getText();
            String s8 = TextDeposit.getText();

            try{
                //  insert query
                String q = "INSERT INTO customer(document, number, name, gender, country, room, checkintime, deposit) " +
                        "VALUES ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";

                // update query
                String q1 = "UPDATE room SET availability = 'Occupied' WHERE roomnumber = '"+s6+"'";

                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null, "ADDED SUCCESSFULLY");
                setVisible(false);

            } catch (Exception E) {
                E.printStackTrace();
            }

        } else {
            setVisible(false);
        }
    }


    public static void main(String[] args) {
        new NewCustomer();

    }
}
