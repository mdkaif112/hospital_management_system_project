package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class appointments extends JFrame {

Choice choicepatients, choicedoctors ;
JPanel paneldoctorsname,panelpatientsname,panelappointmentdate,panel;
JButton bookappointment , check,back;
JTextField textFieldappointmentid;
JTable table;
JComboBox comboBoxtime;
JLabel paneljables;
     appointments() {
         setTitle("Appointment form");
         panel = new JPanel();
         panel.setBounds(10, 10 ,1415,710);
         panel.setLayout(null);
         panel.setBackground(new Color(40, 117, 98));
         add(panel);
         JPanel paneljables = new JPanel();

         paneljables.setBounds(630,140,800,400);
         panel.add(paneljables);
         ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/history icon.png"));
         Image image =imageIcon.getImage().getScaledInstance(35,26,Image.SCALE_DEFAULT);
         ImageIcon i2 = new ImageIcon(image);
         JButton lable = new JButton(i2);
         lable.setLayout(null);
         lable.setBounds(1138,65,35,28);
         panel.add(lable);
         table = new JTable();
         table.setFont(new Font("serif", Font.PLAIN, 14));
         table.setBackground(new Color(122, 126, 122));

         JScrollPane scrollPane = new JScrollPane(table);
         scrollPane.setPreferredSize(new Dimension(610, 380));  // Adjust as needed
         scrollPane.setBorder(BorderFactory.createLineBorder(new Color(40,117,98)));// Optional border
         scrollPane.getViewport().setBackground(new Color(40, 117, 98));

         paneljables.setLayout(new BorderLayout());
         paneljables.add(scrollPane, BorderLayout.CENTER);

         lable.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {

                 try {
                     conn c = new conn();

                     ResultSet rs = c.statement.executeQuery("select * from appointments;");

                     table.setModel(DbUtils.resultSetToTableModel(rs));
                 } catch (Exception ex) {
                     JOptionPane.showMessageDialog(null, "no histroy");
                     ex.printStackTrace();
                 }
             }
         });







         JButton appointment_history =new JButton(" APPOINTMENT HISTORY");
         appointment_history.setBounds(1150,65,210,30);
         appointment_history.setFont(new Font("serif", Font.PLAIN, 14));
         panel.add(appointment_history);
         appointment_history.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {
                 try {
                     conn c = new conn();
                     ResultSet rs = c.statement.executeQuery("select * from appointments;");
                     table.setModel(DbUtils.resultSetToTableModel(rs));
                 } catch (Exception ex) {
                     JOptionPane.showMessageDialog(null, "no histroy");
                     ex.printStackTrace();
                 }
             }
         });


      JLabel labletiltle = new JLabel("APPOINTMENT FORM");
         labletiltle.setBounds(170,9,450,80);
         labletiltle.setFont(new Font("Tahoma",Font.BOLD,35));
         labletiltle.setForeground(Color.WHITE);
         panel.add(labletiltle);

         JLabel labelid = new JLabel("APPOINTMENT ID        :");
         labelid.setBounds(60,110,220,60);
         labelid.setFont(new Font("Tahoma",Font.BOLD,18));
         labelid.setForeground(Color.black);
         panel.add(labelid);
         textFieldappointmentid = new JTextField();
         textFieldappointmentid.setBounds(300,130,220,20);
         textFieldappointmentid.setEditable(false); // Make read-only
         panel.add(textFieldappointmentid);

