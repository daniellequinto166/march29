
package admindashboard;

import config.session;
import javax.swing.JOptionPane;  
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

public class PlotADD extends javax.swing.JFrame {

 
    public PlotADD() {
        initComponents();
          plot_id.setEditable(false);  // User cannot edit Plot ID
        loadNextPlotID();     
    }

   private void clearFields() {
    section.setSelectedIndex(0); // Reset to first option
    row.setSelectedIndex(0);
    plot_number.setSelectedIndex(0);
    pet_owner_id.setText("");
    pet_id.setText("");
    service_id.setText("");
}
   
   
     private void loadNextPlotID() {
        try {
            Connection conn = config.getConnection();
            String sql = "SELECT MAX(plot_id) AS last_id FROM Plot";
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            int nextID = 1; // Default if no rows exist
            if (rs.next()) {
                nextID = rs.getInt("last_id") + 1;
            }
            
            plot_id.setText(String.valueOf(nextID));
            
            rs.close();
            pst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating Plot ID: " + e.getMessage());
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
        plotid = new javax.swing.JLabel();
        pet_id = new javax.swing.JTextField();
        plotnumber = new javax.swing.JLabel();
        petid123 = new javax.swing.JLabel();
        row12 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        plot_id = new javax.swing.JTextField();
        section12 = new javax.swing.JLabel();
        petowner123 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        serviceid123 = new javax.swing.JLabel();
        service_id = new javax.swing.JTextField();
        section = new javax.swing.JComboBox<>();
        row = new javax.swing.JComboBox<>();
        plot_number = new javax.swing.JComboBox<>();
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

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 810));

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

