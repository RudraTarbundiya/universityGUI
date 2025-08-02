package University.GUI;
import net.proteanit.sql.DbUtils;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;
import java.sql.ResultSet;

public class FeesStructure extends JFrame implements ActionListener{
    JTable tb ;
    FeesStructure(){
        setSize(700,500);
        setLocation(250,50);
        getContentPane().setBackground(Color.PINK);
        setLayout(null);
//head
        JLabel head = new JLabel("FEES STRUCTURE");
        head.setBounds(220,30,500,50);
        head.setFont(new Font("Serif",Font.BOLD,30));
        add(head);
        //table
        tb = new JTable();
        JScrollPane jcb = new JScrollPane(tb);
        jcb.setBounds(0,100,700,700);
        add(jcb);
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from fee");
            tb.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception e){
            e.printStackTrace();
        }
        setVisible(true);
    }

    public static void main(String[] args) {
        new FeesStructure();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
