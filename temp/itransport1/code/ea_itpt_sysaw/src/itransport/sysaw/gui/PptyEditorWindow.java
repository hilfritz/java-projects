package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.app.FileMgr;
import itransport.sysaw.utils.SYSAWPpty;
import itransport.sysaw.utils.ItptSFTPClient;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileFilter;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultHighlighter;
import javax.swing.text.DefaultHighlighter.DefaultHighlightPainter;
import org.apache.log4j.Logger;
/**
 * <p>Title: SYSAW - PptyEditorWindow</p>
 * <p>Description: GUI for user to manage properties file.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20101013  HG     Initial creation
 */
public class PptyEditorWindow extends SYSAWFrame{

    private static final Logger LOG = Logger.getLogger(PptyEditorWindow.class);
    
    private JFileChooser fc;
    private PptyFileFilter filter;
    private String moduleName;
    private String pptyFileName;
    private String downloadedPptyFile;
    private String fileToBeRestored;
    private String msg;
    private boolean isSaved;
    private boolean isChanged;
    private boolean isFoRestore;
    private DefaultHighlighter hilit;
    private DefaultHighlightPainter painter;
    final static Color  HILIT_COLOR = Color.LIGHT_GRAY;
    final static Color  ERROR_COLOR = Color.PINK;
    final static String CANCEL_ACTION = "cancel-search";

    private static short locationX = 50;
    private static short locationY = 30;
    private static final short locationIncs = 10;

    public PptyEditorWindow(String module, String file) {
        moduleName = module;
        pptyFileName = file;
        initComponents();
        init();
    }

    @Override
    public void showWindow() {
        if (moduleName.equals(SYSAWPpty.moduleNameOIM)) {
            downloadedPptyFile = saveToDisk(ItptSFTPClient.downloadFile(SYSAWPpty.OIM_1_IP_ADDR, SYSAWPpty.OIM_PROP_LOCATION, pptyFileName), pptyFileName);
        } else if (moduleName.equals(SYSAWPpty.moduleNameTIM)) {
            downloadedPptyFile = saveToDisk(ItptSFTPClient.downloadFile(SYSAWPpty.TIM_1_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, pptyFileName), pptyFileName);
        } else if (moduleName.equals(SYSAWPpty.moduleNameTEM)) {
            downloadedPptyFile = saveToDisk(ItptSFTPClient.downloadFile(SYSAWPpty.TEM_1_IP_ADDR, SYSAWPpty.TEM_PROP_LOCATION, pptyFileName), pptyFileName);
        } else if (moduleName.equals(SYSAWPpty.moduleNameSIM)) {
            downloadedPptyFile = saveToDisk(ItptSFTPClient.downloadFile(SYSAWPpty.SIM_1_IP_ADDR, SYSAWPpty.SIM_PROP_LOCATION, pptyFileName), pptyFileName);
        } else if (moduleName.equals(SYSAWPpty.moduleNameDISSEM)) {
            boolean corbaReady = true;
            if (!TimCorbaClient.getInstance().ready) {
                corbaReady = TimCorbaClient.getInstance().init();
                LOG.info("Corba server not ready. Trying to re-connect to Corba server.");
            }
            if (!corbaReady) {
                msg = "SYSAW can not connect to Corba server.\n";
                showErrWindow(this, msg);
                return;
            }

            downloadedPptyFile = TimCorbaClient.getInstance().downloadPptyFile(moduleName, pptyFileName);
        } else {
            msg = "Unkown module name: " + moduleName;
            showErrWindow(this, msg);
            return;
        }

        if (downloadedPptyFile != null) {
            isFoRestore = false;
            setContents(downloadedPptyFile);
            setVisible(true);
        } else {
            msg = "Downloading properties file " + pptyFileName + " failed. Please check your log file.";
            showErrWindow(this, msg);
        }

    }

