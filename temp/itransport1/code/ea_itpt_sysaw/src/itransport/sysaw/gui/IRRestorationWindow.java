package itransport.sysaw.gui;

import itransport.sysaw.db.HIST_IR;
import itransport.sysaw.db.Incident;
import java.awt.Color;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.RowSorter.SortKey;
import javax.swing.SortOrder;
import javax.swing.UIManager;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * <p>Title: SYSAW - IRRestorationWindow</p>
 * <p>Description: GUI for user to manage deleted IR.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      201011017 HG     Initial creation
 */

public class IRRestorationWindow extends SYSAWFrame {

    private static IRRestorationWindow instance;
    private static final DateFormat dateFormat = DateFormat.getDateTimeInstance();
    private static final NumberFormat decimalFormat = DecimalFormat.getInstance();
    private String windowTitle = "Restore deleted IR";
    private short locationX = 55;
    private short locationY = 45;
    private IrTableModel irTableModel = new IrTableModel();

    static {
        decimalFormat.setGroupingUsed(false);
    }

    private IRRestorationWindow() {
        initComponents();
        init();
    }

    public static IRRestorationWindow getInstance() {
        if (instance == null) {
            instance = new IRRestorationWindow();
        } else if (instance.isClosed) {
            instance = new IRRestorationWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        loadAllDeleteIR();
        setVisible(true);
    }

    private void init() {
        setClosable(true);
        setTitle(windowTitle);
        setLocation(locationX, locationY);

        jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        restoreButton.setEnabled(false);

        jTableRestoreIR.setModel(irTableModel);
        jTableRestoreIR.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
                ListSelectionModel lsm = (ListSelectionModel) e.getSource();
                restoreButton.setEnabled(!lsm.isSelectionEmpty());
            }
        });

        jTableRestoreIR.setDefaultRenderer(Date.class, new DefaultTableCellRenderer() {

            @Override
            protected void setValue(Object value) {
                String finalValue = "";
                if (value != null) {
                    try {
                        finalValue = dateFormat.format(value);
                    } catch (Exception ex) {
                    }
                }
                setText(finalValue);
            }
        });

        jTableRestoreIR.setDefaultRenderer(Double.class, new DefaultTableCellRenderer() {

            @Override
            protected void setValue(Object value) {
                String finalValue = "";
                if (value != null) {
                    try {
                        finalValue = decimalFormat.format(value);
                    } catch (Exception ex) {
                    }
                }
                setText(finalValue);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTableRestoreIR = new javax.swing.JTable();
        restoreButton = new javax.swing.JButton();
        reloadButton = new javax.swing.JButton();
        numberOfPagesLabel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldIrId = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextFieldZoneId = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldRoadName = new javax.swing.JTextField();
        jButtonFilter = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        nextButton = new javax.swing.plaf.basic.BasicArrowButton(javax.swing.plaf.basic.BasicArrowButton.EAST, UIManager.getColor("control"), UIManager.getColor("controlShadow"), Color.black, UIManager.getColor("controlLtHighlight"));
        prevButton = new javax.swing.plaf.basic.BasicArrowButton(javax.swing.plaf.basic.BasicArrowButton.WEST, UIManager.getColor("control"), UIManager.getColor("controlShadow"), Color.black, UIManager.getColor("controlLtHighlight"));

        setClosable(true);

        jTableRestoreIR.setAutoCreateRowSorter(true);
        jTableRestoreIR.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jTableRestoreIR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTableRestoreIR.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTableRestoreIR.setSelectionBackground(new java.awt.Color(51, 102, 255));
        jTableRestoreIR.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(jTableRestoreIR);
        jTableRestoreIR.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        restoreButton.setText("Restore");
        restoreButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                restoreButtonActionPerformed(evt);
            }
        });

        reloadButton.setText("Reload");
        reloadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reloadButtonActionPerformed(evt);
            }
        });

        numberOfPagesLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        numberOfPagesLabel.setText("Page 1 of 1");

        jLabel3.setText("IR ID:");

        jLabel4.setText("Zone ID:");

        jLabel5.setText("Road Name:");

        jButtonFilter.setText("Filter");
        jButtonFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonFilterActionPerformed(evt);
            }
        });

        jLabel6.setText("Right click on an IR or select an IR to restore");

        nextButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonActionPerformed(evt);
            }
        });

        prevButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prevButtonActionPerformed(evt);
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
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldIrId, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldZoneId, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldRoadName, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonFilter, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(restoreButton)
                                .addGap(18, 18, 18)
                                .addComponent(reloadButton))
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 483, Short.MAX_VALUE)
                        .addComponent(prevButton, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(numberOfPagesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(nextButton, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 883, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldIrId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jTextFieldZoneId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jTextFieldRoadName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonFilter))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 580, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(restoreButton)
                            .addComponent(reloadButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(numberOfPagesLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(nextButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE))
                    .addComponent(prevButton, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonFilterActionPerformed
        doIRFiltering();
    }//GEN-LAST:event_jButtonFilterActionPerformed

    private void reloadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reloadButtonActionPerformed
        loadAllDeleteIR();
    }//GEN-LAST:event_reloadButtonActionPerformed

    private void restoreButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_restoreButtonActionPerformed
        doRestoreIR();
    }//GEN-LAST:event_restoreButtonActionPerformed

    private void prevButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prevButtonActionPerformed
        irTableModel.previousPage();
        updateNumberOfPages();
    }//GEN-LAST:event_prevButtonActionPerformed

    private void nextButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonActionPerformed
        irTableModel.nextPage();
        updateNumberOfPages();
    }//GEN-LAST:event_nextButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonFilter;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableRestoreIR;
    private javax.swing.JTextField jTextFieldIrId;
    private javax.swing.JTextField jTextFieldRoadName;
    private javax.swing.JTextField jTextFieldZoneId;
    private javax.swing.JButton nextButton;
    private javax.swing.JLabel numberOfPagesLabel;
    private javax.swing.JButton prevButton;
    private javax.swing.JButton reloadButton;
    private javax.swing.JButton restoreButton;
    // End of variables declaration//GEN-END:variables

    private void loadDeletedIR(String irId, String zoneId, String roadName) {
        irTableModel.reloadIrData(HIST_IR.getDeletedIRs(irId, zoneId, roadName));

        ArrayList<SortKey> sortList = new ArrayList<SortKey>();
        sortList.add(new SortKey(0, SortOrder.DESCENDING));
        jTableRestoreIR.getRowSorter().setSortKeys(sortList);

        updateNumberOfPages();
    }

    private void loadAllDeleteIR() {
        jTextFieldIrId.setText(null);
        jTextFieldZoneId.setText(null);
        jTextFieldZoneId.setText(null);
        loadDeletedIR(null, null, null);
    }

    private void doRestoreIR() {
        // Only perform restore when there is IR selected
        int selectedRowIndex = jTableRestoreIR.getSelectedRow();
        if (selectedRowIndex != -1) {
            //Get the actual row index if user have sorted the rows
            selectedRowIndex = jTableRestoreIR.convertRowIndexToModel(selectedRowIndex);
            int irId = irTableModel.getIrIdForIndex(selectedRowIndex);
            String msg = "Do you want to restore this deleted IR: " + irId + " back to HIST DB?";
            if (showComfirmationDialog(instance, msg) == JOptionPane.YES_OPTION) {
                if (HIST_IR.restoreDeletedIr(irId)) {
                    msg = "Deleted IR: " + irId + " is restored back to HIST DB.";
                    showInfoWindow(instance, msg);
                    irTableModel.removeIrData(selectedRowIndex);
                    updateNumberOfPages();
                } else {
                    msg = "A fatal error occured. Restoration of deleted IR failed. Please check the log file for details.";
                    showErrWindow(instance, msg);
                }
            }
        }
    }

    private void doIRFiltering() {
        loadDeletedIR(jTextFieldIrId.getText(), jTextFieldZoneId.getText(), jTextFieldRoadName.getText());
    }

    private void updateNumberOfPages() {
        //Update the label for number of pages
        numberOfPagesLabel.setText("Page " + irTableModel.getCurrentPageNumber() + " of " + irTableModel.getMaxPageNumber());

        //Display the previous button based on current page number
        if(irTableModel.getCurrentPageNumber() == 1) {
            prevButton.setEnabled(false);
        } else {
            prevButton.setEnabled(true);
        }

        //Display the next button based on current page number
        if(irTableModel.getCurrentPageNumber() == irTableModel.getMaxPageNumber()) {
            nextButton.setEnabled(false);
        } else {
            nextButton.setEnabled(true);
        }
    }

}

