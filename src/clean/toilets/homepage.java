package clean.toilets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
public class homepage extends JFrame implements ActionListener
{
    JButton searchbutton;
    static JTextField searchip;
    static double userlat;
    static double userlon;
    static List<Toilet> toilets=new ArrayList<>();
    public homepage()
    {
        setLayout(null);
        getContentPane().setBackground(Color.LIGHT_GRAY);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("clean/toilets/toileticons/clean.jpg"));
        JLabel image=new JLabel(i1);
        image.setBounds(440,30,500,500);
        add(image);
        setVisible(true);
        searchip=new JTextField();
        searchip.setBounds(440,550,500,30);
        add(searchip);
        JLabel searchtext=new JLabel("Enter your current location");
        searchtext.setBounds(550,580,500,40);
        searchtext.setFont(new Font("Courier PLAIN",Font.BOLD,20));
        add(searchtext);
        searchbutton=new JButton();
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("clean/toilets/toileticons/SEARCH.png"));
        searchbutton.setIcon(i4);
        searchbutton.setBounds(630,625,100,42);
        searchbutton.setBackground(Color.LIGHT_GRAY);
        searchbutton.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        searchbutton.addActionListener(this);
        add(searchbutton);
        JMenuBar menubar=new JMenuBar();
        setJMenuBar(menubar);
        JMenu details=new JMenu("Details");
        details.setFont(new Font("Courier PLAIN",Font.BOLD,15));
        menubar.add(details);
        JMenuItem customerDetails=new JMenuItem("Add Customer Details");
        customerDetails.addActionListener(this);
        customerDetails.setFont(new Font("Serif Bold",Font.BOLD,15));
        details.add(customerDetails);
        JMenu ticket=new JMenu("Ticket");
        ticket.setFont(new Font("Courier PLAIN",Font.BOLD,15));
        menubar.add(ticket);
        JMenuItem pass=new JMenuItem("Boarding Pass");
        pass.setFont(new Font("Serif Bold",Font.BOLD,15));
        ticket.add(pass);
    }
     public void actionPerformed(ActionEvent ae)
    {
      if(ae.getSource()==searchbutton)
      {
        
        new Nominatim();
        userlat=Nominatim.getLat();
        userlon=Nominatim.getLon();
        toilets=ToiletFinder.getNearbyToilets(userlat, userlon);
        new Toilettable(userlat,userlon);
      
      }
      String text=ae.getActionCommand();
      if(text.equals("Add Customer Details"))
          new Customer();
      
    }
    public static String getlocation()
    {
        return searchip.getText();
    }

    public static void main(String args[])
    {
        new homepage();
    }
}
