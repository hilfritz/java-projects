package itransport.tim;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is TI-HUB GUI.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang Dong Yun
 * @version 1.0
 */

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Date;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import org.apache.log4j.Logger;

public class TiHubUserInterface extends JPanel {
	private static final Logger log = Logger.getLogger(TiHubUserInterface.class);
	
	// No of "dots" to show
	protected int histSize = 4;
	// External Systems: Traffic Data
	// modifed by Wang Dongyun on 20050131 for KPE
	/*
	 * public static int EMAS =0; public static int GLIDE =1; public static int JEYES =2; public static int TrafficScan
	 * =3; public static int ERP =4; public static int EST_TRAF_DATA =5; protected String
	 * []extSysName={"EMAS","GLIDE","J-Eyes","TrafficScan","ERP","DB (Estimated traffic)"}; protected int
	 * noExtSys=extSysName.length; protected long [][]extSysTime;
	 */
	public static int EMAS = 0;
	// ST 06/08/2010: added EMAS Arterial
	public static int EMAS_ARTERIAL = 1;
	public static int KPE_MCE = 2;
	public static int ST = 3;
	public static int GLIDE = 4;
	public static int JEYES = 5;
	public static int TrafficScan = 6;
	public static int ERP = 7;
	public static int EST_TRAF_DATA = 8;
	// ST 06/08/2010: added EMAS Arterial for RP147
	protected String[] extSysName = { "EMAS", "EMAS Arterial", "KPE-MCE", "Short Tunnel", "GLIDE", "J-Eyes", "TrafficScan",
			"ERP", "DB (Estimated traffic)" };
	protected int noExtSys = this.extSysName.length;
	protected long[][] extSysTime;

	// External Systems: Incidents/Alarms/VMS
	// modified by Wang Dongyun on 20050131 for KPE
	/*
	 * public static int INC = 0; public static int ALM = 1; public static int VMS = 2; public static int RIMS = 3;
	 * protected String []extSysOtherName={"Incident", "GLIDE Alarm", "EMAS VMS", "RIMS Road Opening"}; protected int
	 * noExtSysOther=extSysOtherName.length; protected long [][]extSysOtherTime;
	 */
	public static int INC = 0;
	public static int ALM = 1;
	public static int VMS = 2;

	// ST 06/08/2010: added EMAS Arterial VMS and PGS
	public static int EMAS_ARTERIAL_VMS = 3;
	public static int PGS_VMS = 4;
	public static int KVMS = 5;
	public static int ST_VMS = 6;
	public static int RIMS = 7;

	// ST 06/08/2010: added EMAS Arterial VMS and PGS for RP147
	protected String[] extSysOtherName = { "Incident", "GLIDE Alarm", "EMAS VMS", "EMAS Arterial VMS", "PGS",
			"KPE VMS", "Short Tunnel VMS", "RIMS Road Opening" };
	protected int noExtSysOther = this.extSysOtherName.length;
	protected long[][] extSysOtherTime;

	// External Systems: Command from OI
	public static int OI_ACTION = 0;
	public static int OI_EXTSTATUS = 1;
	// public static int OI_AID_REQ = 2;
	public static int OI_AID_SET = 2;
	public static int OI_REQIP = 3;
	// protected
	// String[]OICtrlSys={"Activated AP","Ext-sys Status Change","AID Status Request","AID Status Set","Request IP"};
	protected String[] OICtrlSys = { "Activated AP", "Ext-sys Status Change", "AID Status Set", "Request IP" };
	protected int noOICtrlSys = this.OICtrlSys.length;
	protected long[][] OICtrlSysTime;

	private static boolean IP_REQ_status_ = true;

	// External Systems: Command from Traffic Expert Module
	public static int TEM_TA = 0;
	public static int TEM_IP = 1;
	public static int TEM_AID = 2;
	public static int TEM_EAID = 3;
	public static int TEM_AAID = 4;
	protected String[] TEMCtrlSys = { "TEM Traffic Alert", "TEM Plan", "AID Status", "Expressway AID Status",
			"Arterial Rd AID Status" };
	protected int noTEMCtrlSys = this.TEMCtrlSys.length;
	protected long[][] TEMCtrlSysTime;

	private static boolean AID_status_ = false;
	private static boolean TEM_EAID_status_ = false;
	private static boolean TEM_AAID_status_ = false;

	/*
	 * //External Systems: Command from Simulation public static int SIM_PERF = 0; protected
	 * String[]SIMCtrlSys={"TrfNetwkPref"}; protected int noSIMCtrlSys=SIMCtrlSys.length; protected long
	 * [][]SIMCtrlSysTime;
	 */

	/*
	 * //External Systems: Command from GIS-ADMIN public static int GIS_MAPPING = 0; public static int GIS_UPDATE = 1;
	 * public static int GIS_UPDATEREQ = 2; public static int GIS_UPDATEACK = 3; protected
	 * String[]GISCtrlSys={"Update Mapping Table","GIS Update", "GIS Update REQ", "GIS Update ACK"}; protected int
	 * noGISCtrlSys=GISCtrlSys.length; protected long [][]GISCtrlSysTime;
	 */