class IrTableModel extends AbstractTableModel {

    private static final int MAX_ROWS_PER_PAGE = 30;
    private static final String[] columnNames = new String[]{"IR ID", "Zone ID", "Type", "Start Time", "End Time", "Road Name", "Start X Coor", "Start Y Coor", "End X Coor", "End Y Coor", "UP Point", "DN Point", "Dir"};
    private static final Class[] columnClasses = new Class[]{Integer.class, Integer.class, Integer.class, Date.class, Date.class, String.class, Double.class, Double.class, Double.class, Double.class, Float.class, Float.class, Integer.class};
    private ArrayList<Incident> incidentList = new ArrayList<Incident>();
    private int currentPageNumber = 1;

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

        if (getMaxPageNumber() == 1) {
            // If only have 1 page, just return the exact count
            return incidentList.size();
        } else if (currentPageNumber < getMaxPageNumber()) {
            // if not at last page, the number of rows should be the max per page
            return MAX_ROWS_PER_PAGE;
        } else {
            // If at the last page, calculate the number of rows
            int result = incidentList.size() % MAX_ROWS_PER_PAGE;
            if (result == 0) {
                // The number of rows is exactly same as max per page
                return MAX_ROWS_PER_PAGE;
            } else {
                return result;
            }
        }
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Incident incident = incidentList.get(getActualIndex(rowIndex));

