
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
import admindashboard.EditAdminProfile;
import admindashboard.ServiceAdmin;
import config.usersession;
import userdashboard.loginForm;
import admindashboard.PetOwnerRecords2;
import admindashboard.PlotAdmin;



public class admindashboard extends javax.swing.JFrame {
    
  
  
    
    
    
    public admindashboard() {
        initComponents();
        setLocationRelativeTo(null);
        displayUser();
   

    // Add hover cursors
    
      addHoverEffect(ACCOUNT);
    addHoverEffect(USERACCOUNT1);
    addHoverEffect(PetOwner1);
    addHoverEffect(PlotAdmin);
    addHoverEffect(Service2);
   addHoverEffect(Pet1);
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

    void displayUser() {
      DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "fullname", "username", "email", "phonenumber", "Role", "Status"
        });

        try {
            Connection con = config.getConnection();
            String sql = "SELECT * FROM tbl_user";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String status = rs.getString("status");
                if (status == null || status.trim().isEmpty()) {
                    status = "INACTIVE";
                }

                model.addRow(new Object[]{
                    rs.getString("fullname"),
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("phonenumber"),
                    rs.getString("role"),
                    status
                });
            }

            userTable.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

   void addUser() {
     try {
            Connection con = config.getConnection();
            String sql = "INSERT INTO tbl_user (fullname, username, email, phonenumber, role, status) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            String fullname = JOptionPane.showInputDialog("Fullname:");
            String username = JOptionPane.showInputDialog("Username:");
            String email = JOptionPane.showInputDialog("Email:");
            String phone = JOptionPane.showInputDialog("Phone:");

            // ✅ FIX: you forgot these!
            ps.setString(1, fullname);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, "USER");
            ps.setString(6, "ACTIVE");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "User added!");
            displayUser();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
}
   
   
   void searchUser() {
   String keyword = searchbar.getText();

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Full Name", "Username", "Email", "Phone", "Role", "Status"
        });

        try {
            Connection con = config.getConnection();
            String sql = "SELECT * FROM tbl_user WHERE username LIKE ? OR fullname LIKE ?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("fullname"),
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("phonenumber"),
                    rs.getString("role"),
                    rs.getString("status")
                });
            }

            userTable.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
}
  
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        ACCOUNT = new javax.swing.JLabel();
        USERACCOUNT1 = new javax.swing.JLabel();
        PetOwner1 = new javax.swing.JLabel();
        PlotAdmin = new javax.swing.JLabel();
        Service2 = new javax.swing.JLabel();
        Pet1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ADD1 = new javax.swing.JButton();
        Update1 = new javax.swing.JButton();
        Delete1 = new javax.swing.JButton();
        searchbar = new javax.swing.JTextField();
        Search1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        userTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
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

        ACCOUNT.setBackground(new java.awt.Color(102, 51, 0));
        ACCOUNT.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ACCOUNT.setForeground(new java.awt.Color(255, 255, 255));
        ACCOUNT.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ACCOUNT.setText("ACCOUNT");
        ACCOUNT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ACCOUNTMouseClicked(evt);
            }
        });
        jPanel2.add(ACCOUNT, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 620, 270, 60));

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

        PetOwner1.setBackground(new java.awt.Color(102, 51, 0));
        PetOwner1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PetOwner1.setForeground(new java.awt.Color(255, 255, 255));
        PetOwner1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PetOwner1.setText("PET OWNER ");
        PetOwner1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetOwner1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PetOwner1MouseEntered(evt);
            }
        });
        jPanel2.add(PetOwner1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 270, 60));

        PlotAdmin.setBackground(new java.awt.Color(102, 51, 0));
        PlotAdmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PlotAdmin.setForeground(new java.awt.Color(255, 255, 255));
        PlotAdmin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PlotAdmin.setText("PLOT");
        PlotAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PlotAdminMouseClicked(evt);
            }
        });
        jPanel2.add(PlotAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 440, 270, 60));

        Service2.setBackground(new java.awt.Color(102, 51, 0));
        Service2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Service2.setForeground(new java.awt.Color(255, 255, 255));
        Service2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Service2.setText("SERVICE");
        Service2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Service2MouseClicked(evt);
            }
        });
        jPanel2.add(Service2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 380, 270, 60));

        Pet1.setBackground(new java.awt.Color(102, 51, 0));
        Pet1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Pet1.setForeground(new java.awt.Color(255, 255, 255));
        Pet1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Pet1.setText("PET");
        Pet1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Pet1MouseClicked(evt);
            }
        });
        jPanel2.add(Pet1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 320, 270, 60));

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

        ADD1.setBackground(new java.awt.Color(102, 51, 0));
        ADD1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD1.setForeground(new java.awt.Color(255, 255, 255));
        ADD1.setText(" ADD");
        ADD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD1ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, 120, 40));

        Update1.setBackground(new java.awt.Color(102, 51, 0));
        Update1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Update1.setForeground(new java.awt.Color(255, 255, 255));
        Update1.setText("UPDATE");
        Update1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Update1ActionPerformed(evt);
            }
        });
        jPanel1.add(Update1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 160, 120, 40));

        Delete1.setBackground(new java.awt.Color(102, 51, 0));
        Delete1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Delete1.setForeground(new java.awt.Color(255, 255, 255));
        Delete1.setText("DELETE");
        Delete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Delete1ActionPerformed(evt);
            }
        });
        jPanel1.add(Delete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 160, 120, 40));

        searchbar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchbarActionPerformed(evt);
            }
        });
        jPanel1.add(searchbar, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 160, 280, 40));

        Search1.setBackground(new java.awt.Color(102, 51, 0));
        Search1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Search1.setForeground(new java.awt.Color(255, 255, 255));
        Search1.setText("SEARCH");
        Search1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Search1ActionPerformed(evt);
            }
        });
        jPanel1.add(Search1, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 160, 120, 40));

        userTable.setBackground(new java.awt.Color(255, 204, 204));
        userTable.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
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
        userTable.setSelectionBackground(new java.awt.Color(102, 51, 0));
        jScrollPane1.setViewportView(userTable);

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

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
    addUser(); 
    
    }//GEN-LAST:event_ADD1ActionPerformed

    private void Delete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Delete1ActionPerformed
    int row = userTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select user first.");
            return;
        }

        String username = userTable.getValueAt(row, 1).toString();

        try {
            Connection con = config.getConnection();
            String sql = "DELETE FROM tbl_user WHERE username=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Deleted!");
            displayUser();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_Delete1ActionPerformed

    private void Update1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update1ActionPerformed
      int row = userTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select user first.");
            return;
        }

        String username = userTable.getValueAt(row, 1).toString();

        String fullname = JOptionPane.showInputDialog("New Fullname:");
        String email = JOptionPane.showInputDialog("New Email:");
        String phone = JOptionPane.showInputDialog("New Phone:");

        try {
            Connection con = config.getConnection();
            String sql = "UPDATE tbl_user SET fullname=?, email=?, phonenumber=? WHERE username=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, fullname);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, username);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Updated!");
            displayUser();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_Update1ActionPerformed

    private void searchbarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchbarActionPerformed
             searchUser();

    }//GEN-LAST:event_searchbarActionPerformed

    private void Search1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Search1ActionPerformed
        searchUser();
    }//GEN-LAST:event_Search1ActionPerformed

    private void ACCOUNTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ACCOUNTMouseClicked
         adminProfile profile = new adminProfile(); // ✅ correct frame
    profile.setVisible(true);
    profile.setLocationRelativeTo(null); // center
    this.dispose(); // close dashboard
    }//GEN-LAST:event_ACCOUNTMouseClicked

    private void USERACCOUNT1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_USERACCOUNT1MouseClicked
      admindashboard userAccount = new admindashboard(); // Assuming this is the user account page
    userAccount.setVisible(true); 
    userAccount.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_USERACCOUNT1MouseClicked

    private void PetOwner1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetOwner1MouseClicked
         PetOwnerRecords2 petOwnerPage = new PetOwnerRecords2();
    petOwnerPage.setVisible(true);
    petOwnerPage.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_PetOwner1MouseClicked

    private void PlotAdminMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PlotAdminMouseClicked
 try {
    PlotAdmin plot = new PlotAdmin();
    plot.setVisible(true);
    plot.setLocationRelativeTo(null);
} catch (Exception e) {
    e.printStackTrace(); // 🔥 shows real error in console
    JOptionPane.showMessageDialog(null, 
        "ERROR OPENING PLOT PAGE: " + e.toString());
}
    }//GEN-LAST:event_PlotAdminMouseClicked

    private void Service2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Service2MouseClicked
       ServiceAdmin servicePage = new ServiceAdmin();
    servicePage.setVisible(true);
    servicePage.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Service2MouseClicked

    private void Pet1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Pet1MouseClicked
      try {
        PetAdmin plotPage = new PetAdmin(); // Make sure you have a JFrame named Plot
        plotPage.setVisible(true);
        plotPage.setLocationRelativeTo(null);
        this.dispose(); // Close current dashboard
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error opening Plot page: " + e.getMessage());
    }
    }//GEN-LAST:event_Pet1MouseClicked

    private void PetOwner1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetOwner1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_PetOwner1MouseEntered

    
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
            java.util.logging.Logger.getLogger(admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(admindashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JLabel ACCOUNT;
    private javax.swing.JButton ADD1;
    private javax.swing.JButton Delete1;
    private javax.swing.JLabel Pet1;
    private javax.swing.JLabel PetOwner1;
    private javax.swing.JLabel PlotAdmin;
    private javax.swing.JButton Search1;
    private javax.swing.JLabel Service2;
    private javax.swing.JLabel USERACCOUNT1;
    private javax.swing.JButton Update1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField searchbar;
    private javax.swing.JTable userTable;
    // End of variables declaration//GEN-END:variables
}
