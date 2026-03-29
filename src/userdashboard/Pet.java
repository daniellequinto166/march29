
package userdashboard;

import config.config;
import config.session;
import javax.swing.JOptionPane;  
import userdashboard.PetOwner;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.UserProfile;
import userdashboard.Pet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Pet extends javax.swing.JFrame {
    
    
   
    private boolean isOwnerValid = false;

    public Pet() {
        initComponents();
         setLocationRelativeTo(null);
        
         
         
        loadNextPetID();
        pet_id.setEditable(false);
        
        pet_owner_id.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
        public void insertUpdate(javax.swing.event.DocumentEvent e) { checkOwner(); }
        public void removeUpdate(javax.swing.event.DocumentEvent e) { checkOwner(); }
        public void changedUpdate(javax.swing.event.DocumentEvent e) { checkOwner(); }
    });
       
    }
    
    private void loadNextPetID() {
     
    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
                 "SELECT pet_id FROM Pet ORDER BY pet_id DESC LIMIT 1");
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            String lastId = rs.getString("pet_id");

            if (lastId != null && !lastId.isEmpty()) {
                int num = Integer.parseInt(lastId); // no substring
                num++;
                pet_id.setText(String.format("%03d", num)); // numbers only
            } else {
                pet_id.setText("001");
            }
        } else {
            pet_id.setText("001");
        }

    } catch (Exception e) {
        pet_id.setText("001");
    }
}
    
   private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {

    if (!isOwnerValid) {
        JOptionPane.showMessageDialog(this,
            "Cannot proceed. Pet Owner ID is invalid!",
            "Validation Error",
            JOptionPane.ERROR_MESSAGE);
        return;  // 🚫 STOP here
    }

    // continue saving pet here
}

    // 1️⃣ Auto-generate next Pet ID
  

    // 2️⃣ Load existing PetOwners into JComboBox
   
 
 private void clearFields() {
      pet_id.setText("");
        name.setText("");
        species.setText("");
        breed.setText("");
        date_of_death.setText("");
        pet_owner_id.setText("");

        loadNextPetID();
    }
 
 private boolean ownerExists(String ownerId) {
      try (Connection conn = config.getConnection();
             PreparedStatement pst = conn.prepareStatement(
                     "SELECT pet_owner_id FROM PetOwner WHERE pet_owner_id = ?")) {

            pst.setString(1, ownerId);
            ResultSet rs = pst.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
}

 private void generatePetId() {
      if (name.getText().isEmpty() ||
            species.getText().isEmpty() ||
            breed.getText().isEmpty() ||
            pet_owner_id.getText().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        if (!ownerExists(pet_owner_id.getText())) {
            JOptionPane.showMessageDialog(this, "Pet Owner ID not found!");
            return;
        }

        try (Connection conn = config.getConnection();
             PreparedStatement pst = conn.prepareStatement(
                     "INSERT INTO Pet (pet_id, name, species, breed, date_of_death, pet_owner_id) VALUES (?, ?, ?, ?, ?, ?)")) {

            pst.setString(1, pet_id.getText());
            pst.setString(2, name.getText());
            pst.setString(3, species.getText());
            pst.setString(4, breed.getText());
            pst.setString(5, date_of_death.getText());
            pst.setString(6, pet_owner_id.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Pet Added Successfully!");
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
 
 private void checkOwner() {
    String ownerId = pet_owner_id.getText().trim();

    if (ownerId.isEmpty()) {
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT firstname, lastname FROM PetOwner WHERE pet_owner_id = ?")) {

        pst.setString(1, ownerId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String ownerName = rs.getString("firstname") + " " + rs.getString("lastname");

            pet_owner_id.setToolTipText(ownerName); // show name on hover

            int confirm = JOptionPane.showConfirmDialog(this,
                "Owner Found: " + ownerName + "\nUse this owner?",
                "Confirm Owner",
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                isOwnerValid = true;
            } else {
                pet_owner_id.setText("");
                isOwnerValid = false;
            }

        } else {
            pet_owner_id.setToolTipText("Not found");
            isOwnerValid = false;
        }

    } catch (Exception e) {
        isOwnerValid = false;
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
        Acoount1 = new javax.swing.JButton();
        Petowner1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        PET3 = new javax.swing.JLabel();
        ADD4 = new javax.swing.JButton();
        UPDATE3 = new javax.swing.JButton();
        DELETE1 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        Breed = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        Species = new javax.swing.JLabel();
        cancel1 = new javax.swing.JButton();
        complete = new javax.swing.JButton();
        pet_id = new javax.swing.JTextField();
        name = new javax.swing.JTextField();
        sectionandrow2 = new javax.swing.JLabel();
        species = new javax.swing.JTextField();
        breed = new javax.swing.JTextField();
        breed2 = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        date_of_death = new javax.swing.JTextField();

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

        Acoount1.setBackground(new java.awt.Color(102, 51, 0));
        Acoount1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount1.setForeground(new java.awt.Color(255, 255, 255));
        Acoount1.setText("ACCOUNT");
        Acoount1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Acoount1ActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 210, 50));

        Petowner1.setBackground(new java.awt.Color(102, 51, 0));
        Petowner1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner1.setForeground(new java.awt.Color(255, 255, 255));
        Petowner1.setText("PET OWNER");
        Petowner1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Petowner1ActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PET3.setBackground(new java.awt.Color(102, 51, 0));
        PET3.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        PET3.setForeground(new java.awt.Color(255, 255, 255));
        PET3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET3.setText("PET ");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 40, 300, 80));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 170));

        ADD4.setBackground(new java.awt.Color(102, 51, 0));
        ADD4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD4.setForeground(new java.awt.Color(255, 255, 255));
        ADD4.setText("ADD");
        ADD4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD4ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD4, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 130, 40));

        UPDATE3.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE3.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE3.setText("UPDATE");
        UPDATE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE3ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE1.setBackground(new java.awt.Color(102, 51, 0));
        DELETE1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE1.setForeground(new java.awt.Color(255, 255, 255));
        DELETE1.setText("DELETE");
        DELETE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE1ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));

        SEARCHBAR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBAR1ActionPerformed(evt);
            }
        });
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
        serviceid.setText("Pet ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 60, 70, 40));

        Breed.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Breed.setForeground(new java.awt.Color(255, 255, 255));
        Breed.setText("Breed :");
        jPanel3.add(Breed, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 240, -1, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("Pet Owner ID  :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 360, -1, 40));

        Species.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Species.setForeground(new java.awt.Color(255, 255, 255));
        Species.setText("Species :");
        jPanel3.add(Species, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, -1, 40));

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

        sectionandrow2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        sectionandrow2.setForeground(new java.awt.Color(255, 255, 255));
        sectionandrow2.setText("Name :");
        jPanel3.add(sectionandrow2, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 120, -1, 40));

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
        breed2.setText("Date of death :");
        jPanel3.add(breed2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 300, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 360, 270, 40));

        date_of_death.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_deathActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_death, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 270, 40));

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
        JOptionPane.showMessageDialog(this,
            "Welcome " + session.username + " to the Home Page!",
            "Home",
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_Home2ActionPerformed

    private void Pet2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pet2ActionPerformed
        Pet p = new Pet();
        p.setVisible(true);
        p.setLocationRelativeTo(null);

        this.dispose();
    }//GEN-LAST:event_Pet2ActionPerformed

    private void Service2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Service2ActionPerformed
        if (!session.petOwnerCompleted) {
        JOptionPane.showMessageDialog(this,
            "Please complete the Pet Owner form first before proceeding to Service.",
            "Step Required",
            JOptionPane.WARNING_MESSAGE);
        return;
    }
    Service s = new Service();
    s.setVisible(true);
    s.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Service2ActionPerformed

    private void Plot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Plot2ActionPerformed
         if (!session.petOwnerCompleted) {
        JOptionPane.showMessageDialog(this,
            "Please complete the Pet Owner form first before proceeding to Plot.",
            "Step Required",
            JOptionPane.WARNING_MESSAGE);
        return;
    }
    Plot p = new Plot();
    p.setVisible(true);
    p.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Plot2ActionPerformed

    private void Settings2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settings2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settings2ActionPerformed

    private void Acoount1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acoount1ActionPerformed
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
    }//GEN-LAST:event_Acoount1ActionPerformed

    private void Petowner1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner1ActionPerformed
    PetOwner po = new PetOwner();
    po.setVisible(true);
    po.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Petowner1ActionPerformed

    private void UPDATE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE3ActionPerformed
     
