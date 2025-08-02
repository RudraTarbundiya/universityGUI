package University.GUI;
import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import  java.awt.event.*;
import java.sql.ResultSet;

public class ViewFacultyLeave extends JFrame implements ActionListener{
    Choice cr;
    JTable tb;
    JButton bserch,bcancel,bprint,badd,bupdate;

    ViewFacultyLeave(){
        setSize(900,700);
        setLocation(305,50);
        getContentPane().setBackground(Color.CYAN);
        getContentPane().setForeground(Color.BLACK);
        setLayout(null);
//serch by roll_no
        JLabel lblserch = new JLabel("SERCH BY Emp Id ");
        lblserch.setBounds(30,50,300,30);
        lblserch.setFont(new Font("Serif",Font.BOLD,20));
        add(lblserch);

        cr = new Choice();
        cr.setBounds(350,60,120,30);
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
//table
        tb = new JTable();
        JScrollPane jcb = new JScrollPane(tb);
        jcb.setBounds(50,100,800,500);
        add(jcb);
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from leave_Feculty");
            tb.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
//button serch
        bserch = new JButton("SERCH");
        bserch.setBounds(50,610,100,50);
        bserch.setBackground(Color.BLACK);
        bserch.setForeground(Color.CYAN);
        bserch.addActionListener(this);
        bserch.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bserch);
//button print
        bprint = new JButton("PRINT");
        bprint.setBounds(200,610,100,50);
        bprint.setBackground(Color.BLACK);
        bprint.setForeground(Color.CYAN);
        bprint.addActionListener(this);
        bprint.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bprint);
//ADD BUTTON
        badd = new JButton("ADD");
        badd.setBounds(500,610,100,50);
        badd.setBackground(Color.BLACK);
        badd.setForeground(Color.CYAN);
        badd.addActionListener(this);
        badd.setFont(new Font("Tahoma",Font.BOLD,16));
        add(badd);
//update button
        bupdate = new JButton("UPDATE");
        bupdate.setBounds(350,610,100,50);
        bupdate.setBackground(Color.BLACK);
        bupdate.setForeground(Color.CYAN);
        bupdate.addActionListener(this);
        bupdate.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bupdate);
//button cancel
        bcancel = new JButton("CANCEL");
        bcancel.setBounds(650,610,100,50);
        bcancel.setBackground(Color.BLACK);
        bcancel.setForeground(Color.RED);
        bcancel.addActionListener(this);
        bcancel.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bcancel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new ViewFacultyLeave();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("CANCEL")){
            dispose();
        }else if(s.equals("SERCH")){
            String roll = cr.getSelectedItem();
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery("select * from leave_feculty where Emp_id = '"+roll+"'");
                tb.setModel(DbUtils.resultSetToTableModel(rs));
            }catch (Exception eS){
                eS.printStackTrace();
            }
        }else if(s.equals("PRINT")){
            try{
                tb.print();
            }catch (Exception eS){
                eS.printStackTrace();
            }
        }else if(s.equals("ADD")){
            new FacultyLeave();
        }else if(s.equals("UPDATE")){
            new UpdateFacultyDetails();
            dispose();
        }
    }
}
