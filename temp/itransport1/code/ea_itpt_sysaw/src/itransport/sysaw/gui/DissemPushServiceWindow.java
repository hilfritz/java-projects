package itransport.sysaw.gui;

import itransport.sysaw.app.TimCorbaClient;
import itransport.sysaw.corba.DissemUser;
import itransport.sysaw.utils.SYSAWPpty;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import org.apache.log4j.Logger;

/**
 * <p>Title: SYSAW - DissemPushServiceWindow</p>
 * <p>Description: GUI for user to manage Dissem Push user account.</p>
 * <p>Copyright: Copyright (c) 2010</p>
 * <p>Company:Steria Asia Pte Ltd</p>
 * @author Hong Guang
 * @version 0.1
 *
 * Version  Date      Author  Remarks
 * ----------------------------------
 * 0.1      201011010 HG     Initial creation
 */
public class DissemPushServiceWindow extends SYSAWFrame {

    private static final Logger LOG = Logger.getLogger(DissemPushServiceWindow.class);
    private static DissemPushServiceWindow instance;
    private final String windowTitle = "Dissem Push Service Management";
    private final String SERVICE_TYPE = "PUSH";
    private final static String algorithm = "SHA-512";//for dissem user passowrd encryption
    private static short locationX = 300;
    private static short locationY = 50;
    private MessageDigest md = null;
    private DefaultListModel dataTypeAllowedModel = null;
    private DefaultListModel dataTypeBlockedModel = null;
    private DefaultListModel cameraIdAllowedModel = null;
    private DefaultListModel cameraIdBlockedModel = null;
    private DefaultListModel staticFileAllowedModel = null;
    private DefaultListModel staticFileBlockedModel = null;
    private DefaultListModel dataTypeAllowedModel_update = null;
    private DefaultListModel dataTypeBlockedModel_update = null;
    private DefaultListModel cameraIdAllowedModel_update = null;
    private DefaultListModel cameraIdBlockedModel_update = null;
    private DefaultListModel staticFileAllowedModel_update = null;
    private DefaultListModel staticFileBlockedModel_update = null;
    private Object[] dataTypesAll = null;
    private Object[] cameraIdsAll = null;
    private Object[] staticFilesAll = null;
    private DissemUser dissemUser = null;
    private static final short minPwdLen = 6;

    private ArrayList<String> dataTypes = new ArrayList<String>();
    private ArrayList<String> cameraIds = new ArrayList<String>();
    private ArrayList<String> staticFiles = new ArrayList<String>();

    public static void main(String args[] ) {
        getInstance().showWindow();
    }

    public static DissemPushServiceWindow getInstance() {
        if (instance == null) {
            instance = new DissemPushServiceWindow();
        } else if (instance.isClosed) {
            instance = new DissemPushServiceWindow();
        }
        return instance;
    }

    @Override
    public void showWindow() {
        setVisible(true);
        initData();
    }

    private DissemPushServiceWindow() {
        initComponents();
        init();
    }

    private void init() {
        setTitle(windowTitle);
        setClosable(true);
        setLocation(locationX, locationY);
        
        dataTypeAllowedModel = new DefaultListModel();
        dataTypeBlockedModel = new DefaultListModel();
        cameraIdAllowedModel = new DefaultListModel();
        cameraIdBlockedModel = new DefaultListModel();
        staticFileAllowedModel = new DefaultListModel();
        staticFileBlockedModel = new DefaultListModel();
        dataTypeAllowedModel_update = new DefaultListModel();
        dataTypeBlockedModel_update = new DefaultListModel();
        cameraIdAllowedModel_update = new DefaultListModel();
        cameraIdBlockedModel_update = new DefaultListModel();
        staticFileAllowedModel_update = new DefaultListModel();
        staticFileBlockedModel_update = new DefaultListModel();
    }

    private void initData() {
        dataTypes.clear();
        cameraIds.clear();
        staticFiles.clear();
        boolean retrievalSuccess = TimCorbaClient.getInstance().getDissemPushUserConfigs(dataTypes, cameraIds, staticFiles);

        if (retrievalSuccess) {
            clearListModelNewUser();
            clearListModelUpdate();

            Object obj[] = new Object[0];

            addToListBox(jListDataTypeAllowed, dataTypeAllowedModel, obj);
            addToListBox(jListDataTypeBlocked, dataTypeBlockedModel, dataTypes.toArray(new String[0]));
            addToListBox(jListCameraIdAllowed, cameraIdAllowedModel, obj);
            addToListBox(jListCameraIdBlocked, cameraIdBlockedModel, cameraIds.toArray(new String[0]));
            addToListBox(jListStaticFileAllowed, staticFileAllowedModel, obj);
            addToListBox(jListStaticFileBlocked, staticFileBlockedModel, staticFiles.toArray(new String[0]));

            //addToListBox(jListDataTypeAllowedUpdate, dataTypeAllowedModel_update, obj);
            //addToListBox(jListDataTypeBlockedUpdate, dataTypeBlockedModel_update, dataTypes.toArray(new String[0]));
            //addToListBox(jListCameraIdAllowedUpdate, cameraIdAllowedModel_update, obj);
            //addToListBox(jListCameraIdBlockedUpdate, cameraIdBlockedModel_update, cameraIds.toArray(new String[0]));
            //addToListBox(jListStaticFileAllowedUpdate, staticFileAllowedModel_update, obj);
            //addToListBox(jListStaticFileBlockedUpdate, staticFileBlockedModel_update, staticFiles.toArray(new String[0]));

            dataTypesAll = dataTypes.toArray();
            cameraIdsAll = cameraIds.toArray();
            staticFilesAll = staticFiles.toArray();
        } else {
            showErrWindow(instance, "Error in retrieving available services from Dissem Server");
            dispose();
        }
    }

    private void addToListBox(JList jList, DefaultListModel model, Object[] data) {
        for (int i = 0; i < data.length; i++) {
            model.addElement(data[i]);
        }
        jList.setModel(model);
    }

