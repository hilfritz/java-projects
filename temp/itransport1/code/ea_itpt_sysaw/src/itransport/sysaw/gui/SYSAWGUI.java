package itransport.sysaw.gui;

import itransport.sysaw.useracct.FuncInfoEntity;
import itransport.sysaw.utils.SYSAWPpty;
import java.awt.Dimension;
import java.awt.GraphicsDevice;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.beans.PropertyVetoException;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import org.apache.log4j.Logger;

public class SYSAWGUI extends javax.swing.JFrame {

    private SYSAWMenuBar menuBarMain;
    private static final Logger LOG = Logger.getLogger(SYSAWGUI.class);

    public SYSAWGUI() {
        initUIManager();
        initComponents();
        initMenuBar();
        initIcon();
        goToFullScreen();

        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(new KeyEventDispatcher() {

            @Override
            public boolean dispatchKeyEvent(KeyEvent e) {
                if (e.getID() == KeyEvent.KEY_RELEASED && e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    setVisible(false);
                    dispose();
                    setUndecorated(!isUndecorated());
                    setVisible(true);
                    repaint();
                    return true;
                } else {
                    return false;
                }
            }
        });
    }

    public void showGUI() {
        setVisible(true);
        try {
            LoginWindow.getInstance().setSelected(true);
        } catch (PropertyVetoException ex) {
            LOG.error("Error in selecting Login Window", ex);
        }
    }

    private void initComponents() {
        //complete code
        desktop = new javax.swing.JDesktopPane();
        desktop.setVisible(true);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("System Admin Workstation");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setName("SYSAWFrame"); // NOI18N
        setUndecorated(true);

        desktop.setBackground(java.awt.SystemColor.activeCaption);
        desktop.setDoubleBuffered(true);
        desktop.setDragMode(javax.swing.JDesktopPane.OUTLINE_DRAG_MODE);
        desktop.setVerifyInputWhenFocusTarget(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktop, javax.swing.GroupLayout.DEFAULT_SIZE, 914, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktop, javax.swing.GroupLayout.DEFAULT_SIZE, 688, Short.MAX_VALUE));

