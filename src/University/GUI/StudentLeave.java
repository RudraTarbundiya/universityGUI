package University.GUI;
import com.toedter.calendar.JDateChooser;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;

public class StudentLeave extends JFrame implements ActionListener {
    Choice cr,ctime;
    JDateChooser dcleavedate;
    JTextField tfreason;
    JButton bsubmit,bcancel;

    StudentLeave(){
        getContentPane().setBackground(Color.GRAY);
        setSize(500,370);
        setLocation(550,200);
        setLayout(null);

        JLabel head = new JLabel("APPLY STUDENT LEAVE");
        head.setBounds(50,10,500,50);
        head.setFont(new Font("Serif",Font.BOLD,30));
        add(head);
//roll nu drop
        JLabel lblserch = new JLabel("roll no ");
        lblserch.setBounds(50,70,70,30);
        lblserch.setFont(new Font("Serif",Font.BOLD,20));
        add(lblserch);

        cr = new Choice();
        cr.setBounds(250,80,120,30);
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
//date calnder for leave date
        JLabel lbldate = new JLabel("LEAVE DATE");
        lbldate.setBounds(50,120,150,30);
        lbldate.setFont(new Font("Serif",Font.BOLD,16));
        add(lbldate);

        dcleavedate = new JDateChooser();
        dcleavedate.setBounds(250,120,100,30);
        add(dcleavedate);
//leave time period
        JLabel lbltimepi = new JLabel("time piriod");
        lbltimepi.setBounds(50,165,80,30);
        lbltimepi.setFont(new Font("Serif",Font.BOLD,16));
        add(lbltimepi);

        ctime = new Choice();
        ctime.setBounds(250,170,100,30);
        ctime.add("full day");
        ctime.add("half day");
        add(ctime);
//leave reason
        JLabel lblreason = new JLabel("LEAVE REASON");
        lblreason.setBounds(50,210,150,30);
        lblreason.setFont(new Font("Serif",Font.BOLD,17));
        add(lblreason);

        tfreason = new JTextField();
        tfreason.setBounds(250,210,150,30);
        add(tfreason);
//submit button
        bsubmit = new JButton("SUBMIT");
        bsubmit.setBounds(50,260,150,50);
        bsubmit.setBackground(Color.BLACK);
        bsubmit.setForeground(Color.GRAY);
        bsubmit.addActionListener(this);
        bsubmit.setFont(new Font("Tahoma",Font.BOLD,25));
        add(bsubmit);
        setVisible(true);
//cancel button
        bcancel = new JButton("CANCEL");
        bcancel.setBounds(290,260,150,50);
        bcancel.setBackground(Color.BLACK);
        bcancel.setForeground(Color.GRAY);
        bcancel.addActionListener(this);
        bcancel.setFont(new Font("Tahoma",Font.BOLD,25));
        add(bcancel);


        setVisible(true);
    }
    public static void main(String[] args) {
        new StudentLeave();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            if(e.getSource()==bsubmit){
                    String roll = cr.getSelectedItem();
                    String duration = ctime.getSelectedItem();
                    String date = ((JTextField)dcleavedate.getDateEditor().getUiComponent()).getText();
                    String reason = tfreason.getText();
                    try{
                        Conn c = new Conn();
                        String sql = "INSERT INTO leave_student (roll_no, date, duration, reason) VALUES ('"
                                + roll + "', '" + date + "', '" + duration + "', '" + reason + "')";
                        c.s.executeUpdate(sql);
                        JOptionPane.showMessageDialog(null,"student leave added!");
                        dispose();
                    }catch (Exception e1){
                        e1.printStackTrace();
                    }
            }else if(e.getSource()==bcancel){
                dispose();
            }
    }
}
