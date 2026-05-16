/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package clubconnect;
import javax.swing.JOptionPane;
import java.sql.Connection;
import DBConnection.DBConn;
import java.awt.Component;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import java.awt.event.MouseEvent;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author nthab
 */


public class AdminDashboard extends javax.swing.JFrame {
    private DefaultTableModel tableModel;
     //private javax.swing.JTable tblAdmin;
    
  

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminDashboard.class.getName());

    /**
     * Creates new form AdminDashboard
     */
    public AdminDashboard() {
        
    initComponents(); // NetBeans auto-generated GUI setup

     btnViewClubs.addActionListener(evt -> btnViewClubsActionPerformed(evt));
    btnManageUsers.addActionListener(evt -> btnManageUsersActionPerformed(evt));
    btnSearchMember.addActionListener(evt -> btnSearchMembersActionPerformed(evt));

    btnLogout.addActionListener(evt -> btnLogoutActionPerformed(evt));



    
    // 1️initialize table model
    tableModel = new DefaultTableModel(
        new Object[][] {}, 
        new String[] {"ID", "Club_name", "description", "Status","Approve"}
    ) {
        boolean[] canEdit = new boolean[] {false, false, false, false, true};

        @Override
       
        public boolean isCellEditable(int row, int column) {
            return canEdit[4];
        }
    };
    
    

    // set table to jframe
    tblAdmin.setModel(tableModel);

    // add mouse listener
    tblAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            tblAdminMouseClicked(evt); // handle approve clicks
}
        
        
    });
    
    // attach action listeners to buttons
         btnViewClubs.addActionListener(evt -> btnViewClubsActionPerformed(evt));
    btnManageUsers.addActionListener(evt -> btnManageUsersActionPerformed(evt));
    btnSearchMember.addActionListener(evt -> btnSearchMembersActionPerformed(evt));
    
    btnLogout.addActionListener(evt -> btnLogoutActionPerformed(evt));
}

    
     

      
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnManageUsers = new javax.swing.JButton();
        btnViewReports = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        btnSearchMember = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAdmin = new javax.swing.JTable();
        btnViewClubs = new javax.swing.JButton();
        btnBudget = new javax.swing.JButton();
        btnSendNotification = new javax.swing.JButton();
        btnLeaderRegister = new javax.swing.JButton();

        jButton1.setText("jButton1");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(jTable2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Welcome Admin");

        btnManageUsers.setText("Manage Users");
        btnManageUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageUsersActionPerformed(evt);
            }
        });

        btnViewReports.setText("View Reports");

        btnLogout.setText("Logout");

        btnSearchMember.setText("Search Member");

        tblAdmin.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblAdmin);

        btnViewClubs.setText("View Clubs");
        btnViewClubs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewClubsActionPerformed(evt);
            }
        });

        btnBudget.setText("Approve Budget");

        btnSendNotification.setText("Send Notification");

        btnLeaderRegister.setText("LeaderRegister");
        btnLeaderRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLeaderRegisterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(425, 425, 425)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnViewClubs)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnManageUsers)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSearchMember)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnLeaderRegister)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBudget, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnViewReports)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSendNotification)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLogout)))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel1)
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnViewClubs)
                    .addComponent(btnManageUsers)
                    .addComponent(btnSearchMember)
                    .addComponent(btnLeaderRegister)
                    .addComponent(btnBudget)
                    .addComponent(btnViewReports)
                    .addComponent(btnSendNotification)
                    .addComponent(btnLogout))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 407, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(60, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnViewClubsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewClubsActionPerformed
         try (Connection conn = DBConn.getConnection()) {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new Object[]{"club_id", "club_name", "description", "status", "Action"});

        // Load all clubs
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM clubs");
        while (rs.next()) {
            String status = rs.getString("status");
            tableModel.addRow(new Object[]{
                rs.getInt("club_id"),
                rs.getString("club_name"),
                rs.getString("description"),
                status == null ? "" : status,
                status == null || status.equalsIgnoreCase("approved") ? "" : "Approve"
            });
        }

        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No clubs to view.");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    }
}

