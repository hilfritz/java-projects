// DBConnect.h: interface for the CDBConnect class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_DBCONNECT_H__5DF1E993_83AE_433F_896D_23C00DAF4DC6__INCLUDED_)
#define AFX_DBCONNECT_H__5DF1E993_83AE_433F_896D_23C00DAF4DC6__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

/**
 * <p>Title: CDBConnect/p>
 * <p>Description: Control class to do database connection and disconnection</p>
 * <p>Company: STEE(Info-Comm) Pte Ltd</p>
 * @author Wee Sim Ho
 * @version 5.0
 *
 *  Date			Version		 Author         Description
 * 20050109		5.0				Sim Ho		Initial version. Ready for Fault free
 */
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
class CDBConnect  
{
public:
	CDBConnect();
	virtual ~CDBConnect();
	static  _ConnectionPtr getLiveConnect(); //IMPORTANT - cannot pass in ptr for this method
	static  _ConnectionPtr getHistConnect(); //IMPORTANT - cannot pass in ptr for this method
	static void endLiveConnect(_ConnectionPtr ptr);
	static void endHistConnect(_ConnectionPtr ptr);
	//Tablenames
	static const CString TB_REPLICAT;
	static const CString TB_REPSCEN;
	static const CString TB_REPEXP;
	static const CString TB_SECTSTA;
	static const CString TB_PATHSTA;
	static const CString TB_DETECMEA;
	static const CString TB_PATHDEF;
	static const CString TB_PATHSECT;
	static const CString TB_SYSSTA;
	static const CString TB_HIST_LINKDATA;
	static const CString TB_HIST_IR;
	static const CString TB_GISCARRIAGEWAY;
	static const CString TB_SDELAYERS;
	static const CString TB_VEHTYPES;
	static const CString TB_REGION;
	static const CString TB_SS_OFFSET_PLAN;
	static const CString TB_SITE_OFFSET_PLAN;
	static const CString TB_SS_LINK_PLAN;
	static const CString TB_SITE_SPLIT_PLAN;
	static const CString TB_SITE_PLAN_STATUS;
	static const CString TB_ERP_OSTN;
	static const CString TB_ERP_DAY_TYPE;
	static const CString TB_IR_TYPE;
	static const CString TB_IR_LOC_CODE;
	static const CString TB_IR_VISIBILITY;
	static const CString TB_IR_DIR;
	static const CString TB_EWAY_CONFIG;
	static const CString TB_ERP_RATE;
	static const CString TB_SIM_ERP_LOC;
	static const CString TB_SIM_ACTION_MAP;
	static const CString TB_SIM_ACTION_VALUE;
	static const CString TB_HIST_ACTIP;
	static const CString TB_LIVE_IR;
	static const CString TB_EWAYKMLINKMAP;
	static const CString TB_HOLIDAY;
	static const CString TB_SIM_MATRIXCURDATA;
	static const CString TB_SIM_MATRIXPROFILE;
	static const CString TB_EWAY_ENT_EXT_DESC;
	static const CString TB_KPE_LUS;
	static const CString TB_KPE_TID;
	static const CString TB_KPE_AVMS;
	static const CString TB_KPE_EVMS;
	static const CString TB_KPE_TVMS;
	static const CString TB_KPE_TFS;
	static const CString TB_KPE_VSL;
	static const CString TB_KPE_TLED;
	static const CString TB_KPE_BARRIER;
	static const CString TB_KPE_CODE_MAPPING;

};

#endif // !defined(AFX_DBCONNECT_H__5DF1E993_83AE_433F_896D_23C00DAF4DC6__INCLUDED_)
