package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class add_patient extends JFrame {
    JTextField textFieldcontact, textname,textFieldAddress,textFieldDeposit,textFieldage, textFielddiseases, textFieldpatientid;
    JRadioButton r1,r2;
    Choice c1;
    JLabel date;
    JButton b1,b2;
    JTable table;
    add_patient(){

       JPanel panel = new JPanel();
        panel.setBounds(10, 10 ,1415,710);
        panel.setLayout(null);
        panel.setBackground(new Color(42, 61, 92));
        add(panel);


        JLabel id = new JLabel("ID              :");
        id.setBounds(60,69,120,60);
        id.setFont(new Font("Tahoma",Font.BOLD,18));
        id.setForeground(Color.black);
        panel.add(id);

        textFieldpatientid = new JTextField();
        textFieldpatientid.setBounds(180,90,175,20);
        panel.add(textFieldpatientid);
//name

        JLabel labelupdatepatient = new JLabel("ADD PATIENTS");
        labelupdatepatient.setLayout(null);
        labelupdatepatient.setBounds(550,10 ,400,60);
        labelupdatepatient.setFont(new Font("serif",Font.BOLD,35));
        panel.add(labelupdatepatient);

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

        r1= new JRadioButton("male");
        r1.setFont(new Font("serif",Font.BOLD,14));
        r1.setForeground( Color.black);
        r1.setBounds(180,190,80,60);
        panel.add(r1);

        r2= new JRadioButton("female");
        r2.setFont(new Font("serif",Font.BOLD,14));
        r2.setForeground( Color.black);
        r2.setBounds(240,190,80,60);
        panel.add(r2);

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



        JButton update = new JButton("ADD");
        update.setBounds(475,600,160,40);
        update.setFont(new Font("serif",Font.BOLD,20));
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn();
                try {

                    String id = textFieldpatientid.getText();
                    String name = textname.getText();
                    String age = textFieldage.getText();
                    String gender = (r1.isSelected()) ? "Male" : (r2.isSelected()) ? "Female" : "";
                    String time = date.getText();
                    String contact = textFieldcontact.getText();
                    String address = textFieldAddress.getText();


                    // Validate (optional)
                    if (id.equals("") || name.equals("") || age.equals("") || gender.equals("") || contact.equals("") || address.equals("")) {
                        JOptionPane.showMessageDialog(null, "Please fill all fields.");
                        return;
                    }

                    String q = "INSERT INTO newpatients (patients_id, patients_name, patients_age, patients_gender,time, patients_contact, patients_address) VALUES ('" + id + "', '" + name + "', '" + age + "', '" + gender + "', '" + time + "', '" + contact+ "', '" + address+ "')";
                    c.statement.executeUpdate(q);

                    JOptionPane.showMessageDialog(null, "Patient Added Successfully");
                    setVisible(false);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error Occurred");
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
        setLocation(0, 93);
        setVisible(true);

    }
    public static void main(String[] args) {
        new add_patient();

    }
}
