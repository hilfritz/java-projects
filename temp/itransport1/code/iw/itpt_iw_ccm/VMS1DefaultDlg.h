// VMS1DefaultDlg.h: interface for the CVMS1DefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS1DEFAULTDLG_H__AE63F814_1137_442A_958B_BF581AB83293__INCLUDED_)
#define AFX_VMS1DEFAULTDLG_H__AE63F814_1137_442A_958B_BF581AB83293__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include "PgsVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

class CVMS1DefaultDlg : public CPgsVMSDefaultDlg  
{
public:
	CVMS1DefaultDlg(CWnd* pParent = NULL); 
	virtual ~CVMS1DefaultDlg();

	private:
		//Overrides
		CString GetDefaultVms() const;

		enum { IDD = IDD_DLG_VMS1_DEFAULT };

	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

	protected:
		virtual BOOL OnInitDialog();
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS1DEFAULTDLG_H__AE63F814_1137_442A_958B_BF581AB83293__INCLUDED_)