// Handle clicking inside the table (to approve)
private void tblAdminMouseClicked(java.awt.event.MouseEvent evt) {                                     
    int row = tblAdmin.rowAtPoint(evt.getPoint());
    int col = tblAdmin.columnAtPoint(evt.getPoint());

    // Admin clicked "Approve" column
    if (col == 4) { 
        String action = (String) tblAdmin.getValueAt(row, 4);
        if ("Approve".equalsIgnoreCase(action)) {
            int clubId = (int) tblAdmin.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to approve this club?", 
                "Approve Club", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try (Connection conn = DBConn.getConnection()) {
                    // Update club status to 'approved'
                    PreparedStatement ps = conn.prepareStatement("UPDATE clubs SET status='approved' WHERE club_id=?");
                    ps.setInt(1, clubId);
                    ps.executeUpdate();

                    // Refresh the table row to show "approved"
                    String status = "approved";
                    if (tblAdmin.getValueAt(row, 0) instanceof Integer) {
                        status = tblAdmin.getValueAt(row, 3).toString();
                    } else {
                        status = tblAdmin.getValueAt(row, 3).toString();
                    }
                    tblAdmin.setValueAt(status, row, 3);
                    tblAdmin.setValueAt("", row, 4);
                    JOptionPane.showMessageDialog(this, "Club approved successfully!");
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                }
            }
        }
    }
}




class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() { setOpaque(true); }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {
        setText((value == null) ? "" : value.toString());
        return this;
    }
}

class ButtonEditor extends DefaultCellEditor {
    private JButton button;
    private JTable table;
    private String actionType;
    private int row;

    public ButtonEditor(JTable table, String actionType) {
        super(new JCheckBox()); // dummy
        this.table = table;
        this.actionType = actionType;
        button = new JButton(actionType);
        button.setOpaque(true);
        button.addActionListener(e -> performAction());
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        this.row = row;
        this.actionType = (value != null) ? value.toString() : "Edit";
        button.setText(this.actionType);
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return actionType;
    }

    private void performAction() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        int userId = (int) table.getValueAt(row, 0);

        try (Connection conn = DBConn.getConnection()) {
            if ("Delete".equalsIgnoreCase(actionType)) {
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Are you sure you want to delete this user?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    PreparedStatement ps = conn.prepareStatement("DELETE FROM users WHERE user_id=?");
                    ps.setInt(1, userId);
                    ps.executeUpdate();
                    model.removeRow(row);
                    JOptionPane.showMessageDialog(null, "User deleted successfully!");
                }

            } else if ("Edit".equalsIgnoreCase(actionType)) {
                JTextField emailField = new JTextField((String) table.getValueAt(row, 1));
                JTextField passwordField = new JTextField((String) table.getValueAt(row, 2));
                JTextField roleField = new JTextField((String) table.getValueAt(row, 3));

                JPanel panel = new JPanel(new java.awt.GridLayout(3, 2));
                panel.add(new JLabel("Email:")); panel.add(emailField);
                panel.add(new JLabel("Password:")); panel.add(passwordField);
                panel.add(new JLabel("Role:")); panel.add(roleField);

                int result = JOptionPane.showConfirmDialog(null, panel, "Edit User", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    PreparedStatement ps = conn.prepareStatement(
                        "UPDATE users SET email=?, password=?, role=? WHERE user_id=?"
                    );
                    ps.setString(1, emailField.getText());
                    ps.setString(2, passwordField.getText());
                    ps.setString(3, roleField.getText());
                    ps.setInt(4, userId);
                    ps.executeUpdate();

                    model.setValueAt(emailField.getText(), row, 1);
                    model.setValueAt(passwordField.getText(), row, 2);
                    model.setValueAt(roleField.getText(), row, 3);

                    JOptionPane.showMessageDialog(null, "User updated successfully!");
                }

            } else if ("Promote".equalsIgnoreCase(actionType)) {
                PreparedStatement ps = conn.prepareStatement(
                    "UPDATE users SET role='Leader' WHERE user_id=?"
                );
                ps.setInt(1, userId);
                ps.executeUpdate();

                model.setValueAt("Leader", row, 3);
                model.setValueAt("", row, 6); // remove Promote button
                JOptionPane.showMessageDialog(null, "User promoted to Leader successfully!");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error performing action: " + e.getMessage());
        }

