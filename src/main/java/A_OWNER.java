
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import project.ConnectionProvider;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class A_OWNER {
    
    private int id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String address;
    
    public int getId()
            
    {
        return this.id;
    }
    
    public void setId(int ID)
            
    {
        this.id =ID;
    }
    
    public String getFname()
            
    {
        return this.firstName;
    }
    
    public void setFname(String FNAME)
    {
        this.firstName = FNAME;
    }
    
     public String getLname()
            
    {
        return this.lastName;
    }
    
    public void setLname(String LNAME)
    {
        this.lastName = LNAME;
    }
     public String getPhone()
            
    {
        return this.phone;
    }
    
    public void setPhone(String PHONE)
    {
        this.phone = PHONE;
    }
    
     public String getEmail()
            
    {
        return this.email;
    }
    
    public void setEmail(String EMAIL)
    {
        this.email = EMAIL;
    }
    
     public String getAddress()
            
    {
        return this.address;
    }
    
    public void setAddress(String ADDRESS)
    {
        this.address = ADDRESS;
    }
    
    public A_OWNER(){}
    public A_OWNER(int ID, String FNAME, String LNAME, String PHONE,String EMAIL, String ADDRESS)
    {
        this.id = ID;
        this.firstName = FNAME;
        this.lastName = LNAME;
        this.phone = PHONE;
        this.email = EMAIL;
        this.address = ADDRESS;
        
    }
    
    //create a function to add  a new client
    // creation of owner in database
    
    public boolean addNewOwner(A_OWNER owner)
    {
        
        PreparedStatement ps;
        
        String addQuery = "INSERT INTO `apartment_owner`(`first_name`, `last_name`, `phone_number`, `email`, `address`) VALUES (?,?,?,?,?)";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(addQuery);
            ps.setString(1,owner.getFname());
            ps.setString(2,owner.getLname());
            ps.setString(3,owner.getPhone());
            ps.setString(4,owner.getEmail());
            ps.setString(5,owner.getAddress());
            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            Logger.getLogger(A_OWNER.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }
    
    
    // create a function to edit the selected owner data
    public  boolean editOwnerData(A_OWNER owner)
    {
                PreparedStatement ps;
        
        String editQuery = "UPDATE `apartment_owner` SET `first_name`=?, `last_name`=?, `phone_number`=?, `email`=?, `address`=? WHERE `id`=?";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(editQuery);
            ps.setString(1,owner.getFname());
            ps.setString(2,owner.getLname());
            ps.setString(3,owner.getPhone());
            ps.setString(4,owner.getEmail());
            ps.setString(5,owner.getAddress());
            ps.setInt(6, owner.getId());
            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            Logger.getLogger(A_OWNER.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    
    // create a function to delete the selected owner 
    public boolean deleteOwner(int ownerId)
    {
        PreparedStatement ps;
        
        String deleteQuery = "DELETE FROM `apartment_owner` WHERE `id`=? ";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(deleteQuery);
            
            ps.setInt(1, ownerId);
            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            
            Logger.getLogger(A_OWNER.class.getName()).log(Level.SEVERE, null, ex);
            
            return false;
        } 
    }
    
    //create a function to return an arrayList of owners
    public ArrayList<A_OWNER> ownersList()
    {
        ArrayList<A_OWNER> list = new  ArrayList<>();
        
        Statement st;
        ResultSet rs;
        PreparedStatement ps;
        String selectQuery = "SELECT * FROM `apartment_owner`"; 
        
        try {
            
            st = ConnectionProvider.getcon().createStatement();
            rs = st.executeQuery(selectQuery);
            
            A_OWNER owner;
            
            while (rs.next()) {
                
                owner = new A_OWNER(rs.getInt(1),
                                    rs.getString(2),
                                    rs.getString(3),
                                    rs.getString(4),
                                    rs.getString(5),
                                    rs.getString(6));
                
                list.add(owner);
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_OWNER.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
}
