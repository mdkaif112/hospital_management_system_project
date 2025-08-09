package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class room extends JFrame {

    JTable table;
     room() {

         JPanel panel = new JPanel();
         panel.setBounds(0,0,1950,1000 );
         panel.setBackground(new Color(103,216,250));
         panel.setLayout(null);
         add(panel);

         table = new JTable();
         table.setBounds(20,50,1000,280);
         table.setBackground(new Color(184, 164, 236));
         table.setFont(new Font("serif", Font.PLAIN, 20));
         panel.add(table);

         try{
             conn c= new conn();
             String q= "select * from rooms ";
             ResultSet resultSet = c.statement.executeQuery(q);
             table.setModel(DbUtils.resultSetToTableModel(resultSet));
         }catch (Exception e){
             e.printStackTrace();
         }

       JLabel label1 = new JLabel(" ROOM_NO ");
         label1.setBounds(18,35,130,15);
         label1.setFont(new Font("Tahoma", Font.BOLD,12));
         panel.add(label1);

         JLabel label2 = new JLabel(" AVAILABILITY ");
         label2.setBounds(270,35,130,15);
         label2.setFont(new Font("Tahoma", Font.BOLD,12));
         panel.add(label2);

         JLabel label3 = new JLabel(" CHARGES ");
         label3.setBounds(550,35,130,15);
         label3.setFont(new Font("Tahoma", Font.BOLD,12));
         panel.add(label3);

         JLabel label4 = new JLabel(" ROOM TYPE ");
         label4.setBounds(800,35,130,15);
         label4.setFont(new Font("Tahoma", Font.BOLD,12));
         panel.add(label4);

         JButton back = new JButton("back");
         back.setBounds(350, 600,250,25);
         back.setFont(new Font("serif", Font.PLAIN, 20));
        panel.add(back);
         back.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 setVisible(false);
             }
         });


         setUndecorated(true);
         setSize(1700,732);
         setLayout(null);
         setLocation(0, 93);
         setVisible(true);
     }
     public static void main(String[] args){
         new room ();

     }
}
