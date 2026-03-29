
package admindashboard;


import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import admindashboard.PetAdmin;

public class PetADD extends javax.swing.JFrame {

    public PetADD() {
        initComponents();
          loadNextPetID();
          pet_id.setEditable(false); 
    }
    
    
private void clearFields() {
    name.setText("");
    species.setText("");
    breed.setText("");
    date_of_death.setText("");
    pet_owner_id.setText("");
}


 private void loadNextPetID() {
    try {
        Connection conn = config.getConnection();
        String sql = "SELECT MAX(pet_id) FROM Pet"; // Pet table
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            int nextId = rs.getInt(1) + 1;
            pet_id.setText(String.valueOf(nextId));
        } else {
            pet_id.setText("1");
        }
        rs.close();
        pst.close();
        conn.close();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading Pet ID: " + e.getMessage());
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
        pet_owner_id = new javax.swing.JTextField();
        sectionandrow = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        species12 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        pet_id = new javax.swing.JTextField();
        name = new javax.swing.JTextField();
        name12 = new javax.swing.JLabel();
        species = new javax.swing.JTextField();
        breed = new javax.swing.JTextField();
        breed2 = new javax.swing.JLabel();
        date_of_death = new javax.swing.JTextField();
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

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Plot  ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, 80, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, 270, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Breed :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 240, -1, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("PetOwner ID  :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 360, -1, 40));

        species12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        species12.setForeground(new java.awt.Color(255, 255, 255));
        species12.setText("Row :");
        jPanel3.add(species12, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, -1, 40));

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

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 270, 40));

        name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameActionPerformed(evt);
            }
        });
        jPanel3.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 120, 270, 40));

        name12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        name12.setForeground(new java.awt.Color(255, 255, 255));
        name12.setText(" Section :");
        jPanel3.add(name12, new org.netbeans.lib.awtextra.AbsoluteConstraints(258, 120, 80, 40));

        species.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                speciesActionPerformed(evt);
            }
        });
        jPanel3.add(species, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 270, 40));

        breed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                breedActionPerformed(evt);
            }
        });
        jPanel3.add(breed, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 240, 270, 40));

        breed2.setBackground(new java.awt.Color(102, 51, 0));
        breed2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed2.setForeground(new java.awt.Color(255, 255, 255));
        breed2.setText("Date of death  :");
        jPanel3.add(breed2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 300, -1, 40));

        date_of_death.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_deathActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_death, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 210, 830, 530));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 70, 70));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ADD PET");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 150, 70));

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
        PetAdmin back = new PetAdmin();
        back.setVisible(true);
        back.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
       int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to cancel?",
        "Confirm Cancel",
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        clearFields();
        loadNextPetID(); // ✅ fixed from loadNextPetOwnerID
    }
    }//GEN-LAST:event_cancel1ActionPerformed

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed
        // 1️⃣ Validate all fields
    if (name.getText().trim().isEmpty() ||
        species.getText().trim().isEmpty() ||
        breed.getText().trim().isEmpty() ||
        date_of_death.getText().trim().isEmpty() ||
        pet_owner_id.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Please fill in all fields before completing.",
            "Incomplete Data",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Confirm info
    String info = "Please confirm the Pet information:\n\n"
        + " name: " + name.getText() + "\n"
        + "Species: " + species.getText() + "\n"
        + "Breed: " + breed.getText() + "\n"
        + "Date of Death: " + date_of_death.getText() + "\n"
        + "Pet Owner ID: " + pet_owner_id.getText();

    int confirm = JOptionPane.showConfirmDialog(this,
        info,
        "Confirm Pet Information",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    // Insert into Pet table
    try {
        Connection conn = config.getConnection();
        String sql = "INSERT INTO Pet (name, species, breed, date_of_death, pet_owner_id) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, name.getText());
        pst.setString(2, species.getText());
        pst.setString(3, breed.getText());
        pst.setString(4, date_of_death.getText());
        pst.setInt(5, Integer.parseInt(pet_owner_id.getText()));

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Pet added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadNextPetID(); // ✅ Reload next Pet ID
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add Pet.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving Pet info to database: " + e.getMessage());
    }
    }//GEN-LAST:event_completeActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_idActionPerformed

    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void speciesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_speciesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_speciesActionPerformed

    private void breedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_breedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_breedActionPerformed

    private void date_of_deathActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_deathActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_deathActionPerformed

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
            java.util.logging.Logger.getLogger(PetADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PetADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PetADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PetADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PetADD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JTextField breed;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField date_of_death;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField name;
    private javax.swing.JLabel name12;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JLabel serviceid;
    private javax.swing.JTextField species;
    private javax.swing.JLabel species12;
    // End of variables declaration//GEN-END:variables
}
