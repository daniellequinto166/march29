
package admindashboard;


import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import admindashboard.PlotAdmin;




public class PlotUPDATE extends javax.swing.JFrame {


    public PlotUPDATE() {
        initComponents();
        
        
        plot_number.setRenderer(new javax.swing.DefaultListCellRenderer() {
    @Override
    public java.awt.Component getListCellRendererComponent(
            javax.swing.JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus) {

        java.awt.Component c = super.getListCellRendererComponent(
                list, value, index, isSelected, cellHasFocus);

        String item = value.toString();

        if (item.contains("Taken")) {
            c.setForeground(java.awt.Color.GRAY); // blur effect
        } else {
            c.setForeground(java.awt.Color.BLACK);
        }

        return c;
    }
});
    }
    
    private void clearFields() {
    plot_id.setText("");
   section.setSelectedIndex(0); // Reset to first option
    row.setSelectedIndex(0);
    plot_number.setSelectedIndex(0);
    pet_owner_id.setText("");
    service_id.setText("");
}
    
    private void loadPlotData() {
      try {
        Connection conn = config.getConnection();

        String sql = "SELECT * FROM plot WHERE plot_id=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, Integer.parseInt(plot_id.getText()));

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            section.setSelectedItem(rs.getString("section"));
            row.setSelectedItem(rs.getString("row"));
            plot_number.setSelectedItem(rs.getString("plot_number"));
            pet_owner_id.setText(rs.getString("pet_owner_id"));
            service_id.setText(rs.getString("service_id"));
        } else {
            JOptionPane.showMessageDialog(this, "Plot not found!");
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
}
    
    private boolean isPlotTaken(String sectionVal, String rowVal, String plotVal) {
    boolean taken = false;

    try {
        Connection conn = config.getConnection();

        String sql = "SELECT * FROM plot WHERE section=? AND row=? AND plot_number=?";
        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, sectionVal);
        pst.setString(2, rowVal);
        pst.setString(3, plotVal);

        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            taken = true;
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return taken;
}
    
    
    private void updatePlotAvailability() {
    String selectedSection = section.getSelectedItem().toString();
    String selectedRow = row.getSelectedItem().toString();

    plot_number.removeAllItems();

    for (int i = 1; i <= 10; i++) {
        String plotVal = "Plot " + i;

        if (isPlotTaken(selectedSection, selectedRow, plotVal)) {
            plot_number.addItem(plotVal + " (Taken)");
        } else {
            plot_number.addItem(plotVal);
        }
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
        service_id = new javax.swing.JTextField();
        sectionandrow = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        species12 = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        plot_id = new javax.swing.JTextField();
        name12 = new javax.swing.JLabel();
        breed2 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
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

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, 100));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Plot  ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 90, 80, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 390, 270, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Plot Number :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 270, 120, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("Service ID :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 390, -1, 40));

        species12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        species12.setForeground(new java.awt.Color(255, 255, 255));
        species12.setText("Row :");
        jPanel3.add(species12, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 210, -1, 40));

        cancel1.setBackground(new java.awt.Color(102, 51, 0));
        cancel1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel1.setForeground(new java.awt.Color(255, 255, 255));
        cancel1.setText("Cancel");
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 480, 160, 40));

        complete.setBackground(new java.awt.Color(102, 51, 0));
        complete.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete.setForeground(new java.awt.Color(255, 255, 255));
        complete.setText("Complete");
        complete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                completeActionPerformed(evt);
            }
        });
        jPanel3.add(complete, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 480, 160, 40));

        plot_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_idActionPerformed(evt);
            }
        });
        jPanel3.add(plot_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 90, 270, 40));

        name12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        name12.setForeground(new java.awt.Color(255, 255, 255));
        name12.setText(" Section :");
        jPanel3.add(name12, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 150, 80, 40));

        breed2.setBackground(new java.awt.Color(102, 51, 0));
        breed2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed2.setForeground(new java.awt.Color(255, 255, 255));
        breed2.setText("PetOwner ID  :");
        jPanel3.add(breed2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 330, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 330, 270, 40));

        section.setBackground(new java.awt.Color(102, 51, 0));
        section.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        section.setForeground(new java.awt.Color(255, 255, 255));
        section.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Section A ", "Section B", "Section C", "Section D", "Section E ", "Section F ", "Section G ", "Section H ", "Section  I" }));
        section.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sectionActionPerformed(evt);
            }
        });
        jPanel3.add(section, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, 270, 40));

        row.setBackground(new java.awt.Color(102, 51, 0));
        row.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        row.setForeground(new java.awt.Color(255, 255, 255));
        row.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Row 1", " Row 2 ", " Row 3", " Row 4", " Row 5", " Row 6", " Row 7", " Row 8", " Row 9", " Row 10" }));
        row.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rowActionPerformed(evt);
            }
        });
        jPanel3.add(row, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 210, 270, 40));

        plot_number.setBackground(new java.awt.Color(102, 51, 0));
        plot_number.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        plot_number.setForeground(new java.awt.Color(255, 255, 255));
        plot_number.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Plot 1", " Plot 2", " Plot 3", " Plot 4", " Plot 5", " Plot 6", " Plot 7", " Plot 8", " Plot 9", " Plot10" }));
        plot_number.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_numberActionPerformed(evt);
            }
        });
        jPanel3.add(plot_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 270, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 210, 840, 590));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 110, 70, 70));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 51, 0));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("UPDATE PET");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 230, 70));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1112, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1112, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 816, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 816, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BACKMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BACKMouseClicked
         PlotAdmin back = new PlotAdmin();
    back.setVisible(true);
    back.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_BACKMouseClicked

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_idActionPerformed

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
        // 1️⃣ Validate all fields
     if (plot_id.getText().trim().isEmpty() ||
    section.getSelectedItem() == null ||
    row.getSelectedItem() == null ||
    plot_number.getSelectedItem() == null ||
    pet_owner_id.getText().trim().isEmpty() ||
    service_id.getText().trim().isEmpty()) {
    
    JOptionPane.showMessageDialog(this, "Please fill in all fields.");
    return;
}
     
     String selectedPlot = plot_number.getSelectedItem().toString();

