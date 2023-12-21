#if !defined(AFX_VMSLIBIMPORT_H__687290C9_4620_4DA0_8A05_CB1CB8DD42FD__INCLUDED_)
#define AFX_VMSLIBIMPORT_H__687290C9_4620_4DA0_8A05_CB1CB8DD42FD__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// VmsLibImport.h : header file
//


#include "commondialog.h"
#include "OIVmsLibConfig.h"
#include "ControllableDialog.h"
#include "ProgressTimeToComplete.h"

#define WM_USER_RESET_PROGRESS		WM_USER + 1
#define WM_USER_INC_PROGRESS		WM_USER + 2
#define WM_USER_IMPORT_COMPLETED	WM_USER + 3
#define WM_USER_EXPORT_COMPLETED	WM_USER + 4

#define NOTIFY_RESET_PROGRESS		1
#define NOTIFY_INC_PROGRESS			2
#define NOTIFY_IMPORT_COMPLETED		3
#define NOTIFY_EXPORT_COMPLETED		4

#define PROCESS_COMPLETED			1
#define PROCESS_FAILED				2
#define PROCESS_CANCELLED			3
#define PROCESS_TIMEOUT				99

/////////////////////////////////////////////////////////////////////////////
// CVmsLibImport dialog

class CVmsLibImport : public CControllableDialog
{
// Construction
public:
	CVmsLibImport(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CVmsLibImport)
	enum { IDD = IDD_DLG_VMSLIB_IMPORT };
	CButton	m_Apply;
	CButton m_Load;
	CButton m_Cancel;
	CEdit	m_Edit1;
	CCommonDialog1	m_cd1;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CVmsLibImport)
	public:
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

public:
	CArray <CString, CString> aList;
	CString sMode;
	CString sUserID;
	int iThreadRetVal;

	CCorbaIwClient *pCorbaClient;
	TProgressTimeToComplete	m_progress;

private:
	CWinThread* m_pWorkerThread;
	CString sImprotFilePath;
	HWND m_hWnd;
	int iProgress;
	CString GetFilePath();
	static BOOL ReadVmsFile(CString sFilePath);
	BOOL WriteVmsFile(CString sFilePath);
	void ImportHandler();
	void ExportHandler();
	static UINT Import_VMSLibrary(LPVOID pParam);
	void StartThread(CWinThread* m_hThread);
	void TerminateThread(CWinThread* m_hThread);
	void NotifyUI(UINT uNotificationType);

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CVmsLibImport)
	virtual BOOL OnInitDialog();
	afx_msg void OnBtnLoadFile();
	virtual void OnOK();
	afx_msg void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	afx_msg void OnTimer(UINT nIDEvent);
	afx_msg LRESULT OnResetProgress(WPARAM wParam, LPARAM lParam);
	afx_msg LRESULT OnIncProgress(WPARAM wParam, LPARAM lParam);
	afx_msg LRESULT OnImportCompleted(WPARAM wParam, LPARAM lParam);
	afx_msg LRESULT OnExportCompleted(WPARAM wParam, LPARAM lParam);
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_VMSLIBIMPORT_H__687290C9_4620_4DA0_8A05_CB1CB8DD42FD__INCLUDED_)
