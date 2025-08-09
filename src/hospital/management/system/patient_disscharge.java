package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import javax.swing.event.AncestorListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class patient_disscharge extends JFrame implements ActionListener {
    Choice patientid;
    JLabel labelrno;
    JLabel labelINT;
    JLabel labelOTM;
    JTable table;
    JPanel panelhistory;
    patient_disscharge(){

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,5,1430,722);
        panel.setBackground(new Color(255, 255, 255));
        add(panel);


        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/history icon.png"));
        Image image =imageIcon.getImage().getScaledInstance(35,26,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(image);
        JButton lable = new JButton(i2);
        lable.setBounds(1130,65,35,28);
        panel.add(lable);
        lable.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    conn c = new conn();
                    table = new JTable();
                    table.setBounds(2,25,740,300);
                    table.setBackground(new Color(122, 126, 122));
                    table.setFont(new Font("serif", Font.PLAIN, 14));
                    panelhistory.add(table);

                    ResultSet rs = c.statement.executeQuery("select * from discharge_histroy;");

                    table.setModel(DbUtils.resultSetToTableModel(rs));

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "no histroy");
                    ex.printStackTrace();
                }
            }
        });


        panelhistory = new JPanel();
        panelhistory.setLayout(null);
        panelhistory.setBounds(640,110,740,300);
        panelhistory.setBackground(new Color(255, 255, 255));
        panel.add(panelhistory);

        JButton disscharge_history =new JButton(" DISSCHARGE HISTORY");
        disscharge_history.setBounds(1150,65,190,30);
        disscharge_history.setFont(new Font("serif", Font.PLAIN, 14));
        panel.add(disscharge_history);

        disscharge_history.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    conn c = new conn();
                    table = new JTable();
                    table.setBounds(2,25,740,300);
                    table.setBackground(new Color(122, 126, 122));
                    table.setFont(new Font("serif", Font.PLAIN, 14));
                    panelhistory.add(table);

                    ResultSet rs = c.statement.executeQuery("select * from discharge_histroy;");

                    table.setModel(DbUtils.resultSetToTableModel(rs));

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "no histroy");
                    ex.printStackTrace();
                }
            }
        });

        JLabel labelcheckout = new JLabel("PATIENT DISSCHARGE");
        labelcheckout.setLayout(null);
        labelcheckout.setBounds(550,10 ,450,60);
        labelcheckout.setFont(new Font("serif",Font.BOLD,35));
        panel.add(labelcheckout);

        JLabel labelpatientid = new JLabel("PATIENT ID                   :");
        labelpatientid.setLayout(null);
        labelpatientid.setBounds(60, 100,300,30);
        labelpatientid.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatientid);
        patientid= new Choice();
        patientid.setBounds(280,105,300,20);
        patientid.setFont(new Font("serif", Font.BOLD, 15));
      panel.add(patientid);

       try{
           conn c = new conn();
           ResultSet resultSet = c.statement.executeQuery("select * from patients_info");
           while (resultSet.next()){
               patientid.add(resultSet.getString("patients_id"));
           }
       }catch (Exception e){
           e.printStackTrace();
       }
         JLabel labelpatients_name = new JLabel("PATIENT NAME             :");
        labelpatients_name.setLayout(null);
         labelpatients_name.setBounds(60,150,300,30);
         labelpatients_name.setFont(new Font("Arial",Font.BOLD,20));
         panel.add(labelpatients_name);
         //panel
         JPanel panelpatients_name = new JPanel();
         panelpatients_name.setBounds(300,155,300,20);
         panelpatients_name.setFont(new Font("serif", Font.BOLD, 15));
         panel.add(panelpatients_name);
         //lable
         JLabel panellablepatient_name = new JLabel();
         panellablepatient_name.setBounds(10,1,200,20);
         panelpatients_name.add(panellablepatient_name);

        JLabel labelpatients_age = new JLabel("PATIENT AGE               :");
        labelpatients_age.setLayout(null);
        labelpatients_age.setBounds(60,200,300,30);
        labelpatients_age.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_age);

        JPanel panelpatients_age = new JPanel();
        panelpatients_age.setBounds(300,205,300,20);
        panelpatients_age.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_age);

        JLabel panellablepatient_age = new JLabel();
        panellablepatient_age.setBounds(10,1,200,20);
        panelpatients_age.add(panellablepatient_age);



        JLabel labelpatients_gender = new JLabel("PATIENT GENDER        :");
        labelpatients_gender.setBounds(60,250,300,30);
        labelpatients_gender.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_gender);
        JPanel panelpatients_gender = new JPanel();
        panelpatients_gender.setBounds(300,255,300,20);
        panelpatients_gender.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_gender);
        JLabel panellablepatient_gender = new JLabel();
        panellablepatient_gender.setBounds(10,1,200,20);
        panelpatients_gender.add(panellablepatient_gender);

        JLabel labelpatients_disease = new JLabel("PATIENT DISEASE       :");
        labelpatients_disease.setBounds(60,300,300,30);
        labelpatients_disease.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_disease);
        //panel
        JPanel panelpatients_disease = new JPanel();
        panelpatients_disease.setBounds(300,305,300,20);
        panelpatients_disease.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_disease);
        //lablw
        JLabel panellablepatient_disease = new JLabel();
        panellablepatient_disease.setBounds(10,1,200,20);
        panelpatients_disease.add(panellablepatient_disease);

