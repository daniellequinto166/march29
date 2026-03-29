
package userdashboard;

import config.config;
import config.session;
import config.usersession;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class PetOwner extends javax.swing.JFrame {
    
    
    private boolean petOwnerCompleted = false;
private boolean petCompleted = false;
private boolean serviceCompleted = false;

   public void setOwnerId(int ownerId) {
    pet_owner_id.setText(String.valueOf(ownerId));
    pet_owner_id.setEditable(false); // lock it
}

    public PetOwner() {
        initComponents();
        pet_owner_id.setEditable(false); // Prevent manual editing
    loadNextPetOwnerID();
    this.setLocationRelativeTo(null);
    
    
    
    
    }
    
    private void loadNextPetOwnerID() {
    try {
       java.sql.Connection conn = config.getConnection();
        java.sql.Statement stmt = conn.createStatement();

        java.sql.ResultSet rs = stmt.executeQuery(
            "SELECT MAX(pet_owner_id) AS lastID FROM PetOwner"
        );

        if (rs.next()) {
            int lastID = rs.getInt("lastID");
            pet_owner_id.setText(String.valueOf(lastID + 1));
        } else {
            pet_owner_id.setText("1");
        }

        rs.close();
        stmt.close();
        conn.close();

    } catch (Exception e) {
      
    }
}
    
    
    private void clearFields() {
     
    lastname.setText("");
    firstname.setText("");
    p_email.setText("");
    address.setText("");
    phone_number.setText("");
    
    lastname.setEditable(true);
        firstname.setEditable(true);
        p_email.setEditable(true);
        address.setEditable(true);
        phone_number.setEditable(true);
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
        PET3.setText("PET OWNER");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 60, 300, 40));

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
        if (!session.petOwnerCompleted) {
        JOptionPane.showMessageDialog(this,
            "Please complete the Pet Owner form first before proceeding to Pet.",
            "Step Required",
            JOptionPane.WARNING_MESSAGE);
        return;
    }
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

    private void ADD4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD4ActionPerformed
        try {
        java.sql.Connection conn = config.getConnection();

        String sql = "INSERT INTO PetOwner (lastname, firstname, p_email, address, phone_number) VALUES (?, ?, ?, ?, ?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);

        pst.setString(1, lastname.getText());
        pst.setString(2, firstname.getText());
        pst.setString(3, p_email.getText());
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
         if (lastname.getText().isEmpty() || firstname.getText().isEmpty() || 
        p_email.getText().isEmpty() || address.getText().isEmpty() || 
        phone_number.getText().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, 
            "Please fill in all fields before completing.", 
            "Incomplete Data", 
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        java.sql.Connection conn = config.getConnection();

        String sql = "INSERT INTO PetOwner (pet_owner_id, lastname, firstname, p_email, address, phone_number) VALUES (?, ?, ?, ?, ?, ?)";
java.sql.PreparedStatement pst = conn.prepareStatement(sql);

pst.setInt(1, Integer.parseInt(pet_owner_id.getText())); // Include ID
pst.setString(2, lastname.getText());
pst.setString(3, firstname.getText());
pst.setString(4, p_email.getText());
pst.setString(5, address.getText());
pst.setString(6, phone_number.getText());


        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, 
            "Pet Owner entry completed successfully!", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
        
        session.petOwnerCompleted = true;

      
        pst.close();
        conn.close();

        clearFields();
        loadNextPetOwnerID();

     
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, 
            "Error completing Pet Owner entry.", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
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

    private void Petowner1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner1ActionPerformed

    }//GEN-LAST:event_Petowner1ActionPerformed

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

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
        pet_owner_id.setEditable(false); // Prevent manual editing
        pet_owner_id.setEditable(false);


    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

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
            java.util.logging.Logger.getLogger(PetOwner.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PetOwner.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PetOwner.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PetOwner.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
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
    private javax.swing.JButton ADD4;
    private javax.swing.JButton Acoount1;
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
    private javax.swing.JButton UPDATE3;
    private javax.swing.JTextField address;
    private javax.swing.JLabel breed1;
    private javax.swing.JLabel breed2;
    private javax.swing.JButton cancel1;
    private javax.swing.JButton complete;
    private javax.swing.JTextField firstname;
    private javax.swing.JLabel jLabel2;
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
