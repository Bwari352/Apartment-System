
import java.awt.Color;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author HP
 */
public class APARTMENTS_ON_SALE extends javax.swing.JFrame {

    /**
     * Creates new form APARTMENTS_ON_SALE
     */
    public APARTMENTS_ON_SALE() {
        initComponents();
        
            //set border to the  Jpanel_title
        Border panel_title_border = BorderFactory.createMatteBorder(0,0,3,0, new Color(125,125,125));
        jPanel_Title.setBorder(panel_title_border);
        
        
        Border button_border = BorderFactory.createMatteBorder(3,3,3,3, new Color(255,255,255));
        jButton_Add_Sale.setBorder(button_border);
        jButton_Edit_Sale.setBorder(button_border);
        jButton_Remove_Sale.setBorder(button_border);
        
        
        //populate the jtable with apartment id  owner id price
        fillJtableApartments();
        
        //populate the jtable with client id  client id fiest name and last name
        fillJtableClients();
        
        
               //change the jtable row height
               jTable_Clients.setRowHeight(40);
               //change the jtable row height
               jTable_Apartments.setRowHeight(40);
        
        //populate jtable for sales       
               
        fillJtableSales();
        
                       jTable_Sales.setRowHeight(40);

               
    }

    
        // create a function to populate the jTable with apartment info
     public void fillJtableApartments()
            {
              
                A_APARTMENT apartment = new A_APARTMENT();
                ArrayList<A_APARTMENT> apartmentList = apartment.apartmentsList();
                
                //jTable columns
                String [] colNames =   {"id", "client_id", "price"};
                
                //jTable row
                //ownersList.size() = the size of the arrayList
                //6  = the number of columns
                Object [][] rows = new Object[apartmentList.size()] [3];
                
                //add data form the list to the rows
                for(int i = 0 ; i < apartmentList.size(); i++)
                {
                    rows [i][0] = apartmentList.get(i).getId();
                    rows [i][1] = apartmentList.get(i).getOwnerId();
                    rows [i][2] = apartmentList.get(i).getPrice();

           
                }
                
               DefaultTableModel model = new DefaultTableModel(rows, colNames);
               jTable_Apartments.setModel(model);
               
            }
     
