
package admindashboard;


import config.session;
import javax.swing.JOptionPane;  
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import admindashboard.adminProfile;
import admindashboard.EditAdminProfile;
import config.usersession;
import userdashboard.loginForm;
import admindashboard.UserAccount;
import admindashboard.Records;




public class adminProfile extends javax.swing.JFrame {

   
    public adminProfile() {
       initComponents();       // ✅ call this once
    setLocationRelativeTo(null);  // center the frame
    loadCurrentAdminInfo();       // load current admin info immediately

    
    
    // Edit profile click
    editprofile.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
          
        }
    });

    // Logout click
    logout.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            logoutAdmin();
        }
    });
    }
    
    
    
      private void loadCurrentAdminInfo() {
   if (session.id == 0) {
        JOptionPane.showMessageDialog(this,
                "No admin session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        Connection con = config.getConnection();
        String sql = "SELECT * FROM tbl_user WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, session.id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            // Display current admin data
            id3.setText(rs.getString("id"));
            fullname33.setText(rs.getString("fullname"));
            username33.setText(rs.getString("username"));
            email33.setText(rs.getString("email"));
            phonenumber33.setText(rs.getString("phonenumber"));
            password33.setText(rs.getString("password")); // show actual password
            Usernamehere11.setText(rs.getString("username")); // top username display
        } else {
            JOptionPane.showMessageDialog(this, "Admin not found.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
      
      
      

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        adminProfile1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        Usernamehere11 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Id12 = new javax.swing.JLabel();
        fullnameadmin = new javax.swing.JLabel();
        usernameadmin = new javax.swing.JLabel();
        passwordadmin = new javax.swing.JLabel();
        emailadmin = new javax.swing.JLabel();
        phonenumberadmin = new javax.swing.JLabel();
        id3 = new javax.swing.JLabel();
        fullname33 = new javax.swing.JLabel();
        phonenumber33 = new javax.swing.JLabel();
        username33 = new javax.swing.JLabel();
        password33 = new javax.swing.JLabel();
        email33 = new javax.swing.JLabel();
        BACK = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        editprofile = new javax.swing.JPanel();
        editprouser = new javax.swing.JLabel();
        editP = new javax.swing.JLabel();
        Records = new javax.swing.JPanel();
        REPORTS = new javax.swing.JLabel();
        Reports = new javax.swing.JLabel();
        logout = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        log1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(1128, 735));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1230, 790));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 51, 0));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        adminProfile1.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        adminProfile1.setForeground(new java.awt.Color(255, 255, 255));
        adminProfile1.setText("ADMIN PROFILE");
        jPanel1.add(adminProfile1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, 260, 50));

        jPanel4.setBackground(new java.awt.Color(153, 102, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Usernamehere11.setBackground(new java.awt.Color(153, 102, 0));
        Usernamehere11.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Usernamehere11.setForeground(new java.awt.Color(255, 255, 255));
        Usernamehere11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Usernamehere11.setText("User Name Here");
        jPanel4.add(Usernamehere11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 320, 30));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/pr.png"))); // NOI18N
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 270, 210));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 0, 320, 310));

        Id12.setBackground(new java.awt.Color(255, 255, 255));
        Id12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Id12.setForeground(new java.awt.Color(255, 255, 255));
        Id12.setText("ID :");
        jPanel1.add(Id12, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 80, 40, 40));

        fullnameadmin.setBackground(new java.awt.Color(255, 255, 255));
        fullnameadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        fullnameadmin.setForeground(new java.awt.Color(255, 255, 255));
        fullnameadmin.setText("Fullname :");
        jPanel1.add(fullnameadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, 90, 30));

        usernameadmin.setBackground(new java.awt.Color(255, 255, 255));
        usernameadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        usernameadmin.setForeground(new java.awt.Color(255, 255, 255));
        usernameadmin.setText("Username :");
        jPanel1.add(usernameadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, 100, 30));

        passwordadmin.setBackground(new java.awt.Color(255, 255, 255));
        passwordadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        passwordadmin.setForeground(new java.awt.Color(255, 255, 255));
        passwordadmin.setText("Password :");
        jPanel1.add(passwordadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 220, 100, 30));

        emailadmin.setBackground(new java.awt.Color(255, 255, 255));
        emailadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        emailadmin.setForeground(new java.awt.Color(255, 255, 255));
        emailadmin.setText("Email :");
        jPanel1.add(emailadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 250, 60, 40));

        phonenumberadmin.setBackground(new java.awt.Color(255, 255, 255));
        phonenumberadmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumberadmin.setForeground(new java.awt.Color(255, 255, 255));
        phonenumberadmin.setText("PhoneNumber :");
        jPanel1.add(phonenumberadmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 90, 140, 30));

        id3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(id3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 90, 90, 20));

        fullname33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        fullname33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(fullname33, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 130, 160, 30));

        phonenumber33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumber33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(phonenumber33, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 90, 130, 30));

        username33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        username33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(username33, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 170, 30));

        password33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        password33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(password33, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 220, 190, 30));

        email33.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        email33.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(email33, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 260, 200, 20));

        BACK.setBackground(new java.awt.Color(102, 51, 0));
        BACK.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        BACK.setForeground(new java.awt.Color(255, 255, 255));
        BACK.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BACK.setText("BACK");
        BACK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BACKMouseClicked(evt);
            }
        });
        jPanel1.add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 300, 60));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 1180, 310));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 300, 650));

        editprofile.setBackground(new java.awt.Color(153, 102, 0));
        editprofile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        editprouser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editprouser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/editpro .png"))); // NOI18N
        editprofile.add(editprouser, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 200, 140));

        editP.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        editP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editP.setText("EDIT PROFILE");
        editprofile.add(editP, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel2.add(editprofile, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 380, 260, 220));

        Records.setBackground(new java.awt.Color(153, 102, 0));
        Records.setForeground(new java.awt.Color(255, 255, 255));
        Records.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                RecordsMouseClicked(evt);
            }
        });
        Records.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        REPORTS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        REPORTS.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/rec3.png"))); // NOI18N
        Records.add(REPORTS, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 190, 120));

        Reports.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Reports.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Reports.setText("REPORTS");
        Records.add(Reports, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel2.add(Records, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 380, 250, 220));

        logout.setBackground(new java.awt.Color(153, 102, 0));
        logout.setForeground(new java.awt.Color(255, 255, 255));
        logout.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logout.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 190, 140));

        log1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        log1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        log1.setText("LOG OUT");
        logout.add(log1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel2.add(logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 380, 260, 220));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1220, 620));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
    UserAccount ua = new UserAccount(); // open UserAccount frame
    ua.setVisible(true);
    ua.setLocationRelativeTo(null); // center the frame
    this.dispose();         
    }//GEN-LAST:event_BACKMouseClicked

    private void RecordsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_RecordsMouseClicked
       Records recordsFrame = new Records();
    recordsFrame.setVisible(true);
    recordsFrame.setLocationRelativeTo(null); // Center the frame
    this.dispose();
    }//GEN-LAST:event_RecordsMouseClicked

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
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    
    private void logoutAdmin() {
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Logout",
            JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {

        // clear session
        session.username = null;
        session.fullname = null;
        session.email = null;
        session.phonenumber = null;
        session.password = null;
        session.id = 0;

        JOptionPane.showMessageDialog(this, "Logged out successfully!");

        // go back to login form
      loginForm lf = new loginForm();
lf.setVisible(true);
lf.setLocationRelativeTo(null);
this.dispose();
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JLabel Id12;
    private javax.swing.JLabel REPORTS;
    private javax.swing.JPanel Records;
    private javax.swing.JLabel Reports;
    private javax.swing.JLabel Usernamehere11;
    private javax.swing.JLabel adminProfile1;
    private javax.swing.JLabel editP;
    private javax.swing.JPanel editprofile;
    private javax.swing.JLabel editprouser;
    private javax.swing.JLabel email33;
    private javax.swing.JLabel emailadmin;
    private javax.swing.JLabel fullname33;
    private javax.swing.JLabel fullnameadmin;
    private javax.swing.JLabel id3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel log1;
    private javax.swing.JPanel logout;
    private javax.swing.JLabel password33;
    private javax.swing.JLabel passwordadmin;
    private javax.swing.JLabel phonenumber33;
    private javax.swing.JLabel phonenumberadmin;
    private javax.swing.JLabel username33;
    private javax.swing.JLabel usernameadmin;
    // End of variables declaration//GEN-END:variables
}