// OPEN ROOM
        JLabel labelroomno = new JLabel("ROOM NO                    :");
        labelroomno.setBounds(60, 350,300,30);
        labelroomno.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelroomno);

        JPanel panelpatients_room = new JPanel();
        panelpatients_room.setBounds(300,355,300,20);
        panelpatients_room.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_room);
        JLabel panellablepatient_room = new JLabel();
        panellablepatient_room.setBounds(10,1,200,20);
        panelpatients_room.add(panellablepatient_room);
        // CLOSE ROO
        JLabel labelpatients_contact = new JLabel("PATIENT CONCTACT   :");
        labelpatients_contact.setBounds(60,400,300,30);
        labelpatients_contact.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_contact);
        JPanel panelpatients_contact = new JPanel();
        panelpatients_contact.setBounds(300,405,300,20);
        panelpatients_contact.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_contact);
        JLabel panellablepatient_contact = new JLabel();
        panellablepatient_contact.setBounds(10,1,200,20);
        panelpatients_contact.add(panellablepatient_contact);



        JLabel labelpatients_address = new JLabel("PATIENT ADDRESS     :");
        labelpatients_address.setBounds(60,450,300,30);
        labelpatients_address.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_address);
        JPanel panelpatients_address = new JPanel();
        panelpatients_address.setBounds(300,455,300,20);
        panelpatients_address.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_address);
        JLabel panellablepatient_address = new JLabel();
        panellablepatient_address.setBounds(10,1,200,20);
        panelpatients_address.add(panellablepatient_address);

        JLabel labelpatients_deposit = new JLabel("PATIENT DEPOSIT      :");
        labelpatients_deposit.setBounds(60,500,300,30);
        labelpatients_deposit.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelpatients_deposit);
        JPanel panelpatients_deposit = new JPanel();
        panelpatients_deposit.setBounds(300,505,300,20);
        panelpatients_deposit.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_deposit);
        JLabel panellablepatient_deposit = new JLabel();
        panellablepatient_deposit.setBounds(10,1,200,20);
        panelpatients_deposit.add(panellablepatient_deposit);

//TIME
        JLabel labelintime = new JLabel("IN-TIME                       :");
        labelintime.setBounds(60, 550,300,30);
        labelintime.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelintime);

        JPanel panelpatients_intime = new JPanel();
        panelpatients_intime.setBounds(300,555,300,20);
        panelpatients_intime.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_intime);

        JLabel panellablepatient_intime = new JLabel();
        panellablepatient_intime.setBounds(10,1,200,20);
        panelpatients_intime.add(panellablepatient_intime);
