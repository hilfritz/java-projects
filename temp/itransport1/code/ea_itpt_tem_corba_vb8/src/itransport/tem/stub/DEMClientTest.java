package itransport.tem.stub;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;

import oracle.jdbc.OraclePreparedStatement;
import oracle.jdbc.OracleResultSet;
import oracle.sql.ARRAY;
import oracle.sql.ArrayDescriptor;
import oracle.sql.CHAR;
import oracle.sql.CharacterSet;
import oracle.sql.NUMBER;
import oracle.sql.STRUCT;
import oracle.sql.StructDescriptor;
import oracle.sql.TIMESTAMP;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Object;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import itransport.structIPCmd;
import itransport.structTEMIR;
import itransport.tem.common.LinkTrafficData;
import itransport.tem.db.DBConnect;
import itransport.tem.demtem.corba.DEM_TEM;
import itransport.tem.demtem.corba.DEM_TEMHelper;
import itransport.tem.ruleengine.db.EquipmentStatus;
import itransport.tem.utils.TEMPpty;

public class DEMClientTest {

	private static final Log LOG = LogFactory.getLog(DEMClientTest.class);

	private static TEMPpty tempPpty;
	private static final SimpleDateFormat irdateformat = new SimpleDateFormat("yyyyMMdd-HHmm");
	public static final String ACCEPTED_CMDSTATUS = "OA,NA,MA,OD";
	private static final String DEF_TID = "0|0|1800-CALL LTA, ";
	private static final String DEF_TED = "DEFMSG, , ";
	private static final String DEF_TSD = "0|0";
	private static final String DEF_TTD = "0|1800-HELP";
	private static final String DEF_TMD = "0|0|1800-CALL LTA, ";
	private static final String DEF_LUS = "0";
	private static StringTokenizer testCaseSwitch;
	private static String ciFilename;
	private static String aidFilename;
	private static String irFilename;
	private static String sysFilename;
	private static String saFilename;
	private static String aidStatusFilename;
	private static String manualControlFilename;
	private static int demThreadCycle;
	int linkID[];
	float lkSpd[];
	int lkVol[];
	float lkOcc[];
	int lkDs[];
	int sa[];
	private Vector vtrIr;
	private Vector vtrSyshealth;
	private Hashtable tblLnkData;
	private Vector vtrSa;
	private Hashtable tblActIP;
	private Vector vtrIrIpState;
	private Vector vtrAidstatus;
	private Vector vtrManualControl;

	private class ActIP {

		private int irId;
		private int ipId;
		private long actIpTime;
		private structIPCmd strucIPCmdArr[];

		private ActIP() {
			irId = 0;
			ipId = 0;
			actIpTime = 0L;
			irId = 0;
			ipId = 0;
			actIpTime = 0L;
		}

		private ActIP(int newIrId, int newIpId, long newTime, int newSize) {
			irId = 0;
			ipId = 0;
			actIpTime = 0L;
			irId = newIrId;
			ipId = newIpId;
			actIpTime = newTime;
			strucIPCmdArr = new structIPCmd[newSize];
		}

		public ActIP(Object object) {

			this();
		}

	}

	private class SAObj {

		private int saTime;
		private String saRegion;
		private int stratApp;
		private int degSat;

		private SAObj() {
			saTime = 0;
			saRegion = "";
			stratApp = 0;
			degSat = 0;
		}

		private SAObj(int time, String region, int sa, int ds) {
			saTime = time;
			saRegion = region;
			stratApp = sa;
			degSat = ds;
		}

		public SAObj(int i, String string, int stratApp, int degreeOfSaturation, Object object) {
			this(i, string, stratApp, degreeOfSaturation);
		}

		public SAObj(Object object) {
			this();
		}

	}

	private int testCaseID;

