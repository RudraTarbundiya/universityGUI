package University.GUI;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FeeForm extends JFrame implements ActionListener {
    Choice cr;
    JComboBox cbSem, cbCourse;
    JButton bupdate,bCancel,bpay;
    JLabel lblamount1;

    FeeForm(){
        setSize(1000,500);
        setLocation(300,150);
        setLayout(null);
        getContentPane().setBackground(Color.PINK);
        getContentPane().setForeground(Color.GRAY);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/fee.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500,40,400,300);
        add(image);

        JLabel lblserch = new JLabel("PAY FEES");
        lblserch.setBounds(150,10,200,35);
        lblserch.setFont(new Font("Serif",Font.BOLD,35));
        add(lblserch);
//student roll drop down
        JLabel lblroll = new JLabel("Select ROLL No");
        lblroll.setBounds(50,60,170,30);
        lblroll.setFont(new Font("Serif",Font.BOLD,17));
        add(lblroll);

        cr = new Choice();
        cr.setBounds(230,65,120,30);
        add(cr);

        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while(rs.next()){
                cr.add(rs.getString("Roll_no"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        //name label and textfield
        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(50,100,80,30);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);

        JLabel lblnameReal = new JLabel();
        lblnameReal.setBounds(230,100,200,30);
        lblnameReal.setFont(new Font("Serif",Font.BOLD,20));
        add(lblnameReal);
//father's name label and rextfield
        JLabel lblfathername = new JLabel("Father's NAME");
        lblfathername.setBounds(50,150,200,30);
        lblfathername.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfathername);

        JLabel tfFathername = new JLabel();
        tfFathername.setFont(new Font("Serif",Font.BOLD,20));
        tfFathername.setBounds(230,150,200,30);
        add(tfFathername);
//print unchanger value from the database
        try{
            Conn c = new Conn();
            String roll = cr.getSelectedItem();
            String sql ="select * from student where roll_no = '"+roll+"'";
            ResultSet rs = c.s.executeQuery(sql);
            while(rs.next()){
                lblnameReal.setText(rs.getString("name"));
                tfFathername.setText(rs.getString("name_of_father"));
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
                    String sql ="select * from student where roll_no = '"+roll+"'";
                    ResultSet rs = c.s.executeQuery(sql);
                    while(rs.next()){
                        lblnameReal.setText(rs.getString("name"));
                        tfFathername.setText(rs.getString("name_of_father"));
                    }
                }catch(Exception e3){
                    e3.printStackTrace();
                }
            }
        });
//semester chose
        JLabel lblsem = new JLabel("Semester:-");
        lblsem.setBounds(50,200,100,30);
        lblsem.setFont(new Font("Serif",Font.BOLD,20));
        add(lblsem);

        String[] course = {"feesTotal","fees_per_sem"};
        cbSem = new JComboBox(course);
        cbSem.setBounds(230,200,100,30);
        add(cbSem);
//course selaction
        JLabel lblCourse = new JLabel("Course:-");
        lblCourse.setBounds(50,250,100,30);
        lblCourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblCourse);

        String[] course1 = {"B.Tech","B.sc","BCA","M.Tech","MBA","M.sc","MCA"};
        cbCourse = new JComboBox(course1);
        cbCourse.setBounds(230,250,100,30);
        add(cbCourse);
//total amount label and textfield
        JLabel lblamount = new JLabel("Amount:-");
        lblamount.setBounds(50,300,130,30);
        lblamount.setFont(new Font("Serif",Font.BOLD,20));
        add(lblamount);

        lblamount1 = new JLabel();
        lblamount1.setBounds(230,300,200,30);
        lblamount1.setFont(new Font("Serif",Font.BOLD,20));
        add(lblamount1);
//button
        //add buutton
        bupdate = new JButton("UPDATE");
        bupdate.setBounds(100,400,200,50);
        bupdate.setBackground(Color.GRAY);
        bupdate.setForeground(Color.PINK);
        bupdate.addActionListener(this);
        bupdate.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bupdate);
//cancel button
        bCancel = new JButton("CANCEL");
        bCancel.setBounds(400,400,200,50);
        bCancel.setBackground(Color.GRAY);
        bCancel.setForeground(Color.PINK);
        bCancel.addActionListener(this);
        bCancel.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bCancel);
//pay button
            bpay = new JButton("PAY");
        bpay.setBounds(700,400,200,50);
        bpay.setBackground(Color.GRAY);
        bpay.setForeground(Color.PINK);
        bpay.addActionListener(this);
        bpay.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bpay);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FeeForm();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource()==bupdate){
                String course =(String)cbCourse.getSelectedItem();
                String sem = (String)cbSem.getSelectedItem();
                String sql = "select * from fee where course = '"+course+"'";
                try {
                    Conn c = new Conn();
                     ResultSet rs = c.s.executeQuery(sql);
                     while(rs.next()){
                         lblamount1.setText(rs.getString(sem));
                     }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }else if(e.getSource()==bpay){
                String roll = cr.getSelectedItem();
                String course =(String)cbCourse.getSelectedItem();
                String sem = (String)cbSem.getSelectedItem();
                String amount = lblamount1.getText();
                String sql = "insert into StudentFee values ('"+roll+"','"+course+"','"+sem+"','"+amount+"')";
                try{
                    Conn c = new Conn();
                    c.s.executeUpdate(sql);
                    JOptionPane.showMessageDialog(null,"upadate fees,thank you!");
                }catch(Exception e123){
                    e123.printStackTrace();
                }
            }else if(e.getSource()==bCancel){
                dispose();
            }
    }
}
