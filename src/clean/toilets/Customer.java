package clean.toilets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Customer extends JFrame implements ActionListener
{
    JTextField nameip;
    JTextField nationip;
    JRadioButton genmale;
    JRadioButton genfemale;
    JRadioButton genprefer;
    JTextField phoneip;
    JTextField addressip;
    JTextField emailip;
    JTextField unameip;
    JTextField pwdip;
    JButton add;
    public Customer()
    {
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setLayout(null);
        setVisible(true);
        setSize(1000,750);
        setLocation(200,60);
        JLabel cheading=new JLabel("ADD CUSTOMER DETAILS");
        cheading.setBounds(360,20,400,20);
        cheading.setFont(new Font("Courier PLAIN",Font.BOLD,20));
        add(cheading);
        ImageIcon i2=new ImageIcon(ClassLoader.getSystemResource("clean/toilets/toileticons/user.png"));
        JLabel userimage=new JLabel(i2);
        userimage.setBounds(360,20,250,250);
        add(userimage);
        JLabel name=new JLabel("Name:");
        name.setBounds(20,267,200,20);
        name.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(name);
        nameip=new JTextField();
        nameip.setBounds(105,267,300,25);
        add(nameip);
        JLabel nation=new JLabel("Nationality:");
        nation.setBounds(540,270,100,20);
        nation.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(nation);
        nationip=new JTextField();
        nationip.setBounds(640,270,300,25);
        add(nationip);
        JLabel gender=new JLabel("Gender:");
        gender.setBounds(15,340,100,20);
        gender.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(gender);
        genmale=new JRadioButton("Male");
        genmale.setBounds(105,340,80,25);
        genmale.setBackground(Color.WHITE);
        add(genmale);
        genfemale=new JRadioButton("Female");
        genfemale.setBounds(195,340,80,25);
        genfemale.setBackground(Color.WHITE);
        add(genfemale);
        genprefer=new JRadioButton("Prefer not to say");
        genprefer.setBounds(285,340,120,25);
        genprefer.setBackground(Color.WHITE);
        add(genprefer);
        ButtonGroup gendergroup=new ButtonGroup();
        gendergroup.add(genmale);
        gendergroup.add(genfemale);
        gendergroup.add(genprefer);
        JLabel address=new JLabel("Address:");
        address.setBounds(540,340,100,20);
        address.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(address);
        addressip=new JTextField();
        addressip.setBounds(640,340,300,25);
        add(addressip);
        JLabel phone=new JLabel("Contact No:");
        phone.setBounds(15,420,100,20);
        phone.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(phone);
        phoneip=new JTextField();
        phoneip.setBounds(110,420,295,25);
        add(phoneip);
        JLabel email=new JLabel("Email Id:");
        email.setBounds(540,420,100,20);
        email.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(email);
        emailip=new JTextField();
        emailip.setBounds(640,420,300,25);
        add(emailip);
        JLabel uname=new JLabel("Username:");
        uname.setBounds(15,500,100,20);
        uname.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(uname);
        unameip=new JTextField();
        unameip.setBounds(110,500,300,25);
        add(unameip);
        JLabel pwd=new JLabel("Password:");
        pwd.setBounds(540,500,100,20);
        pwd.setFont(new Font("Courier PLAIN",Font.BOLD,16));
        add(pwd);
        pwdip=new JTextField();
        pwdip.setBounds(640,500,300,25);
        add(pwdip);
        add=new JButton();
        add.setVisible(true);
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("clean/toilets/toileticons/add.png"));
        add.setIcon(i4);
        add.setBounds(420,550,149,43);
        add.setBackground(Color.LIGHT_GRAY);
        add.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add.addActionListener(this);
        add.setLayout(null);
        add(add);
        
    }
     public void actionPerformed(ActionEvent ae)
    {
           String name=nameip.getText();
           String nationality=nationip.getText();
           String gender=null;
           if(genmale.isSelected())
               gender="Male";
           else if(genfemale.isSelected())
               gender="Female";
           else
               gender="Prefer not to say";
           String phone=phoneip.getText();
           String address=addressip.getText();
           String email=emailip.getText();
           String username=unameip.getText();
           String password=pwdip.getText();
       try
       {
           Conn c=new Conn();
           String query="Insert into customer values('"+name+"','"+nationality+"','"+gender+"','"+phone+"','"+address+"','"+email+"','"+username+"','"+password+"')";
           c.s.executeUpdate(query);
           JOptionPane.showMessageDialog(null,"Customer details successfully saved!");
           setVisible(false);
       }
        
       catch(Exception e)
       {
          System.out.println(e); 
       }
    }
     public static void main(String args[])
    {
        new Customer();
    }

}