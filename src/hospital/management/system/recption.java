package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class recption extends JFrame {
 recption(){

     JPanel panel= new JPanel();
     panel.setLayout(null);
     panel.setBounds(0,40,1950,1090);
   panel.setBackground(new Color(103,216,250));
     add(panel);

    JPanel panel1= new JPanel();
    panel1.setLayout(null);
    panel1.setBounds(0, 2,1530,400);
   // panel1.setBackground(new Color(124,245,35));
    add(panel1);

     ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/HOSPITAL-logo .png"));
     Image image1 = i11.getImage().getScaledInstance(85,75,Image.SCALE_DEFAULT);
     ImageIcon i22 = new ImageIcon(image1);
     JLabel lable1 =new JLabel(i22);
     lable1.setBounds( 650,-180,1500,400);
     panel1.add(lable1);


     ImageIcon i1 =new ImageIcon(ClassLoader.getSystemResource("icon/home.png"));
    Image image =i1.getImage().getScaledInstance(60,40,Image.SCALE_DEFAULT);
   ImageIcon i2 = new ImageIcon(image);
   JLabel lable = new JLabel(i2);
   lable.setBounds(-20,-25,100,90);
 panel1.add(lable);

 JButton button= new JButton("add patients");
 button.setBounds(60,10,110,25);
panel1.add(button);
button.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
     new add_patient();
    }
});

     JButton button1= new JButton("admit patients");
     button1.setBounds(155,10,130,25);
     panel1.add(button1);
     button1.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
         new NEW_PATIENT();

         }
     });

     JButton button2= new JButton("Appointments");
     button2.setBounds(270 ,10,120,25);
     panel1.add(button2);
     button2.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
        new appointments();
         }
     });

     JButton button3= new JButton("doctors info");
     button3.setBounds(370 ,10,120,25);
     panel1.add(button3);
     button3.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
           new doctors_info();
         }
     });

     JButton button4= new JButton("patients info");
     button4.setBounds(480 ,10,120,25);
     panel1.add(button4);
     button4.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
           new patient_info();
         }
     });
     JButton button5= new JButton("patient discharge");
     button5.setBounds(590 ,10,140,25);
     panel1.add(button5);
     button5.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
          new patient_disscharge();
         }
     });
     JButton button6= new JButton("update patient details");
     button6.setBounds(720 ,10,170,25);
     panel1.add(button6);
     button6.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
         new patient_update();
         }
     });

     JButton button10= new JButton("rooms");
     button10.setBounds(880 ,10,100,25);
     panel1.add(button10);
     button10.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
             new room();
         }
     });
     JButton button9= new JButton("logout");
     button9.setBounds(970 ,10,120,25);
     panel1.add(button9);
     button9.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
             setVisible(false);
          new login();

         }
     });

     setSize(1950,1090);
     getContentPane().setBackground(Color.WHITE);
     setLayout(null);
     setVisible(true);

 }
    public static void main(String[] args) {
       new recption();
    }
}
