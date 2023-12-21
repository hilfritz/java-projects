// OIExtPartner.h: interface for the COIExtPartner class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIEXTPARTNER_H__23E9DB10_3414_41D9_8984_80CDE61ACD75__INCLUDED_)
#define AFX_OIEXTPARTNER_H__23E9DB10_3414_41D9_8984_80CDE61ACD75__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000


#include "CorbaIwClient.h"


class COIExtPartner  
{
public:
	COIExtPartner();
	virtual ~COIExtPartner();

	CCorbaIwClient *pCorbaClient;

	BOOL GetConfig_Recipients(LPVOID pDataList);
	BOOL GetConfig_RecipientGroups(LPVOID pDataList);
	BOOL GetConfig_RGMappings(LPVOID pDataList);

	/*
	BOOL Add_Recipient(in string userid, in RecipientStruct recp);
	BOOL Modify_Recipient(in string userid, in RecipientStruct recp);
	BOOL Delete_Recipient(in string userid, in string recp_name);
	BOOL Add_RecipientGroup(in string userid, in RecipientGroupStruct rg);
	BOOL Delete_RecipientGroup(in string userid, in string grp_id);
	BOOL UpdateList_RGMapping(in string userid, in RGMappingStructSeq rg_lst);
	*/
};

#endif // !defined(AFX_OIEXTPARTNER_H__23E9DB10_3414_41D9_8984_80CDE61ACD75__INCLUDED_)
