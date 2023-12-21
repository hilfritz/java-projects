/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tim.simulator.frame;

import com.simulator.global.Console;
import com.simulator.global.GlobalVariable;
import com.tim.simulator.connectivity.SocketThreadConnectivity;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.UIManager;

/**
 *
 * @author harvy.torres
 */
public class TiHubPanel extends javax.swing.JFrame {

    public static TiHubPanel panelUi = null;
    
    public static DefaultListModel lstItemResults = new DefaultListModel();
     
    /**
     * Creates new form TiHubPanel
     */
    public TiHubPanel() {
        initComponents();
    }

    public static void setEnableAllFields(Boolean arg0){
        for(Component eachField:panelUi.getComponents()){
            if(eachField instanceof JTextField){
                eachField.setEnabled(arg0);
            }
        }
    }
    
    public void appendSystemLog(String arg0){
        txtArea.append(arg0.trim()+"\n");
        txtArea.setCaretPosition(txtArea.getDocument().getLength()-1);
    }
    
    public static void insertItems(final String args){
        lstItemResults.addElement(args);       
        panelUi.lstResult.setModel(lstItemResults); 
    }
    
    
    /**
     * @param args the command line arguments
     */ 
    public static void init_config() {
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>


        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                Date getDate = new Date();
                DateFormat setFormat = new SimpleDateFormat("dd/MM/yyy hh:mm:ss");
                                
                /* Sets the look and feel of the Java Window Application */
                try {
                    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                } catch (Exception e) {
                    Console.writeLogInfo("Error on the Look and Feel! Class=App_UI_Main_Interface Method=init_config");
                }
                
                JFrame.setDefaultLookAndFeelDecorated(true);
                
                panelUi = new TiHubPanel();
                
                panelUi.setTitle("Django");
                
                panelUi.setName("Django");
                
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                
                Dimension frameSize = panelUi.getSize();
                
                if (frameSize.height > screenSize.height) 
                { 
                    frameSize.height = screenSize.height; 
                } 
                if (frameSize.width > screenSize.width) 
                { 
                    frameSize.width = screenSize.width; 
                } 
                panelUi.setLocation((screenSize.width - frameSize.width) / 2, 
                (screenSize.height - frameSize.height) / 2); 
                
                panelUi.setResizable(false);
                
                panelUi.setVisible(true);
                
//                panelUi.jPanel2.setAlignmentY(BOTTOM_ALIGNMENT);
                
                panelUi.pack();
                
                setEnableAllFields(false);
//                Console.init_console();
            }
        });
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField3 = new javax.swing.JTextField();
        btnSendIr = new javax.swing.JButton();
        lblIr = new javax.swing.JLabel();
        txtIr = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtStartTime = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtEndTime = new javax.swing.JTextField();
        txtAddStart = new javax.swing.JLabel();
        txtAddEnd = new javax.swing.JLabel();
        txtClearEnd = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtRoadName = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtUpPoint = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtDnPoint = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txtUpNodeId = new javax.swing.JTextField();
        txtDnNodeId = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtUpSiteId = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtDnSiteId = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtLocDetail = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txtVeriState = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtLaneBlockage = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtCongStatus = new javax.swing.JTextField();
        txtIrType = new javax.swing.JTextField();
        txtDir = new javax.swing.JTextField();
        txtLocType = new javax.swing.JTextField();
        txtLocCode = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtQEndPoint = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        txtCongEndTime = new javax.swing.JTextField();
        txtCongStartTime = new javax.swing.JTextField();
        txtAddCongStart = new javax.swing.JLabel();
        txtAddCongEnd = new javax.swing.JLabel();
        txtClearCongStart = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        txtTimeRemoval = new javax.swing.JTextField();
        txtAddRemoval = new javax.swing.JLabel();
        txtClearRemoval = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        txtDisplayLinkId = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        txtNoOfVeh = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        txtImportant = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        txtCause = new javax.swing.JTextField();
        jLabel34 = new javax.swing.JLabel();
        txtTypeDetail = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstResult = new javax.swing.JList();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtArea = new javax.swing.JTextArea();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuStart = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();

        jTextField3.setText("jTextField3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setName("DJANGO"); // NOI18N

        btnSendIr.setText("Send IR");
        btnSendIr.setName("BTN_SEND"); // NOI18N
        btnSendIr.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendIrActionPerformed(evt);
            }
        });

        lblIr.setText("IR ID:");

        txtIr.setText("998981");
        txtIr.setName("IR_ID"); // NOI18N

        jLabel1.setText("IR TYPE:");

        jLabel2.setText("START TIME:");

        txtStartTime.setText("1375761400000");
        txtStartTime.setName("START_TIME"); // NOI18N

        jLabel3.setText("END TIME:");

        txtEndTime.setText("0");
        txtEndTime.setName("END_TIME"); // NOI18N

        txtAddStart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAddStart.setText("+");

        txtAddEnd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAddEnd.setText("+");

        txtClearEnd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtClearEnd.setText("-");

        jLabel5.setText("DIR:");

        jLabel8.setText("ROAD NAME:");

        txtRoadName.setText("UPPER THOMSON ROAD");
        txtRoadName.setName("ROAD_NAME"); // NOI18N

        jLabel9.setText("UP POINT:");

        txtUpPoint.setText("9.38");
        txtUpPoint.setName("UP_POINT"); // NOI18N

        jLabel10.setText("DN POINT:");
        jLabel10.setToolTipText("");

        txtDnPoint.setText("9.38");
        txtDnPoint.setName("DN_POINT"); // NOI18N

        jLabel11.setText("UP NODE ID:");

        jLabel12.setText("DN NODE ID:");
        jLabel12.setToolTipText("");

        txtUpNodeId.setText("703041042");
        txtUpNodeId.setName("UP_NODE_ID"); // NOI18N

        txtDnNodeId.setText("703039752");
        txtDnNodeId.setName("DN_NODE_ID"); // NOI18N
        txtDnNodeId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDnNodeIdActionPerformed(evt);
            }
        });

        jLabel13.setText("UP SITE ID:");

        txtUpSiteId.setText("0");
        txtUpSiteId.setName("UP_SITE_ID"); // NOI18N

        jLabel14.setText("DN SITE ID:");
        jLabel14.setToolTipText("");

        txtDnSiteId.setText("0");
        txtDnSiteId.setName("DN_SITE_ID"); // NOI18N

        jLabel15.setText("LOC TYPE:");

        jLabel16.setText("LOC CODE:");

        jLabel17.setText("LOC DETAIL:");
        jLabel17.setToolTipText("");

        txtLocDetail.setText("eac_53");
        txtLocDetail.setName("LOC_DETAIL"); // NOI18N

        jLabel18.setText("VERI STATE:");
        jLabel18.setToolTipText("");

        txtVeriState.setText("1");
        txtVeriState.setName("VERI_STATE"); // NOI18N

        jLabel19.setText("LANE BLOCKAGE:");
        jLabel19.setToolTipText("");

        txtLaneBlockage.setText("99999999121");
        txtLaneBlockage.setName("LANE_BLOCKAGE"); // NOI18N

        jLabel20.setText("CONG STATUS:");
        jLabel20.setToolTipText("");

        txtCongStatus.setText("false");
        txtCongStatus.setName("CONG_STATUS"); // NOI18N

        txtIrType.setText("0");
        txtIrType.setName("IR_TYPE"); // NOI18N

        txtDir.setText("1");
        txtDir.setName("DIR"); // NOI18N

        txtLocType.setText("3");
        txtLocType.setName("LOC_TYPE"); // NOI18N

        txtLocCode.setText("0");
        txtLocCode.setName("LOC_CODE"); // NOI18N

        jLabel21.setText("Q END PT:");
        jLabel21.setToolTipText("");

        txtQEndPoint.setText("99.0");
        txtQEndPoint.setName("Q_END_PT"); // NOI18N

        jLabel22.setText("CONG START TIME:");

        jLabel23.setText("CONGEND TIME:");

        txtCongEndTime.setText("0");
        txtCongEndTime.setName("CONG_END_TIME"); // NOI18N

        txtCongStartTime.setText("0");
        txtCongStartTime.setName("CONG_START_TIME"); // NOI18N

        txtAddCongStart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAddCongStart.setText("+");

        txtAddCongEnd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAddCongEnd.setText("+");

        txtClearCongStart.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtClearCongStart.setText("-");

        jLabel27.setText("TIME OF REMOVAL:");

        txtTimeRemoval.setText("0");
        txtTimeRemoval.setName("TIME_REMOVAL"); // NOI18N

        txtAddRemoval.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtAddRemoval.setText("+");

        txtClearRemoval.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtClearRemoval.setText("-");

        jLabel30.setText("DISPLAY LINK ID:");
        jLabel30.setToolTipText("");

        txtDisplayLinkId.setText("-1");
        txtDisplayLinkId.setName("DISPLAY_LINK_ID"); // NOI18N

        jLabel31.setText("NO OF VEH:");
        jLabel31.setToolTipText("");

        txtNoOfVeh.setText("1");
        txtNoOfVeh.setName("NO_OF_VEH"); // NOI18N

        jLabel32.setText("IMPORTANT:");
        jLabel32.setToolTipText("");

        txtImportant.setText("1");
        txtImportant.setName("IMPORTANT"); // NOI18N
        txtImportant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtImportantActionPerformed(evt);
            }
        });

        jLabel33.setText("CAUSE:");
        jLabel33.setToolTipText("");

        txtCause.setText("-1");
        txtCause.setName("CAUSE"); // NOI18N
        txtCause.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCauseActionPerformed(evt);
            }
        });

        jLabel34.setText("TYPE DETAIL:");
        jLabel34.setToolTipText("");

        txtTypeDetail.setText("0");
        txtTypeDetail.setName("TYPE_DETAIL"); // NOI18N
        txtTypeDetail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTypeDetailActionPerformed(evt);
            }
        });

        lstResult.setName("IP_LIST"); // NOI18N
        jScrollPane1.setViewportView(lstResult);

        jLabel4.setText("Status");

        txtArea.setColumns(20);
        txtArea.setRows(5);
        txtArea.setName("STATUS"); // NOI18N
        jScrollPane2.setViewportView(txtArea);

        menuStart.setText("Command");

        jMenuItem2.setText("Start");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        menuStart.add(jMenuItem2);

        jMenuItem1.setText("Exit");
        menuStart.add(jMenuItem1);

        jMenuBar1.add(menuStart);

        jMenu2.setText("Application");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnSendIr))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel11)
                                            .addComponent(jLabel12))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtDnNodeId)
                                            .addComponent(txtUpNodeId)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel9)
                                        .addGap(23, 23, 23)
                                        .addComponent(txtUpPoint))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtRoadName, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel5))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(11, 11, 11)
                                                .addComponent(txtDir))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGap(11, 11, 11)
                                                        .addComponent(txtEndTime))
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(txtStartTime)))
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                        .addComponent(txtAddEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                        .addComponent(txtClearEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(txtAddStart, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(1, 1, 1)))
                                                .addGap(4, 4, 4))))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel10)
                                        .addGap(22, 22, 22)
                                        .addComponent(txtDnPoint))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel1)
                                            .addComponent(lblIr))
                                        .addGap(32, 32, 32)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtIr)
                                            .addComponent(txtIrType)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel22)
                                            .addComponent(jLabel23))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtCongStartTime, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                                            .addComponent(txtCongEndTime))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtAddCongEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtAddCongStart, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtClearCongStart, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel32)
                                            .addComponent(jLabel34))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtTypeDetail)
                                            .addComponent(txtImportant))))
                                .addGap(29, 29, 29)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel18)
                                            .addComponent(jLabel19))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(10, 10, 10)
                                                .addComponent(txtLaneBlockage))
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(1, 1, 1)
                                                .addComponent(txtVeriState))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel14)
                                            .addComponent(jLabel15)
                                            .addComponent(jLabel16)
                                            .addComponent(jLabel17)
                                            .addComponent(jLabel13))
                                        .addGap(23, 23, 23)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtUpSiteId)
                                            .addComponent(txtDnSiteId)
                                            .addComponent(txtLocDetail)
                                            .addComponent(txtLocType)
                                            .addComponent(txtLocCode)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel21)
                                            .addComponent(jLabel20))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtCongStatus)
                                            .addComponent(txtQEndPoint)))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel33)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                                        .addComponent(txtCause, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel27)
                                            .addComponent(jLabel30)
                                            .addComponent(jLabel31))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtNoOfVeh)
                                            .addComponent(txtDisplayLinkId)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                .addComponent(txtTimeRemoval)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(txtAddRemoval, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(txtClearRemoval, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                        .addGap(20, 20, 20))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblIr)
                            .addComponent(txtIr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtUpSiteId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtDnSiteId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIrType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel2)
                                    .addComponent(txtStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAddStart)
                                    .addComponent(jLabel15))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(txtEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAddEnd)
                                    .addComponent(txtClearEnd)))
                            .addComponent(txtLocType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel17)
                            .addComponent(txtLocDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtRoadName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel18)
                            .addComponent(txtVeriState, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txtUpPoint, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19)
                            .addComponent(txtLaneBlockage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(txtDnPoint, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20)
                            .addComponent(txtCongStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txtUpNodeId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21)
                            .addComponent(txtQEndPoint, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtDnNodeId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27)
                            .addComponent(txtTimeRemoval, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtAddRemoval)
                            .addComponent(txtClearRemoval)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(txtLocCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(txtCongStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAddCongStart)
                    .addComponent(jLabel30)
                    .addComponent(txtDisplayLinkId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(txtCongEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAddCongEnd)
                    .addComponent(txtClearCongStart)
                    .addComponent(jLabel31)
                    .addComponent(txtNoOfVeh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel32)
                    .addComponent(txtImportant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel33)
                    .addComponent(txtCause, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTypeDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel34))
                .addGap(18, 18, 18)
                .addComponent(btnSendIr)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        try{
            SocketThreadConnectivity.connectSocket();
            jMenuItem2.setEnabled(false);
        }catch(Exception ex){
            ex.printStackTrace();
            Console.writeLogInfo("Unable to connect to engine!");
            jMenuItem2.setEnabled(true);
        }
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void btnSendIrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendIrActionPerformed
        String setData = "";
        setData = txtIr.getText()+";"+txtIrType.getText()
                +";"+txtStartTime.getText()+";"+txtEndTime.getText()
                +";"+txtDir.getText()+";"+txtRoadName.getText()
                +";"+txtUpPoint.getText()+";"+txtDnPoint.getText()
                +";"+txtUpNodeId.getText()+";"+txtDnNodeId.getText()
                +";"+txtUpSiteId.getText()+";"+txtDnSiteId.getText()
                +";"+txtLocType.getText()+";"+txtLocCode.getText()
                +";"+txtLocDetail.getText()+";"+txtVeriState.getText()
                +";"+txtLaneBlockage.getText()+";"+txtCongStatus.getText()
                +";"+txtQEndPoint.getText()+";"+txtCongStartTime.getText()
                +";"+txtCongEndTime.getText()+";"+txtCongEndTime.getText()
                +";"+txtTimeRemoval.getText()+";"+txtDisplayLinkId.getText()
                +";"+txtNoOfVeh.getText()+";"+txtImportant.getText()
                +";"+txtCause.getText()+";"+txtTypeDetail.getText();
        lstItemResults.clear();
        panelUi.lstResult.setModel(lstItemResults);
        GlobalVariable.messages = setData;
    }//GEN-LAST:event_btnSendIrActionPerformed

    private void txtDnNodeIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDnNodeIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDnNodeIdActionPerformed

    private void txtImportantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtImportantActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtImportantActionPerformed

    private void txtCauseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCauseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCauseActionPerformed

    private void txtTypeDetailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTypeDetailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTypeDetailActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TiHubPanel.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TiHubPanel().setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSendIr;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lblIr;
    private javax.swing.JList lstResult;
    private javax.swing.JMenu menuStart;
    private javax.swing.JLabel txtAddCongEnd;
    private javax.swing.JLabel txtAddCongStart;
    private javax.swing.JLabel txtAddEnd;
    private javax.swing.JLabel txtAddRemoval;
    private javax.swing.JLabel txtAddStart;
    private javax.swing.JTextArea txtArea;
    private javax.swing.JTextField txtCause;
    private javax.swing.JLabel txtClearCongStart;
    private javax.swing.JLabel txtClearEnd;
    private javax.swing.JLabel txtClearRemoval;
    private javax.swing.JTextField txtCongEndTime;
    private javax.swing.JTextField txtCongStartTime;
    private javax.swing.JTextField txtCongStatus;
    private javax.swing.JTextField txtDir;
    private javax.swing.JTextField txtDisplayLinkId;
    private javax.swing.JTextField txtDnNodeId;
    private javax.swing.JTextField txtDnPoint;
    private javax.swing.JTextField txtDnSiteId;
    private javax.swing.JTextField txtEndTime;
    private javax.swing.JTextField txtImportant;
    private javax.swing.JTextField txtIr;
    private javax.swing.JTextField txtIrType;
    private javax.swing.JTextField txtLaneBlockage;
    private javax.swing.JTextField txtLocCode;
    private javax.swing.JTextField txtLocDetail;
    private javax.swing.JTextField txtLocType;
    private javax.swing.JTextField txtNoOfVeh;
    private javax.swing.JTextField txtQEndPoint;
    private javax.swing.JTextField txtRoadName;
    private javax.swing.JTextField txtStartTime;
    private javax.swing.JTextField txtTimeRemoval;
    private javax.swing.JTextField txtTypeDetail;
    private javax.swing.JTextField txtUpNodeId;
    private javax.swing.JTextField txtUpPoint;
    private javax.swing.JTextField txtUpSiteId;
    private javax.swing.JTextField txtVeriState;
    // End of variables declaration//GEN-END:variables
}
