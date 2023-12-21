package itransport.sysaw.gui;

import itransport.sysaw.db.DB_Equipment;
import itransport.sysaw.db.Equipment;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.RowSorter.SortKey;
import javax.swing.SortOrder;
import javax.swing.table.AbstractTableModel;
import org.apache.log4j.Logger;
/**
 * <p>Title: SYSAW - LinkIdEquipIdMismatchWindow</p>
 * <p>Description: GUI for user to update link id and equipment id mismatch.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      201011113 HG     Initial creation
 */
public class LinkIdEquipIdMismatchWindow extends SYSAWFrame {
    private static final Logger LOG = Logger.getLogger(LinkIdEquipIdMismatchWindow.class);
    private static LinkIdEquipIdMismatchWindow instance;
    private String windowTitle = "Check for LinkId and EquipmentId Mismatch";
    private static short locationX = 200;
    private static short locationY = 150;

    private EquipmentTableModel equipmentTableModel = new EquipmentTableModel();

    private LinkIdEquipIdMismatchWindow() {
        initComponents();
        init();
    }

    public static LinkIdEquipIdMismatchWindow getInstance() {
        if (instance == null) {
            instance = new LinkIdEquipIdMismatchWindow();
        } else if (instance.isClosed) {
            instance = new LinkIdEquipIdMismatchWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        loadMismatchEquipments();
        setVisible(true);
    }

    private void init() {
        setTitle(windowTitle);
        setLocation(locationX, locationY);

        equipmentsTable.setModel(equipmentTableModel);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        equipmentsTable = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setClosable(true);
        setAutoscrolls(true);

        equipmentsTable.setAutoCreateRowSorter(true);
        equipmentsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        equipmentsTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        equipmentsTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                doubleClickedToSetLinkId(evt);
            }
        });
        jScrollPane1.setViewportView(equipmentsTable);

        jLabel1.setText("Double click to update link id.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 391, Short.MAX_VALUE)
                    .addComponent(jLabel1))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void doubleClickedToSetLinkId(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doubleClickedToSetLinkId
        if (equipmentsTable.getSelectedRow() != -1 && isDoubleClickLeftMouseButton(evt)) {
            int selectedRowIndex = equipmentsTable.getSelectedRow();
            selectedRowIndex = equipmentsTable.convertRowIndexToModel(selectedRowIndex);

            Equipment equipment = equipmentTableModel.getEquipment(selectedRowIndex);
            String msg = "Please enter a Link ID to map to this Equipment ID: " + equipment.getEquipmentId();
            String input = showInputWindow(instance, msg);

            if (input != null && !input.trim().isEmpty()) {
                int linkId = getIntFromString(input);
                if (linkId != -1) {
                    msg = "Do you want to assign Link ID: " + linkId + " to Equipment ID: " + equipment.getEquipmentId() + "?";
                    if (showComfirmationDialog(instance, msg) == JOptionPane.YES_OPTION) {
                        equipment = (Equipment) equipment.clone();
                        equipment.setLinkId(linkId);
                        if (DB_Equipment.assignLinkIdToEquipment(equipment)) {
                            showInfoWindow(instance, "Link ID: " + linkId + " has been successfully assigned to Equpipment ID: " + equipment.getEquipmentId());
                            equipmentTableModel.removeMismatchEquipment(selectedRowIndex);
                        } else {
                            showErrWindow(instance, "Link ID: " + linkId + " has not been successfully assigned to Equpipment ID: " + equipment.getEquipmentId());
                        }
                    }
                } else {
                    showErrWindow(instance, "Please enter a valid Link ID (numbers only)");
                }
            }
        }
    }//GEN-LAST:event_doubleClickedToSetLinkId

    private boolean isDoubleClickLeftMouseButton(MouseEvent evt) {
        boolean isDoubleClicked = evt.getClickCount() == 2;
        boolean isLeftMouseButtonOnly = evt.getButton() == MouseEvent.BUTTON1 && !evt.isAltDown() && !evt.isControlDown() && !evt.isShiftDown();

        return isDoubleClicked && isLeftMouseButtonOnly;
    }

    private void loadMismatchEquipments() {
        equipmentTableModel.reloadMismatchEquipments();

        ArrayList<SortKey> sortList = new ArrayList<SortKey>();
        sortList.add(new SortKey(0, SortOrder.DESCENDING));
        sortList.add(new SortKey(1, SortOrder.ASCENDING));
        equipmentsTable.getRowSorter().setSortKeys(sortList);
    }

    private int getIntFromString(String s) {
        int result = -1;
        try {
            result = Integer.parseInt(s);
        } catch (Exception e) {
            LOG.debug("Invalid link id found:" + s, e);
            result = -1;
        }
        return result;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable equipmentsTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}

class EquipmentTableModel extends AbstractTableModel {

    private static final String[] columnNames = new String[]{"Source", "Equipment ID", "Link ID"};
    private static final Class[] columnClasses = new Class[]{String.class, String.class, Integer.class};
    private ArrayList<Equipment> equipmentList = new ArrayList<Equipment>();

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnClasses[columnIndex];
    }

    @Override
    public int getRowCount() {
        return  equipmentList.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Equipment equipment = equipmentList.get(rowIndex);

        Object output = null;
        switch (columnIndex) {
            case 0:
                output = equipment.getSystem();
                break;
            case 1:
                output = equipment.getEquipmentId();
                break;
            case 2:
                output = equipment.getLinkId();
                break;
        }

        return output;
    }

    public void reloadMismatchEquipments() {
        equipmentList.clear();
        equipmentList.addAll(DB_Equipment.getMismatchEquipments());

        fireTableDataChanged();
    }

    public Equipment getEquipment(int index) {
        return equipmentList.get(index);
    }

    public void removeMismatchEquipment(int index) {
        equipmentList.remove(index);
        fireTableRowsDeleted(index, index);
    }
}
