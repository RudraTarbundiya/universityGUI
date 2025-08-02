package University.GUI;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.IOException;

public class Project extends JFrame implements ActionListener {
    Project(){

        setSize(1500,800);
        setLocation(10,10);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/third.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1500,800,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);

        JMenuBar mb = new JMenuBar();
        mb.setBackground(Color.pink);
        setJMenuBar(mb);

//menu for new information
        JMenu newInfo = new JMenu("new Information");
        newInfo.setForeground(Color.DARK_GRAY);
        mb.add(newInfo);

         JMenuItem iStudent = new JMenuItem(" add information of Student");
         iStudent.setBackground(Color.BLACK);
         iStudent.setForeground(Color.CYAN);
         iStudent.addActionListener(this);
         newInfo.add(iStudent);
        JMenuItem iFaculty = new JMenuItem("add information of Faculty");
        iFaculty.setBackground(Color.BLACK);
        iFaculty.setForeground(Color.CYAN);
        iFaculty.addActionListener(this);
        newInfo.add(iFaculty);

//menu for detais
        JMenu details = new JMenu("View Details");
        details.setForeground(Color.BLACK);
        mb.add(details);

        JMenuItem dStudent = new JMenuItem("view Student Details");
        dStudent.setForeground(Color.CYAN);
        dStudent.setBackground(Color.BLACK);;
        dStudent.addActionListener(this);
        details.add(dStudent);
        JMenuItem dFaculty = new JMenuItem("view Faculty details");
        dFaculty.setForeground(Color.CYAN);
        dFaculty.setBackground(Color.BLACK);;
        dFaculty.addActionListener(this);
        details.add(dFaculty);
//leave
        JMenu leave = new JMenu("Leave Request");
        leave.setForeground(Color.darkGray);
        mb.add(leave);

        JMenuItem leaveStudent = new JMenuItem("add student leave");
        leaveStudent.setForeground(Color.CYAN);
        leaveStudent.setBackground(Color.BLACK);
        leaveStudent.addActionListener(this);
        leave.add(leaveStudent);
        JMenuItem leaveFaculty = new JMenuItem("add faculty leave");
        leaveFaculty.setForeground(Color.CYAN);
        leaveFaculty.setBackground(Color.BLACK);
        leaveFaculty.addActionListener(this);
        leave.add(leaveFaculty);
//view leave details
        JMenu leavedetails = new JMenu("View Details of leave ");
        leavedetails.setForeground(Color.black);
        mb.add(leavedetails);

        JMenuItem viewleaveStudent = new JMenuItem("view Student leave Details");
        viewleaveStudent.setForeground(Color.CYAN);
        viewleaveStudent.setBackground(Color.BLACK);
        viewleaveStudent.addActionListener(this);
        leavedetails.add(viewleaveStudent);
        JMenuItem viewleaveFaculty = new JMenuItem("view Faculty leave details");
        viewleaveFaculty.setForeground(Color.CYAN);
        viewleaveFaculty.setBackground(Color.BLACK);
        viewleaveFaculty.addActionListener(this);
        leavedetails.add(viewleaveFaculty);
// exam
        JMenu exam = new JMenu("Exam");
        leave.setForeground(Color.darkGray);
        mb.add(exam);

        JMenuItem examination  = new JMenuItem("view result");
        examination.setForeground(Color.CYAN);
        examination.setBackground(Color.BLACK);
        examination.addActionListener(this);
        exam.add(examination);
        JMenuItem marks = new JMenuItem("enter marks");
        marks.setForeground(Color.CYAN);
        marks.setBackground(Color.BLACK);
        marks.addActionListener(this);
        exam.add(marks);
//upadate information
        JMenu updateinfo = new JMenu("update information");
        updateinfo.setForeground(Color.black);
        mb.add(updateinfo);

        JMenuItem updateS = new JMenuItem("update student information");
        updateS.setForeground(Color.CYAN);
        updateS.setBackground(Color.BLACK);
        updateS.addActionListener(this);
        updateinfo.add(updateS);
        JMenuItem updateF = new JMenuItem("update faculty information");
        updateF.setForeground(Color.CYAN);
        updateF.setBackground(Color.BLACK);
        updateF.addActionListener(this);
        updateinfo.add(updateF);
//fee
        JMenu fee = new JMenu("Fee Details");
        fee.setForeground(Color.darkGray);
        mb.add(fee);

        JMenuItem feeStructure  = new JMenuItem("view all course fee");
        feeStructure.setForeground(Color.CYAN);
        feeStructure.setBackground(Color.BLACK);
        feeStructure.addActionListener(this);
        fee.add(feeStructure);
        JMenuItem payFee = new JMenuItem("pay fee by form");
        payFee.setBackground(Color.BLACK);;
        payFee.setForeground(Color.CYAN);
        payFee.addActionListener(this);
        fee.add(payFee);
//Utility
        JMenu utility = new JMenu("utility ");
        utility.setForeground(Color.black);
        mb.add(utility);

        JMenuItem notepad = new JMenuItem("open notepad");
        notepad.setForeground(Color.CYAN);
        notepad.setBackground(Color.BLACK);
        notepad.addActionListener(this);
        utility.add(notepad);

        JMenuItem calc = new JMenuItem("open calculator");
        calc.setBackground(Color.BLACK);
        calc.setForeground(Color.CYAN);
        utility.add(calc);
        calc.addActionListener(this);
//about menu
        JMenu about = new JMenu("about");
        about.setForeground(Color.darkGray);
        mb.add(about);

        JMenuItem ab = new JMenuItem("about");
        ab.setBackground(Color.BLACK);
        ab.setForeground(Color.CYAN);
        about.add(ab);
        ab.addActionListener(this);
//exit
        JMenu exit = new JMenu("Exit");
        exit.setForeground(Color.RED);
        mb.add(exit);

         JMenuItem ex = new JMenuItem("go out of windows");
         ex.setBackground(Color.BLACK);
        ex.setForeground(Color.RED);
        exit.add(ex);
        ex.addActionListener(this);

        setVisible(true);
    }
    public static void main(String[] args) {
        new Project();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if(s.equals("go out of windows")){
            dispose();
        }else if(s.equals("open calculator")){
            try {
                new ProcessBuilder("calc.exe").start();
            } catch (IOException exc) {
                throw new RuntimeException(exc);
            }
        }else if(s.equals("open notepad")){
            try {
                new ProcessBuilder("notepad.exe ").start();
            } catch (IOException exc) {
                throw new RuntimeException(exc);
            }
        }else if(s.equals(" add information of Student")){
            new AddStudent();
        }else if(s.equals("add information of Faculty")){
            new AddFaculty();
        }else if(s.equals("view Student Details")){
            new ViewStudent();
        }else if(s.equals("view Faculty details")){
            new ViewFaculty();
        }else if(s.equals("add student leave")){
            new StudentLeave();
        }else if(s.equals("add faculty leave")){
            new FacultyLeave();
        }else if(s.equals("view Student leave Details")){
            new ViewStudentLeave();
        }else if(s.equals("view Faculty leave details")){
            new ViewFacultyLeave();
        }else if(s.equals("update student information")){
            new UpdateStudentDetails();
        }else if(s.equals("update faculty information")){
            new UpdateFacultyDetails();
        }else if(s.equals("enter marks")){
            new EnterMarks();
        }else if(s.equals("view result")){
            new GetResult();
        }else if(s.equals("view all course fee")){
            new FeesStructure();
        }else if(s.equals("pay fee by form")){
            new FeeForm();
        }else if(s.equals("about")){
            try {
                new ProcessBuilder("notepad.exe").start();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