        fireEditingStopped();
    }
}


// Search Members button (example with a prompt)
private void btnSearchMembersActionPerformed(java.awt.event.ActionEvent evt) {
    String searchTerm = JOptionPane.showInputDialog("Enter member email to search:");
    if (searchTerm == null || searchTerm.trim().isEmpty()) return;

    try (Connection conn = DBConn.getConnection()) {
        tableModel.setRowCount(0);
        tableModel.setColumnIdentifiers(new Object[]{
            "User ID", "Email", "Role", "Club Joined", "Club Status"
        });

        String sql = """
            SELECT u.user_id, u.email, u.role, 
                   COALESCE(c.club_name, 'Not Joined') AS club_name,
                   COALESCE(mc.status, 'N/A') AS join_status
            FROM users u
            LEFT JOIN member_clubs mc ON u.user_id = mc.user_id
            LEFT JOIN clubs c ON mc.club_id = c.club_id
            WHERE u.email LIKE ?
            """;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, "%" + searchTerm + "%");
        ResultSet rs = ps.executeQuery();

        boolean found = false;
        while (rs.next()) {
            found = true;
            tableModel.addRow(new Object[]{
                rs.getInt("user_id"),
                rs.getString("email"),
                rs.getString("role"),
                rs.getString("club_name"),
                rs.getString("join_status")
            });
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "No member found with that email.");
        } else {
            JOptionPane.showMessageDialog(this, "Search results loaded successfully.");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error searching member: " + e.getMessage());
        e.printStackTrace();
    }
}


// Logout button
private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
    new LoginForm().setVisible(true);
    this.dispose();

    }//GEN-LAST:event_btnViewClubsActionPerformed

    private void btnLeaderRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLeaderRegisterActionPerformed
        // TODO add your handling code here:                                               
    new LeaderRegister().setVisible(true);
    this.dispose(); // closes admin dashboard (optional)

    }//GEN-LAST:event_btnLeaderRegisterActionPerformed

    private void btnManageUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageUsersActionPerformed
        // TODO add your handling code here:
         // Table model with columns: user_id, email, password, role, Edit, Delete, Promote
    DefaultTableModel model = new DefaultTableModel(
        new Object[]{"user_id", "email", "password", "role", "Edit", "Delete", "Promote"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int col) {
            // Only Edit, Delete, Promote columns are editable
            return col == 4 || col == 5 || col == 6;
        }
    };

    tblAdmin.setModel(model);

    // Load users from database
    try (Connection conn = DBConn.getConnection()) {
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM users");
        while (rs.next()) {
            String role = rs.getString("role");
            String promoteText = role.equalsIgnoreCase("Member") ? "Promote" : "";
            model.addRow(new Object[]{
                rs.getInt("user_id"),
                rs.getString("email"),
                rs.getString("password"),
                role,
                "Edit",
                "Delete",
                promoteText
            });
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
    }

    // Set button renderers and editors
    tblAdmin.getColumn("Edit").setCellRenderer(new ButtonRenderer());
    tblAdmin.getColumn("Edit").setCellEditor(new ButtonEditor(tblAdmin, "Edit"));

    tblAdmin.getColumn("Delete").setCellRenderer(new ButtonRenderer());
    tblAdmin.getColumn("Delete").setCellEditor(new ButtonEditor(tblAdmin, "Delete"));

    tblAdmin.getColumn("Promote").setCellRenderer(new ButtonRenderer());
    tblAdmin.getColumn("Promote").setCellEditor(new ButtonEditor(tblAdmin, "Promote"));

    }//GEN-LAST:event_btnManageUsersActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new AdminDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBudget;
    private javax.swing.JButton btnLeaderRegister;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManageUsers;
    private javax.swing.JButton btnSearchMember;
    private javax.swing.JButton btnSendNotification;
    private javax.swing.JButton btnViewClubs;
    private javax.swing.JButton btnViewReports;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable tblAdmin;
    // End of variables declaration//GEN-END:variables
}
