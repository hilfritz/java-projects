// SGTJetFanCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/05/29
author:		Zhenbiao

purpose:	SGT Jet Fan
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTJetFanCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTJetFanCtrlDlg dialog


CSGTJetFanCtrlDlg::CSGTJetFanCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTJetFanCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTJetFanCtrlDlg)
	m_strCurStatus = _T("");
	m_sOpeState = _T("");
	m_sFreqStop = _T("");
	m_strCurDir=_T("");
	m_strFanMode = _T("");
	m_nMode = -1;
	//}}AFX_DATA_INIT
	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
	//}}AFX_DATA_INIT
}


void CSGTJetFanCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTJetFanCtrlDlg)
	DDX_Control(pDX, IDC_RES1, m_cRes1);
	DDX_Control(pDX, IDC_RES2, m_cRes2);
	DDX_Control(pDX, IDC_RES3, m_cRes3);
	DDX_Control(pDX, IDC_CHK_RESETMAINT, m_bResMaint);
	DDX_Control(pDX, IDC_CHK_RESETCONT, m_bResCont);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_CUR_DIR, m_strCurDir);
	DDX_Text(pDX, IDC_FAN_MODE, m_strFanMode);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Text(pDX, IDC_FREQ_STOP, m_sFreqStop);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDC_START_STOP_CTL, m_CtlStart);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTJetFanCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTJetFanCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_CBN_SELCHANGE(IDC_START_STOP_CTL, OnEditchangeStartStopCtl)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTJetFanCtrlDlg message handlers
BOOL CSGTJetFanCtrlDlg::OnInitDialog() 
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
        
    

		if(strEqType == "CMD-STATE") {
			m_CtlStart.SetCurSel(iValSelected-1);
			
		}

        if(strEqType == "RES-CONT-RH") {
			 m_bResCont.SetCheck(iValSelected);
		}

		if(strEqType == "RES-MAINT-RH") {
			m_bResMaint.SetCheck(iValSelected);
			
		}
			
        m_CtlStart.EnableWindow(FALSE);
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
        


       	if(strEqType == "CMD-STATE") {
			m_CtlStart.SetCurSel(iValSelected-1);
			m_bResMaint.EnableWindow(FALSE);
	        m_bResCont.EnableWindow(FALSE);
	
		}

        if(strEqType == "RES-CONT-RH") {
			m_bResCont.SetCheck(iValSelected);
			m_CtlStart.EnableWindow(FALSE);
			m_bResMaint.EnableWindow(FALSE);


		}

		if(strEqType == "RES-MAINT-RH") {
			m_bResMaint.SetCheck(iValSelected);
			m_CtlStart.EnableWindow(FALSE);
	        m_bResCont.EnableWindow(FALSE);

		}

		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP =  m_FunctionControl.IsZoneMatched(SGT_ZONE) ;  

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

void CSGTJetFanCtrlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP =  m_FunctionControl.IsZoneMatched(SGT_ZONE) ;  
	if (sType.Compare("Shrink") == 0)
	{
		//ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
//		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

	
		if ((nRes == 0) && (bTagging == false) && (bOP == TRUE))	
			EnableButton_ST(TRUE);
		else
			EnableButton_ST(FALSE);
			m_ViewGIS.EnableWindow(TRUE);

		//Apply button disabled for Local mode and Maintenance mode
		if(stCurStatus.local_mode!="4")
			m_Apply.EnableWindow(FALSE);

		//Apply button disabled if LSC is Auto mode or LSC mode or LSC is FCP mode
		bool isControllable = CheckLSCControllable();
		if (!isControllable)
		{
			m_Apply.EnableWindow(FALSE);
		}
	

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
		
		//Apply button disabled for Local mode and Maintenance mode
		if(stCurStatus.local_mode!="4")
			m_Apply.EnableWindow(FALSE);

		//Apply button disabled if LSC is Auto mode or LSC mode or LSC is FCP mode
		bool isControllable = CheckLSCControllable();
		if (!isControllable)
		{
			m_Apply.EnableWindow(FALSE);
		}

		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
//		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		HideCurrentStatus(TRUE);

		//EnableButton_ST(TRUE);		
		if (bOP == TRUE) {		
			EnableButton_ST(TRUE);	
		}							
		else {						
			EnableButton_ST(FALSE);
		}							
		m_ViewGIS.EnableWindow(FALSE);

		//Apply button disabled for Local mode and Maintenance mode
		if(stCurStatus.local_mode!="4")
			m_Apply.EnableWindow(FALSE);

		//Apply button disabled if LSC is Auto mode or LSC mode or LSC is FCP mode
		bool isControllable = CheckLSCControllable();
		if (!isControllable)
		{
			m_Apply.EnableWindow(FALSE);
		}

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
		
		//Apply button disabled for Local mode and Maintenance mode
		if(stCurStatus.local_mode!="4")
			m_Apply.EnableWindow(FALSE);

		//Apply button disabled if LSC is Auto mode or LSC mode or LSC is FCP mode
		bool isControllable = CheckLSCControllable();
		if (!isControllable)
		{
			m_Apply.EnableWindow(FALSE);
		}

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
CGlobeVar::JFN_ST CSGTJetFanCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	
	return stCurStatus;
}

int CSGTJetFanCtrlDlg::ShowCurrentStatus(CGlobeVar::JFN_ST stCurStatus) 
{
	int		iShow = SW_SHOW;
	int		nTemp(-1);
	CString	str;

	str = stCurStatus.alarm;
	nTemp = atoi(str);

//     if (stCurStatus.local_mode == "1" ) m_strCurStatus = "Auto Mode";
// 	if (stCurStatus.local_mode == "2" ) m_strCurStatus = "Manual Mode";
//     if (stCurStatus.local_mode == "4" ) m_strCurStatus = "Emergency Mode";


	if (stCurStatus.status == "1"){
		if (stCurStatus.dir_status == "1" ) m_strCurDir = "Forward";
		if (stCurStatus.dir_status == "0" ) m_strCurDir = "Reverse";
	}
	else if (stCurStatus.status == "2")
		m_strCurDir = "Progress";
	else
		m_strCurDir = "Stop";

	if	(stCurStatus.local_mode == "1")
		m_strFanMode = "Maintenance";
	if	(stCurStatus.local_mode == "2")
		m_strFanMode = "Local";
	if	(stCurStatus.local_mode == "4")
		m_strFanMode = "Remote";

	if (stCurStatus.alarm == "0" ) 
		m_sOpeState = "Alarm off";
	else 
		m_sOpeState = "Alarm on" ;

    if (stCurStatus.freq_stop == "0" ) 
		m_sFreqStop = "Stop is not allowed";
	if (stCurStatus.freq_stop == "1" ) 
		m_sFreqStop = "Stop is allowed" ;

	m_cOpeState.SetWindowText(m_sOpeState);
	m_TagMode.SetWindowText(GetTaggingDesc(stCurStatus.tagging));	
	

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	
	return nTemp;
}

void CSGTJetFanCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cRes1.SetWindowText("");	
    m_cRes2.SetWindowText("");
    m_cRes3.SetWindowText("");

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
    	GetDlgItem(IDC_CUR_DIR)->SetWindowText(_T(""));
		GetDlgItem(IDC_FREQ_STOP)->SetWindowText(_T(""));
		GetDlgItem(IDC_FAN_MODE)->SetWindowText(_T(""));
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
}


void CSGTJetFanCtrlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_RES1)->SetWindowText("");
    GetDlgItem(IDC_RES2)->SetWindowText("");
	GetDlgItem(IDC_RES3)->SetWindowText("");

	m_CtlStart.SetCurSel(-1);
	m_bResMaint.SetCheck(0);
	m_bResCont.SetCheck(0);
}

