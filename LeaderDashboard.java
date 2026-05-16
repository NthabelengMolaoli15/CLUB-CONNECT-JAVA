/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package clubconnect;

import DBConnection.DBConn;
import clubconnect.CreateClub;
import clubconnect.LoginForm;
import clubconnect.ManageClubInfo;
import clubconnect.ManageEvents;
import java.sql.Connection; // FIXED: correct import
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import javax.swing.JCheckBox;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author nthab
 */
public class LeaderDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LeaderDashboard.class.getName());
private int leader_id; // store logged-in leader ID
private JPanel clubsPanel;
    /**
     * Creates new form LeaderDashboard
     */
    public LeaderDashboard(int leader_id) {
        this.leader_id = leader_id; // assign the logged-in leader's ID
        initComponents();
          loadClubsForLeader();
        
    }
private void loadPendingMembers() {
        
    try (Connection conn = DBConn.getConnection()) {
        String sql = "SELECT mc.member_id, mc.name, mc.surname, c.club_name, mc.status " +
                     "FROM member_clubs mc " +
                     "JOIN clubs c ON mc.club_id = c.club_id " +
                     "WHERE c.leader_id = ? AND mc.status = 'pending'";
        
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, this.leader_id);
        ResultSet rs = stmt.executeQuery();

        // Define columns to display
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Member ID", "Name", "Surname", "Club", "Status", "Action"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Only "Action" column editable (for button)
            }
        };

        // Fill data from database
        while (rs.next()) {
            int id = rs.getInt("member_id");
            String name = rs.getString("name");
            String surname = rs.getString("surname");
            String club = rs.getString("club_name");
            String status = rs.getString("status");
            model.addRow(new Object[]{id, name, surname, club, status, "Approve"});
        }

        tblLeader.setModel(model);
        tblLeader.getColumn("Action").setCellRenderer(new ButtonRenderer());
        tblLeader.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading pending members: " + e.getMessage());
        e.printStackTrace();
    }
}

    // Renderer for Approve button
class ButtonRenderer extends javax.swing.JButton implements javax.swing.table.TableCellRenderer {
    public ButtonRenderer() { 
        setOpaque(true); 
    }

    @Override
    public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
                                                            boolean isSelected, boolean hasFocus,
                                                            int row, int column) {
        setText((value == null) ? "Approve" : value.toString());
        return this;
    }
}

// Editor for Approve button
class ButtonEditor extends javax.swing.DefaultCellEditor {
    protected javax.swing.JButton button;
    private String label;
    private boolean clicked;
    private int row;

    public ButtonEditor(javax.swing.JCheckBox checkBox) {
        super(checkBox);
        button = new javax.swing.JButton();
        button.setOpaque(true);
        button.addActionListener(e -> fireEditingStopped());
    }

    @Override
    public java.awt.Component getTableCellEditorComponent(javax.swing.JTable table, Object value,
                                                          boolean isSelected, int row, int column) {
        this.row = row;
        label = (value == null) ? "Approve" : value.toString();
        button.setText(label);
        clicked = true;
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        if (clicked) {
            // Approve logic
            int member_id = (int) tblLeader.getValueAt(row, 0); // member_id from table
            approveMember(member_id); // call method to update DB
        }
        clicked = false;
        return label;
    }

    @Override
    public boolean stopCellEditing() {
        clicked = false;
        return super.stopCellEditing();
    }

    @Override
    protected void fireEditingStopped() {
        super.fireEditingStopped();
    }
}
private void loadClubsForLeader() {
    try (Connection conn = DBConn.getConnection()) {
        String sql = "SELECT club_id, club_name, description, leader_id FROM clubs";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Club ID", "Club Name", "Description", "Leader ID", "Action"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only "Action" column editable
                return column == 4;
            }
        };

        while (rs.next()) {
            int clubId = rs.getInt("club_id");
            String name = rs.getString("club_name");
            String desc = rs.getString("description");
            int leaderId = rs.getInt("leader_id");

            // Add "Create Event" for leader-owned clubs, otherwise empty
            String action = (leaderId == this.leader_id) ? "Create Event" : "";
            model.addRow(new Object[]{clubId, name, desc, leaderId, action});
        }

        tblLeader.setModel(model);
        tblLeader.getColumn("Action").setCellRenderer(new ButtonRenderer());
        tblLeader.getColumn("Action").setCellEditor(new ButtonEditor(new JCheckBox()));

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading clubs: " + e.getMessage());
        e.printStackTrace();
    }
}
private void openManageEventForm(int club_id) {
        // open ManageEvents form and pass leader_id, club_id
        ManageEvents manage = new ManageEvents(leader_id, club_id);
        manage.setVisible(true);
        this.dispose();
    }

   

