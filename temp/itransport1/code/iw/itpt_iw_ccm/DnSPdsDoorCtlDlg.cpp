// DnSPdsDoorCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: DnSPdsDoorCtlDlg.cpp
//
// Objective: This class implements the controls of tunnel pedestrian door.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "DnSPdsDoorCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDnSPdsDoorCtlDlg dialog


CDnSPdsDoorCtlDlg::CDnSPdsDoorCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CDnSPdsDoorCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDnSPdsDoorCtlDlg)
	m_strCurEast = _T("");
	m_strCurWest = _T("");
	m_strDoorStatus = _T("");
	m_sOpeState = _T("");
	m_nEon = -1;
	m_nWon = -1;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC	= false;
	bTagging= false;
	bPPEdit	= false;
	bDisableVMSLibButton = FALSE;
}


void CDnSPdsDoorCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDnSPdsDoorCtlDlg)
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDW_RES, m_cCDWRes);
	DDX_Control(pDX, IDC_CDE_RES, m_cCDERes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_EAST, m_strCurEast);
	DDX_Text(pDX, IDC_CUR_WEST, m_strCurWest);
	DDX_Text(pDX, IDC_CUR_DOORSTATUS, m_strDoorStatus);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_E_ON, m_nEon);
	DDX_Radio(pDX, IDC_W_ON, m_nWon);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDnSPdsDoorCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CDnSPdsDoorCtlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDnSPdsDoorCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CDnSPdsDoorCtlDlg::OnInitDialog() 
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
		if (strEqType.Compare("cde") == 0) {
			m_nEon = iValSelected;
			m_nWon = -1;
			GetDlgItem(IDC_E_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_E_OFF)->EnableWindow(FALSE);
			GetDlgItem(IDC_W_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_W_OFF)->EnableWindow(FALSE);
		}
		else if (strEqType.Compare("cdw") == 0) {
			m_nEon = -1;
			m_nWon = iValSelected;
			GetDlgItem(IDC_E_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_E_OFF)->EnableWindow(FALSE);
			GetDlgItem(IDC_W_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_W_OFF)->EnableWindow(FALSE);
		}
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
		if (strEqType.Compare("cde") == 0) {
			m_nEon = iValSelected;
			m_nWon = -1;
			GetDlgItem(IDC_W_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_W_OFF)->EnableWindow(FALSE);
		}
		else if (strEqType.Compare("cdw") == 0) {
			m_nEon = -1;
			m_nWon = iValSelected;
			GetDlgItem(IDC_E_ON)->EnableWindow(FALSE);
			GetDlgItem(IDC_E_OFF)->EnableWindow(FALSE);
		}
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_DOOR");	//*YL*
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

void CDnSPdsDoorCtlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_DOOR");	//*YL*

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
	if( (sType.Compare("EquipSingleSelection")==0 )&& (bAddEquipPPlan==TRUE))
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
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan == FALSE))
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
CGlobeVar::ST_PDO CDnSPdsDoorCtlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

#if FALSE
	stCurStatus.Tun_Door_Open   = 0;
	stCurStatus.West_Exit_Light = 1;
	stCurStatus.East_Exit_Light = 0;
#endif

    switch (stCurStatus.Tun_Door_Open)
	{
	case 0:
		m_strDoorStatus = "Closed";
		break;
	case 1:
		m_strDoorStatus = "Opened";
		break;
	default:
		break;
	}

	switch (stCurStatus.East_Exit_Light)
	{
	case 0:
		//m_strCurEast = "On";	//*YL*
		m_strCurEast = "Off";	//*YL*
		m_nEon = 0;				//*YL*
		break;
	case 1:
		//m_strCurEast = "Off";	//*YL*
		m_strCurEast = "On";	//*YL*
		m_nEon = 1;				//*YL*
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

	switch (stCurStatus.West_Exit_Light)
	{
	case 0:
		//m_strCurWest = "On";	//*YL*
		m_strCurWest = "Off";	//*YL*
		m_nWon = 0;				//*YL*
		break;
	case 1:
		//m_strCurWest = "Off";	//*YL*
		m_strCurWest = "On";	//*YL*
		m_nWon = 1;				//*YL*
		break;
	default:
		break;
	}
	
	return stCurStatus;
}

