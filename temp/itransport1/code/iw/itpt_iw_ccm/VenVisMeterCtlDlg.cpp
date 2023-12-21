// VenVisMeterCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: VenVisMeterCtlDlg.cpp
//
// Objective: This class implements the controls of the tunnel visibility
//			  meter.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "VenVisMeterCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CVenVisMeterCtlDlg dialog


CVenVisMeterCtlDlg::CVenVisMeterCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CVenVisMeterCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVenVisMeterCtlDlg)
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT
	nApplyBehavior = 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CVenVisMeterCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVenVisMeterCtlDlg)
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDT_RES, m_cCDTRes);
	DDX_Control(pDX, IDC_CHK_START_TEST, m_cStart);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CVenVisMeterCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CVenVisMeterCtlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CVenVisMeterCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CVenVisMeterCtlDlg::OnInitDialog() 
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
		if (strEqType.Compare("cdt") == 0) {
			m_cStart.SetCheck(iValSelected);
		}
		m_cStart.EnableWindow(FALSE);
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
		if (strEqType.Compare("cdt") == 0) {
			m_cStart.SetCheck(iValSelected);
		}
		UpdateData(FALSE);
	}	
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC == true)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_VENT");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(TRUE);
		if((nRes == 2) && (bTagging == false) && bOP) 
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CVenVisMeterCtlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_VENT");	//*YL*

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
CGlobeVar::ST_VIS CVenVisMeterCtlDlg::GetCurrentStatus() 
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
	stCurStatus.Start_Dir = 1;

	switch (stCurStatus.Start_Dir)
	{
	case 0:
		m_strCurDir = "Forward";
		break;
	case 1:
		m_strCurDir = "Reverse";
		break;
	default:
		break;
	}
#endif

	return stCurStatus;
}

int CVenVisMeterCtlDlg::ShowCurrentStatus(CGlobeVar::ST_VIS stTed) 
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
	
	int cdt_ack; 
	cdt_ack = stTed.cdt_ack;
	
	if ( cdt_ack >= 0 && cdt_ack <= 99 )
		m_cCDTRes.SetWindowText(REPLY_STATE[cdt_ack]);
	
	return nTemp;
}

void CVenVisMeterCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDTRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		//GetDlgItem(IDC_CUR_AFDDIR)->SetWindowText(_T(""));	//*YL*
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CVenVisMeterCtlDlg::ClearCurrentStatus()
{
	//GetDlgItem(IDC_CUR_AFDDIR)->SetWindowText("");	//*YL*
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDT_RES)->SetWindowText("");
}

void CVenVisMeterCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDTRes.SetWindowText("");	//*YL*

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

	GetDlgItem(IDC_CHK_START_TEST)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CVenVisMeterCtlDlg::OnOK() 
{
	UpdateData(TRUE);
	
	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	m_cCDTRes.SetWindowText("");	//*YL*
	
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
			AddToCmdList(pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default: 
		break;
	}
}

void CVenVisMeterCtlDlg::OnCancel() 
{
	m_cCDTRes.SetWindowText("");	//*YL*

	m_cStart.SetCheck(0);
	UpdateData(FALSE);

	//if (pResponseDlg!=NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}


void CVenVisMeterCtlDlg::OnViewGis() 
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
void CVenVisMeterCtlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	if (m_cStart.GetCheck() == 1)
	{
		sCommand1.Format("cdt%d", m_cStart.GetCheck());
	}
	else
	{
		sCommand1 = "";
	}
	
	sMsgValue = sCommand1 + "|" + "";
	
	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CVenVisMeterCtlDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton(TRUE);	//*YL*

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.DoModal();
		return;
	}
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	// ventilation level control
	if (m_cStart.GetCheck() == 1)
	{
		sMsgValue.Format("%d", 1);
		emasRemoteCtrl.CtrlTypeCode = "cdt";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "VIS";
			tReply.sEqtID = sEquipID;									//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);											//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDTRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*					
}

void CVenVisMeterCtlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDT") == 0)
			m_cCDTRes.SetWindowText(REPLY_STATE[nReply]);
	}

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
	
}
