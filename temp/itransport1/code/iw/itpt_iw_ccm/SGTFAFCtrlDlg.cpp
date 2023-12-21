// SGTFAFCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/06/06
author:		Zhenbiao

purpose:	SGT Fresh Air Fan
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTFAFCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTFAFCtrlDlg dialog


CSGTFAFCtrlDlg::CSGTFAFCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTFAFCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTFAFCtrlDlg)
	m_strCurStatus = _T("");
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CSGTFAFCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTFAFCtrlDlg)
	DDX_Control(pDX, IDC_RES1, m_cRes1);
	DDX_Control(pDX, IDC_RES2, m_cRes2);
	DDX_Control(pDX, IDC_RES3, m_cRes3);
	DDX_Control(pDX, IDC_CHK_RESETMAINT, m_bResMaint);
	DDX_Control(pDX, IDC_CHK_RESETCONT, m_bResCont);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Radio(pDX, IDC_RADIO_STOP1, m_nTurnOn);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTFAFCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTFAFCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_BN_CLICKED(IDC_RADIO_RUN1, OnFanRun)
	ON_BN_CLICKED(IDC_RADIO_STOP1, OnFanStop)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTFAFCtrlDlg message handlers
BOOL CSGTFAFCtrlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	int		iValSelected;
	CString	strEqType, strEqValue;

	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		EnableButton_ST(FALSE);
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	if (bDisableVMSLibButton == TRUE)
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		//ShrinkDialog(&m_Mark);
		EnableButton_ST(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength() - nPos -1 );
		iValSelected= atoi(strEqValue);
        
        if(strEqType == "RES-CONT-RH") {
			 m_bResCont.SetCheck(iValSelected);
		}

		if(strEqType == "RES-MAINT-RH") {
			m_bResMaint.SetCheck(iValSelected);
			
		}

		m_nTurnOn = iValSelected-1;
		
		GetDlgItem(IDC_RADIO_RUN1)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_STOP1)->EnableWindow(FALSE);
			
	    m_bResMaint.EnableWindow(FALSE);
        m_bResCont.EnableWindow(FALSE);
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
		m_BtnDefault.EnableWindow(FALSE);	

		// Load in Selections
		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength() - nPos -1 );
		iValSelected= atoi(strEqValue);
        

        if(strEqType == "RES-CONT-RH") {
			m_bResCont.SetCheck(iValSelected);
			m_bResMaint.EnableWindow(FALSE);
		}

		if(strEqType == "RES-MAINT-RH") {
			m_bResMaint.SetCheck(iValSelected);
	        m_bResCont.EnableWindow(FALSE);
		}

		m_nTurnOn = iValSelected -1;
			
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP =  m_FunctionControl.IsFunctionValid("CTRL_ST");	//*YL*

		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		if ((nRes == 0) && (bTagging == false) && (bOP == TRUE))
			EnableButton_ST(TRUE);
		else
			EnableButton_ST(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CSGTFAFCtrlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(SGT_ZONE);
	m_bResCont.SetCheck(0);
    m_bResMaint.SetCheck(0);

	if (sType.Compare("Shrink") == 0)
	{
		//ShrinkDialog(&m_Mark);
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

	
		if ((nRes == 0) && (bTagging == false) && (bOP == TRUE))	
			EnableButton_ST(TRUE);
		else
			EnableButton_ST(FALSE);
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
		m_BtnDefault.EnableWindow(FALSE);	
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		HideCurrentStatus(TRUE);

		//EnableButton_ST(TRUE);		
		if (bOP == TRUE) {		
			EnableButton_ST(TRUE);	
		}							
		else {						
			EnableButton_ST(FALSE);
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
		ClearCurrentStatus();

		EnableButton_ST(FALSE);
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
CGlobeVar::FAF_ST CSGTFAFCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));

	if (stCurStatus.runnable_control=="0")
	{
		(CButton*) GetDlgItem(IDC_RADIO_STOP1)->EnableWindow(FALSE);
		(CButton*) GetDlgItem(IDC_RADIO_RUN1)->EnableWindow(FALSE);
	}
	else
	{
		(CButton*) GetDlgItem(IDC_RADIO_STOP1)->EnableWindow(TRUE);
		(CButton*) GetDlgItem(IDC_RADIO_RUN1)->EnableWindow(TRUE);
	}

	return stCurStatus;
}

