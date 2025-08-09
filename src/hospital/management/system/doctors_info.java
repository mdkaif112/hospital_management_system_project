package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class doctors_info extends JFrame {
    JTable table;
    doctors_info(){

        JPanel panel= new JPanel();
        panel.setBounds(10, 10 ,1415,710);
        panel.setBackground(new Color(255, 255, 255));
        panel.setLayout(null);
        add(panel);
        JLabel id = new JLabel("DOCTORS ID ");
        id.setBounds(5,1,120,60);
        id.setFont(new Font("Tahoma",Font.BOLD,16));
        id.setForeground(Color.black);
        panel.add(id);


        JLabel name = new JLabel("DOCORS NAME");
        name.setBounds(360,1,180,60);
        name.setFont(new Font("Tahoma",Font.BOLD,16));
        name.setForeground(Color.black);
        panel.add(name);

        JLabel specialization = new JLabel("SPECIALIZATION");
        specialization.setBounds(710,1,200,60);
        specialization.setFont(new Font("Tahoma",Font.BOLD,16));
        specialization.setForeground(Color.black);
        panel.add(specialization);

        JLabel contact  = new JLabel("CONTACT");
        contact.setBounds(1060,1,120,60);
        contact.setFont(new Font("Tahoma",Font.BOLD,16));
        contact.setForeground(Color.black);
        panel.add(contact);
        table = new JTable();
        table.setBounds(0, 40,1415,710);
        table.setBackground(new Color(193, 142, 72));
        table.setFont(new Font("Serif",Font.PLAIN,14));
        try{
            conn c = new conn();
            String q= "select * from doctor_info";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }


        panel.add(table);
        setUndecorated(true);
        setSize(1700,732);
        setLayout(null);
        setLocation(0,93);
        setVisible(true);
    }
    public static void main(String[] args) {
        new doctors_info();
    }
}
