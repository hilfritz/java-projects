// CameraKPESurveillance.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CameraKPESurveillance.h"

#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCameraKPESurveillance dialog


CCameraKPESurveillance::CCameraKPESurveillance(CWnd* pParent /*=NULL*/)
	:CPMCSDialog (CCameraKPESurveillance::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCameraKPESurveillance)
		// NOTE: the ClassWizard will add member initialization here
	m_sOpeState = _T("");
	
	m_nPosition = 0;

	//}}AFX_DATA_INIT

	bGisEC	= false;
	bPPEdit	= false;
	
}


void CCameraKPESurveillance::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCameraKPESurveillance)
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_COMBO_MONITOR, m_MonitorList);
	DDX_Control(pDX, IDC_POSITION_SEL, m_PositionSel);
	DDX_Control(pDX, IDC_CDP_RES, m_cCDPRes);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDOK, m_Apply);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCameraKPESurveillance, CPMCSDialog)
	//{{AFX_MSG_MAP(CCameraKPESurveillance)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_CBN_EDITCHANGE(IDC_COMBO_MONITOR, OnEditchangeComboMonitor)
	ON_CBN_SELCHANGE(IDC_COMBO_MONITOR, OnSelchangeComboMonitor)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCameraKPESurveillance message handlers

// ----------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CCameraKPESurveillance::OnInitDialog() 
{
	CDialog::OnInitDialog();

	int		iValSelected;
	CString	strEqType, strEqValue;
	
	LoadMonitorList();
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
		HideNewStatus(TRUE);
		EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdp") == 0) {
			m_nPosition = iValSelected;
			m_PositionSel.SetCurSel(m_nPosition-2);
		}
		UpdateData(FALSE);
		m_PositionSel.EnableWindow(FALSE);
	}	
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);
		//m_Apply.EnableWindow(TRUE);
		//m_Apply.SetWindowText("Modify");
		//m_Cancel.ShowWindow(SW_HIDE);
		EnableButton(FALSE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdp") == 0) {
			m_nPosition = iValSelected;
			m_PositionSel.SetCurSel(m_nPosition-2);
		}
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP1 = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VIDEO");		
		BOOL bOP2 = m_FunctionControl.IsFunctionValid("DISABLE_CAMERA_CTRL");	

		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		
		//if (nRes == 2)	EnableButton(TRUE && bOP);							
		//else			EnableButton(FALSE);									

		if (( bOP2 == TRUE) && (bOP1 == TRUE) && (nRes == 1))	
		{
			EnableButton(TRUE);
		}
		else {
			EnableButton(FALSE);
		}
		
		m_ViewGIS.EnableWindow(TRUE);
	}

												

	return TRUE;
}


void CCameraKPESurveillance::DoAction(CString sType, CString sCommand)
{
	BOOL bOP1 = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VIDEO");	
	BOOL bOP2 = m_FunctionControl.IsFunctionValid("DISABLE_CAMERA_CTRL");	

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

	

		if (((bOP2 == TRUE)) && (bOP1 == TRUE) && (nRes == 1))	// nRes ==1 is operational for KPE Equipment
		{
			EnableButton(TRUE);
		}
		else
		{
			EnableButton(FALSE);
		}

		GetDlgItem(IDC_DEFAULT)->EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
		return;	
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;

		ShowCurrentStatus(GetCurrentStatus());
		HideCurrentStatus(FALSE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		//m_Apply.SetWindowText("Add");
		//m_Apply.EnableWindow(TRUE);
		//m_Cancel.ShowWindow(SW_HIDE);
		//GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		HideCurrentStatus(TRUE);

		EnableButton(TRUE && bOP1);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE)) 
	{
		nApplyBehavior = 3;

		HideCurrentStatus(TRUE);
		EnableButton(FALSE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);

		//m_Apply.SetWindowText("Add");
		//m_Apply.EnableWindow(TRUE);
		//m_Cancel.ShowWindow(SW_HIDE);
		//GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);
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
ST_PTZ CCameraKPESurveillance::GetCurrentStatus() 
{

	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));



	UpdateData(FALSE);

	return stCurStatus;
}

