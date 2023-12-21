// SimPty.cpp: implementation of the CSimPty class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "simulation.h"
#include "SimPty.h"
#include "afxtempl.h"
#include "DBConnect.h"
#include <afxcoll.h>
#include "Crypto.h"
#include "DayCatParam.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

#define PPTY_FILENAME ".\\startup\\sim.properties"
#define PWD_FILENAME ".\\startup\\password.properties"

//////////////////////////////////////////////////////////////////////
// File Scope declaration for static variables
//////////////////////////////////////////////////////////////////////
CMap< CString, LPCSTR, CString, CString > CSimPty::map_FilePty;
//#################### [A] Constant Values ####################
const int CSimPty::ENV_DEV=0;  //For Launching SimDevEngine, assessing DEV DB, Offline functions
const int CSimPty::ENV_OPE=1;  //For Launching SimOpeEngine & assessing OPE DB
const int CSimPty::ENV_OFFLINE=2;  //For offline functions e.g. calibration, do not require to interface to IFM
const CString CSimPty::REQ_AEI="AEI"; //Req Type: Assess Event Impact
const CString CSimPty::REQ_SIP="SIP"; //Req Type: Simulate Inference Plan
const CString CSimPty::REQ_PDT="PDT"; //Req Type: Predict Traffic
const CString CSimPty::REQ_CAL="CAL"; //Req Type: Calibration
const int CSimPty::RELOAD_NS=1;  //reload due to ns down 
const int CSimPty::RELOAD_PTY=2;  //reload due to pty file change, also used for total reload of buffer
const int CSimPty::RELOAD_PWD=3; //reload due to pwd change
const int CSimPty::RELOAD_FTP=4; //reload due to FTP (download of newest network)
const int CSimPty::RELOAD_DAILY=5; //reload due to daily
const int CSimPty::TERM_EXIT=5; //terminate due to exiting app
const int CSimPty::TERM_ENV=6; //terminate due to env change
//---------- Sockets, Syn with DLL, Python
const CString CSimPty::HDR_NUMMSG="SOCKNUM"; //header for Num of sock msg coming in
const CString CSimPty::HDR_REQUEST="REQ"; //header for Sim request param
const CString CSimPty::HDR_ERP="ERP"; //header for ERP costs
const CString CSimPty::HDR_IP="IP"; //header for IP actions
const CString CSimPty::HDR_IR="IR"; //header for IR
const CString CSimPty::HDR_SITE="SITE"; //header for Signal Timing
const CString CSimPty::HDR_EXPTID="EXPTID"; //header for Experiment ID
const CString CSimPty::HDR_OD="ZONE_OD"; //header for Traffic Demand Name
const CString CSimPty::HDR_STATINT="STATINT"; //header for Statistics Interval in sec
const CString CSimPty::HDR_DETINT="DETINT"; //header for Detection Interval in sec
const CString CSimPty::HDR_NETWORKNAME="NETWORKNAME";
const CString CSimPty::HDR_NEWNETWORKNAME="NEWNETWORKNAME";
const CString CSimPty::HDR_DB_HOSTNAME="DB_HOSTNAME";
const CString CSimPty::HDR_DSN_LIVE="DSN_LIVE";
const CString CSimPty::HDR_DB_LIVEUSR="DB_LIVEUSR";
const CString CSimPty::HDR_DB_LIVEPWD="DB_LIVEPWD";
const CString CSimPty::HDR_ZONE_SCENARIO="ZONE_SCENARIO";
const CString CSimPty::HDR_ZONE_PROBNET="ZONE_PROBNET";
const CString CSimPty::HDR_DUMMY_DEMAND="DUMMY_DEMAND";
const CString CSimPty::HDR_DUMMY_OD="DUMMY_OD";
const CString CSimPty::HDR_DUMMY_CP="DUMMY_CP";
const CString CSimPty::HDR_LISTZONEATT="LISTZONEATT";
const CString CSimPty::HDR_DUMMY_MCP="DUMMY_MCP";
const CString CSimPty::HDR_IS_SAVENETWORK="IS_SAVENETWORK";
const CString CSimPty::HDR_LOG_LEVEL="LOG_LEVEL";
const CString CSimPty::HDR_FD_LOGFILE="FD_LOGFILE";
const CString CSimPty::HDR_CUR_PORT="CUR_PORT";
const CString CSimPty::HDR_SOCK_ADD="SOCK_ADD";
const CString CSimPty::HDR_SOCK_PRIPORT="SOCK_PRIPORT";
const CString CSimPty::HDR_SOCK_SECPORT="SOCK_SECPORT";
const CString CSimPty::HDR_FN_DEV_CMD="FN_DEV_CMD";
const CString CSimPty::HDR_FN_OPEPRI_CMD="FN_OPEPRI_CMD";
const CString CSimPty::HDR_FN_OPESEC_CMD="FN_OPESEC_CMD";
const CString CSimPty::HDR_FN_SITEID="FN_SITEID"; //header for Statistics Interval in sec
const CString CSimPty::HDR_RELOAD_DAILY="RELOAD_DAILY"; //header for Statistics Interval in sec

//---------- IR, Syn with IFM, DEM, DB
const CString CSimPty::HDR_IRTYPE="IRTYPE"; //header for incidents
const CString CSimPty::HDR_IRVIS="IRVIS"; //header for visibility associated actions
const char CSimPty::IR_LANE_NORMAL='1';
const char CSimPty::IR_LANE_EVENT = '2';
const char CSimPty::IR_LANE_CLOSED_LTA='3';
const char CSimPty::IR_LANE_CLOSED_EVENT= '4';
const char CSimPty::IR_LANE_UNUSED = '9';
const int CSimPty::IR_LOCCODE_MAIN=0;
const int CSimPty::IR_LOCCODE_EXI=1;
const int CSimPty::IR_LOCCODE_ENT=2;

// YL - add for EA
const int CSimPty::IR_LOCCODE_JUNC=3;
const int CSimPty::IR_LOCCODE_ENT_TO_EAC=4;
const int CSimPty::IR_LOCCODE_EXI_FROM_EAC=5;
const int CSimPty::IR_LOCCODE_FLYOVER=6;
const int CSimPty::IR_LOCCODE_UNDERPASS=7;


const int CSimPty::IR_LOCTYPE_EWAY=0;
const int CSimPty::IR_LOCTYPE_TUN=1;
const int CSimPty::IR_LOCTYPE_ART=2;
const int CSimPty::IR_LOCTYPE_EA=3;


const int CSimPty::IR_VERI_NOTIFY=0; //Verification state
const int CSimPty::IR_VERI_CONFIRM=1; //Verification state
const int CSimPty::IR_VERI_ANTICIPATE=2; //Verification state
const int CSimPty::IR_VERI_PROGRESS=3;  //Verification state
const int CSimPty::IR_VERI_OVER=4;  //Verification state
const int CSimPty::IR_CONGT_YES=1; //For IR, got congt, syn with DEM
const int CSimPty::IR_CONGT_NO=0; //For IR, no congt, syn with DEM
const int CSimPty::IR_VISI_NORM=0;
const int CSimPty::IR_VISI_REDUCE=1;
const int CSimPty::IR_VISI_GREATREDUCE=2;
const int CSimPty::IR_VISI_UNKNOWN=3; 
const int CSimPty::IR_DIR_FT=1; //From Node ->To node dir
const int CSimPty::IR_DIR_TF=2; //To Node ->From node dir
const int CSimPty::NA_IRID=-1;
const int CSimPty::MAX_IRID=999999999;
const int CSimPty::NA_IR_LANEID=-1;
const int CSimPty::MAX_IR_LANEID=11;
const int CSimPty::MAX_IR_RDNAME=50;
const int CSimPty::NA_IR_DIR=-1;
const int CSimPty::NA_IR_LOCTYPE=-1;
const int CSimPty::NA_IR_LOCCODE=-1;
const int CSimPty::NA_IR_VISI=-1;
const float CSimPty::NA_IR_KM=-99.0;
const float CSimPty::NA_IR_LENGTH=-1.0;
const float CSimPty::NA_IR_DISTTOUPNODE=-1.0;
const float CSimPty::MAX_IR_KM=99.0;
const float CSimPty::DEF_IR_LENGTH=5.0; //IMPORTANT - must have at least this length, else AIMSUN API error
const float CSimPty::DEF_IR_DISTTOUPNODE=1.0;  //IMPORTANT - must have at least this dist, else AIMSUN API error
const int CSimPty::DEF_IR_DUR=0;  //IMPORTANT - must have at least this dist, else AIMSUN API error
const int CSimPty::DEF_IR_LANEID=1;  //IMPORTANT - must have at least this dist, else AIMSUN API error
const int CSimPty::NA_IR_TYPEDET=-1;
const int CSimPty::NA_IR_TYPE=-1;
const CTime CSimPty::NA_IR_CTIME(1970,1,1,8,0,0);  //IMPORTANT - must be after 8am

//---------- IP, Syn with IFM, DEM, DB
const CString CSimPty::IP_SYS_EM="EM";  //EMAS
const CString CSimPty::IP_SYS_GL="GL";  //GLIDE
const CString CSimPty::IP_SYS_DL="DL"; //DELAY
const CString CSimPty::IP_SYS_IT="IT"; //Inform Third Party
const CString CSimPty::IP_SYS_ST="ST"; //ShortTunnel JingJing
const CString CSimPty::IP_SYS_KPE="KPE";  //KPE ITMS
const CString CSimPty::IP_SYS_EA="EA";  //EA - BY YL

const CString CSimPty::IP_CTR_TID="TID"; //IP CtrlType: Travel Info Display, Syn with IFM
const CString CSimPty::IP_CTR_TTD="TTD"; //IP CtrlType: Travel Time Display, Syn with IFM
const CString CSimPty::IP_CTR_TED="TED"; //IP CtrlType: Tunnel Ent Display, Syn with IFM
const CString CSimPty::IP_CTR_TSD="TSD";//IP CtrlType: Travel Sign Display, Syn with IFM
const CString CSimPty::IP_CTR_TMD="TMD";//IP CtrlType: Tunnel Main Display, Syn with IFM
const CString CSimPty::IP_CTR_LUS="LUS"; //IP CtrlType: Lane Utilizatn Sign, Syn with IFM
const CString CSimPty::IP_CTR_OP="OP"; //IP CtrlType: Offset Plan Lock, Syn with IFM
const CString CSimPty::IP_CTR_SP="SP"; //IP CtrlType: Split Plan Lock, Syn with IFM
const CString CSimPty::IP_CTR_LP="LP"; //IP CtrlType: Link Plan Lock, Syn with IFM
const CString CSimPty::IP_CTR_CL="CL"; //IP CtrlType: Cycle Plan Lock, Syn with IFM
const CString CSimPty::IP_CTR_APS="APS"; //IP CtrlType: Glide Active Phase Split, Syn with IFM
const CString CSimPty::IP_CTR_AL="AL";  //IP CtrlType: Glide Action List, Syn with IFM
const CString CSimPty::IP_CTR_GWR="GWR"; //IP CtrlType: Green window request, Syn with IFM
const CString CSimPty::IP_CTR_DP="DIVERSIONPLAN"; //IP CtrlType: Diversion Plan, Syn with IFM
const CString CSimPty::IP_CTR_FAX="FAX"; //IP CtrlType: Fax to 3rd party, Syn with IFM
const CString CSimPty::IP_CTR_PAGE="PAGE"; //IP CtrlType: Page to 3rd party, Syn with IFM
const CString CSimPty::IP_CTR_PHONE="PHONE"; //IP CtrlType: Phone to 3rd party, Syn with IFM
const CString CSimPty::IP_CTR_KPELUS="KPELUS";  //Syn with KPE team. IMPORTANT - need to differentiate btw KPE & i-tpt TID for clarity
const CString CSimPty::IP_CTR_KPETID="KPETID";  //Syn with KPE team.  IMPORTANT - need to differentiate btw KPE & i-tpt TID bcos of diff msg structure
const CString CSimPty::IP_CTR_KPEAVMS="AVMS";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPEEVMS="EVMS";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPETVMS="VMS";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPETLED="TLED";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPETFS="TFS";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPEVSL="VSL";  //Syn with KPE team
const CString CSimPty::IP_CTR_KPEBARRIER="Barrier";  //Syn with KPE team


