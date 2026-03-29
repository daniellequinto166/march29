
package admindashboard;

import java.awt.print.*;
import java.awt.event.*;

import config.config;
import config.session;
import config.usersession;
import javax.swing.JOptionPane;  
import javax.swing.KeyStroke;

public class deathcertificate extends javax.swing.JFrame {

    
    public deathcertificate() {
        initComponents();
        
      setupPrintShortcut();
        jButton1.addActionListener(e -> printCertificate());

    }
    
     public deathcertificate(String petName, String breedVal, String speciesVal,
                            String ownerFirstname, String dateOfDeath,
                            String plotNo, String sectionVal, String rowVal) {
        initComponents();
        setupPrintShortcut();
        jButton1.addActionListener(e -> printCertificate());

        // Fill all text fields
        name.setText(petName);
        breed.setText(breedVal);
        species.setText(speciesVal);
        firstname.setText(ownerFirstname);
        date_of_death.setText(dateOfDeath);
        plot_number.setText(plotNo);
        section.setText(sectionVal);
        row.setText(rowVal);

        setLocationRelativeTo(null);
    }

  // PRINT FUNCTION
 private void setupPrintShortcut() {
        javax.swing.SwingUtilities.invokeLater(() -> {
            KeyStroke ctrlP = KeyStroke.getKeyStroke(
                KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK);
            jPanel1.getInputMap(javax.swing.JComponent.WHEN_IN_FOCUSED_WINDOW)
                   .put(ctrlP, "PRINT");
            jPanel1.getActionMap().put("PRINT", new javax.swing.AbstractAction() {
                public void actionPerformed(ActionEvent e) {
                    printCertificate();
                }
            });
        });
    }

