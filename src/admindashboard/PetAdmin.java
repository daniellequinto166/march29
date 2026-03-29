
package admindashboard;


import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.table.DefaultTableModel;

import admindashboard.adminProfile;

import admindashboard.UserAccount;
import admindashboard.ServiceAdmin;
import config.usersession;
import userdashboard.loginForm;
import admindashboard.PetOwnerRecords2;
import admindashboard.PetADD;

public class PetAdmin extends javax.swing.JFrame {
    
    

    public PetAdmin() {
        initComponents();
          loadPetRecords();
            setLocationRelativeTo(null);
   
         setLocationRelativeTo(null);
   

    // Add hover cursors
    
      addHoverEffect(UserAccount1);
    addHoverEffect(PetOwnerRecords4);
  
    addHoverEffect(Pet);
    addHoverEffect(PLOT);

          addHoverEffect(Account);
          addHoverEffect(ServiceAdmin5);
    }
    
    
    private void searchPet() {
    String keyword = SEARCHBAR.getText().trim();

    DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{
        "Pet ID"," Name","Species","Breed","Date of Death","Owner ID"
    });

    if (keyword.isEmpty()) {
        loadPetRecords(); // show all if empty
        return;
    }

    try (Connection con = config.getConnection()) {

        String sql;
        PreparedStatement pst;

        if (keyword.matches("\\d+")) {
            // If number → include ID search
            sql = "SELECT * FROM Pet WHERE pet_id = ? OR pet_owner_id = ? OR name LIKE ? OR species LIKE ? OR breed LIKE ?";
            pst = con.prepareStatement(sql);

            pst.setInt(1, Integer.parseInt(keyword));
            pst.setInt(2, Integer.parseInt(keyword));
            pst.setString(3, "%" + keyword + "%");
            pst.setString(4, "%" + keyword + "%");
            pst.setString(5, "%" + keyword + "%");

        } else {
            // If text → search text fields
            sql = "SELECT * FROM Pet WHERE name LIKE ? OR species LIKE ? OR breed LIKE ?";
            pst = con.prepareStatement(sql);

            String searchKey = "%" + keyword + "%";
            pst.setString(1, searchKey);
            pst.setString(2, searchKey);
            pst.setString(3, searchKey);
        }

        ResultSet rs = pst.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;

            model.addRow(new Object[]{
                rs.getInt("pet_id"),
                rs.getString("name"),
                rs.getString("species"),
                rs.getString("breed"),
                rs.getString("date_of_death"),
                rs.getInt("pet_owner_id")
            });
        }

        userTable.setModel(model);

