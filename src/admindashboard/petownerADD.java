
package admindashboard;

import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import admindashboard.PetOwnerRecords2;


public class petownerADD extends javax.swing.JFrame {

   
    public petownerADD() {
        initComponents();
         
    pet_owner_id.setEditable(false);   // ❗ Admin cannot edit ID
    pet_owner_id.setFocusable(false);  // optional: prevents cursor

    loadNextPetOwnerID();  
    }
    
    
    private boolean isEmailUsed(String email) {
    boolean exists = false;

    try {
        Connection conn = config.getConnection();
        String sql = "SELECT p_email FROM PetOwner WHERE p_email = ?";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, email);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            exists = true; // email already exists
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return exists;
}

 private void clearFields() {
    lastname.setText("");
    firstname.setText("");
    p_email.setText("");
    address.setText("");
    phone_number.setText("");
}
 
 private void loadNextPetOwnerID() {
     try {
        Connection conn = config.getConnection();

        String sql = "SELECT IFNULL(MAX(pet_owner_id),0) + 1 AS next_id FROM PetOwner";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            pet_owner_id.setText(rs.getString("next_id"));
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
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
        ADD4 = new javax.swing.JButton();
        UPDATE3 = new javax.swing.JButton();
        DELETE1 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        phone_number = new javax.swing.JTextField();
        sectionandrow = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        sectionandrow1 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        pet_owner_id = new javax.swing.JTextField();
        lastname = new javax.swing.JTextField();
        sectionandrow2 = new javax.swing.JLabel();
        firstname = new javax.swing.JTextField();
        p_email = new javax.swing.JTextField();
        breed2 = new javax.swing.JLabel();
        address = new javax.swing.JTextField();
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

        ADD4.setBackground(new java.awt.Color(102, 51, 0));
        ADD4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD4.setForeground(new java.awt.Color(255, 255, 255));
        ADD4.setText("ADD");
        ADD4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD4ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 190, 130, 40));

