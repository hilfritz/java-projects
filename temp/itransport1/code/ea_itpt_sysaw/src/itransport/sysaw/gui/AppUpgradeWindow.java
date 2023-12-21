package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.app.FileMgr;
import itransport.sysaw.utils.ItptSFTPClient;
import itransport.sysaw.utils.SYSAWPpty;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileFilter;

/**
 * <p>Title: SYSAW - ChangePasswordWindow</p>
 * <p>Description: GUI for application updates dispatch</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */

public class AppUpgradeWindow extends SYSAWFrame {

    private static AppUpgradeWindow instance;
    private JFileChooser fc;
    private String recentOpenedDir = "C:/";
    private String appUpdateSource;
    private String moduleName;

    private AppUpgradeWindow() {
        initComponents();
        init();
    }

    @Override
    public void showWindow(){
        AppUpgradeWindow.getInstance().setVisible(true);
    }

    public static AppUpgradeWindow getInstance(){
        if(instance==null){
            instance = new AppUpgradeWindow();
        }else if(instance.isClosed){
            instance = new AppUpgradeWindow();
        }
        return instance;
    }

    private void init(){
        setTitle("Application Upgrade");
        setClosable(true);
        setBounds(100,100,400, 300);
        jComboBoxModuleList.addItem("OIM");
        jComboBoxModuleList.addItem("TIM");
        jComboBoxModuleList.addItem("TEM");
        jComboBoxModuleList.addItem("SIM");
        jComboBoxModuleList.addItem("DISSEM");
        jComboBoxModuleList.addActionListener(new ActionListener(){

            public void actionPerformed(ActionEvent e) {
                JComboBox cb = (JComboBox)e.getSource();
                moduleName = (String)cb.getSelectedItem();
                updateDefaultUpdatesDir();
            }
        });
        jComboBoxModuleList.setSelectedIndex(0);

        fc = new JFileChooser();
        pack();
    }

