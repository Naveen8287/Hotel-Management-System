package Hotel.Management.System;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddDriver extends JFrame implements ActionListener {

    JTextField nametext,agetext ,CarCtext,CarNtext,loctext;
    JComboBox  comboBox,comboBox1;
    JButton add,  back;

    AddDriver(){

      JPanel panel = new JPanel();
      panel.setBounds(5,5,890, 490);
      panel.setBackground(new Color(3,45,48));
      panel.setLayout(null);
      add(panel);


      JLabel name = new JLabel("NAME");
      name.setBounds(64,70,102,22);
      name.setFont(new Font("Tahoma", Font.BOLD, 14));
      name.setForeground(Color.WHITE);
      panel.add(name);
      nametext = new JTextField();
      nametext.setBounds(174,70,156,20);
      nametext.setForeground(Color.WHITE);
      nametext.setFont(new Font("Tahoma", Font.BOLD, 14));
      nametext.setBackground(new Color(16,108,115));
      panel.add(nametext);


      JLabel age = new JLabel("AGE");
      age.setBounds(64,110,102,22);
      age.setFont(new Font("Tahoma", Font.BOLD, 14));
      age.setForeground(Color.WHITE);
      panel.add(age);
      agetext = new JTextField();
      agetext.setBounds(174,110,156,20);
      agetext.setForeground(Color.WHITE);
      agetext.setFont(new Font("Tahoma", Font.BOLD, 14));
      agetext.setBackground(new Color(16,108,115));
      panel.add(agetext);



      JLabel gender = new JLabel("GENDER");
      gender.setBounds(64,150,102,22);
      gender.setFont(new Font("Tahoma", Font.BOLD, 14));
      gender.setForeground(Color.WHITE);
      panel.add(gender);

      comboBox =  new JComboBox(new String[]{"male", "Female"});
      comboBox.setBounds(176,150,154,20);
      comboBox.setForeground(Color.WHITE);
      comboBox.setFont(new Font("Tahoma", Font.BOLD, 14));
      comboBox.setBackground(new Color(16,108,115));
      panel.add(comboBox);




      JLabel Company = new JLabel("CAR COMP");
      Company.setBounds(64,190,110,22);
      Company.setFont(new Font("Tahoma", Font.BOLD, 14));
      Company.setForeground(Color.WHITE);
      panel.add(Company);
      CarCtext = new JTextField();
      CarCtext.setBounds(174,190,156,20);
      CarCtext.setForeground(Color.WHITE);
      CarCtext.setFont(new Font("Tahoma", Font.BOLD, 14));
      CarCtext.setBackground(new Color(16,108,115));
      panel.add(CarCtext);




      JLabel Carname = new JLabel("CAR NAME ");
      Carname.setBounds(64,230,102,22);
        Carname   .setFont(new Font("Tahoma", Font.BOLD, 14));
      Carname.setForeground(Color.WHITE);
      panel.add(Carname);
      CarNtext = new JTextField();
      CarNtext.setBounds(174,230,156,20);
      CarNtext.setForeground(Color.WHITE);
      CarNtext.setFont(new Font("Tahoma", Font.BOLD, 14));
      CarNtext.setBackground(new Color(16,108,115));
      panel.add(CarNtext);


      JLabel available = new JLabel("AVAILABLE");
      available.setBounds(64,270,102,22);
      available.setFont(new Font("Tahoma", Font.BOLD, 14));
      available.setForeground(Color.WHITE);
      panel.add(available);

      comboBox1 =  new JComboBox(new String[]{"YES", "NO"});
      comboBox1.setBounds(176,270,154,20);
      comboBox1.setForeground(Color.WHITE);
      comboBox1.setFont(new Font("Tahoma", Font.BOLD, 14));
      comboBox1.setBackground(new Color(16,108,115));
      panel.add(comboBox1);

      JLabel  loc = new JLabel(" LOCATION ");
      loc.setBounds(64,310,102,22);
      loc.setFont(new Font("Tahoma", Font.BOLD, 14));
      loc.setForeground(Color.WHITE);
      panel.add(loc);
      loctext = new JTextField();
      loctext.setBounds(174,310,156,20);
      loctext.setForeground(Color.WHITE);
      loctext.setFont(new Font("Tahoma", Font.BOLD, 14));
      loctext.setBackground(new Color(16,108,115));
      panel.add(loctext);


      add = new JButton("ADD");
      add.setBounds(64,380,111,33);
      add.setBackground(Color.BLACK);
      add.setForeground(Color.WHITE);
      add.addActionListener(this);
      panel.add(add);


      back = new JButton("BACK");
      back.setBounds(198,380,111,33);
      back.setBackground(Color.BLACK);
      back.setForeground(Color.WHITE);
      back.addActionListener(this);

      panel.add(back);

      ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/license.png"));
      Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
      ImageIcon imageIcon1 = new ImageIcon(image);
      JLabel label1 = new JLabel(imageIcon1);
      label1.setBounds(500,60,300,300);
      panel.add(label1);

      JLabel label = new JLabel("ADD DRIVER");
      label.setBounds(194,10,200,22);
      label.setForeground(Color.WHITE);
      label.setFont(new Font("Tahoma", Font.BOLD, 22));
      panel.add(label);

      setUndecorated(true);
      setLocation(20,200);
      setLayout(null);
      setSize(900, 500);
      setVisible(true);

  }

    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource()==add){
          String name = nametext.getText();
          String age = agetext.getText();
          String gender = (String) comboBox.getSelectedItem();
          String Company = CarCtext.getText();
          String Carname  = CarNtext.getText();
          String available = (String) comboBox1.getSelectedItem();
          String location = loctext.getText();

          try{
              conn c = new conn();
              String q = "insert into driver values('"+name+"','"+age+"','"+gender+"','"+Company+"','"+Carname+"','"+available+"','"+location+"')";
              c.statement.executeUpdate(q);
              JOptionPane.showMessageDialog(null, "Driver Added");

              setVisible(false);

          }catch (Exception E){
              E.printStackTrace();
          }



      }else {
          setVisible(false);
      }






    }

    public static void main(String[] args) {
        new AddDriver();

    }
}
