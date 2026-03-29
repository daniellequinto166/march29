
package userdashboard;

import config.session;
import config.config;
import config.usersession;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import userdashboard.UserProfile;



public class EditUserProfile extends javax.swing.JFrame {

    
    public EditUserProfile() {
        initComponents();
         setLocationRelativeTo(null);
    loadUserData();
    id.setEditable(false);
    
    }
    
    
    
    
private void loadUserData() {
    if (session.username == null || session.username.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "No user session. Please login again.",
            "Session Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
            "SELECT id, fullname, username, password, email, phonenumber FROM tbl_user WHERE username = ?")) {

        pst.setString(1, session.username);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            id.setText(rs.getString("id"));
            fullname.setText(rs.getString("fullname"));
            username.setText(rs.getString("username"));
            password.setText(rs.getString("password"));
            email.setText(rs.getString("email"));
            phonenumber.setText(rs.getString("phonenumber"));
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error loading profile: " + e.getMessage());
    }
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        Back2 = new javax.swing.JButton();
        id1 = new javax.swing.JLabel();
        USERPROFILE1 = new javax.swing.JLabel();
        phonenumber = new javax.swing.JTextField();
        id = new javax.swing.JTextField();
        Fullname1 = new javax.swing.JLabel();
        Fullname2 = new javax.swing.JLabel();
        fullname = new javax.swing.JTextField();
        Fullname3 = new javax.swing.JLabel();
        username = new javax.swing.JTextField();
        Fullname4 = new javax.swing.JLabel();
        password = new javax.swing.JTextField();
        Fullname5 = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        id2 = new javax.swing.JLabel();
        id9 = new javax.swing.JLabel();
        update = new javax.swing.JButton();

