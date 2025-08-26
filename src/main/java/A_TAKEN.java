
import java.sql.Date;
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
public class A_TAKEN {
   private int id;
   private int apartmentId;
   private int clientId;
   private String price;
   private java.util.Date dateTaken; 
   public A_TAKEN(){}
   public A_TAKEN(int ID, int APARTMENT_ID, int CLIENT_ID, String PRICE,  java.util.Date DATE_TAKEN)
   {
       this.id = ID;
       this.apartmentId = APARTMENT_ID;
       this.clientId = CLIENT_ID;
       this.price = PRICE;
       this.dateTaken = DATE_TAKEN;
   }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getApartmentId() {
        return apartmentId;
    }

    public void setApartmentId(int apartmentId) {
        this.apartmentId = apartmentId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public java.util.Date getDateTaken() {
        return dateTaken;
    }

    public void setDateTaken(java.util.Date dateTaken) {
        this.dateTaken = dateTaken;
    }
   
     //create a function to add  a new sale
    
    public boolean addNewSale(A_TAKEN sale)
    {
        
        PreparedStatement ps;
        
        String addQuery = "INSERT INTO `apartment_Taken`(`apartment_id`, `client_id`, `price`, `date_taken`) VALUES (?,?,?,?)";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(addQuery);
            ps.setInt(1,sale.getApartmentId());
            ps.setInt(2,sale.getClientId());
            ps.setString(3,sale.getPrice());
//          ps.setDate(4,sale.getDateTaken());
            ps.setDate(4, new java.sql.Date(sale.getDateTaken().getTime()));
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            Logger.getLogger(A_TAKEN.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }
    
    
    // create a function to edit the selected sale data
    public  boolean editSale(A_TAKEN sale)
    {
                PreparedStatement ps;
        
        String editQuery = "UPDATE `apartment_Taken` SET `apartment_id`=?, `client_id`=?, `price`=?, `date_taken`=? WHERE `id`=?";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(editQuery);
            ps.setInt(1,sale.getApartmentId());
            ps.setInt(2,sale.getClientId());
            ps.setString(3,sale.getPrice());
            ps.setDate(4, new java.sql.Date(sale.getDateTaken().getTime())); 
            ps.setInt(5, sale.getId()); 

            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            Logger.getLogger(A_TAKEN.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }
    
    
    // create a function to delete the selected Sale
    public boolean deleteSale(int saleId)
    {
        PreparedStatement ps;
        
        String deleteQuery = "DELETE FROM `apartment_Taken` WHERE `id`=? ";
        try {
            ps = ConnectionProvider.getcon().prepareStatement(deleteQuery);
            
            ps.setInt(1, saleId);
            
            return (ps.executeUpdate() > 0);

        } catch (SQLException ex) {
            
            Logger.getLogger(A_TAKEN.class.getName()).log(Level.SEVERE, null, ex);
            
            return false;
        } 
    }
    
    //create a function to return an arrayList of clients
    public ArrayList<A_TAKEN> salesList()
    {
        ArrayList<A_TAKEN> list = new  ArrayList<>();
        
        Statement st;
        ResultSet rs;
        
        String selectQuery = "SELECT * FROM `apartment_Taken`"; 
        
        try {
            
            st = ConnectionProvider.getcon().createStatement();
            rs = st.executeQuery(selectQuery);
            
            A_TAKEN sale;
            
            while (rs.next()) {
                
                sale = new A_TAKEN(rs.getInt(1),
                                    rs.getInt(2),
                                    rs.getInt(3),
                                    rs.getString(4),
                                    rs.getDate(5));
                
                list.add(sale);
            }
            
        } catch (SQLException ex) {
            
            Logger.getLogger(A_TAKEN.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
        
    }


}
