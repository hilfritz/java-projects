package itransport.oim.intf.ts.gui;

import java.awt.AWTEvent;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * <p>Title: GUIMainFrame</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>GUIMainFrame: main frame object for TS Intf user interface</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed ITTSMainFrame to GUIMainFrame
 * 1.1        20050920  TMY       Added description to class
 */

public class GUIMainFrame
    extends JFrame {
    JPanel contentPane;
    GridLayout gridLayout1 = new GridLayout();
    JPanel jPanelAction = new JPanel();
    JPanel jPanelMethod = new JPanel();
    JButton jButtonRefresh = new JButton();
    JButton jButtonUpdate = new JButton();
    JButton jButtonClose = new JButton();
    JScrollPane jScrollPaneTable = new JScrollPane();
    TitledBorder titledBorder1;
    Border border7;
    JTable jTableResult = new JTable();
    Border border8;
    JLabel jLabel1 = new JLabel();
    JTextField jTextSearch = new JTextField();
    GridBagLayout gridBagLayout1 = new GridBagLayout();
    JButton jButtonSearch = new JButton();
    private final static GUIBAO _bao = GUIUtil.getGUIBAO();

    //Construct the frame
    public GUIMainFrame() {
        enableEvents(AWTEvent.WINDOW_EVENT_MASK);
        try {
            jbInit();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Component initialization
    private void jbInit() throws Exception {
        contentPane = (JPanel)this.getContentPane();
        titledBorder1 = new TitledBorder(BorderFactory.createEmptyBorder(), "");
        border7 = BorderFactory.createCompoundBorder(new TitledBorder(BorderFactory.
            createEtchedBorder(Color.white, new Color(165, 163, 151)), "Query Result"),
            BorderFactory.createEmptyBorder(6, 6, 6, 6));
        border8 = BorderFactory.createEtchedBorder(Color.white, new Color(178, 178, 178));

        contentPane.setLayout(gridLayout1);
        //this.setSize(new Dimension(400, 300));
        this.setLocale(java.util.Locale.getDefault());
        this.setResizable(false);
        this.setSize(new Dimension(700, 500));
        this.setTitle("ITransport Set Avalanche Controller");
        jPanelAction.setBorder(titledBorder1);
        jPanelAction.setMaximumSize(new Dimension(1343, 398));
        jPanelAction.setMinimumSize(new Dimension(1343, 398));
        jPanelMethod.setAlignmentX( (float) 0.5);
        jPanelMethod.setBorder(null);

        //initialize table
        /*java.util.List list = new ArrayList();
             jTableResult.setModel(new MyDataTableModel(list, jButtonUpdate));*/
        Dimension dimension = new Dimension(660, 60);
        jPanelMethod.setMinimumSize(dimension);
        jPanelMethod.setPreferredSize(dimension);
        jPanelMethod.setToolTipText("");
        jPanelMethod.setLayout(gridBagLayout1);

        Dimension dimen = new Dimension(660, 380);
        jScrollPaneTable.setMinimumSize(dimen);
        jScrollPaneTable.setPreferredSize(dimen);

        Dimension tableDimension = new Dimension(660, 340);
        jTableResult.setMinimumSize(tableDimension);
        jTableResult.setPreferredSize(tableDimension);

        jTextSearch.setPreferredSize(new Dimension(100, 15));
        jButtonRefresh.setFont(new java.awt.Font("Dialog", 2, 11));
        jButtonRefresh.setText("REFRESH");
        jButtonRefresh.setLocation(new Point(50, 26));
        jButtonRefresh.addActionListener(new ITTSMainFrame_jButtonRefresh_actionAdapter(this));

        jButtonUpdate.setFont(new java.awt.Font("Dialog", 2, 11));
        jButtonUpdate.setText("UPDATE");
        jButtonUpdate.addActionListener(new ITTSMainFrame_jButtonUpdate_actionAdapter(this));
        jButtonUpdate.setLocation(new Point(150, 26));
        jButtonUpdate.setEnabled(false); // disable update button when initializing

        jButtonClose.setFont(new java.awt.Font("Dialog", 2, 11));
        jButtonClose.setText("CLOSE");
        jButtonClose.addActionListener(new ITTSMainFrame_jButtonClose_actionAdapter(this));
        jButtonClose.setLocation(new Point(250, 26));

        jScrollPaneTable.setFont(new java.awt.Font("Dialog", 0, 11));
        jScrollPaneTable.setAutoscrolls(false);
        jScrollPaneTable.setBorder(border7);
        jTableResult.setBorder(border8);
        jLabel1.setFont(new java.awt.Font("Dialog", 2, 11));
        jLabel1.setText("ParaID :");
        jTextSearch.setText("");
        jButtonSearch.setFont(new java.awt.Font("Dialog", 2, 11));
        jButtonSearch.setFocusPainted(true);
        jButtonSearch.setText("FILTER");
        jButtonSearch.addActionListener(new ITTSMainFrame_jButtonSearch_actionAdapter(this));
        contentPane.add(jPanelAction, null);
        jPanelMethod.add(jLabel1, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(0, 10, 0, 11), 3, 0));
        jPanelMethod.add(jTextSearch, new GridBagConstraints(1, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.WEST, GridBagConstraints.NONE, new Insets(0, 5, 0, 11), 132, -1));
        jPanelMethod.add(jButtonUpdate, new GridBagConstraints(3, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(3, 48, 5, 5), 16, 4));
        jPanelAction.add(jPanelMethod, null);
        jPanelMethod.add(jButtonClose, new GridBagConstraints(5, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(2, 8, 6, 46), 16, 4));
        jPanelMethod.add(jButtonRefresh, new GridBagConstraints(4, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.NORTHEAST, GridBagConstraints.NONE, new Insets(2, 11, 6, 1), 0, 4));
        jPanelMethod.add(jButtonSearch, new GridBagConstraints(2, 0, 1, 1, 0.0, 0.0
            , GridBagConstraints.EAST, GridBagConstraints.NONE, new Insets(0, 4, 0, 0), 5, 3));
        jPanelAction.add(jScrollPaneTable, null);
        jScrollPaneTable.getViewport().add(jTableResult, null);
        //initialize table content, retrieve all data from database
        _bao.refresh(null, jTableResult, jButtonUpdate, this);
    }

    //Overridden so we can exit when window is closed
    protected void processWindowEvent(WindowEvent e) {
        super.processWindowEvent(e);
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            System.exit(0);
        }
    }

    void jButtonRefresh_actionPerformed(ActionEvent e) {
        String criteria = jTextSearch.getText();
        _bao.refresh(criteria, jTableResult, jButtonUpdate, this);
    }

    void jButtonUpdate_actionPerformed(ActionEvent e) {
        try {
            jButtonUpdate.setEnabled(false); // disable button
            if (_bao.update(jTableResult)) {
                this.popup(GUIUtil.SUCCESS_CODE);
            }
            else {
                this.popup(GUIUtil.FAIL_CODE);
            }
        }
        catch (Exception ex) {
            //clear changed record map
            GUITableModelFilterStatus model = (GUITableModelFilterStatus) jTableResult.getModel();
            Map map = model.getChanged();
            map.clear();

            int flag = GUIUtil.COMMON_ERR_CODE;
            if (ex instanceof org.omg.CORBA.OBJECT_NOT_EXIST) {
                flag = GUIUtil.CORBA_ERR_CODE;
            }
            if (ex instanceof SQLException) {
                flag = GUIUtil.SQL_ERR_CODE;

            }
            this.popup(flag);
        }
        finally {
            //refresh the table content
            _bao.refresh(jTextSearch.getText(), jTableResult, jButtonUpdate, this);
        }
    }

    void jButtonClose_actionPerformed(ActionEvent e) {
        System.exit(0);
    }

    void jButtonSearch_actionPerformed(ActionEvent e) {
        String criteria = jTextSearch.getText();
        _bao.search(criteria, jTableResult, jButtonUpdate, this);
    }

    void popup(int flag) {
        GUIWarnMessageDlg messageDlg = new GUIWarnMessageDlg();
        //message displayed selection
        switch (flag) {
            case GUIUtil.CORBA_ERR_CODE:
                messageDlg.labelMsg1.setText("CORBA connection error.");
                messageDlg.labelMsg2.setText("Try again later.");
                break;
            case GUIUtil.SQL_ERR_CODE:
                messageDlg.labelMsg1.setText("Database error.");
                messageDlg.labelMsg2.setText("Try again later.");
                break;
            case GUIUtil.COMMON_ERR_CODE:
                messageDlg.labelMsg1.setText("Runtime error.");
                messageDlg.labelMsg2.setText("Try again later.");
                break;
            case GUIUtil.SUCCESS_CODE:
                messageDlg.labelMsg1.setText("Update Successful");
                break;
            case GUIUtil.FAIL_CODE:
                messageDlg.labelMsg1.setText("Update Failure");
                break;
            case GUIUtil.INVALID_VALUE_CODE:
                messageDlg.labelMsg1.setText("Invalid Param Value entered.");
                messageDlg.labelMsg2.setText("Param Value must be " +
                                            GUIUtil.ATTRIBUTE_CODE_NONFILTER + " or " +
                                            GUIUtil.ATTRIBUTE_CODE_FILTER);
                break;
            default:
                break;
        }

        Dimension dlgSize = messageDlg.getPreferredSize();
        Dimension frmSize = getSize();
        Point loc = getLocation();
        messageDlg.setLocation((frmSize.width - dlgSize.width) / 2 + loc.x,
                               (frmSize.height - dlgSize.height) / 2 + loc.y);
        messageDlg.setModal(true);
        messageDlg.pack();
        //messageDlg.setSize(200, 135);
        messageDlg.show();
    }
}

