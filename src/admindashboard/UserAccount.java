
package admindashboard;

import config.session;
import javax.swing.JOptionPane;  
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import admindashboard.adminProfile;
import admindashboard.PetOwnerRecords2;
import admindashboard.PetAdmin;
import admindashboard.EditAdminProfile;
import admindashboard.UserAccount;
import config.usersession;
import userdashboard.loginForm;
import admindashboard.useraccountADD;


public class UserAccount extends javax.swing.JFrame {

    public UserAccount() {
        initComponents();
          setLocationRelativeTo(null); 
      setupTable();
    displayUser();
       loadNextUserID();    
      addHoverEffect(USERACCOUNT1);
      addHoverEffect(PETOWNER1);
     addHoverEffect(PLOT);
    addHoverEffect(PET1);
            addHoverEffect(ACCOUNT1);
    }
    
    private void loadNextUserID() {
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    try {
        conn = config.getConnection();
        pst = conn.prepareStatement("SELECT MAX(id) FROM tbl_user"); // ✅ use correct column name
        rs = pst.executeQuery();

        if (rs.next() && rs.getInt(1) > 0) {
            int nextID = rs.getInt(1) + 1;
            System.out.println("Next User ID: " + nextID); // optional debug
        } else {
            System.out.println("Next User ID: 1");
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading next user ID.");
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
        try { if (pst != null) pst.close(); } catch (Exception e) {}
        try { if (conn != null) conn.close(); } catch (Exception e) {}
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
    
    
    
    
    private void setupTable() {

    DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{
        "ID",
        "Username",
        "Fullname",
        "Email",
        "Phone",
        "Role",
        "Status"
    });

    userTable1.setModel(model);
}
    
    
    private void searchUser() {

      String keyword = searchbar2.getText().trim();

    DefaultTableModel model = (DefaultTableModel) userTable1.getModel();
    model.setRowCount(0);

    if (keyword.isEmpty()) {
        displayUser();
        return;
    }

    try {
        Connection con = config.getConnection();

        // 👉 INSERT CODE HERE (replace old SQL)
    String sql;
PreparedStatement ps;

if (keyword.matches("\\d+")) {
    // If input is a number → search ID
    sql = "SELECT * FROM tbl_user WHERE id = ? OR username LIKE ? OR fullname LIKE ? OR email LIKE ?";
    ps = con.prepareStatement(sql);

    ps.setInt(1, Integer.parseInt(keyword));
    ps.setString(2, "%" + keyword + "%");
    ps.setString(3, "%" + keyword + "%");
    ps.setString(4, "%" + keyword + "%");

} else {
    // If text → normal search
    sql = "SELECT * FROM tbl_user WHERE username LIKE ? OR fullname LIKE ? OR email LIKE ?";
    ps = con.prepareStatement(sql);

    String searchKey = "%" + keyword + "%";
    ps.setString(1, searchKey);
    ps.setString(2, searchKey);
    ps.setString(3, searchKey);
}
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("fullname"),
                rs.getString("email"),
                rs.getString("phonenumber"),
                rs.getString("role"),
                rs.getString("status")
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Search Error: " + e.getMessage());
    }
}
    
    
    private void displayUser() {

    DefaultTableModel model = (DefaultTableModel) userTable1.getModel();
    model.setRowCount(0);

    try {
        Connection con = config.getConnection();
        String sql = "SELECT * FROM tbl_user";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("fullname"),
                rs.getString("email"),
                rs.getString("phonenumber"),
                rs.getString("role"),
                rs.getString("status")
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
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
        USERACCOUNT1 = new javax.swing.JLabel();
        PETOWNER1 = new javax.swing.JLabel();
        PET1 = new javax.swing.JLabel();
        ACCOUNT1 = new javax.swing.JLabel();
        PLOT = new javax.swing.JLabel();
        SERVICE3 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ADD2 = new javax.swing.JButton();
        Update2 = new javax.swing.JButton();
        Delete2 = new javax.swing.JButton();
        searchbar2 = new javax.swing.JTextField();
        Search2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        userTable1 = new javax.swing.JTable();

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

        USERACCOUNT1.setBackground(new java.awt.Color(102, 51, 0));
        USERACCOUNT1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        USERACCOUNT1.setForeground(new java.awt.Color(255, 255, 255));
        USERACCOUNT1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        USERACCOUNT1.setText("USER ACCOUNT");
        USERACCOUNT1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                USERACCOUNT1MouseClicked(evt);
            }
        });
        jPanel2.add(USERACCOUNT1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 180, 270, 60));