int CSGTFAFCtrlDlg::ShowCurrentStatus(CGlobeVar::FAF_ST stCurStatus) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = stCurStatus.alarm;
	nTemp = atoi(str);
    
	if (stCurStatus.fan_state == "0" ) m_strCurStatus = "Stopped";
	if (stCurStatus.fan_state == "1" ) m_strCurStatus = "Running";

	if (stCurStatus.alarm == "0" ) 
		m_sOpeState = "Alarm off";
	else 
		m_sOpeState = "Alarm on" ;

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}
	
	m_cOpeState.SetWindowText(m_sOpeState);

	m_TagMode.SetWindowText(GetTaggingDesc(stCurStatus.tagging));	

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	
	return nTemp;
}

void CSGTFAFCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cRes1.SetWindowText("");	


	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
	
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CSGTFAFCtrlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_RES1)->SetWindowText("");
	GetDlgItem(IDC_RES2)->SetWindowText("");
	GetDlgItem(IDC_RES3)->SetWindowText("");

	m_bResMaint.SetCheck(0);
	m_bResCont.SetCheck(0);

	CButton* pButton1 = (CButton*) GetDlgItem(IDC_RADIO_STOP1);
	pButton1->SetCheck(FALSE);
	
	CButton* pButton2 = (CButton*) GetDlgItem(IDC_RADIO_RUN1);
	pButton2->SetCheck(FALSE);
}

void CSGTFAFCtrlDlg::HideNewStatus(BOOL bHide) 
{
	int		iShow = SW_HIDE;
	bool	bEnableButton_ST;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		bEnableButton_ST = FALSE;
	}
	else
	{
		iShow = SW_SHOW;
		bEnableButton_ST = TRUE;
	}

//	GetDlgItem(IDC_START_STOP_CTL)->ShowWindow(iShow);

}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// Same as OnApply in other functions.
void CSGTFAFCtrlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cRes1.GetWindowText(str);

	if (str.CompareNoCase("Default Setting") == 0) bDefaultVal = TRUE;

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
			pApp->pITSEquipCtrl->GetEquipStatus_ST(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.alarm);
			if (nState != 0)
			{
				// Error msg, some status not equal to operational
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status/alarm, some are not in operational mode!";
				errorDlg.DoModal();
				return;	
			}
		}

		for (i=0; i<nSize; i++)
		{
			SendEquipmentControl(pDlg->sSelIDArray[i]);
		}
		
		EnableButton_ST(FALSE);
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

void CSGTFAFCtrlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");

    m_bResCont.SetCheck(0);
    m_bResMaint.SetCheck(0);

	m_nTurnOn = -1;
	
	UpdateData(FALSE);
}

