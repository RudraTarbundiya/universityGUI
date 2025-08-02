package University.GUI;
import com.toedter.calendar.JDateChooser;
import  java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;

public class AddFaculty extends JFrame  implements ActionListener {
    JTextField tfname,tfFathername,tfAddres,tfMobile,tfemail,tf10pr,tf12pr,tfAadhar;
    JLabel lblEmpId;
    Random ran = new Random();
    Long dig4 = Math.abs((ran.nextLong() % 9000L) + 1000L);
    JDateChooser dcdob;
    JComboBox cbCourse,cbBranch;
    JButton bAdd,bCancel;

    AddFaculty(){
        setSize(900,700);
        setLocation(305,50);
        getContentPane().setBackground(Color.YELLOW);
        getContentPane().setForeground(Color.GRAY);
        setLayout(null);
//head of window
        JLabel head = new JLabel("NEW FACULTY DETAILS");
        head.setBounds(260,30,500,50);
        head.setFont(new Font("Serif",Font.BOLD,30));
        add(head);
//name label and textfield
        JLabel lblname = new JLabel("NAME :- ");
        lblname.setBounds(60,150,100,30);
        lblname.setFont(new Font("Serif",Font.BOLD,20));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(210,150,150,20);
        add(tfname);
//father's name label and rextfield
        JLabel lblfathername = new JLabel(" Father's NAME :- ");
        lblfathername.setBounds(410,150,200,30);
        lblfathername.setFont(new Font("Serif",Font.BOLD,20));
        add(lblfathername);

        tfFathername = new JTextField();
        tfFathername.setBounds(610,150,150,30);
        add(tfFathername);
//rollno
        JLabel lblRoll = new JLabel(" Emp id  :-  ");
        lblRoll.setBounds(60,200,100,30);
        lblRoll.setFont(new Font("Serif",Font.BOLD,20));
        add(lblRoll);

        lblEmpId = new JLabel("125"+dig4);
        lblEmpId.setBounds(210,200,150,30);
        lblEmpId.setFont(new Font("Serif",Font.BOLD,20));
        add(lblEmpId);
//date of birth
        JLabel lblDob = new JLabel(" DOB :-");
        lblDob.setBounds(410,200,170,20);
        lblDob.setFont(new Font("Serif",Font.BOLD,20));
        add(lblDob);

        dcdob = new JDateChooser();
        dcdob.setBounds(610,200,100,50);
        add(dcdob);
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

        tf10pr = new JTextField();
        tf10pr.setBounds(610,300,150,30);
        add(tf10pr);
//12 pr
        JLabel lbl12prl = new JLabel("12 result(pr)");
        lbl12prl.setBounds(60,350,120,30);
        lbl12prl.setFont(new Font("Serif",Font.BOLD,20));
        add(lbl12prl);

        tf12pr = new JTextField();
        tf12pr.setBounds(200,350,150,30);
        add(tf12pr);
//aadhar
        JLabel lblAadhar = new JLabel("Aadhar no:-");
        lblAadhar.setBounds(410,350,120,30);
        lblAadhar.setFont(new Font("Serif",Font.BOLD,18));
        add(lblAadhar);

        tfAadhar = new JTextField();
        tfAadhar.setBounds(610,350,150,30);
        add(tfAadhar);
//course selaction
        JLabel lblCourse = new JLabel("Departman selaction:-");
        lblCourse.setBounds(60,400,120,30);
        lblCourse.setFont(new Font("Serif",Font.BOLD,20));
        add(lblCourse);

        String[] course = {"B.Tech","BBA","Bsc","BCA","M.Tech","MBA","Msc","MCA","MCOM","BCOM","MA","BA"};
        cbCourse = new JComboBox(course);
        cbCourse.setBounds(200,400,150,30);
        add(cbCourse);
//branch code
        JLabel lblBranchcode = new JLabel("College code");
        lblBranchcode.setBounds(410,400,120,30);
        lblBranchcode.setFont(new Font("Serif",Font.BOLD,18));
        add(lblBranchcode);

        String branch[] = {"101","102","103","104","105","106","107","108","109"};
        cbBranch = new JComboBox(branch);
        cbBranch.setBounds(610,400,150,30);
        add(cbBranch);
//add buutton
        bAdd = new JButton("ADD");
        bAdd.setBounds(100,500,150,50);
        bAdd.setBackground(Color.GRAY);
        bAdd.setForeground(Color.PINK);
        bAdd.addActionListener(this);
        bAdd.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bAdd);
//cancel button
        bCancel = new JButton("CANCEL");
        bCancel.setBounds(550,500,170,50);
        bCancel.setBackground(Color.GRAY);
        bCancel.setForeground(Color.PINK);
        bCancel.addActionListener(this);
        bCancel.setFont(new Font("Tahoma",Font.BOLD,30));
        add(bCancel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new AddFaculty();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if(s.equals("ADD")){
            String name = tfname.getText();
            String fname = tfFathername.getText();
            String addres = tfAddres.getText();
            String Mo = tfMobile.getText();
            String Roll = lblEmpId.getText();
            String aadhar = tfAadhar.getText();
            String email = tfemail.getText();
            String dob = ((JTextField)dcdob.getDateEditor().getUiComponent()).getText();
            String pr10 = tf10pr.getText();
            String pr12 = tf12pr.getText();
            String course = (String) cbCourse.getSelectedItem();
            String branch = (String) cbBranch.getSelectedItem();

            try{
                String query = "INSERT INTO Faculty VALUES ('"+name+"','"+fname+"','"+Roll+"','"+dob+"','"
                        +addres+"','"+Mo+"','"+email+"','"+pr10+"','"+pr12+"','"+course+"','"+branch+"','"+aadhar+"')";
                Conn c = new Conn();
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"faculty details added!");
                dispose();
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(s.equals("CANCEL")){
            dispose();
        }
    }
}