const CString CSimPty::IP_CTR_EARVMS="RVMS";  // EA - YL
const CString CSimPty::IP_CTR_EACVMS="CVMS";  // EA - YL


const CString CSimPty::EQTSUFFIX_TID="amvms_";  
const CString CSimPty::EQTSUFFIX_LUS="allus_";  
const CString CSimPty::EQTSUFFIX_TMD="antmd_";  
const CString CSimPty::EQTSUFFIX_TTD="aattd_";  
const CString CSimPty::EQTSUFFIX_TED="abted_";  
const CString CSimPty::EQTSUFFIX_KPELUS="LUS_";  
const CString CSimPty::EQTSUFFIX_KPETID="TID_";  
const CString CSimPty::EQTSUFFIX_KPEAVMS="AVMS_";  
const CString CSimPty::EQTSUFFIX_KPEEVMS="EVMS_";  
const CString CSimPty::EQTSUFFIX_KPETVMS="VMS_";  
const CString CSimPty::EQTSUFFIX_KPETLED="TLED_";  
const CString CSimPty::EQTSUFFIX_KPETFS="TFS_";  
const CString CSimPty::EQTSUFFIX_KPEVSL="VSL_";  
const CString CSimPty::EQTSUFFIX_KPEBARRIER="BAR_";  


const CString CSimPty::EQTSUFFIX_EARVMS="RVMS_";   // EA - YL
const CString CSimPty::EQTSUFFIX_EACVMS="CVMS_";   // EA - YL

const CString CSimPty::IP_CMD_ACCEPT="A"; //IP Cmd Status:2nd Char,Accepted
const CString CSimPty::IP_CMD_DUPLICATE="D"; //IP CmdStatus:2nd Char,Duplicate 
const int CSimPty::IP_STATUS_INPROG=1;
const int CSimPty::IP_STATUS_READY=2; 
const int CSimPty::IP_STATUS_EXECUTED=3; 
const int CSimPty::IP_STATUS_NOUPDATE=-4; 
const int CSimPty::NA_IPID=-99;
const int CSimPty::MAX_IPID=99;
const int CSimPty::NA_IP_CMDID=-1;
const int CSimPty::MAX_IP_CMDID=999;
const int CSimPty::NA_IP_ACK=-1;
const CString CSimPty::NA_IP_OPESTATUS="1";
const CString CSimPty::NA_IP_TAGSTATUS="2";
const float CSimPty::NA_ACT_COMPLEVEL=-1.0;
const CString CSimPty::IP_ACT_CHGSPD="CHGSPD"; //Action type, syn with DLL & DB
const CString CSimPty::IP_ACT_LANECLOSE="LANECLOSE"; //Action type, syn with DLL & DB
const CString CSimPty::IP_ACT_FORCETURN="FORCETURN"; //Action type, syn with DLL & DB
const CString CSimPty::IP_ACT_GREENRAMP="GREENRAMP"; //Action type, syn with DLL & DB
const CString CSimPty::IP_ACT_FLOWRAMP="FLOWRAMP"; //Action type, syn with DLL & DB
const float CSimPty::DEF_ACT_COMPLEVEL=100.0;
const float CSimPty::DEF_ACT_SPDLIMRED=20.0;
const int CSimPty::DEF_ACT_CENTROID=0; //Int to represent from all origins and destn, Syn with DLL
const CString CSimPty::NA_IP_EQTID="-1";

//----------Sim Request Param, syn with DLL
const int CSimPty::NA_REQID=0;
const int CSimPty::MAX_REQID=9999999999; //To cater for islandwide Experiment ID
const int CSimPty::NA_REQ_DUR=0;
const int CSimPty::MAX_REQ_DUR=86400;
const int CSimPty::NA_REQ_RANGE=0;
const int CSimPty::MAX_REQ_RANGE=10000;
const int CSimPty::NA_ZONEID=-1; //Not applicable Zone ID.  Note that 0 represents Island
const int CSimPty::MAX_ZONEID=6; //5 zones + Island
const int CSimPty::NA_ODID=-1; 
const int CSimPty::MAX_ODID=9999999999;
const int CSimPty::NA_EXPID=-1;
const int CSimPty::MAX_EXPID=9999999999; 
const int CSimPty::NA_SOCKPORT=0;  //to denote Paused or stopped engine, or 1st time init
const int CSimPty::NA_SIMENV=-1;  //to denote Paused or stopped engine, or 1st time init

//---------- Signal Data, Syn with DB
const int CSimPty::SITE_SIMULATED=1;  //Syn with Yaoli's file
const int CSimPty::NA_SITEID=0;
const int CSimPty::NA_SSNO=-1;
const int CSimPty::NA_OFFSET=-999;
const int CSimPty::NA_PHASETIME=-1;
const int CSimPty::MIN_PHASETIME=-65538;
const int CSimPty::MAX_PHASETIME=999;
const int CSimPty::NA_SPNO=0;
//---------- AIMSUN Table Values, Syn with AIMSUN
const int CSimPty::VEH_ALL=0;  //Constant in AIMSUN
const int CSimPty::VEH_CARTAXI=1; //Must Syn with order in which veh type is added in Demand
const int CSimPty::VEH_LGV=2; //Must Syn with order in which veh type is added in Demand
const int CSimPty::VEH_HGVBUS=3; //Must Syn with order in which veh type is added in Demand
//---------- Link and Detector Data, Syn with DB and AIMSUN tables
const int CSimPty::NA_LINKID=0;
const int CSimPty::MAX_LINKID=999999999;
const int CSimPty::NA_TIME=0;
const float CSimPty::NA_LK_LENGTH=-1.0;
const float CSimPty::MAX_LK_LENGTH=9999.0;
const float CSimPty::NA_LK_UDC=0.0;  //User Defined Cost
const float CSimPty::NA_LK_SPD=-1.0;
const float CSimPty::MIN_LK_SPD=0.0; //Min value from DB we accept as correct data. Value below considered faulty eqpt
const float CSimPty::MAX_LK_SPD=150.0;
const int CSimPty::NA_LK_VOL=-1;
const int CSimPty::MIN_LK_VOL=0; //Min value from DB we accept as correct data. Value below considered faulty eqpt
const int CSimPty::MAX_LK_VOL=9999;
const float CSimPty::NA_LK_OCC=-1.0;
const float CSimPty::MIN_LK_OCC=1.0; //Min value from DB we accept as correct data. Value below considered faulty eqpt
const float CSimPty::MAX_LK_OCC=100.0;
const float CSimPty::NA_LK_DENSITY=-1.0;
const float CSimPty::MIN_LK_DENSITY=0.0; //Min value from DB we accept as correct data. Value below considered faulty eqpt
const float CSimPty::MAX_LK_DENSITY=9000.0;
const float CSimPty::NA_LK_HEADWAY=-1.0;
const float CSimPty::MIN_LK_HEADWAY=0.0;
const float CSimPty::MAX_LK_HEADWAY=3600.0;
const int CSimPty::NA_LK_TTIME=-1; //travelTime in sec
const int CSimPty::MAX_LK_TTIME=86400;  //traveltime in sec
const int CSimPty::NA_RID=0; //replication ID

//---------- ERP
const int CSimPty::ERPDAY_SUN=3; //Erp day type id, sync with ERP_RATE
const int CSimPty::ERPDAY_SAT=2;//Erp day type id, sync with ERP_RATE
const int CSimPty::ERPDAY_WKDAY=1;//Erp day type id, sync with ERP_RATE
const int CSimPty::ERPDAY_PUBHOL=4;//Erp day type id, sync with ERP_RATE
const int CSimPty::ERPDAY_EVEPUBHOL=5;//Erp day type id, sync with ERP_RATE
const int CSimPty::ERPVEH_CAR=102;//Erp veh class, sync with ERP_RATE
const int CSimPty::ERPVEH_LGV=104;//Erp veh class, sync with ERP_RATE
const int CSimPty::ERPVEH_HGV=151;//Erp veh class, sync with ERP_RATE
//---------- General, syn with AIMSUN, DLL
const int CSimPty::NA_DETID=0;
const int CSimPty::NA_NODEID=0;
const int CSimPty::NA_CAT_DAYTIME=0;
const int CSimPty::CAT_SUN_AM=71;  //also includes public holiday
const int CSimPty::CAT_SUN_INTER=72;
const int CSimPty::CAT_SUN_PM=73;
const int CSimPty::CAT_SUN_NIGHT=74;
const int CSimPty::CAT_SAT_AM=61;
const int CSimPty::CAT_SAT_INTER=62;
const int CSimPty::CAT_SAT_PM=63;
const int CSimPty::CAT_SAT_NIGHT=64;
const int CSimPty::CAT_WKDAY_AM=11;
const int CSimPty::CAT_WKDAY_INTER=12;
const int CSimPty::CAT_WKDAY_PM=13;
const int CSimPty::CAT_WKDAY_NIGHT=14;
const int CSimPty::MAX_LICENSES=1;
const int CSimPty::NA_LOGLEVEL=-1;
const CString CSimPty::OD_WKDAY_MON="1"; //"Mon"; follow definition in DB
const CString CSimPty::OD_WKDAY_TUE="2"; //"Tue";
const CString CSimPty::OD_WKDAY_WED="3"; //"Wed";
const CString CSimPty::OD_WKDAY_THU="4"; //"Thu";
const CString CSimPty::OD_WKDAY_FRI="5"; //"Fri";
const CString CSimPty::OD_WKDAY_SAT="6"; //"Sat";
const CString CSimPty::OD_WKDAY_SUN="7"; //"Sun";
const CString CSimPty::OD_WEATHER_SUNNY="Sun";
const CString CSimPty::OD_WEATHER_DRY="Dry";
const CString CSimPty::OD_WEATHER_WET="Wet";
const CString CSimPty::OD_WEATHER_RAIN="Rain";
const CString CSimPty::OD_WEATHER_SNOW="Snow";
const CString CSimPty::OD_WEATHER_FOG="Fog";
const CString CSimPty::OD_EVENT_NOEVENT="No event";  //Caps and spelling is important
const CString CSimPty::OD_SEASON_SUMMER="2";  //"Summer";
const CString CSimPty::OD_SEASON_AUTUMN="3"; //"Autumn";
const CString CSimPty::OD_SEASON_SPRING="1"; //"Spring";
const CString CSimPty::OD_SEASON_WINTER="4";  //"Winter";
const CString CSimPty::OD_PARAM_STRNOTSET="Not set";
const CString CSimPty::OD_PARAM_INTNOTSET="0"; //integer value to represent "Not set"
const CString CSimPty::IP_CMD_LINEDELIM=",";   //Line delimiter in command list
const CString CSimPty::IP_CMD_TOGGLEDELIM="/"; //Page delimiter in command list
const CString CSimPty::IP_CMD_WILDCARD="%"; //Character to represent anything in command list

