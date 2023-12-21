// AirConControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: AirConControlDlg.cpp
//
// Objective: This class implements the controls of the Air Con equipment
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"

#if !defined(AFX_IW_H__4E1196DB_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#include "IW.h"
#endif

#include "AirConControlDlg.h"

#if !defined(AFX_MAINFRM_H__4E1196DF_01D5_11D7_8CE2_00B0D0A11347__INCLUDED_)
#include "MainFrm.h"
#endif

#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CAirConControlDlg dialog


CAirConControlDlg::CAirConControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CAirConControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CAirConControlDlg)
	m_strCurStatus = _T("");
	m_strCurRI = _T("");
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior       = 0;
	bGisEC               = false;
	bTagging             = false;
	bPPEdit              = false;
	bDisableVMSLibButton = FALSE;
}


void CAirConControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAirConControlDlg)
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDS_RES, m_cCDSRes);
	DDX_Control(pDX, IDC_CDR_RES, m_cCDRRes);
	DDX_Control(pDX, IDC_CHK_TEST, m_RTtest);
	DDX_Control(pDX, IDC_START_STOP_CTL, m_CtlStart);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_CUR_RI, m_strCurRI);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CAirConControlDlg, CDialog)
	//{{AFX_MSG_MAP(CAirConControlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_CBN_CLOSEUP(IDC_START_STOP_CTL, OnCloseupStartStopCtl)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CAirConControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CAirConControlDlg::OnInitDialog() 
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
	if (bDisableVMSLibButton == TRUE)
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		//ShrinkDialog(&m_Mark);
		EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cds") == 0) {
			m_CtlStart.SetCurSel(iValSelected);
		}
		else if (strEqType.Compare("cdr") == 0) {
			m_RTtest.SetCheck(iValSelected);
		}
		m_CtlStart.EnableWindow(FALSE);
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
		m_BtnDefault.EnableWindow(FALSE);	//*YL*

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cds") == 0) {
			m_CtlStart.SetCurSel(iValSelected);
			m_RTtest.EnableWindow(FALSE);
		}
		else if (strEqType.Compare("cdr") == 0) {
			m_CtlStart.EnableWindow(FALSE);
			m_RTtest.SetCheck(iValSelected);
		}
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_AIRCON");	//*YL*
        
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		if ((nRes == 2) && (bTagging == false) && (bOP == TRUE))
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CAirConControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_AIRCON");	//*YL*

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
		HideCurrentStatus(FALSE);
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

		//EnableButton(TRUE);		
		if (bOP == TRUE) {			
			EnableButton(TRUE);	
		}							
		else {						
			EnableButton(FALSE);	
		}							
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
		m_BtnDefault.EnableWindow(FALSE);	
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
CGlobeVar::ST_AIR CAirConControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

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

	switch (stCurStatus.Running)
	{
	case 0:
		m_strCurRI = "Not Running";
		break;
	case 1:
		m_strCurRI = "Running";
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

int CAirConControlDlg::ShowCurrentStatus(CGlobeVar::ST_AIR stTed) 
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
	
	int cds_ack,cdr_ack; 
	cds_ack = stTed.cds_ack;
	cdr_ack = stTed.cdr_ack;

	if (cds_ack >= 0 && cds_ack <= 99 )
	{
		m_cCDSRes.SetWindowText(REPLY_STATE[cds_ack]);
	}
	
	if(cdr_ack >= 0 && cdr_ack <= 99) 
	{
		m_cCDRRes.SetWindowText(REPLY_STATE[cdr_ack]);
	}
	
	return nTemp;
}

void CAirConControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDSRes.SetWindowText("");	//*YL*
	m_cCDRRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_RI)->SetWindowText(_T(""));
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CAirConControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");
	GetDlgItem(IDC_CUR_STATUS)->SetWindowText("");
	GetDlgItem(IDC_CUR_RI)->SetWindowText("");
	GetDlgItem(IDC_CDS_RES)->SetWindowText("");
	GetDlgItem(IDC_CDR_RES)->SetWindowText("");
}

void CAirConControlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDSRes.SetWindowText("");	//*YL*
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

	GetDlgItem(IDC_START_STOP_CTL)->ShowWindow(iShow);
	GetDlgItem(IDC_CHK_TEST)->ShowWindow(iShow);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// Same as OnApply in other functions.
void CAirConControlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cCDSRes.GetWindowText(str);
	if (str.CompareNoCase("Default Setting") == 0) bDefaultVal = TRUE;

	m_cCDSRes.SetWindowText("");	//*YL*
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

void CAirConControlDlg::OnCancel() 
{
	m_cCDSRes.SetWindowText("");	//*YL*
	m_cCDRRes.SetWindowText("");	//*YL*

	m_CtlStart.SetCurSel(-1);
	m_RTtest.SetCheck(0);
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//pResponseDlg->DoAction("Close Window", "");
}

void CAirConControlDlg::OnViewGis() 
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
void CAirConControlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	// cds control, start/stop control
	int nSel(-1);
	nSel = m_CtlStart.GetCurSel();
	if (nSel >= 0)
	{
		sCommand1.Format("cds%d", nSel);
	}
	else
	{
		sCommand1 = "";
	}
	// Run time test
	if (m_RTtest.GetCheck() == 1)
	{
		sCommand2.Format("cdr%d", m_RTtest.GetCheck());
	}
	else
	{
		sCommand2 = "";
	}
	
	sMsgValue = sCommand1 + "|" + sCommand2;
	
	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CAirConControlDlg::SendEquipmentControl(CString sEquipID)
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
	int nSel(-1);
	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;
	nSel = m_CtlStart.GetCurSel();
	// cds control, start/stop control
	if ((nSel >= 0) || (bDefaultVal == TRUE))
	{
		sMsgValue.Format("%d", nSel);
		emasRemoteCtrl.CtrlTypeCode = "cds";
		sMsgValue.Format("%d", nSel);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "AIR";
			tReply.sEqtID = sEquipID;									//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																//*YL*
		
		if (bDefaultVal == FALSE) {
			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		}
		else {
			pApp->pITSEquipCtrl->SendDefaultRemoteControl(emasRemoteCtrl);
		}

		EnableButton(FALSE);											//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDSRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
	
	Sleep(3);
	// Run time test
	if (m_RTtest.GetCheck() == 1)
	{
		emasRemoteCtrl.CtrlTypeCode = "cdr";
		sMsgValue.Format("%d", 1);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "AIR";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*
		
		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDRRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}

void CAirConControlDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
	//sCtrlType = sReply.Left(3);
//	sCode = sReply.Mid(3);
	
	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDR") == 0)
			m_cCDRRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDS") == 0)
			m_cCDSRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cCDRRes.GetWindowText(str1);
	m_cCDSRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  // version 6.40
		EnableButton(TRUE);
	}
}


void CAirConControlDlg::OnBtnDefault() 
{
	m_cCDSRes.SetWindowText("Default Setting");
	m_CtlStart.SetCurSel(1);	
}


void CAirConControlDlg::OnCloseupStartStopCtl() 
{
	m_cCDSRes.SetWindowText("");
	m_cCDRRes.SetWindowText("");	
}
