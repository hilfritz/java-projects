// OIUserProfileCfg.cpp: implementation of the COIUserProfileCfg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "OIUserProfileCfg.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

COIUserProfileCfg::COIUserProfileCfg()
{

}

COIUserProfileCfg::~COIUserProfileCfg()
{

}


BOOL COIUserProfileCfg::GetConfig_IWUser(LPVOID pDataList)
{
	::itransport::IWUserConfigStructSeq_var iw_user_lst = new itransport::IWUserConfigStructSeq;
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	try{
		if (pCorbaClient->GetConfig_IWUser(iw_user_lst) == TRUE) {
			
			CGlobeVar::ST_IWUserConfig stTmp;
			CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *aTmpList;
			aTmpList = (CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> *)pDataList;
			
			aTmpList->RemoveAll();
			for (int i = 0; i < iw_user_lst->length(); i++) {		
				
				stTmp.sUSER_ID = (*iw_user_lst)[i].USER_ID;
				stTmp.sUSER_NAME = (*iw_user_lst)[i].USER_NAME;
				stTmp.sPASSWORD = (*iw_user_lst)[i].PASSWORD;
				stTmp.sUSER_DESC = (*iw_user_lst)[i].USER_DESC;
				stTmp.sPROFILE_ID = (*iw_user_lst)[i].PROFILE_ID;
				stTmp.lLAST_PWD_DATE = (*iw_user_lst)[i].LAST_PWD_DATE / 1000;
				stTmp.rBlocked = (*iw_user_lst)[i].blocked;
				
				aTmpList->Add(stTmp);
			}	
			return TRUE;
		}
		else
		{
			return FALSE;
		}	
	}
	catch(...) {
		CIWErrorLog log;
		log.InsertExceptionError(_T("COIUserProfileCfg::GetConfig_IWUser\t"), "Failed in loading IW user data.");
		return FALSE;
	}
}


BOOL COIUserProfileCfg::GetConfig_IWFunc(LPVOID pDataList)
{
	::itransport::IWFuncConfigStructSeq_var iw_func_lst;
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	try{
		
		if (pCorbaClient->GetConfig_IWFunc(iw_func_lst) == TRUE) {
			
			CGlobeVar::ST_IWFuncConfig stTmp;
			CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> *aTmpList;
			aTmpList = (CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> *)pDataList;
			
			aTmpList->RemoveAll();
			for (int i = 0; i < iw_func_lst->length(); i++) {		
				
				stTmp.sFUNC_ID = (*iw_func_lst)[i].FUNC_ID;
				stTmp.sFUNC_DESC = (*iw_func_lst)[i].FUNC_DESC;
				
				aTmpList->Add(stTmp);
			}
			
			return TRUE;
		}
		
	}
	
	catch(...){
		CIWErrorLog log;
		log.InsertExceptionError(_T(""), "Failed in loading IW Func data.");
		return FALSE;
	}

	return TRUE;
}


