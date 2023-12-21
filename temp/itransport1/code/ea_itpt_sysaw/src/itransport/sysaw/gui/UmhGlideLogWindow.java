
package itransport.sysaw.gui;

import itransport.sysaw.app.SYSAWAppMain;
import itransport.sysaw.db.SYSAWDBConn;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

public class UmhGlideLogWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(UmhGlideLogWindow.class);
    private static UmhGlideLogWindow instance;
    private String windowTitle = "UMH-GLIDE Log File Transfer Alert";
    private static short locationX = 400;
    private static short locationY = 350;
    private final static short alertPerPage = 30;
    private final static String[] colNames = new String[]{"ID", "Date/Time", "Description", "Ack by", "Ack Time"};

    private static int startIndex;
    private static int totalPage;
    private static int pageNumber;
    private static JPopupMenu popupMenu = new JPopupMenu();
    private static String ackCmd = "Ack This Alert";

    private static List<UMHGLIDELogAlert> alertList = new LinkedList<UMHGLIDELogAlert>();
    private final static String alertTableName = "dbo.UMH_GLIDE_LOG_ALERT";
    private static final String timeFormat = "yyyy-MM-dd HH:mm:ss";

    private UmhGlideLogWindow() {
        initComponents();
        init();
    }

    public static UmhGlideLogWindow getInstance() {
        if (instance == null) {
            instance = new UmhGlideLogWindow();
        } else if (instance.isClosed) {
            instance = new UmhGlideLogWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        UmhGlideLogWindow.getInstance().setVisible(true);
        instance.updateActiveAlertList();
        instance.updateAlertTable();
        instance.jTableAlert.setDefaultRenderer(Object.class, new ColorRenderer());
    }

    private void init() {
        setTitle(windowTitle);
        setLocation(locationX, locationY);

        MouseListener popupListener = new PopupListener();
        jTableAlert.addMouseListener(popupListener);
        
        JMenuItem menuItemAck = new JMenuItem(ackCmd);
        menuItemAck.addActionListener(new RightClickActionAdapter());
        popupMenu.add(menuItemAck);

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTableAlert = new javax.swing.JTable();
        jButtonShowActiveAlert = new javax.swing.JButton();
        jButtonShowAllAlert = new javax.swing.JButton();
        jButtonAckAlert = new javax.swing.JButton();
        jButtonRefreshAlert = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabelNextPage = new javax.swing.JLabel();

        setClosable(true);
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
                windowClosed(evt);
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });

        jTableAlert.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Date/Time", "Description", "Ack By", "Ack Time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableAlert.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
        jTableAlert.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTableAlert);

        jButtonShowActiveAlert.setText("Show Active Alert");
        jButtonShowActiveAlert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonShowActiveAlertActionPerformed(evt);
            }
        });

        jButtonShowAllAlert.setText("Show All Alert");
        jButtonShowAllAlert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonShowAllAlertActionPerformed(evt);
            }
        });

        jButtonAckAlert.setText("Ack");
        jButtonAckAlert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAckAlertActionPerformed(evt);
            }
        });

        jButtonRefreshAlert.setText("Refresh");
        jButtonRefreshAlert.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRefreshAlertActionPerformed(evt);
            }
        });

        jLabel1.setText("Ack alert by right click.");

        jLabel2.setText("Page 1 of");

        jLabelNextPage.setText("Next Page");
        jLabelNextPage.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelNextPageMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 556, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jButtonShowActiveAlert)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonShowAllAlert))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                        .addComponent(jLabelNextPage, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonAckAlert)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRefreshAlert)
                        .addContainerGap(102, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabelNextPage)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonShowActiveAlert)
                    .addComponent(jButtonShowAllAlert)
                    .addComponent(jButtonAckAlert)
                    .addComponent(jButtonRefreshAlert))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void windowClosed(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_windowClosed
        
        alertList.clear();
    }//GEN-LAST:event_windowClosed

    private void jLabelNextPageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelNextPageMouseClicked
        
        loadNextPage();
    }//GEN-LAST:event_jLabelNextPageMouseClicked

    private void jButtonShowActiveAlertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonShowActiveAlertActionPerformed
        
        updateActiveAlertList();
        updateAlertTable();
    }//GEN-LAST:event_jButtonShowActiveAlertActionPerformed

    private void jButtonShowAllAlertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonShowAllAlertActionPerformed
        
        updateAllAlertList();
        updateAlertTable();
    }//GEN-LAST:event_jButtonShowAllAlertActionPerformed

    private void jButtonAckAlertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAckAlertActionPerformed
        
        ackAlertActionPerformed(evt);
    }//GEN-LAST:event_jButtonAckAlertActionPerformed

    private void jButtonRefreshAlertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRefreshAlertActionPerformed
        
        updateActiveAlertList();
        updateAlertTable();
    }//GEN-LAST:event_jButtonRefreshAlertActionPerformed

    private void updateAlertTable(){
        DefaultTableModel model = getAlertTableModel();
        totalPage = alertList.size() / alertPerPage + 1;
        pageNumber = 1;
        int endIndex = 0;
        if (totalPage > 1) {
            endIndex = alertPerPage;
        } else {
            endIndex = alertList.size();
            jLabelNextPage.setVisible(false);
        }
        jLabel2.setText("Page 1 of " + totalPage);
        for (int k = 0; k < endIndex; k++) {
            addAlertToTable(alertList.get(k), model);
        }
        startIndex = endIndex;
        pageNumber++;
        jTableAlert.setModel(model);
    }

    private void loadNextPage() {
        if (startIndex < alertList.size()) {
            DefaultTableModel model = getAlertTableModel();
            jLabel2.setText("Page " + pageNumber + " of " + totalPage);
            jLabelNextPage.setVisible(true);
            int endIndex = 0;
            if (startIndex + alertPerPage < alertList.size()) {
                endIndex = startIndex + alertPerPage;
            } else {
                endIndex = alertList.size();
            }
            for (int k = startIndex; k < endIndex; k++) {
                addAlertToTable(alertList.get(k), model);
                
            }
            startIndex = endIndex;
            pageNumber++;
            jTableAlert.setModel(model);
        }
    }

    private void updateAllAlertList(){
        String sqlStr = "SELECT * FROM "+alertTableName;
        updateAlertList(sqlStr);
    }

    private void updateActiveAlertList(){
        String sqlStr = "SELECT * FROM "+alertTableName+" WHERE ACK_DATE IS NULL";
        updateAlertList(sqlStr);
    }

    private void updateAlertList(final String sqlStr) {
        SYSAWDBConn conn = null;
        OracleResultSet rs = null;
        try {
            conn = SYSAWDBConn.getLiveConnection();
            rs = conn.executeQuery(sqlStr);
            assignValueToAlertList(rs);
        } catch (SQLException ex) {
            LOG.error("Exception in excuting sql:" + sqlStr + "Exceptipn detail:" + ex.getMessage());
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection:"
                            + e.getMessage(), e);
                }
            }
        }
    }

    private void ackAlertActionPerformed(ActionEvent e) {
        int row = jTableAlert.getSelectedRow();
        int alertId = -1;
        try {
            alertId = (Integer) jTableAlert.getValueAt(row, 0);
        } catch (Exception ex) {
            showErrWindow(instance,"Please select a record.");
            return;
        }
        if (jTableAlert.getValueAt(row, 3) != null) {
            showErrWindow(instance,"This alert has already been acknowledged.");
            return;
        }
        if(SYSAWAppMain.getCurrentUser()==null){
            LOG.debug("User is not logged in.");
            showErrWindow(instance,"Please log in first.");
            LoginWindow.getInstance().showWindow();
        }else if (alertId > 0) {
            SYSAWDBConn conn = null;
            OracleResultSet rs = null;
            String userName = SYSAWAppMain.getCurrentUser().getUserName();
            String ackTime = getSystemDateTimeToString();
            String sqlStr = "UPDATE " + alertTableName + " SET ACK_DATE = " + ackTime + ", ACK_BY ='" + userName + "' WHERE ALERT_ID=" + alertId;
            try {
                conn = SYSAWDBConn.getLiveConnection();
                conn.executeUpdate(sqlStr);
                conn.commit();
                sqlStr = "SELECT * FROM " + alertTableName + " WHERE ACK_DATE IS NULL";
                rs = conn.executeQuery(sqlStr);
                assignValueToAlertList(rs);
                updateAlertTable();
            } catch (SQLException ex) {
                LOG.error("Exception in excuting sql:" + sqlStr + "Exceptipn detail:" + ex.getMessage());
            } finally {
                if (conn != null) {
                    try {
                        conn.dbClose();
                    } catch (Exception exc) {
                        LOG.error("Error to close db connection:"
                                + exc.getMessage(), exc);
                    }
                }
            }
        }
    }
    
    private void assignValueToAlertList(final OracleResultSet rs) throws SQLException {
        alertList.clear();
        while (rs.next()) {
            int id = rs.getInt("ALERT_ID");
            Date occTime = new Date(rs.getTimestamp("OCCUR_DATE").getTime());
            String des = rs.getString("DESCRIPTION");
            UMHGLIDELogAlert alert = new UMHGLIDELogAlert(id, occTime, des);
            if (rs.getTimestamp("ACK_DATE") != null) {
                alert.ackTime = new Date(rs.getTimestamp("ACK_DATE").getTime());
                alert.ackBy = rs.getString("ACK_BY");
            }
            alertList.add(alert);
        }
    }

    private void addAlertToTable(final UMHGLIDELogAlert alert, DefaultTableModel model){
        Object[] data = new Object[]{
            alert.id, alert.occurTime, alert.description, alert.ackBy, alert.ackTime
        };
        model.addRow(data);
    }

    private static String getSystemDateTimeToString() {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
        String nowStr = sdf.format(cal.getTime());
        return "to_date('" + nowStr + "','YYYY-MM-DD HH24:MI:SS')";
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAckAlert;
    private javax.swing.JButton jButtonRefreshAlert;
    private javax.swing.JButton jButtonShowActiveAlert;
    private javax.swing.JButton jButtonShowAllAlert;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelNextPage;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableAlert;
    // End of variables declaration//GEN-END:variables

    private  DefaultTableModel getAlertTableModel() {
        DefaultTableModel model = new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                colNames) {

                    boolean[] canEdit = new boolean[]{
                        false, false, false, false, false
                    };

                    @Override
                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit[columnIndex];
                    }

                    @Override
                    public void fireTableRowsUpdated(int firstRow, int lastRow) {
                        
                    }


                };
        return model;
    }



    class RightClickActionAdapter implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            instance.ackAlertActionPerformed(e);
        }
    }

    class PopupListener extends MouseAdapter {

        @Override
        public void mousePressed(MouseEvent e) {
            showPopup(e);
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            showPopup(e);
        }

        private void showPopup(MouseEvent e) {
            if (e.isPopupTrigger()) {
                int row = jTableAlert.getSelectedRow();
                if(jTableAlert.getValueAt(row, 3)==null){
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        }
    }

    class UMHGLIDELogAlert{
        public int id;
        public Date occurTime;
        public String description;
        public Date ackTime;
        public String ackBy;

        public UMHGLIDELogAlert(int alertId, Date time, String des){
            id = alertId;
            occurTime = time;
            description = des;
        }
    }

    class ColorRenderer extends DefaultTableCellRenderer {

        public ColorRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component renderer = super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus, row, column);
            if (!isSelected) {
                if (table.getModel().getValueAt(row, 3) == null) {
                    renderer.setBackground(Color.pink);
                } else {
                    renderer.setBackground(null);
                }
            }
            return renderer;
        }
    }
}
