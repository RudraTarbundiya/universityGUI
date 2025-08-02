package University.GUI;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener{
JButton bLogin,bCancel,bRegister;
JTextField tfUsername,tfPassword,tfConfirmPassword;
JLabel lblConfirmPassword;
    Login(){
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        getContentPane().setForeground(Color.GRAY);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(40,20,100,20);
        add(lblUsername);

        tfUsername = new JTextField();
        tfUsername.setBounds(150,20,120,20);
        add(tfUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(40,70,100,20);
        add(lblPassword);

        tfPassword = new JPasswordField();
        tfPassword.setBounds(150,70,120,20);
        add(tfPassword);

        lblConfirmPassword = new JLabel("Confirm Password");
        lblConfirmPassword.setBounds(40,100,100,20);
        lblConfirmPassword.setVisible(false);
        add(lblConfirmPassword);

        tfConfirmPassword = new JPasswordField();
        tfConfirmPassword.setBounds(150,100,120,20);
        tfConfirmPassword.setVisible(false);
        add(tfConfirmPassword);

        bLogin = new JButton("LOGIN");
        bLogin.setBounds(40,170,100,50);
        bLogin.setBackground(Color.black);
        bLogin.setForeground(Color.WHITE);
        bLogin.addActionListener(this);
        bLogin.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bLogin);

        bRegister = new JButton("Register");
        bRegister.setBounds(150,170,100,50);
        bRegister.setBackground(Color.black);
        bRegister.setForeground(Color.WHITE);
        bRegister.addActionListener(this);
        bRegister.setFont(new Font("Tahoma",Font.BOLD,15));
        add(bRegister);

        bCancel = new JButton("CANCEL");
        bCancel.setBounds(260,170,100,50);
        bCancel.setBackground(Color.black);
        bCancel.setForeground(Color.WHITE);
        bCancel.addActionListener(this);
        bCancel.setFont(new Font("Tahoma",Font.BOLD,16));
        add(bCancel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/Second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(330,30,200,200);
        add(image);

        setSize(550,330);
        setLocation(450,150);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == bLogin){
            String username = tfUsername.getText();
            String password = tfPassword.getText();
            String query = "select * from login where username='"+username+"' and password ='"+password+"'";
            try{
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                if(rs.next()){
                    dispose();
                    new Project();
                }else{
                    JOptionPane.showMessageDialog(null,"you were enterd Wrong Username or password!");
                    dispose();
                }
            }catch(Exception ex){
                ex.printStackTrace();
            }
        }else if(e.getSource() == bCancel){
            dispose();
        }else if (e.getSource() == bRegister) {
            lblConfirmPassword.setVisible(true);
            tfConfirmPassword.setVisible(true);
            lblConfirmPassword.revalidate();
            lblConfirmPassword.repaint();
            tfConfirmPassword.revalidate();
            tfConfirmPassword.repaint();

            String username = tfUsername.getText();
            String password = tfPassword.getText();
            String confirmPassword = tfConfirmPassword.getText();

            if (password.isEmpty() || confirmPassword.isEmpty() || username.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all fields!");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(null, "Passwords do not match!");
                return;
            }

            try {
                Conn c = new Conn();
                String sql = "INSERT INTO login (username, password) VALUES ('" + username + "', '" + password + "')";
                c.s.executeUpdate(sql);
                JOptionPane.showMessageDialog(null, "Registration Successful!");
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
