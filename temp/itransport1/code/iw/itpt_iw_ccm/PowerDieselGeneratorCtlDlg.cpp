// PowerDieselGeneratorCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: PowerDieselGeneratorCtlDlg.cpp
//
// Objective: This class implements the controls of power diesel generator.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "PowerDieselGeneratorCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CPowerDieselGeneratorCtlDlg dialog


CPowerDieselGeneratorCtlDlg::CPowerDieselGeneratorCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CPowerDieselGeneratorCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CPowerDieselGeneratorCtlDlg)
	m_strCurCBC = _T("");
	m_strCurGAM = _T("");
	m_strCurGRI = _T("");
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC = false;
	bTagging = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;
}


void CPowerDieselGeneratorCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPowerDieselGeneratorCtlDlg)
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDR_RES, m_cCDRRes);
	DDX_Control(pDX, IDC_RESET, m_RTtest);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_CBC, m_strCurCBC);
	DDX_Text(pDX, IDC_CUR_GAM, m_strCurGAM);
	DDX_Text(pDX, IDC_CUR_GRI, m_strCurGRI);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CPowerDieselGeneratorCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CPowerDieselGeneratorCtlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CPowerDieselGeneratorCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CPowerDieselGeneratorCtlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	int		iValSelected;
	CString	strEqType, strEqValue;
	
	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		EnableButton(FALSE);
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	else
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdr") == 0) {
			m_RTtest.SetCheck(iValSelected);
		}
		m_RTtest.EnableWindow(FALSE);
		UpdateData(FALSE);
	}	
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		m_Apply.EnableWindow(TRUE);
		m_Apply.SetWindowText("Modify");
		m_Cancel.ShowWindow(SW_HIDE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdr") == 0) {
			m_RTtest.SetCheck(iValSelected);
		}
		UpdateData(FALSE);
	}	
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_POWER");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(TRUE);
		if ( (nRes == 2) && (bTagging == false) && bOP) 
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;
}

void CPowerDieselGeneratorCtlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_POWER");	//*YL*

	if (sType.Compare("Shrink") == 0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		//if ( (nRes == 2) && (bTagging == false))					//*YL*
		if ((nRes == 2) && (bTagging == false) && (bOP == TRUE))	//*YL*
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		return;	
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;

		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_ViewGIS.EnableWindow(TRUE);
		return;
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
		HideCurrentStatus(TRUE);

		//EnableButton(TRUE);		//*YL*
		if (bOP == TRUE) {			//*YL*
			EnableButton(TRUE);		//*YL*
		}							//*YL*
		else {						//*YL*
			EnableButton(FALSE);	//*YL*
		}							//*YL*
		m_ViewGIS.EnableWindow(FALSE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE)) 
	{
		nApplyBehavior = 3;

		HideCurrentStatus(TRUE);
		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("PPViewEdit") == 0)
	{
		nApplyBehavior = 1;
		bPPEdit = true;
		CEquipCtrlSubDlg::ppCmdList.RemoveAll();

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;	
	}
	if (sType.Compare("ImplementViewOnly") == 0)
	{
   		bDisableVMSLibButton = TRUE;

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;
	}

	if (sType.Compare("Command Reply") == 0)
	{
		DisplayResult(sCommand);
		return;
	}
	if (sType.Compare("GIS_EC") == 0)
	{
		nApplyBehavior = 0;
		bGisEC = true;
		sSelEquipID = sCommand;
		return;
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::ST_GEN CPowerDieselGeneratorCtlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

#if FALSE
	stCurStatus.Cir_Brk = 0;
	stCurStatus.Gen_Mode = 1;
	stCurStatus.Gen_Running = 0;
#endif
	switch (stCurStatus.Cir_Brk)
	{
	case 0:
		m_strCurCBC  = "Closed";
		break;
	case 1:
		m_strCurCBC  = "Opened";
		break;
	case 2:
		m_strCurCBC  = "Undefined";
		break;
	default: 
		break;
	}

	switch (stCurStatus.Gen_Mode)
	{
	case 0:
		m_strCurGAM  = "Not Automatic";
		break;
	case 1:
		m_strCurGAM  = "Automatic";
		break;
	default: 
		break;
	}

	switch (stCurStatus.Gen_Running)
	{
	case 0:
		m_strCurGRI  = "Not Running";
		break;
	case 1:
		m_strCurGRI  = "Running";
		break;
	default: 
		break;
	}

	return stCurStatus;
}

