package itransport.tim.gui;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub GUI about box.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun (Tony Lee in traffic.smart)
 * @version 1.0
 */

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.apache.log4j.Logger;

public class TiHubFrame_AboutBox extends JDialog implements ActionListener {
	private static final Logger log = Logger.getLogger(TiHubFrame_AboutBox.class);

	private final JPanel panel1 = new JPanel();
	private final JPanel panel2 = new JPanel();
	private final JPanel insetsPanel1 = new JPanel();
	private final JPanel insetsPanel2 = new JPanel();
	private final JPanel insetsPanel3 = new JPanel();
	private final JButton button1 = new JButton();
	private final JLabel imageLabel = new JLabel();
	private final JLabel label1 = new JLabel();
	private final JLabel label2 = new JLabel();
	private final JLabel label3 = new JLabel();
	private final JLabel label4 = new JLabel();
	private final BorderLayout borderLayout1 = new BorderLayout();
	private final BorderLayout borderLayout2 = new BorderLayout();
	private final FlowLayout flowLayout1 = new FlowLayout();
	private final GridLayout gridLayout1 = new GridLayout();
	private final String product = "";
	private final String version = "5.11";
	private final String copyright = "Copyright (c) 2005";
	private final String comments = "";

	/** constructor */
	public TiHubFrame_AboutBox(final Frame parent) {
		super(parent);
		enableEvents(AWTEvent.WINDOW_EVENT_MASK);
		try {
			jbInit();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubFrame_AboutBox.TiHubFrame_AboutBox "+e.toString());
		}
		pack();
	}

	/** Component initialization */
	private void jbInit() throws Exception {
		// imageLabel.setIcon(new ImageIcon(AppFrame_AboutBox.class.getResource("[Your Image]")));
		setTitle("About");
		setResizable(false);
		this.panel1.setLayout(this.borderLayout1);
		this.panel2.setLayout(this.borderLayout2);
		this.insetsPanel1.setLayout(this.flowLayout1);
		this.insetsPanel2.setLayout(this.flowLayout1);
		this.insetsPanel2.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		this.gridLayout1.setRows(4);
		this.gridLayout1.setColumns(1);
		this.label1.setText(this.product);
		this.label2.setText(this.version);
		this.label3.setText(this.copyright);
		this.label4.setText(this.comments);
		this.insetsPanel3.setLayout(this.gridLayout1);
		this.insetsPanel3.setBorder(BorderFactory.createEmptyBorder(10, 60, 10, 10));
		this.button1.setText("Ok");
		this.button1.addActionListener(this);
		this.button1.addActionListener(this);
		this.insetsPanel2.add(this.imageLabel, null);
		this.panel2.add(this.insetsPanel2, BorderLayout.WEST);
		getContentPane().add(this.panel1, null);
		this.insetsPanel3.add(this.label1, null);
		this.insetsPanel3.add(this.label2, null);
		this.insetsPanel3.add(this.label3, null);
		this.insetsPanel3.add(this.label4, null);
		this.panel2.add(this.insetsPanel3, BorderLayout.CENTER);
		this.insetsPanel1.add(this.button1, null);
		this.panel1.add(this.insetsPanel1, BorderLayout.SOUTH);
		this.panel1.add(this.panel2, BorderLayout.NORTH);
	}

	/** Overridden so we can exit when window is closed */
	protected void processWindowEvent(final WindowEvent e) {
		if (e.getID() == WindowEvent.WINDOW_CLOSING) {
			cancel();
		}
		super.processWindowEvent(e);
	}

	/** Close the dialog */
	void cancel() {
		dispose();
	}

	/** Close the dialog on a button event */
	public void actionPerformed(final ActionEvent e) {
		if (e.getSource() == this.button1) {
			cancel();
		}
	}
}