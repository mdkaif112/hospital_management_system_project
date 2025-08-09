package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class login extends JFrame implements ActionListener {

    JTextField textField;
    JPasswordField passwordField;
    JButton b1,b2;

    login(){


        JLabel namelabel= new JLabel("user name :");
        namelabel.setBounds(200,100,100,30);
        namelabel.setFont(new Font( "Tahoma",Font.BOLD,15));
        namelabel.setForeground(Color.WHITE);
        add(namelabel);
        // for password
       JLabel password = new JLabel("password   :");
       password.setBounds(200,150,100,30);
       password.setFont(new Font("Tahoma",Font.BOLD,15));
        password.setForeground(Color.WHITE);
       add(password);

       textField= new JTextField();
       textField.setBounds(300,100,150,30);
       textField.setFont(new Font("Tahoma",Font.PLAIN,15));
       add(textField);

       passwordField= new JPasswordField();
       passwordField.setBounds(300,150,150,30);
       passwordField.setFont(new Font("Tahoma",Font.PLAIN,15));
       add(passwordField);



       b1= new JButton("LOGIN");
       b1.setBounds(210,200,120,30);
       b1.setFont(new Font("serif", Font.BOLD,14));
       b1.addActionListener(this);
        add(b1);


        b2= new JButton("BACK");
        b2.setBounds(335,200,120,30);
        b2.setFont(new Font("serif", Font.BOLD,14));
        b2.addActionListener(this);
        add(b2);

//       // background image
//        ImageIcon image= new ImageIcon(ClassLoader.getSystemResource("icon/reciption.jpg"));
//        JLabel backgroundimg=new JLabel(image);
//        backgroundimg.setBounds(0,0,700,400);
//        add(backgroundimg);
        ImageIcon imageIcon=new ImageIcon(ClassLoader.getSystemResource("icon/reciption .jpg"));
        Image i1=imageIcon.getImage().getScaledInstance(700,400,Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label =new JLabel(imageIcon1);
        label.setBounds(0,0,700,400);
        add(label);

        getContentPane().setBackground(new Color(103,216,250));
       setSize(700,400);
       setLocation(350,200);
       setLayout(null);
       setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==b1){
         try{
          conn c= new conn();
          String user= textField.getText();
          String password =passwordField.getText();
          String q= "select * from login where ID='"+user+"' and password = '"+password+"'";
             ResultSet resultSet= c.statement.executeQuery(q);

           if(resultSet.next()){
               new recption();
               setVisible(false);
           }else {
               JOptionPane.showMessageDialog(null,"invalid ");
           }


         }catch (Exception E){
             E.printStackTrace();
         }
        }else{
      System.exit(10);
        }
    }
    public static void main(String [] args)
    {
   new login();
    }


}
