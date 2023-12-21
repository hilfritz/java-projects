package itransport.sysaw.gui;

import itransport.sysaw.db.SYSAWDBConn;
import itransport.sysaw.utils.SYSAWPpty;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - DB Restoration and Configuration Window</p>
 * <p>Description: GUI for user to manage DB restoration and configuration</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101124  HG     Initial creation
 */

public class DBRestorationWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(DBRestorationWindow.class);
    private static DBRestorationWindow instance;
    private static final short locationX = 480;
    private static final short locationY = 100;
    private static final String windowTitle = "DB Restoration and Configuration";
    private SYSAWDBConn histConn = null;

    private DBRestorationWindow() {
        initComponents();
        init();
    }

    public static DBRestorationWindow getInstance(){
        if(instance==null || instance.isClosed){
            instance = new DBRestorationWindow();
        }
        return instance;
    }

    @Override
    public void showWindow(){
        setVisible(true);
    }

    private void init(){
        setLocation(locationX,locationY);
        setTitle(windowTitle);
        setClosable(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButtonRestoreHIST = new javax.swing.JButton();

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("DB Restoration"));

        jLabel1.setText("TIDM to HIST");

        jButtonRestoreHIST.setText("Restore Now");
        jButtonRestoreHIST.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRestoreHISTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButtonRestoreHIST, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jButtonRestoreHIST))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonRestoreHISTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRestoreHISTActionPerformed
        String _msg = "Are you sure to restore data from TIDM to HIST DB?\n\n";
        int res = showComfirmationDialog(instance, _msg);
        if (res == JOptionPane.YES_OPTION) {
            jButtonRestoreHIST.setEnabled(false);
            jButtonRestoreHIST.setText("Restoring in progress...");
            
            boolean success = doOPEHISTDataRestoration();
            
            if(success) {
                showInfoWindow(instance,"DB restoration is done.");
            } else {
                showErrWindow(instance, "DB restoration failed.");
            }
            
            jButtonRestoreHIST.setEnabled(true);
            jButtonRestoreHIST.setText("Restore Now");
        }
    }//GEN-LAST:event_jButtonRestoreHISTActionPerformed

    private boolean doOPEHISTDataRestoration() {
        try {
            histConn = SYSAWDBConn.getHistConnection();
            String csStmt = "call " + SYSAWPpty.dbResotoreSpTidmToHist + "(?)";
            LOG.info("Start executing the following the sql:" + csStmt);
            return executeSP(histConn, csStmt);
        } catch (SQLException ex) {
            LOG.error("Error while getting HIST DB connection", ex);
            return false;
        }
    }

    private boolean executeSP(SYSAWDBConn conn, String csStmt){
        try {
            String error_message = conn.executeCallableStatement(csStmt);
            if(error_message != null && !error_message.isEmpty()) {
                LOG.error("Error in restoration of db, msg=" + error_message);
                return false;
            } else {
                LOG.info("Success in stored procedure");
                return true;
            }
        } catch (SQLException ex) {
            LOG.error("Error while trying to restore data", ex);
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in executeSP()."
                            + e.getMessage(), e);
                }
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonRestoreHIST;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables

}
