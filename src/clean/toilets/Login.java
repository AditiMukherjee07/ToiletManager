package clean.toilets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.io.*;
import java.util.*;
import java.time.LocalDate;
public class Login extends JFrame implements ActionListener
{
    JButton reset;
    JButton login;
    JButton close;
    JTextField usernameip;
    JTextField passwordip;
    JTextField nameip;
    boolean flag=false;
    public static String name;
    public Login()
    {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        setVisible(true);
        setSize(400,300);
        setLocation(450,250);
        JLabel name=new JLabel("Name:");
        name.setBounds(10,10,70,15);
        add(name);
        nameip=new JTextField();
        nameip.setBounds(100,10,250,20);
        add(nameip);
        JLabel username=new JLabel("Username:");
        username.setBounds(10,40,70,15);
        add(username);
        usernameip=new JTextField();
        usernameip.setBounds(100,40,250,20);
        add(usernameip);
        JLabel password=new JLabel("Password:");
        password.setBounds(10,70,70,15);
        add(password);
        passwordip=new JTextField();
        passwordip.setBounds(100,70,250,20);
        add(passwordip);
        reset=new JButton("Reset");
        reset.setBounds(60,120,100,20);
        reset.addActionListener(this);
        add(reset);
        login=new JButton("Login");
        login.setBounds(190,120,100,20);
        login.addActionListener(this);
        add(login);
        close=new JButton("Close");
        close.setBounds(130,170,100,20);
        close.addActionListener(this);
        add(close);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==reset)
        {
            usernameip.setText("");
            passwordip.setText("");
        }
        else if(ae.getSource()==login)
        {
            String uname=usernameip.getText();
            String pwd=passwordip.getText();
            try
            {
                Conn c=new Conn();
                String query="select * from customer where username= '"+uname+"' and password= '"+pwd+"'";
                ResultSet rs=c.s.executeQuery(query);
                if(rs.next())
                {
                    flag=true;
                    name=rs.getString("name");
                    setVisible(false);
                }
                else
                {
                    JOptionPane.showMessageDialog(null,"Invalid login");
                    setVisible(false);
                }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            if(flag)
                new Rating();
  
        }
        else
        {
            setVisible(false);
        }
    }
    public static String getRName()
    {
        return name;
    }
    public static void main(String[] args)
    {
        new Login();
    }
            
}