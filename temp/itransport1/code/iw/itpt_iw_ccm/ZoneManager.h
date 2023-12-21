// ZoneManager.h: interface for the ZoneManager class.
// Copyright Steria Asia Pte Ltd 2010
// Author Dinh Khac Thanh
// Note: The ZoneManager class is created in an effort to refactor the 
// old code base, which hard coded number of zone, to minimize the change required
// when the zone configuration changes. 
// 
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_ZONEMANAGER_H__5CF2BABC_ACFD_4418_8471_0287F0430B7B__INCLUDED_)
#define AFX_ZONEMANAGER_H__5CF2BABC_ACFD_4418_8471_0287F0430B7B__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

//8 zones + tunnel zone + FCT zone + WVT + SGT = 12 zones
#define NoOfZone 20					//Zhenbiao updated for rezoning 
#define TUNNEL_ZONE 0
#define CONTROL_ROOM 99
#define FCT_ZONE 81 
#define WVT_ZONE 82
#define SGT_ZONE 83					//Zhenbiao added for SGT version 2014-05-28
#define KPE_ZONE 10
#define MCE_ZONE 20					//WangDa added for MCE version
#define EAC_50	 50
#define EAC_51	 51
#define EAC_52	 52
#define EAC_53	 53
#define EAC_54	 54
#define EAC_55	 55
#define EAC_56	 56
#define EAC_57	 57
#define EAC_58	 58
#define EAC_59	 59
#define NUM_NORMAL_ZONE 6

enum { ZONE_FREE, ZONE_OCCUPIED, ZONE_SELECTED };

class ZoneManager  
{
public:
	ZoneManager();
	virtual ~ZoneManager();
	void MapZoneButtonList(CButton* buttonList[], int noOfButton);
	CButton* GetZoneButton(int buttonNo);
	static CString GetZoneDesc(int nZoneId);
	static int PreProcessZone(int nZoneId);
	static int GetZoneId(CString zoneDesc);
private:
	CButton* m_zoneButtonList[NoOfZone];
};

#endif // !defined(AFX_ZONEMANAGER_H__5CF2BABC_ACFD_4418_8471_0287F0430B7B__INCLUDED_)
