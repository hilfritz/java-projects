// FunctionControl.cpp: implementation of the CFunctionControl class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"

#include "iw.h"
#include "MainFrm.h"
#include "FunctionControl.h"
#include "Crypto.h"
#include "IWErrorLog.h"
#include "StringUtil.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

static CIWErrorLog Log;
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CFunctionControl::CFunctionControl()
{
	iDataSource = 0;	//by default
	sUserID = "";
}

CFunctionControl::~CFunctionControl()
{
}

CString CFunctionControl::GetUserProfileID(CString sUserID)
{
	CString sProfileID = "";

	GetData();
	int i, iSize = aUserList.GetSize();

	for (i = 0; i < iSize; i++) {
		if (sUserID == aUserList[i].sUSER_ID) {
			sProfileID = aUserList[i].sPROFILE_ID;
			break;
		}
	}

	return sProfileID;
}

CString CFunctionControl::GetUserProfileDesc(CString sUserID)
{
	CString sProfileDesc = "";
	CString sProfileID = GetUserProfileID(sUserID);

	int i, iSize = aProfileList.GetSize();

	for (i = 0; i < iSize; i++) {
		if (sProfileID == aProfileList[i].sPROFILE_ID) {
			sProfileDesc = aProfileList[i].sPROFILE_DESC;
			break;
		}
	}

	return sProfileDesc;
}

BOOL CFunctionControl::IsFunctionValid_User(CString sUserID, CString sFunctionID)
{
	CString sProfileID = GetUserProfileID(sUserID);
	return IsFunctionValid_Profile(sProfileID, sFunctionID);
}

BOOL CFunctionControl::IsFunctionValid_Profile(CString sProfileID, CString sFunctionID)
{
	BOOL bRet = FALSE;

	GetData();
	int i, j, iSize, iFunctionNumber;

	if (sProfileID.GetLength() > 0) {
		iSize = aProfileList.GetSize();
		for (i = 0; i < iSize; i++) {
			if (sProfileID == aProfileList[i].sPROFILE_ID) {
				iFunctionNumber = aProfileList[i].iItemCount;
				for (j = 0; j < iFunctionNumber; j++) {
					if (sFunctionID == aProfileList[i].aFUNC_LIST[j].sFUNC_ID) {
						bRet = TRUE;
						break;
					}
				}
				break;
			}
		}
	}
	return bRet;
}

BOOL CFunctionControl::IsTrainingMode_Profile(CString sProfileID)
{
	BOOL bRet = FALSE;
	CIWApp *pApp = (CIWApp *) AfxGetApp();

    CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	int i, iSize = pFrame->m_Globe.aProfileList.GetSize();

	if (sProfileID.GetLength() > 0) {
		for (i = 0; i < iSize; i++) {
			if (sProfileID == pFrame->m_Globe.aProfileList[i].sPROFILE_ID) {
				if (pFrame->m_Globe.aProfileList[i].rTRAINING_FLAG == 1) bRet = TRUE;
				break;
			}
		}
	}

	return bRet;
}

BOOL CFunctionControl::IsZoneBased_Profile(CString sProfileID)
{
	BOOL bRet = FALSE;

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	int i, iSize = pFrame->m_Globe.aProfileList.GetSize();

	if (sProfileID.GetLength() > 0) {
		for (i = 0; i < iSize; i++) {
			if (sProfileID == pFrame->m_Globe.aProfileList[i].sPROFILE_ID) {
				if (pFrame->m_Globe.aProfileList[i].rZONE_BASED == 1) bRet = TRUE;
				break;
			}
		}
	}

	return bRet;
}

BOOL CFunctionControl::IsFunctionValid(CString sFunctionID)
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sUserID = "";

	if (iDataSource == 0) sUserID = pFrame->m_Globe.sCurrentUserID;
	if (iDataSource == 1) sUserID = this->sUserID;
	//Log.Trace("CFunctionControl::IsFunctionValid()", "data source = " + StringUtil::toString(iDataSource) + "; userId = " + sUserID + "; function = " + sFunctionID);

	return IsFunctionValid_User(sUserID, sFunctionID);
}

BOOL CFunctionControl::IsTrainingMode()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString sUserID = pFrame->m_Globe.sCurrentUserID;
	CString sProfileID = GetUserProfileID(sUserID);
	return IsTrainingMode_Profile(sProfileID);
}

BOOL CFunctionControl::IsZoneBased()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	CString sUserID = pFrame->m_Globe.sCurrentUserID;
	CString sProfileID = GetUserProfileID(sUserID);
	return IsZoneBased_Profile(sProfileID);
}

BOOL CFunctionControl::IsZoneMatched(int nZoneID)
{
	CIWErrorLog log;
	//log.Trace("CFunctionControl::IsZoneMatch() starts", "Zone = " + StringUtil::toString(nZoneID));
	BOOL bRet = TRUE;

	if ((IsZoneBased() == TRUE) && (abs(nZoneID) != CONTROL_ROOM)) {
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

		int iSelectedZoneNum = pFrame->m_Globe.stInitZone.iTotalItems;

		bRet = FALSE;
		if (iSelectedZoneNum > 0) {
			CArray <int,int> aZoneList;
			int i, j, iZoneID, iSize = pFrame->m_Globe.aZoneCoverageList.GetSize();
			for (i = 0; i < iSelectedZoneNum; i++) {
				iZoneID = atoi(pFrame->m_Globe.stInitZone.sZoneID[i]);
				aZoneList.Add(iZoneID);
				for (j = 0; j < iSize; j++) {
					if (pFrame->m_Globe.aZoneCoverageList[j].rCOVERING_ZONE == iZoneID) {
						aZoneList.Add(pFrame->m_Globe.aZoneCoverageList[j].rCOVERED_ZONE);
					}
				}
			}

			iSize = aZoneList.GetSize();
			for (i = 0; i < iSize; i++) {
				if (nZoneID == aZoneList[i]) {
					bRet = TRUE;
					break;
				}
			}
		}
	}

	log.Trace("CFunctionControl::IsZoneMatch() ends", bRet?"true":"false");
	return bRet;
}

BOOL CFunctionControl::IsPasswordMatched(CString sUserID, CString sPassword)
{
	BOOL bRet = FALSE;

	GetData();
	int i, iSize = aUserList.GetSize();
	for (i = 0; i < iSize; i++) {
		if (aUserList[i].sUSER_ID == sUserID) {
			CCrypto m_Crypto;
			CString sDecryptedPwd = aUserList[i].sPASSWORD;
			m_Crypto.pData = &sDecryptedPwd;
			CString sRetStr = m_Crypto.DecryptStr();
			if (sRetStr != "OK") {
				IWErrorMsgDlg ErrorDlg;
				ErrorDlg.m_sTitle = "Function Control";
				ErrorDlg.m_sMsg = "Password decrypt failed !\n" + sRetStr;
				ErrorDlg.DoModal();
			}
			else {
				if (sPassword == sDecryptedPwd) bRet = TRUE;
			}
			break;
		}
	}

	return bRet;
}

CString CFunctionControl::GetUserTitle()
{
	if ((IsFunctionValid("CTRL_EMAS_VMS") == TRUE) &&
		(IsFunctionValid("CONFIG_PP") == TRUE) &&
		(IsFunctionValid("CTRL_GLIDE_SIGNAL") == TRUE)) return "DO";


	if ((IsFunctionValid("CTRL_EMAS_VMS") == TRUE) &&
		(IsFunctionValid("CONFIG_PP") == FALSE) &&
		(IsFunctionValid("CTRL_GLIDE_SIGNAL") == FALSE) ) return "OPER(0)";

	if ((IsFunctionValid("CTRL_EMAS_VMS") == TRUE) &&
		(IsFunctionValid("CONFIG_PP") == FALSE) &&
		(IsFunctionValid("CTRL_GLIDE_SIGNAL") == TRUE) ) return "OPER(1)";
	
    if ((IsFunctionValid("MANAGE_TECH_ALARM") == TRUE) &&
		(IsFunctionValid("CONFIG_PP") == FALSE) &&
		(IsZoneBased() == FALSE)) return "FC";
         // 01/11/2005
		//(IsFunctionValid("CTRL_EMAS_VMS") == FALSE)) return "FC";

	return "Unknown";
}

void CFunctionControl::GetData()
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	if (iDataSource == 0) {
		aUserList.Copy(pFrame->m_Globe.aUserList);
		aFunctionList.Copy(pFrame->m_Globe.aFunctionList);
		aProfileList.Copy(pFrame->m_Globe.aProfileList);
	}

	if (iDataSource == 1) {
		aUserList.Copy(pApp->aUserList);
		aFunctionList.Copy(pApp->aFunctionList);
		aProfileList.Copy(pApp->aProfileList);
	}
}

CString CFunctionControl::GetUserControlMode(CString sUserID)
{
	CString sControlMode = "";
	CString sProfileID = GetUserProfileID(sUserID);

	int i, iSize = aProfileList.GetSize();
	//Log.Trace ("CFunctionControl::GetUserControlMode()", "Profile list size = "  + StringUtil::toString(iSize));

	for (i = 0; i < iSize; i++) {
		if (sProfileID.CompareNoCase(aProfileList[i].sPROFILE_ID) == 0)  {
			sControlMode = aProfileList[i].sCONTROL_MODE;
			break;
		}
	}

	return sControlMode;
}

BOOL CFunctionControl::IsPCMModeUser(CString sUserID)
{
	BOOL bRet = FALSE;
	if (GetUserControlMode(sUserID).CompareNoCase("BOTH") == 0) bRet = TRUE;
	if (GetUserControlMode(sUserID).CompareNoCase("PCM") == 0) bRet = TRUE;
	Log.Trace("CFunctionControl::IsPCMModeUser()", sUserID + "\'s mode is" + GetUserControlMode(sUserID) );
	return bRet;
}

BOOL CFunctionControl::IsFCMModeUser(CString sUserID)
{
	BOOL bRet = FALSE;
	if (GetUserControlMode(sUserID).CompareNoCase("BOTH") == 0) bRet = TRUE;
	if (GetUserControlMode(sUserID).CompareNoCase("FCM") == 0) bRet = TRUE;
	Log.Trace("CFunctionControl::IsFCMModeUser()", sUserID + "\'s mode is" + GetUserControlMode(sUserID) );
	return bRet;
}