        if (!found) {
            JOptionPane.showMessageDialog(this, "No pet found.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Search Error: " + e.getMessage());
    }
}
    
    private void addHoverEffect(javax.swing.JLabel label) {

    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            label.setBackground(new java.awt.Color(153, 76, 0)); // lighter brown
            label.setOpaque(true);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            label.setBackground(new java.awt.Color(102, 51, 0)); // original brown
            label.setOpaque(true);
        }
    });
}
    
    private void openPetUpdateFrame() {
    int row = userTable.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Please select a pet to update.");
        return;
    }

    int petId = Integer.parseInt(userTable.getValueAt(row, 0).toString());

    try {
        PetUPDATE updatePage = new PetUPDATE();
        updatePage.loadPetData(petId); // Load selected pet's data
        updatePage.setVisible(true);
        updatePage.setLocationRelativeTo(null);
        this.dispose(); // Optional: close the current PetAdmin frame
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error opening Update Pet page: " + e.getMessage());
    }
}
    
    public void loadPetRecords() {

      DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{
        "Pet ID"," Name","Species","Breed","Date of Death","Owner ID"
    });

    try (Connection con = config.getConnection()) {
        String sql = "SELECT * FROM Pet";
        PreparedStatement pst = con.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("pet_id"),
                rs.getString("name"),
                rs.getString("species"),
                rs.getString("breed"),
                rs.getString("date_of_death"),
                rs.getInt("pet_owner_id")
            });
        }
        userTable.setModel(model);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading pets: " + e.getMessage());
    }
}
    
    
    
    

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        PLOT = new javax.swing.JLabel();
        Account = new javax.swing.JLabel();
        Pet = new javax.swing.JLabel();
        UserAccount1 = new javax.swing.JLabel();
        PetOwnerRecords4 = new javax.swing.JLabel();
        ServiceAdmin5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        userTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        SEARCH = new javax.swing.JButton();
        refreshTable1 = new javax.swing.JButton();
        ADD2 = new javax.swing.JButton();
        UPDATE2 = new javax.swing.JButton();
        SEARCHBAR = new javax.swing.JTextField();
        DELETE3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 125, 260, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("                                       HOME");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 110, 370, 50));

        PLOT.setBackground(new java.awt.Color(102, 51, 0));
        PLOT.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PLOT.setForeground(new java.awt.Color(255, 255, 255));
        PLOT.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PLOT.setText("PLOT");
        PLOT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PLOTMouseClicked(evt);
            }
        });
        jPanel2.add(PLOT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 270, 70));

        Account.setBackground(new java.awt.Color(102, 51, 0));
        Account.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Account.setForeground(new java.awt.Color(255, 255, 255));
        Account.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Account.setText("ACCOUNT");
        Account.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                AccountMouseClicked(evt);
            }
        });
        jPanel2.add(Account, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 740, 270, 60));

        Pet.setBackground(new java.awt.Color(102, 51, 0));
        Pet.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Pet.setForeground(new java.awt.Color(255, 255, 255));
        Pet.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Pet.setText("PET  ");
        Pet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetMouseClicked(evt);
            }
        });
        jPanel2.add(Pet, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 270, 70));

        UserAccount1.setBackground(new java.awt.Color(102, 51, 0));
        UserAccount1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UserAccount1.setForeground(new java.awt.Color(255, 255, 255));
        UserAccount1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        UserAccount1.setText("USERS ACCOUNT");
        UserAccount1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserAccount1MouseClicked(evt);
            }
        });
        jPanel2.add(UserAccount1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 270, 70));

        PetOwnerRecords4.setBackground(new java.awt.Color(102, 51, 0));
        PetOwnerRecords4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PetOwnerRecords4.setForeground(new java.awt.Color(255, 255, 255));
        PetOwnerRecords4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PetOwnerRecords4.setText("PET OWNER ");
        PetOwnerRecords4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetOwnerRecords4MouseClicked(evt);
            }
        });
        jPanel2.add(PetOwnerRecords4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 270, 70));

        ServiceAdmin5.setBackground(new java.awt.Color(102, 51, 0));
        ServiceAdmin5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ServiceAdmin5.setForeground(new java.awt.Color(255, 255, 255));
        ServiceAdmin5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ServiceAdmin5.setText("SERVICE");
        ServiceAdmin5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ServiceAdmin5MouseClicked(evt);
            }
        });
        jPanel2.add(ServiceAdmin5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 270, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 830));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ADMIN DASHBOARD");
        jLabel1.setToolTipText("");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 40, 430, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1240, 150));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(102, 51, 0));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userTable.setBackground(new java.awt.Color(255, 204, 204));
        userTable.setForeground(new java.awt.Color(102, 51, 0));
        userTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        userTable.setGridColor(new java.awt.Color(102, 51, 0));
        userTable.setSelectionForeground(new java.awt.Color(255, 204, 153));
        jScrollPane1.setViewportView(userTable);

        jPanel5.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 950, 540));

        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 0));
        jLabel5.setText("PET RECORDS");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, 240, 70));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 60));

        SEARCH.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH.setText("SEARCH");
        SEARCH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SEARCHMouseClicked(evt);
            }
        });
        SEARCH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHActionPerformed(evt);
            }
        });
        jPanel5.add(SEARCH, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 80, 120, 40));

        refreshTable1.setBackground(new java.awt.Color(102, 51, 0));
        refreshTable1.setForeground(new java.awt.Color(255, 255, 255));
        refreshTable1.setText("           REFRESH");
        refreshTable1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshTable1ActionPerformed(evt);
            }
        });
        jPanel5.add(refreshTable1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 120, 40));

        ADD2.setBackground(new java.awt.Color(102, 51, 0));
        ADD2.setForeground(new java.awt.Color(255, 255, 255));
        ADD2.setText(" ADD");
        ADD2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ADD2MouseClicked(evt);
            }
        });
        ADD2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD2ActionPerformed(evt);
            }
        });
        jPanel5.add(ADD2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 80, 120, 40));

        UPDATE2.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE2.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE2.setText(" UPDATE");
        UPDATE2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UPDATE2MouseClicked(evt);
            }
        });
        UPDATE2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE2ActionPerformed(evt);
            }
        });
        jPanel5.add(UPDATE2, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 80, 120, 40));

        SEARCHBAR.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SEARCHBARMouseClicked(evt);
            }
        });
        SEARCHBAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBARActionPerformed(evt);
            }
        });
        jPanel5.add(SEARCHBAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 80, 280, 40));

        DELETE3.setBackground(new java.awt.Color(102, 51, 0));
        DELETE3.setForeground(new java.awt.Color(255, 255, 255));
        DELETE3.setText("              DELETE");
        DELETE3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DELETE3MouseClicked(evt);
            }
        });
        DELETE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE3ActionPerformed(evt);
            }
        });
        jPanel5.add(DELETE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 80, 120, 40));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, 970, 680));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PLOTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PLOTMouseClicked
    try {
        PlotAdmin plotPage = new PlotAdmin(); // Make sure you have a JFrame named Plot
        plotPage.setVisible(true);
        plotPage.setLocationRelativeTo(null);
        this.dispose(); // Close current dashboard
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error opening Plot page: " + e.getMessage());
    }
     
    }//GEN-LAST:event_PLOTMouseClicked

    private void AccountMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_AccountMouseClicked
        System.out.println("Current user: " + session.username);

        if (session.username == null || session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        adminProfile profile = new adminProfile();
        profile.setVisible(true);
        profile.setLocationRelativeTo(null);

        this.dispose();
    }//GEN-LAST:event_AccountMouseClicked

    private void PetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetMouseClicked
         PetAdmin petAdmin = new PetAdmin();
    petAdmin.setVisible(true);
    petAdmin.setLocationRelativeTo(null);
    this.dispose(); // Close current frame
    }//GEN-LAST:event_PetMouseClicked

    private void UserAccount1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserAccount1MouseClicked
        new UserAccount().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_UserAccount1MouseClicked

    private void SEARCHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCHMouseClicked
        searchPet();
    }//GEN-LAST:event_SEARCHMouseClicked

    private void SEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHActionPerformed
     searchPet();
    }//GEN-LAST:event_SEARCHActionPerformed

    private void refreshTable1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshTable1ActionPerformed
         loadPetRecords();
    }//GEN-LAST:event_refreshTable1ActionPerformed

    private void ADD2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ADD2MouseClicked
       try {
        // Open the PetADD JFrame
        PetADD petAddPage = new PetADD();
        petAddPage.setVisible(true);
        petAddPage.setLocationRelativeTo(null); // center the JFrame
        this.dispose(); // optionally close the current PetAdmin frame
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error opening Add Pet page: " + e.getMessage());
    }
    }//GEN-LAST:event_ADD2MouseClicked

    private void ADD2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD2ActionPerformed
      ADD2MouseClicked(null); // trigger the mouse click handler
    }//GEN-LAST:event_ADD2ActionPerformed

    private void UPDATE2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UPDATE2MouseClicked
     openPetUpdateFrame();
    }//GEN-LAST:event_UPDATE2MouseClicked

    private void UPDATE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE2ActionPerformed
       openPetUpdateFrame();

    }//GEN-LAST:event_UPDATE2ActionPerformed

    private void SEARCHBARMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCHBARMouseClicked
        searchPet();
    }//GEN-LAST:event_SEARCHBARMouseClicked

    private void PetOwnerRecords4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetOwnerRecords4MouseClicked
     PetOwnerRecords2 ownerRecords = new PetOwnerRecords2(); // Make sure this JFrame exists
    ownerRecords.setVisible(true);
    ownerRecords.setLocationRelativeTo(null);
    this.dispose(); // Close current frame
    }//GEN-LAST:event_PetOwnerRecords4MouseClicked

    private void SEARCHBARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBARActionPerformed
        searchPet();
    }//GEN-LAST:event_SEARCHBARActionPerformed

    private void DELETE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE3ActionPerformed
     int row = userTable.getSelectedRow();
    if(row == -1){
        JOptionPane.showMessageDialog(this,"Select a pet to delete.");
        return;
    }

    String petId = userTable.getValueAt(row,0).toString();
    int confirm = JOptionPane.showConfirmDialog(this,"Delete this pet?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
    if(confirm == JOptionPane.YES_OPTION){
        try (Connection con = config.getConnection()) {
            String sql = "DELETE FROM Pet WHERE pet_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1,Integer.parseInt(petId));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this,"Pet Deleted");
            loadPetRecords();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Delete Error: "+e.getMessage());
        }
    }
    }//GEN-LAST:event_DELETE3ActionPerformed

    private void DELETE3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DELETE3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETE3MouseClicked

    private void ServiceAdmin5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ServiceAdmin5MouseClicked
        ServiceAdmin servicePage = new ServiceAdmin();
    servicePage.setVisible(true);
    servicePage.setLocationRelativeTo(null);
    this.dispose(); // closes current frame
    }//GEN-LAST:event_ServiceAdmin5MouseClicked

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
            java.util.logging.Logger.getLogger(PetAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PetAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PetAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PetAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PetAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD2;
    private javax.swing.JLabel Account;
    private javax.swing.JButton DELETE3;
    private javax.swing.JLabel PLOT;
    private javax.swing.JLabel Pet;
    private javax.swing.JLabel PetOwnerRecords4;
    private javax.swing.JButton SEARCH;
    private javax.swing.JTextField SEARCHBAR;
    private javax.swing.JLabel ServiceAdmin5;
    private javax.swing.JButton UPDATE2;
    private javax.swing.JLabel UserAccount1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton refreshTable1;
    private javax.swing.JTable userTable;
    // End of variables declaration//GEN-END:variables
}
