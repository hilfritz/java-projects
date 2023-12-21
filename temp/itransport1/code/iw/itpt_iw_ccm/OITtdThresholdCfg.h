// OITtdThresholdCfg.h: interface for the COITtdThresholdCfg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OITTDTHRESHOLDCFG_H__3CC5AD30_0C5F_43CE_AE7C_FA5A835492DC__INCLUDED_)
#define AFX_OITTDTHRESHOLDCFG_H__3CC5AD30_0C5F_43CE_AE7C_FA5A835492DC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"
#include "GlobeVar.h"


class COITtdThresholdCfg  
{
public:
	COITtdThresholdCfg();
	virtual ~COITtdThresholdCfg();

	CCorbaIwClient *pCorbaClient;

	BOOL GetConfig_TTDThreshold(LPVOID pDataList);
	BOOL Get_TTDThreshold(CString eqt_id, LPVOID pData);
	BOOL Modify_TTDThreshold(CString userid, CString eqt_id, LPVOID pData);
	//added ver 6.29 by H.B.
	BOOL GetFactor_TTDThreshold(float &upper_limit, float &lower_limit);
};

#endif // !defined(AFX_OITTDTHRESHOLDCFG_H__3CC5AD30_0C5F_43CE_AE7C_FA5A835492DC__INCLUDED_)
