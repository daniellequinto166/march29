
package userdashboard;


import config.config;
import config.session;
import config.usersession;
import javax.swing.JOptionPane;  
import userdashboard.UpdatePetOwner;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.UserProfile;
import userdashboard.PetOwner;
import userdashboard.Pet;

public class Home extends javax.swing.JFrame {

   public Home() {
        initComponents();
        setLocationRelativeTo(null); // Center JFrame
        checkSessionAndShowWelcome();
        
    }

    // Show welcome message
    private void checkSessionAndShowWelcome() {
        if (session.username != null && !session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Welcome " + session.username + " to the Home Page!",
                "Home",
                JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
            this.dispose();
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
        Acoount = new javax.swing.JButton();
        Home1 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        userdashboard1 = new javax.swing.JLabel();
        ADD = new javax.swing.JButton();
        UPDATE = new javax.swing.JButton();
        DELETE = new javax.swing.JButton();
        SEARCHBAR = new javax.swing.JTextField();
        SEARCH = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        welcome2 = new javax.swing.JLabel();
        welcome1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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
        userdashboard1.setText("HOME");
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

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        welcome2.setBackground(new java.awt.Color(102, 51, 0));
        welcome2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        welcome2.setForeground(new java.awt.Color(255, 255, 255));
        welcome2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welcome2.setText("Honoring the paws that left prints on our hearts.");
        jPanel3.add(welcome2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 190, 420, 70));

        welcome1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        welcome1.setForeground(new java.awt.Color(255, 255, 255));
        welcome1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        welcome1.setText("WELCOME TO PAWS & PLOT CEMETERY SYSTEM!");
        jPanel3.add(welcome1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 810, 70));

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

    private void PetownerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PetownerActionPerformed
        PetOwner po = new PetOwner();
        po.setVisible(true);
        po.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_PetownerActionPerformed

    private void PetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PetActionPerformed
        Pet p = new Pet();
        p.setVisible(true);
        p.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_PetActionPerformed

    private void ServiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ServiceActionPerformed
        Service s = new Service();
        s.setVisible(true);
        s.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_ServiceActionPerformed

    private void PlotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PlotActionPerformed
        Plot pl = new Plot();
        pl.setVisible(true);
        pl.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_PlotActionPerformed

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

    private void Home1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home1ActionPerformed
        JOptionPane.showMessageDialog(this,
            "Welcome " + session.username + " to the Home Page!",
            "Home",
            JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_Home1ActionPerformed

    private void ADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADDActionPerformed
        new Pet().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ADDActionPerformed

    private void UPDATEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UPDATEActionPerformed

    private void DELETEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETEActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETEActionPerformed

    private void SEARCHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHActionPerformed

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
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Home.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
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
    private javax.swing.JButton UPDATE;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel userdashboard1;
    private javax.swing.JLabel welcome1;
    private javax.swing.JLabel welcome2;
    // End of variables declaration//GEN-END:variables
}