if (pet_id.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Pet ID is required!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
                 "UPDATE Pet SET name=?, species=?, breed=?, date_of_death=?, pet_owner_id=? WHERE pet_id=?")) {

        pst.setString(1, name.getText().trim());
        pst.setString(2, species.getText().trim());
        pst.setString(3, breed.getText().trim());
        pst.setString(4, date_of_death.getText().trim());
        pst.setString(5, pet_owner_id.getText().trim());
        pst.setString(6, pet_id.getText().trim());

        int updated = pst.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Pet Updated Successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "No record found with that Pet ID!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        e.printStackTrace(); // very important for debugging
    }
    }//GEN-LAST:event_UPDATE3ActionPerformed

    private void DELETE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE1ActionPerformed
        if (pet_id.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Search first!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "DELETE FROM Pet WHERE pet_id=?")) {

        pst.setString(1, pet_id.getText());
        int deleted = pst.executeUpdate();

        if (deleted > 0) {
            JOptionPane.showMessageDialog(this, "Pet Deleted!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "ID not found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_DELETE1ActionPerformed

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
     String keyword = SEARCHBAR1.getText().trim();

        if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter name to search!");
            return;
        }

        try (Connection conn = config.getConnection();
             PreparedStatement pst = conn.prepareStatement(
                     "SELECT * FROM Pet WHERE name LIKE ?")) {

            pst.setString(1, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                pet_id.setText(rs.getString("pet_id"));
                name.setText(rs.getString("name"));
                species.setText(rs.getString("species"));
                breed.setText(rs.getString("breed"));
                date_of_death.setText(rs.getString("date_of_death"));
                pet_owner_id.setText(rs.getString("pet_owner_id"));

                JOptionPane.showMessageDialog(this, "Pet Found!");
            } else {
                JOptionPane.showMessageDialog(this, "No record found!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }

    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void speciesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_speciesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_speciesActionPerformed

    private void breedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_breedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_breedActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
     String ownerId = pet_owner_id.getText().trim();

    if (ownerId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Pet Owner ID!");
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT firstname, lastname FROM PetOwner WHERE pet_owner_id = ?")) {

        pst.setString(1, ownerId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String ownerName = rs.getString("firstname") + " " + rs.getString("lastname");

            JOptionPane.showMessageDialog(this,
                "Owner Name: " + ownerName,
                "Pet Owner Found",
                JOptionPane.INFORMATION_MESSAGE);

        } else {
            JOptionPane.showMessageDialog(this,
                "Pet Owner ID not found!",
                "Invalid ID",
                JOptionPane.ERROR_MESSAGE);

            pet_owner_id.setText("");
            pet_owner_id.requestFocus();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage(),
            "Database Error",
            JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void completeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_completeActionPerformed

    
    if (name.getText().isEmpty() ||
        species.getText().isEmpty() ||
        breed.getText().isEmpty() ||
        pet_owner_id.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Please fill in all fields before completing.");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "INSERT INTO Pet (pet_id, name, species, breed, date_of_death, pet_owner_id) VALUES (?, ?, ?, ?, ?, ?)")) {

        pst.setString(1, pet_id.getText());
        pst.setString(2, name.getText());
        pst.setString(3, species.getText());
        pst.setString(4, breed.getText());

        // date of death (can be empty)
        pst.setString(5, date_of_death.getText());

        // pet_owner_id (use STRING if column is TEXT)
      pst.setInt(6, Integer.parseInt(pet_owner_id.getText()));

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Pet added successfully!");

        clearFields();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error adding Pet: " + e.getMessage());
    }
    }//GEN-LAST:event_completeActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
   JOptionPane.showMessageDialog(this, "Cancel clicked");

    }//GEN-LAST:event_cancel1ActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
       try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT pet_id FROM Pet ORDER BY pet_id DESC LIMIT 1");
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            String lastId = rs.getString("pet_id");

            if (lastId != null && lastId.startsWith("P")) {
                int num = Integer.parseInt(lastId.substring(1));
                num++;
                pet_id.setText(String.format("P%03d", num));
            } else {
                pet_id.setText("P001"); // fallback if format broken
            }

        } else {
            pet_id.setText("P001"); // first record
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error generating ID");
        e.printStackTrace();
    }
    }//GEN-LAST:event_pet_idActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
     String searchId = SEARCHBAR1.getText().trim();

    if (searchId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Pet ID!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "SELECT * FROM Pet WHERE pet_id=?")) {

        pst.setString(1, searchId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            pet_id.setText(rs.getString("pet_id"));
            name.setText(rs.getString("name"));
            species.setText(rs.getString("species"));
            breed.setText(rs.getString("breed"));
            date_of_death.setText(rs.getString("date_of_death"));
            pet_owner_id.setText(rs.getString("pet_owner_id"));

            JOptionPane.showMessageDialog(this, "Pet Found!");
        } else {
            JOptionPane.showMessageDialog(this, "No record found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void ADD4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD4ActionPerformed
    if (name.getText().isEmpty() ||
        species.getText().isEmpty() ||
        breed.getText().isEmpty() ||
        pet_owner_id.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this, "Please fill all fields!");
        return;
    }

    if (!ownerExists(pet_owner_id.getText())) {
        JOptionPane.showMessageDialog(this, "Pet Owner ID not found!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "INSERT INTO Pet (pet_id, name, species, breed, date_of_death, pet_owner_id) VALUES (?, ?, ?, ?, ?, ?)")) {

        pst.setString(1, pet_id.getText());
        pst.setString(2, name.getText());
        pst.setString(3, species.getText());
        pst.setString(4, breed.getText());
        pst.setString(5, date_of_death.getText());
        pst.setInt(6, Integer.parseInt(pet_owner_id.getText()));

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Pet Added Successfully!");
        clearFields();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }

    }//GEN-LAST:event_ADD4ActionPerformed

    private void date_of_deathActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_deathActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_deathActionPerformed

    /**
     * @param args the command line arguments
     */
 

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD4;
    private javax.swing.JButton Acoount1;
    private javax.swing.JLabel Breed;
    private javax.swing.JButton DELETE1;
    private javax.swing.JButton Home2;
    private javax.swing.JLabel PET3;
    private javax.swing.JButton Pet2;
    private javax.swing.JButton Petowner1;
    private javax.swing.JButton Plot2;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton Service2;
    private javax.swing.JButton Settings2;
    private javax.swing.JLabel Species;
    private javax.swing.JButton UPDATE3;
    private javax.swing.JTextField breed;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField date_of_death;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField name;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel sectionandrow2;
    private javax.swing.JLabel serviceid;
    private javax.swing.JTextField species;
    // End of variables declaration//GEN-END:variables
}