	// Info Disseminators: i.e. Traffic Data
	public static int WEB = 0;
	// public static int TELECOM = 1;
	public static int DISSE = 1;
	public static int CURRDB = 2;
	public static int HISTDB = 3;
	public static int INF_TRF_DATA = 4;
	// protected String []infoConName={"Web Server", "Telecom Server","Disse Server","Curr DB","Hist DB","Inference"};
	protected String[] infoConName = { "Map Server", "Disse Server", "Curr DB", "Hist DB", "Traffic Expert" };
	protected int noInfoCon = this.infoConName.length;
	protected long[][] infoConTime;

	// Info Disseminators: i.e. Incident
	public static final int WEBINC = 0;
	// public static int TELECOMINC = 1;
	public static int DISSINC = 1;
	public static int TEMINC = 2;
	public static int SIMINC = 3;
	// protected String []infoConIncName={"Web Server", "Telecom Server","Disse Server","Inference","Simulation"};
	protected String[] infoConIncName = { "Map Server", "Disse Server", "Traffic Expert", "Simulation" };
	protected int noInfoConInc = this.infoConIncName.length;
	protected long[][] infoConIncTime;

	// Info Disseminators: i.e. EMAS VMS
	// public static int TELECOMVMS = 0;
	public static int DISSVMS = 0;
	// protected String []infoConVMSName={"Telecom Server","Disse Server"};
	protected String[] infoConVMSName = { "Disse Server" };
	protected int noInfoConVMS = this.infoConVMSName.length;
	protected long[][] infoConVMSTime;

	// Info Disseminators: i.e. GLIDE technical alarms
	public static int WEBALM = 0;
	// public static int TELECOMALM = 1;
	public static int DISSALM = 1;
	// protected String []infoConAlmName={"Web Server", "Telecom Server","Disse Server"};
	protected String[] infoConAlmName = { "Map Server", "Disse Server" };
	protected int noInfoConAlm = this.infoConAlmName.length;
	protected long[][] infoConAlmTime;

	// Info Disseminators: i.e. command to OI
	public static int FD_OI = 0;
	public static int TA_OI = 1;
	public static int IP_OI = 2;
	public static int AID_OI = 3;
	public static int TEM_OI = 4;
	public static int SIM_OI = 5;
	public static int OI_OI = 6;
	// added by Wang Dongyun on 25/04/2005 for KPE
	public static int DISSEM_OI = 7;
	public static int WEB_OI = 8;
	//
	// modified by Wang Dongyun on 25/04/2005 for KPE
	// protected String []infoConOIName={"Fused Data Update","TEM Traffic Alert","TEM Plan","AID Status Change",
	// "TEM CORBA Status","SIM CORBA Status","OIE CORBA Status"};
	protected String[] infoConOIName = { "Fused Data Update", "TEM Traffic Alert", "TEM Plan", "AID Status Change",
			"TEM CORBA Status", "SIM CORBA Status", "OIE CORBA Status", "Disse CORBA Status", "Map CORBA Status" };
	//
	protected int noInfoConOI = this.infoConOIName.length;
	protected long[][] infoConOITime;

	// added by Wang Dongyun on 20050131 for KPE
	public static int TT_OI = 0;
	public static int TD_OI = 1;
	protected String[] infoConTOIName = { "Travel Time for KPE", "Fused Data for KPE" };
	protected int noInfoConTOI = this.infoConTOIName.length;
	protected long[][] infoConTOITime;

	private static boolean _TEM_CORBA_status = false;
	private static boolean _SIM_CORBA_status = false;
	private static boolean _OIE_CORBA_status = false;
	// added by Wang Dongyun on 25/04/2005 for KPE
	private static boolean _DISSEM_CORBA_status = false;
	private static boolean _WEB_CORBA_status = false;
	//

	// Info Disseminators: i.e. command to Inference
	public static int IP_TEM = 0;
	public static int EX_TEM = 1;
	// public static int AID_TEM = 2;
	public static int EAID_TEM = 2;
	public static int AAID_TEM = 3;
	// protected String
	// []infoConTEMName={"Activated AP","Ext-sys Status Change","AID Status Request","Expressway AID Status","Arterial Rd AID Status"};
	protected String[] infoConTEMName = { "Activated AP", "Ext-sys Status Change", "Expressway AID Status",
			"Arterial Rd AID Status" };
	protected int noInfoConTEM = this.infoConTEMName.length;
	protected long[][] infoConTEMTime;

	private static boolean EAID_status_ = false;
	private static boolean AAID_status_ = false;

	// Info Disseminators: i.e. command to Simulation;
	public static int IP_SIM = 0;
	protected String[] infoConSIMName = { "Activated TEM Plan" };
	protected int noInfoSIMCon = this.infoConSIMName.length;
	protected long[][] infoConSIMTime;