void CSGTJetFanCtrlDlg::HideNewStatus(BOOL bHide) 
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

}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// Same as OnApply in other functions.
void CSGTJetFanCtrlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cRes1.GetWindowText(str);
    m_cRes2.GetWindowText(str);
    m_cRes3.GetWindowText(str);
   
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

void CSGTJetFanCtrlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");
    m_cRes2.SetWindowText("");
	m_cRes3.SetWindowText("");

	m_CtlStart.SetCurSel(-1);
    m_bResCont.SetCheck(0);
    m_bResMaint.SetCheck(0);


	UpdateData(FALSE);

}

void CSGTJetFanCtrlDlg::OnViewGis() 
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
void CSGTJetFanCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3, sCommand4, sCommand5;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	int nSel = -1;
	nSel = m_CtlStart.GetCurSel();
	if (nSel >= 0)
	{
		sCommand1.Format("CMD-STATE~%d", (nSel+1));
	}
	else
	{
		sCommand1 = "";
	}
	
	// Reset CONT RH
	if (m_bResCont.GetCheck() == 1)
	{
		sCommand2.Format("RES-CONT-RH~%d", m_bResCont.GetCheck());
	}
	else
	{
		sCommand2 = "";
	}
	
	// Reset MAINT RH
	if (m_bResMaint.GetCheck() == 1)
	{
		sCommand3.Format("RES-MAINT-RH~%d", m_bResMaint.GetCheck());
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

void CSGTJetFanCtrlDlg::SendEquipmentControl(CString sEquipID)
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

    nSel = m_CtlStart.GetCurSel();
	// running control
   
	if ((nSel >= 0) || (bDefaultVal == TRUE))
	{
//         if (nSel == 0) { //when want to stop
// 		    
// 			if(!PassFrequencyStopChecking()){
// 			   	AfxMessageBox("Jet Fan Frequency Stop is Active, Control Stopped !");//stop-not-allow
// 				return ;
// 			}     
// 		}

		sRemoteCtrl.CtrlTypeCode = "CMD-STATE";
		sMsgValue.Format("%d", (nSel+1));
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTJFN";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		

		if (nSel == 0)//to Stop the selected fan
		{
			if((stLSCCurStatus.local_mode == "4")||((stLSCCurStatus.local_mode == "2")&&(stCurStatus.freq_stop == "1")))//emergency||(semi-auto&&stop-allowed)
				BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
			else
				AfxMessageBox("The selected Jet Fan cannot be stopped!");//stop-not-allow
		}

		if (nSel == 1)//to Start the selected fan
		{
			bool sFanGroupMaintState = CheckJFNGMaintState();
			if((stLSCCurStatus.local_mode == "4")||((stLSCCurStatus.local_mode == "2")&&sFanGroupMaintState))//emergency||(semi-auto&&JFNG MAINT-STATE NORMAL)
				BOOL ret11 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
			else
				AfxMessageBox("The selected Jet Fan cannot be started!");//stop-not-allow
		}


		EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_cRes1.SetWindowText("Not sent");	
	}	

	Sleep(3);

	if (m_bResCont.GetCheck() == 1)
	{
		sRemoteCtrl.CtrlTypeCode = "RES-CONT-RH";
		sMsgValue.Format("%d", 1);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTJFN";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		EnableButton_ST(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cRes2.SetWindowText("Not sent");	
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
			tReply.sAbbreveName = "SGTJFN";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		BOOL ret3 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		EnableButton_ST(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cRes3.SetWindowText("Not sent");	
	}
}

void CSGTJetFanCtrlDlg::DisplayResult(CString sReply)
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
		
		if (sCtrlType.Compare("CMD-STATE") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("RES-CONT-RH") == 0)
			m_cRes2.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("RES-MAINT-RH") == 0)
			m_cRes3.SetWindowText(REPLY_STATE[nReply]);
	
	}

	CString str1, str2, str3;
	m_cRes1.GetWindowText(str1);
	m_cRes2.GetWindowText(str2);
	m_cRes3.GetWindowText(str3);

	if ((str1.GetLength() > 0) && (str2.GetLength() > 0) && (str3.GetLength() > 0) ) {
		DelayAwhile();  // version 6.40
		EnableButton_ST(TRUE);
    }
}


