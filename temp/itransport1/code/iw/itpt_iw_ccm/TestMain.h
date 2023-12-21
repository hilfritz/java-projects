// TestMain.h: interface for the CTestMain class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_TESTMAIN_H__8E3D435A_F8CD_4670_BD69_ABC8343B9E8F__INCLUDED_)
#define AFX_TESTMAIN_H__8E3D435A_F8CD_4670_BD69_ABC8343B9E8F__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "resource.h"

class CTestMain : public CWinApp
{
public:
	CTestMain();
	virtual ~CTestMain();
    virtual BOOL InitInstance ();

	struct IRHandling {
		int GetSourceID(CString source) { return 0; }
		int GetVeriID(CString sDesc) { return 0; }
		BOOL GetCurrentIRUser(CString current_userid,int irID, LPVOID pData_userid, LPVOID pData_iwid) {return TRUE; }
		CString GetVeriDesc(int nID) { return "Ready";}
		CString GetLocationCode(int nCode) { return "Fusionopolis"; }
		BOOL CO_Get_IR(long nIR_ID) { return TRUE; }
	};
	IRHandling* pIRHandling;
	unsigned int nCurrentWorkMode;
};

#endif // !defined(AFX_TESTMAIN_H__8E3D435A_F8CD_4670_BD69_ABC8343B9E8F__INCLUDED_)
