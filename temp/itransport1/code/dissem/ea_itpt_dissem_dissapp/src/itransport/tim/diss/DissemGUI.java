// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:26 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   DissemGUI.java

package itransport.tim.diss;

import com.borland.jbcl.layout.BoxLayout2;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.border.TitledBorder;

// Referenced classes of package itransport.tim.diss:
//            DissemGUI_mMenuFileExit__actionAdapter

public class DissemGUI extends JFrame
{

    private JMenuBar mDissemGUIMenu_Bar_;
    private JMenu mDissemGUIMenu_;
    private JMenuItem mMenuFileExit_;
    private JPanel mTopPanel_;
    private GridLayout mTopGridLayout;
    private TitledBorder mIncomingMonitorBorder_;
    private JPanel mIncomingMonitorPanel_;
    private BoxLayout2 mIncomingBoxLayout_;
    private FlowLayout mDescriptionFlowLayout_;
    private JPanel mDescriptionPanel_;
    private JLabel mDateLabel_;
    private JLabel mRecordLabel_;
    private JPanel mIncomingICPanel_;
    private JLabel mIncomingICLabel_;
    static JTextField incomingICDate = new JTextField();
    static JTextField incomingnIC = new JTextField();
    private JPanel mIncomingPRPanel_;
    private JLabel mIncomingPRLabel_;
    static JTextField incomingPRDate = new JTextField();
    static JTextField incomingnPR = new JTextField();
    private JPanel mIncomingROPanel_;
    private JLabel mIncomingROLabel_;
    static JTextField incomingRODate = new JTextField();
    static JTextField incomingnRO = new JTextField();
    private JPanel mIncomingTAPanel_;
    private JLabel mIncomingTALabel_;
    static JTextField incomingTADate = new JTextField();
    static JTextField incomingnTA = new JTextField();
    private JPanel mIncomingTDPanel_;
    private JLabel mIncomingTDLabel_;
    static JTextField incomingTDDate = new JTextField();
    static JTextField incomingnTD = new JTextField();
    private JPanel mIncomingVMPanel_;
    private JLabel mIncomingVMLabel_;
    static JTextField incomingVMDate = new JTextField();
    static JTextField incomingnVM = new JTextField();
    private TitledBorder mDBMonitorBorder_;
    private BoxLayout2 mStoringBoxLayout_;
    private JPanel mStoringMonitorPanel_;
    private FlowLayout mDBDescriptionFlowLayout_;
    private JPanel mStoringDescriptionPanel_;
    private JLabel mStoringRecordLabel_;
    private JLabel mStoringDateLabel_;
    private JPanel mStoringICPanel_;
    private JLabel mStoringICLabel_;
    static JTextField StoringnIC = new JTextField();
    static JTextField StoringICDate = new JTextField();
    private JPanel mStoringPRPanel_;
    private JLabel mStoringPRLabel_;
    static JTextField StoringPRDate = new JTextField();
    static JTextField StoringnPR = new JTextField();
    private JPanel mStoringROPanel_;
    private JLabel mStoringROLabel_;
    static JTextField StoringnRO = new JTextField();
    static JTextField StoringRODate = new JTextField();
    private JPanel mStoringTAPanel_;
    private JLabel mStoringTALabel_;
    static JTextField StoringnTA = new JTextField();
    static JTextField StoringTADate = new JTextField();
    private JPanel mStoringTDPanel_;
    private JLabel mStoringTDLabel_;
    static JTextField StoringnTD = new JTextField();
    static JTextField StoringTDDate = new JTextField();
    private JPanel mStoringVMPanel_;
    private JLabel mStoringVMLabel_;
    static JTextField StoringnVM = new JTextField();
    static JTextField StoringVMDate = new JTextField();
    private JPanel mCenterPanel_;
    private TitledBorder mClearanceBorder_;
    private JPanel mClearanceMonitorPanel_;
    private BoxLayout2 mClearanceBoxLayout_;
    private JPanel mRightClearanceMonitorPanel_;
    private JPanel mLeftClearanceMonitorPanel_;
    private BoxLayout2 mLeftClearanceBoxLayout;
    private BoxLayout2 mRightClearanceBoxLayout;
    private JPanel mNextClearancePanel_;
    private JLabel mNextClearanceLabel_;
    static JTextField nextClearance = new JTextField();
    private JPanel mLastClearancePanel_;
    private JLabel mLastClearanceLabel;
    static JTextField lastClearance = new JTextField();
    private JPanel mnIncidentPanel_;
    private JLabel mnIncidentLabel_;
    static JTextField nICDeleted = new JTextField();
    private JPanel nTrafficPanel_;
    private JLabel nTrafficLabel_;
    static JTextField nTDDeleted = new JTextField();
    private JPanel mnTechnicalPanel_;
    private JLabel mnTechnicalLabel_;
    static JTextField nTADeleted = new JTextField();
    private JPanel mnVMSMsgPanel_;
    private JLabel mnVMSMsgLabel_;
    static JTextField nVMDeleted = new JTextField();
    private TitledBorder mRedAlertBorder_;
    private BoxLayout2 mRedAlertBoxLayout_;
    private JPanel mRedAlertMonitorPanel_;
    private JPanel mRedAlertExpiredMonitorPanel_;
    private BoxLayout2 mRedAlertExpiredBoxLayout_;
    private JPanel mRedAlertExpiredPanel_;
    private JLabel mRedAlertExpiredLabel_;
    static JTextField redAlertExpiredTime = new JTextField();
    private BoxLayout2 mRedAlertNextActiveBoxLayout_;
    private JPanel mRedAlertNextActiveMonitorPanel_;
    private JPanel mRedAlertNextActivePanel_;
    private JLabel mRedAlertNextActiveLabel_;
    static JTextField redAlertNextActiveTime = new JTextField();
    private JPanel mBottomPanel_;
    private TitledBorder mKPEMonitorBorder_;
    private JPanel mKPEMonitorPanel_;
    private BoxLayout2 mKPEMonitorBoxLayout_;
    private JPanel mRightKPEMonitorPanel_;
    private JPanel mLeftKPEMonitorPanel_;
    private BoxLayout2 mLeftKPEMonitorBoxLayout;
    private BoxLayout2 mRightKPEMonitorBoxLayout;
    private JPanel mKPETimePanel_;
    private JLabel mKPETimeLabel_;
    static JTextField KPETime = new JTextField();
    private JPanel mKPEStatusPanel_;
    private JLabel mKPEStatusLabel_;
    static JTextField KPEStatus = new JTextField();
    private JPanel mKPEDeleteTimePanel_;
    private JLabel mKPEDeleteTimeLabel_;
    static JTextField KPEDeleteTime = new JTextField();
    private JPanel mKPERecordPanel_;
    private JLabel mKPERecordLabel_;
    static JTextField KPERecord = new JTextField();
    private JPanel mIncomingPGPanel_;
    private JLabel mIncomingPGLabel_;
    static JTextField incomingPGDate = new JTextField();
    static JTextField incomingnPG = new JTextField();
    private JPanel mStoringPGPanel_;
    private JLabel mStoringPGLabel_;
    static JTextField StoringnPG = new JTextField();
    static JTextField StoringPGDate = new JTextField();
    private JPanel mnPGSPanel_;
    private JLabel mnPGSLabel_;
    static JTextField nPGDeleted = new JTextField();
    
    private JPanel mIncomingTTEaPanel_;
    private JLabel mIncomingTTEaLabel_;
    static JTextField incomingTTEaDate = new JTextField();
    static JTextField incomingnTTEa = new JTextField();
    private JPanel mStoringTTEaPanel_;
    private JLabel mStoringTTEaLabel_;
    static JTextField StoringnTTEa = new JTextField();
    static JTextField StoringTTEaDate = new JTextField();

