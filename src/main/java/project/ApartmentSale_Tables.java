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
public class ApartmentSale_Tables {
    
    public static void main(String[] args)
            
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getcon();
            st=con.createStatement();
            st.executeUpdate("CREATE TABLE apartment_Taken (" +
                 "id INT AUTO_INCREMENT PRIMARY KEY," + 
                 "apartment_id INT(11) NOT NULL," +  
                 "owner_id INT(11) NOT NULL," + 
                 "price VARCHAR(20) NOT NULL," + 
                 "date_taken DATE" +  
                 ")");
            JOptionPane.showMessageDialog(null,"Apartment Sale Table Created Successfully");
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

