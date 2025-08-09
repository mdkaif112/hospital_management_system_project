package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class check_rooms extends JFrame {

    JTable table;
    check_rooms() {

        JPanel panel = new JPanel();
        panel.setBounds(0,0,500,450 );
        panel.setBackground(new Color(255, 255, 255));
        panel.setLayout(null);
        add(panel);

        table = new JTable();
        table.setBounds(20,50,340,255);
        table.setBackground(new Color(96, 223, 223));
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
        label1.setFont(new Font("Tahoma", Font.BOLD,10));
        panel.add(label1);

        JLabel label2 = new JLabel(" AVAILABILITY ");
        label2.setBounds(105,35,130,15);
        label2.setFont(new Font("Tahoma", Font.BOLD,10));
        panel.add(label2);

        JLabel label3 = new JLabel(" CHARGES ");
        label3.setBounds(190,35,130,15);
        label3.setFont(new Font("Tahoma", Font.BOLD,10));
        panel.add(label3);

        JLabel label4 = new JLabel(" ROOM TYPE ");
        label4.setBounds(275,35,130,15);
        label4.setFont(new Font("Tahoma", Font.BOLD,10));
        panel.add(label4);

        JButton back = new JButton("back");
        back.setBounds(115, 330,180,25);
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        setUndecorated(true);
        setSize(400,400);
        setLayout(null);
        setLocation(550,330);
        setVisible(true);
    }
    public static void main(String[] args){
        new check_rooms ();

    }
}
