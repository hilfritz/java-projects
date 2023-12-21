package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.corba.SysawDissemTechAlarm;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Date;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - DissemAlarmMgtWindow</p>
 * <p>Description: GUI for user to manage Dissem technical alarms.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101026 HG     Initial creation
 */

public class DissemAlarmMgtWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(DissemAlarmMgtWindow.class);
    private static DissemAlarmMgtWindow instance;
    private String windowTitle = "Dissem Tech Alarm Management";
    private short locationX = 300;
    private short locationY = 100;
    private int startIndex;
    private int totalPage;
    private int pageNumber;
    private final short irPerPage = 30;
    private final String[] colNames = new String[]{"Alarm ID", "Hidden", "Type", "Road Name", "VMS Message", "Start Time", "End Time", "Node ID"};
    private JPopupMenu popupMenuHide = new JPopupMenu();
    private JPopupMenu popupMenuUnHide = new JPopupMenu();
    private String hideDissemIRcmd = "Hide this Tech Alarm";
    private String unhideDissemIRcmd = "Unhide this Alarm";
    private SysawDissemTechAlarm[] dissemAlarms;

    private DissemAlarmMgtWindow() {
        initComponents();
        init();
    }

    public static DissemAlarmMgtWindow getInstance() {
        if (instance == null) {
            instance = new DissemAlarmMgtWindow();
        } else if (instance.isClosed) {
            instance = new DissemAlarmMgtWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        DissemAlarmMgtWindow.getInstance().setVisible(true);
        setDissemAlarmList();
        loadAllDissemAlarm();
    }

    private void init() {
        setTitle(windowTitle);
        setLocation(locationX, locationY);
        setClosable(true);

        MouseListener popupListener = new PopupListener();
        jTableDissemAlarm.addMouseListener(popupListener);

        JMenuItem menuItemHide = new JMenuItem(hideDissemIRcmd);
        JMenuItem menuItemUnHide = new JMenuItem(unhideDissemIRcmd);

        menuItemHide.addActionListener(new RightClickActionAdapter());
        menuItemUnHide.addActionListener(new RightClickActionAdapter());

        popupMenuHide.add(menuItemHide);
        popupMenuUnHide.add(menuItemUnHide);
        
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
    }

    private void setDissemAlarmList() {
        dissemAlarms = TimCorbaClient.getInstance().getAllDissemAlarms();
    }

    private void loadAllDissemAlarm() {
        if (dissemAlarms == null || dissemAlarms.length == 0) {
            String _msg = "No Dissem Tech Alarm found.";
            LOG.debug("Empty dissem alarm list found.");
            showErrWindow(instance, _msg);
        } else {
            DefaultTableModel model = getDissemIRTableModel();
            totalPage = dissemAlarms.length / irPerPage + 1;
            pageNumber = 1;
            int endIndex = 0;
            if (totalPage > 1) {
                endIndex = irPerPage;
            } else {
                endIndex = dissemAlarms.length;
                jLabel3.setVisible(false);
            }
            jLabel2.setText("Page 1 of " + totalPage);
            for (int k = 0; k < endIndex; k++) {
                SysawDissemTechAlarm alarm = dissemAlarms[k];
                model.addRow(createObjectArray(alarm));
            }
            startIndex = endIndex;
            pageNumber++;
            jTableDissemAlarm.setModel(model);
        }
    }

    private void loadNextPage() {
        if (startIndex < dissemAlarms.length) {
            DefaultTableModel model = getDissemIRTableModel();
            jLabel2.setText("Page " + pageNumber + " of " + totalPage);
            jLabel3.setVisible(true);
            int endIndex = 0;
            if (startIndex + irPerPage < dissemAlarms.length) {
                endIndex = startIndex + irPerPage;
            } else {
                endIndex = dissemAlarms.length;
            }
            for (int k = 0; k < endIndex; k++) {
                SysawDissemTechAlarm alarm = dissemAlarms[k];
                model.addRow(createObjectArray(alarm));
            }
            startIndex = endIndex;
            pageNumber++;
            jTableDissemAlarm.setModel(model);
        }
    }

    private Object[] createObjectArray(SysawDissemTechAlarm alarm){
        return new Object[]{
            alarm.id,
            !alarm.isHidden,
            alarm.type,
            alarm.road_name,
            alarm.msg,
            alarm.s_dt == -1 ? null : new Date(alarm.s_dt),
            alarm.e_dt == -1 ? null : new Date(alarm.e_dt),
            alarm.node_id
        };
    }

    private void deleteRowActionPerformed(ActionEvent e) {
        doChangeDissemAlarmStatus();
    }

    private void doChangeDissemAlarmStatus() {
        int row = -1;
        try {
            row = jTableDissemAlarm.getSelectedRow();
        } catch (Exception e) {
            LOG.debug("No IR is selected.");
        }
        if (row == -1) {
            return;
        }
        Boolean alarmIshidden = (Boolean) jTableDissemAlarm.getValueAt(row, 1);
        String alarmId = (String) jTableDissemAlarm.getValueAt(row, 0);
        String _msg = "";
        if (alarmIshidden) {
            _msg = "Are you sure to unhide this tech alarm from Dissem users?\n\n";
            _msg = _msg + "Dissem users will be able to see this alarm if its Hidden status is changed to false.\n";
        } else {
            _msg = "Are you sure to hide this tech alarm from all Dissem users?\n\n";
            _msg = _msg + "All Dissem users will NOT be able to see this alarm if its Hidden status is changed to true.\n";
        }
        int res = showComfirmationDialog(instance, _msg);
        if (res == JOptionPane.YES_OPTION) {
            boolean result = TimCorbaClient.getInstance().changeDissemAlarmStatus(alarmId, alarmIshidden);
            if (!result) {
                _msg = "Update of Dissem tech alarm status failed due to a fatal error.Please check log file for details.";
                showErrWindow(instance, _msg);
            } else {
                setDissemAlarmList();
                loadAllDissemAlarm();
                _msg = "Update of Dissem Tech Alarm status is successful.";
                showInfoWindow(instance, _msg);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDissemAlarm = new javax.swing.JTable();
        jButtonChangeStatus = new javax.swing.JButton();
        jButtonRefresh = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        jTableDissemAlarm.setAutoCreateRowSorter(true);
        jTableDissemAlarm.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "IR ID", "Hidden", "Type", "Road Name", "VMS Message", "Start Time", "End Time", "Node ID"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDissemAlarm.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTableDissemAlarm.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTableDissemAlarm);

        jButtonChangeStatus.setText("Hide/Unhide");
        jButtonChangeStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonChangeStatusActionPerformed(evt);
            }
        });

        jButtonRefresh.setText("Refresh");
        jButtonRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRefreshActionPerformed(evt);
            }
        });

        jLabel1.setText("Hide/unhide Dissem Tech Alarm  by right click. Sort by click on column name.");

        jLabel2.setText("Page 1 of ");

        jLabel3.setText("Next Page");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 605, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButtonChangeStatus)
                        .addGap(41, 41, 41)
                        .addComponent(jButtonRefresh)
                        .addGap(284, 284, 284))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 374, Short.MAX_VALUE)
                        .addGap(90, 90, 90)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonChangeStatus)
                    .addComponent(jButtonRefresh))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked

        loadNextPage();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jButtonRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRefreshActionPerformed

        setDissemAlarmList();
        loadAllDissemAlarm();
    }//GEN-LAST:event_jButtonRefreshActionPerformed

    private void jButtonChangeStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonChangeStatusActionPerformed

        doChangeDissemAlarmStatus();
    }//GEN-LAST:event_jButtonChangeStatusActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonChangeStatus;
    private javax.swing.JButton jButtonRefresh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDissemAlarm;
    // End of variables declaration//GEN-END:variables

    private DefaultTableModel getDissemIRTableModel() {
        return new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                colNames) {

            boolean[] canEdit = new boolean[]{
                false, false, false, false, false, false, false
            };

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        };
    }

    class RightClickActionAdapter implements ActionListener {

        public void actionPerformed(ActionEvent e) {
            instance.deleteRowActionPerformed(e);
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
                int row = jTableDissemAlarm.getSelectedRow();
                Boolean irIshidden = (Boolean) jTableDissemAlarm.getValueAt(row, 1);
                if (irIshidden) {
                    popupMenuUnHide.show(e.getComponent(), e.getX(), e.getY());
                } else {
                    popupMenuHide.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        }
    }
}
