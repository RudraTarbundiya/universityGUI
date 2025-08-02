package University.GUI;
import com.toedter.calendar.JDateChooser;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;

public class UpdateFacultyDetails extends JFrame implements ActionListener {
    JTextField tfAddres,tfMobile,tfemail,tfcourse,tfbranch;
    JButton bupdate,bCancel;
    Choice cr;
    String rname;


    UpdateFacultyDetails(){
        setSize(900,700);
        setLocation(305,50);
        getContentPane().setBackground(Color.PINK);
        getContentPane().setForeground(Color.GRAY);
        setLayout(null);
//head label
        JLabel head = new JLabel("UPDATE FACULTY DETAILS");
        head.setBounds(260,5,500,50);
        head.setFont(new Font("Serif",Font.BOLD,30));
        add(head);
//update serch by roll no
        JLabel lblserch = new JLabel("Select EMP ID");
        lblserch.setBounds(120,60,170,30);
        lblserch.setFont(new Font("Serif",Font.BOLD,20));
        add(lblserch);

        cr = new Choice();
        cr.setBounds(300,65,120,30);
        add(cr);

        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from faculty");
            while(rs.next()){
                cr.add(rs.getString("Emp_id"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
//name label and textfield
        JLabel lblname = new JLabel("NAME :- ");
        lblname.setBounds(60,150,100,30);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);

        JLabel lblnameReal = new JLabel(rname);
        lblnameReal.setBounds(210,150,150,20);
        lblnameReal.setFont(new Font("Serif",Font.BOLD,16));
        add(lblnameReal);
//father's name label and rextfield
        JLabel lblfathername = new JLabel(" Father's NAME :- ");
        lblfathername.setBounds(410,150,200,30);
        lblfathername.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfathername);

        JLabel tfFathername = new JLabel();
        tfFathername.setFont(new Font("Serif",Font.BOLD,16));
        tfFathername.setBounds(610,150,200,30);
        add(tfFathername);
//rollno
        JLabel lblRoll = new JLabel(" emp id :-  ");
        lblRoll.setBounds(60,200,100,30);
        lblRoll.setFont(new Font("Serif",Font.BOLD,20));
        add(lblRoll);

        JLabel lblrollR  = new JLabel();
        lblrollR.setFont(new Font("Serif",Font.BOLD,16));
        lblrollR.setBounds(200,200,100,30);
        add(lblrollR);
//date of birth
        JLabel lblDob = new JLabel(" DOB :-");
        lblDob.setBounds(410,200,170,20);
        lblDob.setFont(new Font("Serif",Font.BOLD,20));
        add(lblDob);

        JLabel  dobr = new JLabel();
        dobr.setBounds(610,190,100,50);
        add(dobr);
//addres
        JLabel lblaadres = new JLabel("Addres :-  ");
        lblaadres.setBounds(60,250,100,30);
        lblaadres.setFont(new Font("Serif",Font.BOLD,20));
        add(lblaadres);

        tfAddres = new JTextField();
        tfAddres.setBounds(200,250,150,30);
        add(tfAddres);
//phone number
        JLabel lblmobile = new JLabel(" MOBILE :-");
        lblmobile.setBounds(410,250,100,30);
        lblmobile.setFont(new Font("Serif",Font.BOLD,18));
        add(lblmobile);

        tfMobile = new JTextField();
        tfMobile.setBounds(610,250,150,30);
        add(tfMobile);
//email id
        JLabel lblaemail = new JLabel("email id :-  ");
        lblaemail.setBounds(60,300,100,30);
        lblaemail.setFont(new Font("Serif",Font.BOLD,20));
        add(lblaemail);

        tfemail = new JTextField();
        tfemail.setBounds(200,300,150,30);
        add(tfemail);
//10 pr
        JLabel lbl10pr = new JLabel("10 result(pr) :-");
        lbl10pr.setBounds(410,300,120,30);
        lbl10pr.setFont(new Font("Serif",Font.BOLD,18));
        add(lbl10pr);

        JLabel marks10 = new JLabel();
        marks10.setFont(new Font("Serif",Font.BOLD,16));
        marks10.setBounds(610,300,150,30);
        add(marks10);
//12 pr
        JLabel lbl12prl = new JLabel("12 result(pr)");
        lbl12prl.setBounds(60,350,120,30);
        lbl12prl.setFont(new Font("Serif",Font.BOLD,20));
        add(lbl12prl);

        JLabel marks12 = new JLabel();
        marks12.setFont(new Font("Serif",Font.BOLD,16));
        marks12.setBounds(200,350,150,30);
        add(marks12);
//aadhar
        JLabel lblAadhar = new JLabel("Aadhar no:-");
        lblAadhar.setBounds(410,350,120,30);
        lblAadhar.setFont(new Font("Serif",Font.BOLD,18));
        add(lblAadhar);

        JLabel tfAadhar = new JLabel();
        tfAadhar.setFont(new Font("Serif",Font.BOLD,16));
        tfAadhar.setBounds(610,350,150,30);
        add(tfAadhar);
//course selaction
        JLabel lblCourse = new JLabel("department:-");
        lblCourse.setBounds(60,400,120,30);
        lblCourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblCourse);

        tfcourse = new JTextField();
        tfcourse.setBounds(200,400,150,30);
        add(tfcourse);
//branch code
        JLabel lblBranchcode = new JLabel("College code");
        lblBranchcode.setBounds(410,400,120,30);
        lblBranchcode.setFont(new Font("Serif",Font.BOLD,18));
        add(lblBranchcode);

        tfbranch = new JTextField();
        tfbranch.setBounds(610,400,150,30);
        add(tfbranch);
//add buutton
        bupdate = new JButton("UPDATE");
        bupdate.setBounds(100,500,200,50);
        bupdate.setBackground(Color.GRAY);
        bupdate.setForeground(Color.PINK);
        bupdate.addActionListener(this);
        bupdate.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bupdate);
//cancel button
        bCancel = new JButton("CANCEL");
        bCancel.setBounds(550,500,200,50);
        bCancel.setBackground(Color.GRAY);
        bCancel.setForeground(Color.PINK);
        bCancel.addActionListener(this);
        bCancel.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bCancel);