	public DEMClientTest(String args[]) {
		super();

		{
			vtrIr = new Vector();
			vtrSyshealth = new Vector();
			tblLnkData = new Hashtable();
			vtrSa = new Vector();
			tblActIP = new Hashtable();
			vtrIrIpState = new Vector();
			vtrAidstatus = new Vector();
			vtrManualControl = new Vector();
			boolean isProcess1OK = false;
			boolean isProcess2OK = false;
			boolean isProcess3OK = false;
			boolean isProcess4OK = false;
			boolean isProcess5OK = false;
			boolean isProcess6OK = false;
			int isProcess7OK = 0;
			int isProcess8OK = 0;
			int isProcess9OK = 0;
			boolean isProcess10OK = false;
			boolean isProcess11OK = false;
			try {
				DEM_TEM temServer = getTEMCorbaServer(args);
				do {
					if (testCaseSwitch.hasMoreTokens())
						testCaseID = Integer.parseInt(testCaseSwitch.nextToken());
					else
						break;
					switch (testCaseID) {
					case 1: // '\001'
					{
						// getSysHealth();
						// int i = 0;
						// while (i < vtrSyshealth.size()) {
						// String idstatus = (String) vtrSyshealth.elementAt(i);
						// StringTokenizer tk = new StringTokenizer(idstatus, ",");
						// String sysID = tk.nextToken();
						// String sysHealth = tk.nextToken();
						// if (sysHealth.equalsIgnoreCase("true"))
						// isProcess1OK = temServer.DI_SystemStatus(sysID, true);
						// else
						// isProcess1OK = temServer.DI_SystemStatus(sysID, false);
						//							
						// if (isProcess1OK)
						// LOG.debug(new StringBuffer("1 Test DI_SystemStatus(): Update system status to ID=")
						// .append(sysID).append(" health=").append(sysHealth));
						// else
						// LOG.debug("Error with DI_SystemStatus(), unable to set system status, ID=" + sysID);
						// i++;
						// }
						break;
					}

					case 2: // '\002'
					{
						getLinkData();
						int numOfIntervals = tblLnkData.size();
						int k = 0;
						while (k < numOfIntervals) {
							String key = String.valueOf(k + 1);
							Vector vtrLinkData = (Vector) tblLnkData.get(key);
							linkID = new int[vtrLinkData.size()];
							lkSpd = new float[vtrLinkData.size()];
							lkVol = new int[vtrLinkData.size()];
							lkOcc = new float[vtrLinkData.size()];
							for (int i = 0; i < vtrLinkData.size(); i++) {
								LinkTrafficData lk = (LinkTrafficData) vtrLinkData.elementAt(i);
								linkID[i] = lk.getLinkID();
								lkSpd[i] = lk.getSpeed();
								lkVol[i] = lk.getVolume();
								lkOcc[i] = lk.getOccupancy();
							}

							// isProcess2OK = temServer.DI_CurrentTrafficInfo(linkID, lkSpd, lkVol, lkOcc);
							isProcess2OK = false;
							if (isProcess2OK) {
								LOG.debug("2 Test DI_CurrentTrafficInfo(): Update link traffic data, TimeInt=" + key);
							} else {
								LOG.debug("Error with DI_CurrentTrafficInfo(), unable to update link traffic data.");
							}
							if (k == numOfIntervals - 1) {
								k = 0;
							}
							Thread.sleep(demThreadCycle);
							k++;
						}
						break;
					}

					case 3: // '\003'
					{
						getIRData();
						int i = 0;
						while (i < vtrIrIpState.size()) {
							StringTokenizer tk = new StringTokenizer((String) vtrIrIpState.elementAt(i), ",");
							String newOrUpdate = tk.nextToken();
							if (newOrUpdate.equals("N")) {
								structTEMIR newir = (structTEMIR) vtrIr.elementAt(i);
								isProcess3OK = temServer.DI_IR_New(newir);
								if (isProcess3OK) {
									LOG.debug(new StringBuffer("3 Test DI_IR_New(): Send new IR to TEM, ID=[").append(
											newir.id).append("]"));
								} else {
									LOG.debug("Error with DI_IR_New(), unable to send new IRID=" + newir.id);
								}

								Thread.sleep(demThreadCycle);
								String key = tk.nextToken();

								ActIP ip = (ActIP) tblActIP.get(key);
								if (ip != null) {
									insertEqtStatusBefIPToDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
									insertToGisVmsAttrDB(ip.strucIPCmdArr);
									insertActIPToHistDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
									isProcess5OK = temServer.DI_Activated_IP(ip.irId, ip.ipId, ip.actIpTime,
											ip.strucIPCmdArr);
									if (isProcess5OK) {
										LOG.debug(new StringBuffer(
												"5 Test DI_Activated_IP(): Send Activated IP to TEM, IRID=").append(
												ip.irId).append(" IPID=").append(ip.ipId));
									} else {
										LOG.debug(new StringBuffer(
												"Error with DI_Activated_IP(), unable to send Activated IP, IRID=")
												.append(ip.irId).append(" IPID=").append(ip.ipId));
									}
									Thread.sleep(demThreadCycle / 2);
								}
							} else if (newOrUpdate.equals("U")) {
								structTEMIR updateir = (structTEMIR) vtrIr.elementAt(i);
								isProcess3OK = temServer.DI_IR_Update(updateir);
								if (isProcess3OK) {
									LOG.debug(new StringBuffer("3 Test DI_IR_Update(): Send updated IR to TEM, ID=[")
											.append(updateir.id).append("]"));
								} else {
									LOG.debug("Error with DI_IR_Update(), unable to send updated IRID=" + updateir.id);
								}

								Thread.sleep(demThreadCycle);
								String key = tk.nextToken();

								ActIP ip = (ActIP) tblActIP.get(key);
								if (ip != null) {
									insertEqtStatusBefIPToDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
									insertToGisVmsAttrDB(ip.strucIPCmdArr);
									insertActIPToHistDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
									isProcess5OK = temServer.DI_Activated_IP(ip.irId, ip.ipId, ip.actIpTime,
											ip.strucIPCmdArr);
									if (isProcess5OK) {
										LOG.debug(new StringBuffer(
												"5 Test DI_Activated_IP(): Send Activated IP to TEM, IRID=").append(
												ip.irId).append(" IPID=").append(ip.ipId));
									} else {
										LOG.debug(new StringBuffer(
												"Error with DI_Activated_IP(), unable to send Activated IP, IRID=")
												.append(ip.irId).append(" IPID=").append(ip.ipId));
									}
									Thread.sleep(demThreadCycle / 2);
								}
							}
							i++;
						}
						break;
					}

					case 4: // '\004'
					{
						getIRData();
						int i = 0;
						while (i < vtrIrIpState.size()) {
							String IrIpState = (String) vtrIrIpState.elementAt(i);
							StringTokenizer tk = new StringTokenizer(IrIpState, ",");
							String newOrUpdate = tk.nextToken();
							if (newOrUpdate.equals("N")) {
								structTEMIR newir = (structTEMIR) vtrIr.elementAt(i);
								isProcess3OK = temServer.DI_IR_New(newir);
								if (isProcess3OK) {
									LOG.debug(new StringBuffer("3 Test DI_IR_New(): Send new IR to TEM, ID=[").append(
											newir.id).append("]").append(" up=").append(newir.up_point).append(" dn=")
											.append(newir.dn_point).append(" congt=").append(newir.q_end_point));
								} else {
									LOG.debug("Error with DI_IR_New(), unable to send new IRID=" + newir.id);
								}
								Thread.sleep(demThreadCycle);
							} else if (newOrUpdate.equals("U")) {
								structTEMIR updateir = (structTEMIR) vtrIr.elementAt(i);
								isProcess4OK = temServer.DI_IR_Update(updateir);
								if (isProcess4OK) {
									LOG.debug(new StringBuffer("4 Test DI_IR_Update(): Send updated IR to TEM, ID=[")
											.append(updateir.id).append("]").append(" up=").append(updateir.up_point)
											.append(" dn=").append(updateir.dn_point).append(" congt=").append(
													updateir.q_end_point));
								} else {
									LOG.debug("Error with DI_IR_Update(), unable to send updated IRID=" + updateir.id);
								}
								Thread.sleep(demThreadCycle);
							}
							String key = tk.nextToken();
							ActIP ip = (ActIP) tblActIP.get(key);
							if (ip != null) {
								insertEqtStatusBefIPToDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
								insertToGisVmsAttrDB(ip.strucIPCmdArr);
								insertActIPToHistDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
								isProcess5OK = temServer.DI_Activated_IP(ip.irId, ip.ipId, ip.actIpTime,
										ip.strucIPCmdArr);
								if (isProcess5OK) {
									LOG.debug(new StringBuffer(
											"5 Test DI_Activated_IP(): Send Activated IP to TEM, IRID=")
											.append(ip.irId).append(" IPID=").append(ip.ipId));
								} else {
									LOG.debug(new StringBuffer(
											"Error with DI_Activated_IP(), unable to send Activated IP, IRID=").append(
											ip.irId).append(" IPID=").append(ip.ipId));
								}
								Thread.sleep(demThreadCycle / 2);
							}
							i++;
						}
						break;
					}

					case 5: // '\005'
					{
						tblActIP = getActivatedIP(ciFilename);
						Enumeration enActIP = tblActIP.elements();
						while (enActIP.hasMoreElements()) {
							ActIP ip = (ActIP) enActIP.nextElement();
							insertEqtStatusBefIPToDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
							insertToGisVmsAttrDB(ip.strucIPCmdArr);
							insertActIPToHistDB(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
							isProcess5OK = temServer.DI_Activated_IP(ip.irId, ip.ipId, ip.actIpTime, ip.strucIPCmdArr);
							if (isProcess5OK) {
								LOG.debug(new StringBuffer("5 Test DI_Activated_IP(): Send Activated IP to TEM, IRID=")
										.append(ip.irId).append(" IPID=").append(ip.ipId));
							} else {
								LOG.debug(new StringBuffer(
										"Error with DI_Activated_IP(), unable to send Activated IP, IRID=").append(
										ip.irId).append(" IPID=").append(ip.ipId));
							}
						}
						break;
					}

					case 6: // '\006'
					{
						getSAData();
						sa = new int[vtrSa.size()];
						lkDs = new int[vtrSa.size()];
						int time = 0;
						String region = "";
						for (int i = 0; i < vtrSa.size(); i++) {
							SAObj obj = (SAObj) vtrSa.elementAt(i);
							sa[i] = obj.stratApp;
							lkDs[i] = obj.degSat;
							time = obj.saTime;
							region = obj.saRegion;
						}

						isProcess6OK = temServer.DI_GLIDE_DS(time, region, sa, lkDs);
						if (isProcess6OK) {
							LOG.debug("6 Test DI_GLIDE_DS(): Send Glide SMD to TEM, Region=" + region);
						} else {
							LOG.debug("Error with DI_GLIDE_DS(), unable to send Glide SMD, Region=" + region);
						}
						break;
					}

					case 7: // '\007'
					{
						int i = 0;
						while (i < 2) {
							boolean ewayFlag;
							if (i == 0) {
								ewayFlag = true;
							} else {
								ewayFlag = false;
							}

							isProcess7OK = 0;// temServer.DI_Get_AID_Status(true);
							if (isProcess7OK == 0) {
								LOG.debug(new StringBuffer("7 Test DI_Get_AID_Status(): Get AID status for EwayFlag=")
										.append(ewayFlag).append(", Status=ON"));
							} else if (isProcess7OK == 1) {
								LOG.debug(new StringBuffer("7 Test DI_Get_AID_Status(): Get AID status for EwayFlag=")
										.append(ewayFlag).append(", Status=OFF"));
							} else if (isProcess7OK == 2) {
								LOG.debug(new StringBuffer("7 Test DI_Get_AID_Status(): Get AID status for EwayFlag=")
										.append(ewayFlag).append(", AID_ON=FALSE"));
							}
							i++;
						}
						break;
					}

					case 8: // '\b'
					{
						String model = "EAID";
						getAIDStatus();
						int j = 0;
						while (j < vtrAidstatus.size()) {
							String flagstatus = (String) vtrAidstatus.elementAt(j);
							StringTokenizer tk = new StringTokenizer(flagstatus, ",");
							boolean ewayflag;
							if (tk.nextToken().equals("true")) {
								ewayflag = true;
							} else {
								ewayflag = false;
							}
							boolean aidstatus;
							if (tk.nextToken().equals("true")) {
								aidstatus = true;
							} else {
								aidstatus = false;
							}
							isProcess8OK = 0; // temServer.DI_Set_AID_Status(ewayflag, aidstatus);
							if (ewayflag) {
								model = "EAID";
							} else {
								model = "AAID";
							}
							if (isProcess8OK == 0) {
								if (aidstatus) {
									LOG.debug(new StringBuffer(
											"8 Test DI_Set_AID_Status(): Set AID to ON for EwayFlag=").append(model)
											.append(", Status=SUCCESS"));
								} else {
									LOG.debug(new StringBuffer(
											"8 Test DI_Set_AID_Status(): Set AID to OFF for EwayFlag=").append(model)
											.append(", Status=SUCCESS"));
								}
							} else if (isProcess8OK == 1) {
								if (aidstatus) {
									LOG.debug(new StringBuffer(
											"8 Test DI_Set_AID_Status(): Set AID to ON for EwayFlag=").append(model)
											.append(", Status=EQUAL.  No need to reset."));
								} else {
									LOG.debug(new StringBuffer(
											"8 Test DI_Set_AID_Status(): Set AID to OFF for EwayFlag=").append(model)
											.append(", Status=EQUAL.  No need to reset."));
								}
							} else if (isProcess8OK == 2) {
								if (aidstatus) {
									LOG
											.debug(new StringBuffer(
													"8 Test DI_Set_AID_Status(): Set AID to ON for EwayFlag=")
													.append(model)
													.append(
															", Status=AID_ON=FALSE. Cannot set status, Please ask KE to chg properties."));
								} else {
									LOG
											.debug(new StringBuffer(
													"8 Test DI_Set_AID_Status(): Set AID to OFF for EwayFlag=")
													.append(model)
													.append(
															", Status=AID_ON=FALSE. Cannot set status, Please ask KE to chg properties."));
								}
							}
							Thread.sleep(demThreadCycle);
							j++;
						}
						break;
					}

					case 9: // '\t'
					{
						getManualControlStatus();
						int j = 0;
						while (j < vtrManualControl.size()) {
							String controlir = (String) vtrManualControl.elementAt(j);
							StringTokenizer tk = new StringTokenizer(controlir, ",");
							boolean isManual;
							if (tk.nextToken().equals("true")) {
								isManual = true;
							} else {
								isManual = false;
							}
							int IRID = Integer.parseInt(tk.nextToken());

							isProcess9OK = temServer.DI_IP_Manual(isManual, IRID);
							if (isProcess9OK == 0) {
								if (isManual) {
									LOG.debug(new StringBuffer(
											"9 Test DI_IP_Manual(): Set Manual Control=true for IRID=").append(IRID)
											.append(", Status=SUCCESS"));
								} else {
									LOG.debug(new StringBuffer(
											"9 Test DI_IP_Manual(): Set Manual Control=false for IRID=").append(IRID)
											.append(", Status=SUCCESS"));
								}
							} else if (isProcess9OK == 1) {
								if (isManual) {
									LOG.debug(new StringBuffer(
											"9 Test DI_IP_Manual(): Set Manual Control=true for IRID=").append(IRID)
											.append(", Status=FAILURE"));
								} else {
									LOG.debug(new StringBuffer(
											"9 Test DI_IP_Manual(): Set Manual Control=false for IRID=").append(IRID)
											.append(", Status=FAILURE"));
								}
							}
							Thread.sleep(demThreadCycle);
							j++;
						}
						break;
					}

					case 10: // '\n'
					{
						boolean isNeedIP = TEMPpty.getBooleanPpty("test_NeedIP");
						isProcess10OK = temServer.DI_Need_IP(isNeedIP);
						if (isProcess10OK) {
							LOG.debug("10 Test DI_Need_IP(): Set NeedIP=AUTO, Status=SUCCESS");
						} else {
							LOG.debug("10 Test DI_Need_IP(): Set NeedIP=MANUAL, Status=FAILURE");
						}
						break;
					}

					case 11: // '\013'
					{
						String finishIRList = TEMPpty.getStringPpty("test_IRFinish");
						StringTokenizer tk = new StringTokenizer(finishIRList, ",");
						while (tk.hasMoreTokens()) {
							int irid = Integer.parseInt(tk.nextToken());
							isProcess11OK = temServer.DI_IR_Finish(irid);
							if (isProcess11OK) {
								LOG.debug(new StringBuffer("11 Test DI_IR_Finish(): Send IR=").append(irid).append(
										" Status=SUCCESS"));
							} else {
								LOG.debug(new StringBuffer("11 Test DI_IR_Finish(): Send IR=").append(irid).append(
										" Status=FAILURE"));
							}
						}
						break;
					}
					}
				} while (true);
			} catch (Exception e) {
				LOG.error("Error in getting TEM server: " + e.getMessage(), e);
			}
		}
	}

	private DEM_TEM getTEMCorbaServer(String args[]) throws Exception {
		DEM_TEM temObj = null;
		String demTimNameLvl1 = TEMPpty.getStringPpty("DI_nameLvl1_");
		String demTimNameLvl2 = TEMPpty.getStringPpty("DI_nameLvl2_");
		String demTimNameLvl3 = TEMPpty.getStringPpty("DI_nameLvl3_");
		String name = String.valueOf(new StringBuffer(demTimNameLvl1).append(demTimNameLvl2).append(demTimNameLvl3));

		try {
			LOG.debug("Initialising ORB...");
			String ORBInitRef = "NameService=corbaloc:iiop:";
			ORBInitRef = ORBInitRef
					+ String.valueOf(new StringBuffer(TEMPpty.getStringPpty("NameServerAddress_")).append(":").append(
							TEMPpty.getStringPpty("NameServerPort_")).append("/").append(
							TEMPpty.getStringPpty("NameService_")));
			Properties orbPpty = new Properties();
			orbPpty.put("org.omg.CORBA.ORBInitRef", ORBInitRef);
			ORB orb = ORB.init(((String[]) (null)), orbPpty);
			LOG.debug("Resolving initial ref...");
			org.omg.CORBA.Object obj = orb.resolve_initial_references("NameService");
			NamingContextExt context = NamingContextExtHelper.narrow(obj);
			LOG.debug("Resolving Name:".concat(String.valueOf(String.valueOf(name))));
			obj = context.resolve_str(name);
			LOG.debug("Object Resolved");
			temObj = DEM_TEMHelper.narrow(obj);
			LOG.debug("Successful in obtaining TEM Corba object.");
		} catch (Exception e) {
			LOG.error("Error in obtaining TEM corba object:" + e.getMessage(), e);
			throw e;
		}
		return temObj;
	}

	public static void main(String args[]) {
		String property_filename[] = new String[args.length];
		property_filename = args;
		tempPpty = new TEMPpty(property_filename);
		String testCase = "4";
		testCaseSwitch = new StringTokenizer(testCase, ",");
		ciFilename = TEMPpty.getStringPpty("test_ci_filename");
		aidFilename = TEMPpty.getStringPpty("test_aid_filename");
		irFilename = TEMPpty.getStringPpty("test_ir_filename");
		sysFilename = TEMPpty.getStringPpty("test_syshealth_filename");
		saFilename = TEMPpty.getStringPpty("test_sa_filename");
		aidStatusFilename = TEMPpty.getStringPpty("test_aidstatus_filename");
		manualControlFilename = TEMPpty.getStringPpty("test_manualcontrol_filename");
		demThreadCycle = TEMPpty.getIntPpty("DEM_THREAD_CYCLE");
		DEMClientTest demClient = new DEMClientTest(args);
		System.exit(0);
	}

	private Hashtable getActivatedIP(String filename) {
		Hashtable tblIP = new Hashtable();
		String curIRID = "";
		String curIPID = "";
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filename)));
			do {
				String inline;
				if ((inline = br.readLine()) == null)
					break;
				if (inline.indexOf("#") < 0)
					if (inline.indexOf("IRID") >= 0) {
						StringTokenizer st = new StringTokenizer(inline, ",");
						ActIP ip = new ActIP(null);
						st.nextToken();
						String eqline = st.nextToken();
						curIRID = eqline.substring(eqline.indexOf("=") + 1, eqline.length()).trim();
						ip.irId = Integer.parseInt(curIRID);
						eqline = st.nextToken();
						curIPID = eqline.substring(eqline.indexOf("=") + 1, eqline.length()).trim();
						ip.ipId = Integer.parseInt(curIPID);
						ip.actIpTime = System.currentTimeMillis();
						eqline = st.nextToken();
						int size = Integer.parseInt(eqline.substring(eqline.indexOf("=") + 1, eqline.length()).trim());
						ip.strucIPCmdArr = new structIPCmd[size];
						for (int i = 0; i < size; i++) {
							structIPCmd newCmd = new structIPCmd();
							ip.strucIPCmdArr[i] = newCmd;
						}

						String key = String.valueOf(new StringBuffer(curIRID).append("|").append(curIPID));
						tblIP.put(key, ip);
						LOG.debug(new StringBuffer("New IR=").append(ip.irId).append(" IP=").append(ip.ipId).append(
								" CmdList=").append(ip.strucIPCmdArr.length).append(" TblSize=").append(tblIP.size()));
					} else {
						StringTokenizer st = new StringTokenizer(inline, ",");
						String key = String.valueOf(new StringBuffer(curIRID).append("|").append(curIPID));
						ActIP ip = (ActIP) tblIP.get(key);
						int counttk = st.countTokens();
						String eqline = "";
						int cmdId = 0;
						for (int i = 0; i < counttk; i++) {
							if (i == 0) {
								st.nextToken();
								continue;
							}
							if (i == 1) {
								eqline = st.nextToken();
								cmdId = 1 + Integer.parseInt(eqline.substring(eqline.lastIndexOf("]") + 5,
										eqline.length()).trim());
								ip.strucIPCmdArr[cmdId - 1].cmd_id = cmdId;
								continue;
							}
							if (i == 2) {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].sys_id = eqline.substring(1, eqline.length());
								continue;
							}
							if (i == 3) {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].eqt_ctrl_type = eqline.substring(1, eqline.length());
								continue;
							}
							if (i == 4) {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].eqt_site_id = eqline.substring(1, eqline.length());
								continue;
							}
							if (i == 5) {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].cmd_status = eqline.substring(1, eqline.length());
								continue;
							}
							if (i == 6) {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].cmd_parameter_list = eqline.substring(1, eqline.length());
							} else {
								eqline = st.nextToken();
								ip.strucIPCmdArr[cmdId - 1].cmd_parameter_list = String
										.valueOf(ip.strucIPCmdArr[cmdId - 1].cmd_parameter_list)
										+ "," + eqline;
							}
						}

						tblIP.put(key, ip);
					}
			} while (true);
			br.close();
		} catch (Exception e) {
			LOG.error("Exception caught: " + e.getMessage(), e);
		}
		for (Enumeration en = tblIP.elements(); en.hasMoreElements();) {
			ActIP ip = (ActIP) en.nextElement();
			LOG.debug(new StringBuffer(" getActivatedIP(): IR=").append(ip.irId).append(" IP=").append(ip.ipId));
			int j = 0;
			while (j < ip.strucIPCmdArr.length) {
				LOG.trace(new StringBuffer(" id=").append(ip.strucIPCmdArr[j].cmd_id).append(" Ctr=").append(
						ip.strucIPCmdArr[j].eqt_ctrl_type).append(" site=").append(ip.strucIPCmdArr[j].eqt_site_id)
						.append(" ").append(ip.strucIPCmdArr[j].cmd_status).append(" ").append(
								ip.strucIPCmdArr[j].cmd_parameter_list));
				j++;
			}
		}

		return tblIP;
	}

	private void getLinkData() {
		Vector vtr_linkData = null;
		String key = "";
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(aidFilename)));
			int SA = 0;
			String inline = br.readLine();
			do {
				if ((inline = br.readLine()) == null) {
					break;
				}
				StringTokenizer st = new StringTokenizer(inline, ",");
				if (inline.indexOf("Time") >= 0) {
					if (vtr_linkData != null) {
						LOG.debug(new StringBuffer(" TimeInt=").append(key).append(" LinkDataSize=").append(
								vtr_linkData.size()));
					}
					st.nextToken();
					vtr_linkData = new Vector();
					key = st.nextToken();
				} else if (inline.indexOf("#") < 0) {
					LinkTrafficData lk = new LinkTrafficData();
					lk.setLinkID(Integer.parseInt(st.nextToken()));
					lk.setSpeed(Float.parseFloat(st.nextToken()));
					lk.setVolume(Integer.parseInt(st.nextToken()));
					lk.setOccupancy(Float.parseFloat(st.nextToken()));
					lk.setDegreeOfSaturation(Integer.parseInt(st.nextToken()));
					vtr_linkData.addElement(lk);
					tblLnkData.put(key, vtr_linkData);
					SA = Integer.parseInt(st.nextToken());
					SAObj saobj = new SAObj(0, "RC1", SA, lk.getDegreeOfSaturation(), null);
					vtrSa.addElement(saobj);
				}
			} while (true);
			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getLinkData: " + e.getMessage(), e);
		}
	}

	private void getSAData() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(saFilename)));
			for (String inline = br.readLine(); (inline = br.readLine()) != null;) {
				StringTokenizer st = new StringTokenizer(inline, ",");
				SAObj sa = new SAObj(null);
				sa.saTime = Integer.parseInt(st.nextToken());
				sa.saRegion = st.nextToken();
				sa.stratApp = Integer.parseInt(st.nextToken());
				sa.degSat = Integer.parseInt(st.nextToken());
				vtrSa.addElement(sa);
			}

			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getSAData: " + e.getMessage(), e);
		}
	}

	private void getSysHealth() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(sysFilename)));
			String inline = br.readLine();
			do {
				if ((inline = br.readLine()) == null) {
					break;
				}
				if (inline.indexOf("#") < 0) {
					vtrSyshealth.addElement(inline);
				}
			} while (true);
			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getSysHealth: " + e.getMessage(), e);
		}
	}

	private void getAIDStatus() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(aidStatusFilename)));
			String inline = br.readLine();
			do {
				if ((inline = br.readLine()) == null) {
					break;
				}
				if (inline.indexOf("#") < 0) {
					vtrAidstatus.addElement(inline);
				}
			} while (true);
			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getAIDStatus: " + e.getMessage(), e);
		}
	}

	private void getManualControlStatus() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(manualControlFilename)));
			String inline = br.readLine();
			do {
				if ((inline = br.readLine()) == null) {
					break;
				}
				if (inline.indexOf("#") < 0) {
					vtrManualControl.addElement(inline);
				}
			} while (true);
			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getManualControlStatus: " + e.getMessage(), e);
		}
	}

	private void getIRData() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(irFilename)));
			int id = 0;
			long sdtDate = 0L;
			long edtDate = 0L;
			String roadName = "";
			float upPoint = 0.0F;
			float dnPoint = 0.0F;
			int upNodeId = 0;
			int dnNodeId = 0;
			String locDetail = "";
			long congtEdtDate = 0L;
			String laneBlockage = "";
			float qEndPoint = 0.0F;
			int cause = 0;
			long timeOfRem = 0L;
			String newOrUpdate = "";
			String ipid = "";
			String inline = br.readLine();
			do {

				if (inline == null) {
					break;
				}
				if (inline.indexOf("#") < 0) {
					StringTokenizer st = new StringTokenizer(inline, ",");
					id = Integer.parseInt(st.nextToken());
					byte type = Byte.parseByte(st.nextToken());
					sdtDate = System.currentTimeMillis();
					Date udate = irdateformat.parse(st.nextToken());
					edtDate = udate.getTime();
					byte dir = Byte.parseByte(st.nextToken());
					roadName = st.nextToken();
					upPoint = Float.parseFloat(st.nextToken());
					dnPoint = Float.parseFloat(st.nextToken());
					upNodeId = Integer.parseInt(st.nextToken());
					dnNodeId = Integer.parseInt(st.nextToken());
					byte loc_type = Byte.parseByte(st.nextToken());
					byte loc_code = Byte.parseByte(st.nextToken());
					locDetail = st.nextToken();
					byte veriState = Byte.parseByte(st.nextToken());
					laneBlockage = st.nextToken();
					boolean congtStatus;
					if (Integer.parseInt(st.nextToken()) == 1)
						congtStatus = true;
					else
						congtStatus = false;
					udate = irdateformat.parse(st.nextToken());
					congtEdtDate = udate.getTime();
					qEndPoint = Float.parseFloat(st.nextToken());
					udate = irdateformat.parse(st.nextToken());
					timeOfRem = udate.getTime();
					cause = Integer.parseInt(st.nextToken());
					byte type_detail = Byte.parseByte(st.nextToken());
					newOrUpdate = st.nextToken();
					ipid = st.nextToken();
					vtrIrIpState.addElement(String.valueOf(String.valueOf((new StringBuffer(String.valueOf(String
							.valueOf(newOrUpdate)))).append(",").append(id).append("|").append(ipid))));
					structTEMIR strucir = new structTEMIR();
					strucir.id = id;
					strucir.type = type;
					strucir.sdt_date = sdtDate;
					strucir.edt_date = edtDate;
					strucir.dir = dir;
					strucir.road_name = roadName;
					strucir.up_point = upPoint;
					strucir.dn_point = dnPoint;
					strucir.up_node_id = upNodeId;
					strucir.dn_node_id = dnNodeId;
					strucir.loc_type = loc_type;
					strucir.loc_code = loc_code;
					strucir.loc_detail = locDetail;
					strucir.veri_state = veriState;
					strucir.lane_blockage = laneBlockage;
					strucir.congt_status = congtStatus;
					strucir.congt_sdt_date = Long.parseLong("0");
					strucir.congt_edt_date = congtEdtDate;
					strucir.q_end_point = qEndPoint;
					strucir.cause = cause;
					strucir.time_of_removal = timeOfRem;
					strucir.type_detail = type_detail;
					vtrIr.addElement(strucir);
				}

				inline = br.readLine();
			} while (true);
			LOG.debug(" getIRData(): Num Of IR=" + vtrIr.size());
			br.close();
		} catch (Exception e) {
			LOG.error("Error in DEMClientTest.getIRData: " + e.getMessage(), e);
		}
	}

	public void insertEqtStatusBefIPToDB(int irId, int ipId, long genDate, structIPCmd ipList[]) throws Exception {
		String sqlPrepared = "";
		String sqlQuery = "";
		int count = -1;
		OraclePreparedStatement ps = null;
		OracleResultSet rs = null;
		CharacterSet characterSet = CharacterSet.make(1);
		String sysId = "";
		String eqtSiteId = "";
		String eqtCtrlType = "";
		String cmdStatus = "";
		String curAttr = "";
		try {
			LOG.debug(new StringBuffer("5a OIE insertEqtStatusBefIPToDB(): DBO.EQT_STATUS_BEF_IP IR=").append(irId)
					.append(" IP=").append(ipId));
			DBConnect dbconnLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);
			for (int i = 0; i < ipList.length; i++) {
				sysId = ipList[i].sys_id;
				eqtSiteId = ipList[i].eqt_site_id;
				eqtCtrlType = ipList[i].eqt_ctrl_type;
				cmdStatus = ipList[i].cmd_status;
				if (!sysId.equalsIgnoreCase("EMAS") && !sysId.equalsIgnoreCase("ST")
						|| "OA,NA,MA,OD".indexOf(cmdStatus) < 0) {
					continue;
				}

				sqlQuery = "SELECT COUNT(1) FROM DBO.EQT_STATUS_BEF_IP";
				sqlQuery = sqlQuery
						+ String.valueOf(new StringBuffer(" WHERE EQUIP_ID='").append(eqtSiteId).append("'"));

				rs = dbconnLive.executeQuery(sqlQuery);

				while (rs.next()) {
					count = rs.getInt("COUNT(1)");
				}

				if (rs != null) {
					rs.close();
				}
				if (count > 0) {
					curAttr = EquipmentStatus.getCurrentEqtStatusFromDB(dbconnLive, eqtSiteId, eqtCtrlType, sysId);
				} else if (eqtCtrlType.equals("TID")) {
					curAttr = "0|0|1800-CALL LTA, ";
				} else if (eqtCtrlType.equals("TED")) {
					curAttr = "DEFMSG, , ";
				} else if (eqtCtrlType.equals("TMD")) {
					curAttr = "0|0|1800-CALL LTA, ";
				} else if (eqtCtrlType.equals("TSD")) {
					curAttr = "0|0";
				} else if (eqtCtrlType.equals("TTD")) {
					curAttr = "0|1800-HELP";
				} else if (eqtCtrlType.equals("LUS")) {
					curAttr = "0";
				}

				sqlPrepared = "INSERT INTO DBO.EQT_STATUS_BEF_IP ( LAST_ATTR_VALUE, LAST_CL, LAST_SP, LAST_LP, LAST_OP, EQUIP_ID, IR_ID, IP_ID";
				sqlPrepared = sqlPrepared.concat(") VALUES(? ,? ,? ,? ,? ,? ,? ,? ");
				sqlPrepared = sqlPrepared.concat(")");

				ps = (OraclePreparedStatement) dbconnLive.prepareStatement(sqlPrepared);

				int columnCount = 0;
				ps.setCHAR(++columnCount, new CHAR(curAttr, characterSet));
				ps.setCHAR(++columnCount, new CHAR("0", characterSet));
				ps.setCHAR(++columnCount, new CHAR("0", characterSet));
				ps.setCHAR(++columnCount, new CHAR("0", characterSet));
				ps.setCHAR(++columnCount, new CHAR("0", characterSet));
				ps.setCHAR(++columnCount, new CHAR(eqtSiteId, characterSet));
				ps.setNUMBER(++columnCount, new NUMBER(irId));
				ps.setNUMBER(++columnCount, new NUMBER(ipId));
				LOG.debug(new StringBuffer(" IR=").append(irId).append(" IP=").append(ipId).append(" Eqt=").append(
						eqtSiteId).append(" CurAttr=").append(curAttr));
				ps.execute();
				ps.close();
			}

			dbconnLive.dbClose();
		} catch (SQLException sqle) {
			LOG.error("Error in DEMClientTest.insertEqtStatusBefIPToDB: " + sqle.getMessage(), sqle);
			throw new Exception("Error insertEqtStatusBefIPToDB():" + sqle.getMessage());
		}
	}

	public void insertToGisVmsAttrDB(structIPCmd ipList[]) throws Exception {
		String sqlPrepared = "";
		int count = -1;
		OraclePreparedStatement ps = null;
		CharacterSet characterSet = CharacterSet.make(1);
		String sysId = "";
		String eqtSiteId = "";
		String eqtCtrlType = "";
		String cmdStatus = "";
		String cmdParam = "";
		String curAttr = "";
		int flashMode = 0;
		int picCode = -1;
		String line1 = " ";
		String line1A = " ";
		String line1B = " ";
		String line2 = " ";
		String line2A = " ";
		String line3 = " ";
		String line3A = " ";
		DBConnect dbconnLive = null;

		try {
			LOG.debug("5b OIE insertToGisVmsAttrDB(): GISDBO.GIS_TUN_LUS_ATTR and GISDBO.GIS_VMS_ATTR");
			dbconnLive = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLLive, TEMPpty.dbUserLive,
					TEMPpty.dbPasswordLive);

			for (int i = 0; i < ipList.length; i++) {
				sysId = ipList[i].sys_id;
				eqtSiteId = ipList[i].eqt_site_id;
				eqtCtrlType = ipList[i].eqt_ctrl_type;
				cmdStatus = ipList[i].cmd_status;
				cmdParam = ipList[i].cmd_parameter_list;
				if (sysId.equals("EMAS") && "OA,NA,MA,OD".indexOf(cmdStatus) >= 0)
					if (eqtCtrlType.equals("LUS")) {
						sqlPrepared = "UPDATE GISDBO.GIS_TUN_LUS_ATTR SET GRAPHIC_CODE=? ";
						sqlPrepared = sqlPrepared + "WHERE EQT_ID=?";

						ps = (OraclePreparedStatement) dbconnLive.prepareStatement(sqlPrepared);

						picCode = Integer.parseInt(cmdParam);
						int columnCount = 0;
						ps.setNUMBER(++columnCount, new NUMBER(picCode));
						ps.setCHAR(++columnCount, new CHAR(eqtSiteId, characterSet));
						LOG.trace(new StringBuffer(" Eqt=").append(eqtSiteId).append(" CurAttr=").append(cmdParam));
						ps.execute();
						ps.close();
					} else {
						sqlPrepared = "UPDATE GISDBO.GIS_VMS_ATTR SET FLASHING_MODE=?,GRAPHIC_CODE=?,LINE1=?,LINE1A=?,LINE1B=?,LINE2=?,LINE2A=?,LINE3=?,LINE3A=? ";
						sqlPrepared = sqlPrepared + "WHERE EQT_ID=?";

						ps = (OraclePreparedStatement) dbconnLive.prepareStatement(sqlPrepared);
						if (eqtCtrlType.equals("TID")) {
							StringTokenizer tkd = new StringTokenizer(cmdParam, "|");
							picCode = Integer.parseInt(tkd.nextToken());
							flashMode = Integer.parseInt(tkd.nextToken());
							StringTokenizer tkl = new StringTokenizer(tkd.nextToken(), ",");
							if (tkl.countTokens() == 2) {
								line1 = tkl.nextToken();
								StringTokenizer tkp = new StringTokenizer(line1, "/");
								if (tkp.countTokens() >= 2) {
									line1 = tkp.nextToken();
									line1A = tkp.nextToken();
								}
								line2 = tkl.nextToken();
								tkp = new StringTokenizer(line2, "/");
								if (tkp.countTokens() >= 2) {
									line2 = tkp.nextToken();
									line2A = tkp.nextToken();
								}
							} else {
								line1 = tkl.nextToken();
								StringTokenizer tkp = new StringTokenizer(line1, "/");
								if (tkp.countTokens() >= 2) {
									line1 = tkp.nextToken();
									line1A = tkp.nextToken();
								}
							}
						} else if (eqtCtrlType.equals("TED")) {
							StringTokenizer tkl = new StringTokenizer(cmdParam, ",");
							line1 = tkl.nextToken();
							StringTokenizer tkp = new StringTokenizer(line1, "/");
							if (tkp.countTokens() >= 2) {
								line1 = tkp.nextToken();
								line1A = tkp.nextToken();
							}
							line2 = tkl.nextToken();
							tkp = new StringTokenizer(line2, "/");
							if (tkp.countTokens() >= 2) {
								line2 = tkp.nextToken();
								line2A = tkp.nextToken();
							}
							line3 = tkl.nextToken();
							tkp = new StringTokenizer(line3, "/");
							if (tkp.countTokens() >= 2) {
								line3 = tkp.nextToken();
								line3A = tkp.nextToken();
							}
						} else if (eqtCtrlType.equals("TMD")) {
							StringTokenizer tkd = new StringTokenizer(cmdParam, "|");
							picCode = Integer.parseInt(tkd.nextToken());
							flashMode = Integer.parseInt(tkd.nextToken());
							StringTokenizer tkl = new StringTokenizer(tkd.nextToken(), ",");
							line1 = tkl.nextToken();
							StringTokenizer tkp = new StringTokenizer(line1, "/");
							if (tkp.countTokens() >= 2) {
								line1 = tkp.nextToken();
								line1A = tkp.nextToken();
							}
							line2 = tkl.nextToken();
							tkp = new StringTokenizer(line2, "/");
							if (tkp.countTokens() >= 2) {
								line2 = tkp.nextToken();
								line2A = tkp.nextToken();
							}
						} else if (eqtCtrlType.equals("TTD")) {
							StringTokenizer tkd = new StringTokenizer(cmdParam, "|");
							flashMode = Integer.parseInt(tkd.nextToken());
							StringTokenizer tkl = new StringTokenizer(tkd.nextToken(), ",");
							line1 = tkl.nextToken();
							StringTokenizer tkp = new StringTokenizer(line1, "/");
							if (tkp.countTokens() == 3) {
								line1 = tkp.nextToken();
								line1A = tkp.nextToken();
								line1B = tkp.nextToken();
							} else if (tkp.countTokens() == 2) {
								line1 = tkp.nextToken();
								line1A = tkp.nextToken();
							}
						} else if (eqtCtrlType.equals("TSD")) {
							StringTokenizer tkd = new StringTokenizer(cmdParam, "|");
							picCode = Integer.parseInt(tkd.nextToken());
							flashMode = Integer.parseInt(tkd.nextToken());
						}
						int columnCount = 0;
						ps.setNUMBER(++columnCount, new NUMBER(flashMode));
						ps.setNUMBER(++columnCount, new NUMBER(picCode));
						ps.setCHAR(++columnCount, new CHAR(line1, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line1A, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line1B, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line2, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line2A, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line3, characterSet));
						ps.setCHAR(++columnCount, new CHAR(line3A, characterSet));
						ps.setCHAR(++columnCount, new CHAR(eqtSiteId, characterSet));
						LOG.trace(new StringBuffer(" Eqt=").append(eqtSiteId).append(" flash=").append(flashMode)
								.append(" pic=").append(picCode).append(" CurAttr=").append(cmdParam));
						ps.execute();
						ps.close();
					}
				flashMode = 0;
				picCode = -1;
				line1 = " ";
				line1A = " ";
				line1B = " ";
				line2 = " ";
				line2A = " ";
				line3 = " ";
				line3A = " ";
			}

		} catch (SQLException sqle) {
			LOG.error("Error in DEMClientTest.insertToGisVmsAttrDB: " + sqle.getMessage(), sqle);
			throw new Exception("Error insertToGisVmsAttrDB():" + sqle.getMessage());
		} finally {
			if (dbconnLive != null) {
				dbconnLive.dbClose();
			}
		}
	}

	public void insertActIPToHistDB(int irId, int ipId, long genDate, structIPCmd ipList[]) throws Exception {
		String sqlcount = "";
		String sqlPrepared = "";
		OraclePreparedStatement ps = null;
		CharacterSet characterSet = CharacterSet.make(1);
		try {
			DBConnect dbconnHist = new DBConnect(TEMPpty.jdbcDriver, TEMPpty.dbURLHist, TEMPpty.dbUserHist,
					TEMPpty.dbPasswordHist);
			sqlPrepared = "INSERT INTO DBO.HIST_ACTIVATED_IP ( ACTIVATED_DATE, ACTIVATED_IP, IR_ID, IP_ID";
			sqlPrepared = sqlPrepared + ") VALUES(? ,? ,? ,? ";
			sqlPrepared = sqlPrepared + (")");
			LOG.debug(String.valueOf(String.valueOf((new StringBuffer(
					"5c DEM insertActIPToHistDB(): DBO.HIST_ACTIVATED_IP irId=")).append(irId).append(" ipid=").append(
					ipId))));

			ps = (OraclePreparedStatement) dbconnHist.prepareStatement(sqlPrepared);

			int columnCount = 0;
			ps.setTIMESTAMP(++columnCount, new TIMESTAMP(new Timestamp(genDate)));
			java.lang.Object actionObjArray[] = new java.lang.Object[ipList.length];
			for (int i = 0; i < ipList.length; i++) {
				java.lang.Object actionAttribs[] = new java.lang.Object[7];
				actionAttribs[0] = String.valueOf(ipList[i].cmd_id);
				actionAttribs[1] = ipList[i].sys_id;
				actionAttribs[2] = ipList[i].eqt_ctrl_type;
				actionAttribs[3] = ipList[i].eqt_site_id;
				actionAttribs[4] = ipList[i].cmd_parameter_list;
				actionAttribs[5] = ipList[i].cmd_status;
				actionAttribs[6] = String.valueOf(ipList[i].ack);
				StructDescriptor sd = StructDescriptor.createDescriptor("DBO.ACTIVATED_IP_OBJ", dbconnHist
						.getConnection());
				STRUCT actionStruct = new STRUCT(sd, dbconnHist.getConnection(), actionAttribs);
				actionObjArray[i] = actionStruct;
			}

			ARRAY actionARRAY = null;
			ArrayDescriptor actionDescriptor = ArrayDescriptor.createDescriptor("DBO.ACTIVATED_IP_TBL", dbconnHist
					.getConnection());
			actionARRAY = new ARRAY(actionDescriptor, dbconnHist.getConnection(), ((java.lang.Object) (actionObjArray)));
			ps.setARRAY(++columnCount, actionARRAY);
			ps.setNUMBER(++columnCount, new NUMBER(irId));
			ps.setNUMBER(++columnCount, new NUMBER(ipId));
			ps.close();
			dbconnHist.dbClose();
		} catch (SQLException sqle) {
			throw new Exception("Error connecting to database:" + sqle.getMessage(), sqle);
		}
	}
}