    private String saveToDisk(byte[] content, String fileName) {
        if (content.length != 0) {
            return FileMgr.saveBytesToFile(content, SYSAWPpty.pptyInDir + "/" + FileMgr.today(), fileName + FileMgr.now());
        } else {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextFieldSearch = new javax.swing.JTextField();
        jButtonUploadProperties = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jButtonCancelUpdateProperties = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea = new javax.swing.JTextArea();
        Backup = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItemBackup = new javax.swing.JMenuItem();
        jMenuItemRestore = new javax.swing.JMenuItem();
        jMenuItemSaveProperties = new javax.swing.JMenuItem();
        jMenuItemExitEditor = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItemCopy = new javax.swing.JMenuItem();
        jMenuItemPaste = new javax.swing.JMenuItem();
        jMenuItemSelectAll = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);

        jLabel1.setText("Enter Keyword");

        jButtonUploadProperties.setText("Apply Changes");
        jButtonUploadProperties.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUploadPropertiesActionPerformed(evt);
            }
        });

        jButtonCancelUpdateProperties.setText("Close Window");
        jButtonCancelUpdateProperties.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCancelUpdatePropertiesActionPerformed(evt);
            }
        });

        jTextArea.setColumns(20);
        jTextArea.setRows(5);
        jScrollPane1.setViewportView(jTextArea);

        jMenu1.setText("File");

        jMenuItemBackup.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_B, java.awt.event.InputEvent.SHIFT_MASK | java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemBackup.setText("Backup");
        jMenuItemBackup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemBackupActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemBackup);

        jMenuItemRestore.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_R, java.awt.event.InputEvent.SHIFT_MASK | java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemRestore.setText("Restore");
        jMenuItemRestore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemRestoreActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemRestore);

        jMenuItemSaveProperties.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.SHIFT_MASK | java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemSaveProperties.setText("Save");
        jMenuItemSaveProperties.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemSavePropertiesActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemSaveProperties);

        jMenuItemExitEditor.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.SHIFT_MASK | java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemExitEditor.setText("Exit");
        jMenuItemExitEditor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemExitEditorActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemExitEditor);

        Backup.add(jMenu1);

        jMenu2.setText("Edit");

        jMenuItemCopy.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemCopy.setText("Copy");
        jMenu2.add(jMenuItemCopy);

        jMenuItemPaste.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_V, java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemPaste.setText("Paste");
        jMenu2.add(jMenuItemPaste);

        jMenuItemSelectAll.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_MASK));
        jMenuItemSelectAll.setText("Select All");
        jMenu2.add(jMenuItemSelectAll);

        Backup.add(jMenu2);

        setJMenuBar(Backup);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(366, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(184, Short.MAX_VALUE)
                .addComponent(jButtonUploadProperties)
                .addGap(66, 66, 66)
                .addComponent(jButtonCancelUpdateProperties)
                .addGap(264, 264, 264))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 712, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 702, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextFieldSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 489, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonUploadProperties)
                    .addComponent(jButtonCancelUpdateProperties))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItemBackupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemBackupActionPerformed
        
        doBackUp();
    }//GEN-LAST:event_jMenuItemBackupActionPerformed

    private void jButtonCancelUpdatePropertiesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCancelUpdatePropertiesActionPerformed
        
        doCancelUpdatePpty();
    }//GEN-LAST:event_jButtonCancelUpdatePropertiesActionPerformed

    private void jMenuItemExitEditorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemExitEditorActionPerformed
        
        doCancelUpdatePpty();
    }//GEN-LAST:event_jMenuItemExitEditorActionPerformed

    private void jMenuItemRestoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemRestoreActionPerformed

        doRestore();
    }//GEN-LAST:event_jMenuItemRestoreActionPerformed

    private void jMenuItemSavePropertiesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemSavePropertiesActionPerformed

        doSave();
    }//GEN-LAST:event_jMenuItemSavePropertiesActionPerformed

    private void jButtonUploadPropertiesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUploadPropertiesActionPerformed

        doUpdatePpty();
    }//GEN-LAST:event_jButtonUploadPropertiesActionPerformed

    private void init(){
        setTitle("Property File Editor ---" + moduleName + ":" + pptyFileName);
        fc = new JFileChooser(SYSAWPpty.pptyBakDir);
        filter = new PptyFileFilter(pptyFileName);
        fc.setMultiSelectionEnabled(false);
        updateLocationXY();
        setLocation(locationX, locationY);
        hilit = new DefaultHighlighter();
        painter = new DefaultHighlighter.DefaultHighlightPainter(HILIT_COLOR);
        jTextArea.setHighlighter(hilit);
        jTextArea.getDocument().addDocumentListener(new DocumentListener(){

            public void insertUpdate(DocumentEvent e) {
                isChanged = true;
            }

            public void removeUpdate(DocumentEvent e) {
                isChanged = true;
            }

            public void changedUpdate(DocumentEvent e) {
                isChanged = true;
            }
        });
        jTextFieldSearch.getDocument().addDocumentListener(new DocumentListener(){

            public void insertUpdate(DocumentEvent e) {
                search();
            }

            public void removeUpdate(DocumentEvent e) {
                search();
            }

            public void changedUpdate(DocumentEvent e) {
            }
        });
        InputMap im = jTextFieldSearch.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = jTextFieldSearch.getActionMap();
        im.put(KeyStroke.getKeyStroke("ESCAPE"), CANCEL_ACTION);
        am.put(CANCEL_ACTION, new CancelAction());
        pack();
    }

    private synchronized void updateLocationXY(){
        if(locationX>200){
            locationX = 50;
            locationY = 30;
        }else{
            locationX = (short) (locationX + locationIncs);
            locationY = (short) (locationY + locationIncs);
        }
    }

    private void doUpdatePpty() {
        if(isFoRestore){
            msg = "You're about this restore this properties file to " + moduleName + ".\n\n";
            msg = msg + "Are you sure to continue?";
        }else{
            if(isChanged){
                msg = "You are about to apply the changes to properties file to " + moduleName + ".\n\n";
                msg = msg + "Are you sure to continue?";
            }else{
                msg = "No changes has been made to this properties file.\n\n";
                msg = msg + "Do you still want to upload this properties file to " + moduleName + "?\n";

            }
        }
        int result = JOptionPane.showConfirmDialog(this, msg, "Message", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (result == JOptionPane.YES_OPTION) {
            byte data[] = jTextArea.getText().getBytes();
            FileMgr.saveBytesToFile(data, SYSAWPpty.pptyOutDir + "/" + FileMgr.today(), pptyFileName + FileMgr.now());

            boolean refresh = false;
            boolean upload = false;
            if (moduleName.equals(SYSAWPpty.moduleNameOIM)) {
                upload = ItptSFTPClient.uploadFile(SYSAWPpty.OIM_1_IP_ADDR, SYSAWPpty.OIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
                upload = upload & ItptSFTPClient.uploadFile(SYSAWPpty.OIM_2_IP_ADDR, SYSAWPpty.OIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
            } else if (moduleName.equals(SYSAWPpty.moduleNameTIM)) {
                upload = ItptSFTPClient.uploadFile(SYSAWPpty.TIM_1_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
                upload = upload & ItptSFTPClient.uploadFile(SYSAWPpty.TIM_2_IP_ADDR, SYSAWPpty.TIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
            } else if (moduleName.equals(SYSAWPpty.moduleNameTEM)) {
                upload = ItptSFTPClient.uploadFile(SYSAWPpty.TEM_1_IP_ADDR, SYSAWPpty.TEM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
                upload = upload & ItptSFTPClient.uploadFile(SYSAWPpty.TEM_2_IP_ADDR, SYSAWPpty.TEM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
            } else if (moduleName.equals(SYSAWPpty.moduleNameSIM)) {
                upload = ItptSFTPClient.uploadFile(SYSAWPpty.SIM_1_IP_ADDR, SYSAWPpty.SIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
                upload = upload & ItptSFTPClient.uploadFile(SYSAWPpty.SIM_2_IP_ADDR, SYSAWPpty.SIM_PROP_LOCATION, pptyFileName, SYSAWPpty.pptyOutDir + "/" + FileMgr.today() + "/" + pptyFileName + FileMgr.now());
            } else if (moduleName.equals(SYSAWPpty.moduleNameDISSEM)) {
                upload = true;
            }

            if (upload) {
                refresh = TimCorbaClient.getInstance().uploadPptyFile(moduleName, pptyFileName, data) == SYSAWPpty.corbaFileTransferSuccess;

                if (refresh) {
                    msg = "New properties file has been reloaded by " + moduleName + ".";
                    showInfoWindow(this, msg);
                } else {
                    msg = "New properties file has failed to be reloaded by " + moduleName + ".";
                    showErrWindow(this, msg);
                }
            } else {
                msg = "New properties file has failed to be uploaded to " + moduleName + ".";
                showErrWindow(this, msg);
            }

            isSaved = true;
            isChanged = false;
        }
    }

    private void doCancelUpdatePpty() {
        if(isChanged && !isSaved){
            msg = "You are about to exit this editor. All changes will NOT be saved.\n\n";
            msg = msg + "Are you sure to continue?";
        }else{
            msg = "You are about to exit this editor. \n\n";
            msg = msg + "Are you sure to continue?";
        }
        int result = JOptionPane.showConfirmDialog(this, msg, "Warning", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (result == JOptionPane.YES_OPTION) {
            clearEditor();
            setVisible(false);
        }
    }

    private void doBackUp() {
        byte data[] = jTextArea.getText().getBytes();
        String filePath = FileMgr.saveBytesToFile(data, SYSAWPpty.pptyBakDir + "/" + FileMgr.today(), pptyFileName + FileMgr.now());
        msg = "Backup is done. Please find the backup file as follows:\n\n" + filePath;
        showInfoWindow(this, msg);
    }

    private void doRestore() {
        //fc.setSelectedFile(new File(SYSAWPpty.pptyBakDir));
        fc.setFileFilter(filter);
        int result = fc.showDialog(this, "Select a backup file");
        if (result == JFileChooser.APPROVE_OPTION) {
            fileToBeRestored = fc.getSelectedFile().getAbsolutePath();
            setContents(fileToBeRestored);
            isFoRestore = true;
            jButtonUploadProperties.setText("Restore");
        }
    }

    private void doSave() {
        msg = "All changes will be saved on SYSAW \nand will NOT be uploaded to " + moduleName;
        msg = msg + ".\n\nAre you sure to continue?";
        int result = JOptionPane.showConfirmDialog(this, msg, "Message", JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);
        if (result == JOptionPane.YES_OPTION) {
            byte data[] = jTextArea.getText().getBytes();
            String filePath = FileMgr.saveBytesToFile(data, SYSAWPpty.pptySavedDir + "/" + FileMgr.today(), pptyFileName + FileMgr.now());
            msg = "The properties file has been saved as the following file on SYSAW:\n\n" + filePath;
            showInfoWindow(this, msg);
        }
    }

     public void search() {
        hilit.removeAllHighlights();

        String s = jTextFieldSearch.getText().trim();
        if (s.length() <= 0) {
            jLabel2.setText("Enter key words to search");
            return;
        }

        String content = jTextArea.getText();
        int index = content.indexOf(s, 0);
        if (index >= 0) {
            try {
                int end = index + s.length();
                hilit.addHighlight(index, end, painter);
                jTextArea.setCaretPosition(end);
                jLabel2.setText("'" + s + "' found. Press ESC to end search");
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        } else {
            jLabel2.setText("'" + s + "' not found. Press ESC to start a new search");
        }
    }
    /**
     * This method sets the contents of TextEditor
     * @param file : the path of text file to be displayed
     * @return true if no error
     */
    public boolean setContents(String file) {
        boolean success = false;
        File aFile = new File(file);
        StringBuilder contents = new StringBuilder();
        try {
            BufferedReader input = new BufferedReader(new FileReader(aFile));
            try {
                String line = null;
                while ((line = input.readLine()) != null) {
                    contents.append(line);
                    contents.append("\n");
                }
            } finally {
                input.close();
            }
            jTextArea.setText(contents.toString());
            jTextArea.setCaretPosition(0);
            success = true;
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return success;
    }

    private void clearEditor() {
        jTextArea.setText("");
        jButtonUploadProperties.setText("Apply Change");
    }

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar Backup;
    private javax.swing.JButton jButtonCancelUpdateProperties;
    private javax.swing.JButton jButtonUploadProperties;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuItem jMenuItemBackup;
    private javax.swing.JMenuItem jMenuItemCopy;
    private javax.swing.JMenuItem jMenuItemExitEditor;
    private javax.swing.JMenuItem jMenuItemPaste;
    private javax.swing.JMenuItem jMenuItemRestore;
    private javax.swing.JMenuItem jMenuItemSaveProperties;
    private javax.swing.JMenuItem jMenuItemSelectAll;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea;
    private javax.swing.JTextField jTextFieldSearch;
    // End of variables declaration//GEN-END:variables

    
    class PptyFileFilter extends FileFilter {
        private String pptyFile;

        public PptyFileFilter(String pptyFileName) {
            pptyFile = pptyFileName;
        }

        @Override
        public boolean accept(File f) {
            if (f.isDirectory()) {
                return true;
            }
            if (f.getName().startsWith(pptyFile)) {
                return true;
            }
            return false;
        }

        @Override
        public String getDescription() {
            return pptyFile + " backup file";
        }
    }
     
    class CancelAction extends AbstractAction {
        public void actionPerformed(ActionEvent ev) {
            hilit.removeAllHighlights();
            jTextFieldSearch.setText("");
        }
    }
}