 private void printCertificate() {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Paws & Plot — Death Certificate: " + name.getText());

        job.setPrintable(new Printable() {
            public int print(java.awt.Graphics g, PageFormat pf, int pageNum) {
                if (pageNum > 0) return Printable.NO_SUCH_PAGE;

                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
                g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING,
                                    java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                g2.translate(pf.getImageableX(), pf.getImageableY());

                // Scale certificate to fit the printable page area
                double scaleX = pf.getImageableWidth()  / (double) jPanel1.getWidth();
                double scaleY = pf.getImageableHeight() / (double) jPanel1.getHeight();
                double scale  = Math.min(scaleX, scaleY);
                g2.scale(scale, scale);

                // Hide the PRINT button before printing, restore after
                jButton1.setVisible(false);
                jPanel1.printAll(g2);
                jButton1.setVisible(true);

                return Printable.PAGE_EXISTS;
            }
        });

        boolean ok = job.printDialog();
        if (ok) {
            try {
                job.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(this,
                    "Print Error: " + ex.getMessage(),
                    "Print Failed", JOptionPane.ERROR_MESSAGE);
            }
        }
    }



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        row = new javax.swing.JTextField();
        name = new javax.swing.JTextField();
        breed = new javax.swing.JTextField();
        species = new javax.swing.JTextField();
        date_of_death = new javax.swing.JTextField();
        plot_number = new javax.swing.JTextField();
        section = new javax.swing.JTextField();
        firstname = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 102, 0));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Plot");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 10, 80, 50));

        jLabel3.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Paws");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 10, 110, 50));

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 102, 0));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("&");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 10, 30, 50));

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setForeground(new java.awt.Color(153, 102, 0));
        jLabel5.setText("____________");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 10, -1, 20));

        jLabel8.setBackground(new java.awt.Color(0, 0, 0));
        jLabel8.setForeground(new java.awt.Color(153, 102, 0));
        jLabel8.setText("______");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 30, 50, 30));

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setForeground(new java.awt.Color(153, 102, 0));
        jLabel9.setText("______");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 90, 30));

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setForeground(new java.awt.Color(153, 102, 0));
        jLabel10.setText("____________");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 90, 30));

        jLabel26.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(153, 102, 0));
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("C E R T I F I C A T E   OF   M E M O R I A L   R E G I S T R A T I O N");
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 60, 480, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, 120));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 102, 0));
        jLabel6.setText("D A T E   O F  P A S S I N G");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 200, 180, 40));

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setForeground(new java.awt.Color(153, 102, 0));
        jLabel12.setText("______________________________________________________________________");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 500, 30));

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setForeground(new java.awt.Color(153, 102, 0));
        jLabel13.setText("_________________________________________________________________");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 20, 460, 30));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(153, 102, 0));
        jLabel14.setText("I N   L O V I N G   M E M O R Y OF");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 230, 40));

        jLabel15.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(153, 102, 0));
        jLabel15.setText("B E L O V E D  C O M P A N I O N");
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 100, 220, 50));

        jLabel17.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(153, 102, 0));
        jLabel17.setText("I N T E R M E N T   L O C A T I O N");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 290, 230, 40));

        jLabel16.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(153, 102, 0));
        jLabel16.setText("P E T   N A M E");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, 100, 40));

        jLabel18.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(153, 102, 0));
        jLabel18.setText("O W N E R /  G U A R D I A N");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 200, 190, 40));

        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(153, 102, 0));
        jLabel19.setText("ROW");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 350, 40, 30));

        jLabel20.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(153, 102, 0));
        jLabel20.setText("PLOT  NUMBER");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 350, 110, 30));

        jLabel21.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(153, 102, 0));
        jLabel21.setText(".");
        jPanel3.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 340, -1, 30));

        jLabel22.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(153, 102, 0));
        jLabel22.setText("Anatole France");
        jPanel3.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 470, 110, 30));

        jLabel23.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(153, 102, 0));
        jLabel23.setText(".");
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 100, -1, 30));

        jLabel24.setBackground(new java.awt.Color(0, 0, 0));
        jLabel24.setForeground(new java.awt.Color(153, 102, 0));
        jLabel24.setText("______________________________________________________________________");
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 500, 30));

        jLabel25.setBackground(new java.awt.Color(0, 0, 0));
        jLabel25.setForeground(new java.awt.Color(153, 102, 0));
        jLabel25.setText("_________________________________________________________________");
        jPanel3.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 160, 460, 30));

        jLabel1.setFont(new java.awt.Font("Segoe Script", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 102, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("\" Until one has loved animal, a part of one's soul remains unawakened. \"");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 420, 740, 50));

        jLabel27.setBackground(new java.awt.Color(0, 0, 0));
        jLabel27.setForeground(new java.awt.Color(153, 102, 0));
        jLabel27.setText("______________________________________________________________________");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 380, 500, 30));

        jLabel28.setBackground(new java.awt.Color(0, 0, 0));
        jLabel28.setForeground(new java.awt.Color(153, 102, 0));
        jLabel28.setText("_________________________________________________________________");
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 380, 460, 30));

        jLabel29.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(153, 102, 0));
        jLabel29.setText("SECTION");
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 350, 70, 30));

        jLabel7.setForeground(new java.awt.Color(204, 153, 0));
        jLabel7.setText("___");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 470, -1, -1));

        jLabel30.setFont(new java.awt.Font("Arial", 1, 48)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(153, 102, 0));
        jLabel30.setText(".");
        jPanel3.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 340, -1, 30));

        jLabel31.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(153, 102, 0));
        jLabel31.setText("S P E C I E S");
        jPanel3.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 200, 90, 40));

        row.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        row.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(row, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 350, 50, 30));

        name.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        name.setForeground(new java.awt.Color(153, 102, 0));
        name.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 250, 190, 30));

        breed.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        breed.setForeground(new java.awt.Color(153, 102, 0));
        breed.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(breed, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 110, 190, 30));

        species.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        species.setForeground(new java.awt.Color(153, 102, 0));
        species.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(species, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 250, 190, 30));

        date_of_death.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        date_of_death.setForeground(new java.awt.Color(153, 102, 0));
        date_of_death.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(date_of_death, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 250, 190, 30));

        plot_number.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        plot_number.setForeground(new java.awt.Color(153, 102, 0));
        plot_number.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(plot_number, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 350, 50, 30));

        section.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        section.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        section.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sectionActionPerformed(evt);
            }
        });
        jPanel3.add(section, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 350, 50, 30));

        firstname.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        firstname.setForeground(new java.awt.Color(153, 102, 0));
        firstname.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel3.add(firstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 250, 190, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 1080, 520));

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Georgia", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(153, 102, 0));
        jButton1.setText("PRINT");
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 20, 140, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, 730));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sectionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sectionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
      try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                 javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) { /* use default */ }

        java.awt.EventQueue.invokeLater(() -> new deathcertificate().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField breed;
    private javax.swing.JTextField date_of_death;
    private javax.swing.JTextField firstname;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField name;
    private javax.swing.JTextField plot_number;
    private javax.swing.JTextField row;
    private javax.swing.JTextField section;
    private javax.swing.JTextField species;
    // End of variables declaration//GEN-END:variables
}
