#if !defined(AFX_ELS4DLG_H__4288DBE0_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
#define AFX_ELS4DLG_H__4288DBE0_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
// Els4Dlg.h : header file
//

/////////////////////////////////////////////////////////////////////////////
// CEls4Dlg dialog

#include "EquipCtrlSubDlg.h"
#include "XTabCtrl.h"

#include "TIDControlDlg.h"
#include "TMDControlDlg.h"
#include "TEDControlDlg.h"
#include "TTDControlDlg.h"
#include "TSDControlDlg.h"
#include "TIPStatusDlg.h"
#include "TEPStatusDlg.h"
#include "TTPStatusDlg.h"
#include "TSPStatusDlg.h"
#include "TICStatusDlg.h"

#include "LUSControlDlg.h"
#include "RVMSControlDlg.h"
#include "CVMSControlDlg.h"
#include "VMS1ControlDlg.h"
#include "VMS2ControlDlg.h"
#include "RvmsStatusDlg.h"
#include "CvmsStatusDlg.h"

#include "BlankDlg.h"
#include "ReportUnSort.h"
#include "GlideCurrentStatusDlg.h"
#include "IWErrorLog.h"	// Added by ClassView
#include "IRHandling.h"

class CEls4Dlg : public CDialog
{
	struct IP_Struct{
		CString Plan_ID;
		CString System;
		CString Type;
		CString Equip_ID;
		CString req_id;
		CString Command;
		int     index;
		CString sCode; // use to record the action code
		int ope_status;
		int tagging_status;
		CString cmd_status;
		char First_Char;
		char Second_Char;
		int nAP;

		long ack; // for IP Persistency
		IP_Struct() :
		ack(-1)
		{}
	};
	// Construction

	struct	PPEMASCtrlStruct
	{
		CString		szEqptID;
		CString		szCtrlType;
		CString		szCtrlCmd;
	};


public:
	void SetMainIRType(IW_IR_TYPE type);
	void LockButton(bool bLock);
	void ClearWindow();
	void SetCtlBtnStatus(BOOL bStatus);
	bool CheckEquipDown(int index, CString & sAction, COLORREF &bCurColor);
	CString GetIPStatus();
	void SetIPStatus(BYTE IFM_STATUS);
	void SetManualState(BOOL bState);
	void SetAPID2(long ap_id);
	void SetAPID1(long ap_id);
	void UpdateAPResult(long cmd_id, long reply_code);
	void UpdateIPResult(long cmd_id, long reply_code);
	void InsertRecord(int index);
	void SystemLinkdown(CString sSystem, BOOL bDown);
	void SetActiveIPID(long ip_id);
	void DisablePreIP();
	void FillIPBuffer(long ip_id);
	bool FillIPContents(long ip_id, CIRHandling::CCM_structIPCmd ip_cmd);
	void FillAPContents(long ap_id, CIRHandling::CCM_structAPCmd ap_cmd);

	void InitTab();

    void DisableSimulateIP(bool flag);
    void UpdateAction();

	/* ver 6.33 - IR Printing */
	int CreateContent(CDC *pDC, int YCoor);
	int CreateContent_Ext(CDC *pDC, int YCoor);
	int CreateContent_Ext_2(CDC *pDC, int YCoor);
	int CreateContent_Ext_3(CDC *pDC, int YCoor);

	int CreateContent_Ext_4(CDC *pDC, int YCoor);
	int CreateContent_Ext_5(CDC *pDC, int YCoor);
	int CreateContent_Ext_6(CDC *pDC, int YCoor);
	int CreateContent_Ext_7(CDC *pDC, int YCoor);


	int nIR_ID;
	CEls4Dlg(CWnd* pParent = NULL);   // standard constructor
    void EditKPEParam(int nItem);
	void InitList();
	CEquipCtrlSubDlg m_EquipCtrlSubDlg;