class ITTSMainFrame_jButtonRefresh_actionAdapter
    implements java.awt.event.ActionListener {
    GUIMainFrame adaptee;

    ITTSMainFrame_jButtonRefresh_actionAdapter(GUIMainFrame adaptee) {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e) {
        adaptee.jButtonRefresh_actionPerformed(e);
    }
}

class ITTSMainFrame_jButtonUpdate_actionAdapter
    implements java.awt.event.ActionListener {
    GUIMainFrame adaptee;

    ITTSMainFrame_jButtonUpdate_actionAdapter(GUIMainFrame adaptee) {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e) {
        adaptee.jButtonUpdate_actionPerformed(e);
    }
}

class ITTSMainFrame_jButtonClose_actionAdapter
    implements java.awt.event.ActionListener {
    GUIMainFrame adaptee;

    ITTSMainFrame_jButtonClose_actionAdapter(GUIMainFrame adaptee) {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e) {
        adaptee.jButtonClose_actionPerformed(e);
    }
}

class ITTSMainFrame_jButtonSearch_actionAdapter
    implements java.awt.event.ActionListener {
    GUIMainFrame adaptee;

    ITTSMainFrame_jButtonSearch_actionAdapter(GUIMainFrame adaptee) {
        this.adaptee = adaptee;
    }

    public void actionPerformed(ActionEvent e) {
        adaptee.jButtonSearch_actionPerformed(e);
    }
}