//print unchanger value from the database
        try{
            Conn c = new Conn();
            String roll = cr.getSelectedItem();
            String sql ="select * from faculty where emp_id = '"+roll+"'";
            ResultSet rs = c.s.executeQuery(sql);
            while(rs.next()){
                lblrollR.setText(rs.getString("emp_id"));
                lblnameReal.setText(rs.getString("name"));
                tfFathername.setText(rs.getString("name_of_father"));
                tfAadhar.setText(rs.getString("aadhar"));
                marks10.setText(rs.getString("class_10"));
                marks12.setText(rs.getString("class_12"));
                dobr.setText(rs.getString("dob"));
            }
        }catch(Exception e3){
            e3.printStackTrace();
        }
//change value when roll no othrt select
        cr.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                try{
                    Conn c = new Conn();
                    String roll = cr.getSelectedItem();
                    String sql ="select * from faculty where emp_id = '"+roll+"'";
                    ResultSet rs = c.s.executeQuery(sql);
                    while(rs.next()){
                        lblrollR.setText(rs.getString("emp_id"));
                        lblnameReal.setText(rs.getString("name"));
                        tfFathername.setText(rs.getString("name_of_father"));
                        tfAadhar.setText(rs.getString("aadhar"));
                        marks10.setText(rs.getString("class_10"));
                        marks12.setText(rs.getString("class_12"));
                        dobr.setText(rs.getString("dob"));
                    }
                }catch(Exception e3){
                    e3.printStackTrace();
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new UpdateFacultyDetails();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if(s.equals("UPDATE")){
            String addres = tfAddres.getText();
            String Mo = tfMobile.getText();
            String email = tfemail.getText();
            String course = tfcourse.getText();
            String branch = tfbranch.getText();

            try{
                String query = "update faculty set addres = '"+addres+"',phone = '"+Mo+"',email = '"+email+
                        "',department = '"+course+"', college_code = '"+branch+"' where emp_id = '"+cr.getSelectedItem()+"'";
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"faculty updated!");
                dispose();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(s.equals("CANCEL")){
            dispose();
        }
    }
}
