// LocDbHandler.cpp: implementation of the CLocDbHandler class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "LocDbHandler.h"
#include "MainFrm.h"
#include "IWErrorMsgDlg.h"
#include "GlobeVar.h"
#include "IWErrorLog.h"

static CIWErrorLog Log;

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CLocDbHandler::CLocDbHandler()
{

}


CLocDbHandler::~CLocDbHandler()
{

}


// user profile
BOOL CLocDbHandler::Db_Add_IWUser(CGlobeVar::ST_IWUserConfig stIWUserConfig)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);
			
			IWUserRs.AddNew();
			IWUserRs.m_USER_ID = stIWUserConfig.sUSER_ID;
			IWUserRs.m_USER_NAME = stIWUserConfig.sUSER_NAME;
			IWUserRs.m_PASS_WORD = stIWUserConfig.sPASSWORD;
			IWUserRs.m_USER_DESC = stIWUserConfig.sUSER_DESC;
			IWUserRs.m_PROFILE_ID = stIWUserConfig.sPROFILE_ID;
			if (stIWUserConfig.lLAST_PWD_DATE <= 0) {
				CTime t(2003, 10, 1, 8, 0, 0);
				stIWUserConfig.lLAST_PWD_DATE = t.GetTime();
			}
			CTime t = stIWUserConfig.lLAST_PWD_DATE;
			IWUserRs.m_LAST_PWD_DATE = t.Format("%Y-%m-%d %H:%M:%S");
			IWUserRs.m_Blocked = stIWUserConfig.rBlocked;
			IWUserRs.Update();

			IWUserRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Modify_IWUser(CGlobeVar::ST_IWUserConfig stIWUserConfig)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);
			
			IWUserRs.MoveFirst();
			while (IWUserRs.IsEOF() != TRUE) IWUserRs.MoveNext();
			IWUserRs.MoveFirst();
			
			long i, iSize = IWUserRs.GetRecordCount();
			for (i = 0; i < iSize; i++) {
				if (IWUserRs.m_USER_ID == stIWUserConfig.sUSER_ID) {
					IWUserRs.Edit();
					IWUserRs.m_USER_ID = stIWUserConfig.sUSER_ID;
					IWUserRs.m_USER_NAME = stIWUserConfig.sUSER_NAME;
					IWUserRs.m_PASS_WORD = stIWUserConfig.sPASSWORD;
					IWUserRs.m_USER_DESC = stIWUserConfig.sUSER_DESC;
					IWUserRs.m_PROFILE_ID = stIWUserConfig.sPROFILE_ID;
					if (stIWUserConfig.lLAST_PWD_DATE <= 0) {
						CTime t(2003, 10, 1, 8, 0, 0);
						stIWUserConfig.lLAST_PWD_DATE = t.GetTime();
					}
					CTime t = stIWUserConfig.lLAST_PWD_DATE;
					IWUserRs.m_LAST_PWD_DATE = t.Format("%Y-%m-%d %H:%M:%S");
					IWUserRs.m_Blocked = stIWUserConfig.rBlocked;
					IWUserRs.Update();
					break;
				}
				else {
					IWUserRs.MoveNext();
				}
			}

			IWUserRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Delete_IWUser(CString sUserID)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);

			IWUserRs.MoveFirst();
			while (IWUserRs.IsEOF() != TRUE) IWUserRs.MoveNext();
			IWUserRs.MoveFirst();

			long i, iSize = IWUserRs.GetRecordCount();
			for (i = 0; i < iSize; i++) {
				if (IWUserRs.m_USER_ID == sUserID) {
					IWUserRs.Delete();
					break;
				}
				else {
					IWUserRs.MoveNext();
				}
			}
				
			IWUserRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Add_IWUserProfile(CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			// update User Profile Table
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);
			
			IWProfileRs.AddNew();
			IWProfileRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
			IWProfileRs.m_PROFILE_DESC = stIWUserProfileConfig.sPROFILE_DESC;
			IWProfileRs.m_ZONE_BASED = stIWUserProfileConfig.rZONE_BASED;
			IWProfileRs.m_TRAINING_FLAG = stIWUserProfileConfig.rTRAINING_FLAG;
			IWProfileRs.m_CONTROL_MODE = stIWUserProfileConfig.sCONTROL_MODE;
			IWProfileRs.Update();

			IWProfileRs.Close();
			
			// update Profile Function Mapping Table
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);
			
			int i, iSize = stIWUserProfileConfig.iItemCount;
			for (i = 0; i < iSize; i++) { 
				IWProfileFuncMapRs.AddNew();
				IWProfileFuncMapRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
				IWProfileFuncMapRs.m_FUNC_ID = stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_ID;
				IWProfileFuncMapRs.Update();
			}

			IWProfileFuncMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> or <IWUSER_PROFILE_FUNC_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Modify_IWUserProfile(CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			// update User Profile Table
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);
			
			IWProfileRs.MoveFirst();
			while (IWProfileRs.IsEOF() != TRUE) IWProfileRs.MoveNext();
			IWProfileRs.MoveFirst();
			
			long l, lSize = IWProfileRs.GetRecordCount();
			for (l = 0; l < lSize; l++) {
				if (IWProfileRs.m_PROFILE_ID == stIWUserProfileConfig.sPROFILE_ID) {
					IWProfileRs.Edit();
					IWProfileRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
					IWProfileRs.m_PROFILE_DESC = stIWUserProfileConfig.sPROFILE_DESC;
					IWProfileRs.m_ZONE_BASED = stIWUserProfileConfig.rZONE_BASED;
					IWProfileRs.m_TRAINING_FLAG = stIWUserProfileConfig.rTRAINING_FLAG;
					IWProfileRs.m_CONTROL_MODE = stIWUserProfileConfig.sCONTROL_MODE;
					IWProfileRs.Update();
					break;
				}
				else {
					IWProfileRs.MoveNext();
				}
			}

			IWProfileRs.Close();

			// update Profile Function Mapping Table
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);
			
			IWProfileFuncMapRs.MoveFirst();
			while (IWProfileFuncMapRs.IsEOF() != TRUE) IWProfileFuncMapRs.MoveNext();
			IWProfileFuncMapRs.MoveLast();

			lSize = IWProfileFuncMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileFuncMapRs.SetAbsolutePosition(l);
				if (IWProfileFuncMapRs.m_PROFILE_ID == stIWUserProfileConfig.sPROFILE_ID) {
					IWProfileFuncMapRs.Delete();
				}
			}

			int i, iSize = stIWUserProfileConfig.iItemCount;
			for (i = 0; i < iSize; i++) { 
				IWProfileFuncMapRs.AddNew();
				IWProfileFuncMapRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
				IWProfileFuncMapRs.m_FUNC_ID = stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_ID;
				IWProfileFuncMapRs.Update();
			}

			IWProfileFuncMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> or <IWUSER_PROFILE_FUNC_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Delete_IWUserProfile(CString sProfileID)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);

			IWProfileRs.MoveFirst();
			while (IWProfileRs.IsEOF() != TRUE) IWProfileRs.MoveNext();
			IWProfileRs.MoveFirst();

			long i, iSize = IWProfileRs.GetRecordCount();
			for (i = 0; i < iSize; i++) {
				if (IWProfileRs.m_PROFILE_ID == sProfileID) {
					IWProfileRs.Delete();
					break;
				}
				else {
					IWProfileRs.MoveNext();
				}
			}
				
			IWProfileRs.Close();

			// update Profile Function Mapping Table
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);
			
			IWProfileFuncMapRs.MoveFirst();
			while (IWProfileFuncMapRs.IsEOF() != TRUE) IWProfileFuncMapRs.MoveNext();
			IWProfileFuncMapRs.MoveLast();

			long l, lSize = IWProfileFuncMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileFuncMapRs.SetAbsolutePosition(l);
				if (IWProfileFuncMapRs.m_PROFILE_ID == sProfileID) {
					IWProfileFuncMapRs.Delete();
				}
			}

			IWProfileFuncMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Add_IWFunc(CGlobeVar::ST_IWFuncConfig stIWFuncConfig)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWFunc IWFuncRs(&m_db);
			IWFuncRs.Open(CRecordset::dynaset);
			
			IWFuncRs.AddNew();
			IWFuncRs.m_FUNC_ID = stIWFuncConfig.sFUNC_ID;
			IWFuncRs.m_FUNC_DESC = stIWFuncConfig.sFUNC_DESC;
			IWFuncRs.Update();

			IWFuncRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Db_Add_IWFunc(): Local DB <IWFUNC_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Clr_IWUser_Table()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			//clear IW User Info Table
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);

			while (IWUserRs.IsEOF() != TRUE) IWUserRs.MoveNext();

			long l, lSize;
			lSize = IWUserRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWUserRs.SetAbsolutePosition(l);
				IWUserRs.Delete();
			}
			IWUserRs.Close();
			m_db.Close();
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}

	return TRUE;
}


