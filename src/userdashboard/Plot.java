
package userdashboard;


import config.config;
import config.session;
import config.usersession;
import javax.swing.JOptionPane;  
import userdashboard.PetOwner;
import userdashboard.Service;
import userdashboard.UserProfile;
import userdashboard.Pet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Plot extends javax.swing.JFrame {

   
    public Plot() {
        initComponents();
         generatePlotId();
         plot_id.setEditable(false);
         
         plot_number.setModel(new javax.swing.DefaultComboBoxModel<>(
    new String[] { "Plot 1", "Plot 2", "Plot 3", "Plot 4", "Plot 5",
                   "Plot 6", "Plot 7", "Plot 8", "Plot 9", "Plot 10" }
));

section.setModel(new javax.swing.DefaultComboBoxModel<>(
    new String[] { "Section A", "Section B", "Section C", "Section D",
                   "Section E", "Section F", "Section G", "Section H", "Section I" }
));

row.setModel(new javax.swing.DefaultComboBoxModel<>(
    new String[] { "Row 1", "Row 2", "Row 3", "Row 4", "Row 5",
                   "Row 6", "Row 7", "Row 8", "Row 9", "Row 10" }
));
         
    }
    
    private void clearFields() {
    section.setSelectedIndex(0);
    row.setSelectedIndex(0);
    plot_number.setSelectedIndex(0);
    pet_owner_id.setText("");
    pet_id.setText("");
}
    
    
   private void generatePlotId() {
    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT plot_id FROM Plot ORDER BY plot_id DESC LIMIT 1");
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            int num = Integer.parseInt(rs.getString("plot_id"));
            num++;
            plot_id.setText(String.format("%03d", num));
        } else {
            plot_id.setText("001");
        }

    } catch (Exception e) {
        e.printStackTrace();
        plot_id.setText("001");
    }

}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Home2 = new javax.swing.JButton();
        Pet2 = new javax.swing.JButton();
        Service2 = new javax.swing.JButton();
        Plot2 = new javax.swing.JButton();
        Settings2 = new javax.swing.JButton();
        Acoount4 = new javax.swing.JButton();
        Petowner4 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        PET3 = new javax.swing.JLabel();
        ADD3 = new javax.swing.JButton();
        UPDATE4 = new javax.swing.JButton();
        DELETE4 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        plot_id = new javax.swing.JTextField();
        sectionandrow = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        plot_number = new javax.swing.JComboBox<>();
        sectionandrow1 = new javax.swing.JLabel();
        section = new javax.swing.JComboBox<>();
        row = new javax.swing.JComboBox<>();
        cancel4 = new javax.swing.JButton();
        complete3 = new javax.swing.JButton();
        serviceid4 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        pet_id4 = new javax.swing.JLabel();
        pet_id = new javax.swing.JTextField();
        service_id4 = new javax.swing.JLabel();
        service_id = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        Home2.setBackground(new java.awt.Color(102, 51, 0));
        Home2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Home2.setForeground(new java.awt.Color(255, 255, 255));
        Home2.setText("HOME");
        Home2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home2ActionPerformed(evt);
            }
        });
        jPanel2.add(Home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 210, 50));

        Pet2.setBackground(new java.awt.Color(102, 51, 0));
        Pet2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Pet2.setForeground(new java.awt.Color(255, 255, 255));
        Pet2.setText("PET");
        Pet2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Pet2ActionPerformed(evt);
            }
        });
        jPanel2.add(Pet2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, 210, 50));

        Service2.setBackground(new java.awt.Color(102, 51, 0));
        Service2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Service2.setForeground(new java.awt.Color(255, 255, 255));
        Service2.setText("SERVICE");
        Service2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Service2ActionPerformed(evt);
            }
        });
        jPanel2.add(Service2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 210, 50));

        Plot2.setBackground(new java.awt.Color(102, 51, 0));
        Plot2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Plot2.setForeground(new java.awt.Color(255, 255, 255));
        Plot2.setText("PLOT");
        Plot2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Plot2ActionPerformed(evt);
            }
        });
        jPanel2.add(Plot2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 210, 50));

        Settings2.setBackground(new java.awt.Color(102, 51, 0));
        Settings2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Settings2.setForeground(new java.awt.Color(255, 255, 255));
        Settings2.setText("SETTINGS");
        Settings2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Settings2ActionPerformed(evt);
            }
        });
        jPanel2.add(Settings2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, 210, 50));

        Acoount4.setBackground(new java.awt.Color(102, 51, 0));
        Acoount4.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount4.setForeground(new java.awt.Color(255, 255, 255));
        Acoount4.setText("ACCOUNT");
        Acoount4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Acoount4ActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 210, 50));

        Petowner4.setBackground(new java.awt.Color(102, 51, 0));
        Petowner4.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner4.setForeground(new java.awt.Color(255, 255, 255));
        Petowner4.setText("PET OWNER");
        Petowner4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Petowner4ActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PET3.setBackground(new java.awt.Color(102, 51, 0));
        PET3.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        PET3.setForeground(new java.awt.Color(255, 255, 255));
        PET3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET3.setText(" PLOT");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 60, 300, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 170));

        ADD3.setBackground(new java.awt.Color(102, 51, 0));
        ADD3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD3.setForeground(new java.awt.Color(255, 255, 255));
        ADD3.setText("ADD");
        ADD3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD3ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 130, 40));

        UPDATE4.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE4.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE4.setText("UPDATE");
        UPDATE4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE4ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE4, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE4.setBackground(new java.awt.Color(102, 51, 0));
        DELETE4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE4.setForeground(new java.awt.Color(255, 255, 255));
        DELETE4.setText("DELETE");
        DELETE4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE4ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE4, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));
        jPanel1.add(SEARCHBAR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 180, 260, 40));

        SEARCH1.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SEARCH1.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH1.setText("SEARCH");
        SEARCH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCH1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCH1, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 180, 150, 40));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Plot ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 40, -1, 40));

        plot_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_idActionPerformed(evt);
            }
        });
        jPanel3.add(plot_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, 270, 40));

        sectionandrow.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow.setText("Available Row :");
        jPanel3.add(sectionandrow, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 160, 130, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("Plot number :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 220, 120, 40));

        plot_number.setBackground(new java.awt.Color(102, 51, 0));
        plot_number.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        plot_number.setForeground(new java.awt.Color(255, 255, 255));
        plot_number.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Plot 1", " Plot 2", " Plot 3", " Plot 4", " Plot 5", " Plot 6", " Plot 7", " Plot 8", " Plot 9", " Plot10" }));
        plot_number.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                plot_numberActionPerformed(evt);
            }
        });
        jPanel3.add(plot_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 220, 270, 40));

        sectionandrow1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow1.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow1.setText("Available Section :");
        jPanel3.add(sectionandrow1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, -1, 40));

        section.setBackground(new java.awt.Color(102, 51, 0));
        section.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        section.setForeground(new java.awt.Color(255, 255, 255));
        section.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Section A ", "Section B", "Section C", "Section D", "Section E ", "Section F ", "Section G ", "Section H ", "Section  I" }));
        section.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sectionActionPerformed(evt);
            }
        });
        jPanel3.add(section, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 270, 40));

        row.setBackground(new java.awt.Color(102, 51, 0));
        row.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        row.setForeground(new java.awt.Color(255, 255, 255));
        row.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " Row 1", " Row 2 ", " Row 3", " Row 4", " Row 5", " Row 6", " Row 7", " Row 8", " Row 9", " Row 10" }));
        row.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rowActionPerformed(evt);
            }
        });
        jPanel3.add(row, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 160, 270, 40));

        cancel4.setBackground(new java.awt.Color(102, 51, 0));
        cancel4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel4.setForeground(new java.awt.Color(255, 255, 255));
        cancel4.setText("Cancel");
        cancel4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel4ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 450, 160, 40));

        complete3.setBackground(new java.awt.Color(102, 51, 0));
        complete3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete3.setForeground(new java.awt.Color(255, 255, 255));
        complete3.setText("Complete");
        complete3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                complete3ActionPerformed(evt);
            }
        });
        jPanel3.add(complete3, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 450, 160, 40));

        serviceid4.setBackground(new java.awt.Color(102, 51, 0));
        serviceid4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid4.setForeground(new java.awt.Color(255, 255, 255));
        serviceid4.setText("Pet Owner ID :");
        jPanel3.add(serviceid4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 130, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 280, 270, 40));

        pet_id4.setBackground(new java.awt.Color(102, 51, 0));
        pet_id4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        pet_id4.setForeground(new java.awt.Color(255, 255, 255));
        pet_id4.setText("Pet ID :");
        jPanel3.add(pet_id4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 330, 70, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 330, 270, 40));

        service_id4.setBackground(new java.awt.Color(102, 51, 0));
        service_id4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        service_id4.setForeground(new java.awt.Color(255, 255, 255));
        service_id4.setText("Service ID :");
        jPanel3.add(service_id4, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 380, -1, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 380, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, 830, 510));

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

    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
     Home h = new Home();
    h.setVisible(true);
    h.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Home2ActionPerformed

    private void Pet2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pet2ActionPerformed
      JOptionPane.showMessageDialog(this, "Navigating to Pet");
        Pet petPage = new Pet();
        petPage.setVisible(true);
        petPage.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_Pet2ActionPerformed

    private void Service2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Service2ActionPerformed
              JOptionPane.showMessageDialog(this, "Navigating to Service");
        Service servicePage = new Service();
        servicePage.setVisible(true);
        servicePage.setLocationRelativeTo(null);
        this.dispose();

    }//GEN-LAST:event_Service2ActionPerformed

    private void Settings2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settings2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settings2ActionPerformed

    private void Acoount4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acoount4ActionPerformed
        System.out.println("Current user: " + session.username);

        if (session.username == null || session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        UserProfile profile = new UserProfile();
        profile.setVisible(true);
        profile.setLocationRelativeTo(null);

        this.dispose();
    }//GEN-LAST:event_Acoount4ActionPerformed

    private void ADD3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD3ActionPerformed
   String owner = pet_owner_id.getText().trim();
    String pet = pet_id.getText().trim();
    String service = service_id.getText().trim();

    if (owner.isEmpty() || pet.isEmpty() || service.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all required fields!");
        return;
    }

    try (Connection conn = config.getConnection()) {

        // Include status in SQL and set all 8 values
        String sql = "INSERT INTO Plot (plot_id, section, `row`, plot_number, pet_owner_id, pet_id, service_id, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, plot_id.getText());
        pst.setString(2, section.getSelectedItem().toString());
        pst.setString(3, row.getSelectedItem().toString());
        pst.setString(4, plot_number.getSelectedItem().toString());
        pst.setString(5, owner);
        pst.setString(6, pet);
        pst.setString(7, service);
        pst.setString(8, "Available"); // default status

        int result = pst.executeUpdate();

        if (result > 0) {
            JOptionPane.showMessageDialog(this, "✅ Plot Saved Successfully!");
            clearFields();
            generatePlotId();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Failed to Save!");
        }

    } catch (Exception e) {
        e.printStackTrace(); // VERY IMPORTANT
        JOptionPane.showMessageDialog(this, "ERROR: " + e.getMessage());
    }
    }//GEN-LAST:event_ADD3ActionPerformed

    private void UPDATE4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE4ActionPerformed
       if (plot_id.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Search plot first!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to update this plot?",
        "Confirm Update",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "UPDATE Plot SET section=?, `row`=?, plot_number=?, pet_owner_id=?, pet_id=?, service_id=? WHERE plot_id=?")) {

        pst.setString(1, section.getSelectedItem().toString().trim());
        pst.setString(2, row.getSelectedItem().toString().trim());
        pst.setString(3, plot_number.getSelectedItem().toString().trim());
        pst.setString(4, pet_owner_id.getText());
        pst.setString(5, pet_id.getText());
        pst.setString(6, service_id.getText());
        pst.setString(7, plot_id.getText());

        int updated = pst.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Plot updated!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Update failed!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_UPDATE4ActionPerformed

    private void DELETE4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE4ActionPerformed
       if (plot_id.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Search plot first!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to delete this plot?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "DELETE FROM Plot WHERE plot_id=?")) {

        pst.setString(1, plot_id.getText());
        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Plot deleted!");
        generatePlotId();
        clearFields();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_DELETE4ActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
      String id = SEARCHBAR1.getText().trim();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Plot ID!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "SELECT * FROM Plot WHERE plot_id=?")) {

        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            plot_id.setText(rs.getString("plot_id"));
            section.setSelectedItem(rs.getString("section").trim());
            row.setSelectedItem(rs.getString("row").trim());
            plot_number.setSelectedItem(rs.getString("plot_number").trim());
            pet_owner_id.setText(rs.getString("pet_owner_id"));
            pet_id.setText(rs.getString("pet_id"));
            service_id.setText(rs.getString("service_id"));

            JOptionPane.showMessageDialog(this, "Plot loaded successfully!");

        } else {
            JOptionPane.showMessageDialog(this, "No record found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void plot_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plot_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_plot_idActionPerformed

    private void plot_numberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_plot_numberActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_plot_numberActionPerformed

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

    private void cancel4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel4ActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to cancel?",
        "Confirm Cancel",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        clearFields();
    }
    }//GEN-LAST:event_cancel4ActionPerformed

    private void complete3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_complete3ActionPerformed
     String summary =
        "Plot Summary:\n" +
        "Plot ID: " + plot_id.getText() + "\n" +
        "Section: " + section.getSelectedItem() + "\n" +
        "Row: " + row.getSelectedItem() + "\n" +
        "Plot Number: " + plot_number.getSelectedItem() + "\n\n" +
        "Owner ID: " + pet_owner_id.getText() + "\n" +
        "Pet ID: " + pet_id.getText() + "\n" +
        "Service ID: " + service_id.getText();

    JOptionPane.showMessageDialog(this,
        summary,
        "Plot Confirmation",
        JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_complete3ActionPerformed

    private void Petowner4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner4ActionPerformed
     JOptionPane.showMessageDialog(this, "Navigating to Pet Owner");
        PetOwner petOwnerPage = new PetOwner();
        petOwnerPage.setVisible(true);
        petOwnerPage.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_Petowner4ActionPerformed

    private void Plot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Plot2ActionPerformed
       JOptionPane.showMessageDialog(this, "Already on Plot page");
    }//GEN-LAST:event_Plot2ActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
         String id = pet_owner_id.getText().trim();
    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Pet Owner ID!");
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT firstname, lastname FROM PetOwner WHERE pet_owner_id=?")) {

        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String name = rs.getString("firstname") + " " + rs.getString("lastname");

            int confirm = JOptionPane.showConfirmDialog(this,
                "Pet Owner Found:\nID: " + id + "\nName: " + name + "\nIs this correct?",
                "Confirm Owner",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Owner confirmed!");
            } else {
                pet_owner_id.setText("");
            }

        } else {
            JOptionPane.showMessageDialog(this,
                "Pet Owner ID not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            pet_owner_id.setText("");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
       String id = pet_id.getText().trim();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Pet ID!");
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT pet_id, name FROM Pet WHERE pet_id = ?")) {

        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String petId = rs.getString("pet_id");
            String name = rs.getString("name");

            int confirm = JOptionPane.showConfirmDialog(this,
                "Pet Found:\nPet ID: " + petId + "\nName: " + name + "\nIs this correct?",
                "Confirm Pet",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                pet_id.setText(petId);
                JOptionPane.showMessageDialog(this, "Pet confirmed!");
            } else {
                pet_id.setText("");
            }

        } else {
            JOptionPane.showMessageDialog(this, "No pet found with that ID!");
            pet_id.setText("");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_pet_idActionPerformed

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
      String id = service_id.getText().trim();
    if (id.isEmpty()) return;

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT service_type FROM Service WHERE service_id=?")) {

        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String type = rs.getString("service_type");

            int confirm = JOptionPane.showConfirmDialog(this,
                "Service Found:\n" +
                "Service ID: " + id + "\n" +
                "Service Type: " + type + "\n\n" +
                "Is this correct?",
                "Confirm Service",
                JOptionPane.YES_NO_OPTION);

            if (confirm != JOptionPane.YES_OPTION) {
                service_id.setText("");
            }

        } else {
            JOptionPane.showMessageDialog(this,
                "Service ID not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            service_id.setText("");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_service_idActionPerformed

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
            java.util.logging.Logger.getLogger(Plot.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Plot.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Plot.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Plot.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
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
    private javax.swing.JButton ADD3;
    private javax.swing.JButton Acoount4;
    private javax.swing.JButton DELETE4;
    private javax.swing.JButton Home2;
    private javax.swing.JLabel PET3;
    private javax.swing.JButton Pet2;
    private javax.swing.JButton Petowner4;
    private javax.swing.JButton Plot2;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton Service2;
    private javax.swing.JButton Settings2;
    private javax.swing.JButton UPDATE4;
    private javax.swing.JLabel breed1;
    private javax.swing.JButton cancel4;
    private javax.swing.JButton complete3;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField pet_id;
    private javax.swing.JLabel pet_id4;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JTextField plot_id;
    private javax.swing.JComboBox<String> plot_number;
    private javax.swing.JComboBox<String> row;
    private javax.swing.JComboBox<String> section;
    private javax.swing.JLabel sectionandrow;
    private javax.swing.JLabel sectionandrow1;
    private javax.swing.JTextField service_id;
    private javax.swing.JLabel service_id4;
    private javax.swing.JLabel serviceid;
    private javax.swing.JLabel serviceid4;
    // End of variables declaration//GEN-END:variables
}