// Automatically set appointment ID
         try {
             conn c = new conn();
             ResultSet rs = c.statement.executeQuery("SELECT MAX(appointment_id) FROM appointments");
             int id = 1;
             if (rs.next()) {
                 id = rs.getInt(1) + 1;
             }
             textFieldappointmentid.setText(String.valueOf(id));
         } catch (Exception exception) {
             exception.printStackTrace();
         }




         JLabel labelpatients_id = new JLabel("PATIENT  ID                  :");
         labelpatients_id.setBounds(60,160,220,60);
         labelpatients_id.setFont(new Font("Tahoma",Font.BOLD,18));
         labelpatients_id.setForeground(Color.black);
         panel.add(labelpatients_id);
         choicepatients = new Choice();
         try{
             conn c = new conn();
             ResultSet resultSet = c.statement.executeQuery("select * from newpatients");
             while (resultSet.next()) {
                 choicepatients.add(resultSet.getString("patients_id"));
             }
         }catch (Exception e){
             e.printStackTrace();
         }
       choicepatients.setBounds(300,183,70,20);
         panel.add(choicepatients);
         // panel patientname
         panelpatientsname = new JPanel();
         panelpatientsname.setLayout(null);
         panelpatientsname.setBounds(300,242,250,19);
         panel.add(panelpatientsname);
         JLabel patientsname= new JLabel();
         patientsname.setBounds(10,0,160,20);
         patientsname.setFont(new Font("serif",Font.PLAIN,18));
         panelpatientsname.add(patientsname);

        JLabel patientname =new JLabel("PATIENT NAME            :");
        patientname.setBounds(60,220,220,60);
        patientname.setFont(new Font("Tahoma",Font.BOLD,18));
        panel.add(patientname);

         JLabel labledoctors_id = new JLabel("DOCTOR  ID                  :");
         labledoctors_id.setBounds(60,275,220,60);
       labledoctors_id.setFont(new Font("Tahoma",Font.BOLD,18));
         labledoctors_id.setForeground(Color.black);
         panel.add(labledoctors_id);

         choicedoctors = new Choice();
         try{
             conn c = new conn();
             ResultSet resultSet = c.statement.executeQuery("select * from doctor_info");
             while (resultSet.next()) {
                 choicedoctors.add(resultSet.getString("doctors_id"));
             }
         }catch (Exception e){
             e.printStackTrace();
         }
         choicedoctors.setBounds(300,297,70,20);
         panel.add(choicedoctors);
         paneldoctorsname = new JPanel();
         paneldoctorsname.setLayout(null);
         paneldoctorsname.setBounds(300,350,250,19);
         panel.add(paneldoctorsname);
         JLabel doctorsname = new JLabel();
         doctorsname.setBounds(10,0,250,20);
         doctorsname.setFont(new Font("serif",Font.PLAIN,18));
         paneldoctorsname.add(doctorsname);


         JLabel labeldoctors_name = new JLabel("DOCTORS NAME            :");
         labeldoctors_name.setBounds(60,330,220,60);
         labeldoctors_name.setFont(new Font("Tahoma",Font.BOLD,18));
         labeldoctors_name.setForeground(Color.black);
         panel.add(labeldoctors_name);
         JLabel labeldoctors_fees = new JLabel("fees:");
         labeldoctors_fees.setBounds(150,0,100,20);
         labeldoctors_fees.setFont(new Font("Tahoma",Font.PLAIN,16));
         labeldoctors_fees.setForeground(Color.black);
         paneldoctorsname.add(labeldoctors_fees);
         JLabel labelfees = new JLabel();
         labelfees.setBounds(192,0,100,20);
         labelfees.setFont(new Font("Tahoma",Font.PLAIN,16));
         labelfees.setForeground(Color.black);
         paneldoctorsname.add(labelfees);


         JLabel labeldate = new JLabel("APPOINTMENT DATE    :");
         labeldate.setBounds(60,390,225,60);
         labeldate.setFont(new Font("Tahoma",Font.BOLD,18));
         labeldate.setForeground(Color.black);
         panel.add(labeldate);
         panelappointmentdate = new JPanel();
         panelappointmentdate.setLayout(null);
         panelappointmentdate.setBounds(300,410,250,20);
         panel.add(panelappointmentdate);
         Date date = new Date();
         JLabel appdate = new JLabel(""+date);
         appdate.setFont(new Font("serif",Font.PLAIN,18));
         appdate.setBounds(10,0,280,20);
         panelappointmentdate.add(appdate);




         JLabel labeltime = new JLabel("APPOINTMENT TIME    :");
         labeltime.setBounds(60,460,220,60);
         labeltime.setFont(new Font("Tahoma",Font.BOLD,18));
         labeltime.setForeground(Color.black);
         panel.add(labeltime);

         comboBoxtime = new JComboBox(new String[] {"morning","afternoon","evining"," emergency"});
         comboBoxtime.setBounds(300,482,300,20);
         comboBoxtime.setFont(new Font("serif",Font.PLAIN,18));;
         panel.add(comboBoxtime);

         bookappointment = new JButton("BOOK APPOINTMENT");
         bookappointment.setBounds(90,550,180,50);
         bookappointment.setFont(new Font("serif",Font.BOLD,14));
         panel.add(bookappointment);
         bookappointment.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {

                 conn c = new conn();
                 if(e.getSource()==bookappointment){
                     String s1 = textFieldappointmentid.getText();
                     String s2 = choicepatients.getSelectedItem();
                     String s3 = patientsname.getText();
                     String s4 = choicedoctors.getSelectedItem();
                     String s5 = doctorsname.getText();
                     String s6 = appdate.getText();
                     String s7 = labelfees.getText();


                     try {
                         String q="insert into appointments values ('"+s1+"','"+s2+"','"+s3+"', '"+s4+"','"+s5+"','"+ s6 +"','"+s7+"')";
                         c.statement.executeUpdate(q);
                        JOptionPane.showMessageDialog(null, "appointment booked conformed");
                     }catch (Exception ex){
                         ex.printStackTrace();
                     }


                 }
             }
         });

         check = new JButton("CHECK");
         check.setBounds(330,550,120,50);
         check.setFont(new Font("serif",Font.BOLD,14));
         panel.add(check);
         check.addActionListener(new ActionListener() {
             @Override
             public void actionPerformed(ActionEvent e) {


                 conn c = new conn();
                 String s1 = choicepatients.getSelectedItem();
                 String s2 = choicedoctors.getSelectedItem();

                 try {
                     // Load patient info
                     ResultSet rsPatient = c.statement.executeQuery(
                             "SELECT patients_name FROM newpatients WHERE patients_id = '" + s1 + "'");
                     if (rsPatient.next()) {
                         patientsname.setText(rsPatient.getString("patients_name"));
                     } else {
                         patientsname.setText("Not Found");
                     }

                     // Load doctor info
                     ResultSet rsDoctor = c.statement.executeQuery(
                             "SELECT doctors_name, doctors_fees FROM doctor_info WHERE doctors_id = '" + s2 + "'"
                     );
                     if (rsDoctor.next()) {
                         doctorsname.setText(rsDoctor.getString("doctors_name"));
                         labelfees.setText(rsDoctor.getString("doctors_fees"));
                     } else {
                         doctorsname.setText("Not Found");
                         labelfees.setText("N/A");
                     }
                 } catch (SQLException ex) {
                     ex.printStackTrace();
                     JOptionPane.showMessageDialog(null, "Error fetching data. Check console.");
                 }
             }

         });



         back = new JButton("BACK");
         back.setBounds(500,550,120,50);
         back.setFont(new Font("serif",Font.BOLD,14));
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
        new appointments();
    }
}
