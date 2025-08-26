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
public class ApartmentClient_Tables {
    
    public static void main(String[] args)
            
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getcon();
            st=con.createStatement();
            st.executeUpdate("CREATE TABLE apartment_client (" +
                 "id INT AUTO_INCREMENT PRIMARY KEY," + 
                 "first_name VARCHAR(50) NOT NULL," +  
                 "last_name VARCHAR(50) NOT NULL," + 
                 "phone_number VARCHAR(50) NOT NULL," + 
                 "email VARCHAR(50) NOT NULL," +  
                 "address TEXT" +              
                 ")");
            JOptionPane.showMessageDialog(null,"Apartment Owner Table Created Successfully");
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
