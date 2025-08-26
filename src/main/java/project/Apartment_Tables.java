/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author HP
 */
public class Apartment_Tables {
    
    public static void main(String[] args)
            
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getcon();
            st=con.createStatement();
            st.executeUpdate("CREATE TABLE apartment (" +
                 "id INT AUTO_INCREMENT PRIMARY KEY," + 
                 "type INT (11) NOT NULL," +  
                 "apartment_name VARCHAR(50) NOT NULL," + 
                 "owner_id INT(50) NOT NULL," + 
                 "price VARCHAR(50) NOT NULL," +  
                 "address TEXT," +
                 "bedrooms INT(10) NOT NULL," +  
                 "bathrooms INT(10) NOT NULL," +  
                 "garage BOOLEAN ," +  
                 "balcony BOOLEAN ," +  
                 "pool BOOLEAN ," +  
                 "comment TEXT" +  
                 ")");
            JOptionPane.showMessageDialog(null,"Apartment  Table Created Successfully");
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, e);
        }
        finally
        {
             try
        {
            con.close();
            st.close();
        }
        catch(Exception e)
        {}
        }
        }
    
}
