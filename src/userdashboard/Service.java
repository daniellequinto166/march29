
package userdashboard;

import config.config;
import config.session;
import config.usersession;
import javax.swing.JOptionPane;  
import userdashboard.PetOwner;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.UserProfile;
import userdashboard.Pet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Service extends javax.swing.JFrame {

    
    public Service() {
        initComponents();
          generateServiceId();
          
        service_id.setEditable(false);
        
        change_amount.setEditable(false); 
// 👈 user cannot type
    }

    private void generateServiceId() {
      try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT service_id FROM Service ORDER BY service_id DESC LIMIT 1");
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            String lastId = rs.getString("service_id");

            if (lastId != null) {
                int num = Integer.parseInt(lastId);
                num++;
                service_id.setText(String.format("%03d", num));
            } else {
                service_id.setText("001");
            }

        } else {
            service_id.setText("001");
        }

    } catch (Exception e) {
        service_id.setText("001");
    }
}
    
    private void clearFields() {
      payment_method.setSelectedIndex(0);
        date_of_service.setText("");
        change_amount.setText("");
        pet_id.setText("");
        pet_owner_id.setText("");
}
    
    
    private void showOwnerInfo() {
    String ownerId = pet_owner_id.getText().trim();
    if (ownerId.isEmpty()) return;

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT firstname, lastname FROM PetOwner WHERE pet_owner_id = ?")) {

        pst.setString(1, ownerId);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String ownerName = rs.getString("firstname") + " " + rs.getString("lastname");
            JOptionPane.showMessageDialog(this,
                "Owner: " + ownerName,
                "Pet Owner Found",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "Pet Owner not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
}

private void showPetInfo() {
    String pid = pet_id.getText().trim();
    if (pid.isEmpty()) return;

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT name FROM Pet WHERE pet_id = ?")) {

        pst.setString(1, pid);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String petName = rs.getString("name");
            JOptionPane.showMessageDialog(this,
                "Pet Name: " + petName,
                "Pet Found",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "Pet not found!",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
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
        Acoount3 = new javax.swing.JButton();
        Petowner3 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        PET3 = new javax.swing.JLabel();
        ADD1 = new javax.swing.JButton();
        UPDATE2 = new javax.swing.JButton();
        DELETE3 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        service_id = new javax.swing.JTextField();
        name = new javax.swing.JLabel();
        dateservice = new javax.swing.JLabel();
        change_amount = new javax.swing.JTextField();
        Petidowner2 = new javax.swing.JLabel();
        change1 = new javax.swing.JLabel();
        pet_id = new javax.swing.JTextField();
        complete2 = new javax.swing.JButton();
        cancel3 = new javax.swing.JButton();
        payment_method = new javax.swing.JComboBox<>();
        petid5 = new javax.swing.JLabel();
        date_of_service = new javax.swing.JTextField();
        cost1 = new javax.swing.JTextField();
        cost13 = new javax.swing.JLabel();
        payment_amount = new javax.swing.JTextField();
        payment_method1 = new javax.swing.JLabel();
        payment4 = new javax.swing.JLabel();
        service_type1 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        Acoount3.setBackground(new java.awt.Color(102, 51, 0));
        Acoount3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount3.setForeground(new java.awt.Color(255, 255, 255));
        Acoount3.setText("ACCOUNT");
        Acoount3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Acoount3ActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 210, 50));

        Petowner3.setBackground(new java.awt.Color(102, 51, 0));
        Petowner3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner3.setForeground(new java.awt.Color(255, 255, 255));
        Petowner3.setText("PET OWNER");
        Petowner3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Petowner3ActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 820));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PET3.setBackground(new java.awt.Color(102, 51, 0));
        PET3.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        PET3.setForeground(new java.awt.Color(255, 255, 255));
        PET3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET3.setText(" SERVICE");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 60, 300, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1170, 170));

        ADD1.setBackground(new java.awt.Color(102, 51, 0));
        ADD1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD1.setForeground(new java.awt.Color(255, 255, 255));
        ADD1.setText("ADD");
        ADD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD1ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 130, 40));

        UPDATE2.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE2.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE2.setText("UPDATE");
        UPDATE2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE2ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE3.setBackground(new java.awt.Color(102, 51, 0));
        DELETE3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE3.setForeground(new java.awt.Color(255, 255, 255));
        DELETE3.setText("DELETE");
        DELETE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE3ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));

        SEARCHBAR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBAR1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCHBAR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 180, 330, 40));

        SEARCH1.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SEARCH1.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH1.setText("SEARCH");
        SEARCH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCH1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCH1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1010, 180, 150, 40));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Service ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 50, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, 270, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 50, 270, 40));

        name.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        name.setForeground(new java.awt.Color(255, 255, 255));
        name.setText("Service Type:");
        jPanel3.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 100, -1, 40));

        dateservice.setBackground(new java.awt.Color(102, 51, 0));
        dateservice.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        dateservice.setForeground(new java.awt.Color(255, 255, 255));
        dateservice.setText("Date of Service :");
        jPanel3.add(dateservice, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 150, 140, 40));

        change_amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                change_amountActionPerformed(evt);
            }
        });
        jPanel3.add(change_amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 350, 270, 40));

        Petidowner2.setBackground(new java.awt.Color(102, 51, 0));
        Petidowner2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Petidowner2.setForeground(new java.awt.Color(255, 255, 255));
        Petidowner2.setText("Pet Owner ID :");
        jPanel3.add(Petidowner2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 450, 130, 40));

        change1.setBackground(new java.awt.Color(102, 51, 0));
        change1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        change1.setForeground(new java.awt.Color(255, 255, 255));
        change1.setText("Change :");
        jPanel3.add(change1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 350, 80, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 400, 270, 40));

        complete2.setBackground(new java.awt.Color(102, 51, 0));
        complete2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete2.setForeground(new java.awt.Color(255, 255, 255));
        complete2.setText("Complete");
        complete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                complete2ActionPerformed(evt);
            }
        });
        jPanel3.add(complete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 520, 150, 40));

        cancel3.setBackground(new java.awt.Color(102, 51, 0));
        cancel3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel3.setForeground(new java.awt.Color(255, 255, 255));
        cancel3.setText("Cancel");
        cancel3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel3ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 520, 150, 40));

        payment_method.setBackground(new java.awt.Color(102, 51, 0));
        payment_method.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        payment_method.setForeground(new java.awt.Color(255, 255, 255));
        payment_method.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1. Cash", "2. GCash", "3. Credit Card", "4. Debit Card" }));
        payment_method.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payment_methodActionPerformed(evt);
            }
        });
        jPanel3.add(payment_method, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 250, 270, 40));

        petid5.setBackground(new java.awt.Color(102, 51, 0));
        petid5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        petid5.setForeground(new java.awt.Color(255, 255, 255));
        petid5.setText("Pet ID :");
        jPanel3.add(petid5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 400, -1, 40));

        date_of_service.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_serviceActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_service, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, 270, 40));

        cost1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cost1ActionPerformed(evt);
            }
        });
        jPanel3.add(cost1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 200, 270, 40));

        cost13.setBackground(new java.awt.Color(102, 51, 0));
        cost13.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cost13.setForeground(new java.awt.Color(255, 255, 255));
        cost13.setText("Cost :");
        jPanel3.add(cost13, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 200, 50, 40));

        payment_amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payment_amountActionPerformed(evt);
            }
        });
        jPanel3.add(payment_amount, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 300, 270, 40));

        payment_method1.setBackground(new java.awt.Color(102, 51, 0));
        payment_method1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        payment_method1.setForeground(new java.awt.Color(255, 255, 255));
        payment_method1.setText("Payment Method:");
        jPanel3.add(payment_method1, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 150, 40));

        payment4.setBackground(new java.awt.Color(102, 51, 0));
        payment4.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        payment4.setForeground(new java.awt.Color(255, 255, 255));
        payment4.setText("Payment :");
        jPanel3.add(payment4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 290, 90, 40));

        service_type1.setBackground(new java.awt.Color(102, 51, 0));
        service_type1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        service_type1.setForeground(new java.awt.Color(255, 255, 255));
        service_type1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " BURIAL ( ₱2,500 )", " CREMATION ( ₱1,000 )" }));
        service_type1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_type1ActionPerformed(evt);
            }
        });
        jPanel3.add(service_type1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 100, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, 900, 580));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-1, 2, 1170, 830));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
    JOptionPane.showMessageDialog(this, "Navigating to Home...");
    }//GEN-LAST:event_Home2ActionPerformed

    private void Pet2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pet2ActionPerformed
      Pet p = new Pet();
    p.setVisible(true);
    p.setLocationRelativeTo(null);
     this.dispose();
    }//GEN-LAST:event_Pet2ActionPerformed

    private void Service2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Service2ActionPerformed
       JOptionPane.showMessageDialog(this, "You are already in Service.");
    }//GEN-LAST:event_Service2ActionPerformed

    private void Settings2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settings2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settings2ActionPerformed

    private void Acoount3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acoount3ActionPerformed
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
    }//GEN-LAST:event_Acoount3ActionPerformed

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
        if (service_type1.getSelectedItem() == null ||
        date_of_service.getText().isEmpty() ||
        cost1.getText().isEmpty() ||
        payment_amount.getText().isEmpty() ||
        change_amount.getText().isEmpty() ||
        pet_id.getText().isEmpty() ||
        pet_owner_id.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this, "Please fill all fields!");
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "INSERT INTO Service (service_id, service_type, date_of_service, cost, payment_amount, change_amount, payment_method, pet_id, pet_owner_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

        double cost = Double.parseDouble(cost1.getText());
        double payment = Double.parseDouble(payment_amount.getText());
        double change = payment - cost;

        if (payment < cost) {
            JOptionPane.showMessageDialog(this, "Insufficient payment!");
            return;
        }

        change_amount.setText(String.format("%.2f", change));

        pst.setString(1, service_id.getText());
        pst.setString(2, service_type1.getSelectedItem().toString());
        pst.setString(3, date_of_service.getText());
        pst.setDouble(4, cost);
        pst.setDouble(5, payment);
        pst.setDouble(6, change);
        pst.setString(7, payment_method.getSelectedItem().toString());
        pst.setString(8, pet_id.getText());
        pst.setString(9, pet_owner_id.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Service saved!");
        clearFields();
        generateServiceId();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_ADD1ActionPerformed

    private void UPDATE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE2ActionPerformed
      try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "UPDATE Service SET service_type=?, date_of_service=?, cost=?, payment_amount=?, change_amount=?, payment_method=?, pet_id=?, pet_owner_id=? WHERE service_id=?")) {

        double cost = Double.parseDouble(cost1.getText());
        double payment = Double.parseDouble(payment_amount.getText());
        double change = payment - cost;

        if (payment < cost) {
            JOptionPane.showMessageDialog(this, "Insufficient payment!");
            return;
        }

        change_amount.setText(String.format("%.2f", change));

        pst.setString(1, service_type1.getSelectedItem().toString());
        pst.setString(2, date_of_service.getText());
        pst.setDouble(3, cost);
        pst.setDouble(4, payment);
        pst.setDouble(5, change);
        pst.setString(6, payment_method.getSelectedItem().toString());
        pst.setString(7, pet_id.getText());
        pst.setString(8, pet_owner_id.getText());
        pst.setString(9, service_id.getText());

        pst.executeUpdate();
        JOptionPane.showMessageDialog(this, "Updated!");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_UPDATE2ActionPerformed

    private void DELETE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE3ActionPerformed
         try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
             "DELETE FROM Service WHERE service_id=?")) {

        pst.setString(1, service_id.getText());
        int rows = pst.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "Deleted!");
            clearFields();
            generateServiceId();
        } else {
            JOptionPane.showMessageDialog(this, "ID not found!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_DELETE3ActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
      String id = SEARCHBAR1.getText().trim();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Enter Service ID!");
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT * FROM Service WHERE service_id = ?")) {

        pst.setString(1, id);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            service_id.setText(rs.getString("service_id"));
            payment_method.setSelectedItem(rs.getString("service_type"));
            date_of_service.setText(rs.getString("date_of_service"));
            change_amount.setText(rs.getString("change_amount"));
            payment_amount.setText(rs.getString("payment_amount"));
             cost1.setText(rs.getString("cost"));
             payment_method.setSelectedItem(rs.getString("payment_method"));
            pet_id.setText(rs.getString("pet_id"));
            pet_owner_id.setText(rs.getString("pet_owner_id"));

            JOptionPane.showMessageDialog(this, "Record found!");
        } else {
            JOptionPane.showMessageDialog(this, "No record!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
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

            JOptionPane.showMessageDialog(this,
                "Owner Found: " + ownerName,
                "Valid Owner",
                JOptionPane.INFORMATION_MESSAGE);

            pet_owner_id.setToolTipText(ownerName);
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

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_idActionPerformed

    private void change_amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_change_amountActionPerformed
      
    }//GEN-LAST:event_change_amountActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
       String pid = pet_id.getText().trim();

    if (pid.isEmpty()) {
        return;
    }

    try (Connection con = config.getConnection();
         PreparedStatement pst = con.prepareStatement(
             "SELECT name FROM Pet WHERE pet_id = ?")) {

        pst.setString(1, pid);
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            String petName = rs.getString("name");

            JOptionPane.showMessageDialog(this,
                "Pet Name: " + petName,
                "Pet Found",
                JOptionPane.INFORMATION_MESSAGE);

            pet_id.setToolTipText(petName);
        } else {
            JOptionPane.showMessageDialog(this,
                "Pet ID not found!",
                "Invalid ID",
                JOptionPane.ERROR_MESSAGE);

            pet_id.setText("");
            pet_id.requestFocus();
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Error: " + e.getMessage(),
            "Database Error",
            JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_pet_idActionPerformed

    private void complete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_complete2ActionPerformed
     
    if (service_type1.getSelectedItem() == null ||
        date_of_service.getText().isEmpty() ||
        cost1.getText().isEmpty() ||
        payment_amount.getText().isEmpty() ||
        payment_method.getSelectedItem() == null ||
        pet_id.getText().isEmpty() ||
        pet_owner_id.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this,
            "Please fill all fields!",
            "Warning",
            JOptionPane.WARNING_MESSAGE);
        return;
    }

    // ✅ CONFIRM PET ID & OWNER ID BEFORE COMPLETING
    int confirm = JOptionPane.showConfirmDialog(this,
        "Confirm Service Details:\n" +
        "Pet ID: " + pet_id.getText() + "\n" +
        "Owner ID: " + pet_owner_id.getText() + "\n\n" +
        "Is this correct?",
        "Confirm Details",
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    try (Connection conn = config.getConnection();
         PreparedStatement pst = conn.prepareStatement(
            "INSERT INTO Service (service_id, service_type, date_of_service, cost, payment_amount, change_amount, payment_method, pet_id, pet_owner_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)")) {

        double cost = Double.parseDouble(cost1.getText());
        double payment = Double.parseDouble(payment_amount.getText());
        double change = payment - cost;

        if (payment < cost) {
            JOptionPane.showMessageDialog(this, "Insufficient payment!");
            return;
        }

        change_amount.setText(String.format("%.2f", change));

        pst.setString(1, service_id.getText());
        pst.setString(2, service_type1.getSelectedItem().toString());
        pst.setString(3, date_of_service.getText());
        pst.setDouble(4, cost);
        pst.setDouble(5, payment);
        pst.setDouble(6, change);
        pst.setString(7, payment_method.getSelectedItem().toString());
        pst.setString(8, pet_id.getText());
        pst.setString(9, pet_owner_id.getText());

        pst.executeUpdate();

        JOptionPane.showMessageDialog(this, "Service completed and saved!");

        clearFields();
        generateServiceId();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
    }//GEN-LAST:event_complete2ActionPerformed

    private void cancel3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel3ActionPerformed
     int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel?",
                "Confirm Cancel",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            clearFields();
        }
    }//GEN-LAST:event_cancel3ActionPerformed

    private void Petowner3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner3ActionPerformed
     PetOwner po = new PetOwner();   // open Pet Owner page
    po.setVisible(true);
    po.setLocationRelativeTo(null); // center window
    this.dispose();     
    }//GEN-LAST:event_Petowner3ActionPerformed

    private void date_of_serviceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_serviceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_serviceActionPerformed

    private void Plot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Plot2ActionPerformed
          Plot plot = new Plot();
    plot.setVisible(true);
    plot.setLocationRelativeTo(null);
    this.dispose();
