package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NEW_PATIENT extends JFrame implements ActionListener {

    JComboBox comboBox;
    JTextField textFieldcontact, textname,textFieldAddress,textFieldDeposit,textFieldage, textFielddiseases;
    JRadioButton r1,r2;
    Choice c1,patientid;
    JLabel date,labelgender;
    JButton b1,b2;
    JTable table;
   JPanel panelgender;

    NEW_PATIENT() {

        JPanel panel= new JPanel();
        panel.setBounds(5,5,840,540);
        //panel.setBackground(new Color(255, 255, 255));
        panel.setLayout(null);
        add(panel);

        JLabel labelname = new JLabel("PATIENT ADIMISSTION FORM");
        labelname.setBounds(120,9,650,80);
        labelname.setFont(new Font("Tahoma",Font.BOLD,40));
        panel.add(labelname);

        JLabel id = new JLabel("ID              :");
        id.setBounds(60,69,120,60);
        id.setFont(new Font("Tahoma",Font.BOLD,18));
        id.setForeground(Color.black);
        panel.add(id);
        patientid = new Choice();
        patientid.setBounds(180,90,175,20);
      panel.add(patientid);
        try{
            conn c = new conn();
            ResultSet resultSet =c.statement.executeQuery("select * from newpatients");
            while (resultSet.next()){
                patientid.add(resultSet.getString("patients_id"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

//name
        JLabel name = new JLabel("NAME       :");
        name.setBounds(60,110,120,60);
        name.setFont(new Font("Tahoma",Font.BOLD,18));
        name.setForeground(Color.black);
        panel.add(name);
        textname = new JTextField();
        textname.setBounds(180,130,175,20);
        panel.add(textname);
        // close name

        // age
        JLabel age = new JLabel("AGE           :");
        age.setBounds(60,150,120,60);
        age.setFont(new Font("Tahoma",Font.BOLD,18));
        age.setForeground(Color.black);
        panel.add(age);
        textFieldage = new JTextField();
        textFieldage.setBounds(180,170,175,20);
        panel.add(textFieldage);
// close age
        //gender
        JLabel gender = new JLabel("GENDER   :");
        gender.setBounds(60,190,120,60);
        gender.setFont(new Font("Tahoma",Font.BOLD,18));
        gender.setForeground(Color.black);
        panel.add(gender);
         panelgender = new JPanel();
         panelgender.setLayout(null);
        panelgender.setBounds(180,210,150,20);
        panel.add(panelgender);
        labelgender = new JLabel();
        labelgender.setLayout(null);
        labelgender.setBounds(0,0,150,20);
        panelgender.add(labelgender);

//        r1= new JRadioButton("male");
//        r1.setFont(new Font("serif",Font.BOLD,14));
//        r1.setForeground( Color.black);
//        r1.setBounds(180,190,80,60);
//         panel.add(r1);
//
//        r2= new JRadioButton("female");
//        r2.setFont(new Font("serif",Font.BOLD,14));
//        r2.setForeground( Color.black);
//        r2.setBounds(240,190,80,60);
//        panel.add(r2);

        //Disease
        JLabel diseases = new JLabel("DISEASE   :");
        diseases.setBounds(60,230,120,60);
        diseases.setFont(new Font("Tahoma",Font.BOLD,18));
        diseases.setForeground(Color.black);
        panel.add(diseases);
        textFielddiseases = new JTextField();
        textFielddiseases.setBounds(180,250,175,20);
        panel.add(textFielddiseases);

         JLabel room= new JLabel("ROOMS     :");
         room.setBounds(60,270,120,60);
         room.setFont(new Font("Tahoma", Font.BOLD,18));
         room.setForeground(Color.black);
         panel. add(room);

// rooms

        c1 = new Choice();
         try{
             conn c = new conn();
             ResultSet resultSet = c.statement.executeQuery("select * from rooms");
             while (resultSet.next()) {
                 c1.add(resultSet.getString("room_no"));
             }

         }catch (Exception e){
             e.printStackTrace();
         }
        c1. setBounds(180,290,90,20);

        c1.setFont(new Font("serif",Font.BOLD,15));
        panel.add(c1);


// end rooms

        //search room
        JButton searchrooms = new JButton("search rooms");
        searchrooms.setBounds(550,80,210,30);
        searchrooms.setFont(new Font("serif",Font.BOLD,15));
        searchrooms.setForeground(Color.GRAY);
         panel.add(searchrooms);
        searchrooms.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new check_rooms();
            }
        });


        JLabel  labeldate= new JLabel("TIME         :");
        labeldate .setBounds(60,305,120,60);
        labeldate.setFont(new Font("Tahoma", Font.BOLD,18));
        labeldate.setForeground(Color.black);
        panel. add(labeldate);

        Date currentdate = new Date();

        date= new JLabel(""+currentdate);
        date.setBounds(184,301,300,70);
        date.setFont(new Font("Tahoma",Font.BOLD,14));
         panel.add(date);

        JLabel contact  = new JLabel("CONTACT :");
        contact.setBounds(60,340,120,60);
        contact.setFont(new Font("Tahoma",Font.BOLD,18));
        contact.setForeground(Color.black);
        panel.add(contact);
        textFieldcontact = new JTextField();
        textFieldcontact.setBounds(180,360,175,20);
        panel.add(textFieldcontact);


        JLabel Address  = new JLabel("ADDRESS  :");
        Address.setBounds(60,380,120,60);
        Address.setFont(new Font("Tahoma",Font.BOLD,18));
        Address.setForeground(Color.black);
        panel.add(Address);
        textFieldAddress = new JTextField();
        textFieldAddress.setBounds(180,400,175,20);
        panel.add(textFieldAddress);


        JLabel deposit  = new JLabel("DEPOSIT  :");
        deposit.setBounds(60,420,120,60);
        deposit.setFont(new Font("Tahoma",Font.BOLD,18));
        deposit.setForeground(Color.black);
        panel.add(deposit);
        textFieldDeposit = new JTextField();
        textFieldDeposit.setBounds(180,440,175,20);
        panel.add(textFieldDeposit);


      b1 = new JButton("ADD");
      b1.setBounds(180,480,70,18);
      b1.addActionListener(this);
      panel.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(280,480,70,18);
        b2.addActionListener(this);
        panel.add(b2);

        JButton check = new JButton("CHECK");
        check.setBounds(370,480,70,18);
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String patient_id = patientid.getSelectedItem();
                try{
                    conn c = new conn();
                    String queryPatient = "SELECT * FROM newpatients WHERE patients_id = '" + patient_id + "'";
                    ResultSet resultSet = c.statement.executeQuery(queryPatient);
                    while (resultSet.next()){
                        textname.setText(resultSet.getString("patients_name"));
                        textFieldage.setText(resultSet.getString("patients_age"));
                        labelgender.setText(resultSet.getString("patients_gender"));
                        textFieldcontact.setText(resultSet.getString("patients_contact"));
                        textFieldAddress.setText(resultSet.getString("patients_address"));
                    }
                }catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });


        ImageIcon imagehospital = new ImageIcon(ClassLoader.getSystemResource("icon/patientsimg.jpeg"));
        Image image=imagehospital.getImage().getScaledInstance(850,550,Image.SCALE_DEFAULT);
        ImageIcon imagehospital1 = new ImageIcon(image);
        JLabel label= new JLabel(imagehospital1);
        label.setBounds(0,0,850,550);
        panel.add (label);

       setUndecorated(true);
        setSize(850,550);
        setLayout(null);
        setLocation(150,200);
        setVisible(true);


    }
    @Override
    public void actionPerformed(ActionEvent e) {
        {

            if (e.getSource() == b1) {
                conn c = new conn();

                String selectedroom = c1.getSelectedItem();
                try{
                    ResultSet resultSet = c.statement.executeQuery("SELECT Availability FROM rooms WHERE room_no = '" + selectedroom + "'");
                    if(resultSet.next()){
                        String availability = resultSet.getString("Availability");
                        if("occupied".equalsIgnoreCase(availability)){
                            JOptionPane.showMessageDialog(null, "room"+ selectedroom +"is allready occupied.");
                            return;
                        }
                    }
                }catch (Exception ex){
                    ex.printStackTrace();
                }

               String s1 = patientid.getSelectedItem();
                String s2 = textname.getText();
                String s3 = textFieldage.getText();
                String s4 = labelgender.getText();
                String s5 = textFielddiseases.getText();
                String s6 = c1.getSelectedItem();
                String s7 = date.getText();
                String s8 = textFieldcontact.getText();
                String s9 = textFieldAddress.getText();
                String s10 = textFieldDeposit.getText();


                try {
                    if (s1.isEmpty()||s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty() || s7.isEmpty() || s8.isEmpty() || s9.isEmpty() || s10.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill all details.");
                        return;
                    }
                    String q = "INSERT INTO patients_info (patients_id,patients_name, patients_age, patients_gender, patients_disease, room, time, patients_contact, patients_address, patients_deposit) " +
                            "VALUES ('"+s1+"','" + s2 + "','" + s3 + "', '" + s4 + "','" + s5 + "','" + s6 + "','" + s7 + "','" + s8 + "','" + s9 + "','" + s10 + "')";

                    String q1 = " update rooms set Availability = 'occupied' where room_no =  " + s6;
                    c.statement.executeUpdate(q);
                    c.statement.executeUpdate(q1);

                    JOptionPane.showMessageDialog(null, "Added Successfully");
                    setVisible(false);
                } catch (Exception E) {
                    E.printStackTrace();
                    JOptionPane.showMessageDialog(null, "faild to add");
                }


            } else {
                setVisible(false);
            }
        }


    }
    public static void main(String[] args){
      new NEW_PATIENT();

    }


}