	/*
	 * // Info Disseminators: i.e. command to GIS-Admin public static int UPDATE_GIS = 0; public static int
	 * UPDATEACK_GIS = 1; protected String []infoConGISName={"GIS Update","GIS Update ACK"}; protected int noInfoGISCon
	 * = infoConGISName.length; protected long [][]infoConGISTime;
	 */

	// used for traffic information dissemination
	protected int fastLimit1 = 10, fastLimit2 = 19, fastLimit3 = 35;
	// used for traffic information collection
	protected int timeLimit1 = 10, timeLimit2 = 19, timeLimit3 = 35;
	// used for RIMS road opening only
	protected int rimsLimit1 = 1500, rimsLimit2 = 1800, rimsLimit3 = 2940;

	// protected int namePixel=110;
	protected int namePixel = 140;
	protected int timePixel = 50;
	protected String appStart;
	protected static TiHubUserInterface uiObject;

	static {
		// appFrame=new Frame();
		uiObject = new TiHubUserInterface();
	}

	/** return the user interface */
	public static TiHubUserInterface getUserInterface() {
		return uiObject;
	}

	/** set time display for external system */
	public static void setExtSysTime(final int sys, final long dt) {
		uiObject.setExtSysTimeAux(sys, dt);
	}

	/** set time display for the external system other */
	public static void setExtSysOtherTime(final int sys, final long dt) {
		uiObject.setExtSysOtherTimeAux(sys, dt);
	}

	/** set time display for OIE control command */
	public static void setOICtrlSysTime(final int sys, final long dt) {
		uiObject.setOICtrlSysTimeAux(sys, dt);
	}

	/** set time display for TEM control command */
	public static void setTEMCtrlSysTime(final int sys, final long dt) {
		uiObject.setTEMCtrlSysTimeAux(sys, dt);
	}

	/*
	 * public static void setSIMCtrlSysTime(int sys, long dt) { uiObject.setSIMCtrlSysTimeAux(sys,dt); }
	 */
	/*
	 * public static void setGISCtrlSysTime(int sys, long dt) { uiObject.setGISCtrlSysTimeAux(sys,dt); }
	 */

	/** set time display for information consumer */
	public static void setInfoConTime(final int sys, final long dt) {
		uiObject.setInfoConTimeAux(sys, dt);
	}

	/** set time display for incident consumer */
	public static void setInfoConIncTime(final int sys, final long dt) {
		uiObject.setInfoConIncTimeAux(sys, dt);
	}

	/** set time display for VMS */
	public static void setInfoConVMSTime(final int sys, final long dt) {
		uiObject.setInfoConVMSTimeAux(sys, dt);
	}

	/** set time display for alarm */
	public static void setInfoConAlmTime(final int sys, final long dt) {
		uiObject.setInfoConAlmTimeAux(sys, dt);
	}

	/** set time display for OIE */
	public static void setInfoConOITime(final int sys, final long dt) {
		uiObject.setInfoConOITimeAux(sys, dt);
	}

	/**
	 * set time display for KPE added by Wang Dongyun on 20050131 for KPE
	 */
	public static void setInfoConTOITime(final int sys, final long dt) {
		uiObject.setInfoConTOITimeAux(sys, dt);
	}

	/** set time display for TEM */
	public static void setInfoConTEMTime(final int sys, final long dt) {
		uiObject.setInfoConTEMTimeAux(sys, dt);
	}

	/** set time display for SIM */
	public static void setInfoConSIMTime(final int sys, final long dt) {
		uiObject.setInfoConSIMTimeAux(sys, dt);
	}

	/*
	 * public static void setInfoConGISTime(int sys, long dt) { uiObject.setInfoConGISTimeAux(sys,dt); }
	 */
	/** constructor */
	public TiHubUserInterface() {
		super();
		setOpaque(false); // we don't paint all our bits
		setLayout(new BorderLayout());
		setFont(new Font("dialog", Font.PLAIN, 12));
		// setFont(new java.awt.Font("Serif",Font.PLAIN,12));
		setBorder(BorderFactory.createLineBorder(Color.black));

		initConnectTime();
		this.appStart = "" + (new Date());
		try {
			jbInit();
		} catch (final Exception e) {
			// e.printStackTrace();
			log.error(e);
			// TiHubCommon.getErrorLog().write("TiHubuserInterface.TiHubUserInterface "+e.toString());
		}
	}

	/** get the GUI dimension */
	public Dimension getPreferredSize() {
		// Figure out what the layout manager needs and
		// then add 100 to the largest of the dimensions
		// in order to enforce a 'round' bullseye
		final Dimension layoutSize = super.getPreferredSize();
		final int max = Math.max(layoutSize.width, layoutSize.height);
		return new Dimension(max + 100, max + 100);
	}