	CGlideCurrentStatusDlg m_GlideCurStatusTab;
	CTEDControlDlg m_TedCurStatusTab;
	CTIDControlDlg m_TidCurStatusTab;
	CTMDControlDlg m_TmdCurStatusTab;
	CTTDControlDlg m_TtdCurStatusTab;
	CTSDControlDlg m_TsdCurStatusTab;
	CLUSControlDlg m_LusCurStatusTab;
	CTIPStatusDlg m_TipCurStatusTab;
	CTEPStatusDlg m_TepCurStatusTab;
	CTTPStatusDlg m_TtpCurStatusTab;
	CTSPStatusDlg m_TspCurStatusTab;
	CTICStatusDlg m_TicCurStatusTab;

	CSTLUSControlDlg m_STLusCurStatusTab;
	CSTSVMSControlDlg m_STSvmsCurStatusTab;
	CSTBVMSControlDlg m_STBvmsCurStatusTab;
	CSTEVMSCtl m_STEvmsCurStatusTab;		//WangDa added for WVT version
	CAVMSControlDlg m_STAvmsCurStatusTab;		//WangDa modified for WVT version
	CWSVLUSControlDlg m_WSVLusCurStatusTab;		//WangDa modified for WVT version
	CSGTLUSCtrlDlg m_SGTLusCurStatusTab;		//Zhenbiao modified for SGT version

	CRvmsStatusDlg m_RvmsCurStatusTab;
	//CRVMSControlDlg m_RvmsCurStatusTab;
	CCvmsStatusDlg m_CvmsCurStatusTab;
	VMS1ControlDlg m_Vms1CurStatusTab;
	VMS2ControlDlg m_Vms2CurStatusTab;


	CBlankDlg      m_BlankCurStatusTab;

// Dialog Data
	//{{AFX_DATA(CEls4Dlg)
	enum { IDD = IDD_DLG_ELS_HANDLING };
	CStatic	m_cIPStatus;
	CComboBox	m_cGComb;
	CComboBox	m_cEComb;
	CComboBox	m_CommandControl;
	CXTabCtrl	m_TabCtl;
	CReportUnSort m_ActionPlanList;
	BOOL	m_bAcceptAll;
	BOOL	m_bRejectAll;
	CComboBox	m_ComboITS;
	CComboBox	m_cITSComb;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CEls4Dlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CEls4Dlg)
	virtual BOOL OnInitDialog();
	afx_msg void OnDelete();
	virtual void OnCancel();
	afx_msg void OnEditCommand();
	afx_msg void OnInsertCommand();
	afx_msg void OnClickApList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnItemchangedApList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnFax();
	virtual void OnOK();
	afx_msg void OnSelchangeEmasIpAction();
	afx_msg void OnSelchangeGlideIpAction();
	afx_msg void OnManualControl();
	afx_msg void OnReload();
	afx_msg void OnSms();
	afx_msg void OnKillfocusApList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnKeydownApList(NMHDR* pNMHDR, LRESULT* pResult);
	afx_msg void OnBtnSimulation();
	afx_msg void OnSelchangeItsIpAction();
	//}}AFX_MSG
	afx_msg LRESULT PopulateComboList(WPARAM wParam, LPARAM lParam);
	DECLARE_MESSAGE_MAP()

private: // function
	void UpdateDelayItem(PPCommandStruct m_IPCmdString, int nIndex);
	void AddToLocalBuffer(PPCommandStruct m_IPCmdString, int index);
	void SaveCmdListToBuffer();
    void SelectedItemChanged();
    void UnSelectedItem(); //yxb 18/07/2005
	CString GetCommandByEqtId(CString eqtId, int index);

private: //member
	void SimulateAP();
	void SimulateIP();
	CString GetObstacleIRType();
	bool IsObstacleFieldEmpty();
	CIWErrorLog log;
	void ClearActiveIPAck(CString sActiveIP);
	IW_IR_TYPE cur_main_ir_type;
	IW_IR_TYPE GetIRMainType();
	bool bLockButton;
	void ClearAllTabs();
	void SelectGLIDETab(int nSelected);
	void SelectEMASTab(int nSelected);
	void SelectEATab(int nSelected);
	void SelectSTTab(int nSelected);

	int nIPCount;
	void UpdateExeResult(long cmd_id, long reply_code);
	void SetActionStatus(int index, int nAction);
	void WriteToLog(CString sMethodName, PPCommandStruct m_IPCmdString);
