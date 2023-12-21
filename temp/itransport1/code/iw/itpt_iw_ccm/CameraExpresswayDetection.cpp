// CameraExpresswayDetection.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: CameraExpresswayDetection.cpp
//
// Objective: This class implements the controls of the expressway
//			  detection cameras (message display on monitor)
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Leong HC  - implement Button controls (PP not implemented)
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "CameraExpresswayDetection.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCameraExpresswayDetection dialog


CCameraExpresswayDetection::CCameraExpresswayDetection(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CCameraExpresswayDetection::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCameraExpresswayDetection)
	m_sOpeState = _T("");
	m_sPI = _T("");
	m_sQLE = _T("");
	//}}AFX_DATA_INIT

	bGisEC = false;
}


void CCameraExpresswayDetection::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCameraExpresswayDetection)
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_COMBO_MONITOR, m_MonitorList);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Text(pDX, IDC_PRESENCE_INCIDENT, m_sPI);
	DDX_Text(pDX, IDC_QUE_LEN_EXCEED, m_sQLE);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCameraExpresswayDetection, CDialog)
	//{{AFX_MSG_MAP(CCameraExpresswayDetection)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCameraExpresswayDetection message handlers
/////////////////////////////////////////////////////////////////////////////

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CCameraExpresswayDetection::OnInitDialog() 
{
	CDialog::OnInitDialog();
/*	
	if (bDisableVMSLibButton == FALSE)
	{
		EnableButton(FALSE);
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
	}
	else
	{
		ShowCurrentStatus(GetCurrentStatus());
		ShrinkDialog(&m_Mark);
	}
*/
	int nRes = ShowCurrentStatus(GetCurrentStatus());
	if (nRes == 2)
	{
		GetDlgItem(IDOK)->EnableWindow(TRUE);
	}
	else
	{
		GetDlgItem(IDOK)->EnableWindow(FALSE);
	}
	
	LoadMonitorList();
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CCameraExpresswayDetection::DoAction(CString sType, CString sCommand)
{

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


//	if (sType.Compare("Shrink") == 0)
//	{
//		//ShrinkDialog(&m_Mark);
//		return;
//	}
//	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
//	{
//		nApplyBehavior = 0;
//		sSelEquipID = sCommand; // Get Equipment ID
//
//		ClearCurrentStatus();
//		int nRes = ShowCurrentStatus(GetCurrentStatus());
//		HideNewStatus(FALSE);
//		m_ViewGIS.EnableWindow(TRUE);
//		return;	
//	}
//	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
//	{
//		nApplyBehavior = 1;
//		sSelEquipID = sCommand;
//
//		HideCurrentStatus(TRUE);
//		HideNewStatus(FALSE);
//
//		m_ViewGIS.EnableWindow(FALSE);
//		return;	
//	}
//	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
//	{
//		nApplyBehavior = 2;
//		HideCurrentStatus(TRUE);
//		//EnableButton(TRUE);
//		m_ViewGIS.EnableWindow(FALSE);
//		return;	
//	}
//	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE)) 
//	{
//		nApplyBehavior = 3;
//
//		HideCurrentStatus(TRUE);
//		//EnableButton(TRUE);
//		//m_Apply.SetWindowText("Add");
//		//m_Cancel.SetWindowText("Close");
//		m_ViewGIS.EnableWindow(FALSE);
//		return;
//	}
//	if (sType.Compare("EquipNoSelection") == 0)
//	{
//		HideCurrentStatus(TRUE);
//		HideNewStatus(TRUE);
//		
//		//EnableButton(FALSE);
//		m_ViewGIS.EnableWindow(FALSE);
//		return;	
//	}
//	if (sType.Compare("PPViewEdit") == 0)
//	{
//		return;	
//	}
//	if (sType.Compare("ImplementViewOnly") == 0)
//	{
//   		bDisableVMSLibButton = TRUE;
//
//		sSelEquipID = sCommand;
//		return;
//	}


}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
ST_DET CCameraExpresswayDetection::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));
	
	switch (stCurStatus.bSti)
	{
	case 0:
		m_sPI = "false";
		break;
	case 1:
		m_sPI = "true";
		break;
	}

	switch (stCurStatus.bStq)
	{
	case 0:
		m_sQLE = "false";
		break;
	case 1:
		m_sQLE = "true";
		break;
	}

	return stCurStatus;

