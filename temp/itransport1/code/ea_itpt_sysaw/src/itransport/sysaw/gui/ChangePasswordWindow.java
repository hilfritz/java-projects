package itransport.sysaw.gui;

import itransport.sysaw.app.SYSAWAppMain;
import itransport.sysaw.useracct.UserAccManager;
import itransport.sysaw.utils.SYSAWPpty;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - ChangePasswordWindow</p>
 * <p>Description: GUI for user to change his/her own password</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100902  HG     Initial creation
 */
public class ChangePasswordWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(ChangePasswordWindow.class);
    private static ChangePasswordWindow instance;
    private final short locationX = 450;
    private final short locationY = 290;
    private String msg;
    private JLabel jLabelCurrentPassword;
    private JLabel jLabelNewPassword;
    private JLabel jLabelNewPasswordReEnter;
    private JPasswordField passwordFieldCurrentPwd;
    private JPasswordField passwordFieldNewPwd;
    private JPasswordField passwordFieldnewPwdReEnter;
    private JButton jButtonChangePwdSubmit;

    private ChangePasswordWindow() {
        init();
    }

    @Override
    public void showWindow() {
        ChangePasswordWindow.getInstance().setVisible(true);
    }

    public static ChangePasswordWindow getInstance() {
        if (instance == null) {
            instance = new ChangePasswordWindow();
        } else if (instance.isClosed) {
            instance = new ChangePasswordWindow();
        }
        return instance;
    }

    private void init() {

        setTitle("Change Password");
        setClosable(true);
        jLabelCurrentPassword = new JLabel();
        jLabelCurrentPassword.setText("Current Password");
        passwordFieldCurrentPwd = new JPasswordField();

        jLabelNewPassword = new JLabel();
        jLabelNewPassword.setText("New Password");
        passwordFieldNewPwd = new JPasswordField();

        jLabelNewPasswordReEnter = new JLabel();
        jLabelNewPasswordReEnter.setText("Re-enter Password");
        passwordFieldnewPwdReEnter = new JPasswordField();

        jButtonChangePwdSubmit = new JButton();
        jButtonChangePwdSubmit.setText("Change");


        javax.swing.GroupLayout layOut = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layOut);
        layOut.setHorizontalGroup(
                layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layOut.createSequentialGroup().addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layOut.createSequentialGroup().addGap(51, 51, 51).addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layOut.createSequentialGroup().addComponent(jLabelCurrentPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(61, 61, 61).addComponent(passwordFieldCurrentPwd, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)).addGroup(layOut.createSequentialGroup().addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jLabelNewPasswordReEnter, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabelNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(61, 61, 61).addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(passwordFieldNewPwd).addComponent(passwordFieldnewPwdReEnter, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE))))).addGroup(layOut.createSequentialGroup().addGap(187, 187, 187).addComponent(jButtonChangePwdSubmit))).addContainerGap(100, Short.MAX_VALUE)));
        layOut.setVerticalGroup(
                layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layOut.createSequentialGroup().addGap(28, 28, 28).addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelCurrentPassword).addComponent(passwordFieldCurrentPwd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(28, 28, 28).addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelNewPassword).addComponent(passwordFieldNewPwd, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(27, 27, 27).addGroup(layOut.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelNewPasswordReEnter).addComponent(passwordFieldnewPwdReEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18).addComponent(jButtonChangePwdSubmit).addContainerGap(45, Short.MAX_VALUE)));

        jButtonChangePwdSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                msg = SYSAWPpty.emptyStr;
                if (inputIsEmpty(passwordFieldCurrentPwd)) {
                    msg = "Please enter your current passowrd!";
                } else if (inputIsEmpty(passwordFieldNewPwd)) {
                    msg = "Please enter your new password!";
                } else if (inputIsEmpty(passwordFieldnewPwdReEnter)) {
                    msg = "Please re-enter your new passowrd!";
                } else if (!SYSAWAppMain.compareCharArray(passwordFieldNewPwd.getPassword(),
                        passwordFieldnewPwdReEnter.getPassword())) {
                    msg = "The two new passwords do not match.\n";
                } else if (!SYSAWAppMain.isPasswordCorrect(SYSAWAppMain.getCurrentUser().getUserName(), passwordFieldCurrentPwd.getPassword())) {
                    msg = "Please enter your current password correctly.\n";
                } else {
                    if (changePersonalPassword(passwordFieldNewPwd.getPassword())) {
                        showInfoWindow(instance, "Your password has been changed!");
                        passwordFieldCurrentPwd.setText(null);
                        passwordFieldNewPwd.setText(null);
                        passwordFieldnewPwdReEnter.setText(null);
                        instance.dispose();
                        return;
                    } else {
                        msg = "Fatal error encountered! \n\nPlease contact your IT support.\n";
                    }
                }
                showErrWindow(instance, msg);
            }
        });
        setLocation(locationX, locationY);
        pack();
    }

    public boolean changePersonalPassword(char[] newPwd) {
        String pwdStr = new String(newPwd);
        try {
            pwdStr = SYSAWAppMain.getEncoder().encode(pwdStr);
        } catch (Exception e) {
            LOG.error("Exception when trying to encrypt password in "
                    + "changePersonalPassword(): " + e.getMessage(), e);
        }
        return UserAccManager.changePassword(SYSAWAppMain.getCurrentUser().getUserName(), pwdStr);
    }
}