BOOL CLocDbHandler::Db_Clr_IWProfile_Table()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			//clear IW Profile Table
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);

			while (IWProfileRs.IsEOF() != TRUE) IWProfileRs.MoveNext();
						
			long l, lSize;
			lSize = IWProfileRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileRs.SetAbsolutePosition(l);
				IWProfileRs.Delete();
			}
			IWProfileRs.Close();
			m_db.Close();
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}

	return TRUE;
}


BOOL CLocDbHandler::Db_Clr_IWFunc_Table()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			//clear IW Function List Table
			CLocDbRsIWFunc IWFuncRs(&m_db);
			IWFuncRs.Open(CRecordset::dynaset);
						
			while (IWFuncRs.IsEOF() != TRUE) IWFuncRs.MoveNext();

			long l, lSize;
			lSize = IWFuncRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWFuncRs.SetAbsolutePosition(l);
				IWFuncRs.Delete();
			}
			IWFuncRs.Close();
			m_db.Close();
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Db_Clr_IWFunc_Table(): Local DB <IWFUNC_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}

	return TRUE;
}


BOOL CLocDbHandler::Db_Clr_IWProfile_Func_Map_Table()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			//clear IW Profile Function Mapping Table
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);
						
			while (IWProfileFuncMapRs.IsEOF() != TRUE) IWProfileFuncMapRs.MoveNext();

			long l, lSize;
			lSize = IWProfileFuncMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileFuncMapRs.SetAbsolutePosition(l);
				IWProfileFuncMapRs.Delete();
			}
			IWProfileFuncMapRs.Close();
			m_db.Close();
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_FUNC_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}

	return TRUE;
}


BOOL CLocDbHandler::Db_ReloadAllUserInfoTable()
{
	Db_Reload_All_IWUser();
	Db_Reload_All_IWFunc();
	Db_Reload_All_IWUserProfile();

	return TRUE;	
}