	/** initialises the connect time */
	public void initConnectTime() {
		// initialization for information collection - traffic data
		this.extSysTime = new long[this.noExtSys][this.histSize];
		final long dt0 = System.currentTimeMillis();
		final long dt = dt0 - 20 * 60 * 1000;
		for (int i = 0; i < this.noExtSys; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.extSysTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information collection - incident/alarm/VMS
		this.extSysOtherTime = new long[this.noExtSysOther][this.histSize];
		for (int i = 0; i < this.noExtSysOther; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.extSysOtherTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information collection - commands from OI Engine
		this.OICtrlSysTime = new long[this.noOICtrlSys][this.histSize];
		for (int i = 0; i < this.noOICtrlSys; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.OICtrlSysTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information collection - commands from Inference Module
		this.TEMCtrlSysTime = new long[this.noTEMCtrlSys][this.histSize];
		for (int i = 0; i < this.noTEMCtrlSys; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.TEMCtrlSysTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		/*
		 * //initialization for information collection - commands from Simulation Module SIMCtrlSysTime = new
		 * long[noSIMCtrlSys][histSize]; for (int i = 0; i < noSIMCtrlSys; i++) { for (int j = 0; j < histSize; j++) {
		 * SIMCtrlSysTime[i][j] = dt - j * 30 * 60 * 1000; } }
		 */
		/*
		 * GISCtrlSysTime = new long[noGISCtrlSys][histSize]; for (int i = 0; i < noGISCtrlSys; i++) { for (int j = 0; j
		 * < histSize; j++) { GISCtrlSysTime[i][j] = dt - j * 30 * 60 * 1000; } }
		 */
		// initialization for information Dissemination - traffic data
		this.infoConTime = new long[this.noInfoCon][this.histSize];
		for (int i = 0; i < this.noInfoCon; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - incident/RIMS road opening
		this.infoConIncTime = new long[this.noInfoConInc][this.histSize];
		for (int i = 0; i < this.noInfoConInc; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConIncTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - EMAS VMS
		this.infoConVMSTime = new long[this.noInfoConVMS][this.histSize];
		for (int i = 0; i < this.noInfoConVMS; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConVMSTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - GLIDE alarm
		this.infoConAlmTime = new long[this.noInfoConAlm][this.histSize];
		for (int i = 0; i < this.noInfoConAlm; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConAlmTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - command to OI Engine
		this.infoConOITime = new long[this.noInfoConOI][this.histSize];
		for (int i = 0; i < this.noInfoConOI; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConOITime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// added by Wang Dongyun on 20050131 for KPE
		// initialization for information Dissemination - Traffic Data to OI Engine
		this.infoConTOITime = new long[this.noInfoConTOI][this.histSize];
		for (int i = 0; i < this.noInfoConTOI; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConTOITime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - command to Inference Module
		this.infoConTEMTime = new long[this.noInfoConTEM][this.histSize];
		for (int i = 0; i < this.noInfoConTEM; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConTEMTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		// initialization for information Dissemination - command to Simulation Module
		this.infoConSIMTime = new long[this.noInfoSIMCon][this.histSize];
		for (int i = 0; i < this.noInfoSIMCon; i++) {
			for (int j = 0; j < this.histSize; j++) {
				this.infoConSIMTime[i][j] = dt - j * 30 * 60 * 1000;
			}
		}

		/*
		 * infoConGISTime = new long[noInfoGISCon][histSize]; for (int i = 0; i < noInfoGISCon; i++) { for (int j = 0; j
		 * < histSize; j++) { infoConGISTime[i][j] = dt - j * 30 * 60 * 1000; } }
		 */
	}

	/** paint the GUI component */
	protected void paintComponent(final Graphics g) {
		/*
		 * Dimension size = getSize(); int x = 0; int y = 0; int i = 0; while(x < size.width && y < size.height) {
		 * g.setColor(i%2==0? Color.red : Color.white); g.fillOval(x,y,size.width-(2*x),size.height-(2*y)); x+=10;
		 * y+=10; i++;
		 */
		final Dimension dm = getSize();
		g.setClip(0, 0, dm.width, dm.height);
		g.clearRect(0, 0, dm.width, dm.height);
		// g.drawLine(dm.width/2,0, dm.width/2, dm.height);
		g.drawLine(dm.width / 3, 0, dm.width / 3, dm.height);
		g.drawLine(dm.width * 2 / 3, 0, dm.width * 2 / 3, dm.height);

		final long dt = System.currentTimeMillis();
		int i, j, x = 10, y = 20;
		g.drawString("Information Collection - Traffic Data (min)", x, y);
		// y+=30;

		y += 20;
		g.drawString("Data Source", x, y);
		// x+=20;
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}

		// drawing the Information - Traffic Data (min)/Parking section
		for (i = 0; i < this.noExtSys; i++) {
			int prevTime = 0;
			x = 10;
			y += 20;
			g.drawString(this.extSysName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.extSysTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.timeLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.timeLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintExtSysOther(g, y+40);
		paintExtSysOther(g, y + 30);
		// paintExtCtrlSys(g, y+50);
		// paintAux(g, 20, dm.width/2+10);
		paintAux(g, 20, dm.width / 3 + 10);
		paintAuxMore(g, 20, dm.width * 2 / 3 + 10);
	}

	/** paint external system other component */
	public void paintExtSysOther(final Graphics g, int y) {
		final long dt = System.currentTimeMillis();
		int i, j, x = 10;
		g.drawString("Information Collection - Incident/Alarm/VMS (min)", x, y);
		// y+=30;
		y += 20;
		g.drawString("Data Type", x, y);
		// x+=20;
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}

		// draw the Information Collection - Incident/Alarm/VMS (min) section
		for (i = 0; i < this.noExtSysOther; i++) {
			int prevTime = 0;
			x = 10;
			y += 20;
			g.drawString(this.extSysOtherName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.extSysOtherTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.timeLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.timeLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				if (i == RIMS) {
					setRimsColour(g, min - prevTime);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// g.drawString(appStart, 10, y+40);
		// paintOICtrlSys(g, y+40);
		paintOICtrlSys(g, y + 30);
	}

	/** paint OIE control component */
	public void paintOICtrlSys(final Graphics g, int y) {
		final long dt = System.currentTimeMillis();
		int i, j, x = 10;
		g.drawString("Information Collection - Command from OI Engine (min)", x, y);
		// y+=30;
		y += 20;
		g.drawString("Data Type", x, y);
		// x+=20;
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}

		// draw the Information Collection - Command from OI Engine (min)", x, y) section
		for (i = 0; i < this.noOICtrlSys; i++) {
			int min, prevTime = 0;
			x = 10;
			y += 20;
			g.drawString(this.OICtrlSys[i], x, y);
			x += (this.namePixel - this.timePixel);
			if (i == OI_REQIP) {
				x += this.timePixel;
				if (isIpReqStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}

			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				min = (int) ((dt - this.OICtrlSysTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.timeLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.timeLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintTEMCtrlSys(g, y+40);
		paintTEMCtrlSys(g, y + 30);
		// g.drawString(appStart, 10, y+40);
		// g.drawString(appStart, 10, y+100);
	}

	/** paint TEM control component */
	public void paintTEMCtrlSys(final Graphics g, int y) {
		final long dt = System.currentTimeMillis();
		int i, j, x = 10;
		g.drawString("Information Collection - Command from Traffic Expert (min)", x, y);
		// y+=30;
		y += 20;
		g.drawString("Data Type", x, y);
		// x+=20;
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}

		// draw the Information Collection - Command from Traffic Expert (min)", x, y) section
		for (i = 0; i < this.noTEMCtrlSys; i++) {
			int prevTime = 0;
			x = 10;
			y += 20;
			g.drawString(this.TEMCtrlSys[i], x, y);
			x += (this.namePixel - this.timePixel);

			if (i == TEM_AID) {
				x += this.timePixel;
				if (isAidStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == TEM_EAID) {
				x += this.timePixel;
				if (isTemEAIDStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == TEM_AAID) {
				x += this.timePixel;
				if (isTemAAIDStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}

			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.TEMCtrlSysTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.timeLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.timeLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintSIMCtrlSys(g, y+30);
		// g.drawString(appStart, 10, y+40);

		// ST 06/08/2010: moved the date information to the 3rd column
		// g.drawString(this.appStart, 10, y + 30);

		// g.drawString(appStart, 10, y+100);
	}

	/*
	 * public void paintSIMCtrlSys(Graphics g, int y) { long dt=System.currentTimeMillis(); int i, j, x=10;
	 * g.drawString("Information Collection - Command from Simulation (min)",x,y); y+=20; g.drawString("Data Type",x,y);
	 * //x+=20; x+=(namePixel-timePixel); for (j=0; j<histSize; j++) { x+=timePixel; g.drawString(""+(j+1),x,y); } for
	 * (i=0; i<noSIMCtrlSys; i++) { int prevTime=0; x=10; y+=20; g.drawString(SIMCtrlSys[i],x,y);
	 * x+=(namePixel-timePixel); for (j=0; j<histSize; j++) { x+=timePixel; int
	 * min=(int)((dt-SIMCtrlSysTime[i][j])/60000); String minStr=formatElapsedTime(min); g.drawString(minStr,x,y); if
	 * (min-prevTime>timeLimit3) { g.setColor(Color.red); } else if (min-prevTime>timeLimit2) {
	 * g.setColor(Color.orange); } else { g.setColor(Color.green); } g.fillArc(x-15,y-10,10,10,0,360);
	 * g.setColor(Color.black); prevTime=min; } } //paintGISCtrlSys(g, y+20); g.drawString(appStart, 10, y+50);
	 * //g.drawString(appStart, 10, y+100); }
	 */
	/*
	 * public void paintGISCtrlSys(Graphics g, int y) { long dt=System.currentTimeMillis(); int i, j, x=10;
	 * g.drawString("Information Collection - Command from GIS-Admin (min)",x,y); y+=20; g.drawString("Data Type",x,y);
	 * //x+=20; x+=(namePixel-timePixel); for (j=0; j<histSize; j++) { x+=timePixel; g.drawString(""+(j+1),x,y); } for
	 * (i=0; i<noGISCtrlSys; i++) { int prevTime=0; x=10; y+=10; g.drawString(GISCtrlSys[i],x,y);
	 * x+=(namePixel-timePixel); for (j=0; j<histSize; j++) { x+=timePixel; int
	 * min=(int)((dt-GISCtrlSysTime[i][j])/60000); String minStr=formatElapsedTime(min); g.drawString(minStr,x,y); if
	 * (min-prevTime>timeLimit3) { g.setColor(Color.red); } else if (min-prevTime>timeLimit2) {
	 * g.setColor(Color.orange); } else { g.setColor(Color.green); } g.fillArc(x-15,y-10,10,10,0,360);
	 * g.setColor(Color.black); prevTime=min; } } g.drawString(appStart, 10, y+20); //g.drawString(appStart, 10, y+100);
	 * }
	 */

	/** paints the connections to Web, dissem, OpInf */
	public void paintAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		// int xOffset=360;
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Traffic Data (min)", x, y);
		y += 30;
		g.drawString("System/Module/DB", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoCon; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintIncAux(g,y+35, xOffset);
		paintIncAux(g, y + 40, xOffset);
	}

	/** paint incident related component */
	public void paintIncAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Incident/RIMS Rd Opening (min)", x, y);
		y += 30;
		g.drawString("System/Module", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConInc; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConIncName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConIncTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintVMSAux(g,y+35,xOffset);
		paintVMSAux(g, y + 40, xOffset);
	}

	/** paint VMS component */
	public void paintVMSAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - EMAS/EA/KPE VMS (min)", x, y);
		y += 30;
		g.drawString("System/Module", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConVMS; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConVMSName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConVMSTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintAlmAux(g,y+35,xOffset);
		paintAlmAux(g, y + 40, xOffset);
	}

	/** paint alarm component */
	public void paintAlmAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - GLIDE Alarm/UMH WO (min)", x, y);
		y += 30;
		g.drawString("System/Module", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConAlm; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConAlmName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConAlmTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintOIAux(g,y+30,xOffset);
	}

	/** paint the rest component */
	public void paintAuxMore(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Command to OI Engine (min)", x, y);
		// y+=35;
		y += 30;
		g.drawString("Data Type", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConOI; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConOIName[i], x, y);
			x += (this.namePixel - this.timePixel);
			if (i == TEM_OI) {
				x += this.timePixel;
				if (isTemCorbaStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == SIM_OI) {
				x += this.timePixel;
				if (isSimCorbaStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == OI_OI) {
				x += this.timePixel;
				if (isOieCorbaStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			// added by Wang Dongyun on 26/04/2005 for KPE
			if (i == DISSEM_OI) {
				x += this.timePixel;
				if (isDissemCorbaStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == WEB_OI) {
				x += this.timePixel;
				if (isWebCorbaStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			//
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConOITime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintTEMAux(g,y+60,xOffset);
		paintOIEAux(g, y + 40, xOffset);
	}

	/** paint OIE component */
	public void paintOIEAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Traffic Dat to OI Engine (min)", x, y);
		// y+=35;
		y += 30;
		g.drawString("Data Type", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConTOI; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConTOIName[i], x, y);
			x += (this.namePixel - this.timePixel);

			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConTOITime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintTEMAux(g,y+60,xOffset);
		paintTEMAux(g, y + 40, xOffset);
	}

	/** paint TEM component */
	public void paintTEMAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Command to Traffic Expert (min)", x, y);
		// y+=35;
		y += 30;
		g.drawString("Data Type", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoConTEM; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConTEMName[i], x, y);
			x += (this.namePixel - this.timePixel);
			if (i == EAID_TEM) {
				x += this.timePixel;
				if (isEAIDStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}
			if (i == AAID_TEM) {
				x += this.timePixel;
				if (isAAIDStatus()) {
					g.setColor(Color.green);
				} else {
					g.setColor(Color.red);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				continue;
			}

			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConTEMTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintSIMAux(g,y+60,xOffset);
		paintSIMAux(g, y + 40, xOffset);
	}

	/** paint SIM component */
	public void paintSIMAux(final Graphics g, int y, final int xOffset) {
		final long dt = System.currentTimeMillis();
		int i, j, x = xOffset;
		g.drawString("Information Dissemination - Command to Simulation (min)", x, y);
		// y+=35;
		y += 30;
		g.drawString("Data Type", x, y);
		x += (this.namePixel - this.timePixel);
		for (j = 0; j < this.histSize; j++) {
			x += this.timePixel;
			g.drawString("" + (j + 1), x, y);
		}
		for (i = 0; i < this.noInfoSIMCon; i++) {
			int prevTime = 0;
			x = xOffset;
			y += 20;
			g.drawString(this.infoConSIMName[i], x, y);
			x += (this.namePixel - this.timePixel);
			for (j = 0; j < this.histSize; j++) {
				x += this.timePixel;
				final int min = (int) ((dt - this.infoConSIMTime[i][j]) / 60000);
				final String minStr = formatElapsedTime(min);
				g.drawString(minStr, x, y);
				if (min - prevTime > this.fastLimit3) {
					g.setColor(Color.red);
				} else if (min - prevTime > this.fastLimit2) {
					g.setColor(Color.orange);
				} else {
					g.setColor(Color.green);
				}
				g.fillArc(x - 15, y - 10, 10, 10, 0, 360);
				g.setColor(Color.black);
				prevTime = min;
			}
		}
		// paintGISAux(g,y+20,xOffset);
		// ST 06/08/2010: moved the date information to this column
		g.drawString(this.appStart, xOffset, y + 125);
	}

	/** set RIMS RO color */
	public void setRimsColour(final Graphics g, final int elapsedTime) {
		if (elapsedTime > this.rimsLimit3) {
			g.setColor(Color.red);
		} else if (elapsedTime > this.rimsLimit2) {
			g.setColor(Color.orange);
		} else {
			g.setColor(Color.green);
		}
	}

	/** updates the connection time for external systems: traf data */
	public void setExtSysTimeAux(final int sys, final long dt) {
		if (dt - this.extSysTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.extSysTime[sys][i] = this.extSysTime[sys][i - 1];
		}
		this.extSysTime[sys][0] = dt;
		repaint();
	}

	/** updates the connection time for external systems: others */
	public void setExtSysOtherTimeAux(final int sys, final long dt) {
		if (dt - this.extSysOtherTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.extSysOtherTime[sys][i] = this.extSysOtherTime[sys][i - 1];
		}
		this.extSysOtherTime[sys][0] = dt;
		repaint();
	}

	/** updates the connection time for OIE control: others */
	public void setOICtrlSysTimeAux(final int sys, final long dt) {
		if (dt - this.OICtrlSysTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.OICtrlSysTime[sys][i] = this.OICtrlSysTime[sys][i - 1];
		}
		this.OICtrlSysTime[sys][0] = dt;
		repaint();
	}

	/** updates the connection time for TEM control: others */
	public void setTEMCtrlSysTimeAux(final int sys, final long dt) {
		if (dt - this.TEMCtrlSysTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.TEMCtrlSysTime[sys][i] = this.TEMCtrlSysTime[sys][i - 1];
		}
		this.TEMCtrlSysTime[sys][0] = dt;
		repaint();
	}

	/*
	 * public void setSIMCtrlSysTimeAux(int sys, long dt) { if (dt-SIMCtrlSysTime[sys][0]<50000) { return; } for (int
	 * i=histSize-1; i>0; i--) { SIMCtrlSysTime[sys][i]=SIMCtrlSysTime[sys][i-1]; } SIMCtrlSysTime[sys][0]=dt;
	 * repaint(); }
	 */
	/*
	 * public void setGISCtrlSysTimeAux(int sys, long dt) { if (dt-GISCtrlSysTime[sys][0]<50000) { return; } for (int
	 * i=histSize-1; i>0; i--) { GISCtrlSysTime[sys][i]=GISCtrlSysTime[sys][i-1]; } GISCtrlSysTime[sys][0]=dt;
	 * repaint(); }
	 */

	/** updates the traffic data connection time for Web, Telco, OpInf */
	public void setInfoConTimeAux(final int sys, final long dt) {
		if (dt - this.infoConTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConTime[sys][i] = this.infoConTime[sys][i - 1];
		}
		this.infoConTime[sys][0] = dt;
		repaint();
	}

	/** updates the incident connection time for Web, OpInf */
	public void setInfoConIncTimeAux(final int sys, final long dt) {
		if (dt - this.infoConIncTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConIncTime[sys][i] = this.infoConIncTime[sys][i - 1];
		}
		this.infoConIncTime[sys][0] = dt;
		repaint();
	}

	/** updates the VMS connection time for Web, OpInf */
	public void setInfoConVMSTimeAux(final int sys, final long dt) {
		if (dt - this.infoConVMSTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConVMSTime[sys][i] = this.infoConVMSTime[sys][i - 1];
		}
		this.infoConVMSTime[sys][0] = dt;
		repaint();
	}

	/** updates the alert connection time for Web, OpInf */
	public void setInfoConAlmTimeAux(final int sys, final long dt) {
		if (dt - this.infoConAlmTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConAlmTime[sys][i] = this.infoConAlmTime[sys][i - 1];
		}
		this.infoConAlmTime[sys][0] = dt;
		repaint();
	}

	/** updates the OI connection time */
	public void setInfoConOITimeAux(final int sys, final long dt) {
		if (dt - this.infoConOITime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConOITime[sys][i] = this.infoConOITime[sys][i - 1];
		}
		this.infoConOITime[sys][0] = dt;
		repaint();
	}

	// added by Wang Dongyun on 20050131 for KPE
	/** updates the OI connection time */
	public void setInfoConTOITimeAux(final int sys, final long dt) {
		if (dt - this.infoConTOITime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConTOITime[sys][i] = this.infoConTOITime[sys][i - 1];
		}
		this.infoConTOITime[sys][0] = dt;
		repaint();
	}

	/** updates the TEM connection time */
	public void setInfoConTEMTimeAux(final int sys, final long dt) {
		if (dt - this.infoConTEMTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConTEMTime[sys][i] = this.infoConTEMTime[sys][i - 1];
		}
		this.infoConTEMTime[sys][0] = dt;
		repaint();
	}

	/** updates the SIM connection time */
	public void setInfoConSIMTimeAux(final int sys, final long dt) {
		if (dt - this.infoConSIMTime[sys][0] < 50000) {
			return;
		}
		for (int i = this.histSize - 1; i > 0; i--) {
			this.infoConSIMTime[sys][i] = this.infoConSIMTime[sys][i - 1];
		}
		this.infoConSIMTime[sys][0] = dt;
		repaint();
	}

	/** updates the GIS-admin connection time */
	/*
	 * public void setInfoConGISTimeAux(int sys, long dt) { for (int i=histSize-1; i>0; i--) {
	 * infoConGISTime[sys][i]=infoConGISTime[sys][i-1]; } infoConGISTime[sys][0]=dt; repaint(); }
	 */
	/** format the slapsed time in correct format */
	public String formatElapsedTime(final int min) {
		// display minutes if minuste < 600
		if (min < 600) {
			return "" + min;
		} else if (min < 6000) {
			return "" + (min / 60) + " h";
		} else {
			return "" + (min / 60 / 24) + "d";
		}
	}

	/** do nothing */
	private void jbInit() throws Exception {
		// uiObject.setFont(new java.awt.Font("SansSerif", 0, 13));
		// this.setFont(new java.awt.Font("SansSerif", 0, 13));
	}

	public static void setAidStatus(final boolean aID_status_) {
		AID_status_ = aID_status_;
	}

	public static boolean isAidStatus() {
		return AID_status_;
	}

	public static void setTemEAIDStatus(final boolean tem_EAID_status_) {
		TEM_EAID_status_ = tem_EAID_status_;
	}

	public static boolean isTemEAIDStatus() {
		return TEM_EAID_status_;
	}

	public static void setTemAAIDStatus(final boolean tem_AAID_status_) {
		TEM_AAID_status_ = tem_AAID_status_;
	}

	public static boolean isTemAAIDStatus() {
		return TEM_AAID_status_;
	}

	public static void setOieCorbaStatus(final boolean _OIE_CORBA_status) {
		TiHubUserInterface._OIE_CORBA_status = _OIE_CORBA_status;
	}

	public static boolean isOieCorbaStatus() {
		return _OIE_CORBA_status;
	}

	public static void setIpReqStatus(final boolean iP_REQ_status_) {
		IP_REQ_status_ = iP_REQ_status_;
	}

	public static boolean isIpReqStatus() {
		return IP_REQ_status_;
	}

	public static void setEAIDStatus(final boolean eAID_status_) {
		EAID_status_ = eAID_status_;
	}

	public static boolean isEAIDStatus() {
		return EAID_status_;
	}

	public static void setAAIDStatus(final boolean aAID_status_) {
		AAID_status_ = aAID_status_;
	}

	public static boolean isAAIDStatus() {
		return AAID_status_;
	}

	public static void setTemCorbaStatus(final boolean _TEM_CORBA_status) {
		TiHubUserInterface._TEM_CORBA_status = _TEM_CORBA_status;
	}

	public static boolean isTemCorbaStatus() {
		return _TEM_CORBA_status;
	}

	public static void setSimCorbaStatus(final boolean _SIM_CORBA_status) {
		TiHubUserInterface._SIM_CORBA_status = _SIM_CORBA_status;
	}

	public static boolean isSimCorbaStatus() {
		return _SIM_CORBA_status;
	}

	public static void setDissemCorbaStatus(final boolean _DISSEM_CORBA_status) {
		TiHubUserInterface._DISSEM_CORBA_status = _DISSEM_CORBA_status;
	}

	public static boolean isDissemCorbaStatus() {
		return _DISSEM_CORBA_status;
	}

	public static void setWebCorbaStatus(final boolean _WEB_CORBA_status) {
		TiHubUserInterface._WEB_CORBA_status = _WEB_CORBA_status;
	}

	public static boolean isWebCorbaStatus() {
		return _WEB_CORBA_status;
	}
}