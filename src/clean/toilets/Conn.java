
package clean.toilets;

import java.sql.*;

public class Conn 
{
    Connection con;
    Statement s;
     public Conn()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con=DriverManager.getConnection("jdbc:mysql:///cleantoilets","root","aditi");
            s=con.createStatement();
           
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
