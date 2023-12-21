// LightBoostGroupDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: LightBoostGroupDlg.cpp
//
// Objective: This class implements the controls of tunnel light boost group.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "LightBoostGroupDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLightBoostGroupDlg dialog


CLightBoostGroupDlg::CLightBoostGroupDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CLightBoostGroupDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CLightBoostGroupDlg)
	m_bChkReset = FALSE;
	m_sState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC	= false;
	bTagging= false;
	bPPEdit	= false;
	bDisableVMSLibButton = FALSE;
}


void CLightBoostGroupDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CLightBoostGroupDlg)
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDB_RES, m_cCDBRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeStatus);
	DDX_Control(pDX, IDC_CHK_RESET, m_cChkReset);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Check(pDX, IDC_CHK_RESET, m_bChkReset);
	DDX_Text(pDX, IDC_OPE_STATE, m_sState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDOK, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CLightBoostGroupDlg, CDialog)
	//{{AFX_MSG_MAP(CLightBoostGroupDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLightBoostGroupDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CLightBoostGroupDlg::OnInitDialog() 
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
		if (strEqType.Compare("cdb") == 0) {
			m_bChkReset = iValSelected;
		}
		GetDlgItem(IDC_CHK_RESET)->EnableWindow(FALSE);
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
		if (strEqType.Compare("cdb") == 0) {
			m_bChkReset = iValSelected;
		}
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LIGHTING");	//*YL*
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

void CLightBoostGroupDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LIGHTING");	//*YL*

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
ST_BLG CLightBoostGroupDlg::GetCurrentStatus()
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

	return stCurStatus;
}


int CLightBoostGroupDlg::ShowCurrentStatus(ST_BLG stBlg)
{
	int nRes = atoi(stBlg.State);
	if (nRes>=0 && nRes<4)
		m_sState = pFrame->m_Globe.OPE_STATE[nRes];
	else
		m_sState = pFrame->m_Globe.OPE_STATE[4];

	m_TagMode.SetWindowText(GetTaggingDesc(stBlg.tagging));	//*YL*

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);

	int cdb_ack; 
	cdb_ack = stBlg.cdb_ack;

	if ( cdb_ack >= 0 && cdb_ack <= 99)
		m_cCDBRes.SetWindowText(REPLY_STATE[cdb_ack]);
	return nRes;
}


void CLightBoostGroupDlg::HideCurrentStatus(BOOL bHide)
{
	m_cCDBRes.SetWindowText("");	//*YL*

	if (bHide)	{							//*YL*
		//m_cOpeStatus.ShowWindow(SW_HIDE);	//*YL*
		m_cOpeStatus.SetWindowText(_T(""));	//*YL*
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}										//*YL*
	//else									//*YL*
		//m_cOpeStatus.ShowWindow(SW_SHOW);	//*YL*
}


void CLightBoostGroupDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDB_RES)->SetWindowText("");
}


void CLightBoostGroupDlg::HideNewStatus(BOOL bHide)
{
//	m_cCDBRes.SetWindowText("");	//*YL*

	int		iShow = SW_HIDE;
	bool	bEnableButton;
	
	if (bHide)
	{
		m_cChkReset.ShowWindow(SW_HIDE);
		bEnableButton = FALSE;
	}
	else
	{
		m_cChkReset.ShowWindow(SW_SHOW);
		bEnableButton = TRUE;
	}

	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CLightBoostGroupDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	m_cCDBRes.SetWindowText("");	//*YL*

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
			nState = atoi(stCurStatus.State);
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

void CLightBoostGroupDlg::OnCancel() 
{
	m_cCDBRes.SetWindowText("");	//*YL*

	m_bChkReset = FALSE;
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CLightBoostGroupDlg::OnViewGis() 
{
#define	SEL_ALARM_ID	0
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		CString sEqtID;
		CEquipCtrlSubDlg *pDlg;
		CEquipControlAllDlg *pAllDlg;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		
		pDlg	= (CEquipCtrlSubDlg*)(this->GetParent());
		pAllDlg	= (CEquipControlAllDlg*) (pDlg->GetParent());
		
		int nSel = pAllDlg->m_EquipList.GetFirstSelectedItem(-1);
		if (nSel < 0) 
		{
			return;
		}
		
		sEqtID = pAllDlg->m_EquipList.GetItemText(nSel, SEL_ALARM_ID);
		stSendGisTAPos.sEqtID = sEqtID;
		
		if (pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS", stSendGisTAPos);	
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CLightBoostGroupDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2,sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	if (m_bChkReset == 1)
	{
		sCommand1.Format("cdb%d", m_bChkReset);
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

void CLightBoostGroupDlg::SendEquipmentControl(CString sEquipID)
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
	
	if (m_bChkReset == 1)
	{
		emasRemoteCtrl.CtrlTypeCode = "cdb";
		sMsgValue.Format("%d", m_bChkReset);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "BLG";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDBRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}

void CLightBoostGroupDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDB") == 0)
			m_cCDBRes.SetWindowText(REPLY_STATE[nReply]);
	}

    DelayAwhile();  // version 6.40
	EnableButton(TRUE);
}