BOOL CLocDbHandler::Db_Reload_All_IWUser()
{
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);

			//delete all items
			while (IWUserRs.IsEOF() != TRUE) IWUserRs.MoveNext();
			long l, lSize;
			lSize = IWUserRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWUserRs.SetAbsolutePosition(l);
				IWUserRs.Delete();
			}

			// add new items
			CIWApp *pApp = (CIWApp*) AfxGetApp();
			CMainFrame *pFrame = (CMainFrame*) pApp->m_pMainWnd;
			int i, iSize = pFrame->m_Globe.aUserList.GetSize(); 
			for (i = 0; i < iSize; i++) {
				stIWUserConfig = pFrame->m_Globe.aUserList[i];

				IWUserRs.AddNew();
				IWUserRs.m_USER_ID = stIWUserConfig.sUSER_ID;
				IWUserRs.m_USER_NAME = stIWUserConfig.sUSER_NAME;
				IWUserRs.m_PASS_WORD = stIWUserConfig.sPASSWORD;
				IWUserRs.m_USER_DESC = stIWUserConfig.sUSER_DESC;
				IWUserRs.m_PROFILE_ID = stIWUserConfig.sPROFILE_ID;
				if (stIWUserConfig.lLAST_PWD_DATE <= 0) {
					CTime t(2003, 10, 1, 8, 0, 0);
					stIWUserConfig.lLAST_PWD_DATE = t.GetTime();
				}
				CTime t = stIWUserConfig.lLAST_PWD_DATE;
				IWUserRs.m_LAST_PWD_DATE = t.Format("%Y-%m-%d %H:%M:%S");
				IWUserRs.m_Blocked = stIWUserConfig.rBlocked;
				IWUserRs.Update();
			}

			IWUserRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_All_IWFunc()
{
	CGlobeVar::ST_IWFuncConfig stIWFuncConfig;

	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWFunc IWFuncRs(&m_db);
			IWFuncRs.Open(CRecordset::dynaset);

			//delete all items
			while (IWFuncRs.IsEOF() != TRUE) IWFuncRs.MoveNext();
			long l, lSize;
			lSize = IWFuncRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWFuncRs.SetAbsolutePosition(l);
				IWFuncRs.Delete();
			}

			//add new items
			CIWApp *pApp = (CIWApp *) AfxGetApp();
			CMainFrame *pFrame = (CMainFrame*) pApp->m_pMainWnd;
			int i, iSize = pFrame->m_Globe.aFunctionList.GetSize(); 

			for (i = 0; i < iSize; i++) {
				stIWFuncConfig = pFrame->m_Globe.aFunctionList[i];
			
				IWFuncRs.AddNew();
				IWFuncRs.m_FUNC_ID = stIWFuncConfig.sFUNC_ID;
				IWFuncRs.m_FUNC_DESC = stIWFuncConfig.sFUNC_DESC;
				IWFuncRs.Update();
			}

			IWFuncRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[1023];
		e->GetErrorMessage(szCause, 1023);
		CString sOutput = "Db_Reload_All_IWFunc(): Local DB <IWFUNC_CONFIG> Exception: ";
		sOutput += szCause;
		Log.Error("LocDbHandler", sOutput);
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_All_IWUserProfile()
{
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;

	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			// update User Profile Table
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);
			
			// update Profile Function Mapping Table
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);

			//delete all items
			while (IWProfileRs.IsEOF() != TRUE) IWProfileRs.MoveNext();
			long l, lSize;
			lSize = IWProfileRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileRs.SetAbsolutePosition(l);
				IWProfileRs.Delete();
			}

			while (IWProfileFuncMapRs.IsEOF() != TRUE) IWProfileFuncMapRs.MoveNext();
			lSize = IWProfileFuncMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IWProfileFuncMapRs.SetAbsolutePosition(l);
				IWProfileFuncMapRs.Delete();
			}

			//add new items
			CIWApp *pApp = (CIWApp *) AfxGetApp();
			CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;
			int i, j, jSize, iSize = pFrame->m_Globe.aProfileList.GetSize(); 
			for (i = 0; i < iSize; i++) {
				stIWUserProfileConfig = pFrame->m_Globe.aProfileList[i];
					
				IWProfileRs.AddNew();
				IWProfileRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
				IWProfileRs.m_PROFILE_DESC = stIWUserProfileConfig.sPROFILE_DESC;
				IWProfileRs.m_ZONE_BASED = stIWUserProfileConfig.rZONE_BASED;
				IWProfileRs.m_TRAINING_FLAG = stIWUserProfileConfig.rTRAINING_FLAG;
				IWProfileRs.m_CONTROL_MODE = stIWUserProfileConfig.sCONTROL_MODE;
				IWProfileRs.Update();
						
				jSize = stIWUserProfileConfig.iItemCount;
				for (j = 0; j < jSize; j++) { 
					IWProfileFuncMapRs.AddNew();
					IWProfileFuncMapRs.m_PROFILE_ID = stIWUserProfileConfig.sPROFILE_ID;
					IWProfileFuncMapRs.m_FUNC_ID = stIWUserProfileConfig.aFUNC_LIST[j].sFUNC_ID;
					IWProfileFuncMapRs.Update();
				}
			}

			IWProfileFuncMapRs.Close();
			IWProfileRs.Close();

			//close DB`
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> or <IWUSER_PROFILE_FUNC_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Read_IWUser(CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *aUserList)
{
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	COleDateTime date;

	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWUser IWUserRs(&m_db);
			IWUserRs.Open(CRecordset::dynaset);

			while (IWUserRs.IsEOF() != TRUE) IWUserRs.MoveNext();
			long l, lSize;
			lSize = IWUserRs.GetRecordCount();

			CIWApp *pApp = (CIWApp *) AfxGetApp(); 
			CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
			//pFrame->m_Globe.aUserList.RemoveAll(); 
			aUserList->RemoveAll();

			for (l = 1; l <= lSize; l++) { 
				IWUserRs.SetAbsolutePosition(l);
				stIWUserConfig.sUSER_ID = IWUserRs.m_USER_ID;
				stIWUserConfig.sUSER_NAME = IWUserRs.m_USER_NAME;
				stIWUserConfig.sPASSWORD = IWUserRs.m_PASS_WORD;
				stIWUserConfig.sUSER_DESC = IWUserRs.m_USER_DESC;
				stIWUserConfig.sPROFILE_ID = IWUserRs.m_PROFILE_ID;
				date.ParseDateTime(IWUserRs.m_LAST_PWD_DATE);
				if (date <= 0) {
					date.SetDateTime(2003, 10, 1, 8, 0, 0);	
				}
				CTime t(date.GetYear(), date.GetMonth(), date.GetDay(), date.GetHour(), date.GetMinute(), date.GetSecond());
				stIWUserConfig.lLAST_PWD_DATE = t.GetTime();
				stIWUserConfig.rBlocked = IWUserRs.m_Blocked;
				aUserList->Add(stIWUserConfig);
			}

			IWUserRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Read_IWUserProfile(CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> *aProfileList)
{
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;

	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWProfile IWProfileRs(&m_db);
			IWProfileRs.Open(CRecordset::dynaset);
			
			CLocDbRsIWProfileFuncMap IWProfileFuncMapRs(&m_db);
			IWProfileFuncMapRs.Open(CRecordset::dynaset);

			while (IWProfileRs.IsEOF() != TRUE) IWProfileRs.MoveNext();
			long l, lSize;
			lSize = IWProfileRs.GetRecordCount();

			while (IWProfileFuncMapRs.IsEOF() != TRUE) IWProfileFuncMapRs.MoveNext();
			long m, mSize;
			mSize = IWProfileFuncMapRs.GetRecordCount();

			CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

			aProfileList->RemoveAll(); 

			for (l = 1; l <= lSize ; l++) { 
				IWProfileRs.SetAbsolutePosition(l);
				stIWUserProfileConfig.sPROFILE_ID = IWProfileRs.m_PROFILE_ID;
				stIWUserProfileConfig.sPROFILE_DESC = IWProfileRs.m_PROFILE_DESC; 
				stIWUserProfileConfig.rZONE_BASED = IWProfileRs.m_ZONE_BASED;
				stIWUserProfileConfig.rTRAINING_FLAG = IWProfileRs.m_TRAINING_FLAG;
				stIWUserProfileConfig.sCONTROL_MODE = IWProfileRs.m_CONTROL_MODE;
				int k = 0;
				for (m = 1; m <= mSize; m++) {
					IWProfileFuncMapRs.SetAbsolutePosition(m);
					if (IWProfileFuncMapRs.m_PROFILE_ID == stIWUserProfileConfig.sPROFILE_ID) {
						stIWUserProfileConfig.aFUNC_LIST[k].sFUNC_ID = IWProfileFuncMapRs.m_FUNC_ID;
						stIWUserProfileConfig.aFUNC_LIST[k].sFUNC_DESC = "???";
						k++;
					}
				}
				stIWUserProfileConfig.iItemCount = k;
				//pFrame->m_Globe.aProfileList.Add(stIWUserProfileConfig);
				aProfileList->Add(stIWUserProfileConfig);
			}

			IWProfileRs.Close();

			//close DB`
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IWUSER_PROFILE_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Read_IWFunc(CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> *aFunctionList)
{
	CGlobeVar::ST_IWFuncConfig stIWFuncConfig;

	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIWFunc IWFuncRs(&m_db);
			IWFuncRs.Open(CRecordset::dynaset);

			while (IWFuncRs.IsEOF() != TRUE) IWFuncRs.MoveNext();
			long l, lSize;
			lSize = IWFuncRs.GetRecordCount();

			//CIWApp *pApp = (CIWApp *) AfxGetApp();
			//CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
			//pFrame->m_Globe.aFunctionList.RemoveAll(); 
			aFunctionList->RemoveAll(); 

			for (l = 1; l <= lSize; l++) {
				IWFuncRs.SetAbsolutePosition(l);
				stIWFuncConfig.sFUNC_ID = IWFuncRs.m_FUNC_ID;
				stIWFuncConfig.sFUNC_DESC = IWFuncRs.m_FUNC_DESC;
				//pFrame->m_Globe.aFunctionList.Add(stIWFuncConfig);
				aFunctionList->Add(stIWFuncConfig);
			}

			IWFuncRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Db_Read_IWFunc(): Local DB <IWFUNC_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


//Pictogram
BOOL CLocDbHandler::Db_Add_Pictogram(CGlobeVar::ST_PICTOGRAM stPICTOGRAM)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsPictogram PictogramRs(&m_db);
			PictogramRs.Open(CRecordset::dynaset);
			
			PictogramRs.AddNew();
			PictogramRs.m_CODE_ID = stPICTOGRAM.rID;
			PictogramRs.m_CODE_DESC = stPICTOGRAM.sDescription;
			PictogramRs.m_PIC_FILE_NAME = stPICTOGRAM.sFileName;
			PictogramRs.Update();

			PictogramRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <PIC_CODE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Modify_Pictogram(CGlobeVar::ST_PICTOGRAM stPICTOGRAM)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsPictogram PictogramRs(&m_db);
			PictogramRs.Open(CRecordset::dynaset);
			
			PictogramRs.MoveFirst();
			while (PictogramRs.IsEOF() != TRUE) PictogramRs.MoveNext();
			PictogramRs.MoveFirst();
			
			long i, iSize = PictogramRs.GetRecordCount();
			for (i = 0; i < iSize; i++) {
				if (PictogramRs.m_CODE_ID == stPICTOGRAM.rID) {
					PictogramRs.Edit();
					PictogramRs.m_CODE_ID = stPICTOGRAM.rID;
					PictogramRs.m_CODE_DESC = stPICTOGRAM.sDescription;
					PictogramRs.m_PIC_FILE_NAME = stPICTOGRAM.sFileName;
					PictogramRs.Update();
					break;
				}
				else {
					PictogramRs.MoveNext();
				}
			}

			PictogramRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <PIC_CODE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Delete_Pictogram(short rId)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM)) == FALSE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsPictogram PictogramRs(&m_db);
			PictogramRs.Open(CRecordset::dynaset);

			PictogramRs.MoveFirst();
			while (PictogramRs.IsEOF() != TRUE) PictogramRs.MoveNext();
			PictogramRs.MoveFirst();

			long i, iSize = PictogramRs.GetRecordCount();
			for (i = 0; i < iSize; i++) {
				if (PictogramRs.m_CODE_ID == rId) {
					PictogramRs.Delete();
					break;
				}
				else {
					PictogramRs.MoveNext();
				}
			}
				
			PictogramRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <PIC_CODE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_ReloadPictogram_Table()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsPictogram PictogramRs(&m_db);
			PictogramRs.Open(CRecordset::dynaset);

			while (PictogramRs.IsEOF() != TRUE) PictogramRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = PictogramRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				PictogramRs.SetAbsolutePosition(l);
				PictogramRs.Delete();
			}
			CIWApp *pApp = (CIWApp*)AfxGetApp();
			CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;			

			CGlobeVar::ST_PICTOGRAM stPICTOGRAM;

			int i, iSize = pFrame->m_Globe.aPictogramData.GetSize();
			for (i = 0; i < iSize; i++) {
				stPICTOGRAM = pFrame->m_Globe.aPictogramData[i];
				PictogramRs.AddNew();
				PictogramRs.m_CODE_ID = stPICTOGRAM.rID;
				PictogramRs.m_CODE_DESC = stPICTOGRAM.sDescription;
				PictogramRs.m_PIC_FILE_NAME = stPICTOGRAM.sFileName;
				PictogramRs.Update();
			}

			PictogramRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <PIC_CODE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


