
package admindashboard;

import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import admindashboard.PetOwnerRecords2;


public class petownerUPDATE extends javax.swing.JFrame {
    
     private int selectedId; // <-- declare selectedId here

    // Constructor that takes an ID
    public petownerUPDATE(int id) {
        initComponents();
        setLocationRelativeTo(null);
        pet_owner_id.setEditable(false);
        this.selectedId = id; // set the selectedId
        loadPetOwnerData(selectedId); // now this works
    }
    

    public petownerUPDATE() {
     initComponents();
        setLocationRelativeTo(null);
        pet_owner_id.setEditable(false);
        // Don't call loadPetOwnerData here because no ID is set
    }

    
  private void clearFields() {
    pet_owner_id.setText("");
    lastname.setText("");
    firstname.setText("");
    p_email.setText("");
    address.setText("");
    phone_number.setText("");
}
    
    
 private void loadPetOwnerData(int id) {
    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement("SELECT * FROM PetOwner WHERE pet_owner_id = ?")) {
        pst.setInt(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            pet_owner_id.setText(String.valueOf(rs.getInt("pet_owner_id")));
            lastname.setText(rs.getString("lastname"));
            firstname.setText(rs.getString("firstname"));
            p_email.setText(rs.getString("p_email"));
            address.setText(rs.getString("address"));
            phone_number.setText(rs.getString("phone_number"));
        }

        rs.close();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading pet owner data");
    }
}
 
 public void setPetOwnerData(int id, String lastname, String firstname, String emailText, String addressText, String phoneText) {
    pet_owner_id.setText(String.valueOf(id));
    this.lastname.setText(lastname);       // correct
    this.firstname.setText(firstname);     // correct
    p_email.setText(emailText);
    address.setText(addressText);
    phone_number.setText(phoneText);
}
 
 private boolean isEmailUsed(String email) {
    boolean used = false;
    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "SELECT COUNT(*) AS count FROM PetOwner WHERE p_email = ?")) {
        
        pst.setString(1, email);
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            used = rs.getInt("count") > 0; // true if email exists
        }
        
        rs.close();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error checking email in database.");
    }
    return used;
}
 
 

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        BACK = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        phone_number = new javax.swing.JTextField();
        serviceid1 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        serviceid2 = new javax.swing.JLabel();
        lastname = new javax.swing.JTextField();
        serviceid3 = new javax.swing.JLabel();
        firstname = new javax.swing.JTextField();
        serviceid4 = new javax.swing.JLabel();
        p_email = new javax.swing.JTextField();
        serviceid5 = new javax.swing.JLabel();
        address = new javax.swing.JTextField();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();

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
        jPanel2.add(BACK, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 270, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 840));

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

        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 0));
        jLabel5.setText("UPDATE");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 220, 70));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 60));

        jPanel6.setBackground(new java.awt.Color(102, 51, 0));
        jPanel6.setForeground(new java.awt.Color(255, 255, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Phone number  :");
        jPanel6.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 360, 150, 40));

        phone_number.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phone_numberActionPerformed(evt);
            }
        });
        jPanel6.add(phone_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 360, 270, 40));

        serviceid1.setBackground(new java.awt.Color(102, 51, 0));
        serviceid1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid1.setForeground(new java.awt.Color(255, 255, 255));
        serviceid1.setText("Pet Owner ID :");
        jPanel6.add(serviceid1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 110, 130, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel6.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, 270, 40));

        serviceid2.setBackground(new java.awt.Color(102, 51, 0));
        serviceid2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid2.setForeground(new java.awt.Color(255, 255, 255));
        serviceid2.setText("Last name :");
        jPanel6.add(serviceid2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 160, -1, 40));

        lastname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastnameActionPerformed(evt);
            }
        });
        jPanel6.add(lastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 160, 270, 40));

        serviceid3.setBackground(new java.awt.Color(102, 51, 0));
        serviceid3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid3.setForeground(new java.awt.Color(255, 255, 255));
        serviceid3.setText("First name :");
        jPanel6.add(serviceid3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 210, -1, 40));

        firstname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstnameActionPerformed(evt);
            }
        });
        jPanel6.add(firstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 210, 270, 40));

        serviceid4.setBackground(new java.awt.Color(102, 51, 0));
        serviceid4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid4.setForeground(new java.awt.Color(255, 255, 255));
        serviceid4.setText("Email :");
        jPanel6.add(serviceid4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 260, -1, 40));

        p_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                p_emailActionPerformed(evt);
            }
        });
        jPanel6.add(p_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 260, 270, 40));

        serviceid5.setBackground(new java.awt.Color(102, 51, 0));
        serviceid5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid5.setForeground(new java.awt.Color(255, 255, 255));
        serviceid5.setText("Address  :");
        jPanel6.add(serviceid5, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 310, 90, 40));

        address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addressActionPerformed(evt);
            }
        });
        jPanel6.add(address, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 310, 270, 40));

        cancel1.setBackground(new java.awt.Color(102, 51, 0));
        cancel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel1.setForeground(new java.awt.Color(255, 255, 255));
        cancel1.setText("Cancel");
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });
        jPanel6.add(cancel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 460, 160, 40));

        complete.setBackground(new java.awt.Color(102, 51, 0));
        complete.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete.setForeground(new java.awt.Color(255, 255, 255));
        complete.setText("Complete");
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel6.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 460, 160, 40));

        jPanel5.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 950, 560));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, 970, 690));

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

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
        new PetOwnerRecords2().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed
        // 1️⃣ Validate all fields
        if (lastname.getText().trim().isEmpty() ||
            firstname.getText().trim().isEmpty() ||
            p_email.getText().trim().isEmpty() ||
            address.getText().trim().isEmpty() ||
            phone_number.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "Please fill in all fields before completing.",
                "Incomplete Data",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2️⃣ Show summary of entered information
        String info = "Please confirm the Pet Owner information:\n\n"
        + "Last Name: " + lastname.getText() + "\n"
        + "First Name: " + firstname.getText() + "\n"
        + "Email: " + p_email.getText() + "\n"
        + "Address: " + address.getText() + "\n"
        + "Phone Number: " + phone_number.getText();

        int confirm = JOptionPane.showConfirmDialog(this,
            info,
            "Confirm Pet Owner Information",
            JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) {
            return; // user canceled
        }

        // 3️⃣ Insert into database (without pet_owner_id)
        try {
            Connection conn = config.getConnection();

            // Optional: check if email exists in **other records**
            String email = p_email.getText().trim();
            String currentId = pet_owner_id.getText().trim();

            PreparedStatement checkEmail = conn.prepareStatement(
                "SELECT COUNT(*) AS count FROM PetOwner WHERE p_email = ? AND pet_owner_id <> ?"
            );
            checkEmail.setString(1, email);
            checkEmail.setString(2, currentId);
            ResultSet rs = checkEmail.executeQuery();
            if (rs.next() && rs.getInt("count") > 0) {
                JOptionPane.showMessageDialog(this, "Email already exists for another record!");
                conn.close();
                return;
            }

            String sql = "UPDATE PetOwner SET lastname = ?, firstname = ?, p_email = ?, address = ?, phone_number = ? WHERE pet_owner_id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, lastname.getText());
            pst.setString(2, firstname.getText());
            pst.setString(3, p_email.getText());
            pst.setString(4, address.getText());
            pst.setString(5, phone_number.getText());
            pst.setInt(6, Integer.parseInt(pet_owner_id.getText())); // ID in WHERE clause

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Pet Owner updated successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update Pet Owner.");
            }

            pst.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating Pet Owner in database.");
        }
    }//GEN-LAST:event_completeActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to cancel?",
            "Confirm Cancel",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            clearFields();
         
        }
    }//GEN-LAST:event_cancel1ActionPerformed

    private void addressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addressActionPerformed

    private void p_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_p_emailActionPerformed

    private void firstnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstnameActionPerformed

    private void lastnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lastnameActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void phone_numberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phone_numberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phone_numberActionPerformed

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
            java.util.logging.Logger.getLogger(petownerUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(petownerUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(petownerUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(petownerUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new petownerUPDATE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JTextField address;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField firstname;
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
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField lastname;
    private javax.swing.JTextField p_email;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JTextField phone_number;
    private javax.swing.JLabel serviceid;
    private javax.swing.JLabel serviceid1;
    private javax.swing.JLabel serviceid2;
    private javax.swing.JLabel serviceid3;
    private javax.swing.JLabel serviceid4;
    private javax.swing.JLabel serviceid5;
    // End of variables declaration//GEN-END:variables
}
