package itransport.sysaw.gui;

import itransport.sysaw.app.SYSAWAppMain;
import itransport.sysaw.useracct.UserAccManager;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - LoginWindow</p>
 * <p>Description: GUI for user to login SYSAW. Load default windows if login successful.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */
public class LoginWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(LoginWindow.class);
    private static LoginWindow instance;
    private static String msg = "";
    private static JLabel jLabelUserName;
    private static JLabel jLabelPassword;
    private static JButton userLoginButton;
    private static JTextField userNameTextField;
    private static JPasswordField userPasswordField;

    private LoginWindow() {
        init();
    }

    @Override
    public void showWindow() {
        LoginWindow.getInstance().setVisible(true);
    }

    public static LoginWindow getInstance() {
        if (instance == null) {
            instance = new LoginWindow();
        } else if (instance.isClosed) {
            instance = new LoginWindow();
        }
        return instance;
    }

    private void init() {

        setTitle("SYSAW Login");

        jLabelUserName = new JLabel();
        jLabelUserName.setText("User Name");

        jLabelPassword = new JLabel();
        jLabelPassword.setText("Password");

        userLoginButton = new JButton();
        userLoginButton.setText("Login");
        getRootPane().setDefaultButton(userLoginButton);

        userNameTextField = new JTextField();
        userPasswordField = new JPasswordField();

        javax.swing.GroupLayout loginWindowLayout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(loginWindowLayout);
        loginWindowLayout.setHorizontalGroup(
                loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(loginWindowLayout.createSequentialGroup().addGap(32, 32, 32).addGroup(loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jLabelUserName, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(40, 40, 40).addGroup(loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(userPasswordField, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE).addComponent(userNameTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE)).addGap(90, 90, 90)).addGroup(loginWindowLayout.createSequentialGroup().addGap(118, 118, 118).addComponent(userLoginButton, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(144, Short.MAX_VALUE)));
        loginWindowLayout.setVerticalGroup(
                loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(loginWindowLayout.createSequentialGroup().addGap(25, 25, 25).addGroup(loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelUserName).addComponent(userNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(25, 25, 25).addGroup(loginWindowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelPassword).addComponent(userPasswordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18).addComponent(userLoginButton).addContainerGap(32, Short.MAX_VALUE)));
        setBounds(460, 290, 360, 192);

        userLoginButton.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                if (inputIsEmpty(userNameTextField)) {
                    msg = "Please enter your user name!\n";
                    showErrWindow(instance, msg);
                } else if (inputIsEmpty(userPasswordField)) {
                    msg = "Please enter your password!\n";
                    showErrWindow(instance, msg);
                } else if (!SYSAWAppMain.userLogin(userNameTextField.getText(),
                        userPasswordField.getPassword())) {
                    if (SYSAWAppMain.getCurrentUser() == null
                            || !SYSAWAppMain.getCurrentUser().exists()) {
                        msg = "Authentication Information Provided is Invalid";
                    } else if (!SYSAWAppMain.getCurrentUser().isValidLoginPassword()) {
                        msg = "Authentication Information Provided is Invalid";
                    } else if (SYSAWAppMain.getCurrentUser().isLockedDueToExceededFailedAttempts()) {
                        msg = "Your account is locked due to too many failed logins.";
                    } else if (SYSAWAppMain.getCurrentUser().isLockedDueToPasswordExpired()) {
                        msg = "Your account is locked due to password expire.";
                    } else {
                        msg = "Unknown root cause for failed login";
                        LOG.error("Unknown root cause for failed login: " + SYSAWAppMain.getCurrentUser());
                    }
                    userPasswordField.setText(null);
                    showErrWindow(instance, msg);
                } else {

                    msg = "Welcome " + SYSAWAppMain.getCurrentUser().getUserFullName() + "\n\n";
                    msg += "Your last successfully logged in time was: " + UserAccManager.formatDateToString(SYSAWAppMain.getCurrentUser().getLastSuccessLogin()) + "\n";
                    msg += "Your last unsuccessfully logged in time was: " + UserAccManager.formatDateToString(SYSAWAppMain.getCurrentUser().getLastFailLogin());
                    showInfoWindow(instance, msg);

                    //loadDefaultWindows();

                    if (SYSAWAppMain.getCurrentUser().isWithinPasswordExpiringGracePeriod()) {
                        msg = "Your password will expire on " + UserAccManager.formatDateToString(SYSAWAppMain.getCurrentUser().getPasswordExpiredDate()) + ". \n";
                        msg += "Please change your password before it expire.";
                        showInfoWindow(instance, msg);
                        ChangePasswordWindow.getInstance().showWindow();
                    }

                    //Init Menu Bar
                    SYSAWAppMain.getGuiMgr().initMenuItems(SYSAWAppMain.getCurrentUser().getFuncInfoList(), SYSAWAppMain.getCurrentUser().isAdmin());
                    dispose();
                }
            }
        });
    }

    private void loadDefaultWindows() {
        //SystemHealthMornitor.getInstance().showWindow();
        //LinkIdEquipIdMismatchWindow.getInstance().showWindow();
    }
}
