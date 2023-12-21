// OIDataBackup.h: interface for the COIDataBackup class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIDATABACKUP_H__E1743A4C_AC24_4982_BDE6_5502C74DF2F2__INCLUDED_)
#define AFX_OIDATABACKUP_H__E1743A4C_AC24_4982_BDE6_5502C74DF2F2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "GlobeVar.h"
#include "CorbaIwClient.h"


class COIDataBackup  
{
public:
	COIDataBackup();
	virtual ~COIDataBackup();

	CCorbaIwClient *pCorbaClient;

	// Configuration: Map 
	BOOL GetConfig_EmasEquipMapping(LPVOID pDataList);
	BOOL GetConfig_Zone(LPVOID pDataList);
	BOOL GetConfig_ZoneCoverage(LPVOID pDataList);
	BOOL GetConfig_GlideRegion(LPVOID pDataList);
	BOOL GetConfig_SaDetMapping(LPVOID pDataList);
	BOOL GetConfig_FireAreaPlanMapping(LPVOID pDataList);

	// Configuration: FAX Template
	BOOL Get_FaxTempl(CString sType, LPVOID pDataList);
};

#endif // !defined(AFX_OIDATABACKUP_H__E1743A4C_AC24_4982_BDE6_5502C74DF2F2__INCLUDED_)
