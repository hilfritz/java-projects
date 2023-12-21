package itransport.oim.intf.rimsro;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.Label;

import javax.swing.JDialog;
import javax.swing.JPanel;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2002</p>
 * <p>Company: </p>
 * @author: Xu YongWei
 * @version 1.0
 */

public class RIMSGUI extends JDialog implements Runnable
{
	private static Logger log = Logger.getLogger(RIMSGUI.class);
	JPanel panel1 = new JPanel();
	BorderLayout borderLayout1 = new BorderLayout();
	//Label msg = new Label();
	String msg;
	BorderLayout borderLayout2 = new BorderLayout();
	Thread m_thd;

	public RIMSGUI(Frame frame, String title, boolean modal, String m_msg) 
	{
		super(frame, title, modal);
		//msg=m_msg;
		try 
		{
			jbInit(m_msg);
			pack();
			show();
		}
		catch(Exception ex) 
		{
			log.error("RIMSGUI.RIMSGUI ",ex);
		}
	}

	public RIMSGUI(String message) 
	{
		//this(null, "", false);
		msg = message;
	}

	void jbInit(String m_msg) throws Exception 
	{
		panel1.setLayout(borderLayout1);
		//msg.setText("label1");
		panel1.setMinimumSize(new Dimension(300, 50));
		panel1.setPreferredSize(new Dimension(300, 50));
		panel1.setToolTipText("");
		this.setResizable(false);
		this.getContentPane().setLayout(borderLayout2);
		getContentPane().add(panel1, BorderLayout.CENTER);
		panel1.add(new Label(m_msg), BorderLayout.CENTER);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		//panel1.add(msg, BorderLayout.CENTER);
	}

	//public void dispose() {
	//  System.out.print("Dispose");
	//  System.exit(0);
	//}

	public void start() 
	{
		m_thd = new Thread(this);
		m_thd.start();
	}

	public void run() 
	{
		//new RIMSGUI(null,"Notice",false,msg);
	}

	public static void main(String[] argv) 
	{
		//new RIMSGUI("HEllo").start();
		RIMSGUI m_gui = new RIMSGUI(null,"Notice",false,"Hello");
		m_gui.start();
	}
}