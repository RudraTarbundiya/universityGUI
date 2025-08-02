package University.GUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class ViewFaculty extends  JFrame implements ActionListener {
    Choice cr ;
    JTable tb;
    JButton bserch,bprint,bupdate,badd, bcancel;

    ViewFaculty(){
        setSize(900,700);
        setLocation(305,50);
        getContentPane().setBackground(Color.red);
        getContentPane().setForeground(Color.BLACK);
        setLayout(null);

        JLabel lblserch = new JLabel("SERCH BY EMP ID ");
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
            ResultSet rs = c.s.executeQuery("select * from faculty");
            tb.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
//button SERCH
        bserch = new JButton("SERCH");
        bserch.setBounds(50,610,100,50);
        bserch.setBackground(Color.BLACK);
        bserch.setForeground(Color.red);
        bserch.addActionListener(this);
        bserch.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bserch);
//button print
        bprint = new JButton("PRINT");
        bprint.setBounds(200,610,100,50);
        bprint.setBackground(Color.BLACK);
        bprint.setForeground(Color.red);
        bprint.addActionListener(this);
        bprint.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bprint);
//update button
        bupdate = new JButton("UPDATE");
        bupdate.setBounds(350,610,100,50);
        bupdate.setBackground(Color.BLACK);
        bupdate.setForeground(Color.red);
        bupdate.addActionListener(this);
        bupdate.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bupdate);
//ADD BUTTON
        badd = new JButton("ADD");
        badd.setBounds(500,610,100,50);
        badd.setBackground(Color.BLACK);
        badd.setForeground(Color.red);
        badd.addActionListener(this);
        badd.setFont(new Font("Tahoma",Font.BOLD,16));
        add(badd);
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
        new ViewFaculty();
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
                ResultSet rs = c.s.executeQuery("select * from faculty where emp_id = '"+roll+"'");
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
            new AddFaculty();
        }else if(s.equals("UPDATE")){

        }

    }
}

