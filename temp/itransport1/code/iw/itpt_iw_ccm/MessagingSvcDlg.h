/******************************************************************************************/
/* 								MessagingSvcDlg.h										  */
/*----------------------------------------------------------------------------------------*/ 
/*					This class is to implement IW Message Service						  */
/*----------------------------------------------------------------------------------------*/ 
/* Authors			: KokWee															  */
/* Created			: 20/08/2003														  */
/* Last modified	: 20/08/2003														  */
/******************************************************************************************/

#if !defined(AFX_MESSAGINGSVCDLG_H__69081D69_8AA6_488F_95E5_ADB4494E8FF9__INCLUDED_)
#define AFX_MESSAGINGSVCDLG_H__69081D69_8AA6_488F_95E5_ADB4494E8FF9__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// MessagingSvcDlg.h : header file
//
#include "ReportCtrl.h"
#include "FaxRecipient.h"


#define ACCIDENT			0
#define ROADWORK			1
#define VEHICLEBREAKDOWN	3
#define WEATHER				4
#define OBSTACLE			5
#define ROADBLOCK			7
#define SLOWTRAFFIC			8
#define MISCELLANEOUS		9
#define DIVERSION			11
#define UNATTENDEDVEHICLE	14


/////////////////////////////////////////////////////////////////////////////
// CMessagingSvcDlg dialog

class CMessagingSvcDlg : public CControllableDialog
{
// Construction
public:
	CMessagingSvcDlg(CWnd* pParent = NULL);   // standard constructor

private:
	CString GetLaneBlockDesc(CString LaneBlockage);
	CString GetIRType(int nType);
// Dialog Data
	//{{AFX_DATA(CMessagingSvcDlg)
	enum { IDD = IDD_DLG_MSGSVC };
	CStatic	m_Status;
	CReportCtrl	m_MsgRecipientList;
	CReportCtrl	m_RecipientList;
	CString	m_Message;
	CString	m_sCount;
	//}}AFX_DATA

	CString				 m_MsgLog;
	CString				 m_Sender;
	CString				 m_SenderNo;
	CString				 m_SmsServer;
	RecipientVector		 m_Recipients;
	GroupRecipientVector m_GroupRecipients;

	
	void InitrecipientList();
	void InitMsgContent();
	void GetSenderInfo();
	CString InterpretIR();
	void Reset();
	int SendSingleRecipient(CString phoneNumber, CString message);
	int SendMultipleRecipients(CString phoneNumbers, CString message);

public:
	CString sParentType;
	static CString	m_MsgType;
	static int		m_nIRID;
	static CString	m_nTAID;

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CMessagingSvcDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	CString GetLandMark(CString sEway, int direction, double kilometer);

	// Generated message map functions
	//{{AFX_MSG(CMessagingSvcDlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnMsgAddRecipientButton();
	afx_msg void OnMsgRemoveRecipientButton();
	afx_msg void OnMsgSendButton();
	virtual void OnCancel();
	afx_msg void OnSysCommand(UINT nID, LPARAM lParam);
	afx_msg BOOL OnHelpInfo(HELPINFO* pHelpInfo);
	afx_msg void OnChangeMsgmessageEdit();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_MESSAGINGSVCDLG_H__69081D69_8AA6_488F_95E5_ADB4494E8FF9__INCLUDED_)
