
package clean.toilets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class ToiletDetails extends JFrame implements ActionListener
{
    String imagepath;
    Double rating;
    double price;
    JButton rate;
    public ToiletDetails(String toiletname,String address)
    {
        setLayout(null);
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setLocation(150,30);
        setSize(800,500);
        setTitle(toiletname);
        try
        {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select avg_rating,imagepath,price from toilet where name='"+ toiletname+"' "+"and address='"+address+"'");
            while(rs.next())
            {
                rating=rs.getDouble("avg_rating");
                imagepath=rs.getString("imagepath");
                price=rs.getDouble("price");
            }
            rs.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        JLabel payl=new JLabel("Pay to use:");
        payl.setFont(new Font("Arial",Font.BOLD,20));
        payl.setBounds(315,20,150,25);
        add(payl);
        String pr=String.valueOf(price);
        JLabel pric=new JLabel(pr);
        pric.setFont(new Font("Arial",Font.BOLD,20));
        pric.setBounds(425,20,100,25);
        add(pric);
        JLabel rat=new JLabel("Rating:");
        rat.setFont(new Font("Arial",Font.BOLD,20));
        rat.setBounds(315,60,100,25);
        add(rat);
        String ratval=String.valueOf(rating);
        JLabel ratl=new JLabel(ratval);
        ratl.setFont(new Font("Arial",Font.BOLD,20));
        ratl.setBounds(415,60,40,25); 
        add(ratl);
        JLabel ten=new JLabel("/10");
        ten.setFont(new Font("Arial",Font.BOLD,20));
        ten.setBounds(460,60,40,25); 
        add(ten);
        rate=new JButton();
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("clean/toilets/toileticons/rate.png"));
        rate.setIcon(i4);
        rate.setBounds(315,100,122,49);
        rate.setBackground(Color.LIGHT_GRAY);
        rate.setBorder(BorderFactory.createEmptyBorder());
        rate.addActionListener(this);
        add(rate);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource(imagepath));
        JLabel image=new JLabel(i1);
        image.setBounds(5,5,283,178);
        add(image);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==rate)
             new Login();
    }
    public static void main(String args[])
    {
        String toiletname=Toilettable.getTName();
        String address=Toilettable.getAddress();
        System.out.print(toiletname);
        new ToiletDetails(toiletname,address);
    }
}