int CCameraKPESurveillance::ShowCurrentStatus(ST_PTZ stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str		= stTed.State;
	nTemp	= atoi(str);
/*	if (nTemp>=0 && nTemp<4)
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[4];
*/
    if (nTemp>=0 && nTemp <2){
		if (nTemp==1)  m_sOpeState = pFrame->m_Globe.OPE_STATE[2];
		if (nTemp==0)  m_sOpeState = pFrame->m_Globe.OPE_STATE[0];
	}
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[4];


	m_cOpeState.SetWindowText(m_sOpeState);

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);

	if (stCurStatus.bLock == true)	
	{									
	//	return -1;						
	}
	

	int  cdp_ack;//cdd_ack, 
//	cdd_ack = stTed.cdd_ack;
	cdp_ack = stTed.cdp_ack;
	
	OnSelchangeComboMonitor();
//	if ( cdd_ack >= 0 && cdd_ack <= 99)
//		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	
	if( cdp_ack >= 0 && cdp_ack <= 99) 
		m_cCDPRes.SetWindowText(REPLY_STATE[cdp_ack]);
	
	return nTemp;
}

void CCameraKPESurveillance::HideCurrentStatus(BOOL bHide) 
{
	m_cCDPRes.SetWindowText("");	
	m_cCDDRes.SetWindowText("");

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_OPE_STATE)->SetWindowText(_T(""));

		m_cOpeState.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CCameraKPESurveillance::ClearCurrentStatus()
{
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");

	GetDlgItem(IDC_CDP_RES)->SetWindowText("");
}

void CCameraKPESurveillance::HideNewStatus(BOOL bHide) 
{
	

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


	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CCameraKPESurveillance::OnOK() 
{
	UpdateData(TRUE);

	int		nSel(-1), nSize(-1), nState(-1), i(-1);
	bool	bLockState = false;
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	m_nPosition = m_PositionSel.GetCurSel()+2;
	m_cCDPRes.SetWindowText("");	//*YL*
	m_cCDDRes.SetWindowText("");	//*YL*	

    

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);	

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
			// Error msg, some status not equal to operational
			pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.State);
			if (nState != 1)
			{
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode";
				errorDlg.DoModal();
				return;	
			}

			
			bLockState = stCurStatus.bLock;
			if (bLockState == true)
			{
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment status, some are disabled!";
				errorDlg.DoModal();
				return;	
			}
		}
		for (i=0; i<nSize; i++)
		{
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		
		EnableButton(FALSE);

		break;
	//------------ Add  multiple equipment to PP --------------------------- //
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

void CCameraKPESurveillance::OnCancel() 
{
	m_cCDPRes.SetWindowText("");	//*YL*
	m_cCDDRes.SetWindowText("");	//*YL*	

					//*YL*
	m_nPosition = 0;
	m_PositionSel.SetCurSel(-1);
	m_MonitorList.SetCurSel(-1);

	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CCameraKPESurveillance::OnViewGis() 
{
#define SEL_ALARM_ID 0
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("KPE", stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

void CCameraKPESurveillance::OnDefault() 
{
	m_nPosition = 5;
	m_PositionSel.SetCurSel(m_nPosition-2);
	UpdateData(FALSE);
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CCameraKPESurveillance::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	// cds control, start/stop control
	if (m_nPosition > 1) {
		sCommand1.Format("cdp%d", m_nPosition);
	}
	else {
		sCommand1 = "";
	}
	sMsgValue = sCommand1 + "|" + "";
	
	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}


void CCameraKPESurveillance::SendEquipmentControl(CString sEquipID)
{
	int		nSel(-1);
	CString	sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;

	EnableButton(TRUE);	

	CString sSelEquipID_EMAS =ConvertKPEMonitorID(sSelEquipID);

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}	



	//SendMontiorControl(sEquipID);

	int nCurSel = m_MonitorList.GetCurSel();
	CString sMonitorName = _T("");
	CString sCamID = _T("");
	sMsgValue = _T("");
	
	sCamID = sSelEquipID_EMAS;

	if (nCurSel >= 0) {
		m_MonitorList.GetLBText(nCurSel,sMonitorName);

		sMsgValue = sCamID + ",";
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;

		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = GetMonitorID(sMonitorName);
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	
		if (nApplyBehavior != 2) {										
		     
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "CCTC";
			tReply.sEqtID = sEquipID;									
		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);													
	}
	else {
		if (nApplyBehavior != 2) m_cCDDRes.SetWindowText("Not sent");	
	}


	Sleep(3);
	

   // This function is only availabe for DO/ Admininstrator
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sSelEquipID_EMAS;

	COIPtzCameraLock  LockCamera;

	LockCamera.Set_PTZLockStatus(emasRemoteCtrl.UserID, emasRemoteCtrl.EquipID, 1);	
	
	// cdp control, position control
	//if (m_nPosition >= 0)		
	if (m_nPosition >= 2)		
	{
		emasRemoteCtrl.CtrlTypeCode = "cdp";
		sMsgValue.Format("%d", m_nPosition);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "CCTC";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cCDPRes.SetWindowText("Not sent");	
	}																																		//*YL*
}


void CCameraKPESurveillance::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDP") == 0)
			m_cCDPRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
	}

	//EnableButton(TRUE);
	CString str1, str2;
	m_cCDPRes.GetWindowText(str1);
	m_cCDDRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  // version 6.40
		EnableButton(TRUE);
	}
}


