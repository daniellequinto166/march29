
package userdashboard;

import config.session;
import javax.swing.JOptionPane;


import java.sql.PreparedStatement;
import java.sql.ResultSet;
import config.usersession;
import userdashboard.loginForm;
import userdashboard.EditUserProfile;
import userdashboard.MyRecords;

import java.io.File;
import javax.swing.JFileChooser;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.sql.Connection;
import config.config;

public class UserProfile extends javax.swing.JFrame {
       
    public UserProfile() {
        initComponents();
        setLocationRelativeTo(null); // Center the frame
        loadCurrentUserInfo();
        
        
        
          // Make Edit Profile clickable
    editprofileuser1.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
        
        }
    });

    // Make Logout clickable
    logout1.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
      
        }
    });
    }
    
    
    
    
    private void logoutUser() {
     int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to log out?",
            "Logout",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        // ✅ CLEAR SESSION (STATIC)
        session.username = null;
        session.fullname = null;
        session.email = null;
        session.phonenumber = null;
        session.password = null;
        session.id = 0;

        JOptionPane.showMessageDialog(this, "Logged out successfully!");

        // ✅ OPEN LOGIN FORM
        loginForm lf = new loginForm();
        lf.setVisible(true);
        lf.setLocationRelativeTo(null);

        this.dispose();
    }
}
    
    
    
