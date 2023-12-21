// SimPty.h: interface for the CSimPty class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_SIMPTY_H__3C48802A_9F34_4B9F_8E39_5FE142855D83__INCLUDED_)
#define AFX_SIMPTY_H__3C48802A_9F34_4B9F_8E39_5FE142855D83__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "afxtempl.h"
#include "DayCatParam.h"


/**
 * <p>Title: CLogger/p>
 * <p>Description: Object to store all properties and  values</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CSimPty  
{
public:
	CSimPty();
	virtual ~CSimPty();
	static CString getProperty(CString ptyName);
	static void reloadPty();

	static void assignPassword(CString variable, CString value);
	static void writePasswordFile();
	static void clearBuffer();
	static void setCurrentSimEnv(int env);
	static int getCurrentSimEnv();
	static void setStartingPort(int portID);
	static int getStartingPort();
	static void setCurrentPort(int portID);
	static int getCurrentPort();
	static int getPreviousPort();

	//------------  [A] Constant Values ------------ 
	static const int ENV_DEV;
	static const int ENV_OPE;
	static const int ENV_OFFLINE;
	static const int NA_SOCKPORT;
	static const int NA_SIMENV;
	static const char IR_LANE_NORMAL;
	static const char IR_LANE_EVENT;
	static const char IR_LANE_CLOSED_LTA;
	static const char IR_LANE_CLOSED_EVENT;
	static const char IR_LANE_UNUSED;
	static const CString REQ_AEI;
	static const CString REQ_SIP;
	static const CString REQ_PDT;
	static const CString REQ_CAL;
	static const int RELOAD_NS;  //reload due to ns down 
	static const int RELOAD_PTY;  //reload due to pty file change, also used for total reload of buffer
	static const int RELOAD_PWD; //reload due to pwd change
	static const int RELOAD_FTP; //reload due to FTP (download of newest network)
	static const int RELOAD_DAILY; //reload due to FTP (download of newest network)
	static const int TERM_EXIT; 
	static const int TERM_ENV; 
	static const CString HDR_SITE;
	static const CString HDR_IRTYPE;
	static const CString HDR_IRVIS;
	static const CString HDR_IP;
	static const CString HDR_IR;
	static const CString HDR_NUMMSG;
	static const CString HDR_REQUEST;
	static const CString HDR_ERP;
	static const CString HDR_EXPTID; //header for Experiment ID
	static const CString HDR_OD; //header for Traffic Demand Name
	static const CString HDR_STATINT; //header for Traffic Demand Name
	static const CString HDR_DETINT; //header for Traffic Demand Name
	static const CString HDR_FN_SITEID; //header for Site ID filename
	static const CString HDR_NETWORKNAME;
	static const CString HDR_NEWNETWORKNAME;
	static const CString HDR_DB_HOSTNAME;
	static const CString HDR_DSN_LIVE;
	static const CString HDR_DB_LIVEUSR;
	static const CString HDR_DB_LIVEPWD;
	static const CString HDR_ZONE_SCENARIO;
	static const CString HDR_ZONE_PROBNET;
	static const CString HDR_DUMMY_DEMAND;
	static const CString HDR_DUMMY_OD;
	static const CString HDR_DUMMY_CP;
	static const CString HDR_LISTZONEATT;
	static const CString HDR_DUMMY_MCP;
	static const CString HDR_IS_SAVENETWORK;
	static const CString HDR_LOG_LEVEL;
	static const CString HDR_FD_LOGFILE;
	static const CString HDR_CUR_PORT;
	static const CString HDR_SOCK_ADD;
	static const CString HDR_SOCK_PRIPORT;
	static const CString HDR_SOCK_SECPORT;
	static const CString HDR_SOCK_ODPORT;
	static const CString HDR_FN_DEV_CMD;
	static const CString HDR_FN_OPEPRI_CMD;
	static const CString HDR_FN_OPESEC_CMD;
	static const CString HDR_RELOAD_DAILY; 

	static const CString IP_SYS_IT;
	static const CString IP_SYS_EM;
	static const CString IP_SYS_GL;
	static const CString IP_SYS_DL;
	static const CString IP_SYS_KPE;
	static const CString IP_SYS_ST;

	static const CString IP_SYS_EA; // YL

	static const CString IP_CTR_TID;
	static const CString IP_CTR_TTD;
	static const CString IP_CTR_TED;
	static const CString IP_CTR_TSD;
	static const CString IP_CTR_TMD;
	static const CString IP_CTR_LUS;
	static const CString IP_CTR_OP;
	static const CString IP_CTR_SP;
	static const CString IP_CTR_LP;
	static const CString IP_CTR_CL;
	static const CString IP_CTR_APS;
	static const CString IP_CTR_AL;
	static const CString IP_CTR_GWR;
	static const CString IP_CTR_DP;
	static const CString IP_CTR_FAX;
	static const CString IP_CTR_PAGE;
	static const CString IP_CTR_PHONE;
	static const CString IP_CTR_KPELUS;
	static const CString IP_CTR_KPETID;
	static const CString IP_CTR_KPEAVMS;
	static const CString IP_CTR_KPEEVMS;
	static const CString IP_CTR_KPETVMS;
	static const CString IP_CTR_KPETLED;
	static const CString IP_CTR_KPETFS;
	static const CString IP_CTR_KPEBARRIER;
	static const CString IP_CTR_KPEVSL;

	static const CString IP_CTR_EARVMS;  // YL
	static const CString IP_CTR_EACVMS;  // YL


	static const CString EQTSUFFIX_TID;  
	static const CString EQTSUFFIX_LUS;  
	static const CString EQTSUFFIX_TMD;  
	static const CString EQTSUFFIX_TTD;  
	static const CString EQTSUFFIX_TED;  
	static const CString EQTSUFFIX_KPELUS;  
	static const CString EQTSUFFIX_KPETID;  
	static const CString EQTSUFFIX_KPEAVMS;  
	static const CString EQTSUFFIX_KPEEVMS;  
	static const CString EQTSUFFIX_KPETVMS;  
	static const CString EQTSUFFIX_KPETLED;  
	static const CString EQTSUFFIX_KPETFS;  
	static const CString EQTSUFFIX_KPEVSL;  
	static const CString EQTSUFFIX_KPEBARRIER; 
	
	static const CString EQTSUFFIX_EARVMS;  // YL
	static const CString EQTSUFFIX_EACVMS;  // YL




	static const CString IP_CMD_ACCEPT; //IP Cmd Status:2nd Char,Accepted
	static const CString IP_CMD_DUPLICATE; //IP CmdStatus:2nd Char,Duplicate 
	static const CString IP_ACT_CHGSPD;
	static const CString IP_ACT_LANECLOSE;
	static const CString IP_ACT_FORCETURN;
	static const CString IP_ACT_GREENRAMP;
	static const CString IP_ACT_FLOWRAMP;
	static const int IP_STATUS_INPROG;
	static const int IP_STATUS_READY; 
	static const int IP_STATUS_EXECUTED; 
	static const int IP_STATUS_NOUPDATE; 
	static const int IR_LOCCODE_MAIN;
	static const int IR_LOCCODE_EXI;

// YL - add for EA
	static const int IR_LOCCODE_JUNC;
	static const int IR_LOCCODE_ENT_TO_EAC;
	static const int IR_LOCCODE_EXI_FROM_EAC;
	static const int IR_LOCCODE_FLYOVER;
	static const int IR_LOCCODE_UNDERPASS;
	


	static const int IR_LOCCODE_ENT;
	static const int IR_LOCTYPE_EWAY;
	static const int IR_LOCTYPE_TUN;
	static const int IR_LOCTYPE_ART;

// YL - add for EA
	static const int IR_LOCTYPE_EA;

	static const int IR_VERI_CONFIRM;
	static const int IR_VERI_PROGRESS;
	static const int IR_VERI_OVER;
	static const int IR_VERI_NOTIFY;
	static const int IR_VERI_ANTICIPATE;
	static const int IR_CONGT_YES;
	static const int IR_CONGT_NO;
	static const int IR_VISI_NORM;
	static const int IR_VISI_REDUCE;
	static const int IR_VISI_GREATREDUCE;
	static const int IR_VISI_UNKNOWN; //Means empty field at IW
	static const float DEF_IR_LENGTH; //IMPORTANT - must have at least this length, else AIMSUN API error
	static const float DEF_IR_DISTTOUPNODE;
	static const int DEF_IR_LANEID;
	static const int DEF_IR_DUR;
	static const int IR_DIR_FT;
	static const int IR_DIR_TF;
	static const int ERPDAY_SUN;  //Erp day type id
	static const int ERPDAY_SAT;  //Erp day type id
	static const int ERPDAY_WKDAY;  //Erp day type id
	static const int ERPDAY_PUBHOL;  //Erp day type id
	static const int ERPDAY_EVEPUBHOL;  //Erp day type id
	static const int ERPVEH_CAR; //ERP veh class ID
	static const int ERPVEH_LGV; //ERP veh class ID
	static const int ERPVEH_HGV; //ERP veh class ID
	static const int MAX_LICENSES;

	static const int NA_IRID;
	static const int NA_IR_DIR;
	static const int MAX_IRID;
	static const int NA_IPID;
	static const int MAX_IPID;
	static const int NA_LINKID;
	static const int MAX_LINKID;
	static const int NA_DETID;
	static const int NA_NODEID;
	static const int MAX_IR_LANEID;
	static const int MAX_IR_RDNAME;
	static const int NA_IR_TYPEDET;
	static const int NA_IR_TYPE;
	static const CTime NA_IR_CTIME;
	static const int NA_TIME;
	static const int NA_IR_VISI;
	static const int NA_IR_LOCTYPE;
	static const int NA_IR_LOCCODE;
	static const int NA_REQ_DUR;
	static const int MAX_REQ_DUR;
	static const int NA_REQ_RANGE;
	static const int MAX_REQ_RANGE;
	static const float NA_IR_LENGTH;
	static const float NA_IR_DISTTOUPNODE;
	static const int NA_RID;
	static const int NA_REQID;
	static const int MAX_REQID;
	static const int NA_ZONEID;
	static const int MAX_ZONEID;
	static const int NA_ODID;
	static const int MAX_ODID;
	static const int NA_EXPID;
	static const int MAX_EXPID;
	static const int NA_IP_ACK;
	static const CString NA_IP_OPESTATUS;
	static const CString NA_IP_TAGSTATUS;
	static const int NA_IP_CMDID;
	static const int MAX_IP_CMDID;
	static const CString NA_IP_EQTID;
	static const float NA_IR_KM;
	static const float MAX_IR_KM;
	static const float NA_LK_SPD;
	static const float MIN_LK_SPD;
	static const float MAX_LK_SPD;
	static const float NA_LK_OCC;
	static const float MIN_LK_OCC;
	static const float MAX_LK_OCC;
	static const float NA_LK_DENSITY;
	static const float MIN_LK_DENSITY;
	static const float MAX_LK_DENSITY;
	static const float NA_LK_HEADWAY;
	static const float MIN_LK_HEADWAY;
	static const float MAX_LK_HEADWAY;
	static const float NA_LK_LENGTH;
	static const float MAX_LK_LENGTH;
	static const int NA_LK_VOL;
	static const int MIN_LK_VOL;
	static const int MAX_LK_VOL;
	static const int NA_LK_TTIME;
	static const int MAX_LK_TTIME;
	static const int NA_SITEID;
	static const int NA_SSNO;
	static const int SITE_SIMULATED;
	static const int NA_OFFSET;
	static const int NA_PHASETIME;
	static const int MIN_PHASETIME;
	static const int MAX_PHASETIME;
	static const int NA_SPNO;
	static const float NA_ACT_COMPLEVEL;
	static const float DEF_ACT_COMPLEVEL;
	static const float DEF_ACT_SPDLIMRED;
	static const int DEF_ACT_CENTROID;
	static const int NA_IR_LANEID;
	static const float NA_LK_UDC;

	static const int VEH_ALL;
	static const int VEH_CARTAXI;
	static const int VEH_LGV;
	static const int VEH_HGVBUS;
	static const int NA_CAT_DAYTIME;
	static const int CAT_SUN_NIGHT;
	static const int CAT_SUN_AM;
	static const int CAT_SUN_INTER;
	static const int CAT_SUN_PM;
	static const int CAT_SAT_NIGHT;
	static const int CAT_SAT_AM;
	static const int CAT_SAT_INTER;
	static const int CAT_SAT_PM;
	static const int CAT_WKDAY_NIGHT;
	static const int CAT_WKDAY_AM;
	static const int CAT_WKDAY_INTER;
	static const int CAT_WKDAY_PM;
	static const int NA_LOGLEVEL;
	static const CString OD_WKDAY_MON;
	static const CString OD_WKDAY_TUE;
	static const CString OD_WKDAY_WED;
	static const CString OD_WKDAY_THU;
	static const CString OD_WKDAY_FRI;
	static const CString OD_WKDAY_SAT;
	static const CString OD_WKDAY_SUN;
	static const CString OD_WEATHER_SUNNY;
	static const CString OD_WEATHER_DRY;
	static const CString OD_WEATHER_WET;
	static const CString OD_WEATHER_RAIN;
	static const CString OD_WEATHER_SNOW;
	static const CString OD_WEATHER_FOG;
	static const CString OD_EVENT_NOEVENT;
	static const CString OD_SEASON_SUMMER;
	static const CString OD_SEASON_WINTER;
	static const CString OD_SEASON_SPRING;
	static const CString OD_SEASON_AUTUMN;
	static const CString OD_PARAM_STRNOTSET;
	static const CString OD_PARAM_INTNOTSET;

	static const CString IP_CMD_LINEDELIM;   //Line delimiter in command list
	static const CString IP_CMD_TOGGLEDELIM; //Page delimiter in command list
	static const CString IP_CMD_WILDCARD; //Character to represent anything in command list
	static const int KPE_EQT_STATUS_ON;
	static const int KPE_EQT_STATUS_OFF;
	static const int KPE_BARRIER_OPEN;
	static const int KPE_BARRIER_CLOSE;
	static const int KPE_BARRIER_FAILURE;
	static const int KPE_RAMP_OPEN;
	static const int KPE_RAMP_CLOSE;
	static const CString KPE_CODEMAP_STA; 
	static const CString KPE_CODEMAP_DIS; 

	//------------  end [A] Constant Values ------------ 

	//------------  [B] Loaded From ppty file ------------ 
	static CString NAMESERVICE;
	static CString NS_ADD;
	static CString NS_PORT;
	static int NUM_CORBA_RETRY;
	static int CORBA_RETRY_CYCLE;
	static CString DSN_LIVE;  //DB name for LIVE DB
	static CString DSN_HIST;
	static CString DB_HOSTNAME;
	static CString DB_LIVEUSR;
	static CString DB_LIVEPWD;
	static CString DB_HISTUSR;
	static CString DB_HISTPWD;
	static int LOG_LEVEL;
	static int MAX_LOGLINES;
	static CString FD_LOGFILE;
	static CString FD_PRI_NETWKDIR;
	static CString FD_SEC_NETWKDIR;
	static CString FD_DEV_NETWKDIR;
	static CString FN_AIMSUN;
	static CString FN_SITEID;
	static CString FN_OFFSET;
	static CString FN_DETLINKMAP;
	static CString FN_DEV_CMD;
	static CString FN_CALIB_CMD;
	static CString FN_OPEPRI_CMD;
	static CString FN_OPESEC_CMD;
	static CString FN_DEV_PY;
	static CString FN_CALIB_PY;
	static CString FN_OPEPRI_PY;
	static CString FN_OPESEC_PY;
	static int SIM_FREQMIN;
	static int DATAUPDATE_FREQMIN;
	static int LINKUPDATE_FREQMIN;
	static int SIM_DURSEC;
	static int MAX_RUNPSS;
	static int MAX_RUNSSS;
	static int OFFSET_JOBTIME;
	static int OFFSET_LINKDB;
	static CString SOCK_ADD;
	static CString SSS_ADD;
	static int SOCK_PRIPORT;  //Unique ID for PSS Port
	static int SOCK_SECPORT;  //Unique ID for SSS Port
	static int SOCK_ODPORT;  //Unique ID for Port to talk to OD Matcher
	static int SOCK_ANGSERVERPORT;  //Unique ID for Port to talk to aimsun direct client at SSS
	static float VOT_CAR;
	static float VOT_LGV;
	static float VOT_HGV;
	static float RATIO_CARTAXI; //Estimate of veh pop by type
	static float RATIO_LGV; //Estimate of veh pop by type
	static float RATIO_HGVBUS; //Estimate of veh pop by type
	static CList <CString, LPCSTR> VTR_TIMEPERIOD;  //Time Periods.  Separated by Hours
	static CString FN_FTP_PSS;
	static CString FN_FTP_SSS;
	static int FTPTIMEOUT;
	static CString FN_GETVMSASSOCLINKS;
	static CString FN_GLIDESMDATAGEN;
	static CString FN_SETSIGNALCP_PY;
	static int MAX_SPDATADUR;
	static CString FN_GETSECTID_PY;
	static CString FN_SAVENETWORK_PY;
	static CString FN_GETSITEID_PY;
	static CString NETWORKNAME;
	static CString DUMMY_DEMAND;
	static CString DUMMY_OD;
	static CString DUMMY_CP;
	static CString DUMMY_MCP;
	static CString IS_SAVENETWORK;
	static CMap< int, int, CDayCatParam, CDayCatParam& > MAP_SIMREQCONFIG;
	static float CAL_MAXERR;
	static int CAL_MINSIZE;
	static float PCUFACTOR_CAR;
	static float PCUFACTOR_LGV;
	static float PCUFACTOR_HGV;

	static int OD_RID_CAR;
	static int OD_RID_LGV;
	static int OD_RID_HGV;
	static float OD_MIN_SI;

	static CList<int, int> VTR_SIM_IRTYPE;  //List of IR types that are simulated by SIM

//------------  [B] end Loaded From ppty file ------------ 

	//------------  [C] Loaded From DB ------------ 
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_PUBHOL;  //key=date(dd/mm), obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_EVEPUBHOL;  //key=date(dd/mm), obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_IRTYPE;  //key=ID, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_IRLOCTYPECODE;  //key=LocType|Code, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_IRVISIBILITY;  //key=ID, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_IRDIR;  //key=EwayName|DirID, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_EWAYCONFIG;  //key=EwayCode, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_EWAYENTEXT;  //key=Eway|Dir|Code, obj=desc
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_KPECODEMAPSTA; //key=eqttype|Att ID, obj=att desc for status
	static CMap<CString, LPCSTR, CString, LPCSTR> MAP_KPECODEMAPDIS; //key=eqttype|Att ID, obj=att desc for display

	//------------  end [C] Loaded From DB ------------ 

	

	//REMOVE later
	static const int TIMERID;  //Unique ID for Timer
	static const float CRITT_40;
	static const float CRITT_120;
	static const float CRITT_INFINITE;

	static void setComboBoxContent(CString dbTableName, CComboBox* pComboBox,bool isUseKey);
	static void setComboBoxContentWithCondition(CString dbTableName, CComboBox* pComboBox,bool isUseKey,CString matchString);
	static CString getKeyFromBuffer(CString dbTableName, CString searchValue);
	static CString getValueFromBuffer(CString dbTableName, CString searchKey);
	static CString getKeyFromBufferWithCondition(CString dbTableName, CString searchValue, CString keyCondition);

	static void setIsCollectSPData(bool isCollectSPData);
	static void setIsGenerateSPFile(bool isGenSPFile);
	static bool getIsCollectSPData();
	static bool getIsGenerateSPFile();
	static CTimeSpan getSPDataDuration();


private:
	static CMap< CString, LPCSTR, CString, CString > map_FilePty;
	static void assignValueToVariable();
	static void loadFromPtyFile();
	static void loadFromPwdFile();
	static void loadFromDatabase();

	static void setIRTypeIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setPubHolidayIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setIRLocTypeCodeIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setIRVisibilityIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setIRDirIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setEwayConfigIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setEwayEntExtIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setKPECodeMapStaIntoBuffer(_RecordsetPtr m_pRecordset);
	static void setKPECodeMapDisIntoBuffer(_RecordsetPtr m_pRecordset);
	static CString copyTableFromBuffer(CString dbTableName,CMap<CString, LPCSTR, CString, LPCSTR> *tmpMap);


	//Global variables shared by everybody
	static int SIM_ENV;
	static int STARTING_PORT;  //This combined with SIM_ENV will tell us the machine type
	static int CUR_PORT;  //this changes at PSS depending on whether the job is sent to PSS or SSS
	static int PREV_PORT;
	static bool isCollectSPData_;
	static bool isGenerateSPFile_;
	static CTime ctime_StartSPData;
protected:

};

#endif // !defined(AFX_SIMPTY_H__3C48802A_9F34_4B9F_8E39_5FE142855D83__INCLUDED_)