void CSGTFAFCtrlDlg::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("SGT",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CSGTFAFCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	// control type, start/stop control
	int nSel(-1);


	// Reset CONT RH
	if (m_bResCont.GetCheck() == 1)
	{
		sCommand1.Format("RES-CONT-RH~%d", m_bResCont.GetCheck());
	}
	else
	{
		sCommand1 = "";
	}
	
	// Reset MAINT RH
	if (m_bResMaint.GetCheck() == 1)
	{
		sCommand2.Format("RES-MAINT-RH~%d", m_bResMaint.GetCheck());
	}
	else
	{
		sCommand2 = "";
	}

	// control type, Run/Stop control
	if ((m_nTurnOn >= 0)&&(stCurStatus.runnable_control==1))
	{
		sCommand3.Format("STATE-CTRL~%d", (m_nTurnOn+1));
	}
	else
	{
		sCommand3 = "";
	}
	
	if (!sCommand1.IsEmpty() && !sCommand2.IsEmpty() && !sCommand3.IsEmpty())  
		sMsgValue = sCommand1 + "^" + sCommand2 + "^" + sCommand3 ;
	
	if (!sCommand1.IsEmpty() && sCommand2.IsEmpty() && sCommand3.IsEmpty())  
		sMsgValue = sCommand1 ;
	
	if (sCommand1.IsEmpty() && !sCommand2.IsEmpty() && sCommand3.IsEmpty())  
		sMsgValue = sCommand2; 
	
	if (sCommand1.IsEmpty() && sCommand2.IsEmpty() && !sCommand3.IsEmpty())  
		sMsgValue = sCommand3; 
	
	if (!sCommand1.IsEmpty() && !sCommand2.IsEmpty() && sCommand3.IsEmpty())  
		sMsgValue = sCommand1 + "^" + sCommand2; 
	
	if (!sCommand1.IsEmpty() && sCommand2.IsEmpty() && !sCommand3.IsEmpty())  
		sMsgValue = sCommand1 + "^" + sCommand3; 
	
	if (sCommand1.IsEmpty() && !sCommand2.IsEmpty() && !sCommand3.IsEmpty())  
		sMsgValue = sCommand2 + "^" + sCommand3; 

	
	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CSGTFAFCtrlDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton_ST(TRUE);	

	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "Short Tunnel system link error, cannot send the remote control command!";
		Dlg.DoModal();
		return;
	}
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL sRemoteCtrl;
	int nSel(-1);
	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	sRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	sRemoteCtrl.EquipID = sEquipID;

	
	if (m_bResCont.GetCheck() == 1)
	{
		sRemoteCtrl.CtrlTypeCode = "RES-CONT-RH";
		sMsgValue.Format("%d", 1);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTFAF";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);


		EnableButton_ST(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cRes1.SetWindowText("Not sent");	
	}

    Sleep(3);
	
	if (m_bResMaint.GetCheck() == 1)
	{
		sRemoteCtrl.CtrlTypeCode = "RES-MAINT-RH";
		sMsgValue.Format("%d", 1);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTFAF";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		EnableButton_ST(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cRes2.SetWindowText("Not sent");	
	}

	Sleep(3);

	if ((m_nTurnOn >= 0) || (bDefaultVal == TRUE))
	{
		sMsgValue.Format("%d", nSel);
		sRemoteCtrl.CtrlTypeCode = "FAN-CONTROL";
		sMsgValue.Format("%d", (m_nTurnOn + 1));
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTFAF";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		EnableButton_ST(FALSE);										
	}
	else {												
		if ((stCurStatus.runnable_control!="0")&&(nApplyBehavior != 2)) 
			m_cRes3.SetWindowText("Not sent");
	}
}

void CSGTFAFCtrlDlg::DisplayResult(CString sReply)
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

		if (sCtrlType.Compare("RES-CONT-RH") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("RES-MAINT-RH") == 0)
			m_cRes2.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("FAN-CONTROL") == 0)
			m_cRes3.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2, str3;
	m_cRes1.GetWindowText(str1);
	m_cRes2.GetWindowText(str2);
	m_cRes3.GetWindowText(str3);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)&& (str3.GetLength() > 0)) {
	    DelayAwhile();
		EnableButton_ST(TRUE);
	}
}

void CSGTFAFCtrlDlg::OnBtnDefault() 
{
	m_nTurnOn = 0;
	m_cRes.SetWindowText("Default Setting");
}

void CSGTFAFCtrlDlg::OnFanRun() 
{
	m_cRes2.SetWindowText("");
}

void CSGTFAFCtrlDlg::OnFanStop() 
{
	m_cRes2.SetWindowText("");	
}
