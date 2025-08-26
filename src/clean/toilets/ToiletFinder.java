
package clean.toilets;
import java.sql.*;
import java.util.*;
class Toilet 
{
    int id;
    String name;
    String address;
    double lat;
    double lon;
    double distance;
    Double avgrating;
    

    public Toilet(int id, String name, String address, double lat, double lon, double distance,Double avgrating) 
    {
        this.id = id;
        this.name = name;
        this.address = address;
        this.lat = lat;
        this.lon = lon;
        this.distance = distance;
        this.avgrating=avgrating;
    }

    
    
}

public class ToiletFinder 
{
    public static double haversine(double lat1, double lon1, double lat2, double lon2)  //calculates distancebetween users current location anmd a toilet in db
    {
    final int R = 6371; //radius of earth in km
    double latDistance = Math.toRadians(lat2 - lat1);
    double lonDistance = Math.toRadians(lon2 - lon1);
    double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2) + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))* Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
    double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c; //distance in km
    }
    public static List<Toilet> getNearbyToilets(double userLat, double userLon) 
    {
        List<Toilet> toilets = new ArrayList<>();

        try 
        {
            
            Conn c=new Conn();
            ResultSet rs = c.s.executeQuery("select toilet_id, name, address, latitude, longitude,avg_rating from toilet");

            while (rs.next()) 
            {
                int id = rs.getInt("toilet_id");
                String name = rs.getString("name");
                String address = rs.getString("address");
                double lat = rs.getDouble("latitude");
                double lon = rs.getDouble("longitude");
                Double avgrating=rs.getDouble("avg_rating");
                double distance = haversine(userLat, userLon, lat, lon);
                if (distance <= 5.0)  //only toilets within 5 km
                    toilets.add(new Toilet(id, name, address, lat, lon, distance,avgrating));
                
            }

            rs.close();
            

            // Sort toilets by distance
            toilets.sort((a, b) -> Double.compare(a.distance, b.distance));

        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }

        return toilets;
    }

    
}

