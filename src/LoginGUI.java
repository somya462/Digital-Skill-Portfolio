import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginGUI extends JFrame implements ActionListener {

    JLabel emailLabel,passwordLabel,title;
    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton;

    LoginGUI(){

        setTitle("Digital Skill Portfolio");
        setSize(400,300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        title = new JLabel("Digital Skill Portfolio");
        title.setBounds(100,20,250,30);
        title.setFont(new Font("Arial",Font.BOLD,20));

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50,80,100,30);

        emailField = new JTextField();
        emailField.setBounds(150,80,150,30);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50,130,100,30);

        passwordField = new JPasswordField();
        passwordField.setBounds(150,130,150,30);

        loginButton = new JButton("Login");
        loginButton.setBounds(140,190,100,30);

        loginButton.addActionListener(this);

        add(title);
        add(emailLabel);
        add(emailField);
        add(passwordLabel);
        add(passwordField);
        add(loginButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String email=emailField.getText();
        String password=
        String.valueOf(passwordField.getPassword());

        try{

            Connection con=
            database_connection.connect();

            PreparedStatement ps=
            con.prepareStatement(
            "SELECT * FROM users WHERE email=? AND password=?"
            );

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs=
            ps.executeQuery();

            if(rs.next()){

                JOptionPane.showMessageDialog(
                this,
                "Login Successful"
                );

                dashboard.currentUserEmail = email;

                dashboard.currentUserId =
                rs.getInt("id");

                dispose();

                new DashboardGUI();
            }

            else{

                JOptionPane.showMessageDialog(
                this,
                "Invalid Email or Password"
                );
            }

        }

        catch(Exception ex){

            JOptionPane.showMessageDialog(
            this,
            ex
            );
        }

    }

    public static void main(String[] args){

        new LoginGUI();
    }
}