int CPowerDieselGeneratorCtlDlg::ShowCurrentStatus(CGlobeVar::ST_GEN stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

	OnCancel();			//*YL*

	str = stTed.stat;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<4)
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[4];

	m_cOpeState.SetWindowText(m_sOpeState);
	m_TagMode.SetWindowText(GetTaggingDesc(stTed.tagging));	//*YL*

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);

	int cdr_ack; 
	cdr_ack = stTed.cdr_ack;

	if ( cdr_ack >= 0 && cdr_ack <= 99)
		m_cCDRRes.SetWindowText(REPLY_STATE[cdr_ack]);

	return nTemp;
}

void CPowerDieselGeneratorCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDRRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_CBC)->SetWindowText(_T(""));	
		GetDlgItem(IDC_CUR_GAM)->SetWindowText(_T(""));	
		GetDlgItem(IDC_CUR_GRI)->SetWindowText(_T(""));	
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else {
		iShow = SW_SHOW;
	}
	//m_CurIcon.ShowWindow(iShow);
}

void CPowerDieselGeneratorCtlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_CUR_CBC)->SetWindowText("");
	GetDlgItem(IDC_CUR_GAM)->SetWindowText("");
	GetDlgItem(IDC_CUR_GRI)->SetWindowText("");
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDR_RES)->SetWindowText("");

}

void CPowerDieselGeneratorCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDRRes.SetWindowText("");	//*YL*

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

	GetDlgItem(IDC_RESET)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CPowerDieselGeneratorCtlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	m_cCDRRes.SetWindowText("");	//*YL*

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
			pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.stat);
			if (nState != 2)
			{
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode!";
				errorDlg.DoModal();
				return;	
			}
		}

		for (i=0; i<nSize; i++)
		{
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		
		EnableButton(FALSE);
		//HideNewStatus(TRUE);
		break;
	// ----------- Add  multiple equipment to PP --------------------------- //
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

void CPowerDieselGeneratorCtlDlg::OnCancel() 
{
	m_cCDRRes.SetWindowText("");	//*YL*

	m_RTtest.SetCheck(0);
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CPowerDieselGeneratorCtlDlg::OnViewGis() 
{
#define SEL_ALARM_ID	0
	if (pFrame->bSocketConnected)//if GIS is ready
	{		
		CString sEqtID;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		
		if (bGisEC || bPPEdit || bDisableVMSLibButton)
		{
			stSendGisTAPos.sEqtID = sSelEquipID;
		}
		else
		{
			CEquipCtrlSubDlg *pDlg;
			CEquipControlAllDlg *pAllDlg;
			
			pDlg	= (CEquipCtrlSubDlg*)(this->GetParent());
			pAllDlg	= (CEquipControlAllDlg*) (pDlg->GetParent());
			
			int nSel = pAllDlg->m_EquipList.GetFirstSelectedItem(-1);
			if (nSel < 0)
			{
				return;
			}
			
			sEqtID = pAllDlg->m_EquipList.GetItemText(nSel, SEL_ALARM_ID);
			stSendGisTAPos.sEqtID = sEqtID;	
		}
		
		if (pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS", stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CPowerDieselGeneratorCtlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	if (m_RTtest.GetCheck() == 1)
	{
		sCommand1.Format("cdr%d", m_RTtest.GetCheck());
	}
	
	else
	{
		sCommand1 = "";
	}
	
	sMsgValue = sCommand1 + "|" + "";

	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CPowerDieselGeneratorCtlDlg::SendEquipmentControl(CString sEquipID)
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

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	
	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (m_RTtest.GetCheck() == 1)
	{
		sMsgValue.Format("%d", 1);
		emasRemoteCtrl.CtrlTypeCode = "cdr";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "GEN";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDRRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*		
}

void CPowerDieselGeneratorCtlDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
//	sCtrlType = sReply.Left(3);
//	sCode = sReply.Mid(3);

	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDR") == 0)
			m_cCDRRes.SetWindowText(REPLY_STATE[nReply]);
	}

    DelayAwhile();  // version 6.40
	EnableButton(TRUE);
}
