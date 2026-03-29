
package admindashboard;

import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import admindashboard.UserAccount;



public class useraccountADD extends javax.swing.JFrame {

 
    public useraccountADD() {
        initComponents();
        id.setEditable(false);  // ✅ make ID non-editable
        loadNextUserID();
        id.setEnabled(false);
        
        addHoverEffect(BACK);
        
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

private void clearFields() {
    fullname.setText("");
    username.setText("");
    email.setText("");
    password.setText("");
    phonenumber.setText("");
   
}
      
private void loadNextUserID() {
    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "SELECT seq + 1 AS next_id FROM sqlite_sequence WHERE name='tbl_user'"
         );
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            id.setText(rs.getString("next_id"));
        } else {
            id.setText("1"); // table is empty
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading next ID:\n" + e.getMessage());
    }
}
       
       
    private boolean isEmailUsed(String emailText) {
    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement("SELECT * FROM tbl_user WHERE email = ?")) {

        pst.setString(1, emailText);
        ResultSet rs = pst.executeQuery();
        return rs.next();

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        BACK = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        sectionandrow = new javax.swing.JLabel();
        sectionandrow1 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        id = new javax.swing.JTextField();
        fullname = new javax.swing.JTextField();
        Fullname = new javax.swing.JLabel();
        username = new javax.swing.JTextField();
        email = new javax.swing.JTextField();
        pass = new javax.swing.JLabel();
        password = new javax.swing.JTextField();
        phonenumber12 = new javax.swing.JLabel();
        phonenumber = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        BACK.setBackground(new java.awt.Color(102, 51, 0));
        BACK.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        BACK.setForeground(new java.awt.Color(255, 255, 255));
        BACK.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        BACK.setText("BACK");
        BACK.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BACKMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BACKMouseEntered(evt);
            }
        });
        jPanel2.add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 250, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 51, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("ADD");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 110, 100, 60));

        jLabel5.setBackground(new java.awt.Color(102, 51, 0));
        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("ADMIN DASHBOARD");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, 340, 80));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 100));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText(" ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 100, 40, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Email :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 100, -1, 40));

        sectionandrow1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow1.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow1.setText("Username :");
        jPanel3.add(sectionandrow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, 40));

        cancel1.setBackground(new java.awt.Color(102, 51, 0));
        cancel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel1.setForeground(new java.awt.Color(255, 255, 255));
        cancel1.setText("Cancel");
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 440, 160, 40));

        complete.setBackground(new java.awt.Color(102, 51, 0));
        complete.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete.setForeground(new java.awt.Color(255, 255, 255));
        complete.setText("Complete");
        complete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                completeMouseClicked(evt);
            }
        });
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel3.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 440, 160, 40));

        id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                idActionPerformed(evt);
            }
        });
        jPanel3.add(id, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 240, 40));

        fullname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fullnameActionPerformed(evt);
            }
        });
        jPanel3.add(fullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 160, 240, 40));

        Fullname.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Fullname.setForeground(new java.awt.Color(255, 255, 255));
        Fullname.setText("Fullname :");
        jPanel3.add(Fullname, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, 40));

        username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameActionPerformed(evt);
            }
        });
        jPanel3.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 220, 240, 40));

        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });
        jPanel3.add(email, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 100, 240, 40));

        pass.setBackground(new java.awt.Color(102, 51, 0));
        pass.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        pass.setForeground(new java.awt.Color(255, 255, 255));
        pass.setText("Password  :");
        jPanel3.add(pass, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 160, 100, 40));

        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        jPanel3.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 160, 240, 40));

        phonenumber12.setBackground(new java.awt.Color(102, 51, 0));
        phonenumber12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        phonenumber12.setForeground(new java.awt.Color(255, 255, 255));
        phonenumber12.setText("Phone number :");
        jPanel3.add(phonenumber12, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 220, 140, 40));

        phonenumber.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phonenumberActionPerformed(evt);
            }
        });
        jPanel3.add(phonenumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 220, 240, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 200, 830, 540));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 70, 70));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ADD");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 90, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1100, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 750, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
      UserAccount back = new UserAccount(); // ✅ go back to UserAccount
    back.setVisible(true);
    back.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
      int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to cancel?",
        "Confirm Cancel",
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        clearFields();
      
    }
    }//GEN-LAST:event_cancel1ActionPerformed

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed
   if (fullname.getText().trim().isEmpty() ||
        username.getText().trim().isEmpty() ||
        email.getText().trim().isEmpty() ||
        password.getText().trim().isEmpty() ||
        phonenumber.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Please fill in all fields before completing.",
            "Incomplete Data",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // 2️⃣ CONFIRMATION
    String info = "Please confirm the USER information:\n\n"
        + "Full Name: " + fullname.getText() + "\n"
        + "Username: " + username.getText() + "\n"
        + "Email: " + email.getText() + "\n"
        + "Password: " + password.getText() + "\n"
        + "Phone Number: " + phonenumber.getText();

    int confirm = JOptionPane.showConfirmDialog(this, info,
        "Confirm User Information",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    // 3️⃣ SAVE TO DATABASE
    try (Connection conn = config.getConnection()) {

        // Check email uniqueness
        if (isEmailUsed(email.getText().trim())) {
            JOptionPane.showMessageDialog(this, "Email already exists!");
            return;
        }

        // INSERT QUERY
        String sql = "INSERT INTO tbl_user (fullname, username, email, password, phonenumber) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, fullname.getText().trim());
            pst.setString(2, username.getText().trim());
            pst.setString(3, email.getText().trim());
            pst.setString(4, password.getText().trim());
            pst.setString(5, phonenumber.getText().trim());

            int rows = pst.executeUpdate();

            if (rows > 0) {
                // ✅ GET GENERATED ID
                ResultSet rs = pst.getGeneratedKeys();
                int newID = 0;
                if (rs.next()) {
                    newID = rs.getInt(1);
                }

                JOptionPane.showMessageDialog(this, "User added successfully! ID: " + newID);

                clearFields();            // clear input fields
                id.setText(String.valueOf(newID)); // show generated ID

            } else {
                JOptionPane.showMessageDialog(this, "Failed to add user.");
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving user to database:\n" + e.getMessage());
    }
    }//GEN-LAST:event_completeActionPerformed

    private void idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_idActionPerformed

    private void fullnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fullnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fullnameActionPerformed

    private void usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_usernameActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void phonenumberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phonenumberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phonenumberActionPerformed

    private void BACKMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_BACKMouseEntered

    private void completeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_completeMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_completeMouseClicked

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
            java.util.logging.Logger.getLogger(useraccountADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(useraccountADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(useraccountADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(useraccountADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new useraccountADD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JLabel Fullname;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField email;
    private javax.swing.JTextField fullname;
    private javax.swing.JTextField id;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel pass;
    private javax.swing.JTextField password;
    private javax.swing.JTextField phonenumber;
    private javax.swing.JLabel phonenumber12;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JLabel sectionandrow1;
    private javax.swing.JLabel serviceid;
    private javax.swing.JTextField username;
    // End of variables declaration//GEN-END:variables
}