// VMS_MSG_CATEGORY
BOOL CLocDbHandler::Db_Reload_VMS_MSG_CATEGORY()
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsVmsCate VmsCateRs(&m_db);
			VmsCateRs.Open(CRecordset::dynaset);

			while (VmsCateRs.IsEOF() != TRUE) VmsCateRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = VmsCateRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				VmsCateRs.SetAbsolutePosition(l);
				VmsCateRs.Delete();
			}
			
			CIWApp *pApp = (CIWApp*)AfxGetApp();
			CMainFrame *pFrame = (CMainFrame *) pApp->m_pMainWnd;
			CGlobeVar::ST_VMSMsgCateStruct stCateList;

			int i, iSize = pFrame->m_Globe.aCateList.GetSize();
			for (i = 0; i < iSize; i++) {
				stCateList = pFrame->m_Globe.aCateList[i];
				VmsCateRs.AddNew();
				VmsCateRs.m_CATEGORY_LABEL = stCateList.lCATEGORY_LABEL;
				VmsCateRs.m_CATEGORY_NAME = stCateList.sCATEGORY_NAME;
				VmsCateRs.Update();
			}

			VmsCateRs.Close();

			//close DB
			m_db.Close();
			return TRUE;
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <VMS_MSG_CATEGORY> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_EMAS_EQUIP_MAPPING(CArray <CGlobeVar::ST_EmasEqtLinkMapping, CGlobeVar::ST_EmasEqtLinkMapping> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsEmasEptMap EmasEptMapRs(&m_db);
			EmasEptMapRs.Open(CRecordset::dynaset);

			while (EmasEptMapRs.IsEOF() != TRUE) EmasEptMapRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = EmasEptMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				EmasEptMapRs.SetAbsolutePosition(l);
				EmasEptMapRs.Delete();
			}
			
			CGlobeVar::ST_EmasEqtLinkMapping stTmp;

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				stTmp = aList->GetAt(i);
				EmasEptMapRs.AddNew();
				EmasEptMapRs.m_EQUIP_ID = stTmp.sEQT_ID;
				EmasEptMapRs.m_LINK_ID = stTmp.lLINK_ID;
				EmasEptMapRs.Update();
			}

			EmasEptMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <EMAS_EQUIP_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_EWAY_CONFIG(CArray <CGlobeVar::ST_EWayConfigStruct, CGlobeVar::ST_EWayConfigStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsEwayCfg EwayCfgRs(&m_db);
			EwayCfgRs.Open(CRecordset::dynaset);

			while (EwayCfgRs.IsEOF() != TRUE) EwayCfgRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = EwayCfgRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				EwayCfgRs.SetAbsolutePosition(l);
				EwayCfgRs.Delete();
			}
			
			CGlobeVar::ST_EWayConfigStruct stTmp;

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				stTmp = aList->GetAt(i);
				EwayCfgRs.AddNew();
				EwayCfgRs.m_EWAY_CODE = stTmp.EWAY_CODE;
				EwayCfgRs.m_EWAY_LAB = stTmp.sEWAY_LAB;
				EwayCfgRs.m_EWAY_SRP = stTmp.fEWAY_SRP;
				EwayCfgRs.m_EWAY_ERP = stTmp.fEWAY_ERP;
				EwayCfgRs.m_EWAY_DUP = stTmp.sEWAY_DUP;
				EwayCfgRs.m_EWAY_DDO = stTmp.sEWAY_DDO;
				EwayCfgRs.m_EWAY_IST = stTmp.EWAY_IST;
				EwayCfgRs.m_EWAY_NAME = stTmp.sEWAY_NAME;
				EwayCfgRs.Update();
			}

			EwayCfgRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <EWAY_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_PTZ_CAMERA_LOCKING(CArray <CString, CString> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsPtzCameraLock PtzCameraLockRs(&m_db);
			PtzCameraLockRs.Open(CRecordset::dynaset);

			while (PtzCameraLockRs.IsEOF() != TRUE) PtzCameraLockRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = PtzCameraLockRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				PtzCameraLockRs.SetAbsolutePosition(l);
				PtzCameraLockRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				PtzCameraLockRs.AddNew();
				PtzCameraLockRs.m_EQUIP_ID = aList->GetAt(i);
				PtzCameraLockRs.Update();
			}

			PtzCameraLockRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <PTZ_CAMERA_LOCKING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_REGION(CArray <CGlobeVar::ST_Region, CGlobeVar::ST_Region> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsRegion RegionRs(&m_db);
			RegionRs.Open(CRecordset::dynaset);

			while (RegionRs.IsEOF() != TRUE) RegionRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = RegionRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				RegionRs.SetAbsolutePosition(l);
				RegionRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				RegionRs.AddNew();
				RegionRs.m_SITE_ID = aList->GetAt(i).lSITE_ID;
				RegionRs.m_SS_NO = aList->GetAt(i).rSS_NO;
				RegionRs.m_REGION_NAME = aList->GetAt(i).sREGION_NAME;
				RegionRs.Update();
			}

			RegionRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <REGION> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_ZONE(CArray <CGlobeVar::ST_Zone, CGlobeVar::ST_Zone> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsZone ZoneRs(&m_db);
			ZoneRs.Open(CRecordset::dynaset);

			while (ZoneRs.IsEOF() != TRUE) ZoneRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = ZoneRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				ZoneRs.SetAbsolutePosition(l);
				ZoneRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				ZoneRs.AddNew();
				ZoneRs.m_ZONE_ID = aList->GetAt(i).rZONE_ID;
				ZoneRs.m_ZONE_DESC = aList->GetAt(i).sZONE_DESC;
				ZoneRs.Update();
			}

			ZoneRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <ZONE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_ZONE_COVERAGE(CArray <CGlobeVar::ST_ZoneCoverage, CGlobeVar::ST_ZoneCoverage> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsZoneCoverage ZoneCoverageRs(&m_db);
			ZoneCoverageRs.Open(CRecordset::dynaset);

			while (ZoneCoverageRs.IsEOF() != TRUE) ZoneCoverageRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = ZoneCoverageRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				ZoneCoverageRs.SetAbsolutePosition(l);
				ZoneCoverageRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				ZoneCoverageRs.AddNew();
				ZoneCoverageRs.m_COVERING_ZONE = aList->GetAt(i).rCOVERING_ZONE;
				ZoneCoverageRs.m_COVERED_ZONE = aList->GetAt(i).rCOVERED_ZONE;
				ZoneCoverageRs.Update();
			}

			ZoneCoverageRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <ZONE_COVERAGE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_RECIPIENTS(CArray <CGlobeVar::ST_Recipient, CGlobeVar::ST_Recipient> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsRecipient RecipientRs(&m_db);
			RecipientRs.Open(CRecordset::dynaset);

			while (RecipientRs.IsEOF() != TRUE) RecipientRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = RecipientRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				RecipientRs.SetAbsolutePosition(l);
				RecipientRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				RecipientRs.AddNew();
				RecipientRs.m_NAME = aList->GetAt(i).sNAME;
				RecipientRs.m_SALUTATION = aList->GetAt(i).sSALUTATION;
				RecipientRs.m_ORGANIZATION = aList->GetAt(i).sORGANIZATION;
				RecipientRs.m_PGR_NO = atol(aList->GetAt(i).sPGR_NO);
				RecipientRs.m_FAX_NO = atol(aList->GetAt(i).sFAX_NO);
				RecipientRs.m_PHONE_NO = aList->GetAt(i).sPHONE_NO;
				RecipientRs.m_HANDPHONE = aList->GetAt(i).sHANDPHONE;
				RecipientRs.m_DESIGNATION = aList->GetAt(i).sDESIGNATION;
				RecipientRs.Update();
			}

			RecipientRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <RECIPIENTS> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_RECIPIENT_GROUPS(CArray <CGlobeVar::ST_RecipientGroup, CGlobeVar::ST_RecipientGroup> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsRecipientGrp RecipientGrpRs(&m_db);
			RecipientGrpRs.Open(CRecordset::dynaset);

			while (RecipientGrpRs.IsEOF() != TRUE) RecipientGrpRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = RecipientGrpRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				RecipientGrpRs.SetAbsolutePosition(l);
				RecipientGrpRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				RecipientGrpRs.AddNew();
				RecipientGrpRs.m_GROUP_ID = aList->GetAt(i).sGROUP_ID;
				RecipientGrpRs.m_GROUP_DESC = aList->GetAt(i).sGROUP_DESC;
				RecipientGrpRs.Update();
			}

			RecipientGrpRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <RECIPIENT_GROUPS> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_RECIPIENT_GROUP_MAPPING(CArray <CGlobeVar::ST_RGMapping, CGlobeVar::ST_RGMapping> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsRecipientGrpMap RecipientGrpMapRs(&m_db);
			RecipientGrpMapRs.Open(CRecordset::dynaset);

			while (RecipientGrpMapRs.IsEOF() != TRUE) RecipientGrpMapRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = RecipientGrpMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				RecipientGrpMapRs.SetAbsolutePosition(l);
				RecipientGrpMapRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				RecipientGrpMapRs.AddNew();
				RecipientGrpMapRs.m_GROUP_ID = aList->GetAt(i).sGROUP_ID;
				RecipientGrpMapRs.m_RECIPIENT_NAME = aList->GetAt(i).sRECIPIENT_NAME;
				RecipientGrpMapRs.Update();
			}

			RecipientGrpMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <RECIPIENT_GROUP_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_SASI_DET_MAPPING(CArray <CGlobeVar::ST_GlideSaDetMapping, CGlobeVar::ST_GlideSaDetMapping> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsSasiDetMap SasiDetMapRs(&m_db);
			SasiDetMapRs.Open(CRecordset::dynaset);

			while (SasiDetMapRs.IsEOF() != TRUE) SasiDetMapRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = SasiDetMapRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				SasiDetMapRs.SetAbsolutePosition(l);
				SasiDetMapRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				SasiDetMapRs.AddNew();
				SasiDetMapRs.m_REGION_NAME = aList->GetAt(i).sREGION;
				SasiDetMapRs.m_SITE_ID = aList->GetAt(i).lSITE_ID;
				SasiDetMapRs.m_DET_ID = aList->GetAt(i).rDET_ID;
				SasiDetMapRs.m_SA_NO = aList->GetAt(i).rSA;
				SasiDetMapRs.m_LINK_ID = aList->GetAt(i).lLINK_ID;
				SasiDetMapRs.Update();
			}

			SasiDetMapRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <SASI_DET_MAPPING> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_FIREAREA_PLAN_CONFIG(CArray <CGlobeVar::ST_FireAreaPlanMapping, CGlobeVar::ST_FireAreaPlanMapping> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsFireareaPlanCfg FireareaPlanCfgRs(&m_db);
			FireareaPlanCfgRs.Open(CRecordset::dynaset);

			while (FireareaPlanCfgRs.IsEOF() != TRUE) FireareaPlanCfgRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = FireareaPlanCfgRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				FireareaPlanCfgRs.SetAbsolutePosition(l);
				FireareaPlanCfgRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				FireareaPlanCfgRs.AddNew();
				FireareaPlanCfgRs.m_FIREAREA_ID = aList->GetAt(i).rFIREAREA_ID;
				FireareaPlanCfgRs.m_FIRE_PLANT_PLAN = aList->GetAt(i).sFIRE_PLANT_PLAN;
				FireareaPlanCfgRs.m_TRAFFIC_FIRE_PLAN = aList->GetAt(i).sTRAFFIC_FIRE_PLAN;
				FireareaPlanCfgRs.m_DEACT_VD_PLAN = aList->GetAt(i).sDEACT_VD_PLAN;
				FireareaPlanCfgRs.m_DEACT_PD_PLAN = aList->GetAt(i).sDEACT_PD_PLAN;
				FireareaPlanCfgRs.m_DEACT_EMD_PLAN = aList->GetAt(i).sDEACT_EME_PLAN;
				FireareaPlanCfgRs.m_DEACT_VENT_PLAN = aList->GetAt(i).sDEACT_VENT_PLAN;
				FireareaPlanCfgRs.Update();
			}

			FireareaPlanCfgRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <FIREAREA_PLAN_CONFIG> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_FAX_TEMPLATE(CArray <CGlobeVar::ST_FaxIrItem, CGlobeVar::ST_FaxIrItem> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsFaxTempl FaxTemplRs(&m_db);
			FaxTemplRs.Open(CRecordset::dynaset);

			while (FaxTemplRs.IsEOF() != TRUE) FaxTemplRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = FaxTemplRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				FaxTemplRs.SetAbsolutePosition(l);
				FaxTemplRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				FaxTemplRs.AddNew();
				FaxTemplRs.m_IR_FIELDS = aList->GetAt(i).sIR_FIELD;
				FaxTemplRs.m_DISP_SEQ = aList->GetAt(i).rDISP_SEQ;
				FaxTemplRs.m_FIELD_DESC = aList->GetAt(i).sFIELD_DESC;
				FaxTemplRs.m_TEMPL_TYPE = aList->GetAt(i).sTEMPL_TYPE;
				FaxTemplRs.Update();
			}

			FaxTemplRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <FAX_TEMPLATE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