void CSGTJetFanCtrlDlg::OnBtnDefault() 
{
	m_cRes1.SetWindowText("Default Setting");
	m_cRes2.SetWindowText("Default Setting");
	
} 


/*
This flag is clear after 15min. While the flag is set, the fan cannot be controlled unless the control mode is Emergency.
*/
bool CSGTJetFanCtrlDlg::PassFrequencyStopChecking()
{
    if (stCurStatus.freq_stop == "0" ) //stop-not-allow
	{
		if (stCurStatus.local_mode == "4") //but in emergency mode
		{
            return true;
		}
        else{
            return false;
		}	
	}
	else //stop allow
	{
		return true;
		
	}
}

/*
Disable Apply button when:
FCP mode;
ITPMS mode - Auto mode
ITPMS mode - LSC mode
*/
bool CSGTJetFanCtrlDlg::CheckLSCControllable()
{
	CString strLSC = "LSC_02_00001";

	pApp->pITSEquipCtrl->GetEquipStatus_ST(strLSC, (void *)(&stLSCCurStatus));

	if ((stLSCCurStatus.control_mode == "1") || (stLSCCurStatus.control_mode == "2" && stLSCCurStatus.local_mode == "1") || (stLSCCurStatus.control_mode == "2" && stLSCCurStatus.local_mode == "3"))
		return false;
	else
		return true;
}

/*
The individual Jet Fan can not be started when MAINT-STATE of the JFNG that this Jet Fan belongs to is NOT NORMAL
when LSC ITPMS-MODE-STATUS is SEMI-AUTO
*/
bool CSGTJetFanCtrlDlg::CheckJFNGMaintState()
{
	CString sCurJFNGEquipID = GetJFNGEquipID(sSelEquipID);

	pApp->pITSEquipCtrl->GetEquipStatus_ST(sCurJFNGEquipID, (void *)(&stJFNGCurStatus));

	if (stJFNGCurStatus.maint_mode == "0")//not active (normal)
		return true;
	else
		return false;

}

CString CSGTJetFanCtrlDlg::GetJFNGEquipID(CString JFNEquipID)
{
	CString tJFNGEquipID = "";

	if((JFNEquipID == "JFN_02_00111")||(JFNEquipID == "JFN_02_00112")||(JFNEquipID == "JFN_02_00113"))
		tJFNGEquipID ="JFNG_02_00110";
	else if((JFNEquipID == "JFN_02_00121")||(JFNEquipID == "JFN_02_00122")||(JFNEquipID == "JFN_02_00123"))
		tJFNGEquipID ="JFNG_02_00120";
	else if((JFNEquipID == "JFN_02_00231")||(JFNEquipID == "JFN_02_00232"))
		tJFNGEquipID ="JFNG_02_00230";
	else if((JFNEquipID == "JFN_02_00341")||(JFNEquipID == "JFN_02_00342")||(JFNEquipID == "JFN_02_00343")||(JFNEquipID == "JFN_02_00344"))
		tJFNGEquipID ="JFNG_02_00340";
	
	return tJFNGEquipID;
}

void CSGTJetFanCtrlDlg::OnEditchangeStartStopCtl() 
{
	int nSel(-1);
    nSel = m_CtlStart.GetCurSel();
	// running control
// 	
// 	bool isControllable = CheckLSCControllable();
// 	if (isControllable && (stCurStatus.fan_mode == "4"))
// 	{
// 		if ((nSel == 0) && (stCurStatus.freq_stop == "0"))
// 			m_Apply.EnableWindow(FALSE);
// 		else
// 			m_Apply.EnableWindow(TRUE);
// 	}

}