        // create a function to populate the jTable with Tenants info
     public void fillJtableClients()
            {
               A_CLIENT client = new A_CLIENT();
                ArrayList<A_CLIENT> clientList = client.clientsList();
                
                //jTable columns
                String [] colNames =   {"ID", "First Name",  "Last Name"};
                
                //jTable row
                //ownersList.size() = the size of the arrayList
                //6  = the number of columns
                Object [][] rows = new Object[clientList.size()] [3];
                
                //add data form the list to the rows
                for(int i = 0 ; i < clientList.size(); i++)
                {
                    rows [i][0] = clientList.get(i).getId();
                    rows [i][1] = clientList.get(i).getFname();
                    rows [i][2] = clientList.get(i).getLname();
                

                }
                
               DefaultTableModel model = new DefaultTableModel(rows, colNames);
               jTable_Clients.setModel(model);
               
            }
    
     
       // create a function to populate the jTable with sales info
     public void fillJtableSales()
            {
               A_TAKEN sale = new A_TAKEN();
                ArrayList<A_TAKEN> salesList = sale.salesList();
                
                //jTable columns
                String [] colNames =   {"ID", "Apartment",  "Client", "Price", "Date"};
                
                //jTable row
                //ownersList.size() = the size of the arrayList
                //5  = the number of columns
                Object [][] rows = new Object[salesList.size()] [5];
                
                //add data form the list to the rows
                for(int i = 0 ; i < salesList.size(); i++)
                {
                    rows [i][0] = salesList.get(i).getId();
                    rows [i][1] = salesList.get(i).getApartmentId();
                    rows [i][2] = salesList.get(i).getClientId();
                    rows [i][3] = salesList.get(i).getPrice();
                    rows [i][4] = salesList.get(i).getDateTaken();
                

                }
                
               DefaultTableModel model = new DefaultTableModel(rows, colNames);
               jTable_Sales.setModel(model);
               
            }
    
     
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel_Title = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField_Id = new javax.swing.JTextField();
        jTextField_ApartmentId = new javax.swing.JTextField();
        jButton_Edit_Sale = new javax.swing.JButton();
        jButton_Add_Sale = new javax.swing.JButton();
        jButton_Remove_Sale = new javax.swing.JButton();
        jLabel_ClientId = new javax.swing.JLabel();
        jTextField_ClientId = new javax.swing.JTextField();
        jLabel_Price = new javax.swing.JLabel();
        jTextField_Price = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable_Apartments = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable_Clients = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        jDateChooser_DateReg = new com.toedter.calendar.JDateChooser();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable_Sales = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jButton_Refresh = new javax.swing.JButton();
        jButton_Refresh_Client = new javax.swing.JButton();
        jButton_Add_Tenant = new javax.swing.JButton();
        jButton_Refresh_Apartment = new javax.swing.JButton();
        jButton_Add_Apartment = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(0, 153, 204));
        jPanel3.setPreferredSize(new java.awt.Dimension(1013, 539));

        jPanel_Title.setBackground(new java.awt.Color(204, 255, 255));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Algerian", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 0, 255));
        jLabel3.setText("APARTMENT TAKEN");

        javax.swing.GroupLayout jPanel_TitleLayout = new javax.swing.GroupLayout(jPanel_Title);
        jPanel_Title.setLayout(jPanel_TitleLayout);
        jPanel_TitleLayout.setHorizontalGroup(
            jPanel_TitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_TitleLayout.createSequentialGroup()
                .addGap(424, 424, 424)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel_TitleLayout.setVerticalGroup(
            jPanel_TitleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_TitleLayout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel4.setText("ID:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel5.setText("Apartment ID:");

        jTextField_Id.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jTextField_ApartmentId.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jButton_Edit_Sale.setBackground(new java.awt.Color(0, 51, 204));
        jButton_Edit_Sale.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Edit_Sale.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Edit_Sale.setText("Edit");
        jButton_Edit_Sale.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Edit_Sale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Edit_SaleActionPerformed(evt);
            }
        });

        jButton_Add_Sale.setBackground(new java.awt.Color(0, 204, 51));
        jButton_Add_Sale.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Add_Sale.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Add_Sale.setText("Add");
        jButton_Add_Sale.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Add_Sale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Add_SaleActionPerformed(evt);
            }
        });

        jButton_Remove_Sale.setBackground(new java.awt.Color(255, 51, 51));
        jButton_Remove_Sale.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Remove_Sale.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Remove_Sale.setText("Delete");
        jButton_Remove_Sale.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Remove_Sale.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Remove_SaleActionPerformed(evt);
            }
        });

        jLabel_ClientId.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel_ClientId.setText("Clients ID:");

        jTextField_ClientId.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N

        jLabel_Price.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel_Price.setText("Price:");

        jTextField_Price.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jTextField_Price.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField_PriceActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel9.setText("Date Registration:");

        jTable_Apartments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_Apartments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_ApartmentsMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable_Apartments);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel10.setText("Apartments Details:");

        jTable_Clients.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_Clients.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_ClientsMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(jTable_Clients);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel11.setText("Tenants/Client Details:");

        jDateChooser_DateReg.setDateFormatString("yyyy-mm-dd");

        jTable_Sales.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_Sales.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable_SalesMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(jTable_Sales);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel12.setText("Sale Details:");

        jButton_Refresh.setBackground(new java.awt.Color(153, 153, 0));
        jButton_Refresh.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Refresh.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Refresh.setText("Refresh");
        jButton_Refresh.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Refresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_RefreshActionPerformed(evt);
            }
        });

        jButton_Refresh_Client.setBackground(new java.awt.Color(153, 153, 0));
        jButton_Refresh_Client.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Refresh_Client.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Refresh_Client.setText("Refresh");
        jButton_Refresh_Client.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Refresh_Client.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Refresh_ClientActionPerformed(evt);
            }
        });

        jButton_Add_Tenant.setBackground(new java.awt.Color(0, 204, 51));
        jButton_Add_Tenant.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Add_Tenant.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Add_Tenant.setText("Add  Tenant");
        jButton_Add_Tenant.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Add_Tenant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Add_TenantActionPerformed(evt);
            }
        });

        jButton_Refresh_Apartment.setBackground(new java.awt.Color(153, 153, 0));
        jButton_Refresh_Apartment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Refresh_Apartment.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Refresh_Apartment.setText("Refresh");
        jButton_Refresh_Apartment.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Refresh_Apartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Refresh_ApartmentActionPerformed(evt);
            }
        });

        jButton_Add_Apartment.setBackground(new java.awt.Color(0, 204, 51));
        jButton_Add_Apartment.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton_Add_Apartment.setForeground(new java.awt.Color(255, 255, 255));
        jButton_Add_Apartment.setText("Add Apartment");
        jButton_Add_Apartment.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton_Add_Apartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_Add_ApartmentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel_Title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton_Add_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton_Edit_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton_Remove_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 11, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jDateChooser_DateReg, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel_Price)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField_Price, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel_ClientId)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField_ClientId, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel5))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextField_ApartmentId, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                                            .addComponent(jTextField_Id))))
                                .addGap(42, 42, 42)))))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton_Refresh, javax.swing.GroupLayout.DEFAULT_SIZE, 276, Short.MAX_VALUE)
                    .addComponent(jLabel12)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton_Refresh_Client, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton_Add_Tenant, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Add_Apartment, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Refresh_Apartment, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(13, 13, 13))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(63, 63, 63)
                        .addComponent(jLabel10)
                        .addGap(12, 12, 12))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel_Title, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 377, Short.MAX_VALUE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_Id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField_ApartmentId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_ClientId, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_ClientId, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_Price)
                            .addComponent(jTextField_Price, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jDateChooser_DateReg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(53, 53, 53)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton_Add_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Edit_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_Remove_Sale, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_Refresh_Client, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_Refresh_Apartment, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_Refresh, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton_Add_Tenant, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_Add_Apartment, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(58, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1149, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 684, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton_Edit_SaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Edit_SaleActionPerformed
       try
       {
           //edit sale
       int id = Integer.valueOf(jTextField_Id.getText());
       int apartmentId = Integer.valueOf(jTextField_ApartmentId.getText());
       int clientId = Integer.valueOf(jTextField_ClientId.getText());
       String price = jTextField_Price.getText();
      // SimpleDateFormat dateFormat = new SimpleDateFormat ("YYYY-MM-dd");
       //String dateTaken = dateFormat.format(jDateChooser_DateReg.getDate()) ;
       
       java.util.Date dateTaken = jDateChooser_DateReg.getDate();
       A_TAKEN sale = new A_TAKEN(id, apartmentId, clientId, price, dateTaken);
       
       if(new A_TAKEN().editSale(sale))
       {
            JOptionPane.showMessageDialog(null, "The Sale Has Been Updated ", "Update Sale", 1);

       }
       else
       {
            JOptionPane.showMessageDialog(null, "The Sale Has Not Been Updated ", "Update Sale", 2);

       }
       }
       catch(Exception ex)
       {
            JOptionPane.showMessageDialog(null, "Select Sale Id Apartment Id ,The Client Id and Registration Date ", "Update Sale", 2);

       }
    }//GEN-LAST:event_jButton_Edit_SaleActionPerformed

    private void jButton_Add_SaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Add_SaleActionPerformed
     try
     {
       //add a new sale
       
       
       //int id = Integer.valueOf(jTextField_Id.getText());
       int apartmentId = Integer.valueOf(jTextField_ApartmentId.getText());
       int clientId = Integer.valueOf(jTextField_ClientId.getText());
       String price = jTextField_Price.getText();
       
       //SimpleDateFormat dateFormat = new SimpleDateFormat ("MMM-d-y");
       //String dateTaken = dateFormat.format(jDateChooser_DateReg.getDate()) ;
       java.util.Date dateTaken = jDateChooser_DateReg.getDate();
       if (dateTaken == null) {
         JOptionPane.showMessageDialog(null, "Please select a date.");
       return;
        }
       A_TAKEN sale = new A_TAKEN(0, apartmentId, clientId, price, dateTaken);
       
       if(new A_TAKEN().addNewSale(sale))
       {
            JOptionPane.showMessageDialog(null, "A New Sale Has Been Made ", "Add Sale", 1);

       }
       else
       {
            JOptionPane.showMessageDialog(null, "A Sale Has Not Been Created ", "Add Sale", 2);

       }
     }
     catch(Exception ex)
     {
           JOptionPane.showMessageDialog(null, "Select Apartment Id , The Client Id and Registration Date", "Add Sale Error", 2);

     }
    }//GEN-LAST:event_jButton_Add_SaleActionPerformed

    private void jButton_Remove_SaleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Remove_SaleActionPerformed
          try
          {
           //edit sale
       int id = Integer.valueOf(jTextField_Id.getText());
     
       
       if(new A_TAKEN().deleteSale(id))
       {
            JOptionPane.showMessageDialog(null, "The Sale Has Been Deleted ", "Delete Sale", 1);

       }
       else
       {
            JOptionPane.showMessageDialog(null, "The Sale Has Not Been Deleted ", "Delete Sale", 2);

       }
          }
          catch(Exception ex)
          {
              JOptionPane.showMessageDialog(null, "Select The Sale Id  ", "Delete Sale Error", 2);
 
          }
    }//GEN-LAST:event_jButton_Remove_SaleActionPerformed

    private void jTextField_PriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField_PriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField_PriceActionPerformed

    private void jTable_ApartmentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_ApartmentsMouseClicked

        int selectedRowIndex =jTable_Apartments.getSelectedRow();
        jTextField_Id.setText(jTable_Apartments.getValueAt(selectedRowIndex, 0).toString());
        jTextField_ApartmentId.setText(jTable_Apartments.getValueAt(selectedRowIndex, 1).toString());
        jTextField_Price.setText(jTable_Apartments.getValueAt(selectedRowIndex, 2).toString());
    }//GEN-LAST:event_jTable_ApartmentsMouseClicked

    private void jTable_ClientsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_ClientsMouseClicked

        int selectedRowIndex =jTable_Clients.getSelectedRow();
        jTextField_ClientId.setText(jTable_Clients.getValueAt(selectedRowIndex, 0).toString());
    }//GEN-LAST:event_jTable_ClientsMouseClicked

    private void jTable_SalesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable_SalesMouseClicked

        int selectedRowIndex =jTable_Sales.getSelectedRow();
        jTextField_Id.setText(jTable_Sales.getValueAt(selectedRowIndex, 0).toString());
        jTextField_ApartmentId.setText(jTable_Sales.getValueAt(selectedRowIndex, 1).toString());
        jTextField_ClientId.setText(jTable_Sales.getValueAt(selectedRowIndex, 2).toString());
        jTextField_Price.setText(jTable_Sales.getValueAt(selectedRowIndex, 3).toString());
        
        //display the data in jDatachooser
        java.util.Date saleDate;
        try {
            saleDate = new SimpleDateFormat("YYYY-MM-dd").parse(jTable_Sales.getValueAt(selectedRowIndex, 4).toString());
            jDateChooser_DateReg.setDate(saleDate);

        } catch (ParseException ex) {
            Logger.getLogger(APARTMENTS_ON_SALE.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jTable_SalesMouseClicked

    private void jButton_RefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_RefreshActionPerformed

        fillJtableSales();
    }//GEN-LAST:event_jButton_RefreshActionPerformed

    private void jButton_Refresh_ClientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Refresh_ClientActionPerformed

        fillJtableClients();
    }//GEN-LAST:event_jButton_Refresh_ClientActionPerformed

    private void jButton_Add_TenantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Add_TenantActionPerformed

        //open the apartment client form
        CLIENT clientform = new CLIENT();
        clientform.setVisible(true);
        clientform.pack();
        clientform.setLocationRelativeTo(null);
        clientform.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }//GEN-LAST:event_jButton_Add_TenantActionPerformed

    private void jButton_Refresh_ApartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Refresh_ApartmentActionPerformed

        fillJtableApartments();
    }//GEN-LAST:event_jButton_Refresh_ApartmentActionPerformed

    private void jButton_Add_ApartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_Add_ApartmentActionPerformed

          //open the apartment  form
        APARTMENT apartmentform = new APARTMENT();
        apartmentform.setVisible(true);
        apartmentform.pack();
        apartmentform.setLocationRelativeTo(null);
        apartmentform.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
    }//GEN-LAST:event_jButton_Add_ApartmentActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(APARTMENTS_ON_SALE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(APARTMENTS_ON_SALE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(APARTMENTS_ON_SALE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(APARTMENTS_ON_SALE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new APARTMENTS_ON_SALE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton_Add_Apartment;
    private javax.swing.JButton jButton_Add_Sale;
    private javax.swing.JButton jButton_Add_Tenant;
    private javax.swing.JButton jButton_Edit_Sale;
    private javax.swing.JButton jButton_Refresh;
    private javax.swing.JButton jButton_Refresh_Apartment;
    private javax.swing.JButton jButton_Refresh_Client;
    private javax.swing.JButton jButton_Remove_Sale;
    private com.toedter.calendar.JDateChooser jDateChooser_DateReg;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel_ClientId;
    private javax.swing.JLabel jLabel_Price;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel_Title;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable_Apartments;
    private javax.swing.JTable jTable_Clients;
    private javax.swing.JTable jTable_Sales;
    private javax.swing.JTextField jTextField_ApartmentId;
    private javax.swing.JTextField jTextField_ClientId;
    private javax.swing.JTextField jTextField_Id;
    private javax.swing.JTextField jTextField_Price;
    // End of variables declaration//GEN-END:variables
}