        plotid.setBackground(new java.awt.Color(102, 51, 0));
        plotid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        plotid.setForeground(new java.awt.Color(255, 255, 255));
        plotid.setText("Plot  ID :");
        jPanel3.add(plotid, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, 80, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, 270, 40));

        plotnumber.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        plotnumber.setForeground(new java.awt.Color(255, 255, 255));
        plotnumber.setText("Plot Number :");
        jPanel3.add(plotnumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 240, -1, 40));

        petid123.setBackground(new java.awt.Color(102, 51, 0));
        petid123.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        petid123.setForeground(new java.awt.Color(255, 255, 255));
        petid123.setText("Pet ID  :");
        jPanel3.add(petid123, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 360, -1, 40));

        row12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        row12.setForeground(new java.awt.Color(255, 255, 255));
        row12.setText("Row :");
        jPanel3.add(row12, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, -1, 40));

        cancel1.setBackground(new java.awt.Color(102, 51, 0));
        cancel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel1.setForeground(new java.awt.Color(255, 255, 255));
        cancel1.setText("Cancel");
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 520, 160, 40));

        complete.setBackground(new java.awt.Color(102, 51, 0));
        complete.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete.setForeground(new java.awt.Color(255, 255, 255));
        complete.setText("Complete");
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel3.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 520, 160, 40));

        plot_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_idActionPerformed(evt);
            }
        });
        jPanel3.add(plot_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 60, 270, 40));

        section12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        section12.setForeground(new java.awt.Color(255, 255, 255));
        section12.setText(" Section :");
        jPanel3.add(section12, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, -1, 40));

        petowner123.setBackground(new java.awt.Color(102, 51, 0));
        petowner123.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        petowner123.setForeground(new java.awt.Color(255, 255, 255));
        petowner123.setText("PetOwner ID :");
        jPanel3.add(petowner123, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 300, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 270, 40));

        serviceid123.setBackground(new java.awt.Color(102, 51, 0));
        serviceid123.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid123.setForeground(new java.awt.Color(255, 255, 255));
        serviceid123.setText("Service ID  :");
        jPanel3.add(serviceid123, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 420, -1, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 420, 270, 40));

        section.setBackground(new java.awt.Color(102, 51, 0));
        section.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        section.setForeground(new java.awt.Color(255, 255, 255));
        section.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Section A ", "Section B", "Section C", "Section D", "Section E ", "Section F ", "Section G ", "Section H ", "Section  I" }));
        section.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sectionActionPerformed(evt);
            }
        });
        jPanel3.add(section, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 120, 270, 40));

        row.setBackground(new java.awt.Color(102, 51, 0));
        row.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        row.setForeground(new java.awt.Color(255, 255, 255));
        row.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Row 1", " Row 2 ", " Row 3", " Row 4", " Row 5", " Row 6", " Row 7", " Row 8", " Row 9", " Row 10" }));
        row.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rowActionPerformed(evt);
            }
        });
        jPanel3.add(row, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 270, 40));

        plot_number.setBackground(new java.awt.Color(102, 51, 0));
        plot_number.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        plot_number.setForeground(new java.awt.Color(255, 255, 255));
        plot_number.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Plot 1", " Plot 2", " Plot 3", " Plot 4", " Plot 5", " Plot 6", " Plot 7", " Plot 8", " Plot 9", " Plot10" }));
        plot_number.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_numberActionPerformed(evt);
            }
        });
        jPanel3.add(plot_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 240, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 210, 830, 590));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 70, 70));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ADD PLOT");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 180, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1100, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 810, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
        PlotAdmin back = new PlotAdmin();
        back.setVisible(true);
        back.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_idActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
       int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to cancel?",
        "Confirm Cancel",
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        clearFields();
        loadNextPlotID(); // Replace with your method to get next Plot ID
    }
    }//GEN-LAST:event_cancel1ActionPerformed

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed
        // 1️⃣ Validate all fields
   if (section.getSelectedItem() == null ||
        row.getSelectedItem() == null ||
        plot_number.getSelectedItem() == null ||
        pet_owner_id.getText().trim().isEmpty() ||
        pet_id.getText().trim().isEmpty() ||
        service_id.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Please fill in all fields before completing.",
            "Incomplete Data",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Confirm info
    String info = "Please confirm the Plot information:\n\n"
        + "Plot ID: " + plot_id.getText() + "\n"
        + "Section: " + section.getSelectedItem().toString() + "\n"
        + "Row: " + row.getSelectedItem().toString() + "\n"
        + "Plot Number: " + plot_number.getSelectedItem().toString() + "\n"
        + "Pet Owner ID: " + pet_owner_id.getText() + "\n"
        + "Pet ID: " + pet_id.getText() + "\n"
        + "Service ID: " + service_id.getText();

    int confirm = JOptionPane.showConfirmDialog(this,
        info,
        "Confirm Plot Information",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    // Insert into Plot table
    try {
        Connection conn = config.getConnection();
        String sql = "INSERT INTO Plot (plot_id, section, row, plot_number, pet_owner_id, pet_id, service_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setInt(1, Integer.parseInt(plot_id.getText()));
        pst.setString(2, section.getSelectedItem().toString());
        pst.setString(3, row.getSelectedItem().toString());
        pst.setString(4, plot_number.getSelectedItem().toString());
        pst.setInt(5, Integer.parseInt(pet_owner_id.getText()));
        pst.setInt(6, Integer.parseInt(pet_id.getText()));
        pst.setInt(7, Integer.parseInt(service_id.getText()));

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Plot added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
            loadNextPlotID(); // Reload next ID
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add Plot.", "Error", JOptionPane.ERROR_MESSAGE);
        }

        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error saving Plot info to database: " + e.getMessage());
    }
    }//GEN-LAST:event_completeActionPerformed

    private void plot_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plot_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_plot_idActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_idActionPerformed

    private void sectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sectionActionPerformed
        String sectionValue = section.getSelectedItem().toString();

        JOptionPane.showMessageDialog(this,
            "Section selected: " + sectionValue,
            "Info",
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_sectionActionPerformed

    private void rowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rowActionPerformed
        String rowValue = row.getSelectedItem().toString();

        JOptionPane.showMessageDialog(this,
            "Row selected: " + rowValue,
            "Info",
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_rowActionPerformed

    private void plot_numberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plot_numberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_plot_numberActionPerformed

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
            java.util.logging.Logger.getLogger(PlotADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlotADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlotADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlotADD.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlotADD().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel petid123;
    private javax.swing.JLabel petowner123;
    private javax.swing.JTextField plot_id;
    private javax.swing.JComboBox<String> plot_number;
    private javax.swing.JLabel plotid;
    private javax.swing.JLabel plotnumber;
    private javax.swing.JComboBox<String> row;
    private javax.swing.JLabel row12;
    private javax.swing.JComboBox<String> section;
    private javax.swing.JLabel section12;
    private javax.swing.JTextField service_id;
    private javax.swing.JLabel serviceid123;
    // End of variables declaration//GEN-END:variables
}
