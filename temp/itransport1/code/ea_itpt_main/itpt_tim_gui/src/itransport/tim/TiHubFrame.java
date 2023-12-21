package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is the TI-Hub GUI frame.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.WindowEvent;

import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import itransport.tim.common.TiHubCommon;
import itransport.tim.common.TiHubCommonCorba;
import itransport.tim.utils.TiHubConstant;

public class TiHubFrame extends JFrame {
	private JPanel contentPane;
	private final JMenuBar jMenuBar1 = new JMenuBar();
	private final JMenu jMenuFile = new JMenu();
	private final JMenuItem jMenuFileExit = new JMenuItem();
	private final JMenu jMenuHelp = new JMenu();
	private final JMenuItem jMenuHelpAbout = new JMenuItem();
	private final BorderLayout borderLayout1 = new BorderLayout();
	private final JMenu jMenuOption = new JMenu();
	private final JMenu jMenuDiss = new JMenu();
	private final JCheckBoxMenuItem jCheckBoxMenuWeb = new JCheckBoxMenuItem();
	// private JCheckBoxMenuItem jCheckBoxMenuTelecom = new JCheckBoxMenuItem();
	private final JCheckBoxMenuItem jCheckBoxMenuInference = new JCheckBoxMenuItem();
	private final JCheckBoxMenuItem jCheckBoxMenuDissemination = new JCheckBoxMenuItem();
	private final JCheckBoxMenuItem jCheckBoxMenuSimulation = new JCheckBoxMenuItem();
	private final JCheckBoxMenuItem jCheckBoxMenuDissIR = new JCheckBoxMenuItem();
	private final JMenu jMenuChangeParam = new JMenu();
	private final JMenuItem jMenuReloadPropertyFile = new JMenuItem();
	// added by Wang Dongyun on 20050131 for KPE
	private final JMenuItem jMenuReloadTTConfigFile = new JMenuItem();

	/** constructor */
	public TiHubFrame() {
		enableEvents(AWTEvent.WINDOW_EVENT_MASK);
		try {
			jbInit();
		} catch (final Exception e) {
			TiHubCommon.getErrorLog().write(e);
			// e.printStackTrace();
			// TiHubCommon.getErrorLog().write("TiHubFrame.TiHubFrame "+e.toString());
		}
	}