//IMPORTANT - KPE has different definition from itpt Eqt
const int CSimPty::KPE_EQT_STATUS_ON=1; 
const int CSimPty::KPE_EQT_STATUS_OFF=0;
const int CSimPty::KPE_BARRIER_OPEN=0; 
const int CSimPty::KPE_BARRIER_CLOSE=1; 
const int CSimPty::KPE_BARRIER_FAILURE=2; 
const int CSimPty::KPE_RAMP_OPEN=0; 
const int CSimPty::KPE_RAMP_CLOSE=1; 
const CString CSimPty::KPE_CODEMAP_STA="sta"; 
const CString CSimPty::KPE_CODEMAP_DIS="dis"; 

//#################### end [A] Constant Values ####################

//#################### [B] From Properties File ####################
//---------- Corba
CString CSimPty::NAMESERVICE="";
CString CSimPty::NS_ADD="";
CString CSimPty::NS_PORT="";
int CSimPty::NUM_CORBA_RETRY=0;  //When corba fails, num of retries 
int CSimPty::CORBA_RETRY_CYCLE=0; // When NS down, interval between retries
//----------- DB
CString CSimPty::DSN_LIVE="";  //Assess Ope DB, Must set in ODBC Data Src, Syn with other SIM Servers
CString CSimPty::DSN_HIST=""; //Assess Hist DB, Must set in ODBC Data Src, Syn with other SIM Servers
CString CSimPty::DB_HOSTNAME=""; //Assess Hist DB
CString CSimPty::DB_LIVEUSR=""; //Assess Ope DB
CString CSimPty::DB_LIVEPWD=""; //Assess Ope DB
CString CSimPty::DB_HISTUSR=""; //Assess Hist DB
CString CSimPty::DB_HISTPWD="";  //Assess Hist DB
//----------- Logging
int CSimPty::LOG_LEVEL=0;  //Log Level
int CSimPty::MAX_LOGLINES=0;  //Maximum num of lines to log on screen
CString CSimPty::FD_LOGFILE="";  //Log file location
CString CSimPty::FD_PRI_NETWKDIR="";  //location of network in PSS
CString CSimPty::FD_SEC_NETWKDIR="";  //location of network in SSS
CString CSimPty::FD_DEV_NETWKDIR=""; //location of network in AWS
//----------- Sockets
CString CSimPty::SOCK_ADD=""; //Socket Address of current PC
CString CSimPty::SSS_ADD="";  //IP Address of SSS
int CSimPty::SOCK_PRIPORT=0;  //Unique ID for PSS Port
int CSimPty::SOCK_SECPORT=0;  //Unique ID for SSS Port
int CSimPty::SOCK_ODPORT=0;  //Unique ID for SSS Port
int CSimPty::SOCK_ANGSERVERPORT=0;  //Unique ID for SSS Port
//----------- Filepaths
CString CSimPty::FN_AIMSUN="";  //Home Dir of AIMSUN
CString CSimPty::FN_DEV_CMD="";   //Launch cmd for SIMDevEngine
CString CSimPty::FN_CALIB_CMD="";   //Launch cmd for SIMDevEngine
CString CSimPty::FN_OPEPRI_CMD="";   //Launch cmd for SIMDevEngine (PSS)
CString CSimPty::FN_OPESEC_CMD="";   //Launch cmd for SIMDevEngine (SSS)
CString CSimPty::FN_DEV_PY="";  //Loc of AWS python script
CString CSimPty::FN_CALIB_PY="";  //Loc of AWS python script
CString CSimPty::FN_OPEPRI_PY=""; //loc of PSS python script
CString CSimPty::FN_OPESEC_PY=""; //loc of SSS python script.  IMPORTANT - not loc of network but script
//----------- Signals
CString CSimPty::FN_SITEID="";  //File containing all simulated GLIDE sites, will be the list we use to retrieve signal timing
CString CSimPty::FN_OFFSET="";  //File containing all offset values
//----------- Calibration
CString CSimPty::FN_DETLINKMAP="";  //File containing mapping between det and link used for calibration, od matching
float CSimPty::CAL_MAXERR=0.0;
int CSimPty::CAL_MINSIZE=0;
//----------- PDT
int CSimPty::SIM_FREQMIN=0;  //Time between sending jobs to PSS and SSS
int CSimPty::SIM_DURSEC=0;  //Duration of each job
int CSimPty::OFFSET_JOBTIME=0;  //Offset time before each job from current time
int CSimPty::OFFSET_LINKDB=0;  //Offset time before each job from current time
int CSimPty::DATAUPDATE_FREQMIN=0;  //freq of updating data such as ERP rates, signal timing
int CSimPty::LINKUPDATE_FREQMIN=0;  //freq of updating link data for OD Matching
int CSimPty::MAX_RUNPSS=0;  //Maximum num of jobs to PSS
int CSimPty::MAX_RUNSSS=0;  //Maximum num of jobs to SSS
//----------- ERP
float CSimPty::VOT_CAR=0.0; //For UDC computatn, value from Planning
float CSimPty::VOT_LGV=0.0; //For UDC computatn, value from Planning
float CSimPty::VOT_HGV=0.0; //For UDC computatn, value from Planning
//----------- General
float CSimPty::RATIO_CARTAXI=0.0; //Estimate of veh pop by type
float CSimPty::RATIO_LGV=0.0; //Estimate of veh pop by type
float CSimPty::RATIO_HGVBUS=0.0; //Estimate of veh pop by type
CList <CString, LPCSTR>CSimPty::VTR_TIMEPERIOD(1);  //Time Periods.  Separated by Hours

CString CSimPty::NETWORKNAME;
CString CSimPty::DUMMY_DEMAND;
CString CSimPty::DUMMY_OD;
CString CSimPty::DUMMY_CP;
CString CSimPty::DUMMY_MCP;
CString CSimPty::IS_SAVENETWORK;

CMap< int, int, CDayCatParam, CDayCatParam& > CSimPty::MAP_SIMREQCONFIG;  //Default Expt ID, OD ID etc
int CSimPty::OD_RID_CAR; //For OD matching
int CSimPty::OD_RID_LGV;
int CSimPty::OD_RID_HGV;
float CSimPty::OD_MIN_SI; //Minimum stat index for accepting Matched OD

//----------- FTP
CString CSimPty::FN_FTP_PSS="";
CString CSimPty::FN_FTP_SSS="";
int CSimPty::FTPTIMEOUT=0; 
//----------- IR & IP
CList<int, int> CSimPty::VTR_SIM_IRTYPE;  //List of IR types that are simulated by SIM

//----------- Get Vms Assoc Links
CString CSimPty::FN_GETVMSASSOCLINKS="";

//-----------Generate LP Files
CString CSimPty::FN_GLIDESMDATAGEN="";
CString CSimPty::FN_SETSIGNALCP_PY="";
int CSimPty::MAX_SPDATADUR=0;

//----------- Update network
CString CSimPty::FN_GETSITEID_PY="";  //Python script to get site id of simulated sites into a file
CString CSimPty::FN_GETSECTID_PY=""; //Python script to get section ID to file
CString CSimPty::FN_SAVENETWORK_PY="";

//----------- Filter centroids
float CSimPty::PCUFACTOR_CAR=0.0;
float CSimPty::PCUFACTOR_LGV=0.0;
float CSimPty::PCUFACTOR_HGV=0.0;

//#################### end [B] From Properties File ####################

//#################### [C] From DB ####################
//----------- ERP
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_PUBHOL;  //key=dd/mm/yy, obj=name of holiday
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_EVEPUBHOL;  //key=dd/mm/yy, obj=name of holiday
//----------- IR Parameters
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_IRTYPE;  //key=type ID, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_IRLOCTYPECODE;  //key=type|code, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_IRVISIBILITY; //key=type ID, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_IRDIR; //key=Eway|DirID, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_EWAYCONFIG; //key=Eway|DirID, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_EWAYENTEXT; //key=Eway|DirID|objID, obj=desc
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_KPECODEMAPSTA; //key=eqttype|Att ID, obj=att desc for status
CMap<CString, LPCSTR, CString, LPCSTR> CSimPty::MAP_KPECODEMAPDIS; //key=eqttype|Att ID, obj=att desc for display

//#################### end [C] From DB ####################


//#################### [D] Commonly shared values ####################
int CSimPty::SIM_ENV=0;  //Set depending on function chosen in GUI, not a const
int CSimPty::CUR_PORT=0;  //Set depending on function chosen in GUI, not a const
int CSimPty::PREV_PORT=0;  //Set depending on function chosen in GUI, not a const
int CSimPty::STARTING_PORT=0;  //Set depending on function chosen in GUI, not a const
bool CSimPty::isGenerateSPFile_=false;
bool CSimPty::isCollectSPData_=false;
CTime CSimPty::ctime_StartSPData;
//#################### end [D] Commonly shared values ####################


//REMOVE Later.  No Longer Used
const float CSimPty::CRITT_40=2.021;
const float CSimPty::CRITT_120=1.98;
const float CSimPty::CRITT_INFINITE=1.96;
const int CSimPty::TIMERID=1;  //Unique ID for Timer


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CSimPty::CSimPty()
{
	try{
		loadFromPtyFile();
		loadFromDatabase(); //This will load static param from DB
		isCollectSPData_=false;
		isGenerateSPFile_=false;
	}
	catch(...){
//		throw;
	}
}

CSimPty::~CSimPty()
{
}

void CSimPty::reloadPty()
{
	try{
		loadFromPtyFile();
		loadFromDatabase(); //This will load static param from DB
	}
	catch(...){
//		throw;
	}
}

void CSimPty::loadFromPtyFile()
{
	FILE *configFile;	
	_TCHAR *chrEqual= _T("=");
	_TCHAR *chrComment= _T("#");
	int n1,n2;
	CString s1,s2;
	CString variable,value;
	CString msg;

	//1 Open File
	if ((configFile = fopen(PPTY_FILENAME, "r")) == NULL)
	{
		msg.Format("PtyFile=%s not found",PPTY_FILENAME);
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromPtyFile",msg);
		throw exception(msg);
	}
	//Before loading, clear hashtable first
	map_FilePty.RemoveAll();

	//2 Check for equal sign
	while (!feof(configFile)) //Not end of file yet
	{
		fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
		
		s2=""+s1; //Must make a copy cos Find clears the contents
		n1=s1.Find(chrEqual);
		n2=s1.Find(chrComment);
//		TRACE("\nIndex of Equal & Comment for [%s] at %d , %d\n",s1,n1,n2);

		if(n1>=0 && n2<0) //Got Equal, Not Comment
		{
			variable=s2.Left(n1);
			value=s2.Right(s2.GetLength()-n1-1);
//			TRACE("%s|%s\n",variable,value);
			map_FilePty[(LPCSTR)variable]=value;
		}
	}

	//4 Close File
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromPtyFile","Cannot close File");
	}

	//Yongwei 10062005 - To enable after pwd file is ready
	loadFromPwdFile();

	//5 Assign value to Pty (except passwords)