        UPDATE3.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE3.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE3.setText("UPDATE");
        UPDATE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE3ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 190, 130, 40));

        DELETE1.setBackground(new java.awt.Color(102, 51, 0));
        DELETE1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE1.setForeground(new java.awt.Color(255, 255, 255));
        DELETE1.setText("DELETE");
        DELETE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE1ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 190, 120, 40));

        SEARCHBAR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBAR1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCHBAR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 190, 260, 40));

        SEARCH1.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SEARCH1.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH1.setText("SEARCH");
        SEARCH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCH1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCH1, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 190, 150, 40));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Pet Owner ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 60, 130, 40));

        phone_number.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                phone_numberActionPerformed(evt);
            }
        });
        jPanel3.add(phone_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, 270, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Email :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 240, -1, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("Phone number  :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 360, -1, 40));

        sectionandrow1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow1.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow1.setText("First name :");
        jPanel3.add(sectionandrow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 180, -1, 40));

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
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel3.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 440, 160, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 270, 40));

        lastname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastnameActionPerformed(evt);
            }
        });
        jPanel3.add(lastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 120, 270, 40));

        sectionandrow2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow2.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow2.setText("Last name :");
        jPanel3.add(sectionandrow2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 120, -1, 40));

        firstname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstnameActionPerformed(evt);
            }
        });
        jPanel3.add(firstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 270, 40));

        p_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                p_emailActionPerformed(evt);
            }
        });
        jPanel3.add(p_email, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 240, 270, 40));

        breed2.setBackground(new java.awt.Color(102, 51, 0));
        breed2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed2.setForeground(new java.awt.Color(255, 255, 255));
        breed2.setText("Address  :");
        jPanel3.add(breed2, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 300, -1, 40));

        address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addressActionPerformed(evt);
            }
        });
        jPanel3.add(address, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 240, 830, 500));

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

    private void ADD4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD4ActionPerformed
    if (lastname.getText().isEmpty() || firstname.getText().isEmpty() ||
        p_email.getText().isEmpty() || address.getText().isEmpty() ||
        phone_number.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        return;
    }

    String email = p_email.getText();

    if (isEmailUsed(email)) {
        JOptionPane.showMessageDialog(this, "Email already exists!");
        return;
    }

    try {
        Connection conn = config.getConnection();

        String sql = "INSERT INTO PetOwner (lastname, firstname, p_email, address, phone_number) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, lastname.getText());
        pst.setString(2, firstname.getText());
        pst.setString(3, email);
        pst.setString(4, address.getText());
        pst.setString(5, phone_number.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Pet Owner Added Successfully!");

        pst.close();
        conn.close();

        clearFields();
        loadNextPetOwnerID();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error adding pet owner.");
    }
    }//GEN-LAST:event_ADD4ActionPerformed

    private void UPDATE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE3ActionPerformed
        try {
            java.sql.Connection conn = config.getConnection();

            String sql = "UPDATE PetOwner SET lastname=?, firstname=?, p_email=?, address=?, phone_number=? WHERE pet_owner_id=?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, lastname.getText());
            pst.setString(2, firstname.getText());
            pst.setString(3, p_email.getText());
            pst.setString(4, address.getText());
            pst.setString(5, phone_number.getText());
            pst.setInt(6, Integer.parseInt(pet_owner_id.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Pet Owner Updated Successfully!");

            pst.close();
            conn.close();

            clearFields();
            loadNextPetOwnerID();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating pet owner.");
        }

    }//GEN-LAST:event_UPDATE3ActionPerformed

    private void DELETE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE1ActionPerformed
        try {
            java.sql.Connection conn = config.getConnection();

            String sql = "DELETE FROM PetOwner WHERE pet_owner_id=?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);

            pst.setInt(1, Integer.parseInt(pet_owner_id.getText()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Pet Owner Deleted Successfully!");

            pst.close();
            conn.close();

            clearFields();
            loadNextPetOwnerID();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting pet owner.");
        }
    }//GEN-LAST:event_DELETE1ActionPerformed

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
        pet_owner_id.setEditable(false); // Prevent manual editing
        pet_owner_id.setEditable(false);

    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
        try {
            java.sql.Connection conn = config.getConnection();

            String searchText = SEARCHBAR1.getText();

            String sql = "SELECT * FROM PetOwner WHERE pet_owner_id=? OR lastname=?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, searchText);
            pst.setString(2, searchText);

            java.sql.ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                pet_owner_id.setText(rs.getString("pet_owner_id"));
                lastname.setText(rs.getString("lastname"));
                firstname.setText(rs.getString("firstname"));
                p_email.setText(rs.getString("p_email"));
                address.setText(rs.getString("address"));
                phone_number.setText(rs.getString("phone_number"));
            } else {
                JOptionPane.showMessageDialog(this, "No Record Found.");
            }

            rs.close();
            pst.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error searching pet owner.");
        }

    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void phone_numberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_phone_numberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_phone_numberActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to cancel?",
            "Confirm Cancel",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            clearFields();
            loadNextPetOwnerID();
        }
    }//GEN-LAST:event_cancel1ActionPerformed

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

        // Optional: check again if email exists
        if (isEmailUsed(p_email.getText())) {
            JOptionPane.showMessageDialog(this, "Email already exists!");
            conn.close();
            return;
        }

        String sql = "INSERT INTO PetOwner (lastname, firstname, p_email, address, phone_number) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, lastname.getText());
        pst.setString(2, firstname.getText());
        pst.setString(3, p_email.getText());
        pst.setString(4, address.getText());
        pst.setString(5, phone_number.getText());

        int rows = pst.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this,
                "Pet Owner added successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            loadNextPetOwnerID(); // reload next ID for display
        } else {
            JOptionPane.showMessageDialog(this,
                "Failed to add Pet Owner.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }

        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving Pet Owner info to database.");
    }

    }//GEN-LAST:event_completeActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void lastnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lastnameActionPerformed

    private void firstnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstnameActionPerformed

    private void p_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_p_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_p_emailActionPerformed

    private void addressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addressActionPerformed

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
    PetOwnerRecords2 back = new PetOwnerRecords2();
    back.setVisible(true);
    back.setLocationRelativeTo(null);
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
            java.util.logging.Logger.getLogger(petownerADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(petownerADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(petownerADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(petownerADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new petownerADD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD4;
    private javax.swing.JLabel BACK;
    private javax.swing.JButton DELETE1;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton UPDATE3;
    private javax.swing.JTextField address;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField firstname;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField lastname;
    private javax.swing.JTextField p_email;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JTextField phone_number;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JLabel sectionandrow1;
    private javax.swing.JLabel sectionandrow2;
    private javax.swing.JLabel serviceid;
    // End of variables declaration//GEN-END:variables
}