#if FALSE
	stCurStatus.Eqt_On = 0;
    stCurStatus.Running = 1;
	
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

	return stCurStatus;
#endif
}

int CCameraExpresswayDetection::ShowCurrentStatus(ST_DET stTed) 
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
	{
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	}

	return nTemp;	
}

void CCameraExpresswayDetection::HideCurrentStatus(BOOL bHide) 
{
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		//GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
		//GetDlgItem(IDC_CUR_RI)->SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	//m_CurIcon.ShowWindow(iShow);
}

void CCameraExpresswayDetection::ClearCurrentStatus()
{
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_PRESENCE_INCIDENT)->SetWindowText("");
	GetDlgItem(IDC_QUE_LEN_EXCEED)->SetWindowText("");	
}

void CCameraExpresswayDetection::HideNewStatus(BOOL bHide) 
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

	//GetDlgItem(IDC_START_STOP_CTL)->ShowWindow(iShow);
	//GetDlgItem(IDC_CHK_TEST)->ShowWindow(iShow);
	//EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.

void CCameraExpresswayDetection::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);	
		HideNewStatus(TRUE);
		break;
	case 1:
//		AddToCmdList(sSelEquipID);
//		m_Apply.EnableWindow(FALSE);
		break;
	case 2:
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

/*
void CCameraExpresswayDetection::OnCancel() 
{
	if (pResponseDlg!=NULL)
		pResponseDlg->DoAction("Close Window", "");	
}
*/

void CCameraExpresswayDetection::OnViewGis() 
{
#define SEL_ALARM_ID	0
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		CString sEqtID;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		
		if (bGisEC)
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
			if (nSel <0) 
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
void CCameraExpresswayDetection::AddToCmdList(CString sEquipID)
{

}

//////////////////////////////////////////////////////////////////////////
// This added 11/10/2004 by Chen Yinghe, GIS remote control detection camera
//////////////////////////////////////////////////////////////////////////

void CCameraExpresswayDetection::SendEquipmentControl(CString sEquipID)
{
	int		nSel(-1);
	CString	sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}	


	int nCurSel = m_MonitorList.GetCurSel();
	CString sMonitorName = _T("");
	CString sCamID = _T("");
	sMsgValue = _T("");
	
	sCamID = sEquipID;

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
			tReply.sAbbreveName = "DET";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		GetDlgItem(IDOK)->EnableWindow(FALSE);
											
	}
	else {
		if (nApplyBehavior != 2) m_cCDDRes.SetWindowText("Not sent");	
	}

}

//////////////////////////////////////////////////////////////////////////
// This added 11/10/2004 by Chen Yinghe, GIS remote control detection camera
//////////////////////////////////////////////////////////////////////////

void CCameraExpresswayDetection::LoadMonitorList()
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

			//if ( aVideoMonitorInfo[j].sLOC_DESC.CompareNoCase(pApp->wKStnId) == 0)			//*YL*
			if ( aVideoMonitorInfo[j].sLOC_DESC.CompareNoCase(pFrame->m_Globe.wKStnId) == 0)	//*YL*
				nSelDefault = j;
		}
	}
	
	m_MonitorList.SetCurSel(nSelDefault);
}

//////////////////////////////////////////////////////////////////////////
// This added 11/10/2004 by Chen Yinghe, GIS remote control detection camera
//////////////////////////////////////////////////////////////////////////

CString CCameraExpresswayDetection::GetMonitorID(CString sName)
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

void CCameraExpresswayDetection::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
//	sCtrlType = sReply.Left(3);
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

	CString str;
	m_cCDDRes.GetWindowText(str);
	if (str.GetLength() > 0) {
	    DelayAwhile();  // version 6.40
		GetDlgItem(IDOK)->EnableWindow(TRUE);
    }
}
