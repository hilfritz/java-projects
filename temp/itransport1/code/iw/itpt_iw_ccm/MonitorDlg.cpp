// MonitorDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: MonitorDlg.cpp
//
// Objective: This class implements the controls of monitor.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "MonitorDlg.h"
#include "MainFrm.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMonitorDlg dialog


CMonitorDlg::CMonitorDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CMonitorDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CMonitorDlg)
	m_sOpeState = _T("");
	m_sTextToDisplay = _T("");
	//}}AFX_DATA_INIT
}


void CMonitorDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CMonitorDlg)
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_CAMERA_LIST, m_cCameraList);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Text(pDX, IDC_TEXT_TO_DISPLAY, m_sTextToDisplay);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDOK, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CMonitorDlg, CDialog)
	//{{AFX_MSG_MAP(CMonitorDlg)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMonitorDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CMonitorDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	CString sEQT_ID, tempStr;
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;

	m_cCameraList.ResetContent();
	aEMASEqtInfo.RemoveAll();	//*YL*
	if (pApp->pITSEquipCtrl->Get_EqtListITS("DET","EMAS",&aEMASEqtInfo) == FALSE) 
	{
			/*
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + tempStr + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
			*/
	}
	else
	{
		for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
			stEMASEqtInfo = aEMASEqtInfo[j];
			sEQT_ID = stEMASEqtInfo.sEQT_ID;
			m_cCameraList.AddString(sEQT_ID);
		}
	}
	aEMASEqtInfo.RemoveAll();	//*YL*
	if (pApp->pITSEquipCtrl->Get_EqtListITS("PTZ","EMAS", &aEMASEqtInfo) == FALSE) 
	{
			/*
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + tempStr + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
			*/
	}
	else
	{
		for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
			stEMASEqtInfo = aEMASEqtInfo[j];
			sEQT_ID = stEMASEqtInfo.sEQT_ID;
			m_cCameraList.AddString(sEQT_ID);
		}
	}
	aEMASEqtInfo.RemoveAll();	//*YL*
	if (pApp->pITSEquipCtrl->Get_EqtListITS("WEB","EMAS", &aEMASEqtInfo) == FALSE) 
	{
			/*
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Equipment list <Type: " + tempStr + "> load failed ! ";
			Dlg.m_sTitle = "Equipment Control";
			Dlg.DoModal();
			*/
	}
	else
	{
		for (int j = 0; j < aEMASEqtInfo.GetSize(); j++) {
			stEMASEqtInfo = aEMASEqtInfo[j];
			sEQT_ID = stEMASEqtInfo.sEQT_ID;
			m_cCameraList.AddString(sEQT_ID);
		}
	}
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CMonitorDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_MONITOR");	//*YL*

	if (sType.Compare("Shrink") == 0)
	{
		//ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand; // Get Equipment ID
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		if ((nRes == 2) && bOP)			//*YL*
		{
			EnableButton(TRUE);
			m_Default.EnableWindow(TRUE);
		}
		else
		{
			EnableButton(FALSE);
			m_Default.EnableWindow(FALSE);
		}
		return;	
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;

		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
		//ShowCurrentStatus(GetCurrentStatus());
		//HideNewStatus(FALSE);

		//m_Apply.SetWindowText("Add");
		//m_Apply.EnableWindow(TRUE);
		//m_Cancel.ShowWindow(SW_HIDE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		HideCurrentStatus(TRUE);
		EnableButton(TRUE && bOP);
		m_Default.EnableWindow(FALSE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE)) 
	{
		nApplyBehavior = 3;

		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
		//m_Apply.SetWindowText("Add");
		//m_Apply.EnableWindow(TRUE);
		//m_Cancel.ShowWindow(SW_HIDE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		m_Default.EnableWindow(FALSE);
		return;	
	}
	if (sType.Compare("PPViewEdit") == 0)
	{
		return;
	}
	if (sType.Compare("ImplementViewOnly") == 0)
	{
		return;
	}

	if (sType.Compare("Command Reply") == 0)
	{
		DisplayResult(sCommand);
		return;
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
ST_MON CMonitorDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	return stCurStatus;
}

