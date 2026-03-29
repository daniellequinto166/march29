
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
import admindashboard.PetAdmin;
import admindashboard.petownerADD;
import admindashboard.petownerUPDATE;
        
        
public class PetOwnerRecords2 extends javax.swing.JFrame {

    public PetOwnerRecords2() {
        initComponents();
        loadPetOwnerRecords();   // only this
    this.setLocationRelativeTo(null);
     setLocationRelativeTo(null);
  
     addHoverEffect(UserAccount1);
      addHoverEffect(PetOwner);
     addHoverEffect(PLOT);
    addHoverEffect(Pet);
            addHoverEffect(Account);
       addHoverEffect(ServiceAdmin5);
    }
    
    private void loadPetOwnerRecords() {
        try {
        Connection conn = config.getConnection();

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database connection failed.");
            return;
        }

        String sql = "SELECT * FROM PetOwner";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = new DefaultTableModel(
            new String[]{"Owner ID", "Last Name", "First Name", "Email", "Address", "Phone"}, 0
        );

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("pet_owner_id"),
                rs.getString("lastname"),
                rs.getString("firstname"),
                rs.getString("p_email"),
                rs.getString("address"),
                rs.getString("phone_number")
            });
        }

        userTable.setModel(model);

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error loading records: " + e.getMessage());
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
   
   private void searchPetOwner() {

    String keyword = SEARCHBAR1.getText().trim();

    DefaultTableModel model = new DefaultTableModel(
        new String[]{"Owner ID", "Last Name", "First Name", "Email", "Address", "Phone"}, 0
    );

    // If empty → show all
    if (keyword.isEmpty()) {
        loadPetOwnerRecords();
        return;
    }

    try {
        Connection conn = config.getConnection();

        String sql;
        PreparedStatement pst;

        if (keyword.matches("\\d+")) {
            // If number → search ID + others
            sql = "SELECT * FROM PetOwner WHERE pet_owner_id = ? OR lastname LIKE ? OR firstname LIKE ? OR p_email LIKE ? OR address LIKE ? OR phone_number LIKE ?";
            pst = conn.prepareStatement(sql);

            pst.setInt(1, Integer.parseInt(keyword));
            pst.setString(2, "%" + keyword + "%");
            pst.setString(3, "%" + keyword + "%");
            pst.setString(4, "%" + keyword + "%");
            pst.setString(5, "%" + keyword + "%");
            pst.setString(6, "%" + keyword + "%");

        } else {
            // If text → search all fields
            sql = "SELECT * FROM PetOwner WHERE lastname LIKE ? OR firstname LIKE ? OR p_email LIKE ? OR address LIKE ? OR phone_number LIKE ?";
            pst = conn.prepareStatement(sql);

            String searchKey = "%" + keyword + "%";

            pst.setString(1, searchKey);
            pst.setString(2, searchKey);
            pst.setString(3, searchKey);
            pst.setString(4, searchKey);
            pst.setString(5, searchKey);
        }

        ResultSet rs = pst.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;

            model.addRow(new Object[]{
                rs.getInt("pet_owner_id"),
                rs.getString("lastname"),
                rs.getString("firstname"),
                rs.getString("p_email"),
                rs.getString("address"),
                rs.getString("phone_number")
            });
        }

        userTable.setModel(model);

        if (!found) {
            JOptionPane.showMessageDialog(this, "No record found.");
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Search Error: " + e.getMessage());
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
        PetOwner = new javax.swing.JLabel();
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
        ADD1 = new javax.swing.JButton();
        UPDATE1 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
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
        jPanel2.add(PLOT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 270, 70));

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

        PetOwner.setBackground(new java.awt.Color(102, 51, 0));
        PetOwner.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PetOwner.setForeground(new java.awt.Color(255, 255, 255));
        PetOwner.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PetOwner.setText("PET OWNER ");
        PetOwner.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetOwnerMouseClicked(evt);
            }
        });
        jPanel2.add(PetOwner, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 270, 70));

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

        jPanel5.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 130, 970, 550));

        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 0));
        jLabel5.setText("PET OWNER RECORDS");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 370, 70));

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

        ADD1.setBackground(new java.awt.Color(102, 51, 0));
        ADD1.setForeground(new java.awt.Color(255, 255, 255));
        ADD1.setText(" ADD");
        ADD1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ADD1MouseClicked(evt);
            }
        });
        ADD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD1ActionPerformed(evt);
            }
        });
        jPanel5.add(ADD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 80, 120, 40));

        UPDATE1.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE1.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE1.setText(" UPDATE");
        UPDATE1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UPDATE1MouseClicked(evt);
            }
        });
        UPDATE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE1ActionPerformed(evt);
            }
        });
        jPanel5.add(UPDATE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 80, 120, 40));

        SEARCHBAR1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SEARCHBAR1MouseClicked(evt);
            }
        });
        SEARCHBAR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBAR1ActionPerformed(evt);
            }
        });
        jPanel5.add(SEARCHBAR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 80, 280, 40));

        DELETE3.setBackground(new java.awt.Color(102, 51, 0));
        DELETE3.setForeground(new java.awt.Color(255, 255, 255));
        DELETE3.setText("      DELETE");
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

    private void PetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetMouseClicked
      PetAdmin petAdmin = new PetAdmin();  // Make sure PetAdmin JFrame exists
    petAdmin.setVisible(true);
    petAdmin.setLocationRelativeTo(null);
    this.dispose();  // Close the current page
    }//GEN-LAST:event_PetMouseClicked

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

    private void SEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHActionPerformed
         searchPetOwner();


    }//GEN-LAST:event_SEARCHActionPerformed

    private void UserAccount1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserAccount1MouseClicked
        new UserAccount().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_UserAccount1MouseClicked

    private void refreshTable1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshTable1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_refreshTable1ActionPerformed

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ADD1ActionPerformed

    private void UPDATE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE1ActionPerformed
     int row = userTable.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a Pet Owner from the table to update.",
            "No Selection",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Get values from the selected row
    int petOwnerId = Integer.parseInt(userTable.getValueAt(row, 0).toString());
    String lastname = userTable.getValueAt(row, 1).toString();
    String firstname = userTable.getValueAt(row, 2).toString();
    String email = userTable.getValueAt(row, 3).toString();
    String address = userTable.getValueAt(row, 4).toString();
    String phone = userTable.getValueAt(row, 5).toString();

    // Open petownerUPDATE and pass the values
    petownerUPDATE updateForm = new petownerUPDATE();

    updateForm.setPetOwnerData(petOwnerId, lastname, firstname, email, address, phone);
    updateForm.setVisible(true);
    updateForm.setLocationRelativeTo(null);

    this.dispose(); // Close current frame
    }//GEN-LAST:event_UPDATE1ActionPerformed

    private void ADD1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ADD1MouseClicked
          petownerADD addForm = new petownerADD();  // open petownerADD form
    addForm.setVisible(true);
    addForm.setLocationRelativeTo(null); // center the form
    this.dispose(); // optional: close current frame
    }//GEN-LAST:event_ADD1MouseClicked

    private void UPDATE1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UPDATE1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_UPDATE1MouseClicked

    private void SEARCHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCHMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHMouseClicked

    private void DELETE3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DELETE3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETE3MouseClicked

    private void DELETE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE3ActionPerformed
        int row = userTable.getSelectedRow();  // Get selected row
    if (row == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a Pet Owner to delete.",
            "No Selection",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Get pet_owner_id of the selected row
    int petOwnerId = Integer.parseInt(userTable.getValueAt(row, 0).toString());

    // Confirm deletion
    int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to delete this Pet Owner?",
        "Confirm Deletion",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;  // User canceled
    }

    // Delete from database
    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "DELETE FROM PetOwner WHERE pet_owner_id = ?")) {

        pst.setInt(1, petOwnerId);
        int deletedRows = pst.executeUpdate();

        if (deletedRows > 0) {
            JOptionPane.showMessageDialog(this, "Pet Owner deleted successfully!");
            loadPetOwnerRecords(); // Refresh table
        } else {
            JOptionPane.showMessageDialog(this, "Failed to delete Pet Owner.");
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error deleting Pet Owner: " + e.getMessage());
    }
    }//GEN-LAST:event_DELETE3ActionPerformed

    private void SEARCHBAR1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCHBAR1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHBAR1MouseClicked

    private void PetOwnerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetOwnerMouseClicked
       PetOwnerRecords2 petOwnerPage = new PetOwnerRecords2();
    petOwnerPage.setVisible(true);
    petOwnerPage.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_PetOwnerMouseClicked

    private void ServiceAdmin5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ServiceAdmin5MouseClicked
      ServiceAdmin servicePage = new ServiceAdmin();
    servicePage.setVisible(true);
    servicePage.setLocationRelativeTo(null);
    this.dispose(); // closes current frame
    }//GEN-LAST:event_ServiceAdmin5MouseClicked

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
             searchPetOwner();


    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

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
            java.util.logging.Logger.getLogger(PetOwnerRecords2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PetOwnerRecords2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PetOwnerRecords2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PetOwnerRecords2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                usersession sess = usersession.getInstance();
                 if (sess.isInstanceEmpty()) {
                JOptionPane.showMessageDialog(null, "Unauthorized. Please log in.");
                 new loginForm().setVisible(true);

            } else {
                // Only create frames if the user is actually logged in
         
                new loginForm().setVisible(true);
               loginForm log = new loginForm();
               log.setVisible(true);
            }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD1;
    private javax.swing.JLabel Account;
    private javax.swing.JButton DELETE3;
    private javax.swing.JLabel PLOT;
    private javax.swing.JLabel Pet;
    private javax.swing.JLabel PetOwner;
    private javax.swing.JButton SEARCH;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JLabel ServiceAdmin5;
    private javax.swing.JButton UPDATE1;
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
