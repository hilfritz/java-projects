package itransport.tim.gui;

/**
 * <p>Title: </p>
 * <p>Description: This class is added for KPE to reload travel time configuraiton </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: </p>
 * @author: Wang Dongyun
 * @version 1.0
 */

import itransport.tim.misc.TiHubTTCalculation;

import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.log4j.Logger;

public class TiHubFrame_ReloadTTConfigFile extends JDialog {
	private static final Logger log = Logger.getLogger(TiHubFrame_ReloadTTConfigFile.class);
	
	private final JPanel panel1 = new JPanel();
	private final JLabel jLabel = new JLabel();
	private final JButton jButtonCancel = new JButton();
	private final JButton jButtonOK = new JButton();

	/** constructor */
	public TiHubFrame_ReloadTTConfigFile(final Frame frame, final String title, final boolean modal) {
		super(frame, title, modal);
		try {
			jbInit();
			pack();
		} catch (final Exception ex) {
			log.error(ex);
		}
	}

	/** constructor */
	public TiHubFrame_ReloadTTConfigFile() {
		this(null, "", false);
	}

	/** init GUI component */
	private void jbInit() throws Exception {
		this.panel1.setLayout(null);
		this.panel1.setPreferredSize(new Dimension(400, 250));
		this.jLabel.setText("Do you want to reload KPE travle time configuration file?");
		this.jLabel.setBounds(new Rectangle(38, 101, 328, 26));
		this.jButtonCancel.setBounds(new Rectangle(73, 149, 80, 31));
		this.jButtonCancel.setText("Cancel");
		this.jButtonCancel.addActionListener(new TiHubFrame_ReloadTTConfigFile_jButtonCancel_actionAdapter(this));
		this.jButtonOK.setBounds(new Rectangle(190, 148, 92, 32));
		this.jButtonOK.setText("OK");
		this.jButtonOK.addActionListener(new TiHubFrame_ReloadTTConfigFile_jButtonOK_actionAdapter(this));
		setResizable(false);
		getContentPane().add(this.panel1);
		this.panel1.add(this.jLabel, null);
		this.panel1.add(this.jButtonOK, null);
		this.panel1.add(this.jButtonCancel, null);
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
		TiHubTTCalculation.init();
		cancel();
	}
}

class TiHubFrame_ReloadTTConfigFile_jButtonCancel_actionAdapter implements java.awt.event.ActionListener {
	TiHubFrame_ReloadTTConfigFile adaptee;

	TiHubFrame_ReloadTTConfigFile_jButtonCancel_actionAdapter(final TiHubFrame_ReloadTTConfigFile adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jButtonCancel_actionPerformed(e);
	}
}

class TiHubFrame_ReloadTTConfigFile_jButtonOK_actionAdapter implements java.awt.event.ActionListener {
	TiHubFrame_ReloadTTConfigFile adaptee;

	TiHubFrame_ReloadTTConfigFile_jButtonOK_actionAdapter(final TiHubFrame_ReloadTTConfigFile adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jButtonOK_actionPerformed(e);
	}
}