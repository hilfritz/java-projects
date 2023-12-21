package itransport.sysaw.gui;

import itransport.sysaw.utils.SYSAWPpty;
import itransport.sysaw.app.SYSAWAppMain;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - SYSAWMenuBar</p>
 * <p>Description: SYSAW menu bar</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */
public class SYSAWMenuBar extends JMenuBar {

    private static final Logger LOG = Logger.getLogger(SYSAWMenuBar.class);
    //default components
    public JMenu menuHome;
    public JMenu menuAdmin;
    public JMenu menuTools;
    public JMenu menuView;
    public JMenu menuSYSAWHelp;
    public JMenuItem menuItemChangePassword;
    public JMenuItem menuItemExitSYSAW;
    public JMenuItem menuItemLogout;
    public JMenu menuTIMPpty;
    public JMenu menuTEMPpty;
    public JMenu menuOIMPpty;
    public JMenu menuDissPpty;
    public JMenu menuSIMPpty;
    //customized components
    public JMenuItem menuItemUserAccManager;
    public JMenu menuItemPropertiesManager;
    public JMenuItem menuItemTIMDissemConfig;
    public JMenuItem menuItemDissemPullSevsConfig;
    public JMenuItem menuItemDissemPushSevsConfig;
    public JMenuItem menuItemDissemTmcSevsConfig;
    public JMenuItem menuItemDissemTpegSevsConfig;
    public JMenuItem menuItemRestoreDeletedIR;
    public JMenuItem menuItemRestoreDB;
    public JMenuItem menuItemAppUpdate;
    public JMenuItem menuItemCheckforMismatch;
    public JMenuItem menuItemMgtDissemAlarm;
    public JMenuItem menuItemMgtDissemIR;
    public JMenuItem menuItemViewAlertMessage;
    public JMenuItem menuItemSystemHealth;
    public JMenuItem menuItemHealthTrafficData;
    public JMenu menuSysSetting;
    public JMenuItem menuItemEaSystemSettings;
    public JMenuItem menuItemStSystemSettings;

    public SYSAWMenuBar() {
        LOG.info("Initializing SYSAW menu bar...");
        initSYSAWMenuBar();
        LOG.info("Initializing SYSAW menu bar...done");
    }