	/** TI-Hub GUI Component initialization */
	private void jbInit() throws Exception {
		// setIconImage(Toolkit.getDefaultToolkit().createImage(AppFrame.class.getResource("[Your Icon]")));
		this.contentPane = (JPanel) getContentPane();
		this.contentPane.setLayout(this.borderLayout1);
		// this.setSize(new Dimension(620, 620));
		// this.setSize(new Dimension(740, 730));
		// this.setSize(new Dimension(1140, 730));
		this.setSize(new Dimension(1110, 720));
		setTitle("i-transport:TI-Hub");
		this.jMenuFile.setText("File");
		this.jMenuFileExit.setText("Exit");
		this.jMenuFileExit.addActionListener(new TiHubFrame_jMenuFileExit_ActionAdapter(this));
		this.jMenuHelp.setText("Help");
		this.jMenuHelpAbout.setText("About");
		this.jMenuHelpAbout.addActionListener(new TiHubFrame_jMenuHelpAbout_ActionAdapter(this));
		this.jMenuOption.setText("Option");
		// jCheckBoxMenuWeb.setSelected(true);
		this.jCheckBoxMenuWeb.setSelected(TiHubCommon.isSendWebFlag());
		// System.out.println("WEB server:"+TiHubConstant.getSendWEBFlag());
		this.jCheckBoxMenuWeb.setText("Web Server");
		this.jCheckBoxMenuWeb.addItemListener(new TiHubFrame_jCheckBoxMenuWeb_itemAdapter(this));
		// jCheckBoxMenuTelecom.setSelected(true);
		// jCheckBoxMenuTelecom.setText("Telecom Server");
		// jCheckBoxMenuTelecom.addItemListener(new TiHubFrame_jCheckBoxMenuTelecom_itemAdapter(this));
		// jCheckBoxMenuInference.setSelected(true);
		// jCheckBoxMenuInference.setText("Inference Module");
		// jCheckBoxMenuInference.addItemListener(new TiHubFrame_jCheckBoxMenuInference_itemAdapter(this));
		this.jCheckBoxMenuDissemination.setSelected(true);
		this.jCheckBoxMenuDissemination.setText("Dissemination Server");
		this.jCheckBoxMenuDissemination.addItemListener(new TiHubFrame_jCheckBoxMenuDissemination_itemAdapter(this));
		// jCheckBoxMenuSimulation.setSelected(true);
		this.jCheckBoxMenuSimulation.setSelected(TiHubCommon.isSendSimulationFlag());
		// System.out.println("SIM Server:"+TiHubConstant.getSendSIMFlag());
		this.jCheckBoxMenuSimulation.setText("Simulation Module");
		this.jCheckBoxMenuSimulation.addItemListener(new TiHubFrame_jCheckBoxMenuSimulation_itemAdapter(this));
		this.jMenuDiss.setText("Diss Server Sending");
		this.jCheckBoxMenuDissIR.setSelected(true);
		this.jCheckBoxMenuDissIR.setText("IR");
		this.jCheckBoxMenuDissIR.addItemListener(new TiHubFrame_jCheckBoxMenuDissIR_itemAdapter(this));
		this.jMenuChangeParam.setText("Reload Data");
		this.jMenuReloadPropertyFile.addActionListener(new TiHubFrame_jMenuReloadPropertyFile_ActionAdapter(this));
		this.jMenuReloadPropertyFile.setActionCommand("Reload Property File");
		this.jMenuReloadPropertyFile.setText("Reload Property File");
		// added by Wang Dongyun on 20050131 for KPE
		this.jMenuReloadTTConfigFile.addActionListener(new TiHubFrame_jMenuReloadTTConfigFile_ActionAdapter(this));
		this.jMenuReloadTTConfigFile.setActionCommand("Reload Travel Time Config File");
		this.jMenuReloadTTConfigFile.setText("Reload Travel Time Config File");
		//
		this.jMenuFile.add(this.jMenuFileExit);
		this.jMenuHelp.add(this.jMenuHelpAbout);
		this.jMenuBar1.add(this.jMenuFile);
		this.jMenuBar1.add(this.jMenuOption);
		this.jMenuBar1.add(this.jMenuDiss);
		this.jMenuBar1.add(this.jMenuChangeParam);
		this.jMenuBar1.add(this.jMenuHelp);
		this.jMenuOption.add(this.jCheckBoxMenuWeb);
		// jMenuOption.add(jCheckBoxMenuTelecom);
		this.jMenuOption.add(this.jCheckBoxMenuDissemination);
		this.jMenuOption.add(this.jCheckBoxMenuInference);
		this.jMenuOption.add(this.jCheckBoxMenuSimulation);
		this.jMenuDiss.add(this.jCheckBoxMenuDissIR);
		this.jMenuChangeParam.add(this.jMenuReloadPropertyFile);
		// added by Wang Dongyun on 20050131 for KPE
		this.jMenuChangeParam.add(this.jMenuReloadTTConfigFile);
		//
		setJMenuBar(this.jMenuBar1);
	}

	/** File | Exit action performed */
	public void jMenuFileExit_actionPerformed(final ActionEvent e) {
		System.exit(0);
	}

	/** Help | About action performed */
	public void jMenuHelpAbout_actionPerformed(final ActionEvent e) {
		final TiHubFrame_AboutBox dlg = new TiHubFrame_AboutBox(this);
		final Dimension dlgSize = dlg.getPreferredSize();
		final Dimension frmSize = getSize();
		final Point loc = getLocation();
		dlg.setLocation((frmSize.width - dlgSize.width) / 2 + loc.x, (frmSize.height - dlgSize.height) / 2 + loc.y);
		dlg.setModal(true);
		dlg.show();
	}

	/** Overridden so we can exit when window is closed */
	protected void processWindowEvent(final WindowEvent e) {
		super.processWindowEvent(e);
		if (e.getID() == WindowEvent.WINDOW_CLOSING) {
			jMenuFileExit_actionPerformed(null);
		}
	}

	/** user check or uncheck Option | Web Server */
	void jCheckBoxMenuWeb_itemStateChanged(final ItemEvent e) {
		if (e.getStateChange() == ItemEvent.SELECTED) {
			TiHubCommon.setSendWebFlag(true);
			// System.out.println("Web is selected");
			TiHubCommon.getErrorLog().write("Web is selected");
		} else {
			TiHubCommon.setSendWebFlag(false);
			synchronized (TiHubCurrTrafficInfo.getWebAlarmList()) {
				TiHubCurrTrafficInfo.getWebAlarmList().clear();
			}
			synchronized (TiHubCurrTrafficInfo._Web_IncidentList) {
				TiHubCurrTrafficInfo._Web_IncidentList.clear();
			}
			// added by Wang Dongyun on 06/06/2005
			for (int i = 0; i < TiHubConstant.getNoWebServer(); i++) {
				TiHubCommonCorba.getWebServerTrafInfoCons()[i] = null;
			}
			//
			// System.out.println("web is not selected");
			TiHubCommon.getErrorLog().write("web is not selected");
		}
	}