//	TRACE(" Size of map=%d\n",map_FilePty.GetCount());
	assignValueToVariable();

	msg.Format("\n");
	CLogger::writeLog(CLogger::DBG,"SimPty","loadFromPtyFile",msg);

	msg.Format("Num of Pty From File=%d",map_FilePty.GetCount());
	CLogger::writeLog(CLogger::DBG,"SimPty","loadFromPtyFile",msg);

	//IMPORTANT - Do not empty bcos got temp pty
//	map_FilePty.RemoveAll();
}//end loadFromPtyFile

void CSimPty::clearBuffer()
{
	CString key;
	CString obj;
	TRACE("[DBG][CSimPty][clearBuffer] Called\n");

	LOG_LEVEL=NA_LOGLEVEL; //so that no more log is possible

	//Must first delete the object inside.  Then delete the reference to the object
	POSITION pos = VTR_TIMEPERIOD.GetHeadPosition();
	while( pos != NULL ){
		CString str=VTR_TIMEPERIOD.GetNext( pos);
		str.Empty();
	}
	VTR_TIMEPERIOD.RemoveAll();
	
	pos = MAP_PUBHOL.GetStartPosition();
	while( pos != NULL ){
		MAP_PUBHOL.GetNextAssoc( pos,key,obj );
		key.Empty();
		obj.Empty();
	}
	MAP_PUBHOL.RemoveAll();

	pos = MAP_EVEPUBHOL.GetStartPosition();
	while( pos != NULL ){
		MAP_EVEPUBHOL.GetNextAssoc( pos,key,obj );
		key.Empty();
		obj.Empty();
	}
	MAP_EVEPUBHOL.RemoveAll();

/*	pos = MAP_SIMREQCONFIG.GetStartPosition();
	while( pos != NULL ){
		CDayCatParam tmpobj;
		int tmpkey;
		MAP_SIMREQCONFIG.GetNextAssoc( pos,tmpkey,tmpobj);
		tmpobj=NULL;
	}*/
	MAP_SIMREQCONFIG.RemoveAll();


	pos = map_FilePty.GetStartPosition();
	while( pos != NULL ){
		map_FilePty.GetNextAssoc( pos,key,obj );
		key.Empty();
		obj.Empty();
	}
	map_FilePty.RemoveAll();

	//Empty CStrings
	DB_HISTPWD.Empty();

	TRACE("[DBG][CSimPty][clearBuffer] Ok\n");
}//end clearBuffer

void CSimPty::setCurrentSimEnv(int env)
{
	CString msg;
	if(env!=ENV_OPE && env!=ENV_DEV && env!=ENV_OFFLINE && env!=NA_SIMENV){
		msg.Format("Unknown env=%d",env);
		throw new exception(msg);
	}
	else{
		SIM_ENV=env;
		msg.Format("SIM_ENV=%d",SIM_ENV);
		CLogger::writeLog(CLogger::DBG,"CSimPty","setCurrentSimEnv",msg);
	}
}//end setCurrentSimEnv


int CSimPty::getCurrentSimEnv()
{
	return SIM_ENV;
}

void CSimPty::setCurrentPort(int newID)
{
	CString msg;
	if(newID!=SOCK_PRIPORT && newID!=SOCK_SECPORT && newID!=NA_SOCKPORT)
	{
		msg.Format("CUR_PORT=%d unknown",newID);
		throw exception(msg);
	}
	else {
		PREV_PORT=CUR_PORT;  //Store the previous port
		CUR_PORT=newID;
		msg.Format("PREV_PORT=%d, CUR_PORT=%d",PREV_PORT,CUR_PORT);
		CLogger::writeLog(CLogger::DBG,"CSimPty","setCurrentPort",msg);
	}
}//end setCurrentPort

void CSimPty::setStartingPort(int newID)
{
	CString msg;
	if(newID!=SOCK_PRIPORT && newID!=SOCK_SECPORT && newID!=NA_SOCKPORT)
	{
		msg.Format("STARTING_PORT=%d unknown",newID);
		throw exception(msg);
	}
	else {
		STARTING_PORT=newID;
		msg.Format("STARTING_PORT=%d",STARTING_PORT);
		CLogger::writeLog(CLogger::DBG,"CSimPty","setStartingPort",msg);
	}
}//end setStartingPort

int CSimPty::getCurrentPort()
{
	return CUR_PORT;
}//end getCurrentPort

int CSimPty::getStartingPort()
{
	return STARTING_PORT;
}//end getCurrentPort

int CSimPty::getPreviousPort()
{
	return PREV_PORT;
}//end getPreviousPort

void CSimPty::loadFromPwdFile()
{
	FILE *configFile;	
	_TCHAR *chrEqual= _T("=");
	_TCHAR *chrComment= _T("#");
	int n1,n2;
	CString s1,s2;
	CString variable = "";
	CString value = "";
	CString msg;
    CCrypto m_Crypto;

	//1 Open File
	if ((configFile = fopen(PWD_FILENAME, "r")) == NULL)
	{
		msg.Format("PwdFile=%s not found",PWD_FILENAME);
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromPwdFile",msg);
		throw exception(msg);
	}

	//2 Check for equal sign
	while (!feof(configFile)) //Not end of file yet
	{
		fscanf(configFile, " %[^\n]", s1 );   //Scan entire line into s1
		
		s2=""+s1; //Must make a copy cos Find clears the contents
		n1=s1.Find(chrEqual);
		n2=s1.Find(chrComment);
//		TRACE("\nIndex of Equal & Comment for [%s] at %d , %d\n",s1,n1,n2);

		if(n1>=0 && n2<0) //Got Equal, Not Comment
		{
			variable=s2.Left(n1);
			value= CString(s2.Right(s2.GetLength()-n1-1));
			
//			TRACE("%s|%s\n",variable,value);

			//Yongwei 10062005 - To add password decrypt before storing value into CMap
			m_Crypto.pData = &value;
			CString sReturnStr = m_Crypto.DecryptStr();
			if (sReturnStr != "OK") {
				msg.Format("Failed to decrypt password for %s", variable);
				CLogger::writeLog(CLogger::ERR,"CSimPty","loadFromPwdFile", msg);
			}

			map_FilePty[(LPCSTR)variable]=value;

		}
	}//Finished reading  file

	//4 Close File
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromPwdFile","Cannot close File");
	}

	msg.Format("Loaded encrypt password from pfile %s", PWD_FILENAME);
	CLogger::writeLog(CLogger::DBG,"SimPty","loadFromPwdFile",msg);

}//end loadFromPwdFile

