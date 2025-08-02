package University.GUI;
import net.proteanit.sql.DbUtils;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class GetResult extends JFrame implements  ActionListener{
    JTextField tfroll;
    Choice cr;
    GetResult(){
        setSize(900,700);
        setLocation(305,50);
        getContentPane().setBackground(Color.PINK);
        setLayout(null);

        JLabel lblserch = new JLabel("ENTER ROLL NO ");
        lblserch.setBounds(30,60,200,30);
        lblserch.setFont(new Font("Serif",Font.BOLD,20));
        add(lblserch);

        cr = new Choice();
        cr.setBounds(240,50,150,50);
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
//buttom go
        JButton bgo = new JButton("GO!");
        bgo.setBounds(450,40,100,50);
        bgo.setBackground(Color.BLACK);
        bgo.setForeground(Color.white);
        bgo.addActionListener(this);
        bgo.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bgo);
//butoon back
        JButton bback = new JButton("BACK");
        bback.setBounds(600,40,100,50);
        bback.setBackground(Color.BLACK);
        bback.setForeground(Color.white);
        bback.addActionListener(this);
        bback.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bback);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GetResult();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if (s.equals("BACK")){
            dispose();
        }else if(s.equals("GO!")){
            JTable tb = new JTable();
            JScrollPane jcb = new JScrollPane(tb);
            jcb.setBounds(50,150,800,450);
            add(jcb);
            try{
                Conn c = new Conn();
                String query = "SELECT s.roll_no, s.semester, s.subject1, m.marks1, s.subject2, m.marks2, s.subject3, m.marks3, s.subject4, m.marks4 " +
                        "FROM subject s JOIN marks m ON s.roll_no = m.roll_no " +
                        "WHERE s.roll_no = '"+cr.getSelectedItem()+"'";
                ResultSet rs = c.s.executeQuery(query);

                tb.setModel(DbUtils.resultSetToTableModel(rs));
            }catch (Exception e12){
                e12.printStackTrace();
            }
        }
    }
}