    //called when user is adminstrator
    public void addMenuItemManageAccount() {
        menuItemUserAccManager = new JMenuItem("Manage Account");
        menuAdmin.add(menuItemUserAccManager);
        menuItemUserAccManager.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                AcctMgtWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemPropertiesConfig() {
        menuItemPropertiesManager = new JMenu("Configure Properties");
        menuTools.add(menuItemPropertiesManager);

        menuTIMPpty = new JMenu(SYSAWPpty.moduleNameTIM);
        menuTEMPpty = new JMenu(SYSAWPpty.moduleNameTEM);
        menuOIMPpty = new JMenu(SYSAWPpty.moduleNameOIM);
        menuDissPpty = new JMenu(SYSAWPpty.moduleNameDISSEM);
        menuSIMPpty = new JMenu(SYSAWPpty.moduleNameSIM);

        menuItemPropertiesManager.add(menuTIMPpty);
        createPptyEditors(SYSAWPpty.timPptyFiles, SYSAWPpty.moduleNameTIM, menuTIMPpty);
        menuItemPropertiesManager.add(menuTEMPpty);
        createPptyEditors(SYSAWPpty.temPptyFiles, SYSAWPpty.moduleNameTEM, menuTEMPpty);
        menuItemPropertiesManager.add(menuOIMPpty);
        createPptyEditors(SYSAWPpty.oimPptyFiles, SYSAWPpty.moduleNameOIM, menuOIMPpty);
        menuItemPropertiesManager.add(menuDissPpty);
        createPptyEditors(SYSAWPpty.dissemPptyFiles, SYSAWPpty.moduleNameDISSEM, menuDissPpty);
        menuItemPropertiesManager.add(menuSIMPpty);
        createPptyEditors(SYSAWPpty.simPptyFiles, SYSAWPpty.moduleNameSIM, menuSIMPpty);

    }

    public void addMenuItemTIMDissemConfig() {
        menuItemTIMDissemConfig = new JMenuItem("Configure TIM-Dissem Data");
        menuTools.add(menuItemTIMDissemConfig);
        menuItemTIMDissemConfig.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                TIMDissemConfigWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemDissemPullSvcConfig() {
        menuItemDissemPullSevsConfig = new JMenuItem("Configure Dissem Pull Service");
        menuTools.add(menuItemDissemPullSevsConfig);
        menuItemDissemPullSevsConfig.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemPullServiceWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemDissemPushSvcConfig() {
        menuItemDissemPushSevsConfig = new JMenuItem("Configure Dissem Push Service");
        menuTools.add(menuItemDissemPushSevsConfig);
        menuItemDissemPushSevsConfig.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemPushServiceWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemDissemTmcSvcConfig() {
        menuItemDissemTmcSevsConfig = new JMenuItem("Configure Dissem TMC Service");
        menuTools.add(menuItemDissemTmcSevsConfig);
        menuItemDissemTmcSevsConfig.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemTmcServiceWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemDissemTpegSvcConfig() {
        menuItemDissemTpegSevsConfig = new JMenuItem("Configure Dissem TPEG Service");
        menuTools.add(menuItemDissemTpegSevsConfig);
        menuItemDissemTpegSevsConfig.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemTpegServiceWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemRestoreDeleteIR() {
        menuItemRestoreDeletedIR = new JMenuItem("Restore Delete IR");
        menuTools.add(menuItemRestoreDeletedIR);
        menuItemRestoreDeletedIR.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                IRRestorationWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemRestoreDB() {
        menuItemRestoreDB = new JMenuItem("Restore DB");
        menuTools.add(menuItemRestoreDB);
        menuItemRestoreDB.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DBRestorationWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemUpgradeApplication() {
        menuItemAppUpdate = new JMenuItem("Update Application");
        menuTools.add(menuItemAppUpdate);
        menuItemAppUpdate.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                AppUpgradeWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemCheckEqpMismatch() {
        menuItemCheckforMismatch = new JMenuItem("Check for Mismatch");
        menuTools.add(menuItemCheckforMismatch);
        menuItemCheckforMismatch.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                LinkIdEquipIdMismatchWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemMgtDissemAlarm() {
        menuItemMgtDissemAlarm = new JMenuItem("Manage Dissem Alarm");
        menuTools.add(menuItemMgtDissemAlarm);
        menuItemMgtDissemAlarm.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemAlarmMgtWindow.getInstance().showWindow();
            }
        });

        menuItemMgtDissemIR = new JMenuItem("Manage Dissem IR");
        menuTools.add(menuItemMgtDissemIR);
        menuItemMgtDissemIR.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                DissemIRMgtWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemViewAlert() {
        menuItemViewAlertMessage = new JMenuItem("UMH-GLIDE Alert");
        menuView.add(menuItemViewAlertMessage);
        menuItemViewAlertMessage.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                UmhGlideLogWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemSystemHealth() {
//        menuItemSystemHealth = new JMenuItem("Health Status(System)");
//        menuView.add(menuItemSystemHealth);
//        menuItemSystemHealth.addActionListener(new ActionListener() {
//
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                SystemHealthMornitor.getInstance().showWindow();
//            }
//        });

        menuItemHealthTrafficData = new JMenuItem("Health Status(Traffic Data)");
        menuView.add(menuItemHealthTrafficData);
        menuItemHealthTrafficData.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                TrafficDataMonitorWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemSystemSettings() {
        menuSysSetting = new JMenu("System Settings");
        add(menuSysSetting, 3);

        menuItemEaSystemSettings = new JMenuItem("EA System Settings");
        menuSysSetting.add(menuItemEaSystemSettings);
        menuItemEaSystemSettings.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                EaSystemSettingsWindow.getInstance().showWindow();
            }
        });

        menuItemStSystemSettings = new JMenuItem("ST System Settings");
        menuSysSetting.add(menuItemStSystemSettings);
        menuItemStSystemSettings.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                StSystemSettingsWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemChangePassword() {
        menuItemChangePassword = new JMenuItem("Change Password");
        menuAdmin.add(menuItemChangePassword);
        menuItemChangePassword.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                ChangePasswordWindow.getInstance().showWindow();
            }
        });
    }

    public void addMenuItemLogout() {
        menuItemLogout = new JMenuItem("Logout");
        menuHome.add(menuItemLogout, 0);
        menuItemLogout.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                menuHome.remove(menuItemLogout);
                SYSAWAppMain.logout();
            }
        });
    }

    private void initSYSAWMenuBar() {
        menuHome = new JMenu("Home");
        menuAdmin = new JMenu("Admin");
        menuTools = new JMenu("Tools");
        menuView = new JMenu("View");
        menuSYSAWHelp = new JMenu("Help");
        menuItemExitSYSAW = new JMenuItem("Exit");
        add(menuHome);
        add(menuAdmin);
        add(menuTools);
        add(menuView);
        add(menuSYSAWHelp);
        menuHome.add(menuItemExitSYSAW);
        menuItemExitSYSAW.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                SYSAWAppMain.exitSYSAW();
            }
        });
    }

    private void createPptyEditors(String pptyFiles[], String module, JMenu menu) {
        for (int i = 0; i < pptyFiles.length; i++) {
            String name = pptyFiles[i];
            JMenuItem item = new JMenuItem(name);
            menu.add(item);
            final PptyEditorWindow editor = new PptyEditorWindow(module, name);
            item.addActionListener(new ActionListener() {

                PptyEditorWindow window = null;

                @Override
                public void actionPerformed(ActionEvent e) {
                    window = editor;
                    window.showWindow();
                }
            });
        }
    }
}