void CSimPty::assignValueToVariable()
{
	CString strvalue;
	CString msg;
	char* token;
	char seps[]=",";  //IMPORTANT - special token to separate msg
	char* strInput;

	map_FilePty.Lookup("NAMESERVICE",NAMESERVICE);
	map_FilePty.Lookup("NS_ADD",NS_ADD);
	map_FilePty.Lookup("NS_PORT",NS_PORT);
	map_FilePty.Lookup("NUM_CORBA_RETRY",strvalue);
	NUM_CORBA_RETRY=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("CORBA_RETRY_CYCLE",strvalue);
	CORBA_RETRY_CYCLE=atoi((LPCTSTR)strvalue); //convert string to integer

	map_FilePty.Lookup("DSN_LIVE",DSN_LIVE);
	map_FilePty.Lookup("DSN_HIST",DSN_HIST);
	map_FilePty.Lookup("DB_HOSTNAME",DB_HOSTNAME);
	map_FilePty.Lookup("DB_LIVEUSR",DB_LIVEUSR);
	map_FilePty.Lookup("DB_HISTUSR",DB_HISTUSR);
	map_FilePty.Lookup("DB_HISTPWD",DB_HISTPWD);
	map_FilePty.Lookup("DB_LIVEPWD",DB_LIVEPWD);

	map_FilePty.Lookup("LOG_LEVEL",strvalue);
	LOG_LEVEL=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("MAX_LOGLINES",strvalue);
	MAX_LOGLINES=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("FD_LOGFILE",FD_LOGFILE);
	map_FilePty.Lookup("FD_PRI_NETWKDIR",FD_PRI_NETWKDIR);
	map_FilePty.Lookup("FD_SEC_NETWKDIR",FD_SEC_NETWKDIR);
	map_FilePty.Lookup("FD_DEV_NETWKDIR",FD_DEV_NETWKDIR);
	map_FilePty.Lookup("FN_AIMSUN",FN_AIMSUN);
	map_FilePty.Lookup("FN_SITEID",FN_SITEID);
	map_FilePty.Lookup("FN_DETLINKMAP",FN_DETLINKMAP);
	map_FilePty.Lookup("FN_OFFSET",FN_OFFSET);
	map_FilePty.Lookup("FN_DEV_CMD",FN_DEV_CMD);
	map_FilePty.Lookup("FN_CALIB_CMD",FN_CALIB_CMD);
	map_FilePty.Lookup("FN_OPEPRI_CMD",FN_OPEPRI_CMD);
	map_FilePty.Lookup("FN_OPESEC_CMD",FN_OPESEC_CMD);
	map_FilePty.Lookup("FN_DEV_PY",FN_DEV_PY);
	map_FilePty.Lookup("FN_CALIB_PY",FN_CALIB_PY);
	map_FilePty.Lookup("FN_OPEPRI_PY",FN_OPEPRI_PY);
	map_FilePty.Lookup("FN_OPESEC_PY",FN_OPESEC_PY);

	map_FilePty.Lookup("SIM_FREQMIN",strvalue);
	SIM_FREQMIN=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("SIM_DURSEC",strvalue);
	SIM_DURSEC=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("OFFSET_JOBTIME",strvalue);
	OFFSET_JOBTIME=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("OFFSET_LINKDB",strvalue);
	OFFSET_LINKDB=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("DATAUPDATE_FREQMIN",strvalue);
	DATAUPDATE_FREQMIN=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("LINKUPDATE_FREQMIN",strvalue);
	LINKUPDATE_FREQMIN=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("MAX_RUNPSS",strvalue);
	MAX_RUNPSS=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("MAX_RUNSSS",strvalue);
	MAX_RUNSSS=atoi((LPCTSTR)strvalue); //convert string to integer
	
	map_FilePty.Lookup("SOCK_ADD",SOCK_ADD);
	map_FilePty.Lookup("SSS_ADD",SSS_ADD);
	map_FilePty.Lookup("SOCK_PRIPORT",strvalue);
	SOCK_PRIPORT=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("SOCK_SECPORT",strvalue);
	SOCK_SECPORT=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("SOCK_ODPORT",strvalue);
	SOCK_ODPORT=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("SOCK_ANGSERVERPORT",strvalue);
	SOCK_ANGSERVERPORT=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("VOT_CAR",strvalue);
	VOT_CAR=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("VOT_LGV",strvalue);
	VOT_LGV=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("VOT_HGV",strvalue);
	VOT_HGV=atof((LPCTSTR)strvalue); //convert string to integer

	map_FilePty.Lookup("RATIO_CARTAXI",strvalue);
	RATIO_CARTAXI=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("RATIO_LGV",strvalue);
	RATIO_LGV=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("RATIO_HGVBUS",strvalue);
	RATIO_HGVBUS=atof((LPCTSTR)strvalue); //convert string to integer

	map_FilePty.Lookup("CAL_MAXERR",strvalue);
	CAL_MAXERR=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("CAL_MINSIZE",strvalue);
	CAL_MINSIZE=atoi((LPCTSTR)strvalue); //convert string to integer

	//Convert to CList
	VTR_TIMEPERIOD.RemoveAll();
	map_FilePty.Lookup("TIMEPERIOD",strvalue);
	strInput=_strdup(LPCTSTR(strvalue));
	token = strtok(strInput, seps); //Separate using ","
	while( token != NULL ) {	// While there are tokens in "string"
		VTR_TIMEPERIOD.AddTail(token); //contains StartTime|EndTime of each time period
//		TRACE(" Add token=%s to VTR_TIMEPERIOD\n",token);
		token = strtok(NULL, seps); //Next token
	}//end tokenizing
	free(strInput);
	if(VTR_TIMEPERIOD.GetCount()!=6){
		CLogger::writeLog(CLogger::ERR,"SimPty","assignValueToVariable","Inconsistent Time Periods, Please check Properties file.");
		throw new exception("Inconsistent Time Periods, Please check Properties file.");
	}

	map_FilePty.Lookup("NETWORKNAME",NETWORKNAME);
	map_FilePty.Lookup("DUMMY_DEMAND",DUMMY_DEMAND);
	map_FilePty.Lookup("DUMMY_CP",DUMMY_CP);
	map_FilePty.Lookup("DUMMY_MCP",DUMMY_MCP);
	map_FilePty.Lookup("DUMMY_OD",DUMMY_OD);
	map_FilePty.Lookup("IS_SAVENETWORK",IS_SAVENETWORK);
	map_FilePty.Lookup("OD_RID_CAR",strvalue);
	OD_RID_CAR=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("OD_RID_LGV",strvalue);
	OD_RID_LGV=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("OD_RID_HGV",strvalue);
	OD_RID_HGV=atoi((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("OD_MIN_SI",strvalue);
	OD_MIN_SI=atof((LPCTSTR)strvalue); //convert string to integer

	//Instead of assigning to individual CString, put in a CMap for compactness
	int dayCatHr=NA_CAT_DAYTIME;
	CString pdtPssExp="";
	CString pdtSssExp="";
	CString aeiExp="";
	CString zoneOd="";
	CString zoneScenario="";
	CString zoneProbnet="";

	for(int i=0;i<12;i++){
		//Scenario and Probnet does not change with time of day, same for all time periods
		zoneScenario=getProperty("ZONE_SCENARIO");  
		zoneProbnet=getProperty("ZONE_PROBNET");

		switch(i){
			case 0:
				dayCatHr=CAT_WKDAY_AM;
				pdtPssExp=getProperty("PDT_PSS_EXP_WK_AM");
				pdtSssExp=getProperty("PDT_SSS_EXP_WK_AM");
				//IMPORTANT - Cannot find this pty, then find next best
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_AM"); 
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_AM"); 
				aeiExp=getProperty("AEI_EXP_WK_AM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_AM");
				zoneOd=getProperty("ZONE_OD_WK_AM");
				break;
			case 1:
				dayCatHr=CAT_WKDAY_INTER;
				pdtPssExp=getProperty("PDT_PSS_EXP_WK_INTER");
				pdtSssExp=getProperty("PDT_SSS_EXP_WK_INTER");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_INTER");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_INTER");
				aeiExp=getProperty("AEI_EXP_WK_INTER");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_INTER");
				zoneOd=getProperty("ZONE_OD_WK_INTER");
				break;
			case 2:
				dayCatHr=CAT_WKDAY_PM;
				pdtPssExp=getProperty("PDT_PSS_EXP_WK_PM");
				pdtSssExp=getProperty("PDT_SSS_EXP_WK_PM");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_PM");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_PM");
				aeiExp=getProperty("AEI_EXP_WK_PM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_PM");
				zoneOd=getProperty("ZONE_OD_WK_PM");
				break;
			case 3:
				dayCatHr=CAT_WKDAY_NIGHT;
				pdtPssExp=getProperty("PDT_PSS_EXP_WK_NIGHT");
				pdtSssExp=getProperty("PDT_SSS_EXP_WK_NIGHT");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_NIGHT");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_NIGHT");
				aeiExp=getProperty("AEI_EXP_WK_NIGHT");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_NIGHT");
				zoneOd=getProperty("ZONE_OD_WK_NIGHT");
				break;

			case 4:
				dayCatHr=CAT_SAT_AM;
				pdtPssExp=getProperty("PDT_PSS_EXP_SAT_AM");
				pdtSssExp=getProperty("PDT_SSS_EXP_SAT_AM");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_AM");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_AM");
				aeiExp=getProperty("AEI_EXP_SAT_AM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_AM");
				zoneOd=getProperty("ZONE_OD_SAT_AM");
				break;
			case 5:
				dayCatHr=CAT_SAT_INTER;
				pdtPssExp=getProperty("PDT_PSS_EXP_SAT_INTER");
				pdtSssExp=getProperty("PDT_SSS_EXP_SAT_INTER");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_INTER");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_INTER");
				aeiExp=getProperty("AEI_EXP_SAT_INTER");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_INTER");
				zoneOd=getProperty("ZONE_OD_SAT_INTER");
				break;
			case 6:
				dayCatHr=CAT_SAT_PM;
				pdtPssExp=getProperty("PDT_PSS_EXP_SAT_PM");
				pdtSssExp=getProperty("PDT_SSS_EXP_SAT_PM");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_PM");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_PM");
				aeiExp=getProperty("AEI_EXP_SAT_PM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_PM");
				zoneOd=getProperty("ZONE_OD_SAT_PM");
				break;
			case 7:
				dayCatHr=CAT_SAT_NIGHT;
				pdtPssExp=getProperty("PDT_PSS_EXP_SAT_NIGHT");
				pdtSssExp=getProperty("PDT_SSS_EXP_SAT_NIGHT");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_NIGHT");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_NIGHT");
				aeiExp=getProperty("AEI_EXP_SAT_NIGHT");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_NIGHT");
				zoneOd=getProperty("ZONE_OD_SAT_NIGHT");
				break;

			case 8:
				dayCatHr=CAT_SUN_AM;
				pdtPssExp=getProperty("PDT_PSS_EXP_SUN_AM");
				pdtSssExp=getProperty("PDT_SSS_EXP_SUN_AM");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_AM");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_AM");
				aeiExp=getProperty("AEI_EXP_SUN_AM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_AM");
				zoneOd=getProperty("ZONE_OD_SUN_AM");
				break;
			case 9:
				dayCatHr=CAT_SUN_INTER;
				pdtPssExp=getProperty("PDT_PSS_EXP_SUN_INTER");
				pdtSssExp=getProperty("PDT_SSS_EXP_SUN_INTER");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_INTER");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_INTER");
				aeiExp=getProperty("AEI_EXP_SUN_INTER");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_INTER");
				zoneOd=getProperty("ZONE_OD_SUN_INTER");
				break;
			case 10:
				dayCatHr=CAT_SUN_PM;
				pdtPssExp=getProperty("PDT_PSS_EXP_SUN_PM");
				pdtSssExp=getProperty("PDT_SSS_EXP_SUN_PM");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_PM");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_PM");
				aeiExp=getProperty("AEI_EXP_SUN_PM");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_PM");
				zoneOd=getProperty("ZONE_OD_SUN_PM");
				break;
			case 11:
				dayCatHr=CAT_SUN_NIGHT;
				pdtPssExp=getProperty("PDT_PSS_EXP_SUN_NIGHT");
				pdtSssExp=getProperty("PDT_SSS_EXP_SUN_NIGHT");
				if(pdtPssExp.GetLength()<=0) pdtPssExp=getProperty("PDT_PSS_EXP_NIGHT");
				if(pdtSssExp.GetLength()<=0) pdtSssExp=getProperty("PDT_SSS_EXP_NIGHT");
				aeiExp=getProperty("AEI_EXP_SUN_NIGHT");
				if(aeiExp.GetLength()<=0) aeiExp=getProperty("AEI_EXP_NIGHT");
				zoneOd=getProperty("ZONE_OD_SUN_NIGHT");
				break;
		}

		//IMPORTANT - this hashtable stores the default OD & other param based on time of day
		//SimRequest stores od too but can be overridden by ODMatcher
		CDayCatParam catParam(dayCatHr,zoneScenario,zoneProbnet,pdtPssExp,pdtSssExp,aeiExp,zoneOd);
		MAP_SIMREQCONFIG.SetAt(dayCatHr,catParam);
	}//run thru all periods
	msg.Format("Size of MAP_SIMREQCONFIG=%d",MAP_SIMREQCONFIG.GetCount());
	CLogger::writeLog(CLogger::TEST,"SimPty","assignValueToVariable",msg);


	map_FilePty.Lookup("FN_FTP_PSS",FN_FTP_PSS);
	map_FilePty.Lookup("FN_FTP_SSS",FN_FTP_SSS);
	map_FilePty.Lookup("FTPTIMEOUT",strvalue);
	FTPTIMEOUT=atoi((LPCTSTR)strvalue); //convert string to integer

	map_FilePty.Lookup("FN_GETVMSASSOCLINKS",FN_GETVMSASSOCLINKS);
	map_FilePty.Lookup("FN_GETSITEID_PY",FN_GETSITEID_PY);
	map_FilePty.Lookup("FN_GETSECTID_PY",FN_GETSECTID_PY);
	map_FilePty.Lookup("FN_SAVENETWORK_PY",FN_SAVENETWORK_PY);
	map_FilePty.Lookup("FN_GLIDESMDATAGEN",FN_GLIDESMDATAGEN);
	map_FilePty.Lookup("FN_SETSIGNALCP_PY",FN_SETSIGNALCP_PY);
	map_FilePty.Lookup("MAX_SPDATADUR",strvalue);
	MAX_SPDATADUR=atoi((LPCTSTR)strvalue); //convert string to integer

	map_FilePty.Lookup("PCUFACTOR_CAR",strvalue);
	PCUFACTOR_CAR=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("PCUFACTOR_LGV",strvalue);
	PCUFACTOR_LGV=atof((LPCTSTR)strvalue); //convert string to integer
	map_FilePty.Lookup("PCUFACTOR_HGV",strvalue);
	PCUFACTOR_HGV=atof((LPCTSTR)strvalue); //convert string to integer

	//Convert to CList
	VTR_SIM_IRTYPE.RemoveAll();
	map_FilePty.Lookup("SIM_IRTYPE",strvalue);
	strInput=_strdup(LPCTSTR(strvalue));
	token = strtok(strInput, seps); //Separate using ","
	while( token != NULL ) {
		int irType=atoi(token);
		VTR_SIM_IRTYPE.AddTail(irType);
		token = strtok(NULL, seps); 
		msg.Format("Simulated IR type=%d, Size of VTR_SIM_IRTYPE=%d",irType,VTR_SIM_IRTYPE.GetCount());
		CLogger::writeLog(CLogger::TEST,"SimPty","assignValueToVariable",msg);
	}//end tokenizing
	free(strInput);

	if(getProperty("isODMatcherUsed")=="true"){//then check
		int numLkUpdateInterval=SIM_DURSEC/(LINKUPDATE_FREQMIN*60);
		if(numLkUpdateInterval<=1){
			msg.Format("Num of LinkUpdateIntervals=%d<=1, Please adjust LINKUPDATE_FREQMIN<SIM_DURSEC in properties file",numLkUpdateInterval);
			CLogger::writeLog(CLogger::ERR,"SimPty","assignValueToVariable",msg);
			throw exception(msg);
		}
	}

	//Print for checking
	//TRACE(" Lookup NAMESERVICE=%s\n",NAMESERVICE);
	//TRACE(" Lookup LOG_LEVEL=%d\n",LOG_LEVEL);
	//TRACE(" Lookup NS_ADD=%s\n",NS_ADD);
	//TRACE(" Lookup FN_AIMSUN=%s\n",FN_AIMSUN);
}//end assignValueToVariable