BOOL COIUserProfileCfg::GetConfig_IWUserProfile(LPVOID pDataList)
{
	::itransport::IWUserProfileConfigStructSeq_var profile_lst;
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->GetConfig_IWUserProfile(profile_lst) == TRUE) {

		CGlobeVar::ST_IWUserProfileConfig stTmp;
		CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> *aTmpList;
		aTmpList = (CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> *)pDataList;
		int i, j ,k;

		aTmpList->RemoveAll();
		for (i = 0; i < profile_lst->length(); i++) {		
			k = (*profile_lst)[i].FUNC_LIST.length();
			stTmp.sPROFILE_ID = (*profile_lst)[i].PROFILE_ID;
			stTmp.sPROFILE_DESC = (*profile_lst)[i].PROFILE_DESC;
			stTmp.rZONE_BASED = (*profile_lst)[i].ZONE_BASED;
			stTmp.rTRAINING_FLAG = (*profile_lst)[i].TRAINING_FLAG;
			stTmp.sCONTROL_MODE = (*profile_lst)[i].CONTROL_MODE;
			stTmp.iItemCount = k;
			for (j = 0; j < k; j++) {
				stTmp.aFUNC_LIST[j].sFUNC_ID = (*profile_lst)[i].FUNC_LIST[j].FUNC_ID;
				stTmp.aFUNC_LIST[j].sFUNC_DESC = (*profile_lst)[i].FUNC_LIST[j].FUNC_DESC;
			}

			aTmpList->Add(stTmp);
		}

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Add_IWUser(CString userid, LPVOID pData)
{
	::itransport::IWUserConfigStruct_var iw_user_info = new ::itransport::IWUserConfigStruct();
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	CGlobeVar::ST_IWUserConfig *stTmp;
	stTmp = (CGlobeVar::ST_IWUserConfig *)pData;

	iw_user_info->USER_ID = (*stTmp).sUSER_ID;
	iw_user_info->USER_NAME = (*stTmp).sUSER_NAME;
	iw_user_info->PASSWORD = (*stTmp).sPASSWORD;
	iw_user_info->USER_DESC = (*stTmp).sUSER_DESC;
	iw_user_info->PROFILE_ID = (*stTmp).sPROFILE_ID;
	iw_user_info->LAST_PWD_DATE = (*stTmp).lLAST_PWD_DATE;
	iw_user_info->LAST_PWD_DATE *= 1000;
	iw_user_info->blocked = (*stTmp).rBlocked;

	if (pCorbaClient->Add_IWUser(userid, iw_user_info) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Modify_IWUser(CString userid, LPVOID pData)
{
	::itransport::IWUserConfigStruct_var iw_user_info = new ::itransport::IWUserConfigStruct();
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	CGlobeVar::ST_IWUserConfig *stTmp;
	stTmp = (CGlobeVar::ST_IWUserConfig *)pData;

	iw_user_info->USER_ID = (*stTmp).sUSER_ID;
	iw_user_info->USER_NAME = (*stTmp).sUSER_NAME;
	iw_user_info->PASSWORD = (*stTmp).sPASSWORD;
	iw_user_info->USER_DESC = (*stTmp).sUSER_DESC;
	iw_user_info->PROFILE_ID = (*stTmp).sPROFILE_ID;
	iw_user_info->LAST_PWD_DATE = (*stTmp).lLAST_PWD_DATE;
	iw_user_info->LAST_PWD_DATE *= 1000;
	iw_user_info->blocked = (*stTmp).rBlocked;

	if (pCorbaClient->Modify_IWUser(userid, iw_user_info) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Delete_IWUser(CString userid, CString iw_user_id)
{	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->Delete_IWUser(userid, iw_user_id) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Add_IWUserProfile(CString userid, LPVOID pData)
{
	::itransport::IWUserProfileConfigStruct_var profile_info = new ::itransport::IWUserProfileConfigStruct();
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	int j, k;

	CGlobeVar::ST_IWUserProfileConfig *stTmp;
	stTmp = (CGlobeVar::ST_IWUserProfileConfig *)pData;

	k = stTmp->iItemCount;

	(*profile_info).PROFILE_ID = stTmp->sPROFILE_ID;
	(*profile_info).PROFILE_DESC = stTmp->sPROFILE_DESC;
	(*profile_info).ZONE_BASED = stTmp->rZONE_BASED;
	(*profile_info).TRAINING_FLAG = stTmp->rTRAINING_FLAG;
	(*profile_info).CONTROL_MODE = stTmp->sCONTROL_MODE;
	(*profile_info).FUNC_LIST.length(k);
	for (j = 0; j < k; j++) {
		(*profile_info).FUNC_LIST[j].FUNC_ID = stTmp->aFUNC_LIST[j].sFUNC_ID;	
		(*profile_info).FUNC_LIST[j].FUNC_DESC = stTmp->aFUNC_LIST[j].sFUNC_DESC;	
	}

	if (pCorbaClient->Add_IWUserProfile(userid, profile_info) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Modify_IWUserProfile(CString userid, LPVOID pData)
{
	::itransport::IWUserProfileConfigStruct_var profile_info = new ::itransport::IWUserProfileConfigStruct();
	
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	int j, k;

	CGlobeVar::ST_IWUserProfileConfig *stTmp;
	stTmp = (CGlobeVar::ST_IWUserProfileConfig *)pData;

	k = stTmp->iItemCount;

	(*profile_info).PROFILE_ID = stTmp->sPROFILE_ID;
	(*profile_info).PROFILE_DESC = stTmp->sPROFILE_DESC;
	(*profile_info).ZONE_BASED = stTmp->rZONE_BASED;
	(*profile_info).TRAINING_FLAG = stTmp->rTRAINING_FLAG;
	(*profile_info).CONTROL_MODE = stTmp->sCONTROL_MODE;
	(*profile_info).FUNC_LIST.length(k);
	for (j = 0; j < k; j++) {
		(*profile_info).FUNC_LIST[j].FUNC_ID = stTmp->aFUNC_LIST[j].sFUNC_ID;	
		(*profile_info).FUNC_LIST[j].FUNC_DESC = stTmp->aFUNC_LIST[j].sFUNC_DESC;	
	}

	if (pCorbaClient->Modify_IWUserProfile(userid, profile_info) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Delete_IWUserProfile(CString userid, CString profile_id)
{
	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();

	if (pCorbaClient->Delete_IWUserProfile(userid, profile_id) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::Evn_Add_IWUser(itransport::IWUserConfigStruct _user)
{
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	CString sTmp;

	stIWUserConfig.sUSER_ID = _user.USER_ID;
	stIWUserConfig.sUSER_NAME = _user.USER_NAME;
	stIWUserConfig.sPASSWORD = _user.PASSWORD;
	stIWUserConfig.sUSER_DESC = _user.USER_DESC;
	stIWUserConfig.sPROFILE_ID = _user.PROFILE_ID;
	stIWUserConfig.lLAST_PWD_DATE = _user.LAST_PWD_DATE / 1000;
	stIWUserConfig.rBlocked = _user.blocked;

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Add_IWUser(stIWUserConfig);

	return TRUE;
}


BOOL COIUserProfileCfg::Evn_Modify_IWUser(itransport::IWUserConfigStruct _user)
{
	CGlobeVar::ST_IWUserConfig stIWUserConfig;
	CString sTmp;

	stIWUserConfig.sUSER_ID = _user.USER_ID;
	stIWUserConfig.sUSER_NAME = _user.USER_NAME;
	stIWUserConfig.sPASSWORD = _user.PASSWORD;
	stIWUserConfig.sUSER_DESC = _user.USER_DESC;
	stIWUserConfig.sPROFILE_ID = _user.PROFILE_ID;
	stIWUserConfig.lLAST_PWD_DATE = _user.LAST_PWD_DATE / 1000;
	stIWUserConfig.rBlocked = _user.blocked;

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Modify_IWUser(stIWUserConfig);

	return TRUE;
}


BOOL COIUserProfileCfg::Evn_Delete_IWUser(CString sUserID)
{
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Delete_IWUser(sUserID);

	return TRUE;
}


BOOL COIUserProfileCfg::Evn_Add_IWUserProfile(itransport::IWUserProfileConfigStruct _profile)
{
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;
	CString sTmp;

	stIWUserProfileConfig.sPROFILE_ID = _profile.PROFILE_ID;
	stIWUserProfileConfig.sPROFILE_DESC = _profile.PROFILE_DESC;
	stIWUserProfileConfig.rZONE_BASED = _profile.ZONE_BASED;
	stIWUserProfileConfig.rTRAINING_FLAG = _profile.TRAINING_FLAG;
	stIWUserProfileConfig.sCONTROL_MODE = _profile.CONTROL_MODE;

	stIWUserProfileConfig.iItemCount = _profile.FUNC_LIST.length();
	for (int i = 0; i < stIWUserProfileConfig.iItemCount; i++) {
		stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_ID = _profile.FUNC_LIST[i].FUNC_ID;
		stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_DESC = _profile.FUNC_LIST[i].FUNC_DESC;
	}

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Add_IWUserProfile(stIWUserProfileConfig);

	return TRUE;
}


BOOL COIUserProfileCfg::Evn_Modify_IWUserProfile(itransport::IWUserProfileConfigStruct _profile)
{
	CGlobeVar::ST_IWUserProfileConfig stIWUserProfileConfig;
	CString sTmp;

	stIWUserProfileConfig.sPROFILE_ID = _profile.PROFILE_ID;
	stIWUserProfileConfig.sPROFILE_DESC = _profile.PROFILE_DESC;
	stIWUserProfileConfig.rZONE_BASED = _profile.ZONE_BASED;
	stIWUserProfileConfig.rTRAINING_FLAG = _profile.TRAINING_FLAG;
	stIWUserProfileConfig.sCONTROL_MODE = _profile.CONTROL_MODE;

	stIWUserProfileConfig.iItemCount = _profile.FUNC_LIST.length();
	for (int i = 0; i < stIWUserProfileConfig.iItemCount; i++) {
		stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_ID = _profile.FUNC_LIST[i].FUNC_ID;
		stIWUserProfileConfig.aFUNC_LIST[i].sFUNC_DESC = _profile.FUNC_LIST[i].FUNC_DESC;
	}

	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Modify_IWUserProfile(stIWUserProfileConfig);

	return TRUE;
}


BOOL COIUserProfileCfg::Evn_Delete_IWUserProfile(CString sProfileID)
{
	CIWApp *pIWApp = (CIWApp*)AfxGetApp();
	pIWApp->m_LocDbHandler.Db_Delete_IWUserProfile(sProfileID);

	return TRUE;
}


BOOL COIUserProfileCfg::GetIWPwdPolicy(LPVOID pData)
{
	long a, b, c;
	::CORBA::Long_out lExpiry_period = a;
	::CORBA::Long_out lGrace_period = b;
	::CORBA::Long_out lRetry_count = c;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	if (pCorbaClient->GetIWPwdPolicy(lExpiry_period, lGrace_period, lRetry_count) == TRUE) {
		CGlobeVar::ST_PwdPolicy *stTmp;
		stTmp = (CGlobeVar::ST_PwdPolicy *)pData;

		stTmp->lPasswordExpiryDays = lExpiry_period;
		stTmp->lPasswordExpiryDaysW = lGrace_period;
		stTmp->lLoginRetryLimitation = lRetry_count;

		return TRUE;
	}
	else {
		return FALSE;
	}
}


BOOL COIUserProfileCfg::WriteIWPwdPolicy(CString userid, 
										 long lPasswordExpiryDays, 
										 long lPasswordExpiryDaysW, 
										 long lLoginRetryLimitation)
{
	::CORBA::Long_out lExpiry_period = lPasswordExpiryDays;
	::CORBA::Long_out lGrace_period = lPasswordExpiryDaysW;
	::CORBA::Long_out lRetry_count = lLoginRetryLimitation;

	pCorbaClient = ((CIWApp*)AfxGetApp())->pCorbaIW->GetIwCorbaClient();
	
	if (pCorbaClient->WriteIWPwdPolicy(userid, lExpiry_period, lGrace_period, lRetry_count) == TRUE) {
		return TRUE;
	}
	else {
		return FALSE;
	}
}




