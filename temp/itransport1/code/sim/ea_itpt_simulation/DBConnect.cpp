// DBConnect.cpp: implementation of the CDBConnect class.
//
//////////////////////////////////////////////////////////////////////

//Building Database Connection
//////

#include "stdafx.h"
#include "Simulation.h"
#include "DBConnect.h"
#include "Logger.h"
#include "SimPty.h"
#include "comdef.h"


#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//AIMSUN Tablenames
const CString CDBConnect::TB_REPLICAT="SIMAPP.REPLICAT";
const CString CDBConnect::TB_REPSCEN="SIMAPP.REPSCEN";
const CString CDBConnect::TB_REPEXP="SIMAPP.REPEXP";
const CString CDBConnect::TB_SECTSTA="SIMAPP.SECTSTA";
const CString CDBConnect::TB_PATHSTA="SIMAPP.PATHSTA";
const CString CDBConnect::TB_PATHDEF="SIMAPP.PATHDEF";
const CString CDBConnect::TB_PATHSECT="SIMAPP.PATHSECT";
const CString CDBConnect::TB_DETECMEA="SIMAPP.DETECMEA";
const CString CDBConnect::TB_SYSSTA="SIMAPP.SYSSTA";
const CString CDBConnect::TB_VEHTYPES="SIMAPP.VEHTYPES";
//itransport OPE Tables
const CString CDBConnect::TB_REGION="DBO.REGION";
const CString CDBConnect::TB_SS_OFFSET_PLAN="DBO.SS_OFFSET_PLAN";
const CString CDBConnect::TB_SITE_OFFSET_PLAN="DBO.SITE_OFFSET_PLAN";
const CString CDBConnect::TB_SS_LINK_PLAN="DBO.SS_LINK_PLAN";
const CString CDBConnect::TB_SITE_SPLIT_PLAN="DBO.SITE_SPLIT_PLAN";
const CString CDBConnect::TB_SITE_PLAN_STATUS="DBO.SITE_PLAN_STATUS";
const CString CDBConnect::TB_ERP_OSTN="DBO.ERP_OSTN";
const CString CDBConnect::TB_ERP_DAY_TYPE="DBO.ERP_DAY_TYPE";
const CString CDBConnect::TB_ERP_RATE="DBO.ERP_RATE";
const CString CDBConnect::TB_LIVE_IR="DBO.IR";
const CString CDBConnect::TB_HOLIDAY="DBO.HOLIDAY";
const CString CDBConnect::TB_IR_TYPE="DBO.IR_TYPE";
const CString CDBConnect::TB_IR_LOC_CODE="DBO.IR_LOC_CODE";
const CString CDBConnect::TB_IR_VISIBILITY="DBO.IR_VISIBILITY";
const CString CDBConnect::TB_IR_DIR="DBO.IR_EWAY_DIR";
const CString CDBConnect::TB_EWAY_CONFIG="DBO.EWAY_CONFIG";
const CString CDBConnect::TB_EWAY_ENT_EXT_DESC="DBO.EWAY_ENT_EXT_DESC";

//itransport HIST Tables
const CString CDBConnect::TB_HIST_LINKDATA="DBO.HIST_LINK_DATA";
const CString CDBConnect::TB_HIST_IR="DBO.HIST_IR";
const CString CDBConnect::TB_HIST_ACTIP="DBO.HIST_ACTIVATED_IP";

//GIS tables
const CString CDBConnect::TB_GISCARRIAGEWAY="GISDBO.GIS_CARRIAGEWAY";
const CString CDBConnect::TB_SDELAYERS="SDE.LAYERS";
const CString CDBConnect::TB_EWAYKMLINKMAP="DBO.EWAY_KM_LINK_MAPPING";

//SIM tables
const CString CDBConnect::TB_SIM_ERP_LOC="SIMAPP.SIM_ERP_LOC";
const CString CDBConnect::TB_SIM_ACTION_MAP="SIMAPP.SIM_ACTION_MAP";
const CString CDBConnect::TB_SIM_ACTION_VALUE="SIMAPP.SIM_ACTION_VALUE";
const CString CDBConnect::TB_SIM_MATRIXCURDATA="SIMAPP.SIM_MATRIXCURDATA";
const CString CDBConnect::TB_SIM_MATRIXPROFILE="SIMAPP.SIM_MATRIXPROFILE";

