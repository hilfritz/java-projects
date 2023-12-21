// GlideHandling.h: interface for the CGlideHandling class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_GLIDEHANDLING_H__81D37412_BFA2_478D_BD4B_55A308D013FC__INCLUDED_)
#define AFX_GLIDEHANDLING_H__81D37412_BFA2_478D_BD4B_55A308D013FC__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

struct  CCM_SitePlan_Status {

    short SITE_ID;
    short SPLIT_PLAN_NO;
    short OFFSET_PLAN_NO;
    short LINK_PLAN_NO;
    short CYCLE_TIME;
    short CTL_MODE;
    short SP_LOCKED;
    short OP_LOCKED;
    short SS_LOCKS;
};


class CIWApp;
class CGlideHandling  
{
public:
	CGlideHandling();
	virtual ~CGlideHandling();
public:

   CString GetControlBoxNo(CString site_id);

   struct CCM_GlideSiteStruct {
			long NODE_ID;
			long SITE_ID;
			long CTRLBOX_ID;
			BYTE ZONE_ID;
		};

	void Handle_GlideSitePlanStatus(long site_id,CCM_SitePlan_Status &ccm_site_plan);
	void GetConfig_GlideSite();
	CString GetZoneIDBySiteID(long);
	BYTE GetZoneIDByControllerBoxID(long ctrl_boxID);

	CIWApp *pApp;
	CCorbaIwClient *pCorbaClient;
	
	CArray<CCM_GlideSiteStruct,CCM_GlideSiteStruct>CCM_GlideBuffer;

	/*ver 6.31 - Glide PP : a new Glide Predefined Plan - Action list*/
	void GetGlideActionList(CString strRegName); 
	void GetGlideCmdList(CString strActid); 
	CArray<CString, CString> GlideActionList;
	CArray<CString, CString> GlideCmdList; 
	//////////////////////////////////////////////////////////////////
};

#endif // !defined(AFX_GLIDEHANDLING_H__81D37412_BFA2_478D_BD4B_55A308D013FC__INCLUDED_)
