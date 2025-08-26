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
public class TABLES {
    public static void main(String[] args)
            
    {
        Connection con=null;
        Statement st=null;
        try
        {
            con=ConnectionProvider.getcon();
            st=con.createStatement();
            st.executeUpdate("CREATE TABLE tenants (" +
                 "id INT AUTO_INCREMENT PRIMARY KEY," +
                 "username VARCHAR(200) NOT NULL," +               
                 "password VARCHAR(50) NOT NULL" +              
                 ")");
            JOptionPane.showMessageDialog(null,"Tenants Table Created Successfully");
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

