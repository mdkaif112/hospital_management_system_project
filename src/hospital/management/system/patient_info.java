package hospital.management.system;

import net.proteanit.sql.DbUtils;
import org.w3c.dom.html.HTMLTableColElement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class patient_info extends JFrame {
    JTable table;
   patient_info()  {

       JPanel panel= new JPanel();
       panel.setBounds(10, 10 ,1415,710);
       panel.setBackground(new Color(255, 255, 255));
       panel.setLayout(null);
       add(panel);

       JButton back = new JButton("BACK");
       back.setBounds(600,600,220,30);
       back.setFont(new Font("serif",Font.BOLD,20));
       panel.add(back);
       back.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               setVisible(false);
           }
       });

       JLabel id = new JLabel("PATIENT ID ");
       id.setBounds(5,1,120,60);
       id.setFont(new Font("Tahoma",Font.BOLD,16));
       id.setForeground(Color.black);
       panel.add(id);
       JLabel name = new JLabel("NAME");
       name.setBounds(150,1,120,60);
       name.setFont(new Font("Tahoma",Font.BOLD,16));
       name.setForeground(Color.black);
       panel.add(name);

       JLabel age = new JLabel("AGE");
       age.setBounds(290,1,120,60);
       age.setFont(new Font("Tahoma",Font.BOLD,16));
       age.setForeground(Color.black);
       panel.add(age);
       JLabel gender = new JLabel("GENDER");
       gender.setBounds(430,1,120,60);
       gender.setFont(new Font("Tahoma",Font.BOLD,16));
       gender.setForeground(Color.black);
       panel.add(gender);
       JLabel diseases = new JLabel("DISEASE");
       diseases.setBounds(560,1,120,60);
       diseases.setFont(new Font("Tahoma",Font.BOLD,16));
       diseases.setForeground(Color.black);
       panel.add(diseases);
       JLabel room= new JLabel("ROOM");
       room.setBounds(710,1,120,60);
       room.setFont(new Font("Tahoma", Font.BOLD,16));
       room.setForeground(Color.black);
       panel.add(room);

       JLabel  labeldate= new JLabel("DATE");
       labeldate .setBounds(850,1,120,60);
       labeldate.setFont(new Font("Tahoma", Font.BOLD,16));
       labeldate.setForeground(Color.black);
       panel. add(labeldate);

       JLabel contact  = new JLabel("CONTACT");
       contact.setBounds(990,1,120,60);
       contact.setFont(new Font("Tahoma",Font.BOLD,16));
       contact.setForeground(Color.black);
       panel.add(contact);

       JLabel Address  = new JLabel("ADDRESS");
       Address.setBounds(1135,1,120,60);
       Address.setFont(new Font("Tahoma",Font.BOLD,16));
       Address.setForeground(Color.black);
       panel.add(Address);

       JLabel deposit  = new JLabel("DEPOSIT");
       deposit.setBounds(1280,1,120,60);
       deposit.setFont(new Font("Tahoma",Font.BOLD,16));
       deposit.setForeground(Color.black);
       panel.add(deposit);


       table = new JTable();
       table.setBounds(0, 40,1415,710);
       table.setBackground(new Color(184, 164, 236));
       table.setFont(new Font("Serif",Font.PLAIN,14));
       panel.add(table);

       try{
           conn c = new conn();
           String q= "select * from patients_info";
           ResultSet resultSet = c.statement.executeQuery(q);
           table.setModel(DbUtils.resultSetToTableModel(resultSet));

       }catch (Exception e){
           e.printStackTrace();
       }

setUndecorated(true);
   setSize(1700,732);
   setLayout(null);
   setLocation(0,93);
setVisible(true);


  }
    public static void main(String[] args) {
        new patient_info();
    }
}