//This method is for Temporary properties which will be removed from the file later
CString CSimPty::getProperty(CString ptyName)
{
	CString msg;
	CString strvalue="";
	int lookupres=map_FilePty.Lookup(ptyName,strvalue);
	if(lookupres==0){
		msg.Format("Cannot find Pty=%s. Please check property file.",ptyName);
		CLogger::writeLog(CLogger::TEST,"SimPty","loadFromDatabase",msg);
		return "";
	}
	else{
		return strvalue;
	}
}//end getProperty

 //This will load static param from DB
void CSimPty::loadFromDatabase()
{
	_ConnectionPtr m_pLiveConnection=NULL;
	CString msg; //For printing
	CStringArray sqlList;
	CString temp;
	CString idvalue,desc="";
	CString key="";
	
	try{
		//Before loading, clear hashtable first
		MAP_PUBHOL.RemoveAll();
		MAP_EVEPUBHOL.RemoveAll();
		MAP_EWAYCONFIG.RemoveAll();
		MAP_EWAYENTEXT.RemoveAll();
		MAP_IRDIR.RemoveAll();
		MAP_IRLOCTYPECODE.RemoveAll();
		MAP_IRTYPE.RemoveAll();
		MAP_IRVISIBILITY.RemoveAll();
		MAP_KPECODEMAPSTA.RemoveAll();
		MAP_KPECODEMAPDIS.RemoveAll();
		

		//[1] Configure the full list of  SQL required
		msg.Format("SELECT * FROM %s ORDER BY STR_DATE",CDBConnect::TB_HOLIDAY);  //Must load from DB, this will update every year
		sqlList.Add(msg); //0
		msg.Format("SELECT * FROM %s ORDER BY TYPE_ID",CDBConnect::TB_IR_TYPE);
		sqlList.Add(msg); //1
		msg.Format("SELECT * FROM %s  ORDER BY LOC_TYPE_ID,LOC_CODE_ID",CDBConnect::TB_IR_LOC_CODE);
		sqlList.Add(msg); //2
		msg.Format("SELECT * FROM %s ORDER BY VISIBILITY_ID",CDBConnect::TB_IR_VISIBILITY);
		sqlList.Add(msg); //3
		msg.Format("SELECT * FROM %s ORDER BY EWAY_CODE",CDBConnect::TB_EWAY_CONFIG);
		sqlList.Add(msg); //4
		msg.Format("SELECT * FROM %s ORDER BY EWAY_NAME,DIR_ID",CDBConnect::TB_IR_DIR);
		sqlList.Add(msg); //5
		msg.Format("SELECT * FROM %s ORDER BY EWAY_NAME,DIR",CDBConnect::TB_EWAY_ENT_EXT_DESC);
		sqlList.Add(msg); //6
		if(getProperty("isKPEInOperation")=="true"){
			msg.Format("SELECT * FROM %s WHERE ATTRIBUTE_TYPE='%s' ORDER BY  EQUIP_TYPE,ATTRIBUTE",CDBConnect::TB_KPE_CODE_MAPPING, CSimPty::KPE_CODEMAP_STA);
			sqlList.Add(msg); //7
		}
		if(getProperty("isKPEInOperation")=="true"){
			msg.Format("SELECT * FROM %s WHERE ATTRIBUTE_TYPE='%s' ORDER BY  EQUIP_TYPE,ATTRIBUTE",CDBConnect::TB_KPE_CODE_MAPPING, CSimPty::KPE_CODEMAP_DIS);
			sqlList.Add(msg); //8
		}

		int numSQL=sqlList.GetSize();
		msg.Format("Num Of SQL stmts=%d",numSQL);
		CLogger::writeLog(CLogger::DBG,"SimPty","loadFromDatabase",msg);

		//[2] Connect to DB.  Be careful whether Live or Hist connection
		m_pLiveConnection=CDBConnect::getLiveConnect(); //Any problems would have thrown exception

		if(m_pLiveConnection!=NULL){
			_RecordsetPtr m_pRecordset;
			m_pRecordset.CreateInstance(__uuidof(Recordset)); 
			
			for(int i=0;i<numSQL;i++){//run thru all sql stmts
				msg.Format("SQL=%d,  %s",i,sqlList[i]);
				CLogger::writeLog(CLogger::DBG,"SimPty","loadFromDatabase",msg);

				try{  //If 1 SQL cause error, dun prevent the rest from executing
					m_pLiveConnection->Execute((LPCTSTR)sqlList[i],NULL,adExecuteNoRecords);
					m_pRecordset->Open((LPCTSTR)sqlList[i],(IDispatch*)m_pLiveConnection,adOpenDynamic,adLockPessimistic,adCmdText);

					_bstr_t recordvalue;
					while(!m_pRecordset->adoEOF)
					{
						//////////////////////////////////////////////////////////////////// TB_HOLIDAY
						if(i==0){
							setPubHolidayIntoBuffer(m_pRecordset);
						}
						//////////////////////////////////////////////////////////////////// TB_IR_TYPE
						else if(i==1){
							setIRTypeIntoBuffer(m_pRecordset);
						}
						else if(i==2){
							setIRLocTypeCodeIntoBuffer(m_pRecordset);
						}
						else if(i==3){
							setIRVisibilityIntoBuffer(m_pRecordset);
						}
						else if(i==4){
							setEwayConfigIntoBuffer(m_pRecordset);
						}
						else if(i==5){
							setIRDirIntoBuffer(m_pRecordset);
						}
						else if(i==6){
							setEwayEntExtIntoBuffer(m_pRecordset);
						}
						else if(i==7){
							setKPECodeMapStaIntoBuffer(m_pRecordset);
						}
						else if(i==8){
							setKPECodeMapDisIntoBuffer(m_pRecordset);
						}
					
						m_pRecordset->MoveNext(); //Move to next row
						key=""; //reset
						desc="";
						temp="";

					}//end of rows

					m_pRecordset->Close();  //run thru all rows
				}//Allow the other SQL to proceed
				catch(_com_error e)
				{
					msg.Format("DBCom error: %s",(LPCSTR)e.Description());
					CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
				}
				catch(exception e2)
				{
					msg.Format("error: %s",e2.what());
					CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
				}
				catch(...){
					msg.Format("Unknown error");
					CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
				}

				//may want to print record count here
				if(i==0) msg.Format("Size of MAP_PUBHOL=%d",MAP_PUBHOL.GetCount());
				else if(i==1) msg.Format("Size of MAP_IRTYPE=%d",MAP_IRTYPE.GetCount());
				else if(i==2) msg.Format("Size of MAP_IRLOCTYPECODE=%d",MAP_IRLOCTYPECODE.GetCount());
				else if(i==3) msg.Format("Size of MAP_IRVISIBILITY=%d",MAP_IRVISIBILITY.GetCount());
				else if(i==4) msg.Format("Size of MAP_EWAYCONFIG=%d",MAP_EWAYCONFIG.GetCount());
				else if(i==5) msg.Format("Size of MAP_IRDIR=%d",MAP_IRDIR.GetCount());
				else if(i==6) msg.Format("Size of MAP_EWAYENTEXT=%d",MAP_EWAYENTEXT.GetCount());
				else if(i==7) msg.Format("Size of MAP_KPECODEMAPSTA=%d",MAP_KPECODEMAPSTA.GetCount());
				else if(i==8) msg.Format("Size of MAP_KPECODEMAPDIS=%d",MAP_KPECODEMAPDIS.GetCount());
				CLogger::writeLog(CLogger::DBG,"SimPty","loadFromDatabase",msg);

			}//run thru all sql stmts
			CDBConnect::endLiveConnect(m_pLiveConnection);
			m_pLiveConnection=NULL;

		}//if connection not null
	}
	catch(_com_error e)
	{
		msg.Format("DBCom error: %s",(LPCSTR)e.Description());
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
		if(m_pLiveConnection!=NULL)	CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	catch(exception e2)
	{
		msg.Format("error: %s",e2.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
		if(m_pLiveConnection!=NULL)	CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}
	catch(...){
		msg.Format("Unknown error");
		CLogger::writeLog(CLogger::ERR,"SimPty","loadFromDatabase",msg);
		if(m_pLiveConnection!=NULL)	CDBConnect::endLiveConnect(m_pLiveConnection);
		m_pLiveConnection=NULL;
	}

}//loadFromDatabase

void CSimPty::setPubHolidayIntoBuffer(_RecordsetPtr m_pRecordset){
	bstr_t recordvalue;
	CString msg;
	CString key;
	CString value,desc,temp;
	try{
		recordvalue = m_pRecordset->Fields->GetItem("STR_DATE")->Value ;  //yyyymmdd
		temp=(LPCSTR) recordvalue;
		recordvalue = m_pRecordset->Fields->GetItem("HOLIDAY_DESC")->Value ;
		desc=(LPCSTR) recordvalue;

		int year=atoi(temp.Mid(0,4));
		int month=atoi(temp.Mid(5,2));
		int day=atoi(temp.Mid(8,2));
		CTime ctimePH=CTime(year,month,day,0,0,0);
		CTimeSpan ts=CTimeSpan(1,0,0,0); //subtract 1 day before to get eve of public holiday
		CTime ctimeEPH=ctimePH-ts;

		key=ctimePH.Format("%d/%m/%Y");
		MAP_PUBHOL.SetAt(key,desc);
		msg.Format("Key=%s, desc=%s, Size of MAP_PUBHOL=%d",key,desc,MAP_PUBHOL.GetCount());
		CLogger::writeLog(CLogger::TEST,"SimPty","setPubHolidayIntoBuffer",msg);

		key=ctimeEPH.Format("%d/%m/%Y");
		if(MAP_PUBHOL.Lookup(key,temp)==0) {//cannot find in PH, then can set into Eve PH
			MAP_EVEPUBHOL.SetAt(key,desc);
			msg.Format("  Key=%s, desc=%s, Size of MAP_EVEPUBHOL=%d",key,desc,MAP_EVEPUBHOL.GetCount());
			CLogger::writeLog(CLogger::TEST,"SimPty","setPubHolidayIntoBuffer",msg);
		}
		else{
			msg.Format("Key=%s is a Public Holidat, unable to add to MAP_EVEPUBHOL",key);
		}
	}
	catch(...){
		throw;
	}
}//setPubHolidayIntoBuffer

void CSimPty::setIRLocTypeCodeIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString key,value,desc,temp1,temp2;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("LOC_TYPE_ID")->Value ;
			temp1=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("LOC_CODE_ID")->Value ;
			temp2=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("LOC_CODE_DESC")->Value ;
			desc=(LPCSTR) recordvalue;

			key.Format("%s|%s",temp1,temp2);
			value=desc;
			if(MAP_IRLOCTYPECODE.Lookup(key,value)==0) {//cannot find in PH, then can set into Eve PH
				MAP_IRLOCTYPECODE.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_IRLOCTYPECODE=%d",key,value,MAP_IRLOCTYPECODE.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setIRLocTypeCodeIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_IRLOCTYPECODE",key);
				throw new exception(msg);
			}
	}
	catch(...){
		throw;
	}
}//end setIRLocTypeCodeIntoBuffer

