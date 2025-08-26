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
public class ApartmentType_Tables {
       public static void main(String[] args)
            
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getcon();
            st=con.createStatement();
            st.executeUpdate("CREATE TABLE apartment_type (" +
                 "id INT AUTO_INCREMENT PRIMARY KEY," + 
                 "name VARCHAR(200) NOT NULL," +               
                 "description TEXT" +              
                 ")");
            JOptionPane.showMessageDialog(null,"Apartment Type Table Created Successfully");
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
