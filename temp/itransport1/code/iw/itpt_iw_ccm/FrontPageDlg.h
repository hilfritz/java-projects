#if !defined(AFX_FRONTPAGEDLG_H__46DBD194_8293_4917_AFE8_932807CF853C__INCLUDED_)
#define AFX_FRONTPAGEDLG_H__46DBD194_8293_4917_AFE8_932807CF853C__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// FrontPageDlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CFrontPageDlg dialog
//#include "BDialog.h"
#include "Login.h"
#include "ImageArea.h"
#include "BDialog.h"
#include "IWErrorLog.h"	

#include "Crypto.h"					

#define LOGIN_RETRY_LIMITATION	5	
#define PASSWORD_EXPIRY_DAYS	99	
#define PASSWORD_EXPIRY_DAYS_W	90	

class CFrontPageDlg : public CBDialog
{
// Construction
public:
	CFrontPageDlg(CWnd* pParent = NULL);   // standard constructor
    void RestartOS();
// Dialog Data
	//{{AFX_DATA(CFrontPageDlg)
	enum { IDD = IDD_DLG_FRONT_PAGE };
	CImageArea	m_Background1;
	CImageArea	m_Background2;
	CBitmapButton	m_Exit;
	CBitmapButton	m_Login;
	//}}AFX_DATA

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CFrontPageDlg)
	public:
	virtual BOOL PreTranslateMessage(MSG* pMsg);
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	CToolTipCtrl m_ToolTips;

	short statusLogTimestamp;
	BOOL bProperUser;								
	long lPasswordExpiryDays;						
	long lPasswordExpiryDaysW;						
	long lLoginRetryLimitation;						
	CArray <CString, CString>	aUserLoginRecord;	
	CGlobeVar::ST_IWUserConfig	stIWUserConfig;		
	void InitButtons();

	// Added by Yinghe to faciliate the log in window
	LRESULT OnHotKey(WPARAM wParam, LPARAM lParam);	

	// Generated message map functions
	//{{AFX_MSG(CFrontPageDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnLogin();
	virtual void OnOK();
	afx_msg void OnExit();
	afx_msg void OnPaint();
	afx_msg void OnTimer(UINT nIDEvent);
	virtual void OnCancel();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()

private:
	BOOL IsUserValidForCurrentMode();
	BOOL IsUserFound(CString sUserID,CString sPassword, BOOL &bCorrectPwd);
	void LoginSuccess();
	void LoadUserZoneInfo();
	void UserExpireCheck();
	bool ConfirmExit();
	void SetLoginBtnBitmap(bool bStatus);
	bool SystemReady();
	void DelUserLoginRecord(CString str);			//*YL*
	int AddUserLoginRecord(CString str);			//*YL*
	void BlockUser(CString str);					//*YL* 

	CLogin *pLoginDlg;
	CIWErrorLog log;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_FRONTPAGEDLG_H__46DBD194_8293_4917_AFE8_932807CF853C__INCLUDED_)
