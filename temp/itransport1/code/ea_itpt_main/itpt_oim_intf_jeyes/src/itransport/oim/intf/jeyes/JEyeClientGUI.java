package itransport.oim.intf.jeyes;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;

import org.apache.log4j.Logger;

import JE_ITPT.JeEqtFaultStruct;

import com.borland.jbcl.layout.XYConstraints;
import com.borland.jbcl.layout.XYLayout;

/**
 * <p>Title: </p>
 * <p>Description: This is the GUI of testing stub</p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class JEyeClientGUI
extends JFrame {
	private static Logger log = Logger.getLogger(JEyeClientGUI.class);
	BorderLayout borderLayout1 = new BorderLayout();
	JPanel jPanel1 = new JPanel();
	JPanel jPanel2 = new JPanel();
	JLabel jLabel1 = new JLabel();
	JLabel jLabel2 = new JLabel();
	JLabel jLabel5 = new JLabel();
	JTextField txtFailure = new JTextField();
	JLabel jLabel6 = new JLabel();
	JTextField txtProblem = new JTextField();
	JTextField txtEqt = new JTextField();
	JPanel jPanel3 = new JPanel();
	JRadioButton rdNew = new JRadioButton();
	JRadioButton rdClear = new JRadioButton();
	JButton jButton1 = new JButton();
	JButton jButton2 = new JButton();
	XYLayout xYLayout1 = new XYLayout();
	XYLayout xYLayout2 = new XYLayout();
	Border border1;
	Border border2;

	public JEyeClientGUI() {
		try {
			jbInit();
		}
		catch (Exception ex) {
			log.error(ex);
		}
	}

	void jbInit() throws Exception {
		border1 = BorderFactory.createLineBorder(Color.white,1);
		border2 = BorderFactory.createBevelBorder(BevelBorder.RAISED,Color.white,Color.white,new Color(103, 101, 98),new Color(148, 145, 140));
		this.getContentPane().setLayout(borderLayout1);
		jPanel2.setAlignmentX( (float) 0.0);
		jPanel2.setAlignmentY( (float) 0.0);
		jPanel2.setBorder(null);
		jPanel2.setMinimumSize(new Dimension(110, 110));
		jPanel2.setPreferredSize(new Dimension(100, 100));
		jPanel2.setLayout(xYLayout2);
		jPanel1.setBorder(BorderFactory.createEtchedBorder());
		jPanel1.setMinimumSize(new Dimension(110, 110));
		jPanel1.setPreferredSize(new Dimension(310, 110));
		jPanel1.setLayout(xYLayout1);
		jLabel1.setText("Equipment_code:");
		jLabel2.setText("Eqt_attribute:");
		jLabel5.setText("Problem_code:");
		txtFailure.setBorder(BorderFactory.createLineBorder(Color.black));
		txtFailure.setPreferredSize(new Dimension(69, 12));
		txtFailure.setText("JE_CAM");
		txtFailure.addMouseListener(new JEyeClientGUI_txtFailure_mouseAdapter(this));
		jLabel6.setText("Failure_class:");
		txtProblem.setBorder(BorderFactory.createLineBorder(Color.black));
		txtProblem.setText("JE_BO");
		txtProblem.addMouseListener(new JEyeClientGUI_txtProblem_mouseAdapter(this));
		txtEqt.setBorder(BorderFactory.createLineBorder(Color.black));
		txtEqt.setMinimumSize(new Dimension(6, 12));
		txtEqt.setPreferredSize(new Dimension(12, 12));
		txtEqt.setText("JE_CAM_100401");
		txtEqt.setHorizontalAlignment(SwingConstants.LEFT);
		txtEqt.addMouseListener(new JEyeClientGUI_txtEqt_mouseAdapter(this));
		jPanel3.setBorder(BorderFactory.createLineBorder(Color.black));
		rdNew.setEnabled(true);
		rdNew.setSelected(true);
		rdNew.setText("Alarm New");
		rdNew.addActionListener(new JEyeClientGUI_rdNew_actionAdapter(this));
		rdClear.setText("Alarm Clear");
		rdClear.addActionListener(new JEyeClientGUI_rdClear_actionAdapter(this));
		jButton1.setBorder(BorderFactory.createLineBorder(Color.black));
		jButton1.setMnemonic('S');
		jButton1.setText("Send");
		jButton1.addActionListener(new JEyeClientGUI_jButton1_actionAdapter(this));
		jButton2.setBorder(BorderFactory.createLineBorder(Color.black));
		jButton2.setText("Exit");
		jButton2.addActionListener(new JEyeClientGUI_jButton2_actionAdapter(this));
		borderLayout1.setHgap(12);
		borderLayout1.setVgap(12);
		this.addWindowListener(new JEyeClientGUI_this_windowAdapter(this));
		this.setResizable(false);
		this.getContentPane().add(jPanel1, BorderLayout.WEST);
		jPanel3.add(rdNew, null);
		jPanel3.add(rdClear, null);
		jPanel1.add(txtEqt, new XYConstraints(117, 19, 155, 34));
		jPanel1.add(jLabel1, new XYConstraints(5, 16, 112, 45));
		jPanel1.add(jLabel6, new XYConstraints(5, 79, 99, 37));
		jPanel1.add(txtFailure, new XYConstraints(117, 82, 155, 32));
		jPanel1.add(jLabel5, new XYConstraints(5, 140, 97, 39));
		jPanel1.add(txtProblem, new XYConstraints(115, 141, 155, 32));
		jPanel1.add(jLabel2, new XYConstraints(3, 201, 97, 38));
		jPanel1.add(jPanel3, new XYConstraints(112, 195, 155, 78));
		this.getContentPane().add(jPanel2, BorderLayout.CENTER);
		jPanel2.add(jButton1, new XYConstraints(0, 165, 100, 40));
		jPanel2.add(jButton2, new XYConstraints(0, 231, 100, 39));

		this.setSize(new Dimension(434, 302));
	}

	void this_windowClosed(WindowEvent e) {
		System.exit(0);
	}

	void jButton1_actionPerformed(ActionEvent e) {
		final JeEqtFaultStruct data = new JeEqtFaultStruct();
		data.equipment_code = this.txtEqt.getText();
		data.failure_class = this.txtFailure.getText();
		data.problem_code = this.txtProblem.getText();
		data.detection_date = System.currentTimeMillis();
		if (this.rdClear.isSelected())
			data.eqt_attribute = "0";
		else
			data.eqt_attribute = "1";

		//we should use invoker later to avoid blocking the swing gui thread
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				JEyeClient.sendAlarm(data);
			}
		});
	}

	void jButton2_actionPerformed(ActionEvent e) {
		this.dispose();
	}

	void rdNew_actionPerformed(ActionEvent e) {
		if (this.rdNew.isSelected())
			this.rdClear.setSelected(false);
		else
			this.rdClear.setSelected(true);
	}

	void rdClear_actionPerformed(ActionEvent e) {
		if (this.rdClear.isSelected())
			this.rdNew.setSelected(false);
		else
			this.rdNew.setSelected(true);
	}

	void txtEqt_mouseEntered(MouseEvent e) {
		if (e.getSource() instanceof JComponent) {
			JComponent c = (JComponent) e.getSource();
			Border d = BorderFactory.createLineBorder(Color.blue);
			c.setBorder(d);
		}
	}

	void txtEqt_mouseExited(MouseEvent e) {
		if (e.getSource() instanceof JComponent) {
			JComponent c = (JComponent) e.getSource();
			Border d = BorderFactory.createLineBorder(Color.black);
			c.setBorder(d);
		}
	}
}

class JEyeClientGUI_this_windowAdapter
extends java.awt.event.WindowAdapter {
	JEyeClientGUI adaptee;

	JEyeClientGUI_this_windowAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}

	public void windowClosed(WindowEvent e) {
		adaptee.this_windowClosed(e);
	}
}

class JEyeClientGUI_jButton1_actionAdapter
implements java.awt.event.ActionListener {
	JEyeClientGUI adaptee;

	JEyeClientGUI_jButton1_actionAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(ActionEvent e) {
		adaptee.jButton1_actionPerformed(e);
	}
}

class JEyeClientGUI_jButton2_actionAdapter
implements java.awt.event.ActionListener {
	JEyeClientGUI adaptee;

	JEyeClientGUI_jButton2_actionAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(ActionEvent e) {
		adaptee.jButton2_actionPerformed(e);
	}
}

class JEyeClientGUI_rdNew_actionAdapter
implements java.awt.event.ActionListener {
	JEyeClientGUI adaptee;

	JEyeClientGUI_rdNew_actionAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(ActionEvent e) {
		adaptee.rdNew_actionPerformed(e);
	}
}

class JEyeClientGUI_rdClear_actionAdapter
implements java.awt.event.ActionListener {
	JEyeClientGUI adaptee;

	JEyeClientGUI_rdClear_actionAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(ActionEvent e) {
		adaptee.rdClear_actionPerformed(e);
	}
}

class JEyeClientGUI_txtEqt_mouseAdapter extends java.awt.event.MouseAdapter {
	JEyeClientGUI adaptee;

	JEyeClientGUI_txtEqt_mouseAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}
	public void mouseEntered(MouseEvent e) {
		adaptee.txtEqt_mouseEntered(e);
	}
	public void mouseExited(MouseEvent e) {
		adaptee.txtEqt_mouseExited(e);
	}
}

class JEyeClientGUI_txtFailure_mouseAdapter extends java.awt.event.MouseAdapter {
	JEyeClientGUI adaptee;

	JEyeClientGUI_txtFailure_mouseAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}
	public void mouseEntered(MouseEvent e) {
		adaptee.txtEqt_mouseEntered(e);
	}
	public void mouseExited(MouseEvent e) {
		adaptee.txtEqt_mouseExited(e);
	}
}

class JEyeClientGUI_txtProblem_mouseAdapter extends java.awt.event.MouseAdapter {
	JEyeClientGUI adaptee;

	JEyeClientGUI_txtProblem_mouseAdapter(JEyeClientGUI adaptee) {
		this.adaptee = adaptee;
	}
	public void mouseEntered(MouseEvent e) {
		adaptee.txtEqt_mouseEntered(e);
	}
	public void mouseExited(MouseEvent e) {
		adaptee.txtEqt_mouseExited(e);
	}
}
