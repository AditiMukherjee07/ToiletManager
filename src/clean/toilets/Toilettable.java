
package clean.toilets;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.sql.*;
public class Toilettable extends JFrame
{
    JTable table;
    DefaultTableModel model;
    static double userlat;
    static double userlon;
    static String toiletname;
    static String address;
    static int toiletid;
    public Toilettable(double userLat, double userLon) {
        setTitle("Nearby Toilets");
        setSize(600, 400);
        setLocation(400,150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        String[] columnNames = {"Name", "Address", "Distance (km)", "Rating"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        List<Toilet> toilets = ToiletFinder.getNearbyToilets(userLat, userLon);
        for (Toilet t : toilets) 
        {
            model.addRow(new Object[]
            {
                t.name,
                t.address,
                String.format("%.2f", t.distance),
                t.avgrating
            });
        }

        add(new JScrollPane(table), BorderLayout.CENTER);
        table.addMouseListener(new java.awt.event.MouseAdapter() 
        {
           public void mouseClicked(java.awt.event.MouseEvent evt) 
           {
            
               int row = table.getSelectedRow();
               if (row != -1) 
               {
                 toiletname = (String) model.getValueAt(row, 0);
                 address = (String) model.getValueAt(row, 1);
                 System.out.println("working");
                new ToiletDetails(toiletname, address).setVisible(true);
            }
        }
    
});
        setVisible(true);
    }
    public static String getTName()
    {
        return toiletname;
    }
    public static String getAddress()
    {
        return address;
    }
    public static int getId(String toiletname,String address)
    {
        try
        {
            Conn c=new Conn();
            String query="select toilet_id from toilet where name='"+toiletname+"'and address='"+address+"'";
            ResultSet rs=c.s.executeQuery(query);
            if(rs.next())
              toiletid=rs.getInt("toilet_id");
            return toiletid;
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        return -1;
    }
    public static void main(String[] args) 
    {
        userlat=Nominatim.getLat();
        userlon=Nominatim.getLon(); 
        new Toilettable(userlat, userlon);
    }
}

