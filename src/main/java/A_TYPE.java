
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import project.ConnectionProvider;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author HP
 */
public class A_TYPE {
   
    private int id;
    private String name;
    private String description;
    
    
    //CREATE GETERS AND SETERS
    
    public Integer getId()
    {
        return id;
    }
    
    public void setId (Integer ID)
    {
        this.id =ID;
    }
    
    public String getName()
    {
        return name;
    }
    
    public void setName(String NAME)
    {
        this.name = NAME;
    }
    
    public String getDescription()
    {
        return description;
    }
    
    public void setDescription(String DESCRIPTION)
    {
        this.description = DESCRIPTION;
    }
    
    
    //CREATE THE CLASS CONSTRUCTORS
    public A_TYPE(){}
    
    public A_TYPE(Integer ID, String NAME, String DESCRIPTION)
    {
        this.id = ID;
        this.name = NAME;
        this.description = DESCRIPTION;
    }
    
    // CREATE A FUNCTION TO INSERT - EDIT - REMOVE TYPE
    
    public boolean execTypeQuery(String queryType, A_TYPE type)
    {
        PreparedStatement ps;
        
        //add new type
        if(queryType.equals("add"))
        {
            try
            {
            // query -> INSERT INTO `apartment_type`(`name`, `description`) VALUES (?,?)
            ps = ConnectionProvider.getcon().prepareStatement("INSERT INTO `apartment_type` (name, description) VALUES (?,?)");            
            ps.setString(1, type.getName());
            ps.setString(2, type.getDescription());
            
            return (ps.executeUpdate() > 0);

            }
            catch(SQLException  ex)
            {
                Logger.getLogger(A_TYPE.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
       
    
    
    else if(queryType.equals("edit"))
        {
            try
            {
            // query -> UPDATE `apartment_type` SET `name`=?, `description`=? WHERE `id` = ?
            ps = ConnectionProvider.getcon().prepareStatement("UPDATE `apartment_type` SET `name`=?, `description`=? WHERE `id` = ?");            
            ps.setString(1, type.getName());
            ps.setString(2, type.getDescription());
            ps.setInt (3, type.getId());
            
            return (ps.executeUpdate() > 0);

            }
            catch(SQLException  ex)
            {
                Logger.getLogger(A_TYPE.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
       else if(queryType.equals("remove"))
        {
            try
            {
            // query -> DELETE FROM  `apartment_type`  WHERE `id` = ?
            ps = ConnectionProvider.getcon().prepareStatement("DELETE FROM  `apartment_type`  WHERE `id` = ?");            
            ps.setInt (1, type.getId());
            
            return (ps.executeUpdate() > 0);

            }
            catch(SQLException  ex)
            {
                Logger.getLogger(A_TYPE.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
        }
        else
       {
           JOptionPane.showMessageDialog(null, "Enter The Correct Query(add,edit,remove)", "Invalid Operation",2);
          return false; 
       }
     
    }
    
    //CREATE A FUCTION TO RETURN A LIST OF ALL TYPES IN A HashMap
    public HashMap<String,Integer> getTypesMap()
    {
        HashMap<String, Integer> map = new HashMap<>();
        
        Statement st;
        ResultSet rs;
        
        try {
            st  = ConnectionProvider.getcon().createStatement();
            rs = st.executeQuery("SELECT * FROM `apartment_type`");
            
            A_TYPE  type;
            
            while(rs.next())
            {
                type = new A_TYPE(rs.getInt(1), rs.getString(2), rs.getString(3));
                
                map.put(type.getName(), type.getId());
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(A_TYPE.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return map;
    }
    
    //CREATE A FUNCTION TO GET A TYPE DATA BY ID
    //WE CAN USE getTypeMap() function to get id and name
    //But we want the description to
    
    public A_TYPE getTypeById(Integer id)
            
    {
            PreparedStatement ps;
            ResultSet rs;
            
            A_TYPE  type = new A_TYPE();

            try {
                ps  = ConnectionProvider.getcon().prepareStatement("SELECT *FROM `apartment_type` WHERE `id`=?");
                ps.setInt(1, id);
                rs = ps.executeQuery();
                
                
                
                if (rs.next())
                {
                    type.setId(id);
                    type.setName(rs.getString(2));
                    type.setDescription(rs.getString(3));
                }
            }
             catch (SQLException ex) {
                Logger.getLogger(A_TYPE.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            return type;
    }
}
