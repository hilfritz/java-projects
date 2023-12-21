// VenTunnelSectionCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: VenTunnelSectionCtlDlg.cpp
//
// Objective: This class implements the controls of the tunnel ventilation.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "VenTunnelSectionCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CVenTunnelSectionCtlDlg dialog


CVenTunnelSectionCtlDlg::CVenTunnelSectionCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CVenTunnelSectionCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVenTunnelSectionCtlDlg)
	m_strCurLevel = _T("");
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CVenTunnelSectionCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVenTunnelSectionCtlDlg)
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_CHK_BOX4, m_ChkBox4);
	DDX_Control(pDX, IDC_CHK_BOX3, m_ChkBox3);
	DDX_Control(pDX, IDC_CHK_BOX2, m_ChkBox2);
	DDX_Control(pDX, IDC_CHK_BOX1, m_ChkBox1);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDV_RES, m_cCDVRes);
	DDX_Control(pDX, IDC_VEN_LEVEL, m_comboLevel);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_LEVEL, m_strCurLevel);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CVenTunnelSectionCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CVenTunnelSectionCtlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_CHK_BOX1, OnChkBox1)
	ON_BN_CLICKED(IDC_CHK_BOX2, OnChkBox2)
	ON_BN_CLICKED(IDC_CHK_BOX3, OnChkBox3)
	ON_BN_CLICKED(IDC_CHK_BOX4, OnChkBox4)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_CBN_CLOSEUP(IDC_VEN_LEVEL, OnCloseupVenLevel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CVenTunnelSectionCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CVenTunnelSectionCtlDlg::OnInitDialog() 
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
		if (strEqType.Compare("cdv") == 0) {
			m_comboLevel.SetCurSel(iValSelected-1);
		}
		m_comboLevel.EnableWindow(FALSE);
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
		if (strEqType.Compare("cdv") == 0) {
			m_comboLevel.SetCurSel(iValSelected-1);
		}
		UpdateData(FALSE);
	}	
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC == true)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_VENT");	//*YL*
		//////////////////////////////////////////////////////////////////////////
		// Disable the Tunnel box check box, if this is trigger from GIS command
		//////////////////////////////////////////////////////////////////////////
		SetTunnelBoxCheckBox(FALSE);
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(TRUE);
		if ((nRes == 2) && (bTagging == false) && bOP) 
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CVenTunnelSectionCtlDlg::DoAction(CString sType, CString sCommand)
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
CGlobeVar::ST_TSF CVenTunnelSectionCtlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	switch (stCurStatus.Vlevel)
	{
	case 1:
		m_strCurLevel = "Level 1";
		break;
	case 2:
		m_strCurLevel = "Level 2";
		break;
	case 3:
		m_strCurLevel = "Level 3";
		break;
	case 4:
		m_strCurLevel = "Level 4";
		break;	
	default:							//*YL*
		m_strCurLevel = "Unknown";		//*YL*
		break;							//*YL*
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

int CVenTunnelSectionCtlDlg::ShowCurrentStatus(CGlobeVar::ST_TSF stTed) 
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

	int cdv_ack; 
	cdv_ack = stTed.cdv_ack;

	if ( cdv_ack >= 0 && cdv_ack <= 99)
		m_cCDVRes.SetWindowText(REPLY_STATE[cdv_ack]);
	
	return nTemp;
}

void CVenTunnelSectionCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDVRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_LEVEL)->SetWindowText(_T(""));
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else {
		iShow = SW_SHOW;
	}
}

void CVenTunnelSectionCtlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_CUR_LEVEL)->SetWindowText("");
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDV_RES)->SetWindowText("");
	m_comboLevel.SetCurSel(-1);
}

void CVenTunnelSectionCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDVRes.SetWindowText("");	//*YL*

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

	GetDlgItem(IDC_VEN_LEVEL)->ShowWindow(iShow);
	//m_NewIcon.SetBitmap(oLusBmIcon[BM_UNDEFINED].operator HBITMAP());
	//m_NewIcon.ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CVenTunnelSectionCtlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	bDefaultVal = FALSE;
	CString str = "";
	m_cCDVRes.GetWindowText(str);
	if (str.CompareNoCase("Default Setting") == 0) bDefaultVal = TRUE;

	m_cCDVRes.SetWindowText("");	//*YL*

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