	// void jCheckBoxMenuTelecom_itemStateChanged(ItemEvent e)
	// {
	// if (e.getStateChange()==ItemEvent.SELECTED)
	// {
	// TiHubApp._sendTelecomFlag = true;
	// System.out.println("Telco Server is selected");
	// }
	// else
	// {
	// TiHubApp._sendTelecomFlag = false;
	// System.out.println("Telco Server is not selected");
	// }
	// }
	/** user check or uncheck Option | Dissemination Server */
	void jCheckBoxMenuDissemination_itemStateChanged(final ItemEvent e) {
		if (e.getStateChange() == ItemEvent.SELECTED) {
			TiHubCommon.setSendDisseminationFlag(true);
			// System.out.println("Dissemination is selected");
			TiHubCommon.getErrorLog().write("Dissemination is selected");
		} else {
			TiHubCommon.setSendDisseminationFlag(false);
			synchronized (TiHubCurrTrafficInfo.getDissAlarmList()) {
				TiHubCurrTrafficInfo.getDissAlarmList().clear();
			}
			synchronized (TiHubCurrTrafficInfo._Diss_IncidentList) {
				TiHubCurrTrafficInfo._Diss_IncidentList.clear();
			}
			synchronized (TiHubCurrTrafficInfo.getDissVMSList()) {
				TiHubCurrTrafficInfo.getDissVMSList().clear();
			}
			// added by Wang Dongyun on 06/06/2005
			// modified by ST on 05/01/2010
			TiHubCommonCorba.setDISSServer(null);
			//
			// System.out.println("Dissemination is not seleted");
			TiHubCommon.getErrorLog().write("Dissemination is not seleted");
		}
	}

	// void jCheckBoxMenuInference_itemStateChanged(ItemEvent e)
	// {
	// if (e.getStateChange()==ItemEvent.SELECTED)
	// {
	// TiHubApp._sendInferenceFlag = true;
	// System.out.println("Inference is selected");
	// }
	// else
	// {
	// TiHubApp._sendInferenceFlag = false;
	// System.out.println("Inference is not seleted");
	// }
	// }
	/** user check or uncheck Option | Simulation Model */
	void jCheckBoxMenuSimulation_itemStateChanged(final ItemEvent e) {
		if (e.getStateChange() == ItemEvent.SELECTED) {
			TiHubCommon.setSendSimulationFlag(true);
			// System.out.println("Simulation is selected");
			TiHubCommon.getErrorLog().write("Simulation is selected");
		} else {
			TiHubCommon.setSendSimulationFlag(false);
			// System.out.println("Simulation is not seleted");
			TiHubCommon.getErrorLog().write("Simulation is not seleted");
		}
	}

	/** user check or uncheck Diss Server Sending | IR */
	void jCheckBoxMenuDissIR_itemStateChanged(final ItemEvent e) {
		if (e.getStateChange() == ItemEvent.SELECTED) {
			TiHubCommon.setSendDissIR(true);
			// System.out.println("Dissemination IR is selected");
			TiHubCommon.getErrorLog().write("Dissemination IR is selected");
		} else {
			TiHubCommon.setSendDissIR(false);
			synchronized (TiHubCurrTrafficInfo._Diss_IncidentList) {
				TiHubCurrTrafficInfo._Diss_IncidentList.clear();
			}
			// System.out.println("Dissemination IR is not selected");
			TiHubCommon.getErrorLog().write("Dissemination IR is not selected");
		}
	}

	/** user select Reload Data | Reload Property File */
	void jMenuReloadPropertyFile_actionPerformed(final ActionEvent e) {
		// TiHubFrame_AboutBox dlg = new TiHubFrame_AboutBox(this);
		final TiHubFrame_ReloadPropertyFile dlg = new TiHubFrame_ReloadPropertyFile(this, "Reload Property File", false);
		final Dimension dlgSize = dlg.getPreferredSize();
		final Dimension frmSize = getSize();
		final Point loc = getLocation();
		dlg.setLocation((frmSize.width - dlgSize.width) / 2 + loc.x, (frmSize.height - dlgSize.height) / 2 + loc.y);
		dlg.setModal(true);
		dlg.show();
	}