int CDnSPdsDoorCtlDlg::ShowCurrentStatus(CGlobeVar::ST_PDO stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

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

	int cdw_ack,cde_ack; 
	cdw_ack = stTed.cdw_ack;
	cde_ack = stTed.cde_ack;

	if (cdw_ack >= 0 && cdw_ack <= 99 )
		m_cCDWRes.SetWindowText(REPLY_STATE[cdw_ack]); 
	
	if( cde_ack >= 0 && cde_ack <= 99) 
		m_cCDERes.SetWindowText(REPLY_STATE[cde_ack]);

	return nTemp;
}

void CDnSPdsDoorCtlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");
	GetDlgItem(IDC_CUR_DOORSTATUS)->SetWindowText("");
	GetDlgItem(IDC_CUR_EAST)->SetWindowText("");
	GetDlgItem(IDC_CUR_WEST)->SetWindowText("");
	GetDlgItem(IDC_CDE_RES)->SetWindowText("");
	GetDlgItem(IDC_CDW_RES)->SetWindowText("");
}

void CDnSPdsDoorCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDERes.SetWindowText("");	//*YL*
	m_cCDWRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_DOORSTATUS)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_EAST)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_WEST)->SetWindowText(_T(""));
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else
	{
		iShow = SW_SHOW;
	}
	//m_CurIcon.ShowWindow(iShow);
}

void CDnSPdsDoorCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDERes.SetWindowText("");	//*YL*
//	m_cCDWRes.SetWindowText("");	//*YL*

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

	GetDlgItem(IDC_E_ON)->ShowWindow(iShow);
	GetDlgItem(IDC_E_OFF)->ShowWindow(iShow);
	GetDlgItem(IDC_W_ON)->ShowWindow(iShow);
	GetDlgItem(IDC_W_OFF)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CDnSPdsDoorCtlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	m_cCDERes.SetWindowText("");	//*YL*
	m_cCDWRes.SetWindowText("");	//*YL*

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

void CDnSPdsDoorCtlDlg::OnCancel() 
{
	m_cCDERes.SetWindowText("");	//*YL*
	m_cCDWRes.SetWindowText("");	//*YL*

	m_nEon = -1;
	m_nWon = -1;
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CDnSPdsDoorCtlDlg::OnViewGis() 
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
void CDnSPdsDoorCtlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	if (m_nEon >= 0)
	{
		sCommand1.Format("cde%d", m_nEon);
	}
	else
	{
		sCommand1 = "";
	}
	
	if (m_nWon >= 0)
	{
		sCommand2.Format("cdw%d", m_nWon);
	}
	else
	{
		sCommand2 = "";
	}
	
	sMsgValue = sCommand1 + "|" + sCommand2;
	
	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CDnSPdsDoorCtlDlg::SendEquipmentControl(CString sEquipID)
{
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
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
	CEquipCtrlSubDlg::CmdReplyList tReply;

	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	// east exit light control
	if (m_nEon >= 0)
	{
		emasRemoteCtrl.CtrlTypeCode = "cde";
		sMsgValue.Format("%d", m_nEon);
		//if (m_nEon == 0) sMsgValue = "10";		//*YL*	//*YL*
		//if (m_nEon == 1) sMsgValue = "01";		//*YL*	//*YL*
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			
		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "PDO";
			tReply.sEqtID = sEquipID;				//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDERes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*

	Sleep(3);
	// west exit light control
	if (m_nWon >= 0)
	{
		emasRemoteCtrl.CtrlTypeCode = "cdw";
		sMsgValue.Format("%d", m_nWon);
		//if (m_nWon == 0) sMsgValue = "10";		//*YL*	//*YL*
		//if (m_nWon == 1) sMsgValue = "01";		//*YL*	//*YL*
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "PDO";
			tReply.sEqtID = sEquipID;				//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDWRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}

void CDnSPdsDoorCtlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDE") == 0)
			m_cCDERes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDW") == 0)
			m_cCDWRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cCDERes.GetWindowText(str1);
	m_cCDWRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
	   	DelayAwhile();  // version 6.40	
		EnableButton(TRUE);
    }
}