;
    }//GEN-LAST:event_Plot2ActionPerformed

    private void payment_methodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payment_methodActionPerformed
        String type = payment_method.getSelectedItem().toString();

        if (type.contains("BURIAL")) {
            change_amount.setText("2500");
        } else if (type.contains("CREMATION")) {
            change_amount.setText("1000");
        } else {
            change_amount.setText("");
        }
    
    }//GEN-LAST:event_payment_methodActionPerformed

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

    private void cost1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cost1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cost1ActionPerformed

    private void payment_amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payment_amountActionPerformed
      try {
        double cost = Double.parseDouble(cost1.getText());
        double payment = Double.parseDouble(payment_amount.getText());

        if (payment < cost) {
            change_amount.setText("0.00");
            JOptionPane.showMessageDialog(this, "Insufficient payment!");
            return;
        }

        double change = payment - cost;
        change_amount.setText(String.format("%.2f", change));

    } catch (Exception e) {
        change_amount.setText("");
    }
    }//GEN-LAST:event_payment_amountActionPerformed

    private void service_type1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_type1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_type1ActionPerformed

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
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
    private javax.swing.JButton ADD1;
    private javax.swing.JButton Acoount3;
    private javax.swing.JButton DELETE3;
    private javax.swing.JButton Home2;
    private javax.swing.JLabel PET3;
    private javax.swing.JButton Pet2;
    private javax.swing.JLabel Petidowner2;
    private javax.swing.JButton Petowner3;
    private javax.swing.JButton Plot2;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton Service2;
    private javax.swing.JButton Settings2;
    private javax.swing.JButton UPDATE2;
    private javax.swing.JButton cancel3;
    private javax.swing.JLabel change1;
    private javax.swing.JTextField change_amount;
    private javax.swing.JButton complete2;
    private javax.swing.JTextField cost1;
    private javax.swing.JLabel cost13;
    private javax.swing.JTextField date_of_service;
    private javax.swing.JLabel dateservice;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel name;
    private javax.swing.JLabel payment4;
    private javax.swing.JTextField payment_amount;
    private javax.swing.JComboBox<String> payment_method;
    private javax.swing.JLabel payment_method1;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel petid5;
    private javax.swing.JTextField service_id;
    private javax.swing.JComboBox<String> service_type1;
    private javax.swing.JLabel serviceid;
    // End of variables declaration//GEN-END:variables
}
