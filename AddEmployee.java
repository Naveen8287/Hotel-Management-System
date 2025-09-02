package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.EmptyStackException;

public class AddEmployee extends JFrame implements ActionListener {

    JTextField nameText, ageText ,AadharText,EmailText,PhoneText,SalaryText;
    JComboBox   comboBox;
    JButton add,  back;
    JRadioButton radioButtonM  ,radioButtonF ;


    AddEmployee(){

        JPanel panel =  new JPanel();
        panel.setBounds(5, 5, 890, 490);
        panel.setLayout(null);
        panel.setBackground(new Color(3,45,48));
        add(panel);

        JLabel name =  new JLabel("NAME");
        name.setBounds(60,30,150,27);
        name.setFont( new Font("Tahoma", Font.BOLD,17));
        name.setForeground(Color.WHITE);
        panel.add(name);
        nameText = new JTextField();
        nameText.setBounds(200,30,150,27);
        nameText.setBackground( new Color(16,108,115));
        nameText.setFont( new Font("Tahoma", Font.PLAIN,14));
        nameText.setForeground(Color.WHITE);
        panel.add(nameText);



        JLabel Age =  new JLabel("AGE");
        Age.setBounds(60,80,150,27);
        Age.setFont( new Font("Tahoma", Font.BOLD,17));
        Age.setForeground(Color.WHITE);
        panel.add(Age);
        ageText = new JTextField();
        ageText.setBounds(200,80,150,27);
        ageText.setBackground( new Color(16,108,115));
        ageText.setFont( new Font("Tahoma", Font.PLAIN,14));
        ageText.setForeground(Color.WHITE);
        panel.add(ageText);


        JLabel gender =  new JLabel("GENDER");
        gender.setBounds(60,120,150,27);
        gender.setFont( new Font("Tahoma", Font.BOLD,17));
        gender.setForeground(Color.WHITE);
        panel.add(gender);

        radioButtonM = new JRadioButton("MALE");
        radioButtonM.setBounds(200,120,100,27);
        radioButtonM.setBackground(new Color(3,45,48));
        radioButtonM.setFont(new Font("Tahoma", Font.BOLD,17));
        radioButtonM.setForeground(Color.WHITE);
        panel.add(radioButtonM);


        radioButtonF = new JRadioButton("FEMALE");
        radioButtonF.setBounds(280,120,100,27);
        radioButtonF.setBackground(new Color(3,45,48));
        radioButtonF.setFont(new Font("Tahoma", Font.BOLD,17));
        radioButtonF.setForeground(Color.WHITE);
        panel.add(radioButtonF);








        JLabel Job =  new JLabel("JOB");
        Job.setBounds(60,180,150,27);
        Job.setFont( new Font("Tahoma", Font.BOLD,17));
        Job.setForeground(Color.WHITE);
        panel.add(Job);
        comboBox =  new JComboBox(new String[]{"Frount Desk ","Room service ","Cleaning ","Driver","Kitichen staff","Manager","Accountent","Chef"});
        comboBox.setBounds(200,180,150,27);
        comboBox.setBackground( new Color(16,108,115));
        comboBox.setFont( new Font("Tahoma", Font.PLAIN,14));
        comboBox.setForeground(Color.WHITE);
        panel.add(comboBox);






        JLabel Salary =  new JLabel("SALARY");
        Salary.setBounds(60,220,150,27);
        Salary.setFont( new Font("Tahoma", Font.BOLD,17));
        Salary.setForeground(Color.WHITE);
        panel.add(Salary);
        SalaryText = new JTextField();
        SalaryText.setBounds(200,220,150,27);
        SalaryText.setBackground( new Color(16,108,115));
        SalaryText.setFont( new Font("Tahoma", Font.PLAIN,14));
        SalaryText.setForeground(Color.WHITE);
        panel.add(SalaryText);



        JLabel Phone =  new JLabel("PHONE");
        Phone.setBounds(60,270,150,27);
        Phone.setFont( new Font("Tahoma", Font.BOLD,17));
        Phone.setForeground(Color.WHITE);
        panel.add(Phone);
        PhoneText = new JTextField();
        PhoneText.setBounds(200,270,150,27);
        PhoneText.setBackground( new Color(16,108,115));
        PhoneText.setFont( new Font("Tahoma", Font.BOLD,14));
        PhoneText.setForeground(Color.WHITE);
        panel.add(PhoneText);



        JLabel Aadhar =  new JLabel("AADHAR");
        Aadhar.setBounds(60,320,150,27);
        Aadhar.setFont( new Font("Tahoma", Font.BOLD,17));
        Aadhar.setForeground(Color.WHITE);
        panel.add(Aadhar);
        AadharText = new JTextField();
        AadharText.setBounds(200,320,150,27);
        AadharText.setBackground( new Color(16,108,115));
        AadharText.setFont( new Font("Tahoma", Font.BOLD,14));
        AadharText.setForeground(Color.WHITE);
        panel.add(AadharText);


        JLabel Email =  new JLabel("EMAIL");
        Email.setBounds(60,370,150,27);
        Email.setFont( new Font("Tahoma", Font.BOLD,17));
        Email.setForeground(Color.WHITE);
        panel.add(Email);
        EmailText = new JTextField();
        EmailText.setBounds(200,370,150,27);
        EmailText.setBackground( new Color(16,108,115));
        EmailText.setFont( new Font("Tahoma", Font.PLAIN,14));
        EmailText.setForeground(Color.WHITE);
        panel.add(EmailText);


        JLabel AED =  new JLabel("ADD EMPLOY DETAILS");
        AED.setBounds(450,24,445,35);
        AED.setFont( new Font("Tahoma", Font.BOLD,31));
        AED.setForeground(Color.WHITE);
        panel.add(AED);

        add = new JButton("ADD");
        add.setBounds(80,420,100,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        panel.add(add);



        back = new JButton("BACK");
        back.setBounds(200,420,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        panel.add(back);

        ImageIcon imageIcon= new ImageIcon(ClassLoader.getSystemResource("icon/addemp.png"));
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(500,100,300,300);
        panel.add(label);



        setUndecorated(true);
        setLocation(60,160);
        setLayout(null);
        setSize(900, 500);
        setVisible(true);



    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==add){
            String name = nameText.getText();
            String age = ageText.getText();
            String salary = SalaryText.getText();
            String phone=PhoneText.getText();
            String email = EmailText.getText();
            String aadhar  = AadharText.getText();
            String job = (String) comboBox.getSelectedItem();
            String gender = null;
            if(radioButtonM.isSelected()){
                gender =  "male";
                
            } else if (radioButtonF.isSelected()) {
                gender="female";

            }
            try{
                conn c =  new conn();
                String q = "insert into employee values('"+name+"','"+age+"','"+gender+"','"+job+"','"+salary+"','"+phone+"','"+email+"','"+aadhar+"')";
                c.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null, "Employee added");
                setVisible(false);

            }catch (Exception E){
                e.paramString();
            }
        }else{
            setVisible(false);
        }

    }

    public static void main(String[] args) {
        new AddEmployee();

    }
}