void CVenTunnelSectionCtlDlg::OnCancel() 
{
	m_cCDVRes.SetWindowText("");	//*YL*

	m_comboLevel.SetCurSel(-1);
	UpdateData(FALSE);

	//if (pResponseDlg!=NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CVenTunnelSectionCtlDlg::OnViewGis() 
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
		
		if ( pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CVenTunnelSectionCtlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	if (m_comboLevel.GetCurSel() >= 0)
	{
		sCommand1.Format("cdv%d", m_comboLevel.GetCurSel()+1);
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

void CVenTunnelSectionCtlDlg::SendEquipmentControl(CString sEquipID)
{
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
	if ((m_comboLevel.GetCurSel() >= 0) || (bDefaultVal == TRUE))		//*YL*
	{
		//sMsgValue.Format("%d", m_comboLevel.GetCurSel());				//*YL*
		sMsgValue.Format("%d", m_comboLevel.GetCurSel() + 1);			//*YL*
		emasRemoteCtrl.CtrlTypeCode = "cdv";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "TSF";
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
		if (nApplyBehavior != 2) m_cCDVRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*		
}

void CVenTunnelSectionCtlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDV") == 0)
			m_cCDVRes.SetWindowText(REPLY_STATE[nReply]);
	}

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
}


//*YL*-------------------------------------------------
void CVenTunnelSectionCtlDlg::OnChkBox1() 
{
	CheckBoxHandler();
}


void CVenTunnelSectionCtlDlg::OnChkBox2() 
{
	CheckBoxHandler();	
}


void CVenTunnelSectionCtlDlg::OnChkBox3() 
{
	CheckBoxHandler();	
}


void CVenTunnelSectionCtlDlg::OnChkBox4() 
{
	CheckBoxHandler();	
}


void CVenTunnelSectionCtlDlg::CheckBoxHandler()
{
	CEquipCtrlSubDlg *pParentWnd = (CEquipCtrlSubDlg*)this->GetParent();
	CString sCheckBox = "";

	if (m_ChkBox1.GetCheck() == 1) {
		sCheckBox += "1";
	}
	else {
		sCheckBox += "0";
	}
	
	if (m_ChkBox2.GetCheck() == 1) {
		sCheckBox += "1";
	}
	else {
		sCheckBox += "0";
	}
	
	if (m_ChkBox3.GetCheck() == 1) {
		sCheckBox += "1";
	}
	else {
		sCheckBox += "0";
	}
	
	if (m_ChkBox4.GetCheck() == 1) {
		sCheckBox += "1";
	}
	else {
		sCheckBox += "0";
	}

	if (sCheckBox.Compare("0000") != 0) {
		pParentWnd->DoAction("Lock", "");
		pParentWnd->DoAction("TunnelBox", sCheckBox);
	}
	else {
		pParentWnd->DoAction("Unlock", "");
	}
}


void CVenTunnelSectionCtlDlg::ClrChkBox()
{
	m_ChkBox1.SetCheck(0);
	m_ChkBox2.SetCheck(0);
	m_ChkBox3.SetCheck(0);
	m_ChkBox4.SetCheck(0);
}


void CVenTunnelSectionCtlDlg::OnBtnDefault() 
{
	m_cCDVRes.SetWindowText("Default Setting");
	m_comboLevel.SetCurSel(0);
}


void CVenTunnelSectionCtlDlg::OnCloseupVenLevel() 
{
	m_cCDVRes.SetWindowText("");
}
//*YL*-------------------------------------------------

void CVenTunnelSectionCtlDlg::SetTunnelBoxCheckBox(BOOL status)
{
	GetDlgItem(IDC_CHK_BOX1)->EnableWindow(status);
	GetDlgItem(IDC_CHK_BOX2)->EnableWindow(status);
	GetDlgItem(IDC_CHK_BOX3)->EnableWindow(status);
	GetDlgItem(IDC_CHK_BOX4)->EnableWindow(status);

}
