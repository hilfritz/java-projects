package itransport.oim.intf.ers;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import org.apache.log4j.Logger;
/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

public class GUI extends JFrame {
	private static final long serialVersionUID = 1L;
	private static Logger log = Logger.getLogger(GUI.class);
	JPanel jPanel1 = new JPanel();
	JButton jButton1 = new JButton();
	public static boolean _ready = false;
	String[] signID = {"ers_08101","ers_05636","ers_05635","ers_05631","ers_05622","ers_05613","ers_05207","ers_05201"};
	JComboBox jComboBox1 = new JComboBox(signID);
	JLabel jLabel1 = new JLabel();
	String[] code = {"3","1003","4","1004","5","1005","6","1006","7","1007","8",
			"1008","9","1009","1107","1108"};
	JComboBox jComboBox2 = new JComboBox(code);
	JLabel jLabel2 = new JLabel();
	JPanel jPanel2 = new JPanel();
	GridLayout gridLayout1 = new GridLayout();
	JPanel jPanel3 = new JPanel();
	JComboBox jComboBox3 = new JComboBox(signID);
	JLabel jLabel3 = new JLabel();
	ButtonGroup group = new ButtonGroup();
	JRadioButton jRadioButton1 = new JRadioButton();
	JRadioButton jRadioButton2 = new JRadioButton();
	JButton jButton2 = new JButton();

	public GUI() {
		try {
			jbInit();
		}
		catch(Exception e) {
			log.error(e);
		}
	}
	private void jbInit() throws Exception {
		jButton1.setText("send a alarm");
		jButton1.addActionListener(new GUI_jButton1_actionAdapter(this));
		jLabel1.setText("ID: ");
		jLabel2.setText("Code: ");
		jComboBox1.setPreferredSize(new Dimension(100, 24));
		jComboBox2.setMinimumSize(new Dimension(54, 24));
		jComboBox2.setPreferredSize(new Dimension(50, 24));
		jPanel1.setLayout(gridLayout1);
		jPanel1.setMaximumSize(new Dimension(32767, 32767));
		gridLayout1.setColumns(1);
		gridLayout1.setRows(2);
		jLabel3.setText("ID: ");
		jRadioButton1.setSelected(true);
		jRadioButton1.setText("On");
		jRadioButton2.setText("OFF");
		jButton2.setText("Refresh");
		jButton2.addActionListener(new GUI_jButton2_actionAdapter(this));
		this.getContentPane().add(jPanel1, BorderLayout.CENTER);
		jPanel2.add(jLabel1, null);
		jPanel2.add(jComboBox1, null);
		jPanel2.add(jLabel2, null);
		jPanel2.add(jComboBox2, null);
		jPanel2.add(jButton1, null);
		jPanel1.add(jPanel3, null);
		jPanel3.add(jLabel3, null);
		jPanel3.add(jComboBox3, null);
		jPanel3.add(jRadioButton1, null);
		jPanel3.add(jRadioButton2, null);
		jPanel3.add(jButton2, null);
		jPanel1.add(jPanel2, null);
		group.add(jRadioButton1);
		group.add(jRadioButton2);
		jRadioButton1.setActionCommand("on");
		jRadioButton2.setActionCommand("off");
		_ready = true;
	}

	void jButton1_actionPerformed(ActionEvent e) {
		long time = System.currentTimeMillis();
		String sign_id = jComboBox1.getSelectedItem().toString();
		String code = jComboBox2.getSelectedItem().toString();
		String msg = "<ersdata seq_id=\"2\" type=\"alarm\" ts="+time+"><signid>"+sign_id
		+"</signid><timestamp>"+time+"</timestamp><type>"+code
		+"</type><message>power supply failure</message></ersdata>";
		Processer.processERSMsg(msg);
	}

	void jButton2_actionPerformed(ActionEvent e) {
		long time = System.currentTimeMillis();
		String sign_id = jComboBox3.getSelectedItem().toString();
		String msg;
		if(group.getSelection().getActionCommand().equalsIgnoreCase("on")){
			msg = "<ersdata seq_id=\"2\" type=\"status\" ts="+time+"><signid>"+sign_id
			+"</signid><timestamp>"+time+"</timestamp><type>"+2
			+"</type><message>LED control sign on</message></ersdata>";

		}else{
			msg = "<ersdata seq_id=\"2\" type=\"status\" ts="+time+"><signid>"+sign_id
			+"</signid><timestamp>"+time+"</timestamp><type>"+1002
			+"</type><message>LED control sign off</message></ersdata>";

		}
		Processer.processERSMsg(msg);
	}
}

class GUI_jButton1_actionAdapter implements java.awt.event.ActionListener {
	GUI adaptee;

	GUI_jButton1_actionAdapter(GUI adaptee) {
		this.adaptee = adaptee;
	}
	public void actionPerformed(ActionEvent e) {
		adaptee.jButton1_actionPerformed(e);
	}
}

class GUI_jButton2_actionAdapter implements java.awt.event.ActionListener {
	GUI adaptee;

	GUI_jButton2_actionAdapter(GUI adaptee) {
		this.adaptee = adaptee;
	}
	public void actionPerformed(ActionEvent e) {
		adaptee.jButton2_actionPerformed(e);
	}
}