void CCameraKPESurveillance::LoadMonitorList()
{
	CString tempStr = _T("");
	CString sEQT_ID = _T("");
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;

	int nSelDefault(-1);
	m_MonitorList.ResetContent();
	
	tempStr = "MON";
	
	if (pApp->pITSEquipCtrl->Get_VideoMonitorList(&aVideoMonitorInfo) == FALSE) 
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Equipment list <Type: " + tempStr + "> load failed ! ";
		Dlg.m_sTitle = "Equipment Control";
		Dlg.DoModal();
	}
	else
	{
		for (int j = 0; j < aVideoMonitorInfo.GetSize(); j++) 
		{
			sEQT_ID = aVideoMonitorInfo[j].sEQT_NAME;
			m_MonitorList.AddString(sEQT_ID);

			//if ( aVideoMonitorInfo[j].sLOC_DESC.CompareNoCase(pApp->wKStnId) == 0)			
			if ( aVideoMonitorInfo[j].sLOC_DESC.CompareNoCase(pFrame->m_Globe.wKStnId) == 0)	
				nSelDefault = j;
		}
	}
	
	m_MonitorList.SetCurSel(nSelDefault);
//	aVideoMonitorInfo.RemoveAll();

}


void CCameraKPESurveillance::SendMontiorControl(CString sEquipID)
{
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	int nCurSel = m_MonitorList.GetCurSel();
	CString sMonitorName = _T("");
	CString sCamID = _T("");
	CString sMsgValue = _T("");
	
	sCamID = sEquipID;

	if (nCurSel >=0)
		m_MonitorList.GetLBText(nCurSel,sMonitorName);
	else
		return;


	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = GetMonitorID(sMonitorName);
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

	sMsgValue = sCamID+",";
	emasRemoteCtrl.CtrlTypeCode = "cdd";
	emasRemoteCtrl.NewValue = sMsgValue;
	
	pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
}


CString CCameraKPESurveillance::GetMonitorID(CString sName)
{
	CString sMonitorID = _T("");
	for (int j = 0; j < aVideoMonitorInfo.GetSize(); j++) 
	{
		if (sName == aVideoMonitorInfo[j].sEQT_NAME)
		{
			sMonitorID = aVideoMonitorInfo[j].sEQT_ID;
			break;	
		}

	}

	return sMonitorID;
}

void CCameraKPESurveillance::OnEditchangeComboMonitor() 
{
	// TODO: Add your control notification handler code here
	
}

void CCameraKPESurveillance::OnSelchangeComboMonitor() 
{
	ST_MON curMonStatus;

	CString sMonName,sMonID; 
	CGlobeVar::ST_EMASEqtInfoStruct stEMASEqtInfo;

	int nSel = m_MonitorList.GetCurSel();

	m_MonitorList.GetLBText(nSel, sMonName);
	
	for (int i=0; i<aVideoMonitorInfo.GetSize(); i++)
	{
		if (aVideoMonitorInfo.ElementAt(i).sEQT_NAME.CompareNoCase(sMonName) == 0)
		{
			sMonID = aVideoMonitorInfo.ElementAt(i).sEQT_ID;
			break;
		}
	}

	sMonID.TrimLeft();
	sMonID.TrimRight();

	if (sMonID.GetLength() <=0 )
		return; 

	pApp->pITSEquipCtrl->GetEquipStatus(sMonID, (void *)(&curMonStatus));

	
	// TODO: Add your control notification handler code here
	int cdd_ack; 
	cdd_ack = curMonStatus.cdd_ack;
		
	if ( cdd_ack >= 0 && cdd_ack <= 99 )
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
}


// Convert KPE Surveillance Camera ID to EMAS format
CString CCameraKPESurveillance::ConvertKPEMonitorID(CString sID)
{
     return "avptz_49" + sID.Right(3); 
}