    public DissemGUI()
    {
        mDissemGUIMenu_Bar_ = new JMenuBar();
        mDissemGUIMenu_ = new JMenu();
        mMenuFileExit_ = new JMenuItem();
        mTopPanel_ = new JPanel();
        mTopGridLayout = new GridLayout();
        mIncomingMonitorPanel_ = new JPanel();
        mIncomingBoxLayout_ = new BoxLayout2();
        mDescriptionFlowLayout_ = new FlowLayout();
        mDescriptionPanel_ = new JPanel();
        mDateLabel_ = new JLabel();
        mRecordLabel_ = new JLabel();
        mIncomingICPanel_ = new JPanel();
        mIncomingICLabel_ = new JLabel();
        mIncomingPRPanel_ = new JPanel();
        mIncomingPRLabel_ = new JLabel();
        mIncomingROPanel_ = new JPanel();
        mIncomingROLabel_ = new JLabel();
        mIncomingTAPanel_ = new JPanel();
        mIncomingTALabel_ = new JLabel();
        mIncomingTDPanel_ = new JPanel();
        mIncomingTDLabel_ = new JLabel();
        mIncomingVMPanel_ = new JPanel();
        mIncomingVMLabel_ = new JLabel();
        mStoringBoxLayout_ = new BoxLayout2();
        mStoringMonitorPanel_ = new JPanel();
        mDBDescriptionFlowLayout_ = new FlowLayout();
        mStoringDescriptionPanel_ = new JPanel();
        mStoringRecordLabel_ = new JLabel();
        mStoringDateLabel_ = new JLabel();
        mStoringICPanel_ = new JPanel();
        mStoringICLabel_ = new JLabel();
        mStoringPRPanel_ = new JPanel();
        mStoringPRLabel_ = new JLabel();
        mStoringROPanel_ = new JPanel();
        mStoringROLabel_ = new JLabel();
        mStoringTAPanel_ = new JPanel();
        mStoringTALabel_ = new JLabel();
        mStoringTDPanel_ = new JPanel();
        mStoringTDLabel_ = new JLabel();
        mStoringVMPanel_ = new JPanel();
        mStoringVMLabel_ = new JLabel();
        mCenterPanel_ = new JPanel();
        mClearanceMonitorPanel_ = new JPanel();
        mClearanceBoxLayout_ = new BoxLayout2();
        mRightClearanceMonitorPanel_ = new JPanel();
        mLeftClearanceMonitorPanel_ = new JPanel();
        mLeftClearanceBoxLayout = new BoxLayout2();
        mRightClearanceBoxLayout = new BoxLayout2();
        mNextClearancePanel_ = new JPanel();
        mNextClearanceLabel_ = new JLabel();
        mLastClearancePanel_ = new JPanel();
        mLastClearanceLabel = new JLabel();
        mnIncidentPanel_ = new JPanel();
        mnIncidentLabel_ = new JLabel();
        nTrafficPanel_ = new JPanel();
        nTrafficLabel_ = new JLabel();
        mnTechnicalPanel_ = new JPanel();
        mnTechnicalLabel_ = new JLabel();
        mnVMSMsgPanel_ = new JPanel();
        mnVMSMsgLabel_ = new JLabel();
        mRedAlertBoxLayout_ = new BoxLayout2();
        mRedAlertMonitorPanel_ = new JPanel();
        mRedAlertExpiredMonitorPanel_ = new JPanel();
        mRedAlertExpiredBoxLayout_ = new BoxLayout2();
        mRedAlertExpiredPanel_ = new JPanel();
        mRedAlertExpiredLabel_ = new JLabel();
        mRedAlertNextActiveBoxLayout_ = new BoxLayout2();
        mRedAlertNextActiveMonitorPanel_ = new JPanel();
        mRedAlertNextActivePanel_ = new JPanel();
        mRedAlertNextActiveLabel_ = new JLabel();
        mBottomPanel_ = new JPanel();
        mKPEMonitorPanel_ = new JPanel();
        mKPEMonitorBoxLayout_ = new BoxLayout2();
        mRightKPEMonitorPanel_ = new JPanel();
        mLeftKPEMonitorPanel_ = new JPanel();
        mLeftKPEMonitorBoxLayout = new BoxLayout2();
        mRightKPEMonitorBoxLayout = new BoxLayout2();
        mKPETimePanel_ = new JPanel();
        mKPETimeLabel_ = new JLabel();
        mKPEStatusPanel_ = new JPanel();
        mKPEStatusLabel_ = new JLabel();
        mKPEDeleteTimePanel_ = new JPanel();
        mKPEDeleteTimeLabel_ = new JLabel();
        mKPERecordPanel_ = new JPanel();
        mKPERecordLabel_ = new JLabel();
        mIncomingPGPanel_ = new JPanel();
        mIncomingPGLabel_ = new JLabel();
        mStoringPGPanel_ = new JPanel();
        mStoringPGLabel_ = new JLabel();
        mnPGSPanel_ = new JPanel();
        mnPGSLabel_ = new JLabel();
        
        mIncomingTTEaPanel_ = new JPanel();
        mIncomingTTEaLabel_ = new JLabel();
        mStoringTTEaPanel_ = new JPanel();
        mStoringTTEaLabel_ = new JLabel();

        try
        {
            jbInit();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }

    private void jbInit()
        throws Exception
    {
        mDissemGUIMenu_.setText("File");
        mBottomPanel_.setMaximumSize(new Dimension(32779, 0x30016));
        mBottomPanel_.setRequestFocusEnabled(true);
        mLeftKPEMonitorPanel_.setPreferredSize(new Dimension(235, 50));
        mKPETimePanel_.setMinimumSize(new Dimension(284, 31));
        mDissemGUIMenu_.add(mMenuFileExit_);
        mDissemGUIMenu_Bar_.add(mDissemGUIMenu_);
        mMenuFileExit_.setText("Exit");
        mMenuFileExit_.addActionListener(new DissemGUI_mMenuFileExit__actionAdapter(this));
        //mTopPanel_.setPreferredSize(new Dimension(760, 275));
        mTopPanel_.setPreferredSize(new Dimension(760, 305));
        mTopPanel_.setLayout(mTopGridLayout);
        mIncomingMonitorBorder_ = new TitledBorder("");
        mIncomingMonitorBorder_.setTitle("Incoming Information");
        mIncomingMonitorBorder_.setBorder(BorderFactory.createRaisedBevelBorder());
        mIncomingBoxLayout_.setAxis(1);
        mDateLabel_.setForeground(Color.darkGray);
        mDateLabel_.setMaximumSize(new Dimension(120, 17));
        mDateLabel_.setMinimumSize(new Dimension(120, 17));
        mDateLabel_.setPreferredSize(new Dimension(120, 17));
        mDateLabel_.setText("Date/Time");
        mRecordLabel_.setForeground(Color.darkGray);
        mRecordLabel_.setPreferredSize(new Dimension(60, 17));
        mRecordLabel_.setText("Records");
        mDescriptionPanel_.add(mDateLabel_, null);
        mDescriptionPanel_.add(mRecordLabel_, null);
        mDescriptionPanel_.setPreferredSize(new Dimension(235, 31));
        mDescriptionPanel_.setLayout(mDescriptionFlowLayout_);
        mDescriptionFlowLayout_.setAlignment(2);
        mIncomingMonitorPanel_.setLayout(mIncomingBoxLayout_);
        mIncomingMonitorPanel_.setBorder(mIncomingMonitorBorder_);
        mIncomingMonitorPanel_.setDebugGraphicsOptions(0);
        mIncomingMonitorPanel_.setMinimumSize(new Dimension(287, 214));
        //mIncomingMonitorPanel_.setPreferredSize(new Dimension(280, 275));
        mIncomingMonitorPanel_.setPreferredSize(new Dimension(280, 305));
        mIncomingMonitorPanel_.add(mDescriptionPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingICPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingPRPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingROPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingTAPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingTDPanel_, null);
        
        mIncomingMonitorPanel_.add(mIncomingTTEaPanel_, null);
        
        mIncomingMonitorPanel_.add(mIncomingVMPanel_, null);
        mIncomingMonitorPanel_.add(mIncomingPGPanel_, null);
        mIncomingMonitorPanel_.add(Box.createVerticalStrut(20));
        mIncomingMonitorPanel_.setMaximumSize(new Dimension(32779, 0x30016));
        mIncomingICLabel_.setForeground(Color.darkGray);
        mIncomingICLabel_.setMaximumSize(new Dimension(120, 17));
        mIncomingICLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingICLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingICLabel_.setText("Incident");
        incomingICDate.setBackground(Color.white);
        incomingICDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingICDate.setMaximumSize(new Dimension(140, 21));
        incomingICDate.setMinimumSize(new Dimension(140, 21));
        incomingICDate.setPreferredSize(new Dimension(140, 21));
        incomingICDate.setDisabledTextColor(Color.gray);
        incomingICDate.setEditable(false);
        incomingICDate.setText("0-0-0 00:00:00");
        incomingICDate.setHorizontalAlignment(0);
        incomingnIC.setBackground(Color.white);
        incomingnIC.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnIC.setPreferredSize(new Dimension(60, 21));
        incomingnIC.setEditable(false);
        incomingnIC.setText("0");
        incomingnIC.setHorizontalAlignment(0);
        mIncomingICPanel_.add(mIncomingICLabel_, null);
        mIncomingICPanel_.add(incomingICDate, null);
        mIncomingICPanel_.add(incomingnIC, null);
        mIncomingICPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingPRLabel_.setForeground(Color.darkGray);
        mIncomingPRLabel_.setMaximumSize(new Dimension(120, 17));
        mIncomingPRLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingPRLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingPRLabel_.setText("Planned Road Opening");
        incomingPRDate.setBackground(Color.white);
        incomingPRDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingPRDate.setMaximumSize(new Dimension(140, 21));
        incomingPRDate.setMinimumSize(new Dimension(140, 21));
        incomingPRDate.setPreferredSize(new Dimension(140, 21));
        incomingPRDate.setEditable(false);
        incomingPRDate.setText("0-0-0 00:00:00");
        incomingPRDate.setHorizontalAlignment(0);
        incomingnPR.setBackground(Color.white);
        incomingnPR.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnPR.setPreferredSize(new Dimension(60, 21));
        incomingnPR.setEditable(false);
        incomingnPR.setText("0");
        incomingnPR.setHorizontalAlignment(0);
        mIncomingPRPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingPRPanel_.add(mIncomingPRLabel_, null);
        mIncomingPRPanel_.add(incomingPRDate, null);
        mIncomingPRPanel_.add(incomingnPR, null);
        mIncomingROLabel_.setForeground(Color.darkGray);
        mIncomingROLabel_.setMaximumSize(new Dimension(120, 17));
        mIncomingROLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingROLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingROLabel_.setText("Road Opening");
        incomingRODate.setBackground(Color.white);
        incomingRODate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingRODate.setMaximumSize(new Dimension(140, 21));
        incomingRODate.setMinimumSize(new Dimension(140, 21));
        incomingRODate.setPreferredSize(new Dimension(140, 21));
        incomingRODate.setEditable(false);
        incomingRODate.setText("0-0-0 00:00:00");
        incomingRODate.setHorizontalAlignment(0);
        incomingnRO.setBackground(Color.white);
        incomingnRO.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnRO.setPreferredSize(new Dimension(60, 21));
        incomingnRO.setEditable(false);
        incomingnRO.setText("0");
        incomingnRO.setHorizontalAlignment(0);
        mIncomingROPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingROPanel_.add(mIncomingROLabel_, null);
        mIncomingROPanel_.add(incomingRODate, null);
        mIncomingROPanel_.add(incomingnRO, null);
        mIncomingTDLabel_.setForeground(Color.darkGray);
        mIncomingTDLabel_.setMaximumSize(new Dimension(120, 17));
        mIncomingTDLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingTDLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingTDLabel_.setText("Traffic Data");
        incomingTDDate.setBackground(Color.white);
        incomingTDDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingTDDate.setMaximumSize(new Dimension(140, 21));
        incomingTDDate.setMinimumSize(new Dimension(140, 21));
        incomingTDDate.setPreferredSize(new Dimension(140, 21));
        incomingTDDate.setEditable(false);
        incomingTDDate.setText("0-0-0 00:00:00");
        incomingTDDate.setHorizontalAlignment(0);
        incomingnTD.setBackground(Color.white);
        incomingnTD.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnTD.setPreferredSize(new Dimension(60, 21));
        incomingnTD.setEditable(false);
        incomingnTD.setText("0");
        incomingnTD.setHorizontalAlignment(0);
        mIncomingTDPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingTDPanel_.add(mIncomingTDLabel_, null);
        mIncomingTDPanel_.add(incomingTDDate, null);
        mIncomingTDPanel_.add(incomingnTD, null);
        mIncomingTALabel_.setForeground(Color.darkGray);
        mIncomingTALabel_.setMaximumSize(new Dimension(120, 17));
        mIncomingTALabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingTALabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingTALabel_.setText("Technical Alarm");
        incomingTADate.setBackground(Color.white);
        incomingTADate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingTADate.setMaximumSize(new Dimension(140, 21));
        incomingTADate.setMinimumSize(new Dimension(140, 21));
        incomingTADate.setPreferredSize(new Dimension(140, 21));
        incomingTADate.setEditable(false);
        incomingTADate.setText("0-0-0 00:00:00");
        incomingTADate.setHorizontalAlignment(0);
        incomingnTA.setBackground(Color.white);
        incomingnTA.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnTA.setPreferredSize(new Dimension(60, 21));
        incomingnTA.setEditable(false);
        incomingnTA.setText("0");
        incomingnTA.setHorizontalAlignment(0);
        mIncomingTAPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingTAPanel_.add(mIncomingTALabel_, null);
        mIncomingTAPanel_.add(incomingTADate, null);
        mIncomingTAPanel_.add(incomingnTA, null);
        mIncomingVMLabel_.setForeground(Color.darkGray);
        mIncomingVMLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingVMLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingVMLabel_.setIconTextGap(4);
        mIncomingVMLabel_.setText("VMS");
        incomingVMDate.setBackground(Color.white);
        incomingVMDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingVMDate.setMaximumSize(new Dimension(140, 21));
        incomingVMDate.setMinimumSize(new Dimension(140, 21));
        incomingVMDate.setPreferredSize(new Dimension(140, 21));
        incomingVMDate.setEditable(false);
        incomingVMDate.setText("0-0-0 00:00:00");
        incomingVMDate.setHorizontalAlignment(0);
        incomingnVM.setBackground(Color.white);
        incomingnVM.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnVM.setPreferredSize(new Dimension(60, 21));
        incomingnVM.setEditable(false);
        incomingnVM.setText("0");
        incomingnVM.setHorizontalAlignment(0);
        mIncomingVMPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingVMPanel_.add(mIncomingVMLabel_, null);
        mIncomingVMPanel_.add(incomingVMDate, null);
        mIncomingVMPanel_.add(incomingnVM, null);
        mIncomingPGLabel_.setForeground(Color.darkGray);
        mIncomingPGLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingPGLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingPGLabel_.setIconTextGap(4);
        mIncomingPGLabel_.setText("PGS");
        incomingPGDate.setBackground(Color.white);
        incomingPGDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingPGDate.setMaximumSize(new Dimension(140, 21));
        incomingPGDate.setMinimumSize(new Dimension(140, 21));
        incomingPGDate.setPreferredSize(new Dimension(140, 21));
        incomingPGDate.setEditable(false);
        incomingPGDate.setText("0-0-0 00:00:00");
        incomingPGDate.setHorizontalAlignment(0);
        incomingnPG.setBackground(Color.white);
        incomingnPG.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnPG.setPreferredSize(new Dimension(60, 21));
        incomingnPG.setEditable(false);
        incomingnPG.setText("0");
        incomingnPG.setHorizontalAlignment(0);
        mIncomingPGPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingPGPanel_.add(mIncomingPGLabel_, null);
        mIncomingPGPanel_.add(incomingPGDate, null);
        mIncomingPGPanel_.add(incomingnPG, null);
        
        mIncomingTTEaLabel_.setForeground(Color.darkGray);
        mIncomingTTEaLabel_.setMinimumSize(new Dimension(120, 17));
        mIncomingTTEaLabel_.setPreferredSize(new Dimension(140, 17));
        mIncomingTTEaLabel_.setIconTextGap(4);
        mIncomingTTEaLabel_.setText("EA Travel Time");
        incomingTTEaDate.setBackground(Color.white);
        incomingTTEaDate.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingTTEaDate.setMaximumSize(new Dimension(140, 21));
        incomingTTEaDate.setMinimumSize(new Dimension(140, 21));
        incomingTTEaDate.setPreferredSize(new Dimension(140, 21));
        incomingTTEaDate.setEditable(false);
        incomingTTEaDate.setText("0-0-0 00:00:00");
        incomingTTEaDate.setHorizontalAlignment(0);
        incomingnTTEa.setBackground(Color.white);
        incomingnTTEa.setBorder(BorderFactory.createLoweredBevelBorder());
        incomingnTTEa.setPreferredSize(new Dimension(60, 21));
        incomingnTTEa.setEditable(false);
        incomingnTTEa.setText("0");
        incomingnTTEa.setHorizontalAlignment(0);
        mIncomingTTEaPanel_.setPreferredSize(new Dimension(235, 31));
        mIncomingTTEaPanel_.add(mIncomingTTEaLabel_, null);
        mIncomingTTEaPanel_.add(incomingTTEaDate, null);
        mIncomingTTEaPanel_.add(incomingnTTEa, null);
        
        mTopPanel_.add(mIncomingMonitorPanel_, null);
        mDBMonitorBorder_ = new TitledBorder("");
        mDBMonitorBorder_.setBorder(BorderFactory.createRaisedBevelBorder());
        mDBMonitorBorder_.setTitle("Storing Information");
        mStoringBoxLayout_.setAxis(1);
        mDBDescriptionFlowLayout_.setAlignment(2);
        mStoringRecordLabel_.setForeground(Color.darkGray);
        mStoringRecordLabel_.setPreferredSize(new Dimension(60, 17));
        mStoringRecordLabel_.setText("Records");
        mStoringDateLabel_.setForeground(Color.darkGray);
        mStoringDateLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringDateLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringDateLabel_.setPreferredSize(new Dimension(120, 17));
        mStoringDateLabel_.setText("Date/Time");
        mStoringDescriptionPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringDescriptionPanel_.setLayout(mDBDescriptionFlowLayout_);
        mStoringDescriptionPanel_.add(mStoringDateLabel_, null);
        mStoringDescriptionPanel_.add(mStoringRecordLabel_, null);
        mStoringMonitorPanel_.setMaximumSize(new Dimension(32779, 0x30016));
        //mStoringMonitorPanel_.setPreferredSize(new Dimension(280, 275));
        mStoringMonitorPanel_.setPreferredSize(new Dimension(280, 340));
        mStoringMonitorPanel_.setMinimumSize(new Dimension(287, 214));
        mStoringMonitorPanel_.setDebugGraphicsOptions(0);
        mStoringMonitorPanel_.setBorder(mDBMonitorBorder_);
        mStoringMonitorPanel_.setLayout(mStoringBoxLayout_);
        mStoringMonitorPanel_.add(mStoringDescriptionPanel_, null);
        mStoringMonitorPanel_.add(mStoringICPanel_, null);
        mStoringMonitorPanel_.add(mStoringPRPanel_, null);
        mStoringMonitorPanel_.add(mStoringROPanel_, null);
        mStoringMonitorPanel_.add(mStoringTAPanel_, null);
        mStoringMonitorPanel_.add(mStoringTDPanel_, null);
        
        mStoringMonitorPanel_.add(mStoringTTEaPanel_, null);
        
        mStoringMonitorPanel_.add(mStoringVMPanel_, null);
        mStoringMonitorPanel_.add(mStoringPGPanel_, null);
        mStoringMonitorPanel_.add(Box.createVerticalStrut(20));
        mStoringICLabel_.setForeground(Color.darkGray);
        mStoringICLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringICLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringICLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringICLabel_.setText("Incident");
        StoringICDate.setBackground(Color.white);
        StoringICDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringICDate.setMaximumSize(new Dimension(140, 21));
        StoringICDate.setMinimumSize(new Dimension(140, 21));
        StoringICDate.setPreferredSize(new Dimension(140, 21));
        StoringICDate.setDisabledTextColor(Color.gray);
        StoringICDate.setEditable(false);
        StoringICDate.setText("0-0-0 00:00:00");
        StoringICDate.setHorizontalAlignment(0);
        StoringnIC.setBackground(Color.white);
        StoringnIC.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnIC.setPreferredSize(new Dimension(60, 21));
        StoringnIC.setEditable(false);
        StoringnIC.setText("0");
        StoringnIC.setHorizontalAlignment(0);
        mStoringICPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringICPanel_.add(mStoringICLabel_, null);
        mStoringICPanel_.add(StoringICDate, null);
        mStoringICPanel_.add(StoringnIC, null);
        mStoringPRLabel_.setForeground(Color.darkGray);
        mStoringPRLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringPRLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringPRLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringPRLabel_.setText("Planned Road Opening");
        StoringPRDate.setBackground(Color.white);
        StoringPRDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringPRDate.setMaximumSize(new Dimension(140, 21));
        StoringPRDate.setMinimumSize(new Dimension(140, 21));
        StoringPRDate.setPreferredSize(new Dimension(140, 21));
        StoringPRDate.setEditable(false);
        StoringPRDate.setText("0-0-0 00:00:00");
        StoringPRDate.setHorizontalAlignment(0);
        StoringnPR.setBackground(Color.white);
        StoringnPR.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnPR.setPreferredSize(new Dimension(60, 21));
        StoringnPR.setEditable(false);
        StoringnPR.setText("0");
        StoringnPR.setHorizontalAlignment(0);
        mStoringPRPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringPRPanel_.add(mStoringPRLabel_, null);
        mStoringPRPanel_.add(StoringPRDate, null);
        mStoringPRPanel_.add(StoringnPR, null);
        mStoringROLabel_.setForeground(Color.darkGray);
        mStoringROLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringROLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringROLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringROLabel_.setText("Road Opening");
        StoringRODate.setBackground(Color.white);
        StoringRODate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringRODate.setMaximumSize(new Dimension(140, 21));
        StoringRODate.setMinimumSize(new Dimension(140, 21));
        StoringRODate.setPreferredSize(new Dimension(140, 21));
        StoringRODate.setEditable(false);
        StoringRODate.setText("0-0-0 00:00:00");
        StoringRODate.setHorizontalAlignment(0);
        StoringnRO.setBackground(Color.white);
        StoringnRO.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnRO.setMinimumSize(new Dimension(4, 21));
        StoringnRO.setPreferredSize(new Dimension(60, 21));
        StoringnRO.setEditable(false);
        StoringnRO.setText("0");
        StoringnRO.setHorizontalAlignment(0);
        mStoringROPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringROPanel_.add(mStoringROLabel_, null);
        mStoringROPanel_.add(StoringRODate, null);
        mStoringROPanel_.add(StoringnRO, null);
        mStoringTDLabel_.setForeground(Color.darkGray);
        mStoringTDLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringTDLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringTDLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringTDLabel_.setText("Traffic Data");
        StoringTDDate.setBackground(Color.white);
        StoringTDDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringTDDate.setMaximumSize(new Dimension(140, 21));
        StoringTDDate.setMinimumSize(new Dimension(140, 21));
        StoringTDDate.setPreferredSize(new Dimension(140, 21));
        StoringTDDate.setEditable(false);
        StoringTDDate.setText("0-0-0 00:00:00");
        StoringTDDate.setHorizontalAlignment(0);
        StoringnTD.setBackground(Color.white);
        StoringnTD.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnTD.setPreferredSize(new Dimension(60, 21));
        StoringnTD.setEditable(false);
        StoringnTD.setText("0");
        StoringnTD.setHorizontalAlignment(0);
        mStoringTDPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringTDPanel_.add(mStoringTDLabel_, null);
        mStoringTDPanel_.add(StoringTDDate, null);
        mStoringTDPanel_.add(StoringnTD, null);
        mStoringTALabel_.setForeground(Color.darkGray);
        mStoringTALabel_.setMaximumSize(new Dimension(120, 17));
        mStoringTALabel_.setMinimumSize(new Dimension(120, 17));
        mStoringTALabel_.setPreferredSize(new Dimension(140, 17));
        mStoringTALabel_.setToolTipText("");
        mStoringTALabel_.setText("Technical Alarm");
        StoringTADate.setBackground(Color.white);
        StoringTADate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringTADate.setMaximumSize(new Dimension(140, 21));
        StoringTADate.setMinimumSize(new Dimension(140, 21));
        StoringTADate.setPreferredSize(new Dimension(140, 21));
        StoringTADate.setEditable(false);
        StoringTADate.setText("0-0-0 00:00:00");
        StoringTADate.setHorizontalAlignment(0);
        StoringnTA.setBackground(Color.white);
        StoringnTA.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnTA.setPreferredSize(new Dimension(60, 21));
        StoringnTA.setEditable(false);
        StoringnTA.setText("0");
        StoringnTA.setHorizontalAlignment(0);
        mStoringTAPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringTAPanel_.add(mStoringTALabel_, null);
        mStoringTAPanel_.add(StoringTADate, null);
        mStoringTAPanel_.add(StoringnTA, null);
        mStoringVMLabel_.setForeground(Color.darkGray);
        mStoringVMLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringVMLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringVMLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringVMLabel_.setIconTextGap(4);
        mStoringVMLabel_.setText("VMS");
        StoringVMDate.setBackground(Color.white);
        StoringVMDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringVMDate.setMaximumSize(new Dimension(140, 21));
        StoringVMDate.setMinimumSize(new Dimension(140, 21));
        StoringVMDate.setPreferredSize(new Dimension(140, 21));
        StoringVMDate.setEditable(false);
        StoringVMDate.setText("0-0-0 00:00:00");
        StoringVMDate.setHorizontalAlignment(0);
        StoringnVM.setBackground(Color.white);
        StoringnVM.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnVM.setPreferredSize(new Dimension(60, 21));
        StoringnVM.setEditable(false);
        StoringnVM.setText("0");
        StoringnVM.setHorizontalAlignment(0);
        mStoringVMPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringVMPanel_.add(mStoringVMLabel_, null);
        mStoringVMPanel_.add(StoringVMDate, null);
        mStoringVMPanel_.add(StoringnVM, null);
        mStoringPGLabel_.setForeground(Color.darkGray);
        mStoringPGLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringPGLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringPGLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringPGLabel_.setIconTextGap(4);
        mStoringPGLabel_.setText("PGS");
        StoringPGDate.setBackground(Color.white);
        StoringPGDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringPGDate.setMaximumSize(new Dimension(140, 21));
        StoringPGDate.setMinimumSize(new Dimension(140, 21));
        StoringPGDate.setPreferredSize(new Dimension(140, 21));
        StoringPGDate.setEditable(false);
        StoringPGDate.setText("0-0-0 00:00:00");
        StoringPGDate.setHorizontalAlignment(0);
        StoringnPG.setBackground(Color.white);
        StoringnPG.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnPG.setPreferredSize(new Dimension(60, 21));
        StoringnPG.setEditable(false);
        StoringnPG.setText("0");
        StoringnPG.setHorizontalAlignment(0);
        mStoringPGPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringPGPanel_.add(mStoringPGLabel_, null);
        mStoringPGPanel_.add(StoringPGDate, null);
        mStoringPGPanel_.add(StoringnPG, null);
        
        mStoringTTEaLabel_.setForeground(Color.darkGray);
        mStoringTTEaLabel_.setMaximumSize(new Dimension(120, 17));
        mStoringTTEaLabel_.setMinimumSize(new Dimension(120, 17));
        mStoringTTEaLabel_.setPreferredSize(new Dimension(140, 17));
        mStoringTTEaLabel_.setIconTextGap(4);
        mStoringTTEaLabel_.setText("EA Travel Time");
        StoringTTEaDate.setBackground(Color.white);
        StoringTTEaDate.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringTTEaDate.setMaximumSize(new Dimension(140, 21));
        StoringTTEaDate.setMinimumSize(new Dimension(140, 21));
        StoringTTEaDate.setPreferredSize(new Dimension(140, 21));
        StoringTTEaDate.setEditable(false);
        StoringTTEaDate.setText("0-0-0 00:00:00");
        StoringTTEaDate.setHorizontalAlignment(0);
        StoringnTTEa.setBackground(Color.white);
        StoringnTTEa.setBorder(BorderFactory.createLoweredBevelBorder());
        StoringnTTEa.setPreferredSize(new Dimension(60, 21));
        StoringnTTEa.setEditable(false);
        StoringnTTEa.setText("0");
        StoringnTTEa.setHorizontalAlignment(0);
        mStoringTTEaPanel_.setPreferredSize(new Dimension(235, 31));
        mStoringTTEaPanel_.add(mStoringTTEaLabel_, null);
        mStoringTTEaPanel_.add(StoringTTEaDate, null);
        mStoringTTEaPanel_.add(StoringnTTEa, null);
        
        mTopPanel_.add(mStoringMonitorPanel_, null);
        mClearanceBorder_ = new TitledBorder("");
        mClearanceBorder_.setTitle("Clearance Information");
        mClearanceBorder_.setBorder(BorderFactory.createRaisedBevelBorder());
        mClearanceMonitorPanel_.setAlignmentX(0.5F);
        mClearanceMonitorPanel_.setMaximumSize(new Dimension(32779, 0x30016));
        mClearanceMonitorPanel_.setMinimumSize(new Dimension(287, 214));
        mClearanceMonitorPanel_.setBorder(mClearanceBorder_);
        mClearanceMonitorPanel_.setPreferredSize(new Dimension(760, 160));
        mClearanceMonitorPanel_.setLayout(mClearanceBoxLayout_);
        mClearanceBoxLayout_.setAxis(0);
        mLeftClearanceMonitorPanel_.setLayout(mLeftClearanceBoxLayout);
        mLeftClearanceBoxLayout.setAxis(1);
        mRightClearanceMonitorPanel_.setLayout(mRightClearanceBoxLayout);
        mRightClearanceBoxLayout.setAxis(1);
        mNextClearancePanel_.setPreferredSize(new Dimension(235, 31));
        mNextClearanceLabel_.setForeground(Color.darkGray);
        mNextClearanceLabel_.setMaximumSize(new Dimension(140, 17));
        mNextClearanceLabel_.setMinimumSize(new Dimension(140, 17));
        mNextClearanceLabel_.setPreferredSize(new Dimension(160, 17));
        mNextClearanceLabel_.setText("Next Clearance Time");
        nextClearance.setBackground(Color.white);
        nextClearance.setBorder(BorderFactory.createLoweredBevelBorder());
        nextClearance.setMaximumSize(new Dimension(140, 21));
        nextClearance.setMinimumSize(new Dimension(140, 21));
        nextClearance.setPreferredSize(new Dimension(140, 21));
        nextClearance.setEditable(false);
        nextClearance.setText("0-0-0 00:00:00");
        nextClearance.setHorizontalAlignment(0);
        mLastClearanceLabel.setForeground(Color.darkGray);
        mLastClearanceLabel.setMaximumSize(new Dimension(140, 17));
        mLastClearanceLabel.setMinimumSize(new Dimension(140, 17));
        mLastClearanceLabel.setPreferredSize(new Dimension(160, 17));
        mLastClearanceLabel.setText("Last Clearance Time");
        mLastClearancePanel_.setPreferredSize(new Dimension(235, 31));
        lastClearance.setBackground(Color.white);
        lastClearance.setBorder(BorderFactory.createLoweredBevelBorder());
        lastClearance.setMaximumSize(new Dimension(140, 21));
        lastClearance.setMinimumSize(new Dimension(140, 21));
        lastClearance.setPreferredSize(new Dimension(140, 21));
        lastClearance.setEditable(false);
        lastClearance.setText("0-0-0 00:00:00");
        lastClearance.setHorizontalAlignment(0);
        mnIncidentLabel_.setForeground(Color.darkGray);
        mnIncidentLabel_.setMaximumSize(new Dimension(140, 17));
        mnIncidentLabel_.setMinimumSize(new Dimension(140, 17));
        mnIncidentLabel_.setPreferredSize(new Dimension(160, 17));
        mnIncidentLabel_.setText("Incident Records");
        mnIncidentPanel_.setPreferredSize(new Dimension(235, 31));
        nICDeleted.setBackground(Color.white);
        nICDeleted.setBorder(BorderFactory.createLoweredBevelBorder());
        nICDeleted.setMaximumSize(new Dimension(140, 21));
        nICDeleted.setMinimumSize(new Dimension(140, 21));
        nICDeleted.setPreferredSize(new Dimension(140, 21));
        nICDeleted.setEditable(false);
        nICDeleted.setText("0");
        nICDeleted.setHorizontalAlignment(0);
        nTrafficPanel_.setPreferredSize(new Dimension(235, 31));
        nTrafficLabel_.setForeground(Color.darkGray);
        nTrafficLabel_.setMaximumSize(new Dimension(140, 17));
        nTrafficLabel_.setMinimumSize(new Dimension(140, 17));
        nTrafficLabel_.setPreferredSize(new Dimension(160, 17));
        nTrafficLabel_.setText("Traffic Data Records");
        nTDDeleted.setBackground(Color.white);
        nTDDeleted.setBorder(BorderFactory.createLoweredBevelBorder());
        nTDDeleted.setMaximumSize(new Dimension(140, 21));
        nTDDeleted.setMinimumSize(new Dimension(140, 21));
        nTDDeleted.setPreferredSize(new Dimension(140, 21));
        nTDDeleted.setEditable(false);
        nTDDeleted.setText("0");
        nTDDeleted.setHorizontalAlignment(0);
        mnTechnicalPanel_.setPreferredSize(new Dimension(235, 31));
        mnTechnicalLabel_.setForeground(Color.darkGray);
        mnTechnicalLabel_.setMaximumSize(new Dimension(140, 17));
        mnTechnicalLabel_.setMinimumSize(new Dimension(140, 17));
        mnTechnicalLabel_.setPreferredSize(new Dimension(160, 17));
        mnTechnicalLabel_.setText("Technical Alarm Records");
        nTADeleted.setBackground(Color.white);
        nTADeleted.setBorder(BorderFactory.createLoweredBevelBorder());
        nTADeleted.setMaximumSize(new Dimension(140, 21));
        nTADeleted.setMinimumSize(new Dimension(140, 21));
        nTADeleted.setPreferredSize(new Dimension(140, 21));
        nTADeleted.setEditable(false);
        nTADeleted.setText("0");
        nTADeleted.setHorizontalAlignment(0);
        mnVMSMsgPanel_.setPreferredSize(new Dimension(275, 31));
        mnVMSMsgLabel_.setForeground(Color.darkGray);
        mnVMSMsgLabel_.setMaximumSize(new Dimension(140, 17));
        mnVMSMsgLabel_.setMinimumSize(new Dimension(140, 17));
        mnVMSMsgLabel_.setPreferredSize(new Dimension(160, 17));
        mnVMSMsgLabel_.setText("VMS Records");
        nVMDeleted.setBackground(Color.white);
        nVMDeleted.setBorder(BorderFactory.createLoweredBevelBorder());
        nVMDeleted.setMaximumSize(new Dimension(140, 21));
        nVMDeleted.setMinimumSize(new Dimension(140, 21));
        nVMDeleted.setPreferredSize(new Dimension(140, 21));
        nVMDeleted.setToolTipText("");
        nVMDeleted.setText("0");
        nVMDeleted.setHorizontalAlignment(0);
        mnPGSPanel_.setPreferredSize(new Dimension(235, 31));
        mnPGSLabel_.setForeground(Color.darkGray);
        mnPGSLabel_.setMaximumSize(new Dimension(140, 17));
        mnPGSLabel_.setMinimumSize(new Dimension(140, 17));
        mnPGSLabel_.setPreferredSize(new Dimension(160, 17));
        mnPGSLabel_.setText("PGS Records");
        nPGDeleted.setBackground(Color.white);
        nPGDeleted.setBorder(BorderFactory.createLoweredBevelBorder());
        nPGDeleted.setMaximumSize(new Dimension(140, 21));
        nPGDeleted.setMinimumSize(new Dimension(140, 21));
        nPGDeleted.setPreferredSize(new Dimension(140, 21));
        nPGDeleted.setToolTipText("");
        nPGDeleted.setText("0");
        nPGDeleted.setHorizontalAlignment(0);
        mnIncidentPanel_.add(mnIncidentLabel_, null);
        mnIncidentPanel_.add(nICDeleted, null);
        nTrafficPanel_.add(nTrafficLabel_, null);
        nTrafficPanel_.add(nTDDeleted, null);
        mNextClearancePanel_.add(mNextClearanceLabel_, null);
        mNextClearancePanel_.add(nextClearance, null);
        mnTechnicalPanel_.add(mnTechnicalLabel_, null);
        mnTechnicalPanel_.add(nTADeleted, null);
        mCenterPanel_.add(mClearanceMonitorPanel_, null);
        mnVMSMsgPanel_.add(mnVMSMsgLabel_, null);
        mnVMSMsgPanel_.add(nVMDeleted, null);
        mnPGSPanel_.add(mnPGSLabel_, null);
        mnPGSPanel_.add(nPGDeleted, null);
       
        mLastClearancePanel_.add(mLastClearanceLabel, null);
        mLastClearancePanel_.add(lastClearance, null);
        
        mLeftClearanceMonitorPanel_.add(mNextClearancePanel_, null);
        mLeftClearanceMonitorPanel_.add(nTrafficPanel_, null);
        mLeftClearanceMonitorPanel_.add(mnIncidentPanel_, null);
        mLeftClearanceMonitorPanel_.add(mnPGSPanel_, null);
        mClearanceMonitorPanel_.add(mLeftClearanceMonitorPanel_, null);

        mRightClearanceMonitorPanel_.add(mLastClearancePanel_, null);
        mRightClearanceMonitorPanel_.add(mnVMSMsgPanel_, null);
        mRightClearanceMonitorPanel_.add(mnTechnicalPanel_, null);
        //mRightClearanceMonitorPanel_.add(mnPGSPanel_, null);
        mClearanceMonitorPanel_.add(mRightClearanceMonitorPanel_, null);

        mCenterPanel_.add(mRedAlertMonitorPanel_, null);
        mCenterPanel_.setMinimumSize(new Dimension(660, 230));
        mCenterPanel_.setPreferredSize(new Dimension(750, 230));
        mRedAlertBorder_ = new TitledBorder("");
        mRedAlertBorder_.setBorder(BorderFactory.createRaisedBevelBorder());
        mRedAlertBorder_.setTitle("RedAlert Information");
        mRedAlertBoxLayout_.setAxis(0);
        mRedAlertNextActiveLabel_.setForeground(Color.darkGray);
        mRedAlertNextActiveLabel_.setMaximumSize(new Dimension(140, 17));
        mRedAlertNextActiveLabel_.setMinimumSize(new Dimension(140, 17));
        mRedAlertNextActiveLabel_.setPreferredSize(new Dimension(160, 17));
        mRedAlertNextActiveLabel_.setText("Process Next Active Time");
        redAlertNextActiveTime.setBackground(Color.white);
        redAlertNextActiveTime.setBorder(BorderFactory.createLoweredBevelBorder());
        redAlertNextActiveTime.setMaximumSize(new Dimension(140, 21));
        redAlertNextActiveTime.setMinimumSize(new Dimension(140, 21));
        redAlertNextActiveTime.setPreferredSize(new Dimension(140, 21));
        redAlertNextActiveTime.setEditable(false);
        redAlertNextActiveTime.setText("0-0-0 00:00:00");
        redAlertNextActiveTime.setHorizontalAlignment(0);
        mRedAlertNextActivePanel_.setPreferredSize(new Dimension(235, 31));
        mRedAlertNextActivePanel_.add(mRedAlertNextActiveLabel_, null);
        mRedAlertNextActivePanel_.add(redAlertNextActiveTime, null);
        mRedAlertMonitorPanel_.add(mRedAlertExpiredPanel_, null);
        mRedAlertMonitorPanel_.add(mRedAlertExpiredMonitorPanel_, null);
        mRedAlertNextActiveBoxLayout_.setAxis(1);
        mRedAlertNextActiveMonitorPanel_.setLayout(mRedAlertNextActiveBoxLayout_);
        mRedAlertExpiredLabel_.setForeground(Color.darkGray);
        mRedAlertExpiredLabel_.setMaximumSize(new Dimension(140, 17));
        mRedAlertExpiredLabel_.setMinimumSize(new Dimension(140, 17));
        mRedAlertExpiredLabel_.setPreferredSize(new Dimension(160, 17));
        mRedAlertExpiredLabel_.setText("RedAlert Expired Time");
        redAlertExpiredTime.setBackground(Color.white);
        redAlertExpiredTime.setBorder(BorderFactory.createLoweredBevelBorder());
        redAlertExpiredTime.setMaximumSize(new Dimension(140, 21));
        redAlertExpiredTime.setMinimumSize(new Dimension(140, 21));
        redAlertExpiredTime.setPreferredSize(new Dimension(140, 21));
        redAlertExpiredTime.setEditable(false);
        redAlertExpiredTime.setText("0-0-0 00:00:00");
        redAlertExpiredTime.setHorizontalAlignment(0);
        mRedAlertExpiredPanel_.add(mRedAlertExpiredLabel_, null);
        mRedAlertExpiredPanel_.add(redAlertExpiredTime, null);
        mRedAlertExpiredPanel_.setPreferredSize(new Dimension(235, 31));
        mRedAlertExpiredBoxLayout_.setAxis(1);
        mRedAlertExpiredMonitorPanel_.setLayout(mRedAlertExpiredBoxLayout_);
        mRedAlertMonitorPanel_.setAlignmentX(0.5F);
        mRedAlertMonitorPanel_.setMaximumSize(new Dimension(32779, 0x30016));
        mRedAlertMonitorPanel_.setMinimumSize(new Dimension(287, 214));
        mRedAlertMonitorPanel_.setPreferredSize(new Dimension(760, 60));
        mRedAlertMonitorPanel_.setBorder(mRedAlertBorder_);
        mRedAlertMonitorPanel_.setLayout(mRedAlertBoxLayout_);
        mRedAlertMonitorPanel_.add(mRedAlertNextActiveMonitorPanel_, null);
        mRedAlertNextActiveMonitorPanel_.add(mRedAlertNextActivePanel_, null);
        mBottomPanel_.setMinimumSize(new Dimension(287, 214));
        mBottomPanel_.setPreferredSize(new Dimension(750, 100));
        mKPEMonitorBorder_ = new TitledBorder("");
        mKPEMonitorBorder_.setTitle("Monitor KPE/MCE");			//WangDa updated for MCE version
        mKPEMonitorBorder_.setBorder(BorderFactory.createRaisedBevelBorder());
        mKPEMonitorPanel_.setAlignmentX(0.5F);
        mKPEMonitorPanel_.setMaximumSize(new Dimension(32767, 32767));
        mKPEMonitorPanel_.setMinimumSize(new Dimension(287, 200));
        mKPEMonitorPanel_.setBorder(mKPEMonitorBorder_);
        mKPEMonitorPanel_.setPreferredSize(new Dimension(760, 90));
        mKPEMonitorPanel_.setLayout(mKPEMonitorBoxLayout_);
        mKPEMonitorBoxLayout_.setAxis(0);
        mLeftKPEMonitorPanel_.setLayout(mLeftKPEMonitorBoxLayout);
        mLeftKPEMonitorBoxLayout.setAxis(1);
        mRightKPEMonitorPanel_.setLayout(mRightKPEMonitorBoxLayout);
        mRightKPEMonitorBoxLayout.setAxis(1);
        mKPETimePanel_.setPreferredSize(new Dimension(235, 31));
        mKPETimeLabel_.setForeground(Color.darkGray);
        mKPETimeLabel_.setMaximumSize(new Dimension(140, 17));
        mKPETimeLabel_.setMinimumSize(new Dimension(140, 17));
        mKPETimeLabel_.setPreferredSize(new Dimension(160, 17));
        mKPETimeLabel_.setText("KPE/MCE Status Time");		//WangDa updated for MCE version
        KPETime.setBackground(Color.white);
        KPETime.setBorder(BorderFactory.createLoweredBevelBorder());
        KPETime.setMaximumSize(new Dimension(140, 21));
        KPETime.setMinimumSize(new Dimension(140, 21));
        KPETime.setPreferredSize(new Dimension(140, 21));
        KPETime.setEditable(false);
        KPETime.setText("0-0-0 00:00:00");
        KPETime.setHorizontalAlignment(0);
        mKPEStatusPanel_.setPreferredSize(new Dimension(235, 31));
        mKPEStatusLabel_.setForeground(Color.darkGray);
        mKPEStatusLabel_.setMaximumSize(new Dimension(140, 17));
        mKPEStatusLabel_.setMinimumSize(new Dimension(140, 17));
        mKPEStatusLabel_.setPreferredSize(new Dimension(160, 17));
        mKPEStatusLabel_.setText("KPE/MCE Status");		//WangDa updated for MCE version
        KPEStatus.setBackground(Color.white);
        KPEStatus.setBorder(BorderFactory.createLoweredBevelBorder());
        KPEStatus.setMaximumSize(new Dimension(140, 21));
        KPEStatus.setMinimumSize(new Dimension(140, 21));
        KPEStatus.setPreferredSize(new Dimension(140, 21));
        KPEStatus.setEditable(false);
        KPEStatus.setText("DOWN");
        KPEStatus.setHorizontalAlignment(0);
        mKPEDeleteTimePanel_.setPreferredSize(new Dimension(235, 31));
        mKPEDeleteTimeLabel_.setForeground(Color.darkGray);
        mKPEDeleteTimeLabel_.setMaximumSize(new Dimension(140, 17));
        mKPEDeleteTimeLabel_.setMinimumSize(new Dimension(140, 17));
        mKPEDeleteTimeLabel_.setPreferredSize(new Dimension(160, 17));
        mKPEDeleteTimeLabel_.setText("KPE/MCE IR Deleted Time");		//WangDa updated for MCE version
        KPEDeleteTime.setBackground(Color.white);
        KPEDeleteTime.setBorder(BorderFactory.createLoweredBevelBorder());
        KPEDeleteTime.setMaximumSize(new Dimension(140, 21));
        KPEDeleteTime.setMinimumSize(new Dimension(140, 21));
        KPEDeleteTime.setPreferredSize(new Dimension(140, 21));
        KPEDeleteTime.setEditable(false);
        KPEDeleteTime.setText("0-0-0 00:00:00");
        KPEDeleteTime.setHorizontalAlignment(0);
        mKPERecordPanel_.setPreferredSize(new Dimension(235, 31));
        mKPERecordLabel_.setForeground(Color.darkGray);
        mKPERecordLabel_.setMaximumSize(new Dimension(140, 17));
        mKPERecordLabel_.setMinimumSize(new Dimension(140, 17));
        mKPERecordLabel_.setPreferredSize(new Dimension(160, 17));
        mKPERecordLabel_.setText("KPE/MCE IR Deleted Record");		//WangDa updated for MCE version
        KPERecord.setBackground(Color.white);
        KPERecord.setBorder(BorderFactory.createLoweredBevelBorder());
        KPERecord.setMaximumSize(new Dimension(140, 21));
        KPERecord.setMinimumSize(new Dimension(140, 21));
        KPERecord.setPreferredSize(new Dimension(140, 21));
        KPERecord.setEditable(false);
        KPERecord.setText("0");
        KPERecord.setHorizontalAlignment(0);
        mKPETimePanel_.add(mKPETimeLabel_, null);
        mKPETimePanel_.add(KPETime, null);
        mKPEStatusPanel_.add(mKPEStatusLabel_, null);
        mKPEStatusPanel_.add(KPEStatus, null);
        mKPEDeleteTimePanel_.add(mKPEDeleteTimeLabel_, null);
        mKPEDeleteTimePanel_.add(KPEDeleteTime, null);
        mKPERecordPanel_.add(mKPERecordLabel_, null);
        mKPERecordPanel_.add(KPERecord, null);
        mLeftKPEMonitorPanel_.add(mKPETimePanel_, null);
        mLeftKPEMonitorPanel_.add(mKPEStatusPanel_, null);
        mRightKPEMonitorPanel_.add(mKPEDeleteTimePanel_, null);
        mRightKPEMonitorPanel_.add(mKPERecordPanel_, null);
        mKPEMonitorPanel_.add(mLeftKPEMonitorPanel_, null);
        mKPEMonitorPanel_.add(mRightKPEMonitorPanel_, null);
        mBottomPanel_.add(mKPEMonitorPanel_, null);
        setTitle("Dissemination Server");
        setDefaultCloseOperation(2);
        setJMenuBar(mDissemGUIMenu_Bar_);
        setSize(new Dimension(766, 561));
        setResizable(false);
        getContentPane().add(mTopPanel_, "North");
        getContentPane().add(mCenterPanel_, "Center");
        getContentPane().add(mBottomPanel_, "South");
        pack();
        setVisible(true);
    }

    public static void setIncomingICDate(String datetime)
    {
        incomingICDate.setText(datetime);
    }

    public static void setIncomingnIC(String no)
    {
        incomingnIC.setText(no);
    }

    public static void setIncomingPRDate(String datetime)
    {
        incomingPRDate.setText(datetime);
    }

    public static void setIncomingnPR(String no)
    {
        incomingnPR.setText(no);
    }

    public static void setIncomingRODate(String datetime)
    {
        incomingRODate.setText(datetime);
    }

    public static void setIncomingnRO(String no)
    {
        incomingnRO.setText(no);
    }

    public static void setIncomingTADate(String datetime)
    {
        incomingTADate.setText(datetime);
    }

    public static void setIncomingnTA(String no)
    {
        incomingnTA.setText(no);
    }

    public static void setIncomingTDDate(String datetime)
    {
        incomingTDDate.setText(datetime);
    }

    public static void setIncomingnTD(String no)
    {
        incomingnTD.setText(no);
    }

    public static void setIncomingVMDate(String datetime)
    {
        incomingVMDate.setText(datetime);
    }

    public static void setIncomingnVM(String no)
    {
        incomingnVM.setText(no);
    }
    
    public static void setIncomingPGDate(String datetime)
    {
        incomingPGDate.setText(datetime);
    }

    public static void setIncomingnPG(String no)
    {
        incomingnPG.setText(no);
    }
    
    public static void setIncomingTTEaDate(String datetime)
    {
        incomingTTEaDate.setText(datetime);
    }

    public static void setIncomingnTTEa(String no)
    {
        incomingnTTEa.setText(no);
    }

    public static void setStoringICDate(String datetime)
    {
        StoringICDate.setText(datetime);
    }

    public static void setStoringnIC(String no)
    {
        StoringnIC.setText(no);
    }

    public static void setStoringPRDate(String datetime)
    {
        StoringPRDate.setText(datetime);
    }

    public static void setStoringnPR(String no)
    {
        StoringnPR.setText(no);
    }

    public static void setStoringRODate(String datetime)
    {
        StoringRODate.setText(datetime);
    }

    public static void setStoringnRO(String no)
    {
        StoringnRO.setText(no);
    }

    public static void setStoringTADate(String datetime)
    {
        StoringTADate.setText(datetime);
    }

    public static void setStoringnTA(String no)
    {
        StoringnTA.setText(no);
    }

    public static void setStoringTDDate(String datetime)
    {
        StoringTDDate.setText(datetime);
    }

    public static void setStoringnTD(String no)
    {
        StoringnTD.setText(no);
    }

    public static void setStoringVMDate(String datetime)
    {
        StoringVMDate.setText(datetime);
    }

    public static void setStoringnVM(String no)
    {
        StoringnVM.setText(no);
    }
    
    public static void setStoringPGDate(String datetime)
    {
        StoringPGDate.setText(datetime);
    }

    public static void setStoringnPG(String no)
    {
        StoringnPG.setText(no);
    }
    
    public static void setStoringTTEaDate(String datetime)
    {
        StoringTTEaDate.setText(datetime);
    }

    public static void setStoringnTTEa(String no)
    {
        StoringnTTEa.setText(no);
    }

    public static void setLastClearanceDate(String time)
    {
        lastClearance.setText(time);
    }

    public static void setNextClearanceDate(String time)
    {
        nextClearance.setText(time);
    }

    public static void setNoIncidentDelete(String no)
    {
        nICDeleted.setText(no);
    }

    public static void setNoTechnicalAlarmDelete(String no)
    {
        nTADeleted.setText(no);
    }

    public static void setNoTrafficDataDelete(String no)
    {
        nTDDeleted.setText(no);
    }

    public static void setNoVMSMsgDelete(String no)
    {
        nVMDeleted.setText(no);
    }
    
    public static void setNoPGSDelete(String no)
    {
        nPGDeleted.setText(no);
    }
    
    public static void setRedAlertNextActiveTime(String time)
    {
        redAlertNextActiveTime.setText(time);
    }

    public static void setRedAlertExpiredTime(String time, boolean expiredF)
    {
        if(expiredF)
            redAlertExpiredTime.setForeground(Color.red);
        else
            redAlertExpiredTime.setForeground(Color.black);
        redAlertExpiredTime.setText(time);
    }

    void mMenuFileExit__actionPerformed(ActionEvent e)
    {
        System.exit(0);
    }

    public static void setKPETime(String datetime, boolean flag)
    {
        if(flag)
            KPETime.setForeground(Color.black);
        else
            KPETime.setForeground(Color.red);
        KPETime.setText(datetime);
    }

    public static void setKPEStatus(String datetime, boolean flag)
    {
        if(flag)
            KPEStatus.setForeground(Color.black);
        else
            KPEStatus.setForeground(Color.red);
        KPEStatus.setText(datetime);
    }

    public static void setKPERecord(String datetime)
    {
        KPERecord.setText(datetime);
    }

    public static void setKPEDeleteTime(String datetime)
    {
        KPEDeleteTime.setText(datetime);
    }

}