

package userdashboard;

import config.session;
import config.usersession;
import javax.swing.JOptionPane;  
import userdashboard.UserProfile;
import userdashboard.Pet;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.PetOwner;
import userdashboard.UpdatePetOwner;
import userdashboard.Home;
import userdashboard.userdashboard;


public class userdashboard extends javax.swing.JFrame {

    public userdashboard() {
        initComponents();
         setLocationRelativeTo(null);
            setLocationRelativeTo(null);
         
    }
    
   
    

   private void loadCurrentUser() {
    if (session.username == null) {
        JOptionPane.showMessageDialog(this, "No session found.");
        return;
    }

    // You can put more code here to load user info from database if needed
}

// Method to check session (cannot be inside another method)
private void checkSession() {
    if (session.username == null || session.username.isEmpty()) {
        JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
    }
}


        

    
    
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Petowner = new javax.swing.JButton();
        Pet = new javax.swing.JButton();
        Service = new javax.swing.JButton();
        Plot = new javax.swing.JButton();
        Settings = new javax.swing.JButton();
        Acoount = new javax.swing.JButton();
        Home1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        userdashboard1 = new javax.swing.JLabel();
        ADD = new javax.swing.JButton();
        UPDATE = new javax.swing.JButton();
        DELETE = new javax.swing.JButton();
        SEARCHBAR = new javax.swing.JTextField();
        SEARCH = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        Petowner.setBackground(new java.awt.Color(102, 51, 0));
        Petowner.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner.setForeground(new java.awt.Color(255, 255, 255));
        Petowner.setText("PET OWNER");
        Petowner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PetownerActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, 210, 50));

        Pet.setBackground(new java.awt.Color(102, 51, 0));
        Pet.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Pet.setForeground(new java.awt.Color(255, 255, 255));
        Pet.setText("PET");
        Pet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PetActionPerformed(evt);
            }
        });
        jPanel2.add(Pet, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, 210, 50));

        Service.setBackground(new java.awt.Color(102, 51, 0));
        Service.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Service.setForeground(new java.awt.Color(255, 255, 255));
        Service.setText("SERVICE");
        Service.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ServiceActionPerformed(evt);
            }
        });
        jPanel2.add(Service, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, 210, 50));

        Plot.setBackground(new java.awt.Color(102, 51, 0));
        Plot.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Plot.setForeground(new java.awt.Color(255, 255, 255));
        Plot.setText("PLOT");
        Plot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PlotActionPerformed(evt);
            }
        });
        jPanel2.add(Plot, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 530, 210, 50));

        Settings.setBackground(new java.awt.Color(102, 51, 0));
        Settings.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Settings.setForeground(new java.awt.Color(255, 255, 255));
        Settings.setText("SETTINGS");
        Settings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SettingsActionPerformed(evt);
            }
        });
        jPanel2.add(Settings, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, 210, 50));

        Acoount.setBackground(new java.awt.Color(102, 51, 0));
        Acoount.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount.setForeground(new java.awt.Color(255, 255, 255));
        Acoount.setText("ACCOUNT");
        Acoount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AcoountActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 670, 210, 50));

        Home1.setBackground(new java.awt.Color(102, 51, 0));
        Home1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Home1.setForeground(new java.awt.Color(255, 255, 255));
        Home1.setText("HOME");
        Home1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home1ActionPerformed(evt);
            }
        });
        jPanel2.add(Home1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        userdashboard1.setBackground(new java.awt.Color(255, 255, 255));
        userdashboard1.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        userdashboard1.setForeground(new java.awt.Color(255, 255, 255));
        userdashboard1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userdashboard1.setText("USERS DASHBOARD");
        userdashboard1.setToolTipText("");
        jPanel4.add(userdashboard1, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 60, 430, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 170));

        ADD.setBackground(new java.awt.Color(102, 51, 0));
        ADD.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD.setForeground(new java.awt.Color(255, 255, 255));
        ADD.setText("ADD");
        ADD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADDActionPerformed(evt);
            }
        });
        jPanel1.add(ADD, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 130, 40));

        UPDATE.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE.setText("UPDATE");
        UPDATE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATEActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE.setBackground(new java.awt.Color(102, 51, 0));
        DELETE.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE.setForeground(new java.awt.Color(255, 255, 255));
        DELETE.setText("DELETE");
        DELETE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETEActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));
        jPanel1.add(SEARCHBAR, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 180, 260, 40));

        SEARCH.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SEARCH.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH.setText("SEARCH");
        SEARCH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCH, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 180, 150, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 750));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDActionPerformed
       new Pet().setVisible(true); 
       this.dispose();
    }//GEN-LAST:event_ADDActionPerformed

    private void UPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UPDATEActionPerformed

    private void SEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETEActionPerformed

    private void PetownerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PetownerActionPerformed
       PetOwner po = new PetOwner();
    po.setVisible(true);
    po.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_PetownerActionPerformed

    private void AcoountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AcoountActionPerformed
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
      

    }//GEN-LAST:event_AcoountActionPerformed

    private void PetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PetActionPerformed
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
    }//GEN-LAST:event_PetActionPerformed

    private void SettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SettingsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SettingsActionPerformed

    private void ServiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ServiceActionPerformed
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
    }//GEN-LAST:event_ServiceActionPerformed

    private void PlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlotActionPerformed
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
    }//GEN-LAST:event_PlotActionPerformed

    private void Home1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home1ActionPerformed

        Home h = new Home();
    h.setVisible(true);
    h.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Home1ActionPerformed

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
            java.util.logging.Logger.getLogger(userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(userdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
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
    private javax.swing.JButton ADD;
    private javax.swing.JButton Acoount;
    private javax.swing.JButton DELETE;
    private javax.swing.JButton Home1;
    private javax.swing.JButton Pet;
    private javax.swing.JButton Petowner;
    private javax.swing.JButton Plot;
    private javax.swing.JButton SEARCH;
    private javax.swing.JTextField SEARCHBAR;
    private javax.swing.JButton Service;
    private javax.swing.JButton Settings;
    private javax.swing.JButton UPDATE;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel userdashboard1;
    // End of variables declaration//GEN-END:variables

    
}