        jPanel6.setBackground(new java.awt.Color(153, 102, 0));
        jPanel6.setForeground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        jPanel6.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 250, 140));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("LOG OUT");
        jPanel6.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 250, 30));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Back2.setBackground(new java.awt.Color(102, 51, 0));
        Back2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Back2.setForeground(new java.awt.Color(255, 255, 255));
        Back2.setText("BACK");
        Back2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Back2ActionPerformed(evt);
            }
        });
        jPanel5.add(Back2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 230, 50));

        jPanel3.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 710));

        id1.setBackground(new java.awt.Color(255, 255, 255));
        id1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id1.setForeground(new java.awt.Color(255, 255, 255));
        id1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        id1.setText("Image ");
        jPanel3.add(id1, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 140, -1, 40));

        USERPROFILE1.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        USERPROFILE1.setForeground(new java.awt.Color(255, 255, 255));
        USERPROFILE1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        USERPROFILE1.setText("EDIT PROFILE");
        jPanel3.add(USERPROFILE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 20, -1, -1));

        phonenumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phonenumberActionPerformed(evt);
            }
        });
        jPanel3.add(phonenumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 450, 250, 40));

        id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idActionPerformed(evt);
            }
        });
        jPanel3.add(id, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 150, 250, 40));

        Fullname1.setBackground(new java.awt.Color(255, 255, 255));
        Fullname1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Fullname1.setForeground(new java.awt.Color(255, 255, 255));
        Fullname1.setText("Phone number :");
        jPanel3.add(Fullname1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 450, -1, 40));

        Fullname2.setBackground(new java.awt.Color(255, 255, 255));
        Fullname2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Fullname2.setForeground(new java.awt.Color(255, 255, 255));
        Fullname2.setText("Fullname :");
        jPanel3.add(Fullname2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 210, 120, 40));

        fullname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fullnameActionPerformed(evt);
            }
        });
        jPanel3.add(fullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 210, 250, 40));

        Fullname3.setBackground(new java.awt.Color(255, 255, 255));
        Fullname3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Fullname3.setForeground(new java.awt.Color(255, 255, 255));
        Fullname3.setText("Username :");
        jPanel3.add(Fullname3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 270, 130, 40));

        username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameActionPerformed(evt);
            }
        });
        jPanel3.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 270, 250, 40));

        Fullname4.setBackground(new java.awt.Color(255, 255, 255));
        Fullname4.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Fullname4.setForeground(new java.awt.Color(255, 255, 255));
        Fullname4.setText("Password :");
        jPanel3.add(Fullname4, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 330, -1, 40));

        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        jPanel3.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 330, 250, 40));

        Fullname5.setBackground(new java.awt.Color(255, 255, 255));
        Fullname5.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Fullname5.setForeground(new java.awt.Color(255, 255, 255));
        Fullname5.setText("Email :");
        jPanel3.add(Fullname5, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 390, -1, 40));

        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        jPanel3.add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 390, 250, 40));

        jPanel2.setBackground(new java.awt.Color(153, 102, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addp.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 320, 200));

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 190, 320, 260));

        id2.setBackground(new java.awt.Color(255, 255, 255));
        id2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id2.setForeground(new java.awt.Color(255, 255, 255));
        id2.setText("ID :");
        jPanel3.add(id2, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 150, 40, 40));

        id9.setBackground(new java.awt.Color(255, 255, 255));
        id9.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        id9.setForeground(new java.awt.Color(255, 255, 255));
        id9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        id9.setText("Profile");
        jPanel3.add(id9, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 460, -1, 40));

        update.setBackground(new java.awt.Color(102, 51, 0));
        update.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        update.setForeground(new java.awt.Color(255, 255, 255));
        update.setText("UPDATE");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });
        jPanel3.add(update, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 510, 240, 50));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1240, 710));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1242, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 711, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Back2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Back2ActionPerformed
      UserProfile profile = new UserProfile();
    profile.setVisible(true);
    profile.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Back2ActionPerformed

    private void phonenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phonenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phonenumberActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void fullnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fullnameActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
   if (fullname.getText().isEmpty() ||
    username.getText().isEmpty() ||
    email.getText().isEmpty() ||
    password.getText().isEmpty() ||
    phonenumber.getText().isEmpty()) {

    JOptionPane.showMessageDialog(this,
        "Please fill all fields!",
        "Warning",
        JOptionPane.WARNING_MESSAGE);
    return;
}

try (Connection con = config.getConnection();
     PreparedStatement pst = con.prepareStatement(
        "UPDATE tbl_user SET fullname=?, username=?, password=?, email=?, phonenumber=? WHERE id=?")) {

    pst.setString(1, fullname.getText());
    pst.setString(2, username.getText());
   
    pst.setString(4, email.getText());
    pst.setString(5, password.getText());
    pst.setString(6, phonenumber.getText()); // ID (not editable)

    int rows = pst.executeUpdate();

    if (rows > 0) {
        JOptionPane.showMessageDialog(this, "Profile updated successfully!");

        // update session username (important)
        session.username = username.getText();
    } else {
        JOptionPane.showMessageDialog(this, "Update failed.");
    }

} catch (Exception e) {
    JOptionPane.showMessageDialog(this,
        "Error updating profile: " + e.getMessage());
}
    }//GEN-LAST:event_updateActionPerformed

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameActionPerformed

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

  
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
            java.util.logging.Logger.getLogger(EditUserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EditUserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EditUserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EditUserProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JButton Back2;
    private javax.swing.JLabel Fullname1;
    private javax.swing.JLabel Fullname2;
    private javax.swing.JLabel Fullname3;
    private javax.swing.JLabel Fullname4;
    private javax.swing.JLabel Fullname5;
    private javax.swing.JLabel USERPROFILE1;
    private javax.swing.JTextField email;
    private javax.swing.JTextField fullname;
    private javax.swing.JTextField id;
    private javax.swing.JLabel id1;
    private javax.swing.JLabel id2;
    private javax.swing.JLabel id9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField password;
    private javax.swing.JTextField phonenumber;
    private javax.swing.JButton update;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