        Object output = null;
        switch (columnIndex) {
            case 0:
                output = incident.getIrId();
                break;
            case 1:
                output = incident.getZoneId();
                break;
            case 2:
                output = incident.getType();
                break;
            case 3:
                output = incident.getStartTime();
                break;
            case 4:
                output = incident.getEndTime();
                break;
            case 5:
                output = incident.getRoadName();
                break;
            case 6:
                output = incident.getStartXCoor();
                break;
            case 7:
                output = incident.getStartYCoor();
                break;
            case 8:
                output = incident.getEndXCoor();
                break;
            case 9:
                output = incident.getEndYCoor();
                break;
            case 10:
                output = incident.getDownPoint();
                break;
            case 11:
                output = incident.getUpPoint();
                break;
            case 12:
                output = incident.getDirection();
                break;
        }

        return output;
    }

    public int getMaxPageNumber() {
        return Math.max((int) Math.ceil((double) incidentList.size() / MAX_ROWS_PER_PAGE), 1);
    }

    public int getCurrentPageNumber() {
        return currentPageNumber;
    }

    private int getActualIndex(int rowIndex) {
        return rowIndex + ((currentPageNumber - 1) * MAX_ROWS_PER_PAGE);
    }

    public void reloadIrData(ArrayList<Incident> newData) {
        incidentList.clear();
        incidentList.addAll(newData);
        currentPageNumber = 1;
        fireTableDataChanged();
    }

    public void removeIrData(int index) {
        incidentList.remove(getActualIndex(index));

        // If after removing the IR, the current page number does not exist anymore, set to last page.
        if (currentPageNumber > getMaxPageNumber()) {
            currentPageNumber = getMaxPageNumber();
        }
        fireTableDataChanged();
    }

    public void previousPage() {

        // Change to previous page if we are not in page 1
        if (currentPageNumber > 1) {
            currentPageNumber--;
            fireTableDataChanged();
        }
    }

    public void nextPage() {

        // Change to next page if we are not at last page
        if (currentPageNumber < getMaxPageNumber()) {
            currentPageNumber++;
            fireTableDataChanged();
        }
    }

    public int getIrIdForIndex(int index) {
        return incidentList.get(getActualIndex(index)).getIrId();
    }
}
