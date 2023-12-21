package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.corba.SysawDissemIR;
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
 * <p>Title: SYSAW - DissemIRMgtWindow</p>
 * <p>Description: GUI for user to manage Dissem IR.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101102 HG     Initial creation
 */
public class DissemIRMgtWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(DissemIRMgtWindow.class);
    private static DissemIRMgtWindow instance;
    private String windowTitle = "Dissem IR Management";
    private  short locationX = 250;
    private  short locationY = 120;
    private  int startIndex;
    private  int totalPage;
    private  int pageNumber;
    private final  short irPerPage = 30;
    private final  String[] colNames = new String[]{
        "IR ID", "Hidden", "Type", "Road Name", "VMS Message", "Start Time", "End Time", "UP_Point", "DN_Point", "Source"
    };
    private static JPopupMenu popupMenuHide = new JPopupMenu();
    private static JPopupMenu popupMenuUnHide = new JPopupMenu();
    private static String hideDissemIRcmd = "Hide this IR";
    private static String unhideDissemIRcmd = "Unhide this IR";
    private static SysawDissemIR[] dissemIRs;

    private DissemIRMgtWindow() {
        initComponents();
        init();
    }

    public static DissemIRMgtWindow getInstance() {
        if (instance == null) {
            instance = new DissemIRMgtWindow();
        } else if (instance.isClosed) {
            instance = new DissemIRMgtWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        DissemIRMgtWindow.getInstance().setVisible(true);
        setDissemIRList();
        loadAllDissemIR();
    }
    
    private void init() {
        setTitle(windowTitle);
        setLocation(locationX, locationY);
        setClosable(true);

        MouseListener popupListener = new PopupListener();
        jTableDissemIR.addMouseListener(popupListener);

        JMenuItem menuItemHide = new JMenuItem(hideDissemIRcmd);
        JMenuItem menuItemUnHide = new JMenuItem(unhideDissemIRcmd);

        menuItemHide.addActionListener(new RightClickActionAdapter());
        menuItemUnHide.addActionListener(new RightClickActionAdapter());

        popupMenuHide.add(menuItemHide);
        popupMenuUnHide.add(menuItemUnHide);
        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
    }

    private void setDissemIRList() {
        dissemIRs = TimCorbaClient.getInstance().getAllDissemIRs();
    }

    private void loadAllDissemIR() {
        if (dissemIRs == null || dissemIRs.length == 0) {
            String _msg = "No Dissem IR found.";
            LOG.debug("Empty dissemIR list found.");
            showErrWindow(instance, _msg);
        } else {
            DefaultTableModel model = getDissemIRTableModel();
            totalPage = dissemIRs.length / irPerPage + 1;
            pageNumber = 1;
            int endIndex = 0;
            if (totalPage > 1) {
                endIndex = irPerPage;
            } else {
                endIndex = dissemIRs.length;
                jLabel3.setVisible(false);
            }
            jLabel2.setText("Page 1 of " + totalPage);
            for (int k = 0; k < endIndex; k++) {
                model.addRow(createObjectArray(dissemIRs[k]));
            }
            startIndex = endIndex;
            pageNumber++;
            jTableDissemIR.setModel(model);
        }
    }

    private void loadNextPage() {
        if (startIndex < dissemIRs.length) {
            DefaultTableModel model = getDissemIRTableModel();
            jLabel2.setText("Page " + pageNumber + " of " + totalPage);
            jLabel3.setVisible(true);
            int endIndex = 0;
            if (startIndex + irPerPage < dissemIRs.length) {
                endIndex = startIndex + irPerPage;
            } else {
                endIndex = dissemIRs.length;
            }
            for (int k = startIndex; k < endIndex; k++) {
                model.addRow(createObjectArray(dissemIRs[k]));
            }
            startIndex = endIndex;
            pageNumber++;
            jTableDissemIR.setModel(model);
        }
    }

    private Object[] createObjectArray(SysawDissemIR ir){
        return new Object[]{
            ir.id, 
            !ir.isHidden,
            ir.type,
            ir.road_name,
            ir.msg,
            ir.s_dt == -1 ? null : new Date(ir.s_dt),
            ir.e_dt == -1 ? null : new Date(ir.e_dt),
            ir.up_point,
            ir.dn_point,
            ir.source
        };
    }

    private void deleteRowActionPerformed(ActionEvent e) {
        doChangeDissemIRStatus();
    }

    private void doChangeDissemIRStatus() {
        int row = -1;
        try{
            row = jTableDissemIR.getSelectedRow();
        }catch(Exception e){
            LOG.debug("No IR is selected.");
        }
        if(row==-1) return;
        Boolean irIshidden = (Boolean) jTableDissemIR.getValueAt(row, 1);
        int irid = (Integer) jTableDissemIR.getValueAt(row, 0);
        String _msg = "";
        if (irIshidden) {
            _msg = "Are you sure to unhide this IR from Dissem users?\n\n";
            _msg = _msg + "Dissem users will be able to see this IR if its Hidden status is changed to false.\n";
        } else {
            _msg = "Are you sure to hide this IR from all Dissem users?\n\n";
            _msg = _msg + "All Dissem users will NOT be able to see this IR if its Hidden status is changed to true.\n";
        }
        int res = showComfirmationDialog(instance, _msg);
        if (res == JOptionPane.YES_OPTION) {
            boolean result = TimCorbaClient.getInstance().changeDissemIRStatus(irid, irIshidden);
            if (!result) {
                _msg = "Update of Dissem IR status failed due to a fatal error.Please check log file for details.";
                showErrWindow(instance, _msg);
            } else {
                setDissemIRList();
                loadAllDissemIR();
                _msg = "Update of Dissem IR status is successful.";
                showInfoWindow(instance, _msg);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDissemIR = new javax.swing.JTable();
        jButtonChangeStatus = new javax.swing.JButton();
        jButtonRefresh = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        jTableDissemIR.setAutoCreateRowSorter(true);
        jTableDissemIR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "IR ID", "Hidden", "Type", "Road Name", "VMS Message", "Start Time", "End Time", "UP_Point", "DN_Point", "Source"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableDissemIR.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTableDissemIR.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTableDissemIR);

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

        jLabel1.setText("Hide/unhide IR by right click.Sort by click on column name.");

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
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButtonChangeStatus)
                        .addGap(36, 36, 36)
                        .addComponent(jButtonRefresh)
                        .addGap(212, 212, 212))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 683, Short.MAX_VALUE)
                            .addContainerGap())
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 374, Short.MAX_VALUE)
                            .addGap(98, 98, 98)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(41, 41, 41)
                            .addComponent(jLabel3)
                            .addGap(21, 21, 21)))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonRefresh)
                    .addComponent(jButtonChangeStatus))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        
        loadNextPage();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jButtonRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRefreshActionPerformed
        
        setDissemIRList();
        loadAllDissemIR();
    }//GEN-LAST:event_jButtonRefreshActionPerformed

    private void jButtonChangeStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonChangeStatusActionPerformed
        
        doChangeDissemIRStatus();
    }//GEN-LAST:event_jButtonChangeStatusActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonChangeStatus;
    private javax.swing.JButton jButtonRefresh;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDissemIR;
    // End of variables declaration//GEN-END:variables

    private  DefaultTableModel getDissemIRTableModel() {
        return new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                colNames) {

            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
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
                int row = jTableDissemIR.getSelectedRow();
                Boolean irIshidden = (Boolean) jTableDissemIR.getValueAt(row, 1);
                if (irIshidden) {
                    popupMenuUnHide.show(e.getComponent(), e.getX(), e.getY());
                } else {
                    popupMenuHide.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        }
    }
}
