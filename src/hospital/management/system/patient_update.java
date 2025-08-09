package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class patient_update extends JFrame {
    patient_update(){
        JPanel panel = new JPanel();
        panel.setBounds(10, 10 ,1415,710);
        panel.setLayout(null);
        panel.setBackground(new Color(40, 117, 98));
        add(panel);

        JLabel labelupdatepatient = new JLabel("UPDATE PATIENTS");
        labelupdatepatient.setLayout(null);
        labelupdatepatient.setBounds(550,10 ,400,60);
        labelupdatepatient.setFont(new Font("serif",Font.BOLD,35));
        panel.add(labelupdatepatient);

        JLabel name = new JLabel("NAME       :");
        name.setBounds(60,110,120,60);
        name.setFont(new Font("Tahoma",Font.BOLD,18));
        name.setForeground(Color.black);
        panel.add(name);
        Choice choice = new Choice();
        choice.setBounds(300,110,120,60);
        panel.add(choice);
        try{
            conn c = new conn();
            ResultSet resultSet =c.statement.executeQuery("select * from patients_info");
            while (resultSet.next()){
                choice.add(resultSet.getString("patients_name"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        // age
        JLabel age = new JLabel("AGE           :");
        age.setBounds(60,150,120,60);
        age.setFont(new Font("Tahoma",Font.BOLD,18));
        age.setForeground(Color.black);
        panel.add(age);
       JTextField textFieldage = new JTextField();
        textFieldage.setBounds(300,170,175,20);
        panel.add(textFieldage);
// close age
        //gender
        JLabel gender = new JLabel("GENDER   :");
        gender.setBounds(60,190,120,60);
        gender.setFont(new Font("Tahoma",Font.BOLD,18));
        gender.setForeground(Color.black);
        panel.add(gender);
        JTextField textFieldgender = new JTextField();
        textFieldgender.setBounds(300,210,175,20);
        panel.add(textFieldgender);



        //Disease
        JLabel diseases = new JLabel("DISEASE   :");
        diseases.setBounds(60,230,120,60);
        diseases.setFont(new Font("Tahoma",Font.BOLD,18));
        diseases.setForeground(Color.black);
        panel.add(diseases);
        JTextField textFielddiseases = new JTextField();
        textFielddiseases.setBounds(300,250,175,20);
        panel.add(textFielddiseases);

        JLabel room= new JLabel("ROOMS     :");
        room.setBounds(60,270,120,60);
        room.setFont(new Font("Tahoma", Font.BOLD,18));
        room.setForeground(Color.black);
        panel. add(room);
        JTextField textFieldROOM = new JTextField();
        textFieldROOM.setBounds(300,285,175,20);
        panel.add(textFieldROOM);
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
        JTextField textFieldtime = new JTextField();
        textFieldtime.setBounds(300,325,175,20);
        panel.add(textFieldtime);

        JLabel contact  = new JLabel("CONTACT :");
        contact.setBounds(60,340,120,60);
        contact.setFont(new Font("Tahoma",Font.BOLD,18));
        contact.setForeground(Color.black);
        panel.add(contact);
       JTextField textFieldcontact = new JTextField();
        textFieldcontact.setBounds(300,360,175,20);
        panel.add(textFieldcontact);


        JLabel Address  = new JLabel("ADDRESS  :");
        Address.setBounds(60,380,120,60);
        Address.setFont(new Font("Tahoma",Font.BOLD,18));
        Address.setForeground(Color.black);
        panel.add(Address);
        JTextField textFieldAddress = new JTextField();
        textFieldAddress.setBounds(300,400,175,20);
        panel.add(textFieldAddress);


        JLabel deposit  = new JLabel("AMMOUNT PAID  :");
        deposit.setBounds(60,420,260,60);
        deposit.setFont(new Font("Tahoma",Font.BOLD,18));
        deposit.setForeground(Color.black);
        panel.add(deposit);
        JTextField textFieldDeposit = new JTextField();
        textFieldDeposit.setBounds(300,440,175,20);
        panel.add(textFieldDeposit);

        JLabel remaning  = new JLabel("REMANING AMMOUNT:");
        remaning.setBounds(60,460,260,60);
        remaning.setFont(new Font("Tahoma",Font.BOLD,18));
        remaning.setForeground(Color.black);
        panel.add(remaning);
        JTextField textFieldremaing = new JTextField();
        textFieldremaing.setBounds(300,480,175,20);
        panel.add(textFieldremaing);

        JLabel Payremaning  = new JLabel("PAY REMANING AMMOUNT:");
        Payremaning.setBounds(600,460,260,60);
        Payremaning.setFont(new Font("Tahoma",Font.BOLD,18));
        Payremaning.setForeground(Color.black);
        panel.add(Payremaning);
        JTextField textFieldpayremaing = new JTextField();
        textFieldpayremaing.setBounds(850,480,175,20);
        panel.add(textFieldpayremaing);
        JButton OK = new JButton("OK");
        OK.setBounds(970,510,60,25);
        OK.setFont(new Font("serif",Font.BOLD,16));
        panel.add(OK);
        OK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();
                String name1 = choice.getSelectedItem();
//
                try{
                    OK.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            conn c = new conn();
                            String name1 = choice.getSelectedItem();
                            try {


                                // Get current deposit
                                ResultSet rs = c.statement.executeQuery("SELECT patients_deposit FROM patients_info WHERE patients_name = '" + name1 + "'");
                                int currentDeposit = 0;
                                if (rs.next()) {
                                    currentDeposit = Integer.parseInt(rs.getString("patients_deposit"));
                                }

                                // Get new payment from user
                                int newPayment = Integer.parseInt(textFieldpayremaing.getText());

                                // Update new deposit amount
                                int updatedDeposit = currentDeposit + newPayment;

                                c.statement.executeUpdate("UPDATE patients_info SET patients_deposit='" + updatedDeposit + "' WHERE patients_name = '" + name1 + "'");
                                JOptionPane.showMessageDialog(null, "Payment updated successfully");

                                // Optional: update deposit field on screen
                                textFieldDeposit.setText(String.valueOf(updatedDeposit));

                            } catch (Exception exception) {
                                exception.printStackTrace();
                            }
                        }
                    });
                }catch(Exception exception){
                    exception.printStackTrace();
                }
            }
        });

        JLabel refund  = new JLabel("REFUND AMMOUNT:");
        refund.setBounds(60,500,260,60);
        refund.setFont(new Font("Tahoma",Font.BOLD,18));
        refund.setForeground(Color.black);
        panel.add(refund);
        JTextField textFieldrefund = new JTextField();
        textFieldrefund.setBounds(300,520,175,20);
        panel.add(textFieldrefund);


        JLabel labeldoctors_id = new JLabel("DOCTORS ID                :");
        labeldoctors_id.setBounds(600,300,260,60);
        labeldoctors_id.setFont(new Font("Tahoma",Font.BOLD,18));
        labeldoctors_id.setForeground(Color.black);
        panel.add(labeldoctors_id);
        JLabel doctors_ID = new JLabel();
        doctors_ID.setBounds(850,300,260,60);
        doctors_ID.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(doctors_ID);


        JLabel labeldoctors_name = new JLabel("DOCTORS NAME            :");
        labeldoctors_name.setBounds(600,350,260,60);
        labeldoctors_name.setFont(new Font("Tahoma",Font.BOLD,18));
        labeldoctors_name.setForeground(Color.black);
        panel.add(labeldoctors_name);
        JLabel doctors_name = new JLabel();
        doctors_name.setBounds(850,350,260,60);
        doctors_name.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(doctors_name);


        JLabel labeldoctors_fees = new JLabel("DOCTORS FEES              :");
        labeldoctors_fees.setBounds(600,400,260,60);
        labeldoctors_fees.setFont(new Font("Tahoma",Font.BOLD,18));
        labeldoctors_fees.setForeground(Color.black);
        panel.add(labeldoctors_fees);
        JLabel doctors_fees = new JLabel();
        doctors_fees.setBounds(850,40,260,60);
        doctors_fees.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(doctors_fees);


        JLabel labelfees = new JLabel();
        labelfees.setBounds(850,400,100,60);
        labelfees.setFont(new Font("Tahoma",Font.PLAIN,16));
        labelfees.setForeground(Color.black);
        panel.add(labelfees);

        JButton check = new JButton("CHECK");
        check.setBounds(310,600,160,40);
        check.setFont(new Font("serif",Font.BOLD,20));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String patientName = choice.getSelectedItem();
                if (patientName == null || patientName.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please select a patient name.");
                    return;
                }

                try {
                    conn c = new conn();

                    // 1. Load patient info
                    String queryPatient = "SELECT * FROM patients_info WHERE patients_name = '" + patientName + "'";
                    ResultSet rsPatient = c.statement.executeQuery(queryPatient);

                    int patientId = -1;
                    String roomNo = null;
                    int deposit = 0;

                    if (rsPatient.next()) {
                        textFieldage.setText(rsPatient.getString("patients_age"));
                        textFieldgender.setText(rsPatient.getString("patients_gender"));
                        textFielddiseases.setText(rsPatient.getString("patients_disease"));

                        roomNo = rsPatient.getString("room");
                        textFieldROOM.setText(roomNo);

                        textFieldtime.setText(rsPatient.getString("time"));
                        textFieldcontact.setText(rsPatient.getString("patients_contact"));
                        textFieldAddress.setText(rsPatient.getString("patients_address"));

                        deposit = Integer.parseInt(rsPatient.getString("patients_deposit"));
                        textFieldDeposit.setText(String.valueOf(deposit));

                        patientId = rsPatient.getInt("patients_id");
                    } else {
                        JOptionPane.showMessageDialog(null, "Patient not found.");
                        return;
                    }

                    // 2. Get doctor_id from appointments
                    int doctorId = -1;
                    if (patientId != -1) {
                        String queryApp = "SELECT doctor_id FROM appointments WHERE patients_id = " + patientId;
                        ResultSet rsApp = c.statement.executeQuery(queryApp);
                        if (rsApp.next()) {
                            doctorId = rsApp.getInt("doctor_id");
                            doctors_ID.setText(String.valueOf(doctorId));
                        } else {
                            doctors_ID.setText("N/A");
                        }
                    }

                    // 3. Load doctor info and fees
                    int doctorFees = 0;
                    if (doctorId != -1) {
                        String queryDoc = "SELECT doctors_name, doctors_fees FROM doctor_info WHERE doctors_id = " + doctorId;
                        ResultSet rsDoc = c.statement.executeQuery(queryDoc);
                        if (rsDoc.next()) {
                            doctors_name.setText(rsDoc.getString("doctors_name"));
                            labelfees.setText(rsDoc.getString("doctors_fees"));
                            doctorFees = rsDoc.getInt("doctors_fees");
                        } else {
                            doctors_name.setText("Unknown");
                            labelfees.setText("-");
                        }
                    } else {
                        doctors_name.setText("No Doctor Assigned");
                        labelfees.setText("-");
                    }

                    // 4. Fetch room price and compute remaining/refund including doctor fees
                    if (roomNo != null && !roomNo.trim().isEmpty()) {
                        String queryRoom = "SELECT price FROM rooms WHERE room_no = '" + roomNo + "'";
                        ResultSet rsRoom = c.statement.executeQuery(queryRoom);

                        if (rsRoom.next()) {
                            int price = rsRoom.getInt("price");
                            int totalDue = price + doctorFees;
                            int balance = totalDue - deposit;

                            if (balance > 0) {
                                textFieldremaing.setText(String.valueOf(balance));
                                textFieldrefund.setText("0");
                            } else {
                                textFieldremaing.setText("0");
                                textFieldrefund.setText(String.valueOf(-balance));
                            }
                        } else {
                            textFieldremaing.setText("N/A");
                            textFieldrefund.setText("N/A");
                        }
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        JButton update = new JButton("UPADTE");
        update.setBounds(475,600,160,40);
        update.setFont(new Font("serif",Font.BOLD,20));
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    conn c = new conn();
                    String name = choice.getSelectedItem();
                    String age = textFieldage.getText();
                    String gender = textFieldgender.getText();
                    String disease = textFielddiseases.getText();
                    String rooms = textFieldROOM.getText();
                    String time = textFieldtime.getText();
                    String contact = textFieldcontact.getText();
                    String address = textFieldAddress.getText();
                    String deposit = textFieldDeposit.getText();
                    c.statement.executeUpdate("update patients_info set patients_age= '"+age+"',patients_gender= '"+gender+"',patients_disease='"+disease+"',room='"+rooms+"',time='"+time+"',patients_contact='"+contact+"',patients_address='"+address+"',patients_deposit='"+deposit+"' where patients_name= '"+name+"'");
                   JOptionPane.showMessageDialog(null, "updated sucessfully");

                }catch (Exception EX){
                    EX.printStackTrace();
                }
            }
        });

        JButton back = new JButton("BACK");
        back.setBounds(140,600,160,40);
        back.setFont(new Font("serif",Font.BOLD,20));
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
        setLocation(0,93);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new patient_update();
    }
}