    private void removeFromListBox(JList jList, DefaultListModel model, Object[] data) {
        for (int i = 0; i < data.length; i++) {
            model.removeElement(data[i]);
        }
        jList.setModel(model);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanelNewUser = new javax.swing.JPanel();
        jPanelBasicInfo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextFieldUserName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jPasswordFieldPwdNew = new javax.swing.JPasswordField();
        jLabel3 = new javax.swing.JLabel();
        jPasswordFieldPwdReEnter = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        jTextFieldIpAddress = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldPortNumber = new javax.swing.JTextField();
        jPanelDataType = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jListDataTypeBlocked = new javax.swing.JList();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jListDataTypeAllowed = new javax.swing.JList();
        jButtonAddAllowedDataType = new javax.swing.JButton();
        jButtonRemoveAllowedDataType = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jPanelCemaraId = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jListCameraIdBlocked = new javax.swing.JList();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jListCameraIdAllowed = new javax.swing.JList();
        jButtonAddAllowedCameraId = new javax.swing.JButton();
        jButtonRemoveAllowedCameraId = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jButtonAddUserSubmit = new javax.swing.JButton();
        jPanelStaticFile = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jListStaticFileBlocked = new javax.swing.JList();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        jListStaticFileAllowed = new javax.swing.JList();
        jButtonAddAllowedStaticFile = new javax.swing.JButton();
        jButtonRemoveAllowedStaticFile = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanelUpdateUser = new javax.swing.JPanel();
        jPanelBasicInfoUpdate = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jTextFieldUserNameUpdate = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jPasswordFieldPwdNewUpdate = new javax.swing.JPasswordField();
        jLabel12 = new javax.swing.JLabel();
        jPasswordFieldPwdReEnterUpdate = new javax.swing.JPasswordField();
        jLabel13 = new javax.swing.JLabel();
        jTextFieldIpAddressUpdate = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jTextFieldPortNumberUpdate = new javax.swing.JTextField();
        jLabelCheckUser = new javax.swing.JLabel();
        jPanelDataTypeUpdate = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        jListDataTypeBlockedUpdate = new javax.swing.JList();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        jListDataTypeAllowedUpdate = new javax.swing.JList();
        jButtonAddAllowedDataTypeUpdate = new javax.swing.JButton();
        jButtonRemoveAllowedDataTypeUpdate = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jPanelCemaraIdUpdate = new javax.swing.JPanel();
        jScrollPane9 = new javax.swing.JScrollPane();
        jListCameraIdBlockedUpdate = new javax.swing.JList();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane10 = new javax.swing.JScrollPane();
        jListCameraIdAllowedUpdate = new javax.swing.JList();
        jButtonAddAllowedCameraIdUpdate = new javax.swing.JButton();
        jButtonRemoveAllowedCameraIdUpdate = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        jButtonUpdateProfileSubmit = new javax.swing.JButton();
        jPanelStaticFileUpdate = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        jListStaticFileBlockedUpdate = new javax.swing.JList();
        jLabel17 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        jListStaticFileAllowedUpdate = new javax.swing.JList();
        jButtonAddAllowedStaticFileUpdate = new javax.swing.JButton();
        jButtonRemoveAllowedStaticFileUpdate = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();

        jPanelBasicInfo.setBorder(javax.swing.BorderFactory.createTitledBorder("Basic Information"));
        jPanelBasicInfo.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        jLabel1.setText("User Name");

        jLabel2.setText("Password");

        jLabel3.setText("Comfirm Password");

        jLabel4.setText("IP Address");

        jLabel5.setText("Port Number");

        javax.swing.GroupLayout jPanelBasicInfoLayout = new javax.swing.GroupLayout(jPanelBasicInfo);
        jPanelBasicInfo.setLayout(jPanelBasicInfoLayout);
        jPanelBasicInfoLayout.setHorizontalGroup(
            jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBasicInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPasswordFieldPwdNew, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(jTextFieldUserName, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(jPasswordFieldPwdReEnter, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(jTextFieldIpAddress, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE)
                    .addComponent(jTextFieldPortNumber, javax.swing.GroupLayout.DEFAULT_SIZE, 188, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanelBasicInfoLayout.setVerticalGroup(
            jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBasicInfoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextFieldUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jPasswordFieldPwdNew, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jPasswordFieldPwdReEnter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextFieldIpAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextFieldPortNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(76, Short.MAX_VALUE))
        );

        jPanelDataType.setBorder(javax.swing.BorderFactory.createTitledBorder("Data Type"));

        jScrollPane1.setViewportView(jListDataTypeBlocked);

        jLabel6.setText("Blocked");

        jScrollPane2.setViewportView(jListDataTypeAllowed);

        jButtonAddAllowedDataType.setText(">>");
        jButtonAddAllowedDataType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedDataTypeActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedDataType.setText("<<");
        jButtonRemoveAllowedDataType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedDataTypeActionPerformed(evt);
            }
        });

        jLabel20.setText("Allowed");

        javax.swing.GroupLayout jPanelDataTypeLayout = new javax.swing.GroupLayout(jPanelDataType);
        jPanelDataType.setLayout(jPanelDataTypeLayout);
        jPanelDataTypeLayout.setHorizontalGroup(
            jPanelDataTypeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataTypeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelDataTypeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonAddAllowedDataType)
                    .addComponent(jButtonRemoveAllowedDataType))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanelDataTypeLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 168, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addGap(54, 54, 54))
        );
        jPanelDataTypeLayout.setVerticalGroup(
            jPanelDataTypeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataTypeLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelDataTypeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel20))
                .addGap(6, 6, 6)
                .addGroup(jPanelDataTypeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 217, Short.MAX_VALUE)
                    .addGroup(jPanelDataTypeLayout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jButtonAddAllowedDataType)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedDataType)))
                .addContainerGap())
        );

        jPanelCemaraId.setBorder(javax.swing.BorderFactory.createTitledBorder("Image (By Camera ID)"));

        jScrollPane3.setPreferredSize(new java.awt.Dimension(260, 130));

        jScrollPane3.setViewportView(jListCameraIdBlocked);

        jLabel8.setText("Blocked");

        jScrollPane4.setViewportView(jListCameraIdAllowed);

        jButtonAddAllowedCameraId.setText(">>");
        jButtonAddAllowedCameraId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedCameraIdActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedCameraId.setText("<<");
        jButtonRemoveAllowedCameraId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedCameraIdActionPerformed(evt);
            }
        });

        jLabel19.setText("Allowed");

        javax.swing.GroupLayout jPanelCemaraIdLayout = new javax.swing.GroupLayout(jPanelCemaraId);
        jPanelCemaraId.setLayout(jPanelCemaraIdLayout);
        jPanelCemaraIdLayout.setHorizontalGroup(
            jPanelCemaraIdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCemaraIdLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelCemaraIdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonRemoveAllowedCameraId)
                    .addComponent(jButtonAddAllowedCameraId))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 103, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanelCemaraIdLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 147, Short.MAX_VALUE)
                .addComponent(jLabel19)
                .addGap(46, 46, 46))
        );
        jPanelCemaraIdLayout.setVerticalGroup(
            jPanelCemaraIdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCemaraIdLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelCemaraIdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel19))
                .addGap(6, 6, 6)
                .addGroup(jPanelCemaraIdLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                    .addGroup(jPanelCemaraIdLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(jButtonAddAllowedCameraId)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedCameraId)))
                .addContainerGap())
        );

        jButtonAddUserSubmit.setText("Create New User");
        jButtonAddUserSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddUserSubmitActionPerformed(evt);
            }
        });

        jPanelStaticFile.setBorder(javax.swing.BorderFactory.createTitledBorder("Static Files"));

        jScrollPane5.setViewportView(jListStaticFileBlocked);

        jLabel10.setText("Blocked");

        jScrollPane6.setViewportView(jListStaticFileAllowed);

        jButtonAddAllowedStaticFile.setText(">>");
        jButtonAddAllowedStaticFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedStaticFileActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedStaticFile.setText("<<");
        jButtonRemoveAllowedStaticFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedStaticFileActionPerformed(evt);
            }
        });

        jLabel21.setText("Allowed");

        javax.swing.GroupLayout jPanelStaticFileLayout = new javax.swing.GroupLayout(jPanelStaticFile);
        jPanelStaticFile.setLayout(jPanelStaticFileLayout);
        jPanelStaticFileLayout.setHorizontalGroup(
            jPanelStaticFileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelStaticFileLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelStaticFileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonAddAllowedStaticFile)
                    .addComponent(jButtonRemoveAllowedStaticFile))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 122, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanelStaticFileLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 171, Short.MAX_VALUE)
                .addComponent(jLabel21)
                .addGap(51, 51, 51))
        );
        jPanelStaticFileLayout.setVerticalGroup(
            jPanelStaticFileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelStaticFileLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelStaticFileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel21)
                    .addComponent(jLabel10))
                .addGap(6, 6, 6)
                .addGroup(jPanelStaticFileLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                    .addGroup(jPanelStaticFileLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(jButtonAddAllowedStaticFile)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedStaticFile))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel7.setText("Press Ctrl or Shift key to select multiple items.");

        javax.swing.GroupLayout jPanelNewUserLayout = new javax.swing.GroupLayout(jPanelNewUser);
        jPanelNewUser.setLayout(jPanelNewUserLayout);
        jPanelNewUserLayout.setHorizontalGroup(
            jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelNewUserLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelNewUserLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                        .addComponent(jButtonAddUserSubmit))
                    .addGroup(jPanelNewUserLayout.createSequentialGroup()
                        .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanelBasicInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanelCemaraId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelDataType, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelStaticFile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelNewUserLayout.setVerticalGroup(
            jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelNewUserLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelDataType, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelBasicInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanelCemaraId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelStaticFile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanelNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jButtonAddUserSubmit))
                .addContainerGap())
        );

        jTabbedPane1.addTab("Add New User Profile", jPanelNewUser);

        jPanelBasicInfoUpdate.setBorder(javax.swing.BorderFactory.createTitledBorder("Basic Information"));
        jPanelBasicInfoUpdate.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));

        jLabel9.setText("User Name");

        jLabel11.setText("Password");

        jPasswordFieldPwdNewUpdate.setEditable(false);

        jLabel12.setText("Comfirm Password");

        jPasswordFieldPwdReEnterUpdate.setEditable(false);

        jLabel13.setText("IP Address");

        jTextFieldIpAddressUpdate.setEditable(false);

        jLabel14.setText("Port Number");

        jTextFieldPortNumberUpdate.setEditable(false);

        jLabelCheckUser.setFont(new java.awt.Font("Tahoma", 1, 11));
        jLabelCheckUser.setText("Check");
        jLabelCheckUser.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabelCheckUser.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabelCheckUserMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanelBasicInfoUpdateLayout = new javax.swing.GroupLayout(jPanelBasicInfoUpdate);
        jPanelBasicInfoUpdate.setLayout(jPanelBasicInfoUpdateLayout);
        jPanelBasicInfoUpdateLayout.setHorizontalGroup(
            jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBasicInfoUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 97, Short.MAX_VALUE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPasswordFieldPwdNewUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                    .addComponent(jPasswordFieldPwdReEnterUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                    .addComponent(jTextFieldIpAddressUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                    .addComponent(jTextFieldPortNumberUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                    .addGroup(jPanelBasicInfoUpdateLayout.createSequentialGroup()
                        .addComponent(jTextFieldUserNameUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelCheckUser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelBasicInfoUpdateLayout.setVerticalGroup(
            jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBasicInfoUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jTextFieldUserNameUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelCheckUser))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jPasswordFieldPwdNewUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jPasswordFieldPwdReEnterUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jTextFieldIpAddressUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelBasicInfoUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jTextFieldPortNumberUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(63, Short.MAX_VALUE))
        );

        jPanelDataTypeUpdate.setBorder(javax.swing.BorderFactory.createTitledBorder("Data Type"));

        jScrollPane7.setViewportView(jListDataTypeBlockedUpdate);

        jLabel15.setText("Blocked");

        jScrollPane8.setViewportView(jListDataTypeAllowedUpdate);

        jButtonAddAllowedDataTypeUpdate.setText(">>");
        jButtonAddAllowedDataTypeUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedDataTypeUpdateActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedDataTypeUpdate.setText("<<");
        jButtonRemoveAllowedDataTypeUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedDataTypeUpdateActionPerformed(evt);
            }
        });

        jLabel23.setText("Allowed");

        javax.swing.GroupLayout jPanelDataTypeUpdateLayout = new javax.swing.GroupLayout(jPanelDataTypeUpdate);
        jPanelDataTypeUpdate.setLayout(jPanelDataTypeUpdateLayout);
        jPanelDataTypeUpdateLayout.setHorizontalGroup(
            jPanelDataTypeUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataTypeUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelDataTypeUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonAddAllowedDataTypeUpdate)
                    .addComponent(jButtonRemoveAllowedDataTypeUpdate))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanelDataTypeUpdateLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 182, Short.MAX_VALUE)
                .addComponent(jLabel23)
                .addGap(47, 47, 47))
        );
        jPanelDataTypeUpdateLayout.setVerticalGroup(
            jPanelDataTypeUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataTypeUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelDataTypeUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(jLabel23))
                .addGap(6, 6, 6)
                .addGroup(jPanelDataTypeUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 204, Short.MAX_VALUE)
                    .addGroup(jPanelDataTypeUpdateLayout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jButtonAddAllowedDataTypeUpdate)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedDataTypeUpdate)))
                .addContainerGap())
        );

        jPanelCemaraIdUpdate.setBorder(javax.swing.BorderFactory.createTitledBorder("Image (By Camera ID)"));

        jScrollPane9.setViewportView(jListCameraIdBlockedUpdate);

        jLabel16.setText("Blocked");

        jScrollPane10.setViewportView(jListCameraIdAllowedUpdate);

        jButtonAddAllowedCameraIdUpdate.setText(">>");
        jButtonAddAllowedCameraIdUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedCameraIdUpdateActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedCameraIdUpdate.setText("<<");
        jButtonRemoveAllowedCameraIdUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedCameraIdUpdateActionPerformed(evt);
            }
        });

        jLabel22.setText("Allowed");

        javax.swing.GroupLayout jPanelCemaraIdUpdateLayout = new javax.swing.GroupLayout(jPanelCemaraIdUpdate);
        jPanelCemaraIdUpdate.setLayout(jPanelCemaraIdUpdateLayout);
        jPanelCemaraIdUpdateLayout.setHorizontalGroup(
            jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelCemaraIdUpdateLayout.createSequentialGroup()
                .addGroup(jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelCemaraIdUpdateLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel16))
                    .addGroup(jPanelCemaraIdUpdateLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButtonRemoveAllowedCameraIdUpdate)
                            .addComponent(jButtonAddAllowedCameraIdUpdate))))
                .addGap(18, 18, 18)
                .addGroup(jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelCemaraIdUpdateLayout.createSequentialGroup()
                        .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelCemaraIdUpdateLayout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addGap(44, 44, 44))))
        );
        jPanelCemaraIdUpdateLayout.setVerticalGroup(
            jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCemaraIdUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelCemaraIdUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addGroup(jPanelCemaraIdUpdateLayout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jButtonAddAllowedCameraIdUpdate)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedCameraIdUpdate))
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE))
                .addContainerGap())
        );

        jButtonUpdateProfileSubmit.setText("Update Profile");
        jButtonUpdateProfileSubmit.setEnabled(false);
        jButtonUpdateProfileSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonUpdateProfileSubmitActionPerformed(evt);
            }
        });

        jPanelStaticFileUpdate.setBorder(javax.swing.BorderFactory.createTitledBorder("Static Files"));

        jScrollPane11.setViewportView(jListStaticFileBlockedUpdate);

        jLabel17.setText("Blocked");

        jScrollPane12.setViewportView(jListStaticFileAllowedUpdate);

        jButtonAddAllowedStaticFileUpdate.setText(">>");
        jButtonAddAllowedStaticFileUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAddAllowedStaticFileUpdateActionPerformed(evt);
            }
        });

        jButtonRemoveAllowedStaticFileUpdate.setText("<<");
        jButtonRemoveAllowedStaticFileUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRemoveAllowedStaticFileUpdateActionPerformed(evt);
            }
        });

        jLabel24.setText("Allowed");

        javax.swing.GroupLayout jPanelStaticFileUpdateLayout = new javax.swing.GroupLayout(jPanelStaticFileUpdate);
        jPanelStaticFileUpdate.setLayout(jPanelStaticFileUpdateLayout);
        jPanelStaticFileUpdateLayout.setHorizontalGroup(
            jPanelStaticFileUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelStaticFileUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelStaticFileUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButtonAddAllowedStaticFileUpdate)
                    .addComponent(jButtonRemoveAllowedStaticFileUpdate))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane12, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanelStaticFileUpdateLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 178, Short.MAX_VALUE)
                .addComponent(jLabel24)
                .addGap(50, 50, 50))
        );
        jPanelStaticFileUpdateLayout.setVerticalGroup(
            jPanelStaticFileUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelStaticFileUpdateLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelStaticFileUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(jLabel24))
                .addGap(6, 6, 6)
                .addGroup(jPanelStaticFileUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                    .addGroup(jPanelStaticFileUpdateLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jButtonAddAllowedStaticFileUpdate)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonRemoveAllowedStaticFileUpdate))
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel18.setText("Press Ctrl or Shift key to select multiple items.");

        javax.swing.GroupLayout jPanelUpdateUserLayout = new javax.swing.GroupLayout(jPanelUpdateUser);
        jPanelUpdateUser.setLayout(jPanelUpdateUserLayout);
        jPanelUpdateUserLayout.setHorizontalGroup(
            jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUpdateUserLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelUpdateUserLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 529, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanelUpdateUserLayout.createSequentialGroup()
                        .addGroup(jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jPanelCemaraIdUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelBasicInfoUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelStaticFileUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanelDataTypeUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addComponent(jButtonUpdateProfileSubmit, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        jPanelUpdateUserLayout.setVerticalGroup(
            jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUpdateUserLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelDataTypeUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelBasicInfoUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelUpdateUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelCemaraIdUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanelStaticFileUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(6, 6, 6)
                .addComponent(jLabel18)
                .addGap(4, 4, 4)
                .addComponent(jButtonUpdateProfileSubmit)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Update User Profile", jPanelUpdateUser);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 718, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 659, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonAddAllowedDataTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedDataTypeActionPerformed
        addNewUserAddAllowedDataType();
    }//GEN-LAST:event_jButtonAddAllowedDataTypeActionPerformed

    private void jButtonRemoveAllowedDataTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedDataTypeActionPerformed
        addNewUserRemoveAllowedDataType();
    }//GEN-LAST:event_jButtonRemoveAllowedDataTypeActionPerformed

    private void jButtonAddAllowedCameraIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedCameraIdActionPerformed
        addNewUserAddAllowedCameraId();
    }//GEN-LAST:event_jButtonAddAllowedCameraIdActionPerformed

    private void jButtonRemoveAllowedCameraIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedCameraIdActionPerformed
        addNewUserRemoveAllowedCameraId();
    }//GEN-LAST:event_jButtonRemoveAllowedCameraIdActionPerformed

    private void jButtonAddAllowedStaticFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedStaticFileActionPerformed
        addNewUserAddAllowedStaticFile();
    }//GEN-LAST:event_jButtonAddAllowedStaticFileActionPerformed

    private void jButtonRemoveAllowedStaticFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedStaticFileActionPerformed
        addNewUserRemoveAllowedStaticFile();
    }//GEN-LAST:event_jButtonRemoveAllowedStaticFileActionPerformed

    private void jButtonAddUserSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddUserSubmitActionPerformed
        addNewUserSubmit();
    }//GEN-LAST:event_jButtonAddUserSubmitActionPerformed

    private void jButtonAddAllowedDataTypeUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedDataTypeUpdateActionPerformed
        updateUserAddAllowedDataType();
    }//GEN-LAST:event_jButtonAddAllowedDataTypeUpdateActionPerformed

    private void jButtonRemoveAllowedDataTypeUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedDataTypeUpdateActionPerformed
        updateUserRemoveAllowedDataType();
    }//GEN-LAST:event_jButtonRemoveAllowedDataTypeUpdateActionPerformed

    private void jButtonAddAllowedCameraIdUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedCameraIdUpdateActionPerformed
        updateUserAddAllowedCameraId();
    }//GEN-LAST:event_jButtonAddAllowedCameraIdUpdateActionPerformed

    private void jButtonRemoveAllowedCameraIdUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedCameraIdUpdateActionPerformed
        updateUserRemoveAllowedCameraId();
    }//GEN-LAST:event_jButtonRemoveAllowedCameraIdUpdateActionPerformed

    private void jButtonUpdateProfileSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonUpdateProfileSubmitActionPerformed
        updateUserSubmit();
    }//GEN-LAST:event_jButtonUpdateProfileSubmitActionPerformed

    private void jButtonAddAllowedStaticFileUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonAddAllowedStaticFileUpdateActionPerformed
         updateUserAddAllowedStaticFile();
    }//GEN-LAST:event_jButtonAddAllowedStaticFileUpdateActionPerformed

    private void jButtonRemoveAllowedStaticFileUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonRemoveAllowedStaticFileUpdateActionPerformed
        updateUserRemoveAllowedStaticFile();
    }//GEN-LAST:event_jButtonRemoveAllowedStaticFileUpdateActionPerformed

    private void jLabelCheckUserMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabelCheckUserMouseClicked
        updateUserLoadUserProfile();
    }//GEN-LAST:event_jLabelCheckUserMouseClicked

    private void addNewUserAddAllowedDataType() {
        if (!jListDataTypeBlocked.isSelectionEmpty()) {
            Object[] selected = jListDataTypeBlocked.getSelectedValues();
            removeFromListBox(jListDataTypeBlocked, dataTypeBlockedModel, selected);
            addToListBox(jListDataTypeAllowed, dataTypeAllowedModel, selected);
        }
    }

    private void addNewUserRemoveAllowedDataType() {
        if (!jListDataTypeAllowed.isSelectionEmpty()) {
            Object[] selected = jListDataTypeAllowed.getSelectedValues();
            removeFromListBox(jListDataTypeAllowed, dataTypeAllowedModel, selected);
            addToListBox(jListDataTypeBlocked, dataTypeBlockedModel, selected);
        }
    }

    private void addNewUserAddAllowedCameraId() {
        if (!jListCameraIdBlocked.isSelectionEmpty()) {
            Object[] selected = jListCameraIdBlocked.getSelectedValues();
            removeFromListBox(jListCameraIdBlocked, cameraIdBlockedModel, selected);
            addToListBox(jListCameraIdAllowed, cameraIdAllowedModel, selected);
        }
    }

    private void addNewUserRemoveAllowedCameraId() {
        if (!jListCameraIdAllowed.isSelectionEmpty()) {
            Object[] selected = jListCameraIdAllowed.getSelectedValues();
            removeFromListBox(jListCameraIdAllowed, cameraIdAllowedModel, selected);
            addToListBox(jListCameraIdBlocked, cameraIdBlockedModel, selected);
        }
    }

    private void addNewUserAddAllowedStaticFile() {
        if (!jListStaticFileBlocked.isSelectionEmpty()) {
            Object[] selected = jListStaticFileBlocked.getSelectedValues();
            removeFromListBox(jListStaticFileBlocked, staticFileBlockedModel, selected);
            addToListBox(jListStaticFileAllowed, staticFileAllowedModel, selected);
        }
    }

    private void addNewUserRemoveAllowedStaticFile() {
        if (!jListStaticFileAllowed.isSelectionEmpty()) {
            Object[] selected = jListStaticFileAllowed.getSelectedValues();
            removeFromListBox(jListStaticFileAllowed, staticFileAllowedModel, selected);
            addToListBox(jListStaticFileBlocked, staticFileBlockedModel, selected);
        }
    }

    private void addNewUserSubmit(){
        String msg = "";
        if(addNewUserValidateBasicUserInfo()){
            String userName = jTextFieldUserName.getText();
            if(userExist(userName)){
                msg = jTextFieldUserName.getText() +" already exists. Please choose another user name.\n";
                showErrWindow(instance,msg);
            }else{
                String pwd = getEncodedString(jPasswordFieldPwdNew.getPassword());
                String ip = jTextFieldIpAddress.getText();
                int port = getIntFromString(jTextFieldPortNumber.getText());
                Object[] datatype = dataTypeAllowedModel.toArray();
                Object[] cameraid =  cameraIdAllowedModel.toArray();
                Object[] staticfile =  staticFileAllowedModel.toArray();

                String [] datatypes = new String[datatype.length];
                for (int i = 0; i < datatype.length; i++) {
                    datatypes[i] = (String) datatype[i];
                }
                String[] cameraids = new String[cameraid.length];
                for(int i=0;i<cameraid.length;i++){
                    cameraids[i] = (String)cameraid[i];
                }
                String [] staticfiles = new String[staticfile.length];
                for (int i = 0; i < staticfile.length; i++) {
                    staticfiles[i] = (String) staticfile[i];
                }
                dissemUser = new DissemUser(userName, pwd,ip, port,true,datatypes,staticfiles,cameraids);
                if(TimCorbaClient.getInstance().addDissemUser(SERVICE_TYPE, dissemUser)){
                    msg = "New Dissem Push user account is created!";
                    showInfoWindow(instance,msg);
                }else{
                    msg = "Creation of new Dissem Push user account failed due to a fatal error.\n\nPlease check log file for details.\n";
                    showErrWindow(instance,msg);
                }
            }
        }
    }

     private void updateUserAddAllowedDataType() {
        if (!jListDataTypeBlockedUpdate.isSelectionEmpty()) {
            Object[] selected = jListDataTypeBlockedUpdate.getSelectedValues();
            removeFromListBox(jListDataTypeBlockedUpdate, dataTypeBlockedModel_update, selected);
            addToListBox(jListDataTypeAllowedUpdate, dataTypeAllowedModel_update, selected);
        }
    }

    private void updateUserRemoveAllowedDataType() {
        if (!jListDataTypeAllowedUpdate.isSelectionEmpty()) {
            Object[] selected = jListDataTypeAllowedUpdate.getSelectedValues();
            removeFromListBox(jListDataTypeAllowedUpdate, dataTypeAllowedModel_update, selected);
            addToListBox(jListDataTypeBlockedUpdate, dataTypeBlockedModel_update, selected);
        }
    }

    private void updateUserAddAllowedCameraId() {
        if (!jListCameraIdBlockedUpdate.isSelectionEmpty()) {
            Object[] selected = jListCameraIdBlockedUpdate.getSelectedValues();
            removeFromListBox(jListCameraIdBlockedUpdate, cameraIdBlockedModel_update, selected);
            addToListBox(jListCameraIdAllowedUpdate, cameraIdAllowedModel_update, selected);
        }
    }

    private void updateUserRemoveAllowedCameraId() {
        if (!jListCameraIdAllowedUpdate.isSelectionEmpty()) {
            Object[] selected = jListCameraIdAllowedUpdate.getSelectedValues();
            removeFromListBox(jListCameraIdAllowedUpdate, cameraIdAllowedModel_update, selected);
            addToListBox(jListCameraIdBlockedUpdate, cameraIdBlockedModel_update, selected);
        }
    }

    private void updateUserAddAllowedStaticFile() {
        if (!jListStaticFileBlockedUpdate.isSelectionEmpty()) {
            Object[] selected = jListStaticFileBlockedUpdate.getSelectedValues();
            removeFromListBox(jListStaticFileBlockedUpdate, staticFileBlockedModel_update, selected);
            addToListBox(jListStaticFileAllowedUpdate, staticFileAllowedModel_update, selected);
        }
    }

    private void updateUserRemoveAllowedStaticFile() {
        if (!jListStaticFileAllowedUpdate.isSelectionEmpty()) {
            Object[] selected = jListStaticFileAllowedUpdate.getSelectedValues();
            removeFromListBox(jListStaticFileAllowedUpdate, staticFileAllowedModel_update, selected);
            addToListBox(jListStaticFileBlockedUpdate, staticFileBlockedModel_update, selected);
        }
    }

    private void updateUserSubmit() {
        String msg = "";
        if (updateUserValidateBasicUserInfo()) {
            String userName = jTextFieldUserNameUpdate.getText();
            msg = "You are about to update this Dissem user account profile: " + userName +"  \n\n";
            msg = msg+"Are you sure to continue?";
            int res = showComfirmationDialog(instance, msg);
            if (res == JOptionPane.YES_OPTION) {
                String pwd = "";
                if (emptyCharArray(jPasswordFieldPwdNewUpdate.getPassword())) {
                    pwd = getEncodedString(jPasswordFieldPwdNewUpdate.getPassword());
                }
                String ip = jTextFieldIpAddressUpdate.getText();
                int port = getIntFromString(jTextFieldPortNumberUpdate.getText());
                Object[] datatype = dataTypeAllowedModel_update.toArray();
                Object[] cameraid = cameraIdAllowedModel_update.toArray();
                Object[] staticfile = staticFileAllowedModel_update.toArray();

                String[] datatypes = new String[datatype.length];
                for (int i = 0; i < datatype.length; i++) {
                    datatypes[i] = (String) datatype[i];
                }
                String[] cameraids = new String[cameraid.length];
                for (int i = 0; i < cameraid.length; i++) {
                    cameraids[i] = (String) cameraid[i];
                }
                String[] staticfiles = new String[staticfile.length];
                for (int i = 0; i < staticfile.length; i++) {
                    staticfiles[i] = (String) staticfile[i];
                }
                dissemUser = new DissemUser(userName, pwd, ip, port, true, datatypes, staticfiles, cameraids);
                if (TimCorbaClient.getInstance().updateDissemUser(SERVICE_TYPE, dissemUser)) {
                    msg = userName+" user account is updated successfully.";
                    showInfoWindow(instance, msg);
                } else {
                    msg = "Update of Dissem Push user account failed due to a fatal error.\n\nPlease check log file for details.\n";
                    showErrWindow(instance, msg);
                }
                disableAllElementsOnUpdateProfile();
            }
        }
    }

    private boolean addNewUserValidateBasicUserInfo(){
        boolean result = false;
        String msg = "";
        if(jTextFieldUserName.getText()==null){
            msg = "Please enter a user name.\n";
        }else if(jTextFieldUserName.getText().trim().length() < SYSAWPpty.minDissemUserNameLen){
            msg = "Please enter a user name with at least " + SYSAWPpty.minDissemUserNameLen + " chars.";
        }else if(jPasswordFieldPwdNew.getPassword()==null){
            msg = "Please enter a new password.\n";
        }else if(!validatePassword(jPasswordFieldPwdNew.getPassword())){
            msg = "Please enter a new password with at least "+minPwdLen+" chars.";
        }else if(!validatePassword(jPasswordFieldPwdNew.getPassword(),jPasswordFieldPwdReEnter.getPassword())){
            msg = "The two passwords do not match.";
        }else if(jTextFieldIpAddress.getText()==null){
            msg = "Please enter an IP address.\n";
        }else if(!validateIpAddress(jTextFieldIpAddress.getText())){
            msg = "Please enter a valid IP address.\n";
        }else if(jTextFieldPortNumber.getText()==null){
           msg = "Please enter a port number.\n";
        }else if(getIntFromString(jTextFieldPortNumber.getText())<0){
            msg = "Please enter a valid port number.\n";
        }else{
            result = true;
        }
        if(!result){
            showErrWindow(instance,msg);
        }
        return result;
    }

    private boolean updateUserValidateBasicUserInfo(){
        boolean result = true;
        String msg = "";
        if(jTextFieldUserNameUpdate.getText()==null){
            result = false;
            msg = "Please enter a user name.\n";
            disableAllElementsOnUpdateProfile();
        }else if(!jTextFieldUserNameUpdate.getText().trim().equalsIgnoreCase(dissemUser.name)){
            result = false;
            msg = "User name is changed. Please click on Check to reload user's profile.";
            disableAllElementsOnUpdateProfile();
        }else if(!emptyCharArray(jPasswordFieldPwdNewUpdate.getPassword()) || !emptyCharArray(jPasswordFieldPwdReEnterUpdate.getPassword())){
            if(!validatePassword(jPasswordFieldPwdNewUpdate.getPassword())){
                result = false;
                msg = "Please enter a new password with at least "+minPwdLen+" chars.\n\n";
                msg = msg + "Or leave it as blank if you don't want to change it.\n";
            }else if(!validatePassword(jPasswordFieldPwdNewUpdate.getPassword(),jPasswordFieldPwdReEnterUpdate.getPassword())){
                result = false;
                msg = "The two passwords do not match.\n\n";
                msg = msg + "Or leave them as blank if you don't want to change it.\n";
            }
        }else if(jTextFieldIpAddressUpdate.getText()==null){
            result = false;
            msg = "Please enter an IP address.\n";
        }else if(!validateIpAddress(jTextFieldIpAddressUpdate.getText())){
            result = false;
            msg = "Please enter a valid IP address.\n";
        }else if(jTextFieldPortNumberUpdate.getText()==null){
            result = false;
           msg = "Please enter a port number.\n";
        }else if(getIntFromString(jTextFieldPortNumberUpdate.getText())<0){
            result = false;
            msg = "Please enter a valid port number.\n";
        }
        if(!result){
            showErrWindow(instance,msg);
        }
        return result;
    }

    private void updateUserLoadUserProfile(){
        if(jTextFieldUserNameUpdate.getText()==null || jTextFieldUserNameUpdate.getText().trim().isEmpty()){
            showErrWindow(instance,"Please enter a user name.");
            disableAllElementsOnUpdateProfile();
        }else{
            String userName = jTextFieldUserNameUpdate.getText().trim();
            if(!userExist(userName)){
                showInfoWindow(instance,"No such user found in Dissem DB.");
                disableAllElementsOnUpdateProfile();
            }else{
                enableAllElementsOnUpdateProfile();
                updateUserInitUserProfile(userName);
            }
        }
    }

    private void updateUserInitUserProfile(String userName) {

        clearListModelUpdate();

        dissemUser = TimCorbaClient.getInstance().getDissemUser(SERVICE_TYPE, userName);
        if(dissemUser != null) {
            jTextFieldIpAddressUpdate.setText(dissemUser.ipAddress);
            jTextFieldPortNumberUpdate.setText(dissemUser.portNumber + "");

            addToListBox(jListDataTypeBlockedUpdate, dataTypeBlockedModel_update, dataTypesAll);
            addToListBox(jListCameraIdBlockedUpdate, cameraIdBlockedModel_update, cameraIdsAll);
            addToListBox(jListStaticFileBlockedUpdate, staticFileBlockedModel_update, staticFilesAll);

            Object[] objCameraId = convertToObjects(dissemUser.cameraIDs);

            addToListBox(jListDataTypeAllowedUpdate, dataTypeAllowedModel_update, dissemUser.dataTypes);
            addToListBox(jListCameraIdAllowedUpdate, cameraIdAllowedModel_update, objCameraId);
            addToListBox(jListStaticFileAllowedUpdate, staticFileAllowedModel_update, dissemUser.staticFiles);

            removeFromListBox(jListDataTypeBlockedUpdate, dataTypeBlockedModel_update, dissemUser.dataTypes);
            removeFromListBox(jListCameraIdBlockedUpdate, cameraIdBlockedModel_update, objCameraId);
            removeFromListBox(jListStaticFileBlockedUpdate, staticFileBlockedModel_update, dissemUser.staticFiles);
        } else {
            showInfoWindow(instance, "Unable to load user in Dissem DB.");
            disableAllElementsOnUpdateProfile();
        }
    }

    private boolean validatePassword(char[] pwd){
        String str = new String(pwd);
        str = str.trim();
        return str.length()>=minPwdLen;
    }

    private boolean emptyCharArray(char[] c){
        if(c==null) return true;
        String str = new String(c);
        str = str.trim();
        return str.isEmpty();
    }

    private boolean validatePassword(char[] pwd1, char[] pwd2){
        String str1 = new String(pwd1);
        String str2 = new String(pwd2);
        return str1.equals(str2);
    }

    private boolean validateIpAddress(String ip) {
        if (ip == null) {
            return false;
        }else{
            StringTokenizer st = new StringTokenizer(ip.trim(),".");
            if(st.countTokens()!=4){
                return false;
            }else{
                while(st.hasMoreTokens()){
                    String tmpStr = st.nextToken();
                    if(getIntFromString(tmpStr)<0){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private int getIntFromString(String str){
        int result = -1;
        try{
            result = Integer.parseInt(str.trim());
        }catch(Exception e){

        }finally{
            return result;
        }
    }



    private String getEncodedString(char[] pwd) {
        String result = null;
        try {
            md = MessageDigest.getInstance(algorithm);
            byte bytes[] = md.digest((new String(pwd)).getBytes());
            StringBuilder ret = new StringBuilder(bytes.length << 1);
            for (int i = 0; i < bytes.length; i++) {
                ret.append(Character.forDigit((bytes[i] >> 4) & 0xf, 16));
                ret.append(Character.forDigit(bytes[i] & 0xf, 16));
            }
            result = ret.toString().toUpperCase();
        } catch (NoSuchAlgorithmException ex) {
            LOG.error("Error while generate encoding string. Algorithm:" + algorithm + "\nError:" + ex.getMessage());
        } finally {
            return result;
        }
    }

    private Object[] convertToObjects(String[] tmpInt) {
        Object[] obj = new Object[tmpInt.length];
        for (int i = 0; i < tmpInt.length; i++) {
            obj[i] = new String(tmpInt[i]);
        }
        return obj;
    }

    private boolean userExist(String userName) {
        if (dissemUser == null) {
            dissemUser = TimCorbaClient.getInstance().getDissemUser(SERVICE_TYPE, userName);
        }else if(!dissemUser.name.equalsIgnoreCase(userName)){
            dissemUser = TimCorbaClient.getInstance().getDissemUser(SERVICE_TYPE, userName);
        }
        if (dissemUser == null) {
            return false;
        }
        return true;
    }

    private void enableAllElementsOnUpdateProfile(){
        jPasswordFieldPwdNewUpdate.setEditable(true);
        jPasswordFieldPwdReEnterUpdate.setEditable(true);
        jTextFieldIpAddressUpdate.setEditable(true);
        jTextFieldPortNumberUpdate.setEditable(true);
        jButtonUpdateProfileSubmit.setEnabled(true);
        jButtonAddAllowedDataTypeUpdate.setEnabled(true);
        jButtonRemoveAllowedDataTypeUpdate.setEnabled(true);
        jButtonAddAllowedCameraIdUpdate.setEnabled(true);
        jButtonRemoveAllowedCameraIdUpdate.setEnabled(true);
        jButtonAddAllowedStaticFileUpdate.setEnabled(true);
        jButtonRemoveAllowedStaticFileUpdate.setEnabled(true);
    }

    private void disableAllElementsOnUpdateProfile(){
        jPasswordFieldPwdNewUpdate.setEditable(false);
        jPasswordFieldPwdReEnterUpdate.setEditable(false);
        jTextFieldIpAddressUpdate.setEditable(false);
        jTextFieldPortNumberUpdate.setEditable(false);
        jButtonUpdateProfileSubmit.setEnabled(false);
        jButtonAddAllowedDataTypeUpdate.setEnabled(false);
        jButtonRemoveAllowedDataTypeUpdate.setEnabled(false);
        jButtonAddAllowedCameraIdUpdate.setEnabled(false);
        jButtonRemoveAllowedCameraIdUpdate.setEnabled(false);
        jButtonAddAllowedStaticFileUpdate.setEnabled(false);
        jButtonRemoveAllowedStaticFileUpdate.setEnabled(false);
        jPasswordFieldPwdNewUpdate.setText("");
        jPasswordFieldPwdReEnterUpdate.setText("");
        jTextFieldIpAddressUpdate.setText("");
        jTextFieldPortNumberUpdate.setText("");
    }

    private void clearListModelNewUser(){
        dataTypeAllowedModel.clear();
        dataTypeBlockedModel.clear();
        cameraIdAllowedModel.clear();
        cameraIdBlockedModel.clear();
        staticFileAllowedModel.clear();
        staticFileBlockedModel.clear();
    }

    private void clearListModelUpdate() {
        dataTypeBlockedModel_update.clear();
        dataTypeAllowedModel_update.clear();
        cameraIdBlockedModel_update.clear();
        cameraIdAllowedModel_update.clear();
        staticFileBlockedModel_update.clear();
        staticFileAllowedModel_update.clear();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonAddAllowedCameraId;
    private javax.swing.JButton jButtonAddAllowedCameraIdUpdate;
    private javax.swing.JButton jButtonAddAllowedDataType;
    private javax.swing.JButton jButtonAddAllowedDataTypeUpdate;
    private javax.swing.JButton jButtonAddAllowedStaticFile;
    private javax.swing.JButton jButtonAddAllowedStaticFileUpdate;
    private javax.swing.JButton jButtonAddUserSubmit;
    private javax.swing.JButton jButtonRemoveAllowedCameraId;
    private javax.swing.JButton jButtonRemoveAllowedCameraIdUpdate;
    private javax.swing.JButton jButtonRemoveAllowedDataType;
    private javax.swing.JButton jButtonRemoveAllowedDataTypeUpdate;
    private javax.swing.JButton jButtonRemoveAllowedStaticFile;
    private javax.swing.JButton jButtonRemoveAllowedStaticFileUpdate;
    private javax.swing.JButton jButtonUpdateProfileSubmit;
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
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabelCheckUser;
    private javax.swing.JList jListCameraIdAllowed;
    private javax.swing.JList jListCameraIdAllowedUpdate;
    private javax.swing.JList jListCameraIdBlocked;
    private javax.swing.JList jListCameraIdBlockedUpdate;
    private javax.swing.JList jListDataTypeAllowed;
    private javax.swing.JList jListDataTypeAllowedUpdate;
    private javax.swing.JList jListDataTypeBlocked;
    private javax.swing.JList jListDataTypeBlockedUpdate;
    private javax.swing.JList jListStaticFileAllowed;
    private javax.swing.JList jListStaticFileAllowedUpdate;
    private javax.swing.JList jListStaticFileBlocked;
    private javax.swing.JList jListStaticFileBlockedUpdate;
    private javax.swing.JPanel jPanelBasicInfo;
    private javax.swing.JPanel jPanelBasicInfoUpdate;
    private javax.swing.JPanel jPanelCemaraId;
    private javax.swing.JPanel jPanelCemaraIdUpdate;
    private javax.swing.JPanel jPanelDataType;
    private javax.swing.JPanel jPanelDataTypeUpdate;
    private javax.swing.JPanel jPanelNewUser;
    private javax.swing.JPanel jPanelStaticFile;
    private javax.swing.JPanel jPanelStaticFileUpdate;
    private javax.swing.JPanel jPanelUpdateUser;
    private javax.swing.JPasswordField jPasswordFieldPwdNew;
    private javax.swing.JPasswordField jPasswordFieldPwdNewUpdate;
    private javax.swing.JPasswordField jPasswordFieldPwdReEnter;
    private javax.swing.JPasswordField jPasswordFieldPwdReEnterUpdate;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextFieldIpAddress;
    private javax.swing.JTextField jTextFieldIpAddressUpdate;
    private javax.swing.JTextField jTextFieldPortNumber;
    private javax.swing.JTextField jTextFieldPortNumberUpdate;
    private javax.swing.JTextField jTextFieldUserName;
    private javax.swing.JTextField jTextFieldUserNameUpdate;
    // End of variables declaration//GEN-END:variables
}