//KPE tables
const CString CDBConnect::TB_KPE_LUS="GISDBO.GIS_KPE_LUS";
const CString CDBConnect::TB_KPE_TID="GISDBO.GIS_KPE_OPEN_TID";
const CString CDBConnect::TB_KPE_AVMS="GISDBO.GIS_KPE_OPEN_AVMS";
const CString CDBConnect::TB_KPE_EVMS="GISDBO.GIS_KPE_OPEN_EVMS";
const CString CDBConnect::TB_KPE_TVMS="GISDBO.GIS_KPE_OPEN_TVMS";
const CString CDBConnect::TB_KPE_TFS="GISDBO.GIS_KPE_OPEN_TFS";
const CString CDBConnect::TB_KPE_VSL="GISDBO.GIS_KPE_OPEN_VSL";
const CString CDBConnect::TB_KPE_TLED="GISDBO.GIS_KPE_OPEN_TLED";
const CString CDBConnect::TB_KPE_BARRIER="GISDBO.GIS_KPE_OPEN_BARRIER";
const CString CDBConnect::TB_KPE_CODE_MAPPING="DBO.KPE_CODE_MAPPING";


//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CDBConnect::CDBConnect()
{

}

CDBConnect::~CDBConnect()
{

}


_ConnectionPtr CDBConnect::getLiveConnect()
{
	_ConnectionPtr m_pConnection;
	_bstr_t strDSN("DSN=");
	strDSN+=(LPCTSTR) CSimPty::DSN_LIVE;
	CString msg;

	try{
//		msg.Format("Parameters: DSN=%s, User=%s, Pwd=%s",CSimPty::DSN_LIVE,CSimPty::DB_LIVEUSR,CSimPty::DB_LIVEPWD);
//		CLogger::writeLog(CLogger::DBG,"CDBConnect","getLiveConnect",msg);
		m_pConnection.CreateInstance(__uuidof(Connection));
		m_pConnection->Open(strDSN,(LPCTSTR) CSimPty::DB_LIVEUSR,(LPCTSTR) CSimPty::DB_LIVEPWD,0);

		CLogger::writeLog(CLogger::DBG,"CDBConnect","getLiveConnect","Established connection to "+CSimPty::DSN_LIVE);
		return m_pConnection;
	}
	catch(_com_error e)
	{
		msg.Format("Unable to connect to %s: %s",CSimPty::DSN_LIVE, e.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CDBConnect","getLiveConnect",msg);
		msg.Format("Live DB Connection Failed: %s", e.ErrorMessage());
//		AfxMessageBox(msg);
		return NULL;
	}
}//end getLiveConnect

_ConnectionPtr CDBConnect::getHistConnect()
{
	_ConnectionPtr m_pConnection;
	CString msg;
	_bstr_t strDSN("DSN=");	
	try{
		strDSN+=(LPCTSTR) CSimPty::DSN_HIST;		
		m_pConnection.CreateInstance(__uuidof(Connection)); 
		m_pConnection->Open(strDSN,(LPCTSTR) CSimPty::DB_HISTUSR,(LPCTSTR) CSimPty::DB_HISTPWD,0);
		
		CLogger::writeLog(CLogger::DBG,"CDBConnect","getHistConnect","Established connection to "+CSimPty::DSN_HIST);
		return m_pConnection;
	}
	catch(_com_error e)
	{
		msg.Format("Unable to connect to %s: %s",CSimPty::DSN_HIST, e.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CDBConnect","getHistConnect",msg);
		msg.Format("Hist DB Connection Failed: %s", e.ErrorMessage());
//		AfxMessageBox(msg);
		return NULL;
	}
}//getHistConnect

void CDBConnect::endLiveConnect(_ConnectionPtr m_pConnection)
{
	CString msg;
	try{
		if(m_pConnection!=NULL) m_pConnection->Close();
		m_pConnection=NULL;
		CLogger::writeLog(CLogger::TEST,"CDBConnect","endLiveConnect","End connection to "+CSimPty::DSN_LIVE);
	}
	catch(_com_error e)
	{
		m_pConnection=NULL;
		msg.Format("Unable to end connection to %s: %s",CSimPty::DSN_LIVE, e.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CDBConnect","endLiveConnect",msg);
//		throw;
	}
}

void CDBConnect::endHistConnect(_ConnectionPtr m_pConnection)
{
	CString msg;
	try{
		if(m_pConnection!=NULL) m_pConnection->Close();
		m_pConnection=NULL;
		CLogger::writeLog(CLogger::TEST,"CDBConnect","endHistConnect","End connection to "+CSimPty::DSN_HIST);
	}
	catch(_com_error e)
	{
		m_pConnection=NULL;
		msg.Format("Unable to end connection to %s: %s",CSimPty::DSN_HIST, e.ErrorMessage());
		CLogger::writeLog(CLogger::ERR,"CDBConnect","endHistConnect",msg);
//		throw;
	}
}