if (selectedPlot.contains("Taken")) {
    JOptionPane.showMessageDialog(this, "This plot is already taken!");
    return;
}

        try {
            Connection con = config.getConnection();
        String sql = "UPDATE plot SET section=?, row=?, plot_number=?, pet_owner_id=?, service_id=? WHERE plot_id=?";
PreparedStatement pst = con.prepareStatement(sql);

pst.setString(1, section.getSelectedItem().toString());
pst.setString(2, row.getSelectedItem().toString());
pst.setString(3, plot_number.getSelectedItem().toString());
pst.setInt(4, Integer.parseInt(pet_owner_id.getText()));
pst.setInt(5, Integer.parseInt(service_id.getText()));
pst.setInt(6, Integer.parseInt(plot_id.getText()));
       

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Pet updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update Pet.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            pst.close();
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating Pet: " + e.getMessage());
        }
    }//GEN-LAST:event_completeActionPerformed

    private void plot_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plot_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_plot_idActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void sectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sectionActionPerformed
         updatePlotAvailability();
    }//GEN-LAST:event_sectionActionPerformed

    private void rowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rowActionPerformed
        updatePlotAvailability();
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
            java.util.logging.Logger.getLogger(PlotUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlotUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlotUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlotUPDATE.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlotUPDATE().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BACK;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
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
    private javax.swing.JLabel name12;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JTextField plot_id;
    private javax.swing.JComboBox<String> plot_number;
    private javax.swing.JComboBox<String> row;
    private javax.swing.JComboBox<String> section;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JTextField service_id;
    private javax.swing.JLabel serviceid;
    private javax.swing.JLabel species12;
    // End of variables declaration//GEN-END:variables
}
