
package clean.toilets;
import java.net.*;
import java.io.*;
import org.json.*;

public class Nominatim 
{
    static double userlat;
    static double userlon;
    public Nominatim()
    {
        try
        {
            String location=homepage.getlocation();
            String userLocation = location;
        String urlStr = "https://nominatim.openstreetmap.org/search?q=" 
                        + URLEncoder.encode(userLocation, "UTF-8") 
                        + "&format=json&limit=1";

        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("User-Agent", "Mozilla/5.0"); // required by Nominatim

        BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String inputLine;
        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        JSONArray arr = new JSONArray(response.toString());
        if (arr.length() > 0) {
            JSONObject obj = arr.getJSONObject(0);
            userlat = obj.getDouble("lat");
            userlon = obj.getDouble("lon");
            System.out.println("Lat: " + userlat + " Lon: " + userlon);
        } else {
            System.out.println("No results found!");
        }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        
    }
    public static double getLat()
    {
        return userlat;
    }
    public static double getLon()
    {
        return userlon;
    }
    public static void main(String[] args)  
    {
        new Nominatim();
    }
}