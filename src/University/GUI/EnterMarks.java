package University.GUI;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.*;
public class EnterMarks extends JFrame implements ActionListener {
    Choice cr;
    JTextField tffirst,tfsecond,tfthird,tffourth;
    JTextField tffirstmarks,tfsecondmarks,tfthirdmarks,tffourthmarks;
    JComboBox cbSem;
    JButton bSubmit,bcancel;

    EnterMarks(){
        setSize(1000,500);
        setLocation(300,150);
        setLayout(null);
        getContentPane().setBackground(Color.PINK);
        getContentPane().setForeground(Color.GRAY);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/exam.jpg"));
        Image i2 = i1.getImage().getScaledInstance(400,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(500,40,400,300);
        add(image);
        
        JLabel head = new JLabel("ENTER MARKS");
        head.setBounds(100,0,500,50);
        head.setFont(new Font("Serif",Font.BOLD,30));
        add(head);
//roll no drop
        JLabel lblserch = new JLabel("SELECT BY ROLL NO ");
        lblserch.setBounds(30,50,300,30);
        lblserch.setFont(new Font("Serif",Font.BOLD,20));
        add(lblserch);

        cr = new Choice();
        cr.setBounds(350,60,120,30);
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
//semester chose
        JLabel lblCourse = new JLabel("Semester:-");
        lblCourse.setBounds(30,100,100,30);
        lblCourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblCourse);

        String[] course = {"Semester1","Semester2","Semester3","Semester4",
                "Semester5","Semester6","Semester7","Semester8"};
        cbSem = new JComboBox(course);
        cbSem.setBounds(150,100,100,30);
        add(cbSem);
//enter marks label
        JLabel lblsubject = new JLabel("Subject");
        lblsubject.setBounds(30,150,100,30);
        lblsubject.setFont(new Font("Serif",Font.BOLD,20));
        add(lblsubject);
        JLabel lblmarks = new JLabel("marks");
        lblmarks.setBounds(300,150,100,30);
        lblmarks.setFont(new Font("Serif",Font.BOLD,20));
        add(lblmarks);
//text fields
        tffirst = new JTextField();
        tffirst.setBounds(10,200,235,50);
        add(tffirst);
        tffirstmarks = new JTextField();
        tffirstmarks.setBounds(245,200,235,50);
        add(tffirstmarks);

        tfsecond = new JTextField();
        tfsecond.setBounds(10,255,235,50);
        add(tfsecond);
        tfsecondmarks = new JTextField();
        tfsecondmarks.setBounds(245,255,235,50);
        add(tfsecondmarks);

        tfthird = new JTextField();
        tfthird.setBounds(10,310,235,50);
        add(tfthird);
        tfthirdmarks = new JTextField();
        tfthirdmarks.setBounds(245,310,235,50);
        add(tfthirdmarks);

        tffourth = new JTextField();
        tffourth.setBounds(10,365,235,50);
        add(tffourth);
        tffourthmarks = new JTextField();
        tffourthmarks.setBounds(245,365,235,50);
        add(tffourthmarks);
//button submit
        bSubmit = new JButton("SUBMIT");
        bSubmit.setBounds(520,360,200,50);
        bSubmit.setBackground(Color.GRAY);
        bSubmit.setForeground(Color.PINK);
        bSubmit.addActionListener(this);
        bSubmit.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bSubmit);
//cancel button
        bcancel = new JButton("CANCEL");
        bcancel.setBounds(750,360,200,50);
        bcancel.setBackground(Color.BLACK);
        bcancel.setForeground(Color.RED);
        bcancel.addActionListener(this);
        bcancel.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bcancel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new EnterMarks();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if(s.equals("SUBMIT")){
            try{
                String query1 = "insert into subject values('"+cr.getSelectedItem()+"','"+cbSem.getSelectedItem()+"','"+tffirst.getText()+"','"+tfsecond.getText()+"','"+tfthird.getText()+"','"+tffourth.getText()+"')";
                String query2 = "insert into marks values('"+cr.getSelectedItem()+"','"+cbSem.getSelectedItem()+"','"+tffirstmarks.getText()+"','"+tfsecondmarks.getText()+"','"+tfthirdmarks.getText()+"','"+tffourthmarks.getText()+"')";
                Conn c = new Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                JOptionPane.showMessageDialog(null,"marks of student added!");
                dispose();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(s.equals("CANCEL")){
            dispose();
        }
    }
}