int CMonitorDlg::ShowCurrentStatus(ST_MON stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = stTed.State;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<4)
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[4];

	m_cOpeState.SetWindowText(m_sOpeState);

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);

	int cdd_ack; 
	cdd_ack = stTed.cdd_ack;
		
	if ( cdd_ack >= 0 && cdd_ack <= 99 )
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	
	return nTemp;	
}

void CMonitorDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDDRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_OPE_STATE)->SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CMonitorDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
}

void CMonitorDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDDRes.SetWindowText("");	//*YL*

	int		iShow = SW_HIDE;
	bool	bEnableButton;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		bEnableButton = FALSE;
	}
	else
	{
		iShow = SW_SHOW;
		bEnableButton = TRUE;
	}

	GetDlgItem(IDC_CAMERA_LIST)->ShowWindow(iShow);
	GetDlgItem(IDC_TEXT_TO_DISPLAY)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CMonitorDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;

	m_cCDDRes.SetWindowText("");	//*YL*

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);	
		//EnableButton(FALSE);		//*YL*
		//HideNewStatus(TRUE);		//*YL*
		break;
	case 1:
		AddToCmdList(sSelEquipID);
		m_Apply.EnableWindow(FALSE);
		break;
	case 2:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize; i++)
		{
			pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.State);
			if (nState != 2)
			{
				IWErrorMsgDlg errorDlg;
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode!";
				errorDlg.DoModal();
				return;	
			}
				// error msg, some status not equal to operational
		}

		for (i=0; i<nSize; i++)
		{
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		
		EnableButton(FALSE);
		HideNewStatus(TRUE);
		break;
	// ----------- add  multiple equipment to PP --------------------------- //
	case 3:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize; i++)
		{
			AddToCmdList( pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default: 
		break;
	}
}

void CMonitorDlg::OnCancel() 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_sTextToDisplay = _T("");		//*YL*
	m_cCameraList.SetCurSel(-1);	//*YL*
	UpdateData(FALSE);				//*YL*

	//if (pResponseDlg != NULL)							//*YL*
	//	pResponseDlg->DoAction("Close Window", "");		//*YL*
}

void CMonitorDlg::OnDefault() 
{
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	emasRemoteCtrl.EquipID = sSelEquipID;
	
	emasRemoteCtrl.CtrlTypeCode = "cdd";
	
	if (nApplyBehavior != 2) {							//*YL*
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "MON";
		tReply.sEqtID = sSelEquipID;					//*YL*
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}													//*YL*
	
	pApp->pITSEquipCtrl->SendDefaultRemoteControl(emasRemoteCtrl);

	m_Default.EnableWindow(FALSE);
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CMonitorDlg::AddToCmdList(CString sEquipID)
{
/*
	CString sMsgValue, sCommand1, sCommand2, sCamID;
	// cds control, start/stop control
	CEquipCtrlSubDlg::PPCmdList cmdList;

	int nSel(-1);
	if ((nSel = m_cCameraList.GetCurSel()) >= 0)
	{
		m_cCameraList.GetLBText(nSel, sCamID);
		sCommand1 ="cdd"+ sCamID+","+m_sTextToDisplay;
	}
	
	else
	{
		sCommand1 = "";
		
	}
	
	sMsgValue = sCommand1+"|"+"";
	
	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
	*/
}

void CMonitorDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton(TRUE);	//*YL*

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	int nSel(-1), nLen(-1);
	CString sMsgValue, sCamID;
	
	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	emasRemoteCtrl.EquipID = sEquipID;
	
	if ((nSel = m_cCameraList.GetCurSel()) >= 0)
	{
		m_cCameraList.GetLBText(nSel, sCamID);
		sMsgValue = sCamID+","+m_sTextToDisplay;
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "MON";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDDRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}

void CMonitorDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
	//sCtrlType = sReply.Left(3);
	//sCode = sReply.Mid(3);
	
	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
	}

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
	
}