    private void updateDefaultUpdatesDir(){
        if(moduleName.equals("OIM")){
            jTextFieldUpdateDestDir.setText(SYSAWPpty.oimAppUpdateDir);
        }else if (moduleName.equals("TIM")){
            jTextFieldUpdateDestDir.setText(SYSAWPpty.timAppUpdateDir);
        }else if (moduleName.equals("TEM")){
            jTextFieldUpdateDestDir.setText(SYSAWPpty.temAppUpdateDir);
        }else if (moduleName.equals("SIM")){
            jTextFieldUpdateDestDir.setText(SYSAWPpty.simAppUpdateDir);
        }else if (moduleName.equals("DISSEM")){
            jTextFieldUpdateDestDir.setText(SYSAWPpty.dissemAppUpdateDir);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextFieldSource = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jComboBoxModuleList = new javax.swing.JComboBox();
        jLabel3 = new javax.swing.JLabel();
        jTextFieldUpdateDestDir = new javax.swing.JTextField();
        jButtonUpdateSubmit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
        setTitle("Application Updater");

        jLabel1.setText("Source File");

        jTextFieldSource.setText("Click to select application updates");
        jTextFieldSource.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextFieldSourceMouseClicked(evt);
            }
        });
        jTextFieldSource.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldSourceActionPerformed(evt);
            }
        });

        jLabel2.setText("Module");

        jLabel3.setText("Destination");

        jButtonUpdateSubmit.setText("Update");
        jButtonUpdateSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdateSubmitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(167, 167, 167)
                .addComponent(jButtonUpdateSubmit)
                .addContainerGap(138, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(52, 52, 52))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(50, 50, 50))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(70, 70, 70)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jComboBoxModuleList, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(205, 205, 205))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jTextFieldUpdateDestDir, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextFieldSource, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 229, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBoxModuleList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextFieldSource, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextFieldUpdateDestDir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(jButtonUpdateSubmit)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonUpdateSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateSubmitActionPerformed

        doAppUpgrade();
    }//GEN-LAST:event_jButtonUpdateSubmitActionPerformed

    private void jTextFieldSourceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldSourceActionPerformed

    }//GEN-LAST:event_jTextFieldSourceActionPerformed

    private void jTextFieldSourceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextFieldSourceMouseClicked
        doSelectUpdatesFile();
    }//GEN-LAST:event_jTextFieldSourceMouseClicked

    private void doAppUpgrade() {
        String sourceFilePath = jTextFieldSource.getText();
        File sourceFile = new File(sourceFilePath);
        if (sourceFile.exists()) {
            byte[] data;
            String fileOnDisk = null;
            String filename = null;
            if (sourceFile.isDirectory()) {
                String fileToUploaded = FileMgr.zip(sourceFilePath, SYSAWPpty.sysawTmpFolder, moduleName);
                data = FileMgr.getBytesFromFile(fileToUploaded);
                fileOnDisk = fileToUploaded;
                //FileMgr.deleteFile(fileToUploaded);
                filename = moduleName + ".zip";
            } else {
                data = FileMgr.getBytesFromFile(sourceFilePath);
                fileOnDisk = sourceFilePath;
                filename = sourceFile.getName();
            }

            boolean upload1 = true;
            boolean upload2 = true;
            String path1 = null;
            String path2 = null;
            if (moduleName.equals("OIM")) {
                path1 = SYSAWPpty.OIM_1_IP_ADDR;
                path2 = SYSAWPpty.OIM_2_IP_ADDR;
                upload1 = ItptSFTPClient.uploadFile(SYSAWPpty.OIM_1_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
                upload2 = ItptSFTPClient.uploadFile(SYSAWPpty.OIM_2_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
            } else if (moduleName.equals("TIM")) {
                path1 = SYSAWPpty.TIM_1_IP_ADDR;
                path2 = SYSAWPpty.TIM_2_IP_ADDR;
                upload1 = ItptSFTPClient.uploadFile(SYSAWPpty.TIM_1_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
                upload2 = ItptSFTPClient.uploadFile(SYSAWPpty.TIM_2_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
            } else if (moduleName.equals("TEM")) {
                path1 = SYSAWPpty.TEM_1_IP_ADDR;
                path2 = SYSAWPpty.TEM_2_IP_ADDR;
                upload1 = ItptSFTPClient.uploadFile(SYSAWPpty.TEM_1_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
                upload2 = ItptSFTPClient.uploadFile(SYSAWPpty.TEM_2_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
            } else if (moduleName.equals("SIM")) {
                path1 = SYSAWPpty.SIM_1_IP_ADDR;
                path2 = SYSAWPpty.SIM_2_IP_ADDR;
                upload1 = ItptSFTPClient.uploadFile(SYSAWPpty.SIM_1_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
                upload2 = ItptSFTPClient.uploadFile(SYSAWPpty.SIM_2_IP_ADDR, jTextFieldUpdateDestDir.getText(), filename, fileOnDisk);
            } else if (moduleName.equals("DISSEM")) {
                path1 = moduleName;
                upload1 = TimCorbaClient.getInstance().upgradeApplication(moduleName, jTextFieldUpdateDestDir.getText() + filename, data);
            }

            if (upload1 == false) {
                showErrWindow(instance, "Unknown error occured while uploading updates to " + path1);
            }
            if (upload2 == false) {
                showErrWindow(instance, "Unknown error occured while uploading updates to " + path2);
            }
            if (upload1 && upload2) {
                showInfoWindow(instance, fileOnDisk + " has been uploaded to " + moduleName);
            }


        } else {
            showErrWindow(instance, sourceFilePath + " does not exsit.");
        }
    }
    
    private void doSelectUpdatesFile(){
        fc.setSelectedFile(new File(recentOpenedDir));
        fc.setFileFilter(new UpdatesFileFilter(moduleName));
        fc.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        int result = fc.showDialog(instance, "Select updates file or folder");
        if (result == JFileChooser.APPROVE_OPTION) {
            appUpdateSource = fc.getSelectedFile().getAbsolutePath();
            jTextFieldSource.setText(appUpdateSource);
            File tmpFile = new File(appUpdateSource);
            recentOpenedDir = tmpFile.getParent();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonUpdateSubmit;
    private javax.swing.JComboBox jComboBoxModuleList;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField jTextFieldSource;
    private javax.swing.JTextField jTextFieldUpdateDestDir;
    // End of variables declaration//GEN-END:variables

    class UpdatesFileFilter extends FileFilter {
        private String module;

        public UpdatesFileFilter(String moduleName) {
            module = moduleName;
        }

        @Override
        public boolean accept(File f) {
            if(f.isDirectory()){
                return true;
            }else if(f.isFile()){
                return true;
            }
            return false;
        }

        @Override
        public String getDescription() {
            if(module!=null){
                return module +" updates file";
            }
            return "updates file";
        }
    }
}
