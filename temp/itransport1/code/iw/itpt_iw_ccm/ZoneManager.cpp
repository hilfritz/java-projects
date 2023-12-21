// ZoneManager.cpp: implementation of the ZoneManager class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "ZoneManager.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

ZoneManager::ZoneManager()
{
	for (int i = 0; i < NoOfZone; ++i)
		m_zoneButtonList[i] = NULL;
}

ZoneManager::~ZoneManager()
{
}

void ZoneManager::MapZoneButtonList(CButton* buttonList[], int noOfButton)
{
	if (noOfButton > NoOfZone)
		noOfButton = NoOfZone;
	for (int i = 0; i < noOfButton; ++i)
		m_zoneButtonList[i] = buttonList[i];
}

CButton* ZoneManager::GetZoneButton(int buttonNo)
{
	if (buttonNo < NoOfZone)
		return m_zoneButtonList[buttonNo];
	else
		return NULL;
}

/*static*/
CString ZoneManager::GetZoneDesc(int nZoneId)
{
	if (nZoneId == TUNNEL_ZONE)
		return "CTE Tunnel";
	else if (nZoneId == CONTROL_ROOM)
		return "Control Room";
	else if (nZoneId == FCT_ZONE)
		return "FCT";
	else if (nZoneId == WVT_ZONE)//WangDa added for WVT version
		return "WVT";
	else if (nZoneId == SGT_ZONE)//Zhenbiao added for SGT version 2014-05-28
		return "SGT";
	else if (nZoneId == KPE_ZONE)
		return "KPE";
	else if (nZoneId <= NUM_NORMAL_ZONE)
		return "Zone " + StringUtil::toString(nZoneId);
	else if ((nZoneId <= NUM_NORMAL_ZONE + KPE_ZONE) && (nZoneId > KPE_ZONE)) //ir in KPE vicinity
		return "Zone " + StringUtil::toString(nZoneId - KPE_ZONE) + "(KPE)";
	else if (nZoneId == MCE_ZONE)			//WangDa added for MCE version
		return "MCE";
	else if ((nZoneId <= NUM_NORMAL_ZONE + MCE_ZONE) && (nZoneId > MCE_ZONE)) 
		return "Zone " + StringUtil::toString(nZoneId - MCE_ZONE) + "(MCE)";
	else if ((nZoneId <= EAC_59) && (nZoneId >= EAC_50))
		return "EAC " + StringUtil::toString(nZoneId);
	else
		return "Unknown Zone";
}

int ZoneManager::GetZoneId(CString zoneDesc)
{
	if (zoneDesc == "CTE Tunnel")
		return TUNNEL_ZONE;
	else if (zoneDesc == "Control Room")
		return CONTROL_ROOM;
	else if (zoneDesc == "FCT")
		return FCT_ZONE;
	else if (zoneDesc == "WVT")     //WangDa added for WVT version
		return WVT_ZONE;
	else if (zoneDesc == "SGT")     //Zhenbiao added for SGT version 2014-05-28
		return SGT_ZONE;
	else if (zoneDesc == "KPE")
		return KPE_ZONE;
	else if (zoneDesc.Left(4) == "Zone")
	{
		if (zoneDesc.Right(5) == "(KPE)" || zoneDesc.Right(5) == "(MCE)") { //"Zone x(KPE) || Zone x(MCE)"		//WangDa added for MCE version
			int nPos1 = zoneDesc.Find(" ");
			int nPos2 = zoneDesc.Find("(");
			if ((nPos1 != -1) && (nPos2 != -1)) {
				CString temp = zoneDesc.Mid(nPos1 + 1, nPos2 - nPos1 - 1);
				return atoi(temp);
			}
			else
				return -1;
		}
		else { //"Zone x"
			int nPos = zoneDesc.Find(" ");
			return atoi(zoneDesc.Right(zoneDesc.GetLength() - nPos - 1));
		}
	}
	else if (zoneDesc.Left(3) == "EAC")
	{
		int nPos = zoneDesc.Find(" ");
		return atoi(zoneDesc.Right(zoneDesc.GetLength() - nPos - 1));
	}
	else
		return -1;
}

/**
 * @brief Preprocess so nZoneId fits in [0..(NoOfZone-1)]
 *
 * @param nZoneId
 *
 * @return
 */
int ZoneManager::PreProcessZone(int zone_id)
{
	int tempZone = zone_id;
	if ((zone_id  > KPE_ZONE) && (zone_id < KPE_ZONE + NoOfZone -1))     //WangDa modified for WVT version
		tempZone = zone_id - KPE_ZONE;
	if ((zone_id  > MCE_ZONE) && (zone_id < MCE_ZONE + NoOfZone -1))     //WangDa added for MCE version
		tempZone = zone_id - MCE_ZONE;
	if ((zone_id > (EAC_50 - 1)) && (zone_id < (EAC_59 + 1)))
		tempZone = zone_id - 40;
	else if (zone_id == FCT_ZONE)
		tempZone = NoOfZone - 13;
	else if (zone_id == WVT_ZONE)
		tempZone = NoOfZone - 12;
	else if (zone_id == SGT_ZONE)											//Zhenbiao modified for SGT version 2014-05-28
		tempZone = NoOfZone - 11;
	return tempZone;
}