        PETOWNER1.setBackground(new java.awt.Color(102, 51, 0));
        PETOWNER1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PETOWNER1.setForeground(new java.awt.Color(255, 255, 255));
        PETOWNER1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PETOWNER1.setText("PET OWNER");
        PETOWNER1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PETOWNER1MouseClicked(evt);
            }
        });
        jPanel2.add(PETOWNER1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 270, 60));

        PET1.setBackground(new java.awt.Color(102, 51, 0));
        PET1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PET1.setForeground(new java.awt.Color(255, 255, 255));
        PET1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET1.setText("PET");
        PET1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PET1MouseClicked(evt);
            }
        });
        jPanel2.add(PET1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 270, 60));

        ACCOUNT1.setBackground(new java.awt.Color(102, 51, 0));
        ACCOUNT1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ACCOUNT1.setForeground(new java.awt.Color(255, 255, 255));
        ACCOUNT1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ACCOUNT1.setText("ACCOUNT");
        ACCOUNT1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ACCOUNT1MouseClicked(evt);
            }
        });
        jPanel2.add(ACCOUNT1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 630, 270, 60));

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
        jPanel2.add(PLOT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 480, 270, 60));

        SERVICE3.setBackground(new java.awt.Color(102, 51, 0));
        SERVICE3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SERVICE3.setForeground(new java.awt.Color(255, 255, 255));
        SERVICE3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        SERVICE3.setText("SERVICE");
        SERVICE3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SERVICE3MouseClicked(evt);
            }
        });
        jPanel2.add(SERVICE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 270, 60));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 710));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ADMIN DASHBOARD");
        jLabel1.setToolTipText("");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 430, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 150));

        ADD2.setBackground(new java.awt.Color(102, 51, 0));
        ADD2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD2.setForeground(new java.awt.Color(255, 255, 255));
        ADD2.setText(" ADD");
        ADD2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD2ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, 120, 40));

        Update2.setBackground(new java.awt.Color(102, 51, 0));
        Update2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Update2.setForeground(new java.awt.Color(255, 255, 255));
        Update2.setText("UPDATE");
        Update2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Update2ActionPerformed(evt);
            }
        });
        jPanel1.add(Update2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 160, 120, 40));

        Delete2.setBackground(new java.awt.Color(102, 51, 0));
        Delete2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Delete2.setForeground(new java.awt.Color(255, 255, 255));
        Delete2.setText("DELETE");
        Delete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Delete2ActionPerformed(evt);
            }
        });
        jPanel1.add(Delete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 160, 120, 40));

        searchbar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbar2ActionPerformed(evt);
            }
        });
        jPanel1.add(searchbar2, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 160, 280, 40));

        Search2.setBackground(new java.awt.Color(102, 51, 0));
        Search2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Search2.setForeground(new java.awt.Color(255, 255, 255));
        Search2.setText("SEARCH");
        Search2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Search2ActionPerformed(evt);
            }
        });
        jPanel1.add(Search2, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 160, 120, 40));

        userTable1.setBackground(new java.awt.Color(255, 204, 204));
        userTable1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        userTable1.setForeground(new java.awt.Color(102, 51, 0));
        userTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        userTable1.setGridColor(new java.awt.Color(102, 51, 0));
        userTable1.setSelectionBackground(new java.awt.Color(102, 51, 0));
        jScrollPane1.setViewportView(userTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 210, 800, 490));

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

    private void ADD2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD2ActionPerformed
      useraccountADD addUserForm = new useraccountADD();
    addUserForm.setVisible(true);
    addUserForm.setLocationRelativeTo(null); // center the form
    this.dispose(); // optional: close the current UserAccount frame

    }//GEN-LAST:event_ADD2ActionPerformed

    private void Update2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update2ActionPerformed
       int row = userTable1.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Select a user from table to update.");
        return;
    }

    String username = userTable1.getValueAt(row, 1).toString();

    // Get current values from table (optional but better UX)
    String currentFullname = userTable1.getValueAt(row, 2).toString();
    String currentEmail = userTable1.getValueAt(row, 3).toString();
    String currentPhone = userTable1.getValueAt(row, 4).toString();

    String fullname = JOptionPane.showInputDialog(this, "New Fullname:", currentFullname);
    if (fullname == null || fullname.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Fullname cannot be empty.");
        return;
    }

    String email = JOptionPane.showInputDialog(this, "New Email:", currentEmail);
    if (email == null || email.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Email cannot be empty.");
        return;
    }

    String phone = JOptionPane.showInputDialog(this, "New Phone:", currentPhone);
    if (phone == null || phone.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Phone cannot be empty.");
        return;
    }

    try {
        Connection con = config.getConnection();
        String sql = "UPDATE tbl_user SET fullname=?, email=?, phonenumber=? WHERE username=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, fullname);
        ps.setString(2, email);
        ps.setString(3, phone);
        ps.setString(4, username);

        ps.executeUpdate();

        ps.close();
        con.close();

        JOptionPane.showMessageDialog(this, "User updated successfully!");
        displayUser(); // refresh table

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_Update2ActionPerformed

    private void Delete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete2ActionPerformed
      int row = userTable1.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Select a user from table to delete.");
        return;
    }

    String username = userTable1.getValueAt(row, 1).toString();

    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete user: " + username + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            Connection con = config.getConnection();
            String sql = "DELETE FROM tbl_user WHERE username=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.executeUpdate();

            ps.close();
            con.close();

            JOptionPane.showMessageDialog(this, "User deleted successfully!");
            displayUser(); // refresh table

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_Delete2ActionPerformed

    private void searchbar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbar2ActionPerformed
        searchUser();
    }//GEN-LAST:event_searchbar2ActionPerformed

    private void Search2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Search2ActionPerformed
        searchUser();
    }//GEN-LAST:event_Search2ActionPerformed

    private void PET1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PET1MouseClicked
       try {
        PetAdmin petPage = new PetAdmin(); // Replace with your actual JFrame for pets
        petPage.setVisible(true);
        petPage.setLocationRelativeTo(null); // Center the new frame
        this.dispose(); // Close the current UserAccount frame
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error opening Pet page: " + e.getMessage());
    }
    }//GEN-LAST:event_PET1MouseClicked

    private void PETOWNER1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PETOWNER1MouseClicked
     PetOwnerRecords2 petOwnerPage = new PetOwnerRecords2();
    petOwnerPage.setVisible(true);
    petOwnerPage.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_PETOWNER1MouseClicked

    private void USERACCOUNT1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_USERACCOUNT1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_USERACCOUNT1MouseClicked

    private void ACCOUNT1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ACCOUNT1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ACCOUNT1MouseClicked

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

    private void SERVICE3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SERVICE3MouseClicked
      ServiceAdmin servicePage = new ServiceAdmin();
    servicePage.setVisible(true);
    servicePage.setLocationRelativeTo(null);
    this.dispose(); // closes current frame
    }//GEN-LAST:event_SERVICE3MouseClicked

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
            java.util.logging.Logger.getLogger(UserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserAccount.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JLabel ACCOUNT1;
    private javax.swing.JButton ADD2;
    private javax.swing.JButton Delete2;
    private javax.swing.JLabel PET1;
    private javax.swing.JLabel PETOWNER1;
    private javax.swing.JLabel PLOT;
    private javax.swing.JLabel SERVICE3;
    private javax.swing.JButton Search2;
    private javax.swing.JLabel USERACCOUNT1;
    private javax.swing.JButton Update2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField searchbar2;
    private javax.swing.JTable userTable1;
    // End of variables declaration//GEN-END:variables
}
