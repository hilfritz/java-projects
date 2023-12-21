// OIVmsLibConfig.h: interface for the COIVmsLibConfig class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIVMSLIBCONFIG_H__6783713E_559B_4A29_825E_D902DF13458D__INCLUDED_)
#define AFX_OIVMSLIBCONFIG_H__6783713E_559B_4A29_825E_D902DF13458D__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

class COIVmsLibConfig 
{
public:

	COIVmsLibConfig();
	virtual ~COIVmsLibConfig();

	CCorbaIwClient *pCorbaClient;

	BOOL GetEway_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList);	//041101
	BOOL GetEac_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList);	//041101
	BOOL GetPgs_Config_VMS_Lib(CString sCurrentUserID, LPVOID pDataList);	//041101
	BOOL GetConfig_Eway(LPVOID pDataList);
	BOOL GetConfig_VmsMsgCate(LPVOID pDataList);
	BOOL GetConfig_EwayVmsCate(short eway_code, LPVOID pDataList);

	BOOL Add_VMSCategory(CString sCurrentUserID, CString sCategory_Name, LPVOID lCatagory_Label);
	BOOL Delete_VMSCategory(CString sCurrentUserID, long lCatagory_Label);
	BOOL Rename_VMSCategory(CString userid, long cate_lbl, CString cate_name);

	//EMAS VMS
	static UINT Get_TIDLibrary(LPVOID pParam);
	static UINT Get_TMDLibrary(LPVOID pParam);
	static UINT Get_TEDLibrary(LPVOID pParam);
	static UINT Get_TTDLibrary(LPVOID pParam);
	static UINT Get_SVMSLibrary(LPVOID pParam);
	static UINT Get_BVMSLibrary(LPVOID pParam);
	static UINT Get_TSDLibrary(LPVOID pParam);       //WangDa added for WVT version
	static UINT Get_EVMSLibrary(LPVOID pParam);       //WangDa added for WVT version
	static UINT Get_TIPLibrary(LPVOID pParam);
	static UINT Get_TEPLibrary(LPVOID pParam);
	static UINT Get_TTPLibrary(LPVOID pParam);
	static UINT Get_STColoredAVMSLibrary(LPVOID pParam);
	static UINT Get_STColoredEVMSLibrary(LPVOID pParam);
	
	//EA VMS
	static UINT Get_RVMSLibrary(LPVOID pParam);
	static UINT Get_CVMSLibrary(LPVOID pParam);	
	static UINT Get_VMS1Library(LPVOID pParam);
	static UINT Get_VMS2Library(LPVOID pParam);

	//EMAS VMS
	static UINT UpdateList_TIDLibrary(LPVOID pParam);
	static UINT UpdateList_TMDLibrary(LPVOID pParam);
	static UINT UpdateList_TEDLibrary(LPVOID pParam);
	static UINT UpdateList_TTDLibrary(LPVOID pParam);	
	static UINT UpdateList_SVMSLibrary(LPVOID pParam);
	static UINT UpdateList_SVMSColorLibrary(LPVOID pParam);
	static UINT UpdateList_BVMSLibrary(LPVOID pParam);
	static UINT UpdateList_EVMSLibrary(LPVOID pParam);     //WangDa added for WVT version
	static UINT UpdateList_EVMSColorLibrary(LPVOID pParam);
	static UINT UpdateList_TSDLibrary(LPVOID pParam);		//WangDa added for WVT version
	static UINT UpdateList_TIPLibrary(LPVOID pParam);
	static UINT UpdateList_TEPLibrary(LPVOID pParam);
	static UINT UpdateList_TTPLibrary(LPVOID pParam);

	//EA VMS
	static UINT UpdateList_RVMSLibrary(LPVOID pParam);
	static UINT UpdateList_CVMSLibrary(LPVOID pParam);
	static UINT UpdateList_VMS1Library(LPVOID pParam);
	static UINT UpdateList_VMS2Library(LPVOID pParam);

	BOOL Import_VMSLibrary(CString userid, LPVOID pDataList);
	static UINT Export_VMSLibrary(LPVOID pParam);

	BOOL Evn_UpdateVmsCate(itransport::VMSMsgCateStructSeq _cate);
	CIWErrorLog log;
};


#endif // !defined(AFX_OIVMSLIBCONFIG_H__6783713E_559B_4A29_825E_D902DF13458D__INCLUDED_)
