// OIUserProfileCfg.h: interface for the COIUserProfileCfg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_OIUSERPROFILECFG_H__7A7819F3_4AB8_4A40_AFE6_0BBE39F33934__INCLUDED_)
#define AFX_OIUSERPROFILECFG_H__7A7819F3_4AB8_4A40_AFE6_0BBE39F33934__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class COIUserProfileCfg  
{
public:
	COIUserProfileCfg();
	virtual ~COIUserProfileCfg();

	CCorbaIwClient *pCorbaClient;

	BOOL GetConfig_IWUser(LPVOID pDataList);
	BOOL GetConfig_IWFunc(LPVOID pDataList);
	BOOL GetConfig_IWUserProfile(LPVOID pDataList);
	BOOL Add_IWUser(CString userid, LPVOID pData);
	BOOL Modify_IWUser(CString userid, LPVOID pData);
	BOOL Delete_IWUser(CString userid, CString iw_user_id);
	BOOL Add_IWUserProfile(CString userid, LPVOID pData);
	BOOL Modify_IWUserProfile(CString userid, LPVOID pData);
	BOOL Delete_IWUserProfile(CString userid, CString profile_id);
	BOOL GetIWPwdPolicy(LPVOID pData);
	BOOL WriteIWPwdPolicy(CString userid, long lPasswordExpiryDays, long lPasswordExpiryDaysW, long lLoginRetryLimitation);

	static BOOL Evn_Add_IWUser(itransport::IWUserConfigStruct _user);
	static BOOL Evn_Modify_IWUser(itransport::IWUserConfigStruct _user);
	static BOOL Evn_Delete_IWUser(CString sUserID);
	static BOOL Evn_Add_IWUserProfile(itransport::IWUserProfileConfigStruct _profile);
	static BOOL Evn_Modify_IWUserProfile(itransport::IWUserProfileConfigStruct _profile);
	static BOOL Evn_Delete_IWUserProfile(CString sProfileID);
};

#endif // !defined(AFX_OIUSERPROFILECFG_H__7A7819F3_4AB8_4A40_AFE6_0BBE39F33934__INCLUDED_)