private void approveMember(int member_id) {
    try (Connection conn = DBConn.getConnection()) {
        String sql = "UPDATE member_clubs SET status = 'approved' WHERE member_id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, member_id);
        int updated = stmt.executeUpdate();
        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Member approved successfully!");
            loadPendingMembers(); // Refresh
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error approving member: " + e.getMessage());
        e.printStackTrace();
    }
}



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnManageEvents = new javax.swing.JButton();
        btnManageClubInfo = new javax.swing.JButton();
        btnAllocateBudget = new javax.swing.JButton();
        btnSendNotification = new javax.swing.JButton();
        btnTakeAttendance = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLeader = new javax.swing.JTable();
        btnCreateClubs = new javax.swing.JButton();
        btnGenerateReport = new javax.swing.JButton();
        btnApproveMember = new javax.swing.JButton();
        btnViewClubs = new javax.swing.JButton();

        jButton1.setText("jButton1");

        jButton2.setText("jButton2");

        jButton3.setText("jButton3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Welcome Leader");

        btnManageEvents.setText("Manage Events");
        btnManageEvents.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageEventsActionPerformed(evt);
            }
        });

        btnManageClubInfo.setText("Manage Club Info");
        btnManageClubInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageClubInfoActionPerformed(evt);
            }
        });

        btnAllocateBudget.setText("Allocate Budget");
        btnAllocateBudget.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAllocateBudgetActionPerformed(evt);
            }
        });

        btnSendNotification.setText("Send Notification");
        btnSendNotification.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendNotificationActionPerformed(evt);
            }
        });

        btnTakeAttendance.setText("Take Attendance");

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        tblLeader.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblLeader);

        btnCreateClubs.setText("Create Clubs");
        btnCreateClubs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateClubsActionPerformed(evt);
            }
        });

        btnGenerateReport.setText("Generate Club Report");
        btnGenerateReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateReportActionPerformed(evt);
            }
        });

        btnApproveMember.setText("Approve Member");
        btnApproveMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApproveMemberActionPerformed(evt);
            }
        });

        btnViewClubs.setText("View Clubs");
        btnViewClubs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewClubsActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(btnApproveMember)
                                .addGap(57, 57, 57)
                                .addComponent(btnCreateClubs, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(btnManageClubInfo)
                                .addGap(54, 54, 54)
                                .addComponent(btnManageEvents)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(165, 165, 165)
                                .addComponent(btnViewClubs)
                                .addGap(85, 85, 85)
                                .addComponent(btnTakeAttendance)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnGenerateReport)
                                .addGap(33, 33, 33)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(btnAllocateBudget))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnSendNotification)
                                .addGap(44, 44, 44)
                                .addComponent(btnLogout))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(417, 417, 417)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(127, 127, 127)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 630, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(187, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreateClubs)
                    .addComponent(btnApproveMember)
                    .addComponent(btnManageClubInfo)
                    .addComponent(btnManageEvents)
                    .addComponent(btnAllocateBudget))
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnLogout)
                        .addComponent(btnSendNotification))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnTakeAttendance)
                        .addComponent(btnGenerateReport)
                        .addComponent(btnViewClubs)))
                .addGap(58, 58, 58)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 305, Short.MAX_VALUE)
                .addGap(85, 85, 85))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAllocateBudgetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllocateBudgetActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAllocateBudgetActionPerformed

    private void btnManageEventsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageEventsActionPerformed
    
    }//GEN-LAST:event_btnManageEventsActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        new LoginForm().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnManageClubInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageClubInfoActionPerformed
        // TODO add your handling code here:
   ManageClubInfo manage = new ManageClubInfo(this.leader_id);
    manage.setVisible(true);
    }//GEN-LAST:event_btnManageClubInfoActionPerformed

    private void btnSendNotificationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendNotificationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnSendNotificationActionPerformed

    private void btnCreateClubsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateClubsActionPerformed
        // TODO add your handling code here:
     CreateClub createClubForm = new CreateClub();
    createClubForm.setLeaderId(this.leader_id); // pass the logged-in leader ID
    createClubForm.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnCreateClubsActionPerformed

    private void btnGenerateReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateReportActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGenerateReportActionPerformed

    private void btnApproveMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApproveMemberActionPerformed
        // TODO add your handling code here:
        
         loadPendingMembers(); 
    }//GEN-LAST:event_btnApproveMemberActionPerformed

    private void btnViewClubsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewClubsActionPerformed
        // TODO add your handling code here:
        loadClubsForLeader();

   
        
    }//GEN-LAST:event_btnViewClubsActionPerformed

    /*
     * @param args the command line arguments
     */
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAllocateBudget;
    private javax.swing.JButton btnApproveMember;
    private javax.swing.JButton btnCreateClubs;
    private javax.swing.JButton btnGenerateReport;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManageClubInfo;
    private javax.swing.JButton btnManageEvents;
    private javax.swing.JButton btnSendNotification;
    private javax.swing.JButton btnTakeAttendance;
    private javax.swing.JButton btnViewClubs;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblLeader;
    // End of variables declaration//GEN-END:variables
}
