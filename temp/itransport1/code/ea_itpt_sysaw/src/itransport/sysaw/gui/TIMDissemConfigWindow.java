package itransport.sysaw.gui;

import itransport.sysaw.app.FileMgr;
import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.db.DB_IR;
import itransport.sysaw.db.Ir_Type;
import itransport.sysaw.utils.SYSAWPpty;
import itransport.sysaw.utils.ItptSFTPClient;
import java.awt.event.ItemEvent;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Properties;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import org.apache.log4j.Logger;
/**
 * <p>Title: SYSAW - TIMDissemConfigWindow</p>
 * <p>Description: GUI for user to configure the data to sent from TIM to Dissem.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101102  HG     Initial creation
 */
public class TIMDissemConfigWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(TIMDissemConfigWindow.class);
    private static TIMDissemConfigWindow instance;
    private String windowTitle = "TIM Dissem Data Type Configuration";
    private short locationX = 300;
    private short locationY = 150;
    private LinkedHashMap<Integer, JCheckBox> irTypeCheckBoxMap = new LinkedHashMap<Integer, JCheckBox>();
    private String timPptyFile = null;
    private TIMPpty timPpty = null;
    private static final String irDel = "_";
    private static int maxIrTypeId = 17;
    private static final short defaultIntValue = -1;
    private TIMDissemConfigWindow() {
        initComponents();
        init();
    }

    public static TIMDissemConfigWindow getInstance() {
        if (instance == null) {
            instance = new TIMDissemConfigWindow();
        } else if (instance.isClosed) {
            instance = new TIMDissemConfigWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        TIMDissemConfigWindow.getInstance().setVisible(true);
        loadCurrentSetting();
    }

    private void init() {
        setTitle(windowTitle);
        setLocation(locationX, locationY);
        addIrTypeCheckBox();

        jTextFieldIrTypesBlocked.getDocument().addDocumentListener(new DocumentListener(){

            @Override
            public void insertUpdate(DocumentEvent e) {
                updateIrTypesCheckBox();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updateIrTypesCheckBox();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelDataSource = new javax.swing.JPanel();
        jCheckBoxEMAS = new javax.swing.JCheckBox();
        jCheckBoxEA = new javax.swing.JCheckBox();
        jCheckBoxGlide = new javax.swing.JCheckBox();
        jCheckBoxKpe = new javax.swing.JCheckBox();
        jCheckBoxPGS = new javax.swing.JCheckBox();
        jCheckBoxRIMS = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldIrTypesBlocked = new javax.swing.JTextField();
        jLabelInvalidEntry = new javax.swing.JLabel();
        irTypeCheckBoxesPanel = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jCheckBoxTT = new javax.swing.JCheckBox();
        jCheckBoxTD = new javax.swing.JCheckBox();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jCheckBoxVMS = new javax.swing.JCheckBox();
        jCheckBoxAllIr = new javax.swing.JCheckBox();
        jLabel9 = new javax.swing.JLabel();
        jButtonApplyChange = new javax.swing.JButton();
        jButtonLoadSetting = new javax.swing.JButton();

        setClosable(true);

        jPanelDataSource.setBorder(javax.swing.BorderFactory.createTitledBorder("Data Source"));

        jCheckBoxEMAS.setText("EMAS");

        jCheckBoxEA.setText("EMAS Arterial");

        jCheckBoxGlide.setText("GLIDE(Tech Alarm)");

        jCheckBoxKpe.setText("KPE");

        jCheckBoxPGS.setText("PGS(CMS Info)");
        jCheckBoxPGS.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jCheckBoxPGSStateChanged(evt);
            }
        });

        jCheckBoxRIMS.setText("RIMS(Road Opening)");
        jCheckBoxRIMS.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jCheckBoxRIMSStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanelDataSourceLayout = new javax.swing.GroupLayout(jPanelDataSource);
        jPanelDataSource.setLayout(jPanelDataSourceLayout);
        jPanelDataSourceLayout.setHorizontalGroup(
            jPanelDataSourceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataSourceLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelDataSourceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jCheckBoxKpe, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxGlide, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxEA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxEMAS, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                    .addComponent(jCheckBoxPGS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxRIMS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelDataSourceLayout.setVerticalGroup(
            jPanelDataSourceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataSourceLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jCheckBoxEMAS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBoxEA)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBoxGlide)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBoxKpe)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBoxPGS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jCheckBoxRIMS)
                .addContainerGap(69, Short.MAX_VALUE))
        );

        jLabel1.setText("Tick the checkbox to block data to be disseminated from TIM to Dissem service.");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("IR Type - - - Applicable to EMAS, EA and KPE"));

        jLabel2.setText("Or enter IR type id seperated by \"_\", e.g., 0_10_17");

        jLabelInvalidEntry.setForeground(new java.awt.Color(255, 51, 0));

        irTypeCheckBoxesPanel.setLayout(new java.awt.GridLayout(0, 3));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(irTypeCheckBoxesPanel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jTextFieldIrTypesBlocked, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelInvalidEntry, javax.swing.GroupLayout.DEFAULT_SIZE, 209, Short.MAX_VALUE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 504, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(irTypeCheckBoxesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 152, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldIrTypesBlocked, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelInvalidEntry, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Information Type"));

        jCheckBoxTT.setText("Traffic Time");

        jCheckBoxTD.setText("Traffic Data");

        jLabel3.setText("Applicable to EMAS Arterial only");

        jLabel4.setText("Applicable to EMAS, EMAS Arterial and KPE only");

        jLabel8.setText("Applicable to EMAS, EMAS Arterial, KPE and FCT only");

        jCheckBoxVMS.setText("VMS Message");

        jCheckBoxAllIr.setText("Incidents");
        jCheckBoxAllIr.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jCheckBoxAllIrStateChanged(evt);
            }
        });

        jLabel9.setText("Applicable to EMAS, EMAS Arterial and KPE only");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jCheckBoxTT, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxTD, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                    .addComponent(jCheckBoxVMS, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                    .addComponent(jCheckBoxAllIr, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                .addGap(48, 48, 48)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 513, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxTT)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxTD)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxVMS)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBoxAllIr)
                    .addComponent(jLabel9))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jButtonApplyChange.setText("Apply Change");
        jButtonApplyChange.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonApplyChangeActionPerformed(evt);
            }
        });

        jButtonLoadSetting.setText("Load Current Setting");
        jButtonLoadSetting.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLoadSettingActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 575, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanelDataSource, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(225, 225, 225)
                        .addComponent(jButtonApplyChange)
                        .addGap(41, 41, 41)
                        .addComponent(jButtonLoadSetting))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelDataSource, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonApplyChange)
                    .addComponent(jButtonLoadSetting))
                .addContainerGap(33, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jCheckBoxPGSStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jCheckBoxPGSStateChanged
    }//GEN-LAST:event_jCheckBoxPGSStateChanged

    private void jCheckBoxRIMSStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jCheckBoxRIMSStateChanged
    }//GEN-LAST:event_jCheckBoxRIMSStateChanged

    private void jButtonLoadSettingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLoadSettingActionPerformed
        loadCurrentSetting();
    }//GEN-LAST:event_jButtonLoadSettingActionPerformed

    private void jButtonApplyChangeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonApplyChangeActionPerformed
        doUpdateTIMDataTypeConfig();
    }//GEN-LAST:event_jButtonApplyChangeActionPerformed

    private void jCheckBoxAllIrStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jCheckBoxAllIrStateChanged
        if(evt.getStateChange() == ItemEvent.SELECTED) {
            selectAllIrType();
        } else {
            deSelectAllIrType();
        }
    }//GEN-LAST:event_jCheckBoxAllIrStateChanged


    private void doUpdateTIMDataTypeConfig() {
        String _msg = "You are about to apply the changes which will block the\n";
        _msg = _msg + " data selected to be sent to Dissem service:\n\n";
        _msg = _msg + "Are you sure to continue?\n\n";
        int res = showComfirmationDialog(instance, _msg);
        if (res == JOptionPane.YES_OPTION) {
            timPpty.setBlockIRs(getSelectedIrBlocked());
            timPpty.setEA_BLOCKED(jCheckBoxEA.isSelected());
            timPpty.setEMAS_BLOCKED(jCheckBoxEMAS.isSelected());
            timPpty.setGLIDE_BLOCKED(jCheckBoxGlide.isSelected());
            timPpty.setKPE_BLOCKED(jCheckBoxKpe.isSelected());
            timPpty.setPGS_BLOCKED(jCheckBoxPGS.isSelected());
            timPpty.setKPE_BLOCKED(jCheckBoxKpe.isSelected());
            timPpty.setRIMS_BLOCKED(jCheckBoxRIMS.isSelected());
            timPpty.setSEND_EA_TT_TO_DISSEM(!jCheckBoxTT.isSelected());
            timPpty.setSEND_INCIDENT_TO_DISSEM(!jCheckBoxAllIr.isSelected());
            //GLIDE alarm
            timPpty.setSEND_ALARM_TO_DISSEM(!jCheckBoxGlide.isSelected());
            timPpty.setSEND_TRAFFICDATA_TO_DISSEM(!jCheckBoxTD.isSelected());
            timPpty.setSEND_VMS_TO_DISSEM(!jCheckBoxVMS.isSelected());

            applyChanges();
        }
    }

    private void applyChanges() {
        FileMgr.saveBytesToFile(timPpty.getUpdatedPppty(), SYSAWPpty.pptyOutDir + "/" + FileMgr.today(), SYSAWPpty.timPptyFiles[0] + FileMgr.now());

        boolean upload = ItptSFTPClient.uploadFile(SYSAWPpty.TIM_1_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, SYSAWPpty.timPptyFiles[0], SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + SYSAWPpty.timPptyFiles[0] + FileMgr.now());
        upload = upload & ItptSFTPClient.uploadFile(SYSAWPpty.TIM_2_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, SYSAWPpty.timPptyFiles[0], SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + SYSAWPpty.timPptyFiles[0] + FileMgr.now());
        boolean refresh = TimCorbaClient.getInstance().uploadPptyFile(SYSAWPpty.moduleNameTIM, SYSAWPpty.timPptyFiles[0], timPpty.getUpdatedPppty()) == SYSAWPpty.corbaFileTransferSuccess;

        if (upload && refresh) {
            showInfoWindow(instance, "New configuration has been sent to TIM.\n\n");
        } else {
            showErrWindow(instance, "Fatal error while applying changes to TIM.Check log file for details.\n\n");
        }
    }

    private void loadCurrentSetting() {
        timPptyFile = saveToDisk(ItptSFTPClient.downloadFile(SYSAWPpty.TIM_1_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, SYSAWPpty.timPptyFiles[0]), SYSAWPpty.timPptyFiles[0]);

        if (timPptyFile == null) {
            showErrWindow(instance, "Error while loading current TIM configuration.\n\n");
            dispose();
            return;
        }
        timPpty = new TIMPpty(timPptyFile);
        if (timPpty.EA_BLOCKED) {
            jCheckBoxEA.setSelected(true);
        } else {
            jCheckBoxEA.setSelected(false);
        }
        if (timPpty.EMAS_BLOCKED) {
            jCheckBoxEMAS.setSelected(true);
        } else {
            jCheckBoxEMAS.setSelected(false);
        }
        if (timPpty.GLIDE_BLOCKED) {
            jCheckBoxGlide.setSelected(true);
        } else {
            jCheckBoxGlide.setSelected(false);
        }
        if (timPpty.KPE_BLOCKED) {
            jCheckBoxKpe.setSelected(true);
        } else {
            jCheckBoxKpe.setSelected(false);
        }
        if (timPpty.PGS_BLOCKED) {
            jCheckBoxPGS.setSelected(true);
        } else {
            jCheckBoxPGS.setSelected(false);
        }
        if (timPpty.RIMS_BLOCKED) {
            jCheckBoxRIMS.setSelected(true);
        } else {
            jCheckBoxRIMS.setSelected(false);
        }
        if (timPpty.SEND_EA_TT_TO_DISSEM) {
            jCheckBoxTT.setSelected(false);
        } else {
            jCheckBoxTT.setSelected(true);
        }
        if (timPpty.SEND_INCIDENT_TO_DISSEM) {
            jCheckBoxAllIr.setSelected(false);
        } else {
            jCheckBoxAllIr.setSelected(true);
            selectAllIrType();
        }
        if (timPpty.SEND_ALARM_TO_DISSEM) {
            jCheckBoxGlide.setSelected(false);
        } else {
            jCheckBoxGlide.setSelected(true);
        }
        if (timPpty.SEND_TRAFFICDATA_TO_DISSEM) {
            jCheckBoxTD.setSelected(false);
        } else {
            jCheckBoxTD.setSelected(true);
        }
        if (timPpty.SEND_VMS_TO_DISSEM) {
            jCheckBoxVMS.setSelected(false);
        } else {
            jCheckBoxVMS.setSelected(true);
        }

        jTextFieldIrTypesBlocked.setText("");
        jLabelInvalidEntry.setText("");
        int[] blockIrs = timPpty.blockIRs;
        if (blockIrs != null) {
            deSelectAllIrType();
            updateIrTypesCheckBox(blockIrs);
        }
    }

    private String saveToDisk(byte[] content, String fileName) {
        if (content.length != 0) {
            return FileMgr.saveBytesToFile(content, SYSAWPpty.pptyInDir + "/" + FileMgr.today(), fileName + FileMgr.now());
        } else {
            return null;
        }
    }

    private void updateIrTypesCheckBox(int[] irTypes) {
        if (irTypes == null || irTypes.length == 0) {
            return;
        }
        for (int i = 0; i < irTypes.length; i++) {
            irTypeCheckBoxMap.get(irTypes[i]).setSelected(true);
        }
    }

    private void updateIrTypesCheckBox() {
        String irTypesEntered = jTextFieldIrTypesBlocked.getText();
        deSelectAllIrType();
        jLabelInvalidEntry.setText("");
        if (irTypesEntered != null && !irTypesEntered.trim().equals("")) {
            String filterIrTypeStr = getFilterIrType(irTypesEntered);
            if (filterIrTypeStr != null && filterIrTypeStr.length() == irTypesEntered.length()) {
                updateIrTypesCheckBox(getIntArrayFromString(filterIrTypeStr));
            } else {
                jLabelInvalidEntry.setText("Invalid input!");
            }
        }
    }

    private void addIrTypeCheckBox() {
        ArrayList<Ir_Type> irTypes = DB_IR.getIrTypes();
        if (irTypes.isEmpty()) {
            showErrWindow(instance, "Unable to retrieve any IR TYPE from database");
            dispose();
            return;
        }
        for (Ir_Type irType : irTypes) {
            JCheckBox irTypeCheckBox = new JCheckBox(irType.getTypeDesc());
            irTypeCheckBox.setName(String.valueOf(irType.getTypeId()));
            irTypeCheckBoxesPanel.add(irTypeCheckBox);
            irTypeCheckBoxMap.put(irType.getTypeId(), irTypeCheckBox);
        }

        maxIrTypeId = irTypes.get(irTypes.size() - 1).getTypeId();
    }

    private int[] getSelectedIrBlocked() {
        List<Integer> irTypeSelected = new ArrayList<Integer>();
        Iterator<Entry<Integer, JCheckBox>> it = irTypeCheckBoxMap.entrySet().iterator();
        JCheckBox box = null;
        while (it.hasNext()) {
            Entry<Integer, JCheckBox> pairs = it.next();
            box = pairs.getValue();
            if (box.isSelected()) {
                irTypeSelected.add(pairs.getKey());
            }
        }
        int result[] = new int[irTypeSelected.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = irTypeSelected.get(i);
        }
        Arrays.sort(result);
        return result;
    }

    private void selectAllIrType() {
        Iterator it = irTypeCheckBoxMap.entrySet().iterator();
        JCheckBox box = null;
        while (it.hasNext()) {
            Map.Entry pairs = (Map.Entry) it.next();
            box = (JCheckBox) pairs.getValue();
            box.setSelected(true);
        }
    }

    private void deSelectAllIrType() {
        Iterator it = irTypeCheckBoxMap.entrySet().iterator();
        JCheckBox box = null;
        while (it.hasNext()) {
            Map.Entry pairs = (Map.Entry) it.next();
            box = (JCheckBox) pairs.getValue();
            box.setSelected(false);
        }
    }

    private int[] getIntArrayFromString(final String str) {
        int result[] = null;
        try {

            if (str.contains(irDel)) {
                String[] irTypeStrArray = str.trim().split(irDel);
                result = new int[irTypeStrArray.length];

                for (int i = 0; i < irTypeStrArray.length; i++) {
                    String irTypeStr = irTypeStrArray[i];
                    result[i] = getIntFromString(irTypeStr);
                }
            } else {
                if (str.equals("N")) {
                    result = new int[0];
                } else {
                    result = new int[1];
                    result[0] = getIntFromString(str.trim());
                }
            }
        } catch (Exception e) {
            LOG.error("Error in extracting int array from: " + str);
            result = new int[0];
        }
        return result;
    }

    //filter out invalid it types
    private String getFilterIrType(String orgIrTypes) {
        if (orgIrTypes == null || orgIrTypes.trim().length() == 0 || orgIrTypes.startsWith(irDel)) {
            return null;
        }
        String irTypes[] = orgIrTypes.split(irDel);
        if (irTypes.length == 1) {
            int value = getIntFromString(irTypes[0]);
            if (value > defaultIntValue && value < maxIrTypeId + 1) {
                return irTypes[0];
            } else {
                return null;
            }
        }
        String result = "";
        for (int i = 0; i < irTypes.length; i++) {
            int value = getIntFromString(irTypes[i]);
            if (value > defaultIntValue && value < maxIrTypeId + 1) {
                result += irTypes[i] + irDel;
            }
        }
        if (result.endsWith(irDel)) {
            result = result.substring(0, result.length() - 1);
        }
        return result;
    }

    private int getIntFromString(final String str) {
        int result = defaultIntValue;
        try {
            result = Integer.parseInt(str.trim());
        } catch (Exception e) {
            LOG.warn("Non int value found: " + str);
        } finally {
            return result;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel irTypeCheckBoxesPanel;
    private javax.swing.JButton jButtonApplyChange;
    private javax.swing.JButton jButtonLoadSetting;
    private javax.swing.JCheckBox jCheckBoxAllIr;
    private javax.swing.JCheckBox jCheckBoxEA;
    private javax.swing.JCheckBox jCheckBoxEMAS;
    private javax.swing.JCheckBox jCheckBoxGlide;
    private javax.swing.JCheckBox jCheckBoxKpe;
    private javax.swing.JCheckBox jCheckBoxPGS;
    private javax.swing.JCheckBox jCheckBoxRIMS;
    private javax.swing.JCheckBox jCheckBoxTD;
    private javax.swing.JCheckBox jCheckBoxTT;
    private javax.swing.JCheckBox jCheckBoxVMS;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelInvalidEntry;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanelDataSource;
    private javax.swing.JTextField jTextFieldIrTypesBlocked;
    // End of variables declaration//GEN-END:variables

    class TIMPpty {

        private Properties prop = null;
        private String pptyFileName = "";
        private int[] blockIRs;
        private boolean EMAS_BLOCKED;
        private boolean GLIDE_BLOCKED;
        private boolean KPE_BLOCKED;
        private boolean EA_BLOCKED;
        private boolean RIMS_BLOCKED;
        private boolean PGS_BLOCKED;
        private boolean SEND_EA_TT_TO_DISSEM;
        private boolean SEND_VMS_TO_DISSEM;
        private boolean SEND_TRAFFICDATA_TO_DISSEM;
        private boolean SEND_INCIDENT_TO_DISSEM;
        private boolean SEND_ALARM_TO_DISSEM;

        public TIMPpty(String pptyFile) {
            prop = new Properties();
            pptyFileName = pptyFile;
            loadPpty();
        }

        public byte[] getUpdatedPppty() {
            StringBuilder contents = new StringBuilder();
            try{
                BufferedReader input =  new BufferedReader(new FileReader(pptyFileName));
                String line = null;
                while ((line = input.readLine()) != null) {
                    String updatedLine = getUpdatedLine(line);
                    contents.append(updatedLine);
                    contents.append("\n");
                }
            }catch(Exception e){
                LOG.error("Error while reading data from " +pptyFileName , e);
            }
            return contents.toString().getBytes();
        }


        private void loadPpty() {
            try {
                final FileInputStream fis = new FileInputStream(pptyFileName);
                prop.load(fis);
                fis.close();
                LOG.debug("Loading properties from " + pptyFileName + ", Num of ppty loaded: "
                        + prop.size());
                assignPptyToVariable();
            } catch (final Exception e) {
                LOG.error("Error while opening properties file: " + pptyFileName, e);
            }
        }

        private String getUpdatedLine(final String line){
            if(line.startsWith("EMAS_BLOCKED")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(EMAS_BLOCKED);
            }else if(line.startsWith("GLIDE_BLOCKED")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(GLIDE_BLOCKED);
            }else if(line.startsWith("KPE_BLOCKED")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(KPE_BLOCKED);
            }else if(line.startsWith("EA_BLOCKED")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(EA_BLOCKED);
            }else if(line.startsWith("SEND_RO_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(!RIMS_BLOCKED);
            }else if(line.startsWith("SEND_PGSINFO_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(!PGS_BLOCKED);
            }else if(line.startsWith("SEND_EA_TT_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(SEND_EA_TT_TO_DISSEM);
            }else if(line.startsWith("SEND_VMS_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(SEND_VMS_TO_DISSEM);
            }else if(line.startsWith("SEND_TRAFFICDATA_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(SEND_TRAFFICDATA_TO_DISSEM);
            }else if(line.startsWith("SEND_INCIDENT_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(SEND_INCIDENT_TO_DISSEM);
            }else if(line.startsWith("SEND_ALARM_TO_DISSEM")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromBoolean(SEND_ALARM_TO_DISSEM);
            }else if(line.startsWith("IR_BLOCKED")){
                String newline[] = line.split("=");
                return newline[0] + "="+getStringFromArray(blockIRs);
            }
            return line;
        }

        private void assignPptyToVariable() {
            EMAS_BLOCKED = getBooleanPpty("EMAS_BLOCKED");
            GLIDE_BLOCKED = getBooleanPpty("GLIDE_BLOCKED");
            KPE_BLOCKED = getBooleanPpty("KPE_BLOCKED");
            EA_BLOCKED = getBooleanPpty("EA_BLOCKED");
            RIMS_BLOCKED = !getBooleanPpty("SEND_RO_TO_DISSEM");
            PGS_BLOCKED = !getBooleanPpty("SEND_PGSINFO_TO_DISSEM");
            SEND_EA_TT_TO_DISSEM = getBooleanPpty("SEND_EA_TT_TO_DISSEM");
            SEND_VMS_TO_DISSEM = getBooleanPpty("SEND_VMS_TO_DISSEM");
            SEND_TRAFFICDATA_TO_DISSEM = getBooleanPpty("SEND_TRAFFICDATA_TO_DISSEM");
            SEND_INCIDENT_TO_DISSEM = getBooleanPpty("SEND_INCIDENT_TO_DISSEM");
            SEND_ALARM_TO_DISSEM = getBooleanPpty("SEND_ALARM_TO_DISSEM");
            blockIRs = getIntArrayPpty("IR_BLOCKED");
        }

        private boolean getBooleanPpty(final String name) {
            boolean result = false;
            try {
                final String value = prop.getProperty(name);
                if (value == null) {
                    LOG.error("WARNING: String Property=" + name + " not found. Using default value (" + null
                            + ") instead (may cause error).");
                } else {
                    if (value.trim().equalsIgnoreCase("Y")) {
                        result = true;
                    }
                }
            } catch (final Exception e) {
                LOG.error("String Property=" + name + " generated exception: " + e.getMessage(), e);
            } finally {
                return result;
            }
        }

        private int[] getIntArrayPpty(final String name) {
            int[] result = null;
                final String value = prop.getProperty(name);
                if (value == null) {
                    LOG.error(name + " is not found in properties file. null returned.");
                }  else {
                    result = getIntArrayFromString(value);
                }
                return result;
        }

        private String getStringFromArray(int[] data) {
            if (data == null || data.length == 0) {
                return "N";
            }
            String result = "";
            for (int i = 0; i < data.length; i++) {
                result = result + data[i] + irDel;
            }
            
            if (result.endsWith(irDel)) {
                result = result.substring(0, result.length() - 1);
            }
            return result;
        }

        private String getStringFromBoolean(boolean value){
            if(value){
                return "Y";
            }
            return "N";
        }

        public void setBlockIRs(int[] blockIRs) {
            this.blockIRs = blockIRs;
            prop.setProperty("IR_BLOCKED", getStringFromArray(blockIRs));
        }

        public void setEMAS_BLOCKED(boolean EMAS_BLOCKED) {
            this.EMAS_BLOCKED = EMAS_BLOCKED;
            if (EMAS_BLOCKED) {
                prop.setProperty("EMAS_BLOCKED", "Y");
            } else {
                prop.setProperty("EMAS_BLOCKED", "N");
            }
        }

        public void setGLIDE_BLOCKED(boolean GLIDE_BLOCKED) {
            this.GLIDE_BLOCKED = GLIDE_BLOCKED;
            if (GLIDE_BLOCKED) {
                prop.setProperty("GLIDE_BLOCKED", "Y");
            } else {
                prop.setProperty("GLIDE_BLOCKED", "N");
            }
        }

        public void setKPE_BLOCKED(boolean KPE_BLOCKED) {
            this.KPE_BLOCKED = KPE_BLOCKED;
            if (KPE_BLOCKED) {
                prop.setProperty("KPE_BLOCKED", "Y");
            } else {
                prop.setProperty("KPE_BLOCKED", "N");
            }
        }

        public void setEA_BLOCKED(boolean EA_BLOCKED) {
            this.EA_BLOCKED = EA_BLOCKED;
            if (EA_BLOCKED) {
                prop.setProperty("EA_BLOCKED", "Y");
            } else {
                prop.setProperty("EA_BLOCKED", "N");
            }
        }

        public void setRIMS_BLOCKED(boolean RIMS_BLOCKED) {
            this.RIMS_BLOCKED = RIMS_BLOCKED;
            if (!RIMS_BLOCKED) {
                prop.setProperty("SEND_RO_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_RO_TO_DISSEM", "N");
            }
        }

        public void setPGS_BLOCKED(boolean PGS_BLOCKED) {
            this.PGS_BLOCKED = PGS_BLOCKED;
            if (!PGS_BLOCKED) {
                prop.setProperty("SEND_PGSINFO_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_PGSINFO_TO_DISSEM", "N");
            }
        }

        public void setSEND_EA_TT_TO_DISSEM(boolean SEND_EA_TT_TO_DISSEM) {
            this.SEND_EA_TT_TO_DISSEM = SEND_EA_TT_TO_DISSEM;
            if (SEND_EA_TT_TO_DISSEM) {
                prop.setProperty("SEND_EA_TT_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_EA_TT_TO_DISSEM", "N");
            }
        }

        public void setSEND_VMS_TO_DISSEM(boolean SEND_VMS_TO_DISSEM) {
            this.SEND_VMS_TO_DISSEM = SEND_VMS_TO_DISSEM;
            if (SEND_VMS_TO_DISSEM) {
                prop.setProperty("SEND_VMS_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_VMS_TO_DISSEM", "N");
            }
        }

        public void setSEND_TRAFFICDATA_TO_DISSEM(boolean SEND_TRAFFICDATA_TO_DISSEM) {
            this.SEND_TRAFFICDATA_TO_DISSEM = SEND_TRAFFICDATA_TO_DISSEM;
            if (SEND_TRAFFICDATA_TO_DISSEM) {
                prop.setProperty("SEND_TRAFFICDATA_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_TRAFFICDATA_TO_DISSEM", "N");
            }
        }

        public void setSEND_INCIDENT_TO_DISSEM(boolean SEND_INCIDENT_TO_DISSEM) {
            this.SEND_INCIDENT_TO_DISSEM = SEND_INCIDENT_TO_DISSEM;
            if (SEND_INCIDENT_TO_DISSEM) {
                prop.setProperty("SEND_INCIDENT_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_INCIDENT_TO_DISSEM", "N");
            }
        }

        public void setSEND_ALARM_TO_DISSEM(boolean SEND_ALARM_TO_DISSEM) {
            this.SEND_ALARM_TO_DISSEM = SEND_ALARM_TO_DISSEM;
            if (SEND_ALARM_TO_DISSEM) {
                prop.setProperty("SEND_ALARM_TO_DISSEM", "Y");
            } else {
                prop.setProperty("SEND_ALARM_TO_DISSEM", "N");
            }
        }
    }
}
