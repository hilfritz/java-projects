// EquipIdParser.cpp: implementation of the EquipIdParser class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "EquipIdParser.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

EquipIdParser::EquipIdParser()
{

}

EquipIdParser::~EquipIdParser()
{

}

/*static*/
CString EquipIdParser::GetEaEquipType(CString equipId)
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return "";
	else {
		CString eqtClass = equipId.Left(underscore);
		return eqtClass;
	}
}

/*static*/
CString EquipIdParser::GetEmasEquipType(CString equipId)
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return "";
	else {
		CString eqtClass = equipId.Left(underscore).Mid(2, 3);
		eqtClass.MakeUpper();
		return eqtClass;
	}
}

/*static*/ CString EquipIdParser::GetPgsEquipType(CString equipId)
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return "";
	else {
		CString eqtClass;
		eqtClass = equipId.Left(underscore);
		eqtClass.MakeUpper();
		return eqtClass;
	}
}

CString EquipIdParser::GetItptEquipType(CString equipId)
{
	int underscore = equipId.Find('_',0);
	if (underscore == -1)
		return "";
	else {
		CString eqtClass;
		eqtClass = equipId.Left(underscore);
		return eqtClass;
	}
}

/** 
 * @brief Get equipment type from equipmentId for ST equipments
 * 
 * @param equipId
 * 
 * @return equipment type
 */
CString EquipIdParser::GetStEquipType(CString equipId)
	//Refer to FCT/WVT ICD Appendix C:
	//- Equipment ID will be in the format ZZZZ_XX_YYYYY, where
	//- ZZZZ represents the equipment type (may be 3 or 4 characters)
	//- XX represents the tunnel ID (valid value range is from 00 to 99; FCT is “00” / WVI: ”01”)
	//- YYYYY represents a number at ITPMS that uniquely identifies each equipment belonging to a particular equipment type.
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return "";
	else {
		CString eqtClass;
		eqtClass = equipId.Left(underscore);
		return eqtClass;
	}
}

CString EquipIdParser::GetStEquipLocation(CString equipId)
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return "";
	else {
		underscore = equipId.Find('_');
		if (underscore == -1)
			return "";
		else {
			CString eqtLoc;
			eqtLoc = equipId.Left(underscore);
			if (eqtLoc == "00")
				return "FCT";
			if (eqtLoc == "01")			//WangDa added for WVT version
				return "WVT";
			if (eqtLoc == "02")			//Zhenbiao added for SGT version
				return "SGT";
			return "";
		}
	}
}

bool EquipIdParser::IsEAVms(CString equipId)
{
	int underscore = equipId.Find('_');
	if (underscore == -1)
		return false;
	else {
		CString eqtClass;
		eqtClass = equipId.Left(underscore);
		eqtClass.MakeUpper();
		if ((eqtClass == "RVMS") ||
				(eqtClass == "CVMS") ||
				(eqtClass == "VMS1") ||
				(eqtClass == "VMS2"))
			return true;
		else
			return false;
	}
}
