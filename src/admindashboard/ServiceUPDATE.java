
package admindashboard;


import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import admindashboard.ServiceAdmin;




 
public class ServiceUPDATE extends javax.swing.JFrame {

  
    public ServiceUPDATE() {
        initComponents();
        service_id.setEditable(false);
            clearFields();
    }

  private void clearFields() {
   service_id.setText("");
    service_type.setSelectedIndex(0); // Reset combo box
    date_of_service.setText("");
    cost.setText("");
    pet_id.setText("");
    pet_owner_id.setText("");
    payment_method.setSelectedIndex(0); // Reset combo box
    payment_amount.setText("");
    change_amount.setText("");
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
        change_amount = new javax.swing.JTextField();
        sectionandrow = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        species12 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        service_id = new javax.swing.JTextField();
        servicetype = new javax.swing.JLabel();
        date_of_service = new javax.swing.JTextField();
        cost = new javax.swing.JTextField();
        breed2 = new javax.swing.JLabel();
        pet_id = new javax.swing.JTextField();
        breed3 = new javax.swing.JLabel();
        breed4 = new javax.swing.JLabel();
        breed5 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        payment_amount = new javax.swing.JTextField();
        service_type = new javax.swing.JComboBox<>();
        payment_method = new javax.swing.JComboBox<>();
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

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 790));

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

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, 100));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Service  ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 30, -1, 40));

        change_amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                change_amountActionPerformed(evt);
            }
        });
        jPanel3.add(change_amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 430, 270, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Cost :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 180, 50, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("change_amount  :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(172, 430, 160, 40));

        species12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        species12.setForeground(new java.awt.Color(255, 255, 255));
        species12.setText("Date of service :");
        jPanel3.add(species12, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 130, -1, 40));

        cancel1.setBackground(new java.awt.Color(102, 51, 0));
        cancel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel1.setForeground(new java.awt.Color(255, 255, 255));
        cancel1.setText("Cancel");
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 510, 160, 40));

        complete.setBackground(new java.awt.Color(102, 51, 0));
        complete.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete.setForeground(new java.awt.Color(255, 255, 255));
        complete.setText("Complete");
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel3.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 510, 160, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 30, 270, 40));

        servicetype.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        servicetype.setForeground(new java.awt.Color(255, 255, 255));
        servicetype.setText("Service Type :");
        jPanel3.add(servicetype, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 80, 120, 40));

        date_of_service.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_serviceActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_service, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 130, 270, 40));

        cost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                costActionPerformed(evt);
            }
        });
        jPanel3.add(cost, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 180, 270, 40));

        breed2.setBackground(new java.awt.Color(102, 51, 0));
        breed2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed2.setForeground(new java.awt.Color(255, 255, 255));
        breed2.setText("Pet ID  :");
        jPanel3.add(breed2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 230, -1, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 230, 270, 40));

        breed3.setBackground(new java.awt.Color(102, 51, 0));
        breed3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed3.setForeground(new java.awt.Color(255, 255, 255));
        breed3.setText("PetOwner ID  :");
        jPanel3.add(breed3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 280, -1, 40));

        breed4.setBackground(new java.awt.Color(102, 51, 0));
        breed4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed4.setForeground(new java.awt.Color(255, 255, 255));
        breed4.setText("Payment Method :");
        jPanel3.add(breed4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 330, -1, 40));

        breed5.setBackground(new java.awt.Color(102, 51, 0));
        breed5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed5.setForeground(new java.awt.Color(255, 255, 255));
        breed5.setText("payment_amount  :");
        jPanel3.add(breed5, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 380, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 280, 270, 40));

        payment_amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payment_amountActionPerformed(evt);
            }
        });
        jPanel3.add(payment_amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 380, 270, 40));

        service_type.setBackground(new java.awt.Color(255, 204, 204));
        service_type.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        service_type.setForeground(new java.awt.Color(102, 51, 0));
        service_type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " BURIAL ( ₱2,500 )", " CREMATION ( ₱1,000 )" }));
        service_type.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_typeActionPerformed(evt);
            }
        });
        jPanel3.add(service_type, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 80, 270, 40));

        payment_method.setBackground(new java.awt.Color(255, 204, 204));
        payment_method.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        payment_method.setForeground(new java.awt.Color(102, 51, 0));
        payment_method.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1. Cash", "2. GCash", "3. Credit Card", "4. Debit Card" }));
        payment_method.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payment_methodActionPerformed(evt);
            }
        });
        jPanel3.add(payment_method, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 330, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 210, 850, 570));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 70, 70));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("UPDATE PET");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 220, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1110, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 790, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
         ServiceAdmin back = new ServiceAdmin();
        back.setVisible(true);
        back.setLocationRelativeTo(null);
        this.dispose();
    

    }//GEN-LAST:event_BACKMouseClicked

    private void change_amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_change_amountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_change_amountActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
       int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to cancel?",
        "Confirm Cancel",
        JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        clearFields(); // works now
    }
    }//GEN-LAST:event_cancel1ActionPerformed

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed
        // 1️⃣ Validate all fields
     // Validate all fields
      if (service_type.getSelectedItem() == null 
        || date_of_service.getText().trim().isEmpty()
        || cost.getText().trim().isEmpty()
        || pet_id.getText().trim().isEmpty()
        || pet_owner_id.getText().trim().isEmpty()
        || payment_method.getSelectedItem() == null
        || payment_amount.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(this, "Please fill in all fields.");
        return;
    }

    // Confirm info
    String info = "Confirm Service Information:\n\n"
            + "Service Type: " + service_type.getSelectedItem().toString() + "\n"
            + "Date: " + date_of_service.getText() + "\n"
            + "Cost: " + cost.getText() + "\n"
            + "Pet ID: " + pet_id.getText() + "\n"
            + "Owner ID: " + pet_owner_id.getText() + "\n"
            + "Payment Method: " + payment_method.getSelectedItem().toString() + "\n"
            + "Payment Amount: " + payment_amount.getText();

    int confirm = JOptionPane.showConfirmDialog(this, info, "Confirm", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    try {
        Connection conn = config.getConnection();
        String sql = "UPDATE service SET service_type=?, date_of_service=?, cost=?, pet_id=?, pet_owner_id=?, payment_method=?, payment_amount=?, change_amount=? WHERE service_id=?";
        PreparedStatement pst = conn.prepareStatement(sql);

        double costValue = Double.parseDouble(cost.getText());
        double paymentValue = Double.parseDouble(payment_amount.getText());

        if (paymentValue < costValue) {
            JOptionPane.showMessageDialog(this, "Payment is not enough!");
            return;
        }

        double changeValue = paymentValue - costValue;
        change_amount.setText(String.valueOf(changeValue));

        // Set parameters
        pst.setString(1, service_type.getSelectedItem().toString());
        pst.setString(2, date_of_service.getText());
        pst.setDouble(3, costValue);
        pst.setInt(4, Integer.parseInt(pet_id.getText()));
        pst.setInt(5, Integer.parseInt(pet_owner_id.getText()));
        pst.setString(6, payment_method.getSelectedItem().toString());
        pst.setDouble(7, paymentValue);
        pst.setDouble(8, changeValue);
        pst.setInt(9, Integer.parseInt(service_id.getText()));

        int rows = pst.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Service updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update service.");
        }

        pst.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_completeActionPerformed

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_idActionPerformed

    private void date_of_serviceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_serviceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_serviceActionPerformed

    private void costActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_costActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_costActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_idActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void payment_amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payment_amountActionPerformed
       try {
            double costValue = Double.parseDouble(cost.getText());
            double paymentValue = Double.parseDouble(payment_amount.getText());
            double changeValue = paymentValue - costValue;
            change_amount.setText(String.valueOf(changeValue));
        } catch (Exception e) {
            change_amount.setText("");
        }
    }//GEN-LAST:event_payment_amountActionPerformed

    private void service_typeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_typeActionPerformed
    String service = service_type.getSelectedItem().toString();

    if (service.contains("BURIAL")) {
        cost.setText("2500");
    } else if (service.contains("CREMATION")) {
        cost.setText("1000");
    } else {
        cost.setText("");
    }
    }//GEN-LAST:event_service_typeActionPerformed

    private void payment_methodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payment_methodActionPerformed
        String service = service_type.getSelectedItem().toString();

    if (service.contains("BURIAL")) {
        change_amount.setText("2500");
    } else if (service.contains("CREMATION")) {
        change_amount.setText("1000");
    } else {
        change_amount.setText("");
    }

    }//GEN-LAST:event_payment_methodActionPerformed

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
            java.util.logging.Logger.getLogger(ServiceUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ServiceUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ServiceUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ServiceUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ServiceUPDATE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
    private javax.swing.JLabel breed3;
    private javax.swing.JLabel breed4;
    private javax.swing.JLabel breed5;
    private javax.swing.JButton cancel1;
    private javax.swing.JTextField change_amount;
    private javax.swing.JButton complete;
    private javax.swing.JTextField cost;
    private javax.swing.JTextField date_of_service;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField payment_amount;
    private javax.swing.JComboBox<String> payment_method;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JTextField service_id;
    private javax.swing.JComboBox<String> service_type;
    private javax.swing.JLabel serviceid;
    private javax.swing.JLabel servicetype;
    private javax.swing.JLabel species12;
    // End of variables declaration//GEN-END:variables
}