	/**
	 * user select Reload Data | Reload Travel Time Config File added by Wang Dongyun for KPE
	 */
	void jMenuReloadTTConfigFile_actionPerformed(final ActionEvent e) {
		// TiHubFrame_AboutBox dlg = new TiHubFrame_AboutBox(this);
		final TiHubFrame_ReloadTTConfigFile dlg = new TiHubFrame_ReloadTTConfigFile(this,
				"Reload Travel Time Config File", false);
		final Dimension dlgSize = dlg.getPreferredSize();
		final Dimension frmSize = getSize();
		final Point loc = getLocation();
		dlg.setLocation((frmSize.width - dlgSize.width) / 2 + loc.x, (frmSize.height - dlgSize.height) / 2 + loc.y);
		dlg.setModal(true);
		dlg.show();
	}
}

/** user click on File | Exit */
class TiHubFrame_jMenuFileExit_ActionAdapter implements ActionListener {
	TiHubFrame adaptee;

	TiHubFrame_jMenuFileExit_ActionAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jMenuFileExit_actionPerformed(e);
	}
}

class TiHubFrame_jMenuHelpAbout_ActionAdapter implements ActionListener {
	TiHubFrame adaptee;

	TiHubFrame_jMenuHelpAbout_ActionAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jMenuHelpAbout_actionPerformed(e);
	}
}

class TiHubFrame_jCheckBoxMenuWeb_itemAdapter implements java.awt.event.ItemListener {
	TiHubFrame adaptee;

	TiHubFrame_jCheckBoxMenuWeb_itemAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void itemStateChanged(final ItemEvent e) {
		this.adaptee.jCheckBoxMenuWeb_itemStateChanged(e);
	}
}

// class TiHubFrame_jCheckBoxMenuTelecom_itemAdapter implements java.awt.event.ItemListener
// {
// TiHubFrame adaptee;
//
// TiHubFrame_jCheckBoxMenuTelecom_itemAdapter(TiHubFrame adaptee)
// {
// this.adaptee = adaptee;
// }
// public void itemStateChanged(ItemEvent e)
// {
// adaptee.jCheckBoxMenuTelecom_itemStateChanged(e);
// }
// }

class TiHubFrame_jCheckBoxMenuDissemination_itemAdapter implements java.awt.event.ItemListener {
	TiHubFrame adaptee;

	TiHubFrame_jCheckBoxMenuDissemination_itemAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void itemStateChanged(final ItemEvent e) {
		this.adaptee.jCheckBoxMenuDissemination_itemStateChanged(e);
	}
}

// class TiHubFrame_jCheckBoxMenuInference_itemAdapter implements java.awt.event.ItemListener
// {
// TiHubFrame adaptee;
//
// TiHubFrame_jCheckBoxMenuInference_itemAdapter(TiHubFrame adaptee)
// {
// this.adaptee = adaptee;
// }
// public void itemStateChanged(ItemEvent e)
// {
// adaptee.jCheckBoxMenuInference_itemStateChanged(e);
// }
// }

class TiHubFrame_jCheckBoxMenuSimulation_itemAdapter implements java.awt.event.ItemListener {
	TiHubFrame adaptee;

	TiHubFrame_jCheckBoxMenuSimulation_itemAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void itemStateChanged(final ItemEvent e) {
		this.adaptee.jCheckBoxMenuSimulation_itemStateChanged(e);
	}
}

class TiHubFrame_jCheckBoxMenuDissIR_itemAdapter implements java.awt.event.ItemListener {
	TiHubFrame adaptee;

	TiHubFrame_jCheckBoxMenuDissIR_itemAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void itemStateChanged(final ItemEvent e) {
		this.adaptee.jCheckBoxMenuDissIR_itemStateChanged(e);
	}
}

class TiHubFrame_jMenuReloadPropertyFile_ActionAdapter implements java.awt.event.ActionListener {
	TiHubFrame adaptee;

	TiHubFrame_jMenuReloadPropertyFile_ActionAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jMenuReloadPropertyFile_actionPerformed(e);
	}
}

// added by Wang Dongyun on 20050131 for KPE
class TiHubFrame_jMenuReloadTTConfigFile_ActionAdapter implements java.awt.event.ActionListener {
	TiHubFrame adaptee;

	TiHubFrame_jMenuReloadTTConfigFile_ActionAdapter(final TiHubFrame adaptee) {
		this.adaptee = adaptee;
	}

	public void actionPerformed(final ActionEvent e) {
		this.adaptee.jMenuReloadTTConfigFile_actionPerformed(e);
	}
}