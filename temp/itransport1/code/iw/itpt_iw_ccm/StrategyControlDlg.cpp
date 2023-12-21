// StrategyControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: StrategyControlDlg.cpp
//
// Objective: This class implements the control of Strategy
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "StrategyControlDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CStrategyControlDlg dialog


CStrategyControlDlg::CStrategyControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CStrategyControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CStrategyControlDlg)
	m_sCurMode = _T("");
	m_nActiveMode = -1;
	//}}AFX_DATA_INIT
	nApplyBehavior = 0;
	bDisableVMSLibButton = FALSE;
}


void CStrategyControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CStrategyControlDlg)
	DDX_Control(pDX, IDC_CAC_RES, m_cCACRes);
	DDX_Control(pDX, IDC_DEACTIVATE, m_cNewMode);
	DDX_Control(pDX, IDC_CUR_MODE, m_cCurMode);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_MODE, m_sCurMode);
	DDX_Radio(pDX, IDC_DEACTIVATE, m_nActiveMode);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDOK, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CStrategyControlDlg, CDialog)
	//{{AFX_MSG_MAP(CStrategyControlDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CStrategyControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
void CStrategyControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE);	//*YL*

	if ((sType.Compare("EquipSingleSelection")==0)&& (bAddEquipPPlan == FALSE))
	{
		nApplyBehavior = 0;							//*YL*
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();	//*YL*
		sSelEquipID = sCommand;

		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		
		//EnableButton(TRUE);		//*YL*
		if (bOP == TRUE) {			//*YL*
			EnableButton(TRUE);		//*YL*
		}							//*YL*
		else {						//*YL*
			EnableButton(FALSE);	//*YL*
		}							//*YL*
		
		return;	
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan == TRUE))
	{
		nApplyBehavior = 1;
		HideCurrentStatus(TRUE);
		return;	
	}
	//if (sType.Compare("EquipMultiSelections")==0)								//*YL*
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))	//*YL*
	{
		nApplyBehavior = 2;							//*YL*
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();	//*YL*
		HideCurrentStatus(TRUE);
		
		//EnableButton(TRUE);		//*YL*
		if (bOP == TRUE) {			//*YL*
			EnableButton(TRUE);		//*YL*
		}							//*YL*
		else {						//*YL*
			EnableButton(FALSE);	//*YL*
		}							//*YL*

		return;	
	}
	//if (sType.Compare("EquipNoSelection")==0)									//*YL*
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE))	//*YL*
	{
		nApplyBehavior = 3;		//*YL*
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
		return;	
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
		return;	
	}
	if (sType.Compare("PPViewEdit") == 0)
	{
		return;
	}
	if (sType.Compare("ImplementViewOnly") == 0)
	{
		bDisableVMSLibButton = TRUE;
		return;
	}

	//*YL*-------------------------------------------------------
	if (sType.Compare("Command Reply") == 0)
	{
		DisplayResult(sCommand);
		return;
	}
	//*YL*-------------------------------------------------------
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
ST_STG CStrategyControlDlg::GetCurrentStatus()
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	return stCurStatus;
}

void CStrategyControlDlg::ShowCurrentStatus(ST_STG stStg)
{
	if (stStg.GetSac() == 0)
	{
		m_sCurMode = "Deactivation";
	}
	else
	{
		m_sCurMode = "Activation";
	}

	int cdr_ack; 
	cdr_ack = stStg.cdr_ack;
	
	if ( cdr_ack >= 0 && cdr_ack <= 99 )
		m_cCACRes.SetWindowText(REPLY_STATE[cdr_ack]);
	
	UpdateData(FALSE);
}

void CStrategyControlDlg::HideCurrentStatus(BOOL bHide)
{
	m_cCACRes.SetWindowText("");	//*YL*

	if (bHide)
	{
		m_cCurMode.SetWindowText(_T(""));
		//m_cOpeState.SetWindowText(_T(""));
	}
	else
	{
		
	}
}

void CStrategyControlDlg::HideNewStatus(BOOL bHide)
{
//	m_cCACRes.SetWindowText("");	//*YL*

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

	m_cNewMode.ShowWindow(iShow);
	GetDlgItem(IDC_ACTIVATION)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CStrategyControlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	m_cCACRes.SetWindowText("");	//*YL*

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);
		//EnableButton(FALSE);		//*YL*
		//HideNewStatus(TRUE);	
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
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		
		EnableButton(FALSE);
		break;
	case 3:
		pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
		nSize = pDlg->sSelIDArray.GetSize();

		for (i=0; i<nSize; i++)	{
			AddToCmdList( pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;

	default: 
		break;
	}
	//*YL*-----------------------------------------------------------------
}

void CStrategyControlDlg::OnCancel() 
{
	m_cCACRes.SetWindowText("");	//*YL*
	//EnableButton(FALSE);			//*YL*
	//HideNewStatus(TRUE);			//*YL*
	m_nActiveMode = -1;				//*YL*
	UpdateData(FALSE);				//*YL*
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
//*YL*-----------------------------------------------------------------
void CStrategyControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	if (m_nActiveMode >= 0)
	{
		sCommand1.Format("cac%d", m_nActiveMode);
	}
	else {
		sCommand1 = "";
	}

	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CStrategyControlDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton(TRUE);	//*YL*

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	
	if (m_nActiveMode >= 0)	{
		sMsgValue.Format("%d", m_nActiveMode);
		emasRemoteCtrl.CtrlTypeCode = "cac";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		pApp->pITSEquipCtrl->SendStrategyControl(emasRemoteCtrl);	//*YL*
	}

	EnableButton(FALSE);	
}

void CStrategyControlDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);
	
	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CAC") == 0)
			m_cCACRes.SetWindowText(REPLY_STATE[nReply]);
	}
	
	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
}
//*YL*-----------------------------------------------------------------

