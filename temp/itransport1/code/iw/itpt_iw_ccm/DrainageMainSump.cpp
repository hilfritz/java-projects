// DrainageMainSump.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: DrainageMainSump.cpp
//
// Objective: This class implements the controls of tunnel drainage
//			  main sump.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "DrainageMainSump.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDrainageMainSump dialog


CDrainageMainSump::CDrainageMainSump(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CDrainageMainSump::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDrainageMainSump)
	m_strCurStatus = _T("");
	m_strCurMode = _T("");
	m_strCurMSWL = _T("");
	m_strCurSCLSI = _T("");
	m_sOpeState = _T("");
	m_nOFF = -1;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC	= false;
	bTagging= false;
	bPPEdit	= false;
	bDisableVMSLibButton = FALSE;
}


void CDrainageMainSump::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDrainageMainSump)
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_CUR_MODE, m_strCurMode);
	DDX_Text(pDX, IDC_CUR_MSWL, m_strCurMSWL);
	DDX_Text(pDX, IDC_CUR_SCLSI, m_strCurSCLSI);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_OFF, m_nOFF);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDrainageMainSump, CDialog)
	//{{AFX_MSG_MAP(CDrainageMainSump)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_BN_CLICKED(IDC_OFF, OnOff)
	ON_BN_CLICKED(IDC_ON, OnOn)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDrainageMainSump message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CDrainageMainSump::OnInitDialog() 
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
		if (strEqType.Compare("cdd") == 0) {
			m_nOFF = iValSelected;
		}
		GetDlgItem(IDC_OFF)->EnableWindow(FALSE);
		GetDlgItem(IDC_ON)->EnableWindow(FALSE);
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
		m_BtnDefault.EnableWindow(FALSE);	//*YL*

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdd") == 0) {
			m_nOFF = iValSelected;
		}
		UpdateData(FALSE);
	}	
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_DRAINAGE");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(TRUE);
		if ((nRes == 2) && (bTagging == false) && bOP)
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;
}

void CDrainageMainSump::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_DRAINAGE");	//*YL*

	if (sType.Compare("Shrink") == 0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID  = sCommand;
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
		m_BtnDefault.EnableWindow(FALSE);	//*YL*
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
		m_BtnDefault.EnableWindow(FALSE);	//*YL*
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
CGlobeVar::ST_TMS CDrainageMainSump::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

#if FALSE
	stCurStatus.Eqt_On = 0;
	stCurStatus.Wlevel = 2;
	stCurStatus.Running_Mode = 0;
	stCurStatus.Clevel = 0;
#endif

	switch (stCurStatus.Eqt_On)
	{
	case 0:
		m_strCurStatus = "Stop";
		break;
	case 1:
		m_strCurStatus = "Start";
		break;
	default:
		break;
	}

	switch (stCurStatus.Wlevel)
	{
	case 0:
		m_strCurMSWL = "Water Level 0";
		break;
	case 1:
		m_strCurMSWL = "Water Level 1";
		break;
	case 2:
		m_strCurMSWL = "Water Level 2";
		break;
	case 3:
		m_strCurMSWL = "Water Level 3";
		break;
	case 4:
		m_strCurMSWL = "Water Level 4";
		break;
	case 5:
		m_strCurMSWL = "Water Level 5";
		break;
	default:
		break;
	}

	switch (stCurStatus.Running_Mode)
	{
	case 0:
		m_strCurMode = "Automatic";
		m_nOFF = 1;		//*YL*
		break;
	case 1:
		m_strCurMode = "Semi-automatic";
		m_nOFF = 0;		//*YL*
		break;
	default: 
		break;
	}
	
	switch (stCurStatus.Clevel)
	{
	case 0:
		m_strCurSCLSI = "water level at or above storage chamber level switch"; 
		break;
	case 1:
		m_strCurSCLSI = "water level below storage chamber level switch"; 
		break;
	default:
		break;
	}
	
    if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

	return stCurStatus;
}

int CDrainageMainSump::ShowCurrentStatus(CGlobeVar::ST_TMS stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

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

	int cdd_ack; 
	cdd_ack = stTed.cdd_ack;
		
	if ( cdd_ack >= 0 && cdd_ack <= 99 )
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);


	return nTemp;
}

void CDrainageMainSump::HideCurrentStatus(BOOL bHide) 
{
	m_cCDDRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));	
		GetDlgItem(IDC_CUR_MSWL)->SetWindowText(_T(""));	
		GetDlgItem(IDC_CUR_SCLSI)->SetWindowText(_T(""));	
		GetDlgItem(IDC_CUR_MODE)->SetWindowText(_T(""));	
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else
	{
		iShow = SW_SHOW;
	}
	//m_CurIcon.ShowWindow(iShow);
}

void CDrainageMainSump::ClearCurrentStatus()
{
	GetDlgItem(IDC_CUR_STATUS)->SetWindowText("");
	GetDlgItem(IDC_CUR_MSWL)->SetWindowText("");
	GetDlgItem(IDC_CUR_SCLSI)->SetWindowText("");
	GetDlgItem(IDC_CUR_MODE)->SetWindowText("");
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
}

void CDrainageMainSump::HideNewStatus(BOOL bHide) 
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

	GetDlgItem(IDC_ON)->ShowWindow(iShow);
	GetDlgItem(IDC_OFF)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CDrainageMainSump::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	bDefaultVal = FALSE;
	CString str = "";
	m_cCDDRes.GetWindowText(str);
	if (str.CompareNoCase("Default Setting") == 0) bDefaultVal = TRUE;

	m_cCDDRes.SetWindowText("");	//*YL*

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
				// Error msg, some status not equal to operational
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

void CDrainageMainSump::OnCancel() 
{
	m_cCDDRes.SetWindowText("");	//*YL*

	m_nOFF = -1;
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CDrainageMainSump::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS",stSendGisTAPos);	
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CDrainageMainSump::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	if (m_nOFF >= 0)
	{
		sCommand1.Format("cdd%d", m_nOFF);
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


void CDrainageMainSump::SendEquipmentControl(CString sEquipID)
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

	// auto-process disable state
	if ((m_nOFF >= 0) || (bDefaultVal == TRUE))
	{
		sMsgValue.Format("%d", m_nOFF);
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "TMS";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		if (bDefaultVal == FALSE) {
			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);		
		}
		else {
			pApp->pITSEquipCtrl->SendDefaultRemoteControl(emasRemoteCtrl);
		}

		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDDRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}


void CDrainageMainSump::DisplayResult(CString sReply)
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


void CDrainageMainSump::OnBtnDefault() 
{
	m_cCDDRes.SetWindowText("Default Setting");
	m_nOFF = 0;
	UpdateData(FALSE);
}


void CDrainageMainSump::OnOff() 
{
	m_cCDDRes.SetWindowText("");
}


void CDrainageMainSump::OnOn() 
{
	m_cCDDRes.SetWindowText("");	
}
