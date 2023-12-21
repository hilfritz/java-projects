// VMS2DefaultDlg.h: interface for the CVMS2DefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_VMS2DEFAULTDLG_H__D9A721DD_3DF0_4C5B_9233_7A48BDA93948__INCLUDED_)
#define AFX_VMS2DEFAULTDLG_H__D9A721DD_3DF0_4C5B_9233_7A48BDA93948__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

#include "PgsVMSDefaultDlg.h"
#include "VmsViewerCtrl.h"

class CVMS2DefaultDlg : public CPgsVMSDefaultDlg  
{
	public:
		CVMS2DefaultDlg(CWnd* pParent = NULL); 
		virtual ~CVMS2DefaultDlg();

	private:
		//Overrides
		CString GetDefaultVms() const;

		enum { IDD = IDD_DLG_VMS2_DEFAULT };

	protected:
		virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support

	protected:
		virtual BOOL OnInitDialog();
		DECLARE_MESSAGE_MAP()
};

#endif // !defined(AFX_VMS2DEFAULTDLG_H__D9A721DD_3DF0_4C5B_9233_7A48BDA93948__INCLUDED_)