//	bool bAllowControl;
	void ReloadAPContent();
	void ReloadIPContent();
	bool bReloadingIPList;

	void ProcessGLIDEDown(bool bGLIDEDown);
	void ProcessEMASDown(bool bEMASDown);
	void ProcessEADown(bool bEMASDown);
    void ProcessKPEDown(bool bKPEDown);
	void ProcessSTDown(bool bSTDown);

	bool IsFaxPagePhone(CString sCtrlType);
	CString FormatConvert(CString str, bool IsInTable);
	void InitEMASCombo();

	void InitITSCombo();

	CString GetIFMAPStatusDesc(short nIP_Status);
	CString sIPStatus;
	void DisableGlideCombo();
	int TranslateToDisplayCode(int ReplyCode);
	void InitButtonStatus(BOOL bStatus);
	long lAP_ID2;
	long lAP_ID1;
	long GetAPID2();
	long GetAPID1();
	void ImplementAP();
	CString GetReplyCodeDesc(int iDisplayStatus);
	char GetSecondCharacter(CString sEqt_ID);
	char GetFirstCharacter(CString sEqt_ID);
	int GetOpeStatus(CString sEqt_ID);

	CString RestoreToIWFormat(CString sEqt_Type, CString sCmd);
	CString RestoreToIWFormatST(CString sEqt_Type, CString sCmd);

	CString ConvertToIPFormat(CString sCmd_Str, CString sEqt_Type, CString &sCtrl_Type);
	CString ConvertToIPFormatEA(CString sCmd_Str, CString sEqt_Type);
	CString ConvertToIPFormatEMAS(CString sCmd_Str, CString sEqt_Type);

	CString ConvertToAPFormat(CString sCmd_Str, CString sEqt_Type, CString
			&sCtrl_Type);
	CString ConvertToAPFormatST(CString sCmd_Str, CString sEqt_Type, CString
			&sCtrl_Type);
	CString ConvertToReadableFormat(CString eaTemCmd);
	CString ConvertToReadableEmasFormat(CString emasTemCmd);

	char GetSecondCharacter(int i);
	void ScanActiveIP();
	int DecodeCMDStatus(CString cmd_status);
	void SetInitComboStatus(int index, int nSubItem, CString cmd_status,
			COLORREF bCurColor);
	long GetActiveIPID();
	long lActive_Plan_ID;
	void ImplementIP();
	void EditGLIDEParam(int nItem);
	void UpdateEMASItem(int nItem);
	void UpdateEAItem(int nItem);
	void EditEMASParam(int nItem);
	void EditEAParam(int nItem);

	void EditSTParam(int nItem);
	void UpdateSTItem(int nItem);

	void EditDelayParam(int nItem);
	CString AbbrevNameMapping(CString sTemp);
	void WriteGlideCmdToLocalBuffer(int iCmdSelected);
	void ConvertToLocalBuffer(int nIndex);
	void ConvertToLocalBufferEA(int nIndex);
	void ConvertToLocalBufferST(int nIndex);
	PPCommandStruct	PPCmdTemp;
	CArray<IP_Struct, IP_Struct> IPContentArray;
	CArray<PPCommandStruct, PPCommandStruct>	m_PPCmdLocalBuffer;
	CArray<PPEMASCtrlStruct, PPEMASCtrlStruct>	m_EMASCmdBuffer;
	CArray<PPCommandStruct, PPCommandStruct> PPNewCmdString;
	CArray<PPCommandStruct, PPCommandStruct>	m_PPCmdDetail;

    void UpdateKPEItem(PPCommandStruct m_IPCmdString, int nIndex);

	CIWApp *pApp;
	CMainFrame *pFrame;
	CElsAllView *pElsView;
};

//{{AFX_INSERT_LOCATION}}
// Microsoft Visual C++ will insert additional declarations immediately before the previous line.

#endif // !defined(AFX_ELS4DLG_H__4288DBE0_1EC5_11D7_8CFD_00B0D0A11347__INCLUDED_)
