
package admindashboard;

import config.session;
import javax.swing.JOptionPane;
import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import admindashboard.PlotADD;
import admindashboard.PlotUPDATE;
import javax.swing.table.DefaultTableModel;

import admindashboard.PetAdmin;
import admindashboard.ServiceAdmin;
import admindashboard.adminProfile;

import admindashboard.UserAccount;
import config.usersession;
import userdashboard.loginForm;
import admindashboard.PetOwnerRecords2;

public class PlotAdmin extends javax.swing.JFrame {

    public PlotAdmin() {
        initComponents();
        
        setLocationRelativeTo(null);

    try {
        loadTableData();
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading table: " + e);
    }

    addHoverEffect(Account2);
    addHoverEffect(UserAccount2);
    addHoverEffect(PetOwner);
    addHoverEffect(PlotAdmin);
    addHoverEffect(Service5);
   
    }
    
    
     private void addHoverEffect(javax.swing.JLabel label) {

    label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    label.addMouseListener(new java.awt.event.MouseAdapter() {

        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            label.setBackground(new java.awt.Color(153, 76, 0)); // lighter brown
            label.setOpaque(true);
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            label.setBackground(new java.awt.Color(102, 51, 0)); // original brown
            label.setOpaque(true);
        }
    });
}
     
 private void loadTableData() {
    try {
        Connection conn = config.getConnection();

        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Database connection failed!");
            return;
        }

        String sql = "SELECT * FROM Plot";
        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Plot ID", "Section", "Row", "Plot Number", "Status",
            "Pet Owner ID", "Pet ID", "Service ID"
        });

        plotTable.setModel(model);

        boolean hasData = false;

        while (rs.next()) {
            hasData = true;

            String status = rs.getString("status");
            if (status != null) {
                if (status.equals("0")) status = "Pending";
                else if (status.equals("1")) status = "Approved";
            }

            Object[] row = {
                rs.getString("plot_id"),
                rs.getString("section"),
                rs.getString("row"),
                rs.getString("plot_number"),
                status,
                rs.getString("pet_owner_id"),
                rs.getString("pet_id"),
                rs.getString("service_id")
            };

            model.addRow(row);
        }

        if (!hasData) {
            JOptionPane.showMessageDialog(this, "No records found!");
        }

        rs.close();
        pst.close();
        conn.close();

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Failed to load data: " + ex);
    }
}
   
   
       private void searchTable(String keyword) {
        try {
            
      Connection con = config.getConnection();

if (con == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed!");
    return;
}
System.out.println("DB Connection: " + con); // DEBUG
if (con == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed!");
    return;
}
          
            String sql = "SELECT * FROM Plot WHERE section LIKE ? OR plot_number LIKE ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%" + keyword + "%");
            pst.setString(2, "%" + keyword + "%");
            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) plotTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("plot_id"),
                        rs.getString("section"),
                        rs.getString("row"),
                        rs.getString("plot_number"),
                        rs.getString("status"),
                        rs.getInt("pet_owner_id"),
                        rs.getInt("pet_id"),
                        rs.getInt("service_id")
                };
                model.addRow(row);
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error searching plots: " + e.getMessage());
        }
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        UserAccount2 = new javax.swing.JLabel();
        Account2 = new javax.swing.JLabel();
        PetOwner = new javax.swing.JLabel();
        PlotAdmin = new javax.swing.JLabel();
        Pet = new javax.swing.JLabel();
        Service5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        plotTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        refreshTable2 = new javax.swing.JButton();
        ADD2 = new javax.swing.JButton();
        UPDATE3 = new javax.swing.JButton();
        SEARCHBAR2 = new javax.swing.JTextField();
        status = new javax.swing.JButton();
        DELETE3 = new javax.swing.JButton();
        SEARCH3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 125, 260, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        jLabel3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("                                       HOME");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 110, 370, 50));

        UserAccount2.setBackground(new java.awt.Color(102, 51, 0));
        UserAccount2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UserAccount2.setForeground(new java.awt.Color(255, 255, 255));
        UserAccount2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        UserAccount2.setText("USERS ACCOUNT");
        UserAccount2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UserAccount2MouseClicked(evt);
            }
        });
        jPanel2.add(UserAccount2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 270, 70));

        Account2.setBackground(new java.awt.Color(102, 51, 0));
        Account2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Account2.setForeground(new java.awt.Color(255, 255, 255));
        Account2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Account2.setText("ACCOUNT");
        Account2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Account2MouseClicked(evt);
            }
        });
        jPanel2.add(Account2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 740, 270, 60));

        PetOwner.setBackground(new java.awt.Color(102, 51, 0));
        PetOwner.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PetOwner.setForeground(new java.awt.Color(255, 255, 255));
        PetOwner.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PetOwner.setText("PET OWNER ");
        PetOwner.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetOwnerMouseClicked(evt);
            }
        });
        jPanel2.add(PetOwner, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 270, 70));

        PlotAdmin.setBackground(new java.awt.Color(102, 51, 0));
        PlotAdmin.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        PlotAdmin.setForeground(new java.awt.Color(255, 255, 255));
        PlotAdmin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PlotAdmin.setText("PLOT");
        PlotAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PlotAdminMouseClicked(evt);
            }
        });
        jPanel2.add(PlotAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 270, 70));

        Pet.setBackground(new java.awt.Color(102, 51, 0));
        Pet.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Pet.setForeground(new java.awt.Color(255, 255, 255));
        Pet.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Pet.setText("PET  ");
        Pet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PetMouseClicked(evt);
            }
        });
        jPanel2.add(Pet, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 270, 70));

        Service5.setBackground(new java.awt.Color(102, 51, 0));
        Service5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Service5.setForeground(new java.awt.Color(255, 255, 255));
        Service5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Service5.setText("SERVICE");
        Service5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Service5MouseClicked(evt);
            }
        });
        jPanel2.add(Service5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 270, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 830));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ADMIN DASHBOARD");
        jLabel1.setToolTipText("");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 40, 430, -1));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1240, 150));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setForeground(new java.awt.Color(102, 51, 0));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        plotTable.setBackground(new java.awt.Color(255, 204, 204));
        plotTable.setForeground(new java.awt.Color(102, 51, 0));
        plotTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8"
            }
        ));
        plotTable.setGridColor(new java.awt.Color(102, 51, 0));
        plotTable.setSelectionForeground(new java.awt.Color(255, 204, 153));
        jScrollPane1.setViewportView(plotTable);

        jPanel5.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 950, 540));

        jLabel5.setFont(new java.awt.Font("Trebuchet MS", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 51, 0));
        jLabel5.setText("PLOT");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 100, 70));

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw5.png"))); // NOI18N
        jPanel5.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 60));

        refreshTable2.setBackground(new java.awt.Color(102, 51, 0));
        refreshTable2.setForeground(new java.awt.Color(255, 255, 255));
        refreshTable2.setText("           REFRESH");
        refreshTable2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshTable2ActionPerformed(evt);
            }
        });
        jPanel5.add(refreshTable2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 120, 40));

        ADD2.setBackground(new java.awt.Color(102, 51, 0));
        ADD2.setForeground(new java.awt.Color(255, 255, 255));
        ADD2.setText("ADD");
        ADD2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ADD2MouseClicked(evt);
            }
        });
        ADD2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD2ActionPerformed(evt);
            }
        });
        jPanel5.add(ADD2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, 100, 40));

        UPDATE3.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE3.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE3.setText("UPDATE");
        UPDATE3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                UPDATE3MouseClicked(evt);
            }
        });
        UPDATE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE3ActionPerformed(evt);
            }
        });
        jPanel5.add(UPDATE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 80, 100, 40));

        SEARCHBAR2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SEARCHBAR2MouseClicked(evt);
            }
        });
        jPanel5.add(SEARCHBAR2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 80, 250, 40));

        status.setBackground(new java.awt.Color(102, 51, 0));
        status.setForeground(new java.awt.Color(255, 255, 255));
        status.setText("APPROVE");
        status.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                statusMouseClicked(evt);
            }
        });
        status.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusActionPerformed(evt);
            }
        });
        jPanel5.add(status, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 80, 110, 40));

        DELETE3.setBackground(new java.awt.Color(102, 51, 0));
        DELETE3.setForeground(new java.awt.Color(255, 255, 255));
        DELETE3.setText("DELETE");
        DELETE3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DELETE3MouseClicked(evt);
            }
        });
        DELETE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE3ActionPerformed(evt);
            }
        });
        jPanel5.add(DELETE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 80, 100, 40));

        SEARCH3.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH3.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH3.setText("SEARCH");
        SEARCH3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                SEARCH3MouseClicked(evt);
            }
        });
        SEARCH3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCH3ActionPerformed(evt);
            }
        });
        jPanel5.add(SEARCH3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 80, 100, 40));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 150, 970, 680));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void UserAccount2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UserAccount2MouseClicked
        new UserAccount().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_UserAccount2MouseClicked

    private void Account2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Account2MouseClicked
        System.out.println("Current user: " + session.username);

        if (session.username == null || session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        adminProfile profile = new adminProfile();
        profile.setVisible(true);
        profile.setLocationRelativeTo(null);

        this.dispose();
    }//GEN-LAST:event_Account2MouseClicked

    private void PetOwnerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetOwnerMouseClicked
      PetOwnerRecords2 petOwnerPage = new PetOwnerRecords2();
    petOwnerPage.setVisible(true);
    petOwnerPage.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_PetOwnerMouseClicked

    private void PlotAdminMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PlotAdminMouseClicked
       try {
    PlotAdmin plot = new PlotAdmin();
    plot.setVisible(true);
    plot.setLocationRelativeTo(null);
} catch (Exception e) {
    e.printStackTrace(); // 🔥 shows real error in console
    JOptionPane.showMessageDialog(null, 
        "ERROR OPENING PLOT PAGE: " + e.toString());
}
    }//GEN-LAST:event_PlotAdminMouseClicked

    private void PetMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PetMouseClicked
        PetAdmin petAdmin = new PetAdmin();  // Make sure PetAdmin JFrame exists
        petAdmin.setVisible(true);
        petAdmin.setLocationRelativeTo(null);
        this.dispose();  // Close the current page
    }//GEN-LAST:event_PetMouseClicked

    private void refreshTable2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshTable2ActionPerformed
         loadTableData();
    }//GEN-LAST:event_refreshTable2ActionPerformed

    private void ADD2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ADD2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_ADD2MouseClicked

    private void ADD2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD2ActionPerformed
     PlotADD add = new PlotADD();
        add.setVisible(true);
        add.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_ADD2ActionPerformed

    private void UPDATE3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_UPDATE3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_UPDATE3MouseClicked

    private void UPDATE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE3ActionPerformed
       int selectedRow = plotTable.getSelectedRow();
    if (selectedRow >= 0) {
        String plotID = plotTable.getValueAt(selectedRow, 0).toString(); // ID column
        PlotUPDATE updateFrame = new PlotUPDATE(); // Pass ID to constructor
        updateFrame.setVisible(true);
        updateFrame.setLocationRelativeTo(null);
        this.dispose();
    } else {
        JOptionPane.showMessageDialog(this, "Please select a plot to update.");
    }
    }//GEN-LAST:event_UPDATE3ActionPerformed

    private void SEARCHBAR2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCHBAR2MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCHBAR2MouseClicked

    private void statusMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_statusMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_statusMouseClicked

    private void statusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusActionPerformed
      int selectedRow = plotTable.getSelectedRow();
    if (selectedRow >= 0) {
        String plotID = plotTable.getValueAt(selectedRow, 0).toString();
        try {
           Connection conn = config.getConnection();

if (conn == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed!");
    return;
}
            String sql = "UPDATE Plot SET status = 1 WHERE plot_id = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, plotID);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Plot approved successfully!");
            loadTableData(); // refresh table
            pst.close();
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Failed to approve plot: " + ex.getMessage());
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a plot to approve.");
    }
    }//GEN-LAST:event_statusActionPerformed

    private void DELETE3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DELETE3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETE3MouseClicked

    private void DELETE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE3ActionPerformed
        int selectedRow = plotTable.getSelectedRow();
    if (selectedRow >= 0) {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            String plotID = plotTable.getValueAt(selectedRow, 0).toString(); // ID column
            try {
              Connection conn = config.getConnection();

if (conn == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed!");
    return;
}
                String sql = "DELETE FROM Plot WHERE plot_id=?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, plotID);
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Record deleted successfully!");
                loadTableData(); // refresh table
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error deleting record: " + ex.getMessage());
            }
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a plot to delete.");
    }
    }//GEN-LAST:event_DELETE3ActionPerformed

    private void Service5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Service5MouseClicked
        ServiceAdmin servicePage = new ServiceAdmin();
    servicePage.setVisible(true);
    servicePage.setLocationRelativeTo(null);
    this.dispose(); // closes current frame
    }//GEN-LAST:event_Service5MouseClicked

    private void SEARCH3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_SEARCH3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCH3MouseClicked

    private void SEARCH3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCH3ActionPerformed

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
            java.util.logging.Logger.getLogger(PlotAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PlotAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PlotAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PlotAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PlotAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD2;
    private javax.swing.JLabel Account2;
    private javax.swing.JButton DELETE3;
    private javax.swing.JLabel Pet;
    private javax.swing.JLabel PetOwner;
    private javax.swing.JLabel PlotAdmin;
    private javax.swing.JButton SEARCH3;
    private javax.swing.JTextField SEARCHBAR2;
    private javax.swing.JLabel Service5;
    private javax.swing.JButton UPDATE3;
    private javax.swing.JLabel UserAccount2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable plotTable;
    private javax.swing.JButton refreshTable2;
    private javax.swing.JButton status;
    // End of variables declaration//GEN-END:variables
}
