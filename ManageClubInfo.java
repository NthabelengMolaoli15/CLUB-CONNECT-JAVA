/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package clubconnect;

import DBConnection.DBConn;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author nthab
 */
public class ManageClubInfo extends javax.swing.JFrame {

   private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(ManageClubInfo.class.getName());

    private int leader_id = -1; // leader/admin id passed from dashboard

    public ManageClubInfo(int leader_id) {
        this.leader_id = leader_id;
        initComponents();
        setLocationRelativeTo(null);
        loadClubs();
        JOptionPane.showMessageDialog(this,
                "Tip: Double-click the Name or Description cell of an active club to edit.",
                "Hint", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Load leader/admin’s clubs including inactive ones */
    private void loadClubs() {
        if (leader_id == -1) return;

        try (Connection conn = DBConn.getConnection()) {
            String sql = "SELECT club_id, club_name, description, status FROM clubs WHERE leader_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, leader_id);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel model = new DefaultTableModel(
                    new Object[]{"Club ID", "Name", "Description", "Status"}, 0
            ) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    String status = (String) getValueAt(row, 3);
                    if ("inactive".equalsIgnoreCase(status)) return false; // inactive clubs are read-only
                    return column == 1 || column == 2; // Name & Description editable for active clubs
                }
            };

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("club_id"),
                        rs.getString("club_name"),
                        rs.getString("description"),
                        rs.getString("status")
                });
            }

            tblClubs.setModel(model);

            // Auto-save on edit
            tblClubs.getDefaultEditor(Object.class).addCellEditorListener(new javax.swing.event.CellEditorListener() {
                @Override
                public void editingStopped(javax.swing.event.ChangeEvent e) {
                    int row = tblClubs.getSelectedRow();
                    if (row != -1) saveClubChanges(row);
                }

                @Override
                public void editingCanceled(javax.swing.event.ChangeEvent e) {}
            });

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading clubs: " + e.getMessage());
        }
    }

    /** Save changes to club name or description */
    private void saveClubChanges(int row) {
        if (row == -1) return;

        int club_id = (int) tblClubs.getValueAt(row, 0);
        String club_name = (String) tblClubs.getValueAt(row, 1);
        String description = (String) tblClubs.getValueAt(row, 2);

        try (Connection conn = DBConn.getConnection()) {
            String sql = "UPDATE clubs SET club_name = ?, description = ? WHERE club_id = ? AND leader_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, club_name);
            ps.setString(2, description);
            ps.setInt(3, club_id);
            ps.setInt(4, leader_id);

            int updated = ps.executeUpdate();
            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Club updated successfully!");
                loadClubs();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed — are you this club’s leader?");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating club: " + e.getMessage());
        }
    }

    /** Deactivate selected club */
    private void deactivateClub() {
        int selectedRow = tblClubs.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a club to deactivate.");
            return;
        }

        String status = (String) tblClubs.getValueAt(selectedRow, 3);
        if ("inactive".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "This club is already inactive.");
            return;
        }

        int club_id = (int) tblClubs.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Deactivate this club?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection conn = DBConn.getConnection()) {
            String sql = "UPDATE clubs SET status = 'inactive' WHERE club_id = ? AND leader_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, club_id);
            ps.setInt(2, leader_id);
            int updated = ps.executeUpdate();

            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Club deactivated successfully!");
                loadClubs();
            } else {
                JOptionPane.showMessageDialog(this, "Could not deactivate club.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    /** Reactivate selected club */
    private void reactivateClub() {
        int selectedRow = tblClubs.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a club to reactivate.");
            return;
        }

        String status = (String) tblClubs.getValueAt(selectedRow, 3);
        if ("active".equalsIgnoreCase(status)) {
            JOptionPane.showMessageDialog(this, "This club is already active.");
            return;
        }

        int club_id = (int) tblClubs.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Reactivate this club?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection conn = DBConn.getConnection()) {
            String sql = "UPDATE clubs SET status = 'active' WHERE club_id = ? AND leader_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, club_id);
            ps.setInt(2, leader_id);
            int updated = ps.executeUpdate();

            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "Club reactivated successfully!");
                loadClubs();
            } else {
                JOptionPane.showMessageDialog(this, "Could not reactivate club.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    // UI Components

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnDeactivate = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClubs = new javax.swing.JTable();
        btnReactivate = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Club Info");

        btnDeactivate.setText("Deactivate");
        btnDeactivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeactivateActionPerformed(evt);
            }
        });

        tblClubs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblClubs);

        btnReactivate.setText("Reactivate");
        btnReactivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReactivateActionPerformed(evt);
            }
        });

        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(126, 126, 126))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(btnDeactivate)
                .addGap(26, 26, 26)
                .addComponent(btnReactivate)
                .addGap(34, 34, 34)
                .addComponent(btnBack)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDeactivate)
                    .addComponent(btnReactivate)
                    .addComponent(btnBack))
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(57, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void btnDeactivateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeactivateActionPerformed
        // TODO add your handling code here:
        deactivateClub(); // call the method that handles deactivation
    }//GEN-LAST:event_btnDeactivateActionPerformed

    private void btnReactivateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReactivateActionPerformed
        // TODO add your handling code here:                                            
    int selectedRow = tblClubs.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a club to reactivate.");
        return;
    }

    String status = (String) tblClubs.getValueAt(selectedRow, 3); // Status column
    if ("active".equalsIgnoreCase(status)) {
        JOptionPane.showMessageDialog(this, "This club is already active.");
        return;
    }

    int club_id = (int) tblClubs.getValueAt(selectedRow, 0); // Club ID
    int confirm = JOptionPane.showConfirmDialog(this,
            "Reactivate this club?", "Confirm", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    try (Connection conn = DBConn.getConnection()) {
        String sql = "UPDATE clubs SET status = 'active' WHERE club_id = ? AND leader_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, club_id);
        ps.setInt(2, leader_id);
        int updated = ps.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Club reactivated successfully!");
            loadClubs(); // Refresh table
        } else {
            JOptionPane.showMessageDialog(this, "Could not reactivate club.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }

    }//GEN-LAST:event_btnReactivateActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
           // Open the Leader Dashboard and pass the leader_id
    LeaderDashboard dashboard = new LeaderDashboard(leader_id);
    dashboard.setVisible(true);
    
    // Close the current ManageClubInfo window
    this.dispose();
        
    }//GEN-LAST:event_btnBackActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
           try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) { javax.swing.UIManager.setLookAndFeel(info.getClassName()); break; }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ManageClubInfo(1).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDeactivate;
    private javax.swing.JButton btnReactivate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblClubs;
    // End of variables declaration//GEN-END:variables
}
