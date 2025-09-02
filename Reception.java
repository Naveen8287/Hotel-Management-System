package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {




    Reception(){

        JPanel panel =  new JPanel();
        panel.setLayout(null);
        panel.setBounds(280 ,5,1238,820);
        panel.setBackground(new Color(30, 39, 46));

        add(panel);


        JPanel panel1 =  new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,260,800);
        panel1.setBackground(new Color(30, 39, 46));
        add(panel1);

        ImageIcon i11 =  new ImageIcon(ClassLoader.getSystemResource("icon/akak.gif"));
        Image i2 = i11.getImage().getScaledInstance(250,250, Image.SCALE_DEFAULT);
        ImageIcon imageIcon11 = new ImageIcon(i2);
        JLabel label1 = new JLabel(imageIcon11);
        label1.setBounds(5,530,250,250);
        panel1.add(label1);


        ImageIcon i111 =  new ImageIcon(ClassLoader.getSystemResource("icon/mnv.gif"));
        Image i22 = i111.getImage().getScaledInstance(800,800, Image.SCALE_DEFAULT);
        ImageIcon imageIcon111 = new ImageIcon(i22);
        JLabel label11 = new JLabel(imageIcon111);
        label11.setBounds(280,5,800,800);
        panel.add(label11);



        JButton btnNCF = new JButton("\uD83C\uDD95        NEW CUSTOMER");
        btnNCF.setBounds(30 ,30,200,30);
        btnNCF.setBackground(Color.BLACK);
        btnNCF.setForeground(Color.YELLOW);
        panel1.add(btnNCF);
        btnNCF.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new NewCustomer();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnRoom = new JButton("\uD83C\uDFE8                            ROOM");
        btnRoom.setBounds(30 ,70,200,30);
        btnRoom.setBackground(Color.BLACK);
        btnRoom.setForeground(Color.YELLOW);
        panel1.add(btnRoom);
        btnRoom.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Room();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnDepartment= new JButton("\uD83D\uDC54              DEPARTMENT");
        btnDepartment.setBounds(30 ,110,200,30);
        btnDepartment.setBackground(Color.BLACK);
        btnDepartment.setForeground(Color.YELLOW);
        panel1.add(btnDepartment);
        btnDepartment.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Department();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnAEI= new JButton(" \uD83D\uDC77               Employee Info");
        btnAEI.setBounds(30 ,150,200,30);
        btnAEI.setBackground(Color.BLACK);
        btnAEI.setForeground(Color.YELLOW);
        panel1.add(btnAEI);
        btnAEI.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Employee();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnCI = new JButton("\uD83D\uDC64              Customer Info ");
        btnCI.setBounds(30 ,190,200,30);
        btnCI.setBackground(Color.BLACK);
        btnCI.setForeground(Color.YELLOW);
        panel1.add(btnCI);
        btnCI.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new CustomerInfo();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });


        JButton btnMI = new JButton("\uD83D\uDCCB              Manager Info  ");
        btnMI.setBounds(30 ,230,200,30);
        btnMI.setBackground(Color.BLACK);
        btnMI.setForeground(Color.YELLOW);
        panel1.add(btnMI);
        btnMI.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new ManagerInfo();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnCO = new JButton(" ✅                     Check Out ");
        btnCO.setBounds(30 ,270,200,30);
        btnCO.setBackground(Color.BLACK);
        btnCO.setForeground(Color.YELLOW);
        panel1.add(btnCO);
        btnCO.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new CheckOut();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnUC = new JButton("\uD83D\uDCDD            Update Check-In");
        btnUC.setBounds(30 ,310,200,30);
        btnUC.setBackground(Color.BLACK);
        btnUC.setForeground(Color.YELLOW);
        panel1.add(btnUC);
        btnUC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new UpdateCheck();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnURS = new JButton("\uD83D\uDD11       Update Room Status");
        btnURS.setBounds(30 ,350,200,30);
        btnURS.setBackground(Color.BLACK);
        btnURS.setForeground(Color.YELLOW);
        panel1.add(btnURS);
        btnURS.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Room();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });


        JButton btnPUS = new JButton("\uD83D\uDE96                 Pickup Service");
        btnPUS.setBounds(30 ,390,200,30);
        btnPUS.setBackground(Color.BLACK);
        btnPUS.setForeground(Color.YELLOW);
        panel1.add(btnPUS);
        btnPUS.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new Pickup();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton btnSR = new JButton("\uD83D\uDD0D                   Search Rooms");
        btnSR.setBounds(30 ,430,200,30);
        btnSR.setBackground(Color.BLACK);
        btnSR.setForeground(Color.YELLOW);
        panel1.add(btnSR);
        btnSR.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    new SearchRoom();

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton logout = new JButton(" Logout");
        logout.setBounds(30 ,470,95,30);
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.YELLOW);
        panel1.add(logout);
        logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    System.exit(200);

                }catch ( Exception E){
                    E.printStackTrace();

                }
            }
        });

        JButton back = new JButton("Back");
        back.setBounds(140 ,470,95,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.YELLOW);
        panel1.add(back);

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    setVisible(false);  // close current window
                    new Dashboard();    // open Dashboard
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });





        getContentPane().setBackground(Color.BLACK);
        setLayout(null);
        setSize(1950,1090);
        setVisible(true);


    }

    public static void main(String[] args) {
        new Reception();
    }
}