// CLOSE TIME

        JLabel labelOUTTIME = new JLabel("OUT-TIME                   :");
        labelOUTTIME.setBounds(60, 600,300,30);
        labelOUTTIME.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelOUTTIME);

        JPanel panelpatients_outtime = new JPanel();
        panelpatients_outtime.setBounds(300,605,300,20);
        panelpatients_outtime.setFont(new Font("serif", Font.BOLD, 15));
        panel.add(panelpatients_outtime);
        Date  date = new Date();
        JLabel panellablepatient_outtime = new JLabel(""+date);
        panellablepatient_outtime.setBounds(10,1,200,20);
        panelpatients_outtime.add(panellablepatient_outtime);

        JLabel deposit  = new JLabel("AMMOUNT PAID  :");
        deposit.setBounds(750,490,260,60);
        deposit.setFont(new Font("Tahoma",Font.BOLD,18));
        deposit.setForeground(Color.black);
        panel.add(deposit);
        JTextField textFieldDeposit = new JTextField();
        textFieldDeposit.setBounds(980,510,175,20);
        panel.add(textFieldDeposit);

        JLabel remaning  = new JLabel("REMANING AMMOUNT:");
        remaning.setBounds(750,530,260,60);
        remaning.setFont(new Font("Tahoma",Font.BOLD,18));
        remaning.setForeground(Color.black);
        panel.add(remaning);
        JTextField textFieldremaing = new JTextField();
        textFieldremaing.setBounds(980,550,175,18);
        panel.add(textFieldremaing);
        JLabel refund  = new JLabel("REFUND AMMOUNT:");
        refund.setBounds(750,570,260,60);
        refund.setFont(new Font("Tahoma",Font.BOLD,18));
        refund.setForeground(Color.black);
        panel.add(refund);
        JTextField textFieldrefund = new JTextField();
        textFieldrefund.setBounds(980,590,175,18);
        panel.add(textFieldrefund);

       JButton discharge = new JButton("DISCHARGE");
       discharge.setBounds(650,640,180,40);
       discharge.setFont(new Font("serif",Font.BOLD,18));
       panel.add(discharge);
       discharge.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {

               conn c = new conn();
               String s1 = patientid.getSelectedItem();
               String s2 = panellablepatient_name.getText();
               String s3 = panellablepatient_age.getText();
               String s4 = panellablepatient_gender.getText();
               String s5 = panellablepatient_disease.getText();
               String s6 = panellablepatient_room.getText();
               String s7 = panellablepatient_contact.getText();
               String s8 = panellablepatient_address.getText();
               String s9 = panellablepatient_deposit.getText();
               String s10 = panellablepatient_intime.getText();
               String s11 = panellablepatient_outtime.getText();
               String remaing = textFieldremaing.getText();

               try {
                   int remainingAmount = Integer.parseInt(remaing);
                   if (remainingAmount == 0) {
                       String deleteAppointments = "DELETE FROM appointments WHERE patients_id = '" + s1 + "'";
                       c.statement.executeUpdate(deleteAppointments);
                       String updateRoom = "UPDATE rooms SET Availability = 'available' WHERE room_no = '" + s6 + "'";
                       c.statement.executeUpdate(updateRoom);
                       String insert = "insert into discharge_histroy values ('" + s1 + "','" + s2 + "','" + s3 + "', '" + s4 + "','" + s5 + "','" + s6 + "','" + s7 + "','" + s8 + "','" + s9 + "','" + s10 + "','" + s11 + "')";
                       c.statement.executeUpdate(insert);
                       String deleteQuery = "DELETE FROM patients_info WHERE patients_id = '" + s1 + "'";
                       c.statement.executeUpdate(deleteQuery);

                       JOptionPane.showMessageDialog(null, "discharged successfully");
                       setVisible(false);
                   } else {
                       JOptionPane.showMessageDialog(null, "clear the remaning ammount");
                   }
               }
               catch(SQLException ex){
                   ex.printStackTrace();
               }

           }
       });

        JButton check = new JButton("CHECK");
        check.setBounds(380,640,160,40);
        check.setFont(new Font("serif",Font.BOLD,20));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                conn c = new conn();
                try{
                   ResultSet resultSet = c.statement.executeQuery("select * from patients_info where patients_id = '"+patientid.getSelectedItem()+"'");
                   while (resultSet.next()){
                       panellablepatient_name.setText(resultSet.getString("patients_name"));
                       panellablepatient_age.setText(resultSet.getString("patients_age"));
                       panellablepatient_gender.setText(resultSet.getString("patients_gender"));
                       panellablepatient_disease.setText(resultSet.getString("patients_disease"));
                       panellablepatient_room.setText(resultSet.getString("room"));
                       panellablepatient_contact.setText(resultSet.getString("patients_contact"));
                       panellablepatient_address.setText(resultSet.getString("patients_address"));
                       panellablepatient_deposit.setText(resultSet.getString("patients_deposit"));
                       panellablepatient_intime.setText(resultSet.getString("time"));
                       textFieldDeposit.setText(resultSet.getString("patients_deposit"));
                       ResultSet resultSet1 = c.statement.executeQuery("select*from rooms where room_no = '"+panellablepatient_room.getText()+"'");
                       while (resultSet1.next()) {
                           String PriceStr = resultSet1.getString("price");
                           int price = Integer.parseInt(PriceStr);
                           int depsit = Integer.parseInt(textFieldDeposit.getText());
                           int ammountpaid = price - depsit;
                           if(ammountpaid>0) {
                               textFieldremaing.setText("" + ammountpaid);
                               textFieldrefund.setText(""+0);
                           }else {
                               textFieldremaing.setText(""+0);
                               int u= ammountpaid*(-1);
                               textFieldrefund.setText("" +u);
                           }

                       }
                   }


                }catch (Exception E){
                    E.printStackTrace();
                }
            }
        });
        JButton BACK = new JButton("BACK");
        BACK.setBounds(100,640,160,40);
        BACK.setFont(new Font("serif",Font.BOLD,20));
        panel.add(BACK);
        BACK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             setVisible(false);
            }
        });


      setUndecorated(true);
        setSize(1440,731);
        setLocation(0,93);
        setLayout(null);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }
    public static void main(String[] args) {
        new patient_disscharge();
    }


}