private void loadCurrentUserInfo() {
    if (session.username == null || session.username.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
        return;
    }

    Usernamehere33.setText(session.username);
    username2.setText(session.username);
    Fullname2.setText(session.fullname != null ? session.fullname : "N/A");
    email2.setText(session.email != null ? session.email : "N/A");
    phonenumber.setText(session.phonenumber != null ? session.phonenumber : "N/A");
    id.setText(String.valueOf(session.id));
    password2.setText(session.password != null ? session.password : "******");

    // 🔥 LOAD PROFILE IMAGE
    try {
        Connection con = config.getConnection();
        String sql = "SELECT profile_pic FROM users WHERE id=?";
        PreparedStatement pst = con.prepareStatement(sql);
        pst.setInt(1, session.id);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String path = rs.getString("profile_pic");

            if (path != null && !path.isEmpty()) {
                ImageIcon icon = new ImageIcon(path);
                Image img = icon.getImage().getScaledInstance(
                        photo.getWidth(),
                        photo.getHeight(),
                        Image.SCALE_SMOOTH
                );
                photo.setIcon(new ImageIcon(img));
            }
        }

        rs.close();
        pst.close();
        con.close();

    } catch (Exception e) {
        System.out.println("Image load error: " + e.getMessage());
    }
}
    
    private void openEditUserProfile() {
    EditUserProfile ep = new EditUserProfile();
    ep.setVisible(true);
    ep.setLocationRelativeTo(null);
    this.dispose();
}
    
    
    
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        USERPROFILE1 = new javax.swing.JLabel();
        phonenumber1 = new javax.swing.JLabel();
        id1 = new javax.swing.JLabel();
        username1 = new javax.swing.JLabel();
        Fullname1 = new javax.swing.JLabel();
        password1 = new javax.swing.JLabel();
        email1 = new javax.swing.JLabel();
        profile = new javax.swing.JPanel();
        Usernamehere33 = new javax.swing.JLabel();
        photo = new javax.swing.JLabel();
        id = new javax.swing.JLabel();
        Fullname2 = new javax.swing.JLabel();
        username2 = new javax.swing.JLabel();
        password2 = new javax.swing.JLabel();
        email2 = new javax.swing.JLabel();
        phonenumber = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        BACK = new javax.swing.JLabel();
        editprofileuser1 = new javax.swing.JPanel();
        editprouser = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        logout1 = new javax.swing.JPanel();
        logout2 = new javax.swing.JLabel();
        logoutl4 = new javax.swing.JLabel();
        jTable1 = new javax.swing.JPanel();
        myRecords = new javax.swing.JLabel();
        logoutl3 = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        USERPROFILE1.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        USERPROFILE1.setForeground(new java.awt.Color(255, 255, 255));
        USERPROFILE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        USERPROFILE1.setText("USER PROFILE");
        jPanel2.add(USERPROFILE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, -1, -1));

        phonenumber1.setBackground(new java.awt.Color(255, 255, 255));
        phonenumber1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumber1.setForeground(new java.awt.Color(255, 255, 255));
        phonenumber1.setText("PhoneNumber :");
        jPanel2.add(phonenumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 140, 140, 40));

        id1.setBackground(new java.awt.Color(255, 255, 255));
        id1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        id1.setForeground(new java.awt.Color(255, 255, 255));
        id1.setText("ID :");
        jPanel2.add(id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 100, 40, 40));

        username1.setBackground(new java.awt.Color(255, 255, 255));
        username1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        username1.setForeground(new java.awt.Color(255, 255, 255));
        username1.setText("Username :");
        jPanel2.add(username1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 180, 100, 40));

        Fullname1.setBackground(new java.awt.Color(255, 255, 255));
        Fullname1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Fullname1.setForeground(new java.awt.Color(255, 255, 255));
        Fullname1.setText("Fullname :");
        jPanel2.add(Fullname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 140, 90, 40));

        password1.setBackground(new java.awt.Color(255, 255, 255));
        password1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        password1.setForeground(new java.awt.Color(255, 255, 255));
        password1.setText("Password :");
        jPanel2.add(password1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 220, 100, 40));

        email1.setBackground(new java.awt.Color(255, 255, 255));
        email1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        email1.setForeground(new java.awt.Color(255, 255, 255));
        email1.setText("Email :");
        jPanel2.add(email1, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 100, 60, 40));

        profile.setBackground(new java.awt.Color(153, 102, 0));
        profile.setForeground(new java.awt.Color(255, 255, 255));
        profile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Usernamehere33.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Usernamehere33.setForeground(new java.awt.Color(255, 255, 255));
        Usernamehere33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Usernamehere33.setText("User Name Here");
        profile.add(Usernamehere33, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 320, 30));

        photo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/pr.png"))); // NOI18N
        photo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                photoMouseClicked(evt);
            }
        });
        profile.add(photo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 320, 250));

        jPanel2.add(profile, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 0, 320, 330));

        id.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(id, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 150, 40));

        Fullname2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Fullname2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(Fullname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 140, 150, 40));

        username2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        username2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(username2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 180, 230, 40));

        password2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        password2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(password2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 220, 240, 40));

        email2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        email2.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(email2, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 100, 240, 40));

        phonenumber.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumber.setForeground(new java.awt.Color(255, 255, 255));
        jPanel2.add(phonenumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 140, 180, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 1220, 330));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jPanel3.add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 380, 300, 70));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 300, 670));

        editprofileuser1.setBackground(new java.awt.Color(153, 102, 0));
        editprofileuser1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                editprofileuser1MouseClicked(evt);
            }
        });
        editprofileuser1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        editprouser.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        editprouser.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/editpro .png"))); // NOI18N
        editprofileuser1.add(editprouser, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 190, 140));

        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("EDIT PROFILE");
        editprofileuser1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel1.add(editprofileuser1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 410, 250, 220));

        logout1.setBackground(new java.awt.Color(153, 102, 0));
        logout1.setForeground(new java.awt.Color(255, 255, 255));
        logout1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logout1MouseClicked(evt);
            }
        });
        logout1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logout2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logout2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logout1.add(logout2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 190, 140));

        logoutl4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        logoutl4.setForeground(new java.awt.Color(255, 255, 255));
        logoutl4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoutl4.setText("LOG OUT");
        logout1.add(logoutl4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        jPanel1.add(logout1, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 410, 250, 220));

        jTable1.setBackground(new java.awt.Color(153, 102, 0));
        jTable1.setForeground(new java.awt.Color(255, 255, 255));
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jTable1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        myRecords.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        myRecords.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/rec3.png"))); // NOI18N
        myRecords.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                myRecordsMouseClicked(evt);
            }
        });
        jTable1.add(myRecords, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 220, 150));

        logoutl3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        logoutl3.setForeground(new java.awt.Color(255, 255, 255));
        logoutl3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoutl3.setText("MY RECORDS");
        jTable1.add(logoutl3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 260, 30));

        jPanel1.add(jTable1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 410, 260, 220));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1206, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void editprofileuser1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editprofileuser1MouseClicked
       EditUserProfile ep = new EditUserProfile();
    ep.setVisible(true);
    ep.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_editprofileuser1MouseClicked

    private void logout1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout1MouseClicked
      logoutUser();
    }//GEN-LAST:event_logout1MouseClicked

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
       Home pa = new Home(); // open previous form
    pa.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void photoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_photoMouseClicked
       JFileChooser chooser = new JFileChooser();
    int result = chooser.showOpenDialog(this);

    if (result == JFileChooser.APPROVE_OPTION) {
        File file = chooser.getSelectedFile();
        String filePath = file.getAbsolutePath();

        // Resize image to fit JLabel
        ImageIcon icon = new ImageIcon(filePath);
        Image img = icon.getImage().getScaledInstance(
                photo.getWidth(),
                photo.getHeight(),
                Image.SCALE_SMOOTH
        );
        photo.setIcon(new ImageIcon(img));

        // SAVE PATH TO DATABASE
        try {
            Connection con = config.getConnection();
            String sql = "UPDATE users SET profile_pic=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, filePath);
            pst.setInt(2, session.id);

            pst.executeUpdate();

            pst.close();
            con.close();

            JOptionPane.showMessageDialog(this, "Profile photo updated!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving image: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_photoMouseClicked

    private void myRecordsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myRecordsMouseClicked
         MyRecords records = new MyRecords();
    records.setVisible(true);
    records.setLocationRelativeTo(null);
    }//GEN-LAST:event_myRecordsMouseClicked

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
    myRecordsMouseClicked(evt); // reuse the same method
    }//GEN-LAST:event_jTable1MouseClicked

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
            java.util.logging.Logger.getLogger(UserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JLabel BACK;
    private javax.swing.JLabel Fullname1;
    private javax.swing.JLabel Fullname2;
    private javax.swing.JLabel USERPROFILE1;
    private javax.swing.JLabel Usernamehere33;
    private javax.swing.JPanel editprofileuser1;
    private javax.swing.JLabel editprouser;
    private javax.swing.JLabel email1;
    private javax.swing.JLabel email2;
    private javax.swing.JLabel id;
    private javax.swing.JLabel id1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JPanel logout1;
    private javax.swing.JLabel logout2;
    private javax.swing.JLabel logoutl3;
    private javax.swing.JLabel logoutl4;
    private javax.swing.JLabel myRecords;
    private javax.swing.JLabel password1;
    private javax.swing.JLabel password2;
    private javax.swing.JLabel phonenumber;
    private javax.swing.JLabel phonenumber1;
    private javax.swing.JLabel photo;
    private javax.swing.JPanel profile;
    private javax.swing.JLabel username1;
    private javax.swing.JLabel username2;
    // End of variables declaration//GEN-END:variables
}