void CSimPty::setEwayConfigIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString key,value,desc,temp;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("EWAY_CODE")->Value ;
			temp=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("EWAY_NAME")->Value ;
			desc=(LPCSTR) recordvalue;

			key=temp;
			value=desc;
			if(MAP_EWAYCONFIG.Lookup(key,value)==0) {//cannot find in PH, then can set into Eve PH
				MAP_EWAYCONFIG.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_EWAYCONFIG=%d",key,value,MAP_EWAYCONFIG.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setEwayConfigIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_EWAYCONFIG",key);
				throw new exception(msg);
			}
	}
	catch(...){
		throw;
	}
}//end setEwayConfigIntoBuffer

void CSimPty::setEwayEntExtIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString key,value,desc,temp1,temp2,temp3;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("EWAY_NAME")->Value ;
			temp1=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("DIR")->Value ;
			temp2=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("OBJ_ID")->Value ;
			temp3=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("OBJ_DESC")->Value ;
			desc=(LPCSTR) recordvalue;

			if(temp3.Find("exi_")>=0){  //Rd|Dir|LocCode|LocDetail
				key.Format("%s|%s|%d|%s",temp1,temp2,CSimPty::IR_LOCCODE_EXI,temp3);
			}
			else{
				key.Format("%s|%s|%d|%s",temp1,temp2,CSimPty::IR_LOCCODE_ENT,temp3);
			}

			value=desc;
			if(MAP_EWAYENTEXT.Lookup(key,value)==0) {//cannot find in PH, then can set into Eve PH
				MAP_EWAYENTEXT.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_EWAYENTEXT=%d",key,value,MAP_EWAYENTEXT.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setEwayEntExtIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_EWAYENTEXT",key);
				throw new exception(msg);
			}
	}
	catch(...){
		throw;
	}
}//end setEwayEntExtIntoBuffer

void CSimPty::setIRDirIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString key,value,desc,temp1,temp2;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("EWAY_NAME")->Value ;
			temp1=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("DIR_ID")->Value ;
			temp2=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("DIR_DESC")->Value ;
			desc=(LPCSTR) recordvalue;

			key.Format("%s|%s",temp1,temp2); //Rd|Dir
			value=desc; //Dir desc
			if(MAP_IRDIR.Lookup(key,value)==0) {//cannot find in PH, then can set into Eve PH
				MAP_IRDIR.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_IRDIR=%d",key,value,MAP_IRDIR.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setIRDirIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_IRDIR",key);
				throw new exception(msg);
			}
	}
	catch(...){
		throw;
	}
}//end setIRDirIntoBuffer

void CSimPty::setComboBoxContent(CString dbTableName, CComboBox* pComboBox,bool isUseKey){
	CString msg;
	CString key,value;
	POSITION pos;
	CMap<CString, LPCSTR, CString, LPCSTR> tempMap;

	try{
		pComboBox->ResetContent();
		copyTableFromBuffer(dbTableName,&tempMap);

		pos=tempMap.GetStartPosition();
		while(pos != NULL){ 
			tempMap.GetNextAssoc(pos,key,value);
			if(isUseKey==true){
				pComboBox->AddString(key);
				msg.Format("key=%s, value=%s. Add Key into ComboBox",key,value);
			}
			else{
				pComboBox->AddString(value);
				msg.Format("key=%s, value=%s. Add Value into ComboBox",key,value);
			}
			CLogger::writeLog(CLogger::DBG,"SimPty","setComboBoxContent",msg);
		}

	}
	catch(exception &e){
		msg.Format("Error=",e.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","setComboBoxContent",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"SimPty","setComboBoxContent",msg);
	}
}//end setComboBoxContent

void CSimPty::setComboBoxContentWithCondition(CString dbTableName, CComboBox* pComboBox,bool isUseKey,CString matchString){
	CString msg;
	CString key,value;
	POSITION pos;
	CMap<CString, LPCSTR, CString, LPCSTR> tempMap;

	try{
		pComboBox->ResetContent();
//		msg.Format("matchString=%s, isUseKey=%s",matchString,isUseKey);
//		CLogger::writeLog(CLogger::DBG,"SimPty","setComboBoxContentWithCondition",msg);
		copyTableFromBuffer(dbTableName,&tempMap);

		pos=tempMap.GetStartPosition();
		while(pos != NULL){ 
			tempMap.GetNextAssoc(pos,key,value);
//			msg.Format("loop thru key=%s, value=%s",key,value);
//			CLogger::writeLog(CLogger::DBG,"SimPty","setComboBoxContentWithCondition",msg);

			if(isUseKey==true && value.Find(matchString)>=0){
				pComboBox->AddString(key);
				msg.Format("SearchWithinValue:  key=%s, value=%s. Add Key into ComboBox",key,value);
				CLogger::writeLog(CLogger::TEST,"SimPty","setComboBoxContentWithCondition",msg);
			}
			else if(isUseKey==false && key.Find(matchString)>=0){
				pComboBox->AddString(value);
				msg.Format("SearchWithinKey:  key=%s, value=%s. Add Value into ComboBox",key,value);
				CLogger::writeLog(CLogger::TEST,"SimPty","setComboBoxContentWithCondition",msg);
			}
		}

	}
	catch(exception &e){
		msg.Format("Error=",e.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","setComboBoxContentWithCondition",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"SimPty","setComboBoxContentWithCondition",msg);
	}
}//end setComboBoxContentWithCondition

CString CSimPty::getValueFromBuffer(CString dbTableName, CString searchKey){
	CString msg;
	CString value="";
	BOOL lookupres=0;
	CMap<CString, LPCSTR, CString, LPCSTR> tempMap;

	try{
		copyTableFromBuffer(dbTableName,&tempMap);

		lookupres=tempMap.Lookup(searchKey,value);
		if(lookupres==0){//not found
			msg.Format("TableName=%s, searchKey=%s --> Value not found",dbTableName,searchKey);
			CLogger::writeLog(CLogger::WARN,"SimPty","getValueFromBuffer",msg);
			value=""; //reset
		}
		else{
			msg.Format("TableName=%s, searchKey=%s --> Found value=%s",dbTableName,searchKey,value);
			CLogger::writeLog(CLogger::DBG,"SimPty","getValueFromBuffer",msg);
		}
	}
	catch(exception &e){
		msg.Format("%s",e.what());
		CLogger::writeLog(CLogger::WARN,"SimPty","getValueFromBuffer",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::WARN,"SimPty","getValueFromBuffer",msg);
	}
	return value;
}//getValueFromBuffer

CString CSimPty::getKeyFromBuffer(CString dbTableName, CString searchValue){
	CString msg;
	POSITION pos;
	CString key="";
	CString value="";
	CMap<CString, LPCSTR, CString, LPCSTR> tempMap;
	bool isKeyFound=false;

	try{

		copyTableFromBuffer(dbTableName,&tempMap);

		pos=tempMap.GetStartPosition();
		while(pos!=NULL){
			tempMap.GetNextAssoc(pos,key,value);
			if(value==searchValue){
				msg.Format("searchValue=%s,value=%s, Found key=%s",searchValue,value,key);
				CLogger::writeLog(CLogger::DBG,"SimPty","getKeyFromBuffer",msg);
				isKeyFound=true;
				break;
			}
		}//pos!=NULL
		//after running thru
		if (isKeyFound==false) key=""; //reset
	}
	catch(exception &e){
		msg.Format("Error=",e.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","getKeyFromBuffer",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"SimPty","getKeyFromBuffer",msg);
	}
	return key;
}//getKeyFromBuffer

//Used when description is not unique enough
CString CSimPty::getKeyFromBufferWithCondition(CString dbTableName, CString searchValue, CString keyCondition){
	CString msg;
	POSITION pos;
	CString key="";
	CString value="";
	CMap<CString, LPCSTR, CString, LPCSTR> tempMap;
	bool isKeyFound=false;

	try{
//		msg.Format("searchValue=%s,keyCondition=%s",searchValue,keyCondition);
//		CLogger::writeLog(CLogger::DBG,"SimPty","getKeyFromBufferWithCondition",msg);

		copyTableFromBuffer(dbTableName,&tempMap);

		pos=tempMap.GetStartPosition();
		while(pos!=NULL){
			tempMap.GetNextAssoc(pos,key,value);
			if(value==searchValue && key.Find(keyCondition)>=0){
				msg.Format("searchValue=%s,value=%s --> Found key=%s",searchValue,value,key);
				CLogger::writeLog(CLogger::DBG,"SimPty","getKeyFromBufferWithCondition",msg);
				isKeyFound=true;
				break;
			}
		}//pos!=NULL
		//after running thru
		if (isKeyFound==false) key=""; //reset
	}
	catch(exception &e){
		msg.Format("Error=",e.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","getKeyFromBufferWithCondition",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"SimPty","getKeyFromBufferWithCondition",msg);
	}
	return key;
}//getKeyFromBufferWithCondition


CString CSimPty::copyTableFromBuffer(CString dbTableName,CMap<CString, LPCSTR, CString, LPCSTR> *tmpMap){
	CString msg;
	POSITION pos;
	CString key="";
	CString value="";

	try{
		tmpMap->RemoveAll();
		if(dbTableName==CDBConnect::TB_IR_LOC_CODE){
			pos=MAP_IRLOCTYPECODE.GetStartPosition();
			while(pos!=NULL){
				MAP_IRLOCTYPECODE.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_IRLOCTYPECODE=%d",tmpMap->GetCount());
		}

		else if(dbTableName==CDBConnect::TB_IR_TYPE){
			pos=MAP_IRTYPE.GetStartPosition();
			while(pos!=NULL){
				MAP_IRTYPE.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_IRTYPE=%d",tmpMap->GetCount());
		}

		else if(dbTableName==CDBConnect::TB_IR_VISIBILITY){
			pos=MAP_IRVISIBILITY.GetStartPosition();
			while(pos!=NULL){
				MAP_IRVISIBILITY.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_IRVISIBILITY=%d",tmpMap->GetCount());
		}

		else if(dbTableName==CDBConnect::TB_EWAY_CONFIG){
			pos=MAP_EWAYCONFIG.GetStartPosition();
			while(pos!=NULL){
				MAP_EWAYCONFIG.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_EWAYCONFIG=%d",tmpMap->GetCount());
		}

		else if(dbTableName==CDBConnect::TB_IR_DIR){
			pos=MAP_IRDIR.GetStartPosition();
			while(pos!=NULL){
				MAP_IRDIR.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_IRDIR=%d",tmpMap->GetCount());
		}

		else if(dbTableName==CDBConnect::TB_EWAY_ENT_EXT_DESC){
			pos=MAP_EWAYENTEXT.GetStartPosition();
			while(pos!=NULL){
				MAP_EWAYENTEXT.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_EWAYENTEXT=%d",tmpMap->GetCount());
		}
		else if(dbTableName==CSimPty::KPE_CODEMAP_STA){
			pos=MAP_KPECODEMAPSTA.GetStartPosition();
			while(pos!=NULL){
				MAP_KPECODEMAPSTA.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_KPECODEMAPSTA=%d",tmpMap->GetCount());
		}
		else if(dbTableName==CSimPty::KPE_CODEMAP_DIS){
			pos=MAP_KPECODEMAPDIS.GetStartPosition();
			while(pos!=NULL){
				MAP_KPECODEMAPDIS.GetNextAssoc(pos,key,value);
				tmpMap->SetAt(key,value);
			}//pos!=NULL
			msg.Format("Size of MAP_KPECODEMAPDIS=%d",tmpMap->GetCount());
		}

		else{
			msg.Format("Unknown table=%s",dbTableName);
			throw new exception(msg);
		}
		CLogger::writeLog(CLogger::TEST,"SimPty","copyTableFromBuffer",msg);
	}
	catch(exception &e){
		msg.Format("Error=",e.what());
		CLogger::writeLog(CLogger::ERR,"SimPty","copyTableFromBuffer",msg);
	}
	catch(...){
		msg.Format("Unknown exception");
		CLogger::writeLog(CLogger::ERR,"SimPty","copyTableFromBuffer",msg);
	}
	return key;
}//copyTableFromBuffer

void CSimPty::setIRTypeIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString value,desc;
	CString key,temp;
	int irTypeID=0;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("TYPE_ID")->Value ;
			temp=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("TYPE_DESC")->Value ;
			desc=(LPCSTR) recordvalue;
			

			irTypeID=atoi(temp);
			POSITION pos=VTR_SIM_IRTYPE.Find(irTypeID);
			if(pos==NULL){ //Not found means not a simulated type
				msg.Format("irTypeID=%d, not a simulated type. not adding to buffer",irTypeID);
				CLogger::writeLog(CLogger::TEST,"SimPty","setIRTypeIntoBuffer",msg);
			}
			else{//simulated type
				if(desc.Find("removed")>=0 || desc.Find("Removed")>=0){
					msg.Format("desc=%s, removed IR type, not adding to buffer",desc);
					CLogger::writeLog(CLogger::TEST,"SimPty","setIRTypeIntoBuffer",msg);
				}
				else{
					key=temp;
					value=desc;
					if(MAP_IRTYPE.Lookup(key,value)==0) {//cannot find 
						MAP_IRTYPE.SetAt(key,value);
						msg.Format("Key=%s, value=%s, Size of MAP_IRTYPE=%d",key,value,MAP_IRTYPE.GetCount());
						CLogger::writeLog(CLogger::TEST,"SimPty","setIRTypeIntoBuffer",msg);
					}
					else{
						msg.Format("Key=%s not unique, unable to add to MAP_IRTYPE. Please check DB",key);
						throw new exception(msg);
					}
				}//not a removed type
			}//simulated type
	}
	catch(exception &e){
		throw;
	}
	catch(...){
		throw;
	}
}//end setIRTypeIntoBuffer

void CSimPty::setIRVisibilityIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString value,desc;
	CString key,temp;
	int irVisiID=0;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("VISIBILITY_ID")->Value ;
			temp=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("VISIBILITY_DESC")->Value ;
			desc=(LPCSTR) recordvalue;			

			key=temp;
			value=desc;
			if(MAP_IRVISIBILITY.Lookup(key,value)==0) {//cannot find 
				MAP_IRVISIBILITY.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_IRVISIBILITY=%d",key,value,MAP_IRVISIBILITY.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setIRVisibilityIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_IRVISIBILITY. Please check DB",key);
				throw new exception(msg);
			}
	}
	catch(exception &e){
		throw;
	}
	catch(...){
		throw;
	}
}//end setIRVisibilityIntoBuffer

void CSimPty::setKPECodeMapStaIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString value,desc;
	CString key,temp1,temp2;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("EQUIP_TYPE")->Value ;
			temp1=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("ATTRIBUTE")->Value ;
			temp2=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("ATTRIBUTE_DESC")->Value ;
			desc=(LPCSTR) recordvalue;			

			if(temp1=="BAR") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPEBARRIER,temp2);
			else if(temp1=="LUS") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPELUS,temp2);
			else if(temp1=="TID") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPETID,temp2);
			else
				key.Format("%s|%s",temp1,temp2);

			value=desc;
			if(MAP_KPECODEMAPSTA.Lookup(key,value)==0) {//cannot find 
				MAP_KPECODEMAPSTA.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_KPECODEMAPSTA=%d",key,value,MAP_KPECODEMAPSTA.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setKPECodeMapStaIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_KPECODEMAPSTA. Please check DB",key);
				throw new exception(msg);
			}
	}
	catch(exception &e){
		throw;
	}
	catch(...){
		throw;
	}
}//end setKPECodeMapStaIntoBuffer

