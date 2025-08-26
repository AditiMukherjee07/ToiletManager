package clean.toilets;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Rating extends JFrame implements ActionListener
{
    int rating = 0; // stores user rating (1–5)
    JLabel ratingLabel;
    JButton[] stars;
    JButton submit;
    public Rating() 
    {
        setTitle("Star Rating");
        setSize(400, 250);
        setLocation(450,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        stars = new JButton[5];
        for (int i = 0; i < 5; i++) 
        {
            final int starValue = i + 1;
            stars[i] = new JButton("☆"); 
            stars[i].setFont(new Font("Segoe UI Symbol", Font.PLAIN, 40));
            stars[i].setFocusPainted(false);
            stars[i].setBorderPainted(false);
            stars[i].setContentAreaFilled(false);

            stars[i].addActionListener(e -> 
            {
                rating = starValue;
                updateStars(rating);
                ratingLabel.setText("Your Rating: " + rating);
            });

            add(stars[i]);
        }

        ratingLabel = new JLabel("Your Rating: 0");
        add(ratingLabel);

        // Submit button
        submit=new JButton("Submit Rating");
        submit.addActionListener(this);
        add(submit);
        setVisible(true);
    }

    private void updateStars(int rating) 
    {
        for (int i = 0; i < 5; i++) 
        {
            if (i < rating) 
            {
                stars[i].setText("★"); 
                stars[i].setForeground(Color.ORANGE);
            } 
            else 
            {
                stars[i].setText("☆"); 
                stars[i].setForeground(Color.GRAY);
            }
        }
    }
   
    private void submitRating() 
    {
        if (rating == 0) 
        {
            JOptionPane.showMessageDialog(this, "Please select a rating before submitting.");
            return;
        }
        String toiletname=Toilettable.getTName();
        String address=Toilettable.getAddress();
        int toiletid=Toilettable.getId(toiletname,address);
        try 
        {
            Conn c=new Conn();
            String query1 = "insert into ratings (toilet_id,rating) values ("+toiletid+","+rating+")";
            c.s.executeUpdate(query1);
            String query2=" update toilet" + " set avg_rating=("+ "select avg(rating) from ratings where toilet_id="+ toiletid +")"+" where toilet_id="+ toiletid ;
            c.s.executeUpdate(query2);
            JOptionPane.showMessageDialog(this, "Rating submitted successfully!");
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        }
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==submit)
            submitRating();
    }
    public static void main(String[] args) 
    {
        new Rating();
    }
}