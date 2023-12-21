// FunctionControl.h: interface for the CFunctionControl class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_FUNCTIONCONTROL_H__48E85410_BADC_44D6_A4FD_9C9B8E4E121F__INCLUDED_)
#define AFX_FUNCTIONCONTROL_H__48E85410_BADC_44D6_A4FD_9C9B8E4E121F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "GlobeVar.h"

class CFunctionControl  
{
public:
	CFunctionControl();
	virtual ~CFunctionControl();

	CString GetUserProfileID(CString sUserID);
	CString GetUserProfileDesc(CString sUserID);
	CString GetUserControlMode(CString sUserID);

	BOOL IsPCMModeUser(CString sUserID);
	BOOL IsFCMModeUser(CString sUserID);

	BOOL IsFunctionValid_User(CString sUserID, CString sFunctionID);
	BOOL IsFunctionValid_Profile(CString sProfileID, CString sFunctionID);
	BOOL IsTrainingMode_Profile(CString sProfileID);
	BOOL IsZoneBased_Profile(CString sProfileID);

	BOOL IsFunctionValid(CString sFunctionID);
	BOOL IsTrainingMode();
	BOOL IsZoneBased();

	BOOL IsZoneMatched(int nZoneID);
	BOOL IsPasswordMatched(CString sUserID, CString sPassowrd);

	CString GetUserTitle(); 

	int iDataSource;	//0:Frame, 1:App
	CString sUserID;

private:
	CArray <CGlobeVar::ST_IWUserConfig, CGlobeVar::ST_IWUserConfig> aUserList;				
	CArray <CGlobeVar::ST_IWFuncConfig, CGlobeVar::ST_IWFuncConfig> aFunctionList;			
	CArray <CGlobeVar::ST_IWUserProfileConfig, CGlobeVar::ST_IWUserProfileConfig> aProfileList;

	void GetData();
};

#endif // !defined(AFX_FUNCTIONCONTROL_H__48E85410_BADC_44D6_A4FD_9C9B8E4E121F__INCLUDED_)