        LoginWindow.getInstance().setVisible(true);

    }// </editor-fold>

    //--------------------------------------------------------------------------
    //The following methods initialize the components in SYSAW GUI and load those
    //componets according to user's pre-assigned access rights
    //--------------------------------------------------------------------------
    public void loadDefaultWindows() {
        //SystemHealthMornitor.getInstance().showWindow();
    }

    private void goToFullScreen() {
        setExtendedState(MAXIMIZED_BOTH);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setBounds(0, 0, screenSize.width, screenSize.height);
    }

    private void goToFullMode() {
        GraphicsDevice defaultGD =
                java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        if (defaultGD.isFullScreenSupported()) {
            try {
                defaultGD.setFullScreenWindow(this);
            } catch (Exception e) {
                LOG.info("Exception in entering full mode:" + e);
                JOptionPane.showMessageDialog(this, "Full mode not supported!");
                defaultGD.setFullScreenWindow(null);
            }
        }
    }

    private void initIcon() {
        BufferedImage image = null;
        try {
            File imageFile = new File(SYSAWPpty.sysawIconFile);
            image = ImageIO.read(imageFile);
            this.setIconImage(image);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void initUIManager() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            //do nothing
        }
    }

    //this method adds the common menubars
    private void initMenuBar() {
        menuBarMain = new SYSAWMenuBar();
        setJMenuBar(menuBarMain);
    }
    //this method initialize the common menu items

    public void initMenuItems(List<FuncInfoEntity> fl, boolean userIsAdmin) {
        menuBarMain.addMenuItemChangePassword();
        if (userIsAdmin) {
            guiAddMenuUserAccount();
        }
        for (int i = 0; i < fl.size(); i++) {
            addFuncMuneItem(fl.get(i).getFuncID());
        }
        guiAddMenuLogout();
        LOG.debug("Toolbar initialized.");
    }

    public void resetMenuBar() {
        initMenuBar();
    }

    private void addFuncMuneItem(int funcID) {
        switch (funcID) {
            case 1:
                guiAddMenuPropertiesConfig();
                break;
            case 2:
                guiAddMenuTIMDissemConfig();
                break;
            case 3:
                guiAddMenuDissemSvcConfig();
                break;
            case 4:
                guiAddMenuRestoreDeleteIR();
                break;
            case 5:
                guiAddMenuRestoreDB();
                break;
            case 6:
                guiAddMenuUpgradeApplication();
                break;
            case 7:
                guiAddMenuCheckEqpMismatch();
                break;
            case 8:
                guiAddMenuMgtDissemAlarm();
                break;
            case 9:
                guiAddMenuViewAlert();
                break;
            case 10:
                guiAddMenuSystemHealth();
                break;
            case 11:
                guiAddMenuSystemSettings();
                break;
        }
    }

    private void guiAddMenuUserAccount() {
        menuBarMain.addMenuItemManageAccount();

    }

    private void guiAddMenuPropertiesConfig() {
        menuBarMain.addMenuItemPropertiesConfig();
    }

    private void guiAddMenuTIMDissemConfig() {
        menuBarMain.addMenuItemTIMDissemConfig();
        //menuBarMain.menuItemTIMDissemConfig.linkToInternalFrame(InternalFrameTIMDissemConfig);
    }

    private void guiAddMenuDissemSvcConfig() {
        menuBarMain.addMenuItemDissemPullSvcConfig();
        menuBarMain.addMenuItemDissemPushSvcConfig();
        menuBarMain.addMenuItemDissemTmcSvcConfig();
        menuBarMain.addMenuItemDissemTpegSvcConfig();
        //menuBarMain.menuItemDissemSevsConfig.linkToInternalFrame(InternalFrameDissemServiceConfig);
    }

    private void guiAddMenuRestoreDeleteIR() {
        menuBarMain.addMenuItemRestoreDeleteIR();
        //menuBarMain.menuItemRestoreDeletedIR.linkToInternalFrame(DeletedIRInternalFrame);
    }

    private void guiAddMenuRestoreDB() {
        menuBarMain.addMenuItemRestoreDB();
        //menuBarMain.menuItemRestoreDB.linkToInternalFrame(DBRestoreInternalFrame);
    }

    private void guiAddMenuUpgradeApplication() {
        menuBarMain.addMenuItemUpgradeApplication();
        //menuBarMain.menuItemAppUpdate.linkToInternalFrame(InternalFrameApplicationUpdate);
    }

    private void guiAddMenuCheckEqpMismatch() {
        menuBarMain.addMenuItemCheckEqpMismatch();
        //menuBarMain.menuItemCheckforMismatch.linkToInternalFrame(MismatchedEquipmentIDInternalFrame);
    }

    private void guiAddMenuMgtDissemAlarm() {
        menuBarMain.addMenuItemMgtDissemAlarm();
        //menuBarMain.menuItemMgtDissemAlarm.linkToInternalFrame(DissemTechnicalAlarmInternalFrame);
    }

    private void guiAddMenuViewAlert() {
        menuBarMain.addMenuItemViewAlert();
        //menuBarMain.menuItemViewAlertMessage.linkToInternalFrame(GLIDElUMHAlarmInternalFrame);
    }

    private void guiAddMenuSystemHealth() {
        menuBarMain.addMenuItemSystemHealth();
        //menuBarMain.menuItemViewSystemHealth.linkToInternalFrame(InternalFrameSystemHealthTrafficDataMornitor);
    }

    private void guiAddMenuLogout() {
        menuBarMain.addMenuItemLogout();
    }

    private void guiAddMenuSystemSettings() {
        menuBarMain.addMenuItemSystemSettings();
    }
    
    //to be improved
    public static javax.swing.JDesktopPane desktop;
    // End of variables declaration
}
