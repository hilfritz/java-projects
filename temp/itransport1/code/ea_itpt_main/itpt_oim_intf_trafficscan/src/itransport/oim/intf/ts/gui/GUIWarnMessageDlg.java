package itransport.oim.intf.ts.gui;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * <p>Title: GUIWarnMessageDlg</p>
 * <p>Description: Itransport and TrafficScan 3 Interface</p>
 * <p>GUIWarnMessageDlg: Message box for displaying warning messages</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: CET Singapore Technologies</p>
 * @author Tao Xuesong
 * @version 1.1
 *
 * Version    Date      Author    Remarks
 * --------------------------------------
 * 1.1        20050920  TMY       Renamed MessageDlg to GUIWarnMessageDlg
 * 1.1        20050920  TMY       Added description to class
 */

public class GUIWarnMessageDlg
    extends JDialog
    implements ActionListener {

    JPanel panelMain = new JPanel();
    JPanel panelDisplay = new JPanel();
    JPanel panelButton = new JPanel();
    JPanel panelMsg = new JPanel();
    JButton jButtonOk = new JButton();
    JLabel labelMsg1 = new JLabel();
    JLabel labelMsg2 = new JLabel();
    ImageIcon imageWarn = new ImageIcon();
    GridBagLayout gridBagLayoutMain = new GridBagLayout();
    GridBagLayout gridBagLayoutDisplay = new GridBagLayout();
    GridBagLayout gridBagLayoutMsg = new GridBagLayout();
    JPanel panelMsgTopSpacer = new JPanel();
    JPanel panelMsgBottomSpacer = new JPanel();
    JPanel panelImage = new JPanel();
    GridBagLayout gridBagLayoutButton = new GridBagLayout();
    JPanel panelButtonLeftSpacer = new JPanel();
    JPanel panelButtonRightSpacer = new JPanel();
    JLabel labelImage = new JLabel();
    GridBagLayout gridBagLayoutImage = new GridBagLayout();

    public GUIWarnMessageDlg(Frame frame, String title, boolean modal) {
        super(frame, title, modal);
        try {
            jbInit();
            pack();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public GUIWarnMessageDlg() {
        this(null, "TrafficScan Interface UI", false);
    }

    //Component initialization
    private void jbInit() throws Exception {
        //imageWarn = new ImageIcon(ITTSMainFrame.class.getResource("images/error.png"));
//        imageWarn = new ImageIcon(MessageDlg.class.getResource("images/error.png"));

        this.setFont(new java.awt.Font("Dialog", 1, 11));
        this.setModal(false);
        this.setResizable(true);
        this.setTitle("TrafficScan Interface UI");

        String filenameImageWarn = GUIUtil.getFilenameImageWarn();
        ImageIcon imageWarn = new ImageIcon(filenameImageWarn);
        imageWarn.setDescription("");
        imageWarn.setImageObserver(labelImage);

        /* Main panel */
        panelMain.setLayout(gridBagLayoutMain);
        panelMain.setMinimumSize(new Dimension(300, 130));
        panelMain.setOpaque(true);
        panelMain.setPreferredSize(new Dimension(300, 130));

        /* Display panel */
        panelDisplay.setLayout(gridBagLayoutDisplay);
        panelDisplay.setPreferredSize(new Dimension(250, 100));

        /* Image panel */
        panelImage.setLayout(gridBagLayoutImage);
        panelImage.setMinimumSize(new Dimension(50, 100));
        panelImage.setPreferredSize(new Dimension(50, 100));
        panelImage.setRequestFocusEnabled(true);

        labelImage.setDebugGraphicsOptions(0);
        labelImage.setMaximumSize(new Dimension(50, 50));
        labelImage.setMinimumSize(new Dimension(50, 50));
        labelImage.setPreferredSize(new Dimension(50, 50));
        labelImage.setDisplayedMnemonic('0');
        labelImage.setHorizontalAlignment(SwingConstants.CENTER);
        labelImage.setIcon(imageWarn);
        labelImage.setText("");
        labelImage.setVerticalTextPosition(SwingConstants.CENTER);
        /* End of Image panel */

        /* Message panel */
        panelMsg.setLayout(gridBagLayoutMsg);
        panelMsg.setAlignmentX((float) 0.0);
        panelMsg.setAlignmentY((float) 0.0);
        panelMsg.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 10));
        panelMsg.setMinimumSize(new Dimension(250, 100));
        panelMsg.setPreferredSize(new Dimension(250, 100));

        panelMsgTopSpacer.setAlignmentX((float) 0.0);
        panelMsgTopSpacer.setMinimumSize(new Dimension(250, 20));
        panelMsgTopSpacer.setPreferredSize(new Dimension(250, 20));

        labelMsg1.setAlignmentY((float) 0.0);
        labelMsg1.setMinimumSize(new Dimension(250, 30));
        labelMsg1.setPreferredSize(new Dimension(250, 30));
        labelMsg1.setHorizontalAlignment(SwingConstants.LEFT);
        labelMsg1.setText("");

        labelMsg2.setAlignmentY((float) 0.0);
        labelMsg2.setMinimumSize(new Dimension(250, 30));
        labelMsg2.setPreferredSize(new Dimension(250, 30));
        labelMsg2.setHorizontalAlignment(SwingConstants.LEFT);
        labelMsg2.setText("");

        panelMsgBottomSpacer.setAlignmentX((float) 0.0);
        panelMsgBottomSpacer.setAlignmentY((float) 0.0);
        panelMsgBottomSpacer.setMinimumSize(new Dimension(250, 20));
        panelMsgBottomSpacer.setPreferredSize(new Dimension(250, 20));
        /* End of Message panel */
        /* End of Display panel */

        /* Button panel */
        panelButton.setLayout(gridBagLayoutButton);
        panelButton.setMinimumSize(new Dimension(300, 30));
        panelButton.setOpaque(true);
        panelButton.setPreferredSize(new Dimension(300, 30));

        jButtonOk.setBorderPainted(true);
        jButtonOk.setContentAreaFilled(true);
        jButtonOk.setText("Ok");
        jButtonOk.addActionListener(this);
        /* End of Button panel */
        /* End of Main panel */

        this.getContentPane().add(panelMain, null);
        panelMsg.add(labelMsg1,          new GridBagConstraints(0, 1, 1, 1, 1.0, 0.3
            ,GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 0), 0, 0));
        panelMsg.add(panelMsgTopSpacer,        new GridBagConstraints(0, 0, 1, 1, 1.0, 0.2
            ,GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelMsg.add(labelMsg2, new GridBagConstraints(0, 2, 1, 1, 1.0, 0.3
            ,GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 0), 0, 0));
        panelMsg.add(panelMsgBottomSpacer, new GridBagConstraints(0, 3, 1, 1, 1.0, 0.2
            ,GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelButton.add(jButtonOk,         new GridBagConstraints(1, 0, 1, 1, 0.2, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.HORIZONTAL, new Insets(0, 0, 0, 0), 0, 0));
        panelMain.add(panelButton,     new GridBagConstraints(0, 1, 1, 1, 1.0, 0.2
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelMain.add(panelDisplay,    new GridBagConstraints(0, 0, 1, 1, 1.0, 0.8
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelDisplay.add(panelImage,      new GridBagConstraints(0, 0, 1, 1, 0.3, 1.0
            ,GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelImage.add(labelImage,              new GridBagConstraints(0, 0, 1, 1, 1.0, 1.0
            ,GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 5, 5));
        panelDisplay.add(panelMsg,               new GridBagConstraints(1, 0, 1, 1, 0.7, 1.0
            ,GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelButton.add(panelButtonLeftSpacer,     new GridBagConstraints(0, 0, 1, 1, 0.4, 1.0
            ,GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
        panelButton.add(panelButtonRightSpacer,    new GridBagConstraints(2, 0, 1, 1, 0.4, 1.0
            ,GridBagConstraints.EAST, GridBagConstraints.BOTH, new Insets(0, 0, 0, 0), 0, 0));
    }

    //Overridden so we can exit when window is closed
    protected void processWindowEvent(WindowEvent e) {
        if (e.getID() == WindowEvent.WINDOW_CLOSING) {
            cancel();
        }
        super.processWindowEvent(e);
    }

    //Close the dialog
    void cancel() {
        dispose();
    }

    //Close the dialog on a button event
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == jButtonOk) {
            cancel();
        }
    }
}
