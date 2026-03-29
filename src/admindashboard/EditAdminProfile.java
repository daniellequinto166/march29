
package admindashboard;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import config.config;
import javax.swing.JOptionPane;
import config.session;
import config.usersession;
import admindashboard.EditAdminProfile;
import userdashboard.loginForm;


public class EditAdminProfile extends javax.swing.JFrame {

  
    public EditAdminProfile() {
         initComponents(); 
       setLocationRelativeTo(null);
         addHoverEffect(BACK);

    id.setEditable(false); // 👈 not editable
    id.setFocusable(false); // optional
    id.setText(String.valueOf(session.id)); // show current admin ID
    
 
    if (session.id != 0) {
        id.setText(String.valueOf(session.id));
    }

    loadAdminInfo();
        
    }

    private void loadAdminInfo() {
    try {
        Connection conn = config.getConnection();
        String sql = "SELECT * FROM tbl_user WHERE id=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, id.getText());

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
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}
    
    
   private void addHoverEffect(javax.swing.JLabel label) {
    java.awt.Font originalFont = label.getFont();
    java.awt.Font hoverFont = originalFont.deriveFont(originalFont.getSize() + 4f); // increase by 4 pts

    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            label.setForeground(new java.awt.Color(255, 204, 0)); // gold hover color
            label.setFont(hoverFont); // increase size
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            label.setForeground(new java.awt.Color(102, 51, 0)); // default color
            label.setFont(originalFont); // restore original size
        }

        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            // Open dashboard
            new admindashboard().setVisible(true);

            // Correctly dispose the current frame
            java.awt.Window window = javax.swing.SwingUtilities.getWindowAncestor(label);
            if (window != null) {
                window.dispose();
            }
        }
    });
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        BACK = new javax.swing.JLabel();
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
        profileimage = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        id2 = new javax.swing.JLabel();
        id9 = new javax.swing.JLabel();
        update = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BACK.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        BACK.setForeground(new java.awt.Color(102, 51, 0));
        BACK.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BACK.setText("BACK ");
        BACK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BACKMouseClicked(evt);
            }
        });
        jPanel5.add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 270, 70));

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

        profileimage.setBackground(new java.awt.Color(153, 102, 0));
        profileimage.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/addp.png"))); // NOI18N
        profileimage.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 250, 200));

        jPanel3.add(profileimage, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 190, 320, 260));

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
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void phonenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phonenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phonenumberActionPerformed

    private void fullnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fullnameActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
try {
        Connection conn = config.getConnection();

        String sql = "UPDATE tbl_user SET fullname=?, username=?, password=?, email=?, phonenumber=? WHERE id=?";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, fullname.getText());
        pst.setString(2, username.getText());
        pst.setString(3, password.getText());
        pst.setString(4, email.getText());
        pst.setString(5, phonenumber.getText());
        pst.setString(6, id.getText());

        int updated = pst.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Update failed. ID not found.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_updateActionPerformed

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
         adminProfile ap = new adminProfile();
    ap.setVisible(true);
    ap.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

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
            java.util.logging.Logger.getLogger(EditAdminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EditAdminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EditAdminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EditAdminProfile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTextField password;
    private javax.swing.JTextField phonenumber;
    private javax.swing.JPanel profileimage;
    private javax.swing.JButton update;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
