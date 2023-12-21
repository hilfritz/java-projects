// EquipmentControlUtil.cpp: implementation of the EquipmentControlUtil class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EquipmentControlUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CMap<CString, LPCSTR, int, int> toggleDurationMap;

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

EquipmentControlUtil::EquipmentControlUtil()
{
	toggleDurationMap.RemoveAll();
	toggleDurationMap.SetAt("TIP", 2);
	toggleDurationMap.SetAt("TEP", 2);
	toggleDurationMap.SetAt("TTP", 2);
	toggleDurationMap.SetAt("TSP", 2);
	toggleDurationMap.SetAt("TIC", 2);
	toggleDurationMap.SetAt("SGTVMS", 3);
}

EquipmentControlUtil::~EquipmentControlUtil()
{

}

/** 
 * @brief Parse sCommand -> equipId, ctrlType and replyCode
 * @example "RVMS_501001|DISP_TXT_MSG|0" -> "RVMS_501001", "DISP_TXT_MSG", 0
 * 
 * @param sCommand
 * @param equipId
 * @param ctrlType
 * @param replyCode
 */
void EquipmentControlUtil::ParseCommandReply(CString sCommand, CString& equipId, CString& ctrlType, int& replyCode)
{
	//Get equipment id
	int nPos = sCommand.Find('|');
	equipId = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Get control type
	nPos = sCommand.Find('|');
	ctrlType = sCommand.Left(nPos);
	sCommand = sCommand.Right(sCommand.GetLength()-nPos-1);

	//Get reply code
	replyCode = atoi(sCommand);
}

bool EquipmentControlUtil::IsToggleDurationApplicable(CString eqtType)
{
	int duration;
	if(toggleDurationMap.Lookup(eqtType, duration))
	{
		return true;
	}
	else
	{
		return false;
	}
}

short EquipmentControlUtil::GetToggleDuration(CString eqtType)
{
	int duration(0);
	toggleDurationMap.Lookup(eqtType, duration);
	return duration;
}

bool EquipmentControlUtil::SetToggleDuration(CString eqtType, short duration)
{
	if(IsToggleDurationApplicable(eqtType))
	{
		toggleDurationMap[eqtType] = duration;
		return true;
	}
	else
	{
		return false;
	}
}