void CSimPty::setKPECodeMapDisIntoBuffer(_RecordsetPtr m_pRecordset){
	_bstr_t recordvalue;
	CString msg;
	CString value,desc;
	CString key,temp1,temp2;
	try{
			recordvalue = m_pRecordset->Fields->GetItem("EQUIP_TYPE")->Value ;
			temp1=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("ATTRIBUTE")->Value ;
			temp2=(LPCSTR) recordvalue;
			recordvalue = m_pRecordset->Fields->GetItem("ATTRIBUTE_DESC")->Value ;
			desc=(LPCSTR) recordvalue;			

			if(temp1=="BAR") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPEBARRIER,temp2);
			else if(temp1=="LUS") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPELUS,temp2);
			else if(temp1=="TID") //Special exception, stick to GIS definition of Barrier type
				key.Format("%s|%s",CSimPty::IP_CTR_KPETID,temp2);
			else
				key.Format("%s|%s",temp1,temp2);

			value=desc;
			if(MAP_KPECODEMAPDIS.Lookup(key,value)==0) {//cannot find 
				MAP_KPECODEMAPDIS.SetAt(key,value);
				msg.Format("Key=%s, value=%s, Size of MAP_KPECODEMAPDIS=%d",key,value,MAP_KPECODEMAPDIS.GetCount());
				CLogger::writeLog(CLogger::TEST,"SimPty","setKPECodeMapDisIntoBuffer",msg);
			}
			else{
				msg.Format("Key=%s not unique, unable to add to MAP_KPECODEMAPDIS. Please check DB",key);
				throw new exception(msg);
			}
	}
	catch(exception &e){
		throw;
	}
	catch(...){
		throw;
	}
}//end setKPECodeMapDisIntoBuffer

// Yongwei 10062005 - Update newly created and encrypt passwords into variable
void CSimPty::assignPassword(CString variable, CString value)
{
	CString msg;

	map_FilePty[(LPCSTR)variable] = value;
	if (variable == "DB_LIVEPWD") 
	{
		map_FilePty.Lookup("DB_LIVEPWD", DB_LIVEPWD);
		msg.Format("DB_LIVEPWD = %s", DB_LIVEPWD);
		CLogger::writeLog(CLogger::TEST,"SimPty","assignPassword",msg);
	}
	else if (variable == "DB_HISTPWD")
	{
		map_FilePty.Lookup("DB_HISTPWD", DB_HISTPWD);
		msg.Format("DB_HISTPWD = %s", DB_HISTPWD);
		CLogger::writeLog(CLogger::TEST,"SimPty","assignPassword",msg);
	}
}//end assignPassword

// Yongwei 10062005 - output encrypt passwords into property file
void CSimPty::writePasswordFile()
{	
	FILE *configFile;
	CString msg;
	
	//1 Open File
	if ((configFile = fopen(PWD_FILENAME, "w")) == NULL) {
		msg.Format("Cannot create file %s",PWD_FILENAME);
		CLogger::writeLog(CLogger::ERR,"SimPty","writePasswordFile",msg);
		throw exception(msg);
	} 

	//2 Generate the password property file
	// Write the comments
	msg = "#Password file";
	fprintf(configFile, "%s\n", msg);
    // #Wed Apr 20 16:06:16 CST 2005
	CTime ct = CTime::GetCurrentTime();
	msg.Format("#%s", ct.Format("%A %B %d %H:%M:%S %Y"));
	fprintf(configFile, "%s\n", msg);

	CString encrytPwd;
    // write the encrypt password
	map_FilePty.Lookup("DB_ENCRYPTLIVEPWD", encrytPwd);
	msg.Format("DB_LIVEPWD=%s",encrytPwd );
	fprintf(configFile, "%s\n", msg);

	map_FilePty.Lookup("DB_ENCRYPTHISTPWD", encrytPwd);
	msg.Format("DB_HISTPWD=%s", encrytPwd);
	fprintf(configFile, "%s\n", msg);

	//3 Close file
	if (fclose(configFile) != 0)
	{
		CLogger::writeLog(CLogger::ERR,"SimPty","writePasswordFile","Cannot close File");
	}

    
	msg.Format("Property file %s is updated.",PWD_FILENAME);
	CLogger::writeLog(CLogger::DBG,"SimPty","writePasswordFile",msg);
}

void CSimPty::setIsCollectSPData(bool isCollectSPData){
	CString msg;
	isCollectSPData_=isCollectSPData;
	if(isCollectSPData_==true) {
		if(ctime_StartSPData==CSimPty::NA_IR_CTIME){
			ctime_StartSPData=CTime::GetCurrentTime();
			msg.Format("## Start collecting data from %s",ctime_StartSPData.Format("%d/%m/%y %H:%M:%S"));
			CLogger::writeLog(CLogger::DBG,"CSimPty","setIsCollectSPData",msg);
		}
		else {//just a continuation, no need to reset start time
			CTimeSpan tsdur=getSPDataDuration();
			msg.Format("## Continue collecting data.   StartTime=%s, DataDuration=%d days, %d hours, %d min, %d sec.",
				ctime_StartSPData.Format("%d/%m/%y %H:%M:%S"),
				tsdur.GetDays(),tsdur.GetHours(),tsdur.GetMinutes(),tsdur.GetSeconds());
			CLogger::writeLog(CLogger::DBG,"CSimPty","setIsCollectSPData",msg);
		}
	}
	else {
		CTimeSpan tsdur=getSPDataDuration();
		msg.Format("## End collecting data.   StartTime=%s, DataDuration=%d days, %d hours, %d min, %d sec.",
			ctime_StartSPData.Format("%d/%m/%y %H:%M:%S"),
			tsdur.GetDays(),tsdur.GetHours(),tsdur.GetMinutes(),tsdur.GetSeconds());
		CLogger::writeLog(CLogger::DBG,"CSimPty","setIsCollectSPData",msg);
		ctime_StartSPData=CSimPty::NA_IR_CTIME;  //not collecting data, reset
	}
}

CTimeSpan CSimPty::getSPDataDuration(){
	CTimeSpan tsdur;
	if(ctime_StartSPData!=CSimPty::NA_IR_CTIME){
		tsdur=CTime::GetCurrentTime()-ctime_StartSPData;
	}
	return tsdur;
}//end getSPDataDuration

void CSimPty::setIsGenerateSPFile(bool isGenSPFile){
	isGenerateSPFile_=isGenSPFile;
}

bool CSimPty::getIsCollectSPData(){
	return isCollectSPData_;
}

bool CSimPty::getIsGenerateSPFile(){
	return isGenerateSPFile_;
}


