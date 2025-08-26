
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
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
public class A_APARTMENT {

    private int id;
    private int type;
    private String apartmenName;
    private int ownerId;
    private String price;
    private String address;
    private int bedrooms;
    private int bathrooms;
    private boolean balcony;
    private boolean garage;
    private boolean pool;
    private String comment;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getApartmenName() {
        return apartmenName;
    }

    public void setApartmenName(String apartmenName) {
        this.apartmenName = apartmenName;
    }

    public int getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(int ownerId) {
        this.ownerId = ownerId;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public int getBathrooms() {
        return bathrooms;
    }

    public void setBathrooms(int bathrooms) {
        this.bathrooms = bathrooms;
    }

    public boolean isBalcony() {
        return balcony;
    }

    public void setBalcony(boolean balcony) {
        this.balcony = balcony;
    }

    public boolean isGarage() {
        return garage;
    }

    public void setGarage(boolean garage) {
        this.garage = garage;
    }

    public boolean isPool() {
        return pool;
    }

    public void setPool(boolean pool) {
        this.pool = pool;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
   
    public A_APARTMENT() {
    }

    public A_APARTMENT(int ID, int TYPE, String APARTMENT_NAME, int OWNER_ID, String PRICE,
            String ADDRESS, int BEDROOMS, int BATHROOMS, boolean BALCONY,
            boolean GARAGE, boolean POOL, String COMMENT) {
        this.id = ID;
        this.type = TYPE;
        this.price = PRICE;
        this.ownerId = OWNER_ID;
        this.apartmenName = APARTMENT_NAME;
        this.address = ADDRESS;
        this.bathrooms = BATHROOMS;
        this.bedrooms = BEDROOMS;
        this.comment = COMMENT;
        this.balcony = BALCONY;
        this.garage = GARAGE;
        this.pool = POOL;

    }
    
     //create a function to add new   apartment
    public boolean  addNewApartment(A_APARTMENT apartment)
    {
        
        
        PreparedStatement ps;
        
        String addQuery = "INSERT INTO `apartment`(`type`, `apartment_name`, `owner_id`, `price`, `address`, `bedrooms`, `bathrooms`, `garage`, `balcony`, `pool`, `comment`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        
        try {
            ps = ConnectionProvider.getcon().prepareStatement(addQuery);
            ps.setInt(1, apartment.getType());
            ps.setString(2, apartment.getApartmenName());
            ps.setInt(3, apartment.getOwnerId());
            ps.setString(4, apartment.getPrice());
            ps.setString(5, apartment.getAddress());
            ps.setInt(6, apartment.getBedrooms());
            ps.setInt(7, apartment.getBathrooms());
            ps.setBoolean(8, apartment.isGarage());
            ps.setBoolean(9, apartment.isBalcony());
            ps.setBoolean(10, apartment.isPool());
            ps.setString(11, apartment.getComment());
            
            return (ps.executeUpdate() > 0 );

        } catch (SQLException ex) {
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    //create a function to edit selected  apartment
    public boolean  editApartment(A_APARTMENT apartment)
    {
         PreparedStatement ps;
        
String editQuery = "UPDATE apartment SET type=?, apartment_name=?, owner_id=?, price=?, address=?, bedrooms=?, bathrooms=?, garage=?, balcony=?, pool=?, comment=? WHERE id=?";        
        try {
            ps = ConnectionProvider.getcon().prepareStatement(editQuery);
            ps.setInt(1, apartment.getType());
            ps.setString(2, apartment.getApartmenName());
            ps.setInt(3, apartment.getOwnerId());
            ps.setString(4, apartment.getPrice());
            ps.setString(5, apartment.getAddress());
            ps.setInt(6, apartment.getBedrooms());
            ps.setInt(7, apartment.getBathrooms());
            ps.setBoolean(8, apartment.isGarage());
            ps.setBoolean(9, apartment.isBalcony());
            ps.setBoolean(10, apartment.isPool());
            ps.setString(11, apartment.getComment());
            ps.setInt(12, apartment.getId());
            return (ps.executeUpdate() > 0 );

        } catch (SQLException ex) {
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    
    //create a function to delete selected   apartment
    public boolean  removeApartment(int apartmentId)
    {
        
        PreparedStatement ps;
        
        String deleteQuery = "DELETE FROM `apartment` WHERE `id`=? ";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(deleteQuery);
            
            ps.setInt(1, apartmentId);
            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            
            return false;
        } 
    }
    
    //create a function to Search  apartment Id
    public A_APARTMENT  findApartment(int apartmentId)
    {
        
        PreparedStatement ps;
        ResultSet rs;
        A_APARTMENT apartment = null;
        
        String  searchQuery = "SELECT * FROM `apartment` WHERE  `id` = ?";
        
        try {
            
         
            ps = ConnectionProvider.getcon().prepareStatement(searchQuery);
            ps.setInt(1, apartmentId);
            rs = ps.executeQuery();
            if(rs.next())
            {
                apartment = new A_APARTMENT(rs.getInt("id"),
                                            rs.getInt("type"),
                                            rs.getString("apartment_name"), 
                                            rs.getInt("owner_id"),
                                            rs.getString("price"), 
                                            rs.getString("address"), 
                                            rs.getInt("bedrooms"),
                                            rs.getInt("bathrooms"),
                                            rs.getBoolean("balcony"),
                                            rs.getBoolean("garage"),
                                            rs.getBoolean("pool"), 
                                            rs.getString("comment"));
                
                return apartment;
            }
            else
            {
                {
                        JOptionPane.showMessageDialog(null," Apartment Not Found", "Error", 0);

                    }

            }
            
        } catch (SQLException ex) {
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return new A_APARTMENT();
    }
    
    // create a function to return an arrayList of apartments
    public  ArrayList<A_APARTMENT> apartmentsList()
    {
        
        ArrayList<A_APARTMENT> list = new ArrayList<>();
        Statement st;
        ResultSet rs;
        
        String selectQuery = "SELECT * FROM `apartment`"; 
        
        try {
            
            st = ConnectionProvider.getcon().createStatement();
            rs = st.executeQuery(selectQuery);
            
            A_APARTMENT apartment;
            
            while (rs.next()) {
                
                apartment = new A_APARTMENT(rs.getInt("id"),
                                            rs.getInt("type"),
                                            rs.getString("apartment_name"), 
                                            rs.getInt("owner_id"),
                                            rs.getString("price"), 
                                            rs.getString("address"), 
                                            rs.getInt("bedrooms"),
                                            rs.getInt("bathrooms"),
                                            rs.getBoolean("balcony"),
                                            rs.getBoolean("garage"),
                                            rs.getBoolean("pool"), 
                                            rs.getString("comment"));
                
                list.add(apartment);
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
    
    //create a function to return a list of apartment depending on the selected type
    
        public  ArrayList<A_APARTMENT> apartmentsListByType(int typeId)
    {
        
        ArrayList<A_APARTMENT> list = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        
        String selectQuery = "SELECT  * FROM `apartment` WHERE  `type`=?"; 
       
        try {
            
            ps = ConnectionProvider.getcon().prepareStatement(selectQuery);
            ps.setInt(1, typeId);
            rs = ps.executeQuery();
            
            A_APARTMENT apartment;
            
            while (rs.next()) {
                
                apartment = new A_APARTMENT(rs.getInt("id"),
                                            rs.getInt("type"),
                                            rs.getString("apartment_name"), 
                                            rs.getInt("owner_id"),
                                            rs.getString("price"), 
                                            rs.getString("address"), 
                                            rs.getInt("bedrooms"),
                                            rs.getInt("bathrooms"),
                                            rs.getBoolean("balcony"),
                                            rs.getBoolean("garage"),
                                            rs.getBoolean("pool"), 
                                            rs.getString("comment"));
                
                list.add(apartment);
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
    
        
         
        public  ArrayList<A_APARTMENT> apartmentsListByOwner(int ownerId)
    {
        
        ArrayList<A_APARTMENT> list = new ArrayList<>();
        PreparedStatement ps;
        ResultSet rs;
        
        String selectQuery = "SELECT  * FROM `apartment` WHERE `ownerId`=?"; 
       
        try {
            
            ps = ConnectionProvider.getcon().prepareStatement(selectQuery);
            ps.setInt(1, ownerId);
            rs = ps.executeQuery();
            
            A_APARTMENT apartment;
            
            while (rs.next()) {
                
                apartment = new A_APARTMENT(rs.getInt("id"),
                                            rs.getInt("type"),
                                            rs.getString("apartment_name"), 
                                            rs.getInt("owner_id"),
                                            rs.getString("price"), 
                                            rs.getString("address"), 
                                            rs.getInt("bedrooms"),
                                            rs.getInt("bathrooms"),
                                            rs.getBoolean("balcony"),
                                            rs.getBoolean("garage"),
                                            rs.getBoolean("pool"), 
                                            rs.getString("comment"));
                
                list.add(apartment);
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
    
        
         //create a function to add image to an   apartment
    public boolean  addImage(int apartmentId, String the_image_path)
    {
        
        
        PreparedStatement ps;
        
        String addQuery = "INSERT INTO `apartment_image`(`apartment_id`, `the_image`) VALUES(?,?)";
        
        try {
            
            try {
                FileInputStream apartmentImage = new FileInputStream(new File (the_image_path));
                
                 ps = ConnectionProvider.getcon().prepareStatement(addQuery);
                 ps.setInt(1, apartmentId);
                 ps.setBinaryStream(2, apartmentImage);
                return (ps.executeUpdate() > 0 );
                
            } catch (FileNotFoundException ex) {
//                Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
                  JOptionPane.showMessageDialog(null,ex.getMessage() + "Invalid File", "IMAGE ERROR", 2);
                return false;
            }
           
           

        } catch (SQLException ex) {
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    //create a function to get the selected property images list of
         public  HashMap<byte[], Integer> apartmentsImagesList(int apartmentId)
    {
        
        HashMap<byte[], Integer> list = new  HashMap<>();
        PreparedStatement ps;
        ResultSet rs;
        
        String selectQuery = "SELECT  * FROM `apartment_image` WHERE  `apartment_id`=?"; 
       
        try {
            
            ps = ConnectionProvider.getcon().prepareStatement(selectQuery);
            ps.setInt(1, apartmentId);
            rs = ps.executeQuery();
            
            
            while (rs.next()) {
                
                list.put(rs.getBytes("the_image"), rs.getInt("id"));
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }
    
         
         //create a function to get image by image id 
         public byte[] getImageById(int imageId)
    {
        
        PreparedStatement ps;
        ResultSet rs;
        
        String selectQuery = "SELECT `the_image`  FROM `apartment_image` WHERE  `id`=?"; 
       
        try {
            
            ps = ConnectionProvider.getcon().prepareStatement(selectQuery);
            ps.setInt(1, imageId);
            rs = ps.executeQuery();
            
            
            if (rs.next()) {
                
                return rs.getBytes("the_image");
            }
            
            else{
                return null;
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        
    }
    
         
         
           
         //create a function to remove apartment image  
        public boolean deleteApartmentImage(int imageId)
    {
        
        PreparedStatement ps;
        ResultSet rs;
        
        String deleteQuery = "DELETE  FROM `apartment_image` WHERE  `id`=?"; 
       
        try {
            
            ps = ConnectionProvider.getcon().prepareStatement(deleteQuery);
            ps.setInt(1, imageId);
          
            return (ps.executeUpdate() > 0);
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_APARTMENT.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        
    }
}
