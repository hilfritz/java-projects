package itransport.sysaw.gui;

import itransport.sysaw.app.SYSAWAppMain;
import itransport.sysaw.useracct.UserAccManager;
import itransport.sysaw.useracct.UserGroupInfoEntity;
import itransport.sysaw.utils.SYSAWPpty;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.SwingConstants;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeSelectionModel;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - User Account Management Window</p>
 * <p>Description: GUI for user to manage SYSAW user account</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      20100706  HG     Initial creation
 */
public class AcctMgtWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(AcctMgtWindow.class);
    private final String addGroupPanelName = "Add Group";
    private final String updateGroupPanelName = "Update Group Access";
    private final String addUserPanelName = "Add User";
    private final String updateUserPanelName = "Update User Profile";
    private final String unlockUserPanelName = "Unlock User Account";
    private final String resetPasswordPanelName = "Reset Password";
    private List<JCheckBox> newGpFuncBoxList = new ArrayList<JCheckBox>();
    private List<JCheckBox> updateGpFuncBoxList = new ArrayList<JCheckBox>();
    //GUI components
    private JPanel jPanelUserAccManagerAddGroup;
    private JPanel jPanelUserAccManagerAddUser;
    private JPanel jPanelUserAccManagerChangePasswordPolicy;
    private JPanel jPanelUserAccManagerUpdateUserProfile;
    private JPanel jPanelUserAccManagerUpdateGroupAccess;
    private JPanel jPanelUserAccManagerChangePassword;
    private JPanel jPanelUserAccManagerLayoutCard;
    private JScrollPane jScrollPaneUserAccManager;
    private JTree jTreeUserAccManager;
    private ComboBoxModel cbModelDefault;
    private JButton jButtonAddGroupSubmit;
    private JButton jButtonAddGroupClear;
    private JButton ButtonAddUserSubmit;
    private JButton ButtonResetPasswordSubmit;
    private JButton ButtonUpdateGpAccessDeleteGpSubmit;
    private JButton ButtonUpdateGpAccessLoadSetting;
    private JButton ButtonUpdateGpAccessSubmit;
    private JCheckBox CheckBoxNewGpFunc01;
    private JCheckBox CheckBoxNewGpFunc02;
    private JCheckBox CheckBoxNewGpFunc03;
    private JCheckBox CheckBoxNewGpFunc04;
    private JCheckBox CheckBoxNewGpFunc05;
    private JCheckBox CheckBoxNewGpFunc06;
    private JCheckBox CheckBoxNewGpFunc07;
    private JCheckBox CheckBoxNewGpFunc08;
    private JCheckBox CheckBoxNewGpFunc09;
    private JCheckBox CheckBoxNewGpFunc10;
    private JCheckBox CheckBoxNewGpFunc11;
    private JCheckBox CheckBoxUpdateGpFunc01;
    private JCheckBox CheckBoxUpdateGpFunc02;
    private JCheckBox CheckBoxUpdateGpFunc03;
    private JCheckBox CheckBoxUpdateGpFunc04;
    private JCheckBox CheckBoxUpdateGpFunc05;
    private JCheckBox CheckBoxUpdateGpFunc06;
    private JCheckBox CheckBoxUpdateGpFunc07;
    private JCheckBox CheckBoxUpdateGpFunc08;
    private JCheckBox CheckBoxUpdateGpFunc09;
    private JCheckBox CheckBoxUpdateGpFunc10;
    private JCheckBox CheckBoxUpdateGpFunc11;
    private JComboBox ComboBoxAddUserGroupList;
    private JComboBox ComboBoxUpdateAccessGroupList;
    private JComboBox ComboBoxUpdateUserGroupList;
    private JPasswordField PasswordFielAddUserNewPassword;
    private JPasswordField PasswordFieldAddUserReEnterPwd;
    private JPasswordField PasswordFieldResetPasswordComfirmPwd;
    private JPasswordField PasswordFieldResetPasswordNewPwd;
    private JTextField TextFieldAddGroupGpDescription;
    private JTextField TextFieldAddGroupNewGpName;
    private JTextField TextFieldAddUserFullName;
    private JComboBox ComboBoxUpdateUserUserName;
    private JTextField TextFieldAddUserUserName;
    private JTextField TextFieldResetPasswordUserID;
    private JTextField TextFieldUpdateGroupDescription;
    private JTextField UpdatePwdPolicyExpiryPeriod;
    private JTextField UpdatePwdPolicyGracePeriod;
    private JTextField UpdatePwdPolicyMaxReTry;
    private JButton jButtonUpdatePolicy;
    private JLabel jLabel101;
    private JLabel jLabel102;
    private JLabel jLabel103;
    private JLabel jLabel106;
    private JLabel jLabel107;
    private JLabel jLabel108;
    private JLabel jLabel109;
    private JLabel jLabel17;
    private JLabel jLabel180;
    private JLabel jLabel181;
    private JLabel jLabel2;
    private JLabel jLabel5;
    private JLabel jLabel59;
    private JLabel jLabel6;
    private JLabel jLabel60;
    private JLabel jLabel68;
    private JLabel jLabel76;
    private JLabel jLabel77;
    private JLabel jLabel78;
    private JLabel jLabel81;
    private JLabel jLabel82;
    private JLabel jLabel83;
    private JLabel jLabel84;
    private JLabel jLabel85;
    private JLabel jLabel86;
    private JButton updateUserAccSubmit;
    private JTextField updateUserAcctFullName;
    //private JTextField updateUserAcctUserID;
    private static AcctMgtWindow instance;
    private JButton unlockUserButton;
    private JComboBox unlockUserListComboBox;
    private JLabel unlockUserIdLabel;
    private JLabel unlockUserDescLabel;
    private JPanel jPanelUserAccManagerUnlockUserProfile;

    private AcctMgtWindow() {
        init();
    }

    @Override
    public void showWindow() {
        AcctMgtWindow.getInstance().setVisible(true);
    }

    public static AcctMgtWindow getInstance() {
        if (instance == null) {
            LOG.warn("Acc Mgt is null");
            instance = new AcctMgtWindow();
        } else if (instance.isClosed) {
            LOG.warn("Acc Mgt is closed");
            instance = new AcctMgtWindow();
        }
        return instance;
    }

    private void init() {
        initFrame();
        initLayoutCard();
        initJTree();
        initUserGrouAddGroupPanel();
        initUserGroupUpdateAccessPanel();
        initUserAcctAddUserPanel();
        initUserAcctUpdateUserProfilePanel();
        initUserAcctUnlockUserProfilePanel();
        initUserPasswordPolicyPanel();
        initPasswordResetPanel();
        initFuncCheckBox();
        postFrameInit();
    }

    private void initFrame() {
        setTitle("User Account Management");
        setClosable(true);
        setBounds(150, 90, 630, 420);
    }

    private void initLayoutCard() {
        jPanelUserAccManagerLayoutCard = new JPanel();
        GroupLayout jPanelUserAccManagerLayoutCardLayout = new GroupLayout(jPanelUserAccManagerLayoutCard);
        jPanelUserAccManagerLayoutCard.setLayout(jPanelUserAccManagerLayoutCardLayout);
        jPanelUserAccManagerLayoutCardLayout.setHorizontalGroup(
                jPanelUserAccManagerLayoutCardLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 400, Short.MAX_VALUE));
        jPanelUserAccManagerLayoutCardLayout.setVerticalGroup(
                jPanelUserAccManagerLayoutCardLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 361, Short.MAX_VALUE));
        jPanelUserAccManagerLayoutCard.setLayout(new CardLayout());
    }

    private void initJTree() {
        jTreeUserAccManager = new JTree();

        DefaultMutableTreeNode rootTreeNode = new DefaultMutableTreeNode("root");

        DefaultMutableTreeNode userGroupTreeNode = new DefaultMutableTreeNode("User Group");
        userGroupTreeNode.add(new DefaultMutableTreeNode(addGroupPanelName));
        userGroupTreeNode.add(new DefaultMutableTreeNode(updateGroupPanelName));

        DefaultMutableTreeNode userAccountTreeNode = new DefaultMutableTreeNode("User Account");
        userAccountTreeNode.add(new DefaultMutableTreeNode(addUserPanelName));
        userAccountTreeNode.add(new DefaultMutableTreeNode(updateUserPanelName));
        userAccountTreeNode.add(new DefaultMutableTreeNode(unlockUserPanelName));

        DefaultMutableTreeNode pwdManagementTreeNode = new DefaultMutableTreeNode("Password Management");
        pwdManagementTreeNode.add(new DefaultMutableTreeNode(resetPasswordPanelName));

        rootTreeNode.add(userGroupTreeNode);
        rootTreeNode.add(userAccountTreeNode);
        rootTreeNode.add(pwdManagementTreeNode);

        /*
        DefaultMutableTreeNode rootTreeNode = new DefaultMutableTreeNode("root");
        DefaultMutableTreeNode treeNode2 = new DefaultMutableTreeNode("User Group");
        DefaultMutableTreeNode treeNode3 = new DefaultMutableTreeNode(addGroupPanelName);
        treeNode2.add(treeNode3);
        treeNode3 = new DefaultMutableTreeNode("Update Group Access");
        treeNode2.add(treeNode3);
        rootTreeNode.add(treeNode2);
        treeNode2 = new DefaultMutableTreeNode("User Account");
        treeNode3 = new DefaultMutableTreeNode(addUserPanelName);
        treeNode2.add(treeNode3);
        treeNode3 = new DefaultMutableTreeNode(updateGroupPanelName);
        treeNode2.add(treeNode3);
        rootTreeNode.add(treeNode2);
        treeNode2.add(treeNode3);
        rootTreeNode.add(treeNode2);
        treeNode2 = new DefaultMutableTreeNode("Password Management");
        treeNode3 = new DefaultMutableTreeNode(resetPasswordPanelName);
        treeNode2.add(treeNode3);
        rootTreeNode.add(treeNode2);
         */

        jTreeUserAccManager.setModel(new DefaultTreeModel(rootTreeNode));
        jTreeUserAccManager.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
        jTreeUserAccManager.setRootVisible(false);

        //Expand the listing
        for (int i = 0; i < jTreeUserAccManager.getRowCount(); i++) {
            jTreeUserAccManager.expandRow(i);
        }

        jTreeUserAccManager.setSelectionRow(1);

        jTreeUserAccManager.addTreeSelectionListener(new TreeSelectionListener() {

            public void valueChanged(TreeSelectionEvent evt) {
                jTreeUserAccManagerValueChanged(evt);
            }
        });
        jScrollPaneUserAccManager = new JScrollPane();
        jScrollPaneUserAccManager.setViewportView(jTreeUserAccManager);
    }

    private void initUserGrouAddGroupPanel() {
        jPanelUserAccManagerAddGroup = new JPanel();
        jPanelUserAccManagerAddGroup.setVisible(true);
        jLabel101 = new JLabel();
        jLabel101.setText("To create a user group, enter the group name here");
        TextFieldAddGroupNewGpName = new JTextField();
        jButtonAddGroupSubmit = new JButton();
        jButtonAddGroupClear = new JButton();
        jLabel103 = new JLabel();
        jLabel103.setText("User Group");
        CheckBoxNewGpFunc01 = new JCheckBox();
        CheckBoxNewGpFunc02 = new JCheckBox();
        CheckBoxNewGpFunc10 = new JCheckBox();
        CheckBoxNewGpFunc07 = new JCheckBox();
        CheckBoxNewGpFunc05 = new JCheckBox();
        CheckBoxNewGpFunc04 = new JCheckBox();
        CheckBoxNewGpFunc03 = new JCheckBox();
        CheckBoxNewGpFunc06 = new JCheckBox();
        CheckBoxNewGpFunc08 = new JCheckBox();
        CheckBoxNewGpFunc11 = new JCheckBox();
        CheckBoxNewGpFunc09 = new JCheckBox();
        CheckBoxNewGpFunc01.setText("Manage Properties File");
        CheckBoxNewGpFunc02.setText("Configure TIM-Dissem Data Type");
        CheckBoxNewGpFunc05.setText("Restore DB");
        CheckBoxNewGpFunc04.setText("Restore Deleted IR");
        CheckBoxNewGpFunc03.setText("Manage Dissem Service");
        CheckBoxNewGpFunc06.setText("Upgrade Application");
        CheckBoxNewGpFunc07.setText("Check equipment/linkid msimatch");
        CheckBoxNewGpFunc08.setText("Manage Dissem Alarm/IR");
        CheckBoxNewGpFunc09.setText("Ack Failure Alert for GLIDE-UMH Log File Transfer");
        CheckBoxNewGpFunc10.setText("View System Health Status");
        CheckBoxNewGpFunc11.setText("Manage System Settings");

        jLabel59 = new JLabel();
        jLabel59.setText("Description");
        TextFieldAddGroupGpDescription = new JTextField();
        jButtonAddGroupSubmit.setText("Save");
        jButtonAddGroupSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonAddGroupSubmitActionPerformed(evt);
            }
        });

        jButtonAddGroupClear.setText("Clear");
        jButtonAddGroupClear.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                clearAllAddGroupCheckBoxSelectionForFuncSelection();
            }
        });

        GroupLayout UserAccManagerAddGroupJPanelLayout = new GroupLayout(jPanelUserAccManagerAddGroup);
        jPanelUserAccManagerAddGroup.setLayout(UserAccManagerAddGroupJPanelLayout);
        UserAccManagerAddGroupJPanelLayout.setHorizontalGroup(
                UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel101, GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addComponent(jLabel103, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE).addGap(85, 85, 85).addComponent(TextFieldAddGroupNewGpName, GroupLayout.PREFERRED_SIZE, 119, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE))).addGap(32, 32, 32)).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(CheckBoxNewGpFunc02, GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE).addComponent(CheckBoxNewGpFunc01, GroupLayout.DEFAULT_SIZE, 189, Short.MAX_VALUE)).addGap(18, 18, 18)).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addComponent(CheckBoxNewGpFunc03).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addComponent(CheckBoxNewGpFunc10).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addComponent(CheckBoxNewGpFunc07, GroupLayout.PREFERRED_SIZE, 191, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED))).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(CheckBoxNewGpFunc04).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(CheckBoxNewGpFunc11, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(CheckBoxNewGpFunc08, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(CheckBoxNewGpFunc06, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(CheckBoxNewGpFunc05, GroupLayout.Alignment.TRAILING, GroupLayout.PREFERRED_SIZE, 173, GroupLayout.PREFERRED_SIZE)))).addComponent(CheckBoxNewGpFunc09, GroupLayout.PREFERRED_SIZE, 365, GroupLayout.PREFERRED_SIZE)).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addGap(133, 133, 133).addComponent(jButtonAddGroupSubmit).addGap(26, 26, 26).addComponent(jButtonAddGroupClear).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 182, GroupLayout.PREFERRED_SIZE)).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addContainerGap().addComponent(jLabel59, GroupLayout.PREFERRED_SIZE, 74, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(TextFieldAddGroupGpDescription, GroupLayout.PREFERRED_SIZE, 232, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 54, GroupLayout.PREFERRED_SIZE))).addContainerGap()));
        UserAccManagerAddGroupJPanelLayout.setVerticalGroup(
                UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddGroupJPanelLayout.createSequentialGroup().addContainerGap().addComponent(jLabel101).addGap(18, 18, 18).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel103).addComponent(TextFieldAddGroupNewGpName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(CheckBoxNewGpFunc05).addComponent(CheckBoxNewGpFunc01)).addGap(17, 17, 17).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(CheckBoxNewGpFunc04).addComponent(CheckBoxNewGpFunc02)).addGap(17, 17, 17).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(CheckBoxNewGpFunc06).addComponent(CheckBoxNewGpFunc03)).addGap(17, 17, 17).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(CheckBoxNewGpFunc08).addComponent(CheckBoxNewGpFunc07)).addGap(17, 17, 17).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(CheckBoxNewGpFunc11).addComponent(CheckBoxNewGpFunc10)).addGap(18, 18, 18).addComponent(CheckBoxNewGpFunc09).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel59).addComponent(TextFieldAddGroupGpDescription, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(UserAccManagerAddGroupJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jButtonAddGroupSubmit).addComponent(jButtonAddGroupClear)).addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanelUserAccManagerAddGroup.setBounds(0, 0, 380, 370);
    }

    private void initUserGroupUpdateAccessPanel() {
        jPanelUserAccManagerUpdateGroupAccess = new JPanel();
        jLabel180 = new JLabel();
        jLabel180.setText("To update a user group's access rights, select the group from the list below:");
        ButtonUpdateGpAccessSubmit = new JButton();
        CheckBoxUpdateGpFunc07 = new JCheckBox();
        jLabel181 = new JLabel();
        CheckBoxUpdateGpFunc01 = new JCheckBox();
        CheckBoxUpdateGpFunc02 = new JCheckBox();
        CheckBoxUpdateGpFunc10 = new JCheckBox();
        CheckBoxUpdateGpFunc05 = new JCheckBox();
        CheckBoxUpdateGpFunc04 = new JCheckBox();
        CheckBoxUpdateGpFunc03 = new JCheckBox();
        CheckBoxUpdateGpFunc06 = new JCheckBox();
        CheckBoxUpdateGpFunc08 = new JCheckBox();
        CheckBoxUpdateGpFunc11 = new JCheckBox();
        CheckBoxUpdateGpFunc09 = new JCheckBox();
        ComboBoxUpdateAccessGroupList = new JComboBox();

        ButtonUpdateGpAccessLoadSetting = new JButton();
        ButtonUpdateGpAccessDeleteGpSubmit = new JButton();
        TextFieldUpdateGroupDescription = new JTextField();
        jLabel60 = new JLabel();
        jLabel60.setText("Description");
        ButtonUpdateGpAccessSubmit.setText("Update");
        ButtonUpdateGpAccessSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonUpdateGpAccessSubmitActionPerformed(evt);
            }
        });
        jLabel181.setText("User Group");
        CheckBoxUpdateGpFunc01.setText("Manage Properties File");
        CheckBoxUpdateGpFunc02.setText("Configure TIM-Dissem Data Type");
        CheckBoxUpdateGpFunc03.setText("Manage Dissem Service");
        CheckBoxUpdateGpFunc04.setText("Restore Deleted IR");
        CheckBoxUpdateGpFunc05.setText("Restore DB");
        CheckBoxUpdateGpFunc06.setText("Upgrade Application");
        CheckBoxUpdateGpFunc07.setText("Check equipment/linkid mismatch");
        CheckBoxUpdateGpFunc08.setText("Manage Dissem Alarm/IR");
        CheckBoxUpdateGpFunc09.setText("Ack Failure Alert for GLIDE-UMH Log File Transfer");
        CheckBoxUpdateGpFunc10.setText("View System Health Status");
        CheckBoxUpdateGpFunc11.setText("Manage System Settings");

        ComboBoxUpdateAccessGroupList.setModel(new DefaultComboBoxModel(new String[]{" "}));
        ComboBoxUpdateAccessGroupList.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                ButtonUpdateGpAccessLoadSettingActionPerformed(e);
            }
        });

        ButtonUpdateGpAccessLoadSetting.setText("Load Current Setting");
        ButtonUpdateGpAccessLoadSetting.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonUpdateGpAccessLoadSettingActionPerformed(evt);
            }
        });

        ButtonUpdateGpAccessDeleteGpSubmit.setText("Delete");
        ButtonUpdateGpAccessDeleteGpSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonUpdateGpAccessDeleteGpSubmitActionPerformed(evt);
            }
        });

        GroupLayout PanelUserAccManagerUpdateGroupAccessLayout = new GroupLayout(jPanelUserAccManagerUpdateGroupAccess);
        jPanelUserAccManagerUpdateGroupAccess.setLayout(PanelUserAccManagerUpdateGroupAccessLayout);
        PanelUserAccManagerUpdateGroupAccessLayout.setHorizontalGroup(
                PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGap(119, 119, 119).addComponent(ButtonUpdateGpAccessSubmit).addGap(26, 26, 26).addComponent(ButtonUpdateGpAccessDeleteGpSubmit).addContainerGap(168, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(jLabel180, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 378, Short.MAX_VALUE).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addComponent(jLabel181, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(ComboBoxUpdateAccessGroupList, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(ButtonUpdateGpAccessLoadSetting))).addGap(65, 65, 65)).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(GroupLayout.Alignment.LEADING, PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(CheckBoxUpdateGpFunc03).addGroup(GroupLayout.Alignment.TRAILING, PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(CheckBoxUpdateGpFunc02, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(CheckBoxUpdateGpFunc01, GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)).addGap(130, 130, 130))).addComponent(CheckBoxUpdateGpFunc10, GroupLayout.Alignment.LEADING)).addComponent(CheckBoxUpdateGpFunc07)).addGap(62, 62, 62)).addGroup(GroupLayout.Alignment.TRAILING, PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGap(245, 245, 245).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(CheckBoxUpdateGpFunc11, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(CheckBoxUpdateGpFunc08)).addComponent(CheckBoxUpdateGpFunc04).addComponent(CheckBoxUpdateGpFunc05, GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE).addComponent(CheckBoxUpdateGpFunc06, 0, 0, Short.MAX_VALUE)))).addContainerGap()).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addGroup(GroupLayout.Alignment.LEADING, PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addContainerGap().addComponent(jLabel60, GroupLayout.PREFERRED_SIZE, 69, GroupLayout.PREFERRED_SIZE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(TextFieldUpdateGroupDescription)).addComponent(CheckBoxUpdateGpFunc09, GroupLayout.Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 365, GroupLayout.PREFERRED_SIZE)).addContainerGap()));

        PanelUserAccManagerUpdateGroupAccessLayout.linkSize(SwingConstants.HORIZONTAL, new java.awt.Component[]{CheckBoxUpdateGpFunc04, CheckBoxUpdateGpFunc05, CheckBoxUpdateGpFunc06, CheckBoxUpdateGpFunc08, CheckBoxUpdateGpFunc11});

        PanelUserAccManagerUpdateGroupAccessLayout.linkSize(SwingConstants.HORIZONTAL, new java.awt.Component[]{CheckBoxUpdateGpFunc01, CheckBoxUpdateGpFunc02, CheckBoxUpdateGpFunc03, CheckBoxUpdateGpFunc07, CheckBoxUpdateGpFunc10});

        PanelUserAccManagerUpdateGroupAccessLayout.setVerticalGroup(
                PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addContainerGap().addComponent(jLabel180).addGap(18, 18, 18).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel181).addComponent(ComboBoxUpdateAccessGroupList, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(ButtonUpdateGpAccessLoadSetting)).addGap(6, 6, 6).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addComponent(CheckBoxUpdateGpFunc01).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc02).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc03).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc07).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc10)).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createSequentialGroup().addComponent(CheckBoxUpdateGpFunc05).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc04).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc06).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc08).addGap(17, 17, 17).addComponent(CheckBoxUpdateGpFunc11))).addGap(18, 18, 18).addComponent(CheckBoxUpdateGpFunc09).addGap(4, 4, 4).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(TextFieldUpdateGroupDescription, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel60)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(PanelUserAccManagerUpdateGroupAccessLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(ButtonUpdateGpAccessSubmit).addComponent(ButtonUpdateGpAccessDeleteGpSubmit)).addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        PanelUserAccManagerUpdateGroupAccessLayout.linkSize(SwingConstants.VERTICAL, new java.awt.Component[]{CheckBoxUpdateGpFunc04, CheckBoxUpdateGpFunc05, CheckBoxUpdateGpFunc06, CheckBoxUpdateGpFunc08, CheckBoxUpdateGpFunc11});

        PanelUserAccManagerUpdateGroupAccessLayout.linkSize(SwingConstants.VERTICAL, new java.awt.Component[]{CheckBoxUpdateGpFunc01, CheckBoxUpdateGpFunc02, CheckBoxUpdateGpFunc03, CheckBoxUpdateGpFunc07, CheckBoxUpdateGpFunc10});

        jPanelUserAccManagerUpdateGroupAccess.setBounds(0, 0, 380, 360);
    }

    private void initUserAcctUnlockUserProfilePanel() {
        jPanelUserAccManagerUnlockUserProfile = new JPanel();

        unlockUserDescLabel = new JLabel("You may unlock an User Account");
        unlockUserIdLabel = new JLabel("User Name:");
        unlockUserListComboBox = new JComboBox();
        unlockUserButton = new JButton("Unlock");
        unlockUserButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                doUnlockUserAccount();
            }
        });

        GroupLayout layout = new GroupLayout(jPanelUserAccManagerUnlockUserProfile);
        jPanelUserAccManagerUnlockUserProfile.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(unlockUserDescLabel).addGroup(layout.createSequentialGroup().addComponent(unlockUserIdLabel).addGap(18, 18, 18).addComponent(unlockUserListComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)).addComponent(unlockUserButton)).addContainerGap(165, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(unlockUserDescLabel).addGap(18, 18, 18).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(unlockUserIdLabel).addComponent(unlockUserListComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18).addComponent(unlockUserButton).addContainerGap(174, Short.MAX_VALUE)));
    }

    private void initUserAcctAddUserPanel() {
        jPanelUserAccManagerAddUser = new JPanel();
        jLabel77 = new JLabel();
        jLabel78 = new JLabel();
        ComboBoxAddUserGroupList = new JComboBox();
        jLabel83 = new JLabel();
        TextFieldAddUserUserName = new JTextField();
        jLabel84 = new JLabel();
        TextFieldAddUserFullName = new JTextField();
        jLabel85 = new JLabel();
        PasswordFielAddUserNewPassword = new JPasswordField();
        jLabel102 = new JLabel();
        PasswordFieldAddUserReEnterPwd = new JPasswordField();
        ButtonAddUserSubmit = new JButton();
        jLabel77.setText("You may create a new user  here (All fields are compulsory.)");
        jLabel77.setForeground(Color.red);
        jLabel78.setText("User Group");
        jLabel83.setText("User ID");
        jLabel84.setText("Full Name");
        jLabel85.setText("Password");
        jLabel102.setText("Re-enter Password");
        ButtonAddUserSubmit.setText("Create User");
        ButtonAddUserSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonAddUserSubmitActionPerformed(evt);
            }
        });
        GroupLayout UserAccManagerAddUserJPanelLayout = new GroupLayout(jPanelUserAccManagerAddUser);
        jPanelUserAccManagerAddUser.setLayout(UserAccManagerAddUserJPanelLayout);
        UserAccManagerAddUserJPanelLayout.setHorizontalGroup(
                UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddUserJPanelLayout.createSequentialGroup().addGap(129, 129, 129).addComponent(ButtonAddUserSubmit).addContainerGap(147, Short.MAX_VALUE)).addGroup(UserAccManagerAddUserJPanelLayout.createSequentialGroup().addGap(29, 29, 29).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddUserJPanelLayout.createSequentialGroup().addComponent(jLabel77, GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE).addContainerGap()).addGroup(UserAccManagerAddUserJPanelLayout.createSequentialGroup().addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(jLabel85, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel84, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel83, GroupLayout.Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel78, GroupLayout.Alignment.LEADING, GroupLayout.PREFERRED_SIZE, 87, GroupLayout.PREFERRED_SIZE)).addComponent(jLabel102, GroupLayout.PREFERRED_SIZE, 127, GroupLayout.PREFERRED_SIZE)).addGap(36, 36, 36).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(PasswordFieldAddUserReEnterPwd, GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE).addComponent(PasswordFielAddUserNewPassword, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE).addComponent(TextFieldAddUserFullName, GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE).addComponent(TextFieldAddUserUserName, GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE).addComponent(ComboBoxAddUserGroupList, 0, 109, Short.MAX_VALUE)).addGap(66, 66, 66)))));
        UserAccManagerAddUserJPanelLayout.setVerticalGroup(
                UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerAddUserJPanelLayout.createSequentialGroup().addContainerGap().addComponent(jLabel77).addGap(26, 26, 26).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel78).addComponent(ComboBoxAddUserGroupList, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel83).addComponent(TextFieldAddUserUserName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(27, 27, 27).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel84).addComponent(TextFieldAddUserFullName, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(28, 28, 28).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel85).addComponent(PasswordFielAddUserNewPassword, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(31, 31, 31).addGroup(UserAccManagerAddUserJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel102).addComponent(PasswordFieldAddUserReEnterPwd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(34, 34, 34).addComponent(ButtonAddUserSubmit).addContainerGap(38, Short.MAX_VALUE)));
        jPanelUserAccManagerAddUser.setBounds(0, 0, -1, -1);

    }

    private void initUserAcctUpdateUserProfilePanel() {
        jPanelUserAccManagerUpdateUserProfile = new JPanel();
        jLabel2 = new JLabel();
        jLabel5 = new JLabel();
        ComboBoxUpdateUserGroupList = new JComboBox();
        jLabel6 = new JLabel();
        ComboBoxUpdateUserUserName = new JComboBox();
        jLabel68 = new JLabel();
        updateUserAcctFullName = new JTextField();
        updateUserAccSubmit = new JButton();
        jLabel17 = new JLabel();
        jLabel2.setText("You may update a user's profile here");
        jLabel5.setText("User Group");
        ComboBoxUpdateUserGroupList.setModel(new DefaultComboBoxModel(new String[]{"itptdev"}));
        jLabel6.setText("User ID");
        jLabel68.setText("Full Name");
        updateUserAccSubmit.setText("Update");
        updateUserAccSubmit.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent evt) {
                doUpdateUserProfile();
            }
        });

        ComboBoxUpdateUserUserName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedUserName = (String) ((JComboBox)e.getSource()).getSelectedItem();
                ComboBoxUpdateUserGroupList.setSelectedItem(UserAccManager.getUserGroupName(selectedUserName));
                updateUserAcctFullName.setText(UserAccManager.getUserFullName(selectedUserName));
            }
        });

        jLabel17.setText("Leave the field blank if you do not want to change it.");
        jLabel17.setForeground(Color.red);
        javax.swing.GroupLayout jPanelUserAccManagerUpdateUserProfileLayout = new javax.swing.GroupLayout(jPanelUserAccManagerUpdateUserProfile);
        jPanelUserAccManagerUpdateUserProfile.setLayout(jPanelUserAccManagerUpdateUserProfileLayout);
        jPanelUserAccManagerUpdateUserProfileLayout.setHorizontalGroup(
                jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGap(29, 29, 29).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING).addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(40, 40, 40).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(ComboBoxUpdateUserUserName, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE).addComponent(ComboBoxUpdateUserGroupList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))).addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addComponent(jLabel68).addGap(85, 85, 85).addComponent(updateUserAcctFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))).addGap(76, 76, 76)).addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE))).addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGap(29, 29, 29).addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 341, Short.MAX_VALUE)).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addGap(142, 142, 142).addComponent(updateUserAccSubmit))).addContainerGap()));

        jPanelUserAccManagerUpdateUserProfileLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[]{updateUserAcctFullName, ComboBoxUpdateUserUserName});

        jPanelUserAccManagerUpdateUserProfileLayout.setVerticalGroup(
                jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createSequentialGroup().addContainerGap().addComponent(jLabel2).addGap(18, 18, 18).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(ComboBoxUpdateUserUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jLabel6)).addGap(26, 26, 26).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel5).addComponent(ComboBoxUpdateUserGroupList, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18, 18, 18).addGroup(jPanelUserAccManagerUpdateUserProfileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel68).addComponent(updateUserAcctFullName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(36, 36, 36).addComponent(jLabel17).addGap(35, 35, 35).addComponent(updateUserAccSubmit).addContainerGap(105, Short.MAX_VALUE)));

        jPanelUserAccManagerUpdateUserProfileLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[]{updateUserAcctFullName, ComboBoxUpdateUserUserName});

        jPanelUserAccManagerUpdateUserProfile.setBounds(0, 0, 380, 360);
    }

    private void initUserPasswordPolicyPanel() {
        jPanelUserAccManagerChangePasswordPolicy = new JPanel();
        jLabel76 = new JLabel();
        jLabel81 = new JLabel();
        UpdatePwdPolicyGracePeriod = new JTextField();
        jLabel82 = new JLabel();
        jLabel106 = new JLabel();
        jButtonUpdatePolicy = new JButton();
        UpdatePwdPolicyExpiryPeriod = new JTextField();
        UpdatePwdPolicyMaxReTry = new JTextField();
        jLabel76.setText("You may update password policy for all users here");
        jLabel81.setText("Grace Period (Days)");
        jLabel82.setText("Expiry Period(Days)");
        jLabel106.setText("Max Re-Try Allowed");
        jButtonUpdatePolicy.setText("Update");
        GroupLayout UserAccManagerChangePasswordPolicyJPanelLayout = new GroupLayout(jPanelUserAccManagerChangePasswordPolicy);
        jPanelUserAccManagerChangePasswordPolicy.setLayout(UserAccManagerChangePasswordPolicyJPanelLayout);
        UserAccManagerChangePasswordPolicyJPanelLayout.setHorizontalGroup(
                UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createSequentialGroup().addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createSequentialGroup().addGap(130, 130, 130).addComponent(jButtonUpdatePolicy)).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createSequentialGroup().addGap(40, 40, 40).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel76, GroupLayout.PREFERRED_SIZE, 327, GroupLayout.PREFERRED_SIZE).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createSequentialGroup().addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jLabel82, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel81, GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE).addComponent(jLabel106, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addGap(23, 23, 23).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(UpdatePwdPolicyMaxReTry).addComponent(UpdatePwdPolicyExpiryPeriod).addComponent(UpdatePwdPolicyGracePeriod, GroupLayout.Alignment.TRAILING, GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)))))).addContainerGap(23, Short.MAX_VALUE)));
        UserAccManagerChangePasswordPolicyJPanelLayout.setVerticalGroup(
                UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createSequentialGroup().addContainerGap().addComponent(jLabel76, GroupLayout.PREFERRED_SIZE, 14, GroupLayout.PREFERRED_SIZE).addGap(33, 33, 33).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(UpdatePwdPolicyGracePeriod, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE).addComponent(jLabel81)).addGap(28, 28, 28).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel82).addComponent(UpdatePwdPolicyExpiryPeriod, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(31, 31, 31).addGroup(UserAccManagerChangePasswordPolicyJPanelLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel106).addComponent(UpdatePwdPolicyMaxReTry, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(61, 61, 61).addComponent(jButtonUpdatePolicy).addContainerGap(89, Short.MAX_VALUE)));
        jPanelUserAccManagerChangePasswordPolicy.setBounds(0, 0, -1, -1);
        jButtonUpdatePolicy.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (!inputIsNumber(UpdatePwdPolicyGracePeriod)) {
                    JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Please enter a valid"
                            + " number for Grace Period.\n", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else if (!inputIsNumber(UpdatePwdPolicyMaxReTry)) {
                    JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Please enter a valid"
                            + " number for Max Re-Try Allowed.\n", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else if (!inputIsNumber(UpdatePwdPolicyExpiryPeriod)) {
                    JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Please enter a valid"
                            + " number for Password Expiry Period.\n", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } else {
                    int gracePeriod = Integer.parseInt(UpdatePwdPolicyGracePeriod.getText());
                    int maxReTry = Integer.parseInt(UpdatePwdPolicyMaxReTry.getText());
                    int expiryPeriod = Integer.parseInt(UpdatePwdPolicyExpiryPeriod.getText());
                    if (expiryPeriod < gracePeriod) {
                        JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Expiry period shall be   "
                                + " longer than grace period.\n", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        if (UserAccManager.updatePwdPolicy(gracePeriod, maxReTry, expiryPeriod)) {
                            JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Password policy "
                                    + "has been updated successfully.\n", "Information",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePasswordPolicy, "Update of password policy "
                                    + "failed due to a fatal error.\nPlease check log file for more details.", "Error",
                                    JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
        });
    }

    private boolean inputIsNumber(JTextField jText) {
        String tmp = jText.getText().trim();
        boolean isNumber = false;
        try {
            if (tmp.indexOf(".") > -1) {
                isNumber = false;
            } else if (Integer.parseInt(tmp) < 0) {
                isNumber = false;
            } else {
                isNumber = true;
            }
        } catch (Exception e) {
            isNumber = false;
        } finally {
            return isNumber;
        }
    }

    private void initPasswordResetPanel() {
        jPanelUserAccManagerChangePassword = new JPanel();
        jLabel86 = new JLabel();
        jLabel107 = new JLabel();
        jLabel108 = new JLabel();
        jLabel109 = new JLabel();
        ButtonResetPasswordSubmit = new JButton();
        PasswordFieldResetPasswordNewPwd = new JPasswordField();
        PasswordFieldResetPasswordComfirmPwd = new JPasswordField();
        TextFieldResetPasswordUserID = new JTextField();
        jLabel86.setText("You can reset password for non-administrator user here.");
        jLabel107.setText("User ID");
        jLabel108.setText("New Password");
        jLabel109.setText("Re-enter Password");
        ButtonResetPasswordSubmit.setText("Reset");
        ButtonResetPasswordSubmit.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                doPasswordReset();
            }
        });
        GroupLayout jPanelUserAccManagerChangePasswordLayout = new GroupLayout(jPanelUserAccManagerChangePassword);
        jPanelUserAccManagerChangePassword.setLayout(jPanelUserAccManagerChangePasswordLayout);
        jPanelUserAccManagerChangePasswordLayout.setHorizontalGroup(
                jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanelUserAccManagerChangePasswordLayout.createSequentialGroup().addGap(40, 40, 40).addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jLabel86, GroupLayout.PREFERRED_SIZE, 299, GroupLayout.PREFERRED_SIZE).addGroup(jPanelUserAccManagerChangePasswordLayout.createSequentialGroup().addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jLabel108, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jLabel107, GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE).addComponent(jLabel109, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addGap(31, 31, 31).addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(TextFieldResetPasswordUserID, GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE).addComponent(PasswordFieldResetPasswordComfirmPwd, GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE).addComponent(PasswordFieldResetPasswordNewPwd, GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)))).addContainerGap(51, GroupLayout.PREFERRED_SIZE)).addGroup(jPanelUserAccManagerChangePasswordLayout.createSequentialGroup().addGap(138, 138, 138).addComponent(ButtonResetPasswordSubmit).addContainerGap(191, Short.MAX_VALUE)));
        jPanelUserAccManagerChangePasswordLayout.setVerticalGroup(
                jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(jPanelUserAccManagerChangePasswordLayout.createSequentialGroup().addContainerGap().addComponent(jLabel86, GroupLayout.PREFERRED_SIZE, 14, GroupLayout.PREFERRED_SIZE).addGap(33, 33, 33).addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel107).addComponent(TextFieldResetPasswordUserID, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(28, 28, 28).addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel108).addComponent(PasswordFieldResetPasswordNewPwd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(31, 31, 31).addGroup(jPanelUserAccManagerChangePasswordLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(jLabel109).addComponent(PasswordFieldResetPasswordComfirmPwd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)).addGap(47, 47, 47).addComponent(ButtonResetPasswordSubmit).addContainerGap(90, Short.MAX_VALUE)));

        jPanelUserAccManagerChangePassword.setBounds(0, 0, 360, 360);
    }

    private void postFrameInit() {
        GroupLayout UserAccountManagerInternalFrameLayout = new GroupLayout(getContentPane());
        getContentPane().setLayout(UserAccountManagerInternalFrameLayout);
        UserAccountManagerInternalFrameLayout.setHorizontalGroup(
                UserAccountManagerInternalFrameLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccountManagerInternalFrameLayout.createSequentialGroup().addContainerGap().addComponent(jScrollPaneUserAccManager, GroupLayout.PREFERRED_SIZE, 176, GroupLayout.PREFERRED_SIZE).addGap(18, 18, 18).addComponent(jPanelUserAccManagerLayoutCard, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addContainerGap()));
        UserAccountManagerInternalFrameLayout.setVerticalGroup(
                UserAccountManagerInternalFrameLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccountManagerInternalFrameLayout.createSequentialGroup().addGroup(UserAccountManagerInternalFrameLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(UserAccountManagerInternalFrameLayout.createSequentialGroup().addContainerGap().addComponent(jScrollPaneUserAccManager, GroupLayout.DEFAULT_SIZE, 369, Short.MAX_VALUE)).addGroup(UserAccountManagerInternalFrameLayout.createSequentialGroup().addGap(19, 19, 19).addComponent(jPanelUserAccManagerLayoutCard, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))).addContainerGap()));

        List<String> list = getAllUserGroupName();
        ComboBoxUpdateUserGroupList.setModel(getDefaultCBModel(list));
        ComboBoxUpdateAccessGroupList.setModel(getDefaultCBModel(list));
        ComboBoxAddUserGroupList.setModel(getDefaultCBModel(list));

        //ComboBoxUpdateAccessGroupList.setSelectedIndex(0);

        ComboBoxModel userNamesComboBoxModel = getUserNamesComboBoxModel();
        unlockUserListComboBox.setModel(userNamesComboBoxModel);
        ComboBoxUpdateUserUserName.setModel(userNamesComboBoxModel);
        ComboBoxUpdateUserUserName.setSelectedIndex(0);

        Rectangle rt = jPanelUserAccManagerLayoutCard.getBounds();
        jPanelUserAccManagerUpdateGroupAccess.setBounds(rt);
        jPanelUserAccManagerAddGroup.setBounds(rt);
        jPanelUserAccManagerUpdateUserProfile.setBounds(rt);
        jPanelUserAccManagerUnlockUserProfile.setBounds(rt);
        jPanelUserAccManagerChangePasswordPolicy.setBounds(rt);
        jPanelUserAccManagerAddUser.setBounds(rt);
        jPanelUserAccManagerChangePassword.setBounds(rt);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerAddGroup, addGroupPanelName);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerUpdateGroupAccess, updateGroupPanelName);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerAddUser, addUserPanelName);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerUpdateUserProfile, updateUserPanelName);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerUnlockUserProfile, unlockUserPanelName);
        jPanelUserAccManagerLayoutCard.add(jPanelUserAccManagerChangePassword, resetPasswordPanelName);
    }

    private void initFuncCheckBox() {
        try {
            newGpFuncBoxList.add(CheckBoxNewGpFunc01);
            newGpFuncBoxList.add(CheckBoxNewGpFunc02);
            newGpFuncBoxList.add(CheckBoxNewGpFunc03);
            newGpFuncBoxList.add(CheckBoxNewGpFunc04);
            newGpFuncBoxList.add(CheckBoxNewGpFunc05);
            newGpFuncBoxList.add(CheckBoxNewGpFunc06);
            newGpFuncBoxList.add(CheckBoxNewGpFunc07);
            newGpFuncBoxList.add(CheckBoxNewGpFunc08);
            newGpFuncBoxList.add(CheckBoxNewGpFunc09);
            newGpFuncBoxList.add(CheckBoxNewGpFunc10);
            newGpFuncBoxList.add(CheckBoxNewGpFunc11);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc01);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc02);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc03);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc04);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc05);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc06);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc07);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc08);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc09);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc10);
            updateGpFuncBoxList.add(CheckBoxUpdateGpFunc11);
        } catch (Exception e) {
            LOG.error("Checkbox name was changed: " + e.getMessage(), e);
        }
    }

    private void postActionPerformedAddNewGroupSubmit() {
        if (inputIsEmpty(TextFieldAddGroupNewGpName, "Group Name")) {
            //do nothing
        } else if (inputHasEmptySpace(TextFieldAddGroupNewGpName, "Group Name")) {
            //do nothing
        } else if (TextFieldAddGroupNewGpName.getText().trim().length() > SYSAWPpty.maxSysawUserNameLen) {
            showInfoWindow(instance, "Please enter a group name with length less than " + SYSAWPpty.maxSysawUserNameLen + ".\n");
        } else if (TextFieldAddGroupNewGpName.getText().trim().length() < SYSAWPpty.minSysawUserNameLen) {
            showInfoWindow(instance, "Please enter a group name with length larger than " + SYSAWPpty.minSysawUserNameLen + ".\n");
        } else {
            List<Integer> funcList = getFuncIDSelectedAddNewGroup();
            if (funcList == null || funcList.size() == 0) {
                showErrWindow(instance, "Please select at least " + "one function.\n");
            } else {
                String gpName = TextFieldAddGroupNewGpName.getText().trim();
                String gpDes = TextFieldAddGroupGpDescription.getText().trim();
                if (userGroupExist(gpName)) {
                    showInfoWindow(instance, "User group "
                            + gpName + " already exsits. Please choose another Name.\n");
                } else {
                    if (UserAccManager.addNewUserGroup(gpName, funcList, gpDes)) {
                        postActionPerformedUpdateAccessGroupListReload();
                        showInfoWindow(instance, "User group " + gpName + " added.\n");
                        clearAllAddGroupCheckBoxSelectionForFuncSelection();
                    } else {
                        showErrWindow(instance, "Adding user group "
                                + gpName + " faileded. Please contact your IT support.\n");
                    }
                }
            }
        }

    }

    private void postActionPerformedUpdateAccessGroupListReload() {
        List<String> tempList = getAllUserGroupName();
        String[] gpList = new String[tempList.size()];
        gpList = tempList.toArray(gpList);
        if (gpList == null || gpList.length == 0) {
            showInfoWindow(instance, "No user group "
                    + " found in DB. Please create a group first.\n");
        } else {
            List<String> list = getAllUserGroupName();
            ComboBoxUpdateAccessGroupList.setModel(getDefaultCBModel(list));
            ComboBoxAddUserGroupList.setModel(getDefaultCBModel(list));
            ComboBoxUpdateUserGroupList.setModel(getDefaultCBModel(list));

            ComboBoxUpdateAccessGroupList.setSelectedIndex(0);
        }
    }

    private void postActionUserIdListReload() {
        ComboBoxModel userNamesComboBoxModel = getUserNamesComboBoxModel();
        unlockUserListComboBox.setModel(userNamesComboBoxModel);
        ComboBoxUpdateUserUserName.setModel(userNamesComboBoxModel);
    }

    private void postActionPerformedLoadGroupCurrentSettingSubmit() {
        String gpName = (String) ComboBoxUpdateAccessGroupList.getSelectedItem();
        if (gpName == null) {
            //reload group name list
            postActionPerformedUpdateAccessGroupListReload();
        } else {
            List<Integer> funcList = getGroupFuncList(gpName);
            if (funcList != null) {
                for (int j = 0; j < funcList.size(); j++) {
                    int funcID = funcList.get(j);
                    updateGpFuncBoxList.get(funcID - 1).setSelected(true);
                }
            }
            String gpDes = getUserGroupInfo(gpName).getGpDescription();
            if (gpDes != null) {
                TextFieldUpdateGroupDescription.setText(gpDes);
            }
        }
    }

    private void postActionGpAccessUpdateSubmit() {
        String gpName = (String) ComboBoxUpdateAccessGroupList.getSelectedItem();
        if (gpName == null) {
            //reload group name list
            postActionPerformedUpdateAccessGroupListReload();
        } else {
            int comfirmed = showComfirmationDialog(instance,
                    "Are sure to overwirte the current setting for " + gpName + "?");
            if (comfirmed == JOptionPane.YES_OPTION) {
                List<Integer> funcList = getFuncIDSelectedUpdateGroup();
                String des = TextFieldUpdateGroupDescription.getText();
                if (updateGroupAccess(gpName, funcList, des)) {
                    showInfoWindow(instance, "Access rights"
                            + " of user group " + gpName + " are updateed.\n");
                } else {
                    showErrWindow(instance, "Update of access rights"
                            + " for user group " + gpName + " failed.\nPlease contact your IT support.");
                }
            }
        }
    }

    private void postActionPerformedDeleteUserGroup() {
        String gpName = (String) ComboBoxUpdateAccessGroupList.getSelectedItem();
        if (gpName == null) {
            //reload group name list
            postActionPerformedUpdateAccessGroupListReload();
        } else {
            UserGroupInfoEntity gpInfo = getUserGroupInfo(gpName);
            String msg = "";
            if (gpInfo.isIsAdminGroup()) {
                msg = "You do not have the privilege to delete an Administrator group.";
                showInfoWindow(instance, msg);
            } else {
                List<String> userList = getUserNamebyGroup(gpName);
                if (userList == null || userList.size() == 0) {
                    msg = "Are sure to delete this user group: " + gpName + "?\n";
                } else {
                    msg = "Are sure to delete this user group: " + gpName + "?\nThe folllowing"
                            + " user accounts will also be deleted from DB:\n" + userList.toString();
                }
                int comfirmed = showComfirmationDialog(instance, msg);
                if (comfirmed == JOptionPane.YES_OPTION) {
                    if (deleteUserGroup(gpName, userList)) {
                        postActionPerformedUpdateAccessGroupListReload();
                        msg = "User group " + gpName + " is deleted from DB.\n";
                        showInfoWindow(instance, msg);
                    } else {
                        msg = "Deletion of " + "user group " + gpName + " failed.\nPlease contact your IT support.";
                        showErrWindow(instance, msg);
                    }
                }
            }
        }
    }

    private void postActionPerformedAddNewUserSubmit() {
        if (inputIsEmpty(TextFieldAddUserUserName, "User ID")) {
            //do nothing
        } else if (inputHasEmptySpace(TextFieldAddUserUserName, "User ID")) {
            //do nothing
        } else if (TextFieldAddUserUserName.getText().trim().length() < SYSAWPpty.minSysawUserNameLen) {
            showInfoWindow(instance, "Please enter a user ID with at least " + SYSAWPpty.minSysawUserNameLen + " chars.");
        } else if (TextFieldAddUserUserName.getText().trim().length() > SYSAWPpty.maxSysawUserNameLen) {
            showInfoWindow(instance, "Please enter a user ID with no more than " + SYSAWPpty.maxSysawUserNameLen + " chars.");
        } else if (inputIsEmpty(TextFieldAddUserFullName, "Full Name")) {
            //do nothing
        } else if (inputIsEmpty(PasswordFielAddUserNewPassword, "Password")) {
            //do nothing
        } else if (PasswordFielAddUserNewPassword.getPassword().length < SYSAWPpty.minSysawUserPwdLen) {
            showInfoWindow(instance, "Please enter a password with at least " + SYSAWPpty.minSysawUserPwdLen + " chars.");
        } else if (inputHasEmptySpace(PasswordFielAddUserNewPassword, "Password")) {
            //do nothing
        } else if (inputIsEmpty(PasswordFieldAddUserReEnterPwd, "Password re-entered")) {
            //do nothing
        } else if (inputHasEmptySpace(PasswordFieldAddUserReEnterPwd, "Password re-entered")) {
            //do nothing
        } else if (!compareCharArray(PasswordFielAddUserNewPassword.getPassword(),
                PasswordFieldAddUserReEnterPwd.getPassword())) {
            showInfoWindow(instance, "The two new " + "passwords do not match.\n");
        } else if (TextFieldAddUserUserName.getText().trim().length() < SYSAWPpty.minSysawUserNameLen) {
            showInfoWindow(instance, "Please enter a user name with min length of " + SYSAWPpty.minSysawUserNameLen + "\n");
        } else {
            String userName = TextFieldAddUserUserName.getText().trim();
            try {
                if (!UserAccManager.checkUserNameTaken(userName)) {
                    String gpName = (String) ComboBoxAddUserGroupList.getSelectedItem();
                    String userFullName = TextFieldAddUserFullName.getText();
                    String pwdStr = UserAccManager.getEncodedPwd(PasswordFieldAddUserReEnterPwd.getPassword());
                    if (UserAccManager.addNewUser(gpName, userName, userFullName, pwdStr)) {
                        JOptionPane.showInternalMessageDialog(jPanelUserAccManagerAddUser, userName + " is added into DB successfully.\n", "Information", JOptionPane.INFORMATION_MESSAGE);

                        TextFieldAddUserUserName.setText(null);
                        TextFieldAddUserFullName.setText(null);

                        postActionUserIdListReload();
                        ComboBoxAddUserGroupList.setSelectedIndex(0);
                        
                        PasswordFieldAddUserReEnterPwd.setText(null);
                        PasswordFielAddUserNewPassword.setText(null);
                    } else {
                        JOptionPane.showInternalMessageDialog(jPanelUserAccManagerAddUser, "Adding " + userName + " failed due to a fatal error.\n "
                                + "Please check log file for details.\n", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    showInfoWindow(instance, userName + " already exsits. " + "Please choose another user name.\n");
                }
            } catch (Exception ex) {
                showErrWindow(instance, "Unknown error in creating new user!");
            }

        }
    }

    private void doUpdateUserProfile() {
        if (ComboBoxUpdateUserUserName.getSelectedIndex() == -1) {
            showInfoWindow(instance, "Please select a User ID");
        } else {
            try {
                if (!UserAccManager.checkUserNameTaken(ComboBoxUpdateUserUserName.getSelectedItem().toString())) {
                    JOptionPane.showInternalMessageDialog(jPanelUserAccManagerUpdateUserProfile, ComboBoxUpdateUserUserName.getSelectedItem() + " is not found in DB.\n", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    String gpName = (String) ComboBoxUpdateUserGroupList.getSelectedItem();
                    String userName = ComboBoxUpdateUserUserName.getSelectedItem().toString();
                    String message = "You're about to update " + userName + "'s user profile.\n\n";
                    message = message + "Are you to continue?";
                    int res = JOptionPane.showConfirmDialog(jPanelUserAccManagerUpdateUserProfile, message, "Comfirmation", JOptionPane.YES_NO_OPTION);
                    if (res == JOptionPane.YES_OPTION) {
                        String fullName = updateUserAcctFullName.getText().trim();
                        if (UserAccManager.updateUserProfile(userName, gpName, fullName)) {
                            JOptionPane.showInternalMessageDialog(jPanelUserAccManagerUpdateUserProfile, userName + "'s user profile has been updated successfully.\n", "Information", JOptionPane.INFORMATION_MESSAGE);

                            postActionUserIdListReload();
                            ComboBoxUpdateUserUserName.setSelectedIndex(0);
                            //ComboBoxUpdateUserGroupList.setSelectedIndex(0);
                            //updateUserAcctFullName.setText(null);
                        } else {
                            JOptionPane.showInternalMessageDialog(jPanelUserAccManagerUpdateUserProfile, "Updating profile for " + userName + " failed due to a fatal error.\nPlease check log file for more details.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            } catch (Exception ex) {
                showErrWindow(instance, "Error in Updating User Profile!");
            }
        }
    }

    private void doPasswordReset() {
        if (inputIsEmpty(TextFieldResetPasswordUserID, "User name")) {
            //do nothing
        } else if (inputIsEmpty(PasswordFieldResetPasswordNewPwd, "Password")) {
            //do nothing
        } else if (!compareCharArray(PasswordFieldResetPasswordNewPwd.getPassword(), PasswordFieldResetPasswordComfirmPwd.getPassword())) {
            JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePassword,
                    "The two new passowrds do not match with each other.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                String userName = TextFieldResetPasswordUserID.getText().trim();
                if (!UserAccManager.checkUserNameTaken(userName)) {
                    JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePassword, "User " + userName + " does not exist.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    String pwdStr = SYSAWAppMain.getEncryptedString(PasswordFieldResetPasswordNewPwd.getPassword());
                    if (UserAccManager.restPassword(userName, pwdStr)) {
                        JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePassword, "User " + userName + "'s password has been reset successfully.", "Information", JOptionPane.INFORMATION_MESSAGE);
                        TextFieldResetPasswordUserID.setText("");
                        PasswordFieldResetPasswordNewPwd.setText("");
                        PasswordFieldResetPasswordComfirmPwd.setText("");
                    } else {
                        JOptionPane.showInternalMessageDialog(jPanelUserAccManagerChangePassword, "Reset password for  " + userName + " failed due to a fatal error.\n\nPlease " + "check log file for more details.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (Exception ex) {
                showErrWindow(instance, "Error in reseting password!");
            }
        }
    }

    private void doUnlockUserAccount() {
        if (unlockUserListComboBox.getSelectedIndex() == -1) {
            showErrWindow(instance, "Please select an User ID to unlock");
        } else {
            String userID = unlockUserListComboBox.getSelectedItem().toString();
            if (!UserAccManager.unlockUserAccount(userID)) {
                showErrWindow(instance, "User " + userID + " Account has failed to unlock successfully.");
            } else {
                showInfoWindow(instance, "User " + userID + " Account has been unlock successfully.");
            }
        }
    }

    private boolean inputIsEmpty(JTextField input, String fieldName) {
        boolean isEmpty = false;
        if (input.getText().trim().equals("") || input.getText() == null) {
            JOptionPane.showInternalMessageDialog(input.getParent(), fieldName + " should not be empty!\n",
                    "Error", JOptionPane.ERROR_MESSAGE);
            isEmpty = true;
        }
        return isEmpty;
    }

    private boolean inputIsEmpty(JPasswordField input, String fieldName) {
        boolean isEmpty = false;
        String pwdStr = new String(input.getPassword());
        if (pwdStr == null || pwdStr.trim().equals("")) {
            JOptionPane.showInternalMessageDialog(input.getParent(), fieldName + " should not be empty!\n",
                    "Error", JOptionPane.ERROR_MESSAGE);
            isEmpty = true;
        }
        return isEmpty;
    }

    private boolean inputHasEmptySpace(JTextField input, String fieldName) {
        boolean hasEmptySapce = false;
        String str = input.getText().trim();
        StringTokenizer st = new StringTokenizer(str);
        if (st.countTokens() > 1) {
            JOptionPane.showInternalMessageDialog(input.getParent(), "No empty character is allowed in "
                    + fieldName + "!\n", "Error", JOptionPane.ERROR_MESSAGE);
            hasEmptySapce = true;
        }
        return hasEmptySapce;
    }

    private boolean compareCharArray(char[] c1, char[] c2) {
        String str1 = new String(c1);
        String str2 = new String(c2);
        return str1.equals(str2);
    }

    private List<Integer> getFuncIDSelectedAddNewGroup() {
        List<Integer> funcID = new ArrayList<Integer>();
        for (int j = 0; j < newGpFuncBoxList.size(); j++) {
            if (newGpFuncBoxList.get(j).isSelected()) {
                funcID.add(j + 1);
            }
        }
        return funcID;
    }

    private List<Integer> getFuncIDSelectedUpdateGroup() {
        List<Integer> funcID = new ArrayList<Integer>();
        for (int j = 0; j < updateGpFuncBoxList.size(); j++) {
            if (updateGpFuncBoxList.get(j).isSelected()) {
                funcID.add(j + 1);
            }
        }
        return funcID;
    }

    private ComboBoxModel getCBModel(String[] str) {
        return new DefaultComboBoxModel(str);
    }

    private ComboBoxModel getDefaultCBModel(List<String> list) {
        return new DefaultComboBoxModel(list.toArray());
    }

    private ComboBoxModel getUserNamesComboBoxModel() {
        return new DefaultComboBoxModel(getAllUserNames().toArray());
    }

    private void clearAllAddGroupCheckBoxSelectionForFuncSelection() {
        for (int j = 0; j < newGpFuncBoxList.size(); j++) {
            newGpFuncBoxList.get(j).setSelected(false);
        }
        TextFieldAddGroupNewGpName.setText(null);
        TextFieldAddGroupGpDescription.setText(null);
    }

    private void clearAllUpdateGroupCheckBoxSelectionForFuncSelection() {
        for (int k = 0; k < updateGpFuncBoxList.size(); k++) {
            updateGpFuncBoxList.get(k).setSelected(false);
        }
        TextFieldUpdateGroupDescription.setText(null);
    }

    private void jTreeUserAccManagerValueChanged(TreeSelectionEvent evt) {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) jTreeUserAccManager.getLastSelectedPathComponent();
        CardLayout cl = (CardLayout) (jPanelUserAccManagerLayoutCard.getLayout());

        if (node == null) {
            return;
        }
        String nodeInfo = (String) node.getUserObject();
        if (node.isLeaf()) {
            cl.show(jPanelUserAccManagerLayoutCard, nodeInfo);
        }
    }

    private void ButtonAddGroupSubmitActionPerformed(java.awt.event.ActionEvent evt) {
        postActionPerformedAddNewGroupSubmit();
    }

    private void ButtonAddUserSubmitActionPerformed(java.awt.event.ActionEvent evt) {
        postActionPerformedAddNewUserSubmit();
    }

    private void ButtonUpdateGpAccessSubmitActionPerformed(java.awt.event.ActionEvent evt) {
        postActionGpAccessUpdateSubmit();
    }

    private void ButtonUpdateGpAccessLoadSettingActionPerformed(java.awt.event.ActionEvent evt) {
        clearAllUpdateGroupCheckBoxSelectionForFuncSelection();
        postActionPerformedLoadGroupCurrentSettingSubmit();
    }

    private void ButtonUpdateGpAccessDeleteGpSubmitActionPerformed(java.awt.event.ActionEvent evt) {
        postActionPerformedDeleteUserGroup();
    }

    public boolean userGroupExist(String gpName) {
        return UserAccManager.getUserGroupInfo(gpName).userGroupExist();
    }

    public UserGroupInfoEntity getUserGroupInfo(String gpName) {
        return UserAccManager.getUserGroupInfo(gpName);
    }

    public List<String> getAllUserGroupName() {
        return UserAccManager.getAllUserGroupName();
    }

    public List<String> getAllUserNames() {
        return UserAccManager.getAllUserNames();
    }

    public List<String> getUserNamebyGroup(String gpName) {
        return UserAccManager.getUserGroupInfo(gpName).getUserNameList();
    }

    public List<Integer> getGroupFuncList(String gpName) {
        return UserAccManager.getUserGroupInfo(gpName).getFuncList();
    }

    public boolean updateGroupAccess(String gpName, List<Integer> funcList, String des) {
        return UserAccManager.updateGroupAccess(gpName, funcList, des);
    }

    public boolean isGroupAdmin(String gpName) {
        return UserAccManager.getUserGroupInfo(gpName).isIsAdminGroup();
    }

    public boolean deleteUserGroup(String gpName, List<String> userList) {
        return UserAccManager.deleteUserGroup(gpName, userList);
    }
}
