package itransport.tim.gui;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub GUI to reload property file.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import itransport.tim.utils.TiHubConstant;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.log4j.Logger;

public class TiHubFrame_ReloadPropertyFile extends JDialog {
	private static final Logger log = Logger.getLogger(TiHubFrame_ReloadPropertyFile.class);
	
	private final JPanel panel1 = new JPanel();
	private final JLabel jLabel = new JLabel();
	private final JButton jButtonCancel = new JButton();
	private final JButton jButtonOK = new JButton();

	/** constructor */
	public TiHubFrame_ReloadPropertyFile(final Frame frame, final String title, final boolean modal) {
		super(frame, title, modal);
		try {
			jbInit();
			pack();
		} catch (final Exception ex) {
			// ex.printStackTrace();
			log.error(ex);
			// TiHubCommon.getErrorLog().write("TiHubFrame_ReloadPropertyFile.TiHubFrame_ReloadPropertyFle "+ex.toString());
		}
	}

	/** constructor */
	public TiHubFrame_ReloadPropertyFile() {
		this(null, "", false);
	}

	/** init the GUI component */
	private void jbInit() throws Exception {
		this.panel1.setLayout(null);
		this.panel1.setPreferredSize(new Dimension(400, 250));
		// panel1.setMinimumSize(new Dimension(300,400));
		// panel1.setMaximumSize(new Dimension(300,400));
		// jLabel.setFont(new java.awt.Font("Dialog", 1, 15));
		this.jLabel.setText("Do you want to reload property file?");
		this.jLabel.setBounds(new Rectangle(54, 98, 261, 26));
		this.jButtonCancel.setBounds(new Rectangle(66, 150, 80, 31));
		// jButtonCancel.setFont(new java.awt.Font("Dialog", 1, 13));
		this.jButtonCancel.setText("Cancel");
		this.jButtonCancel.addActionListener(new TiHubFrame_ReloadPropertyFile_jButtonCancel_actionAdapter(this));
		this.jButtonOK.setBounds(new Rectangle(179, 150, 92, 32));
		// jButtonOK.setFont(new java.awt.Font("Dialog", 1, 13));
		this.jButtonOK.setText("OK");
		this.jButtonOK.addActionListener(new TiHubFrame_ReloadPropertyFile_jButtonOK_actionAdapter(this));
		setResizable(false);
		getContentPane().add(this.panel1);
		this.panel1.add(this.jButtonCancel, null);
		this.panel1.add(this.jButtonOK, null);
		this.panel1.add(this.jLabel, null);
	}

	/** Close the dialog */
	void cancel() {
		dispose();
	}

	/** cancel button */
	void jButtonCancel_actionPerformed(final ActionEvent e) {
		cancel();
	}

	/** ok button */
	void jButtonOK_actionPerformed(final ActionEvent e) {
		TiHubConstant.readProperties();
		cancel();
	}
}

class TiHubFrame_ReloadPropertyFile_jButtonCancel_actionAdapter implements java.awt.event.ActionListener {
	TiHubFrame_ReloadPropertyFile adaptee;

	TiHubFrame_ReloadPropertyFile_jButtonCancel_actionAdapter(final TiHubFrame_ReloadPropertyFile adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jButtonCancel_actionPerformed(e);
	}
}

class TiHubFrame_ReloadPropertyFile_jButtonOK_actionAdapter implements java.awt.event.ActionListener {
	TiHubFrame_ReloadPropertyFile adaptee;

	TiHubFrame_ReloadPropertyFile_jButtonOK_actionAdapter(final TiHubFrame_ReloadPropertyFile adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jButtonOK_actionPerformed(e);
	}
}