//IR
BOOL CLocDbHandler::Db_Reload_IR_ACCIDENT_TYPE(CArray<CIRHandling::IrAccidentStruct, CIRHandling::IrAccidentStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRAccType IRAccTypeRs(&m_db);
			IRAccTypeRs.Open(CRecordset::dynaset);

			while (IRAccTypeRs.IsEOF() != TRUE) IRAccTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRAccTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRAccTypeRs.SetAbsolutePosition(l);
				IRAccTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRAccTypeRs.AddNew();
				IRAccTypeRs.m_ACC_TYPE_ID = aList->GetAt(i).ACC_TYPE_ID;
				IRAccTypeRs.m_ACC_TYPE_DESC = aList->GetAt(i).ACC_TYPE_DESC;
				IRAccTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRAccTypeRs.Update();
			}

			IRAccTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_ACCIDENT_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_BREAKDOWN_TYPE(CArray<CIRHandling::IrBrkdnTypeStruct, CIRHandling::IrBrkdnTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRBreakdownType IRBreakdownTypeRs(&m_db);
			IRBreakdownTypeRs.Open(CRecordset::dynaset);

			while (IRBreakdownTypeRs.IsEOF() != TRUE) IRBreakdownTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRBreakdownTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRBreakdownTypeRs.SetAbsolutePosition(l);
				IRBreakdownTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRBreakdownTypeRs.AddNew();
				IRBreakdownTypeRs.m_BREAKDOWN_TYPE_ID = aList->GetAt(i).BREAKDOWN_TYPE_ID;
				IRBreakdownTypeRs.m_BREAKDOWN_TYPE_DESC = aList->GetAt(i).BREAKDOWN_TYPE_DESC;
				IRBreakdownTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRBreakdownTypeRs.Update();
			}

			IRBreakdownTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_BREAKDOWN_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_DANGER_TYPE(CArray<CIRHandling::IrDangerTypeStruct, CIRHandling::IrDangerTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRDangerType IRDangerTypeRs(&m_db);
			IRDangerTypeRs.Open(CRecordset::dynaset);

			while (IRDangerTypeRs.IsEOF() != TRUE) IRDangerTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRDangerTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRDangerTypeRs.SetAbsolutePosition(l);
				IRDangerTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRDangerTypeRs.AddNew();
				IRDangerTypeRs.m_DANGER_TYPE_ID = aList->GetAt(i).DANGER_TYPE_ID;
				IRDangerTypeRs.m_DANGER_TYPE_DESC = aList->GetAt(i).DANGER_TYPE_DESC;
				IRDangerTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRDangerTypeRs.Update();
			}

			IRDangerTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_DANGER_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_LOC_TYPE(CArray<CIRHandling::IrLocTypeStruct, CIRHandling::IrLocTypeStruct> *aList)
{	
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRLocType IRLocTypeRs(&m_db);
			IRLocTypeRs.Open(CRecordset::dynaset);

			while (IRLocTypeRs.IsEOF() != TRUE) IRLocTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRLocTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRLocTypeRs.SetAbsolutePosition(l);
				IRLocTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRLocTypeRs.AddNew();
				IRLocTypeRs.m_LOC_TYPE_ID = aList->GetAt(i).LOC_TYPE_ID;
				IRLocTypeRs.m_LOC_TYPE_DESC = aList->GetAt(i).LOC_TYPE_DESC;
				IRLocTypeRs.Update();
			}

			IRLocTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_LOC_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_OBSTACLE_TYPE(CArray<CIRHandling::IrObstacleTypeStruct, CIRHandling::IrObstacleTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRObstacleType IRObstacleTypeRs(&m_db);
			IRObstacleTypeRs.Open(CRecordset::dynaset);

			while (IRObstacleTypeRs.IsEOF() != TRUE) IRObstacleTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRObstacleTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRObstacleTypeRs.SetAbsolutePosition(l);
				IRObstacleTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRObstacleTypeRs.AddNew();
				IRObstacleTypeRs.m_OBSTACLE_TYPE_ID = aList->GetAt(i).OBSTACLE_TYPE_ID;
				IRObstacleTypeRs.m_OBSTACLE_TYPE_DESC = aList->GetAt(i).OBSTACLE_TYPE_DESC;
				IRObstacleTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRObstacleTypeRs.Update();
			}

			IRObstacleTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_OBSTACLE_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_PARTNER_TYPE(CArray<CIRHandling::IrPartnerTypeStruct, CIRHandling::IrPartnerTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRPartnerType IRPartnerTypeRs(&m_db);
			IRPartnerTypeRs.Open(CRecordset::dynaset);

			while (IRPartnerTypeRs.IsEOF() != TRUE) IRPartnerTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRPartnerTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRPartnerTypeRs.SetAbsolutePosition(l);
				IRPartnerTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRPartnerTypeRs.AddNew();
				IRPartnerTypeRs.m_PARTNER_TYPE_ID = aList->GetAt(i).PARTNER_TYPE_ID;
				IRPartnerTypeRs.m_PARTNER_TYPE_DESC = aList->GetAt(i).PARTNER_TYPE_DESC;
				IRPartnerTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRPartnerTypeRs.Update();
			}

			IRPartnerTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_PARTNER_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_RDWK_TYPE(CArray<CIRHandling::IrRdwkTypeStruct, CIRHandling::IrRdwkTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRRoadworkType IRRoadworkTypeRs(&m_db);
			IRRoadworkTypeRs.Open(CRecordset::dynaset);

			while (IRRoadworkTypeRs.IsEOF() != TRUE) IRRoadworkTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRRoadworkTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRRoadworkTypeRs.SetAbsolutePosition(l);
				IRRoadworkTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRRoadworkTypeRs.AddNew();
				IRRoadworkTypeRs.m_RDWK_TYPE_ID = aList->GetAt(i).RDWK_TYPE_ID;
				IRRoadworkTypeRs.m_RDWK_TYPE_DESC = aList->GetAt(i).RDWK_TYPE_DESC;
				IRRoadworkTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRRoadworkTypeRs.Update();
			}

			IRRoadworkTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_RDWK_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_TOWING_TYPE(CArray<CIRHandling::IrTowingTypeStruct, CIRHandling::IrTowingTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRTowingType IRTowingTypeRs(&m_db);
			IRTowingTypeRs.Open(CRecordset::dynaset);

			while (IRTowingTypeRs.IsEOF() != TRUE) IRTowingTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRTowingTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRTowingTypeRs.SetAbsolutePosition(l);
				IRTowingTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRTowingTypeRs.AddNew();
				IRTowingTypeRs.m_TOWING_TYPE_ID = aList->GetAt(i).TOWING_TYPE_ID;
				IRTowingTypeRs.m_TOWING_TYPE_DESC = aList->GetAt(i).TOWING_TYPE_DESC;
				IRTowingTypeRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRTowingTypeRs.Update();
			}

			IRTowingTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_TOWING_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_TYPE(CArray<CIRHandling::IrTypeStruct, CIRHandling::IrTypeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRType IRTypeRs(&m_db);
			IRTypeRs.Open(CRecordset::dynaset);

			while (IRTypeRs.IsEOF() != TRUE) IRTypeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRTypeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRTypeRs.SetAbsolutePosition(l);
				IRTypeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRTypeRs.AddNew();
				IRTypeRs.m_TYPE_ID = aList->GetAt(i).TYPE_ID;
				IRTypeRs.m_TYPE_DESC = aList->GetAt(i).TYPE_DESC;
				IRTypeRs.Update();
			}

			IRTypeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_TYPE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_DIR(CArray<CIRHandling::IrDirStruct, CIRHandling::IrDirStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRDir IRDirRs(&m_db);
			IRDirRs.Open(CRecordset::dynaset);

			while (IRDirRs.IsEOF() != TRUE) IRDirRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRDirRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRDirRs.SetAbsolutePosition(l);
				IRDirRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRDirRs.AddNew();
				IRDirRs.m_DIR_ID = aList->GetAt(i).DIR_ID;
				IRDirRs.m_EWAY_NAME = aList->GetAt(i).EWAY_NAME;
				IRDirRs.m_DIR_DESC = aList->GetAt(i).DIR_DESC;
				IRDirRs.Update();
			}

			IRDirRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_DIR> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_ENTRANCE(CArray<CIRHandling::IrEntranceStruct, CIRHandling::IrEntranceStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIREntrance IREntranceRs(&m_db);
			IREntranceRs.Open(CRecordset::dynaset);

			while (IREntranceRs.IsEOF() != TRUE) IREntranceRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IREntranceRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IREntranceRs.SetAbsolutePosition(l);
				IREntranceRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IREntranceRs.AddNew();
				IREntranceRs.m_ENTRANCE_CODE = aList->GetAt(i).ENTRANCE_CODE;
				IREntranceRs.m_ENTRANCE_NAME = aList->GetAt(i).ENTRANCE_NAME;
				IREntranceRs.m_EWAY_LAB = aList->GetAt(i).EWAY_LAB;
				IREntranceRs.m_DIR = aList->GetAt(i).DIR;
				IREntranceRs.m_KM_MARK = aList->GetAt(i).KM_MARK;
				IREntranceRs.Update();
			}

			IREntranceRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_ENTRANCE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_EXIT(CArray<CIRHandling::IrExitStruct, CIRHandling::IrExitStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRExit IRExitRs(&m_db);
			IRExitRs.Open(CRecordset::dynaset);

			while (IRExitRs.IsEOF() != TRUE) IRExitRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRExitRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRExitRs.SetAbsolutePosition(l);
				IRExitRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRExitRs.AddNew();
				IRExitRs.m_EXIT_CODE = aList->GetAt(i).EXIT_CODE;
				IRExitRs.m_EXIT_NAME = aList->GetAt(i).EXIT_NAME;
				IRExitRs.m_EWAY_LAB = aList->GetAt(i).EWAY_LAB;
				IRExitRs.m_DIR = aList->GetAt(i).DIR;
				IRExitRs.m_KM_MARK = aList->GetAt(i).KM_MARK;
				IRExitRs.Update();
			}

			IRExitRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_EXIT> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_TEM_AP_STATUS(CArray<CIRHandling::IrTemApStatusStruct, CIRHandling::IrTemApStatusStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRIfmApStatus IRIfmApStatusRs(&m_db);
			IRIfmApStatusRs.Open(CRecordset::dynaset);

			while (IRIfmApStatusRs.IsEOF() != TRUE) IRIfmApStatusRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRIfmApStatusRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRIfmApStatusRs.SetAbsolutePosition(l);
				IRIfmApStatusRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRIfmApStatusRs.AddNew();
				IRIfmApStatusRs.m_TEM_AP_STATUS_ID = aList->GetAt(i).TEM_AP_STATUS_ID;
				IRIfmApStatusRs.m_TEM_AP_STATUS_DESC = aList->GetAt(i).TEM_AP_STATUS_DESC;
				IRIfmApStatusRs.Update();
			}

			IRIfmApStatusRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_TEM_AP_STATUS> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_LANE_BLOCKAGE(CArray<CIRHandling::IrLaneBlkStruct, CIRHandling::IrLaneBlkStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRLaneBlockage IRLaneBlockageRs(&m_db);
			IRLaneBlockageRs.Open(CRecordset::dynaset);

			while (IRLaneBlockageRs.IsEOF() != TRUE) IRLaneBlockageRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRLaneBlockageRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRLaneBlockageRs.SetAbsolutePosition(l);
				IRLaneBlockageRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRLaneBlockageRs.AddNew();
				IRLaneBlockageRs.m_LANE_BLOCKAGE_ID = aList->GetAt(i).LANE_BLOCKAGE_ID;
				IRLaneBlockageRs.m_LANE_BLOCKAGE_DESC = aList->GetAt(i).LANE_BLOCKAGE_DESC;
				IRLaneBlockageRs.Update();
			}

			IRLaneBlockageRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_LANE_BLOCKAGE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_LOC_CODE(CArray<CIRHandling::IrLocCodeStruct, CIRHandling::IrLocCodeStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRLocCode IRLocCodeRs(&m_db);
			IRLocCodeRs.Open(CRecordset::dynaset);

			while (IRLocCodeRs.IsEOF() != TRUE) IRLocCodeRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRLocCodeRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRLocCodeRs.SetAbsolutePosition(l);
				IRLocCodeRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRLocCodeRs.AddNew();
				IRLocCodeRs.m_LOC_TYPE_ID = aList->GetAt(i).LOC_TYPE_ID;
				IRLocCodeRs.m_LOC_CODE_ID = aList->GetAt(i).LOC_CODE_ID;
				IRLocCodeRs.m_LOC_CODE_DESC = aList->GetAt(i).LOC_CODE_DESC;
				IRLocCodeRs.Update();
			}

			IRLocCodeRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_LOC_CODE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_OPINION(CArray<CIRHandling::IrOpinionStruct, CIRHandling::IrOpinionStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIROpinion IROpinionRs(&m_db);
			IROpinionRs.Open(CRecordset::dynaset);

			while (IROpinionRs.IsEOF() != TRUE) IROpinionRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IROpinionRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IROpinionRs.SetAbsolutePosition(l);
				IROpinionRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IROpinionRs.AddNew();
				IROpinionRs.m_OPINION_ID = aList->GetAt(i).OPINION_ID;
				IROpinionRs.m_OPINION_DESC = aList->GetAt(i).OPINION_DESC;
				IROpinionRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IROpinionRs.Update();
			}

			IROpinionRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_OPINION> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_ROAD_STATE(CArray<CIRHandling::IrRoadStateStruct, CIRHandling::IrRoadStateStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRRoadState IRRoadStateRs(&m_db);
			IRRoadStateRs.Open(CRecordset::dynaset);

			while (IRRoadStateRs.IsEOF() != TRUE) IRRoadStateRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRRoadStateRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRRoadStateRs.SetAbsolutePosition(l);
				IRRoadStateRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRRoadStateRs.AddNew();
				IRRoadStateRs.m_ROAD_STATE_ID = aList->GetAt(i).ROAD_STATE_ID;
				IRRoadStateRs.m_ROAD_STATE_DESC = aList->GetAt(i).ROAD_STATE_DESC;
				IRRoadStateRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRRoadStateRs.Update();
			}

			IRRoadStateRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_ROAD_STATE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_SOURCE(CArray<CIRHandling::IrSourceStruct, CIRHandling::IrSourceStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRSource IRSourceRs(&m_db);
			IRSourceRs.Open(CRecordset::dynaset);

			while (IRSourceRs.IsEOF() != TRUE) IRSourceRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRSourceRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRSourceRs.SetAbsolutePosition(l);
				IRSourceRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRSourceRs.AddNew();
				IRSourceRs.m_SOURCE_ID = aList->GetAt(i).SOURCE_ID;
				IRSourceRs.m_SOURCE_DESC = aList->GetAt(i).SOURCE_DESC;
				IRSourceRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRSourceRs.Update();
			}

			IRSourceRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_SOURCE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_TP_CLEARANCE(CArray<CIRHandling::IrTpClearanceStruct, CIRHandling::IrTpClearanceStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRTpClearance IRTpClearanceRs(&m_db);
			IRTpClearanceRs.Open(CRecordset::dynaset);

			while (IRTpClearanceRs.IsEOF() != TRUE) IRTpClearanceRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRTpClearanceRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRTpClearanceRs.SetAbsolutePosition(l);
				IRTpClearanceRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRTpClearanceRs.AddNew();
				IRTpClearanceRs.m_TP_CLEARANCE_ID = aList->GetAt(i).TP_CLEARANCE_ID;
				IRTpClearanceRs.m_TP_CLEARANCE_DESC = aList->GetAt(i).TP_CLEARANCE_DESC;
				IRTpClearanceRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRTpClearanceRs.Update();
			}

			IRTpClearanceRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_TP_CLEARANCE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_TRAFFIC_STATE(CArray<CIRHandling::IrTrafficStateStruct, CIRHandling::IrTrafficStateStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRTrafficState IRTrafficStateRs(&m_db);
			IRTrafficStateRs.Open(CRecordset::dynaset);

			while (IRTrafficStateRs.IsEOF() != TRUE) IRTrafficStateRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRTrafficStateRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRTrafficStateRs.SetAbsolutePosition(l);
				IRTrafficStateRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRTrafficStateRs.AddNew();
				IRTrafficStateRs.m_TRAFFIC_STATE_ID = aList->GetAt(i).TRAFFIC_STATE_ID;
				IRTrafficStateRs.m_TRAFFIC_STATE_DESC = aList->GetAt(i).TRAFFIC_STATE_DESC;
				IRTrafficStateRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRTrafficStateRs.Update();
			}

			IRTrafficStateRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_TRAFFIC_STATE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_VEH_CAT(CArray<CIRHandling::IrVehCateStruct, CIRHandling::IrVehCateStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRVehCat IRVehCatRs(&m_db);
			IRVehCatRs.Open(CRecordset::dynaset);

			while (IRVehCatRs.IsEOF() != TRUE) IRVehCatRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRVehCatRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRVehCatRs.SetAbsolutePosition(l);
				IRVehCatRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRVehCatRs.AddNew();
				IRVehCatRs.m_VEH_CAT_ID = aList->GetAt(i).VEH_CATE_ID;
				IRVehCatRs.m_VEH_CAT_DESC = aList->GetAt(i).VEH_CATE_DESC;
				IRVehCatRs.m_TOW_FLAG = aList->GetAt(i).TOW_FLAG;
				IRVehCatRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRVehCatRs.Update();
			}

			IRVehCatRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_VEH_CAT> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_VERI_STATE(CArray<CIRHandling::IrVeriStateStruct, CIRHandling::IrVeriStateStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRVeriState IRVeriStateRs(&m_db);
			IRVeriStateRs.Open(CRecordset::dynaset);

			while (IRVeriStateRs.IsEOF() != TRUE) IRVeriStateRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRVeriStateRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRVeriStateRs.SetAbsolutePosition(l);
				IRVeriStateRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRVeriStateRs.AddNew();
				IRVeriStateRs.m_VERI_STATE_ID = aList->GetAt(i).VERI_STATE_ID;
				IRVeriStateRs.m_VERI_STATE_DESC = aList->GetAt(i).VERI_STATE_DESC;
				IRVeriStateRs.Update();
			}

			IRVeriStateRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_VERI_STATE> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_VISIBILITY(CArray<CIRHandling::IrVisibilityStruct, CIRHandling::IrVisibilityStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRVisibility IRVisibilityRs(&m_db);
			IRVisibilityRs.Open(CRecordset::dynaset);

			while (IRVisibilityRs.IsEOF() != TRUE) IRVisibilityRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRVisibilityRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRVisibilityRs.SetAbsolutePosition(l);
				IRVisibilityRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRVisibilityRs.AddNew();
				IRVisibilityRs.m_VISIBILITY_ID = aList->GetAt(i).VISIBILITY_ID;
				IRVisibilityRs.m_VISIBILITY_DESC = aList->GetAt(i).VISIBILITY_DESC;
				IRVisibilityRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRVisibilityRs.Update();
			}

			IRVisibilityRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_VISIBILITY> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_WEATHER_DETAIL(CArray<CIRHandling::IrWeatherDetailStruct, CIRHandling::IrWeatherDetailStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRWeatherDetail IRWeatherDetailRs(&m_db);
			IRWeatherDetailRs.Open(CRecordset::dynaset);

			while (IRWeatherDetailRs.IsEOF() != TRUE) IRWeatherDetailRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRWeatherDetailRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRWeatherDetailRs.SetAbsolutePosition(l);
				IRWeatherDetailRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRWeatherDetailRs.AddNew();
				IRWeatherDetailRs.m_WEATHER_EVENT_ID = aList->GetAt(i).WEATHER_EVENT_ID;
				IRWeatherDetailRs.m_WEATHER_DETAIL_ID = aList->GetAt(i).WEATHER_DETAIL_ID;
				IRWeatherDetailRs.m_WEATHER_DETAIL_DESC = aList->GetAt(i).WEATHER_DETAIL_DESC;
				IRWeatherDetailRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRWeatherDetailRs.Update();
			}

			IRWeatherDetailRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_WEATHER_DETAIL> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}


BOOL CLocDbHandler::Db_Reload_IR_WEATHER_EVENT(CArray<CIRHandling::IrWeatherEventStruct, CIRHandling::IrWeatherEventStruct> *aList)
{
	try {
		if (m_db.OpenEx( _T(LOC_DB_CCM), CDatabase::noOdbcDialog) == FALSE) {			
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sMsg = "Failed to connect with local database ! ";
			ErrorDlg.DoModal();
			return FALSE;
		}
		else {
			CLocDbRsIRWeatherEvent IRWeatherEventRs(&m_db);
			IRWeatherEventRs.Open(CRecordset::dynaset);

			while (IRWeatherEventRs.IsEOF() != TRUE) IRWeatherEventRs.MoveNext();

			//clear table
			long l, lSize;
			lSize = IRWeatherEventRs.GetRecordCount();
			for (l = lSize; l > 0 ; l--) { 
				IRWeatherEventRs.SetAbsolutePosition(l);
				IRWeatherEventRs.Delete();
			}

			int i, iSize = aList->GetSize();
			for (i = 0; i < iSize; i++) {
				IRWeatherEventRs.AddNew();
				IRWeatherEventRs.m_WEATHER_EVENT_ID = aList->GetAt(i).WEATHER_EVENT_ID;
				IRWeatherEventRs.m_WEATHER_EVENT_DESC = aList->GetAt(i).WEATHER_EVENT_DESC;
				IRWeatherEventRs.m_DISP_SEQ = aList->GetAt(i).DISP_SEQ;
				IRWeatherEventRs.Update();
			}

			IRWeatherEventRs.Close();

			//close DB
			m_db.Close();
			return TRUE;			
		}
	}
	catch (CException* e) {
		TCHAR szCause[255];
		e->GetErrorMessage(szCause, 255);
		CString sOutput = "Local DB <IR_WEATHER_EVENT> Exception: ";
		sOutput += szCause;
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sMsg = sOutput;
		ErrorDlg.DoModal();
		e->Delete(); 
		m_db.Close();
		return FALSE;
	}
}

