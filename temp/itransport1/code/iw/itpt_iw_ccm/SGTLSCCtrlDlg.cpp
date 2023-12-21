// SGTLSCCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/05/29
author:		Zhenbiao

purpose:	SGT Logic Sequential Controller
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTLSCCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTLSCCtrlDlg dialog


CSGTLSCCtrlDlg::CSGTLSCCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTLSCCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTLSCCtrlDlg)
	m_strAlarm = _T("");
	m_strState = _T("");
	m_strRequest = _T("");
		m_nMode = -1;
	//}}AFX_DATA_INIT
	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CSGTLSCCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTLSCCtrlDlg)
	DDX_Control(pDX, IDC_VEN_MODE, m_Ventilation);
	DDX_Control(pDX, IDC_RES1, m_Res1);
	DDX_Control(pDX, IDC_RES2, m_Res2);
	DDX_Control(pDX, IDC_CHK_GRANT, m_Grant);
	DDX_Text(pDX, IDC_OPE_STATUS, m_strState);
	DDX_Text(pDX, IDC_SUGVEN_MODE, m_strSugVenMode);
	DDX_Control(pDX, IDC_OPE_STATUS, m_State);
	DDX_Control(pDX, IDC_SUGVEN_MODE, m_SugVenMode);
	DDX_Text(pDX, IDC_ALARM_STATUS, m_strAlarm);
	DDX_Control(pDX, IDC_ALARM_STATUS, m_Alarm);
	DDX_Control(pDX, IDC_LSC_REQ, m_Request);
	DDX_Text(pDX, IDC_LSC_REQ, m_strRequest);
	DDX_Control(pDX, IDC_TAG_MODE, m_Tagging);
	DDX_Radio(pDX, IDC_RADIO_A, m_nMode);
	DDX_Control(pDX, IDC_COMBO_MODE, m_CtlEmer);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTLSCCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTLSCCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_BN_CLICKED(IDC_RADIO_SA, OnRadioSa)
	ON_BN_CLICKED(IDC_RADIO_A, OnRadioA)
	ON_BN_CLICKED(IDC_RADIO_E, OnRadioE)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTLSCCtrlDlg message handlers
BOOL CSGTLSCCtrlDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	
	int		iValSelected;
	CString strEqType, strEqValue;

	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		EnableButton_ST(FALSE);
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
	}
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
        
        if(strEqType == "ITPMS-MODE-SELECT") {	
			if (iValSelected == 2)//semi-auto
				m_nMode = 1;
			else if(iValSelected == 3)//auto
				m_nMode = 0;
			else if(iValSelected == 4)//emergency
				m_nMode = 2;
			else 
				m_nMode = -1;
		}
		
		if(strEqType == "EMER-MODE-SELECT"){
			if (iValSelected>=900 && iValSelected<=903 ){
				m_nMode = 2;
				int z = iValSelected-900;
				m_CtlEmer.SetCurSel(z);
			}else
				m_nMode = -1;
		}

		if(strEqType == "VENTILATION-MODE"){
			if (iValSelected>=100 && iValSelected<=103)
			{
				m_nMode = 1;
				int vm = iValSelected - 100;
				m_Ventilation.SetCurSel(vm);//N1~N4
			}
// 			else if (iValSelected == 0)
// 			{
// 				m_nMode = 1;
// 				m_Ventilation.SetCurSel(4);//Unkown
// 			}
			else
				m_nMode = -1;
		}
		
		m_CtlEmer.EnableWindow(FALSE);
		m_Grant.EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_A)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_SA)->EnableWindow(FALSE);
        GetDlgItem(IDC_RADIO_E)->EnableWindow(FALSE);
		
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
        
		if(strEqType == "ITPMS-MODE-SELECT") {	
			if (iValSelected == 2)//semi-auto
				m_nMode = 1;
			else if(iValSelected == 3)//auto
				m_nMode = 0;
			else if(iValSelected == 4)//emergency
				m_nMode = 2;
			else 
				m_nMode = -1;
			m_CtlEmer.EnableWindow(FALSE);
			m_Grant.EnableWindow(FALSE);
		}
		
		if(strEqType == "EMER-MODE-SELECT"){
			if (iValSelected >= 900 && iValSelected<=903){
				m_nMode = 2;
				int z = iValSelected - 900;
				m_CtlEmer.SetCurSel(z);
			}else
				m_nMode = -1;
			m_Grant.EnableWindow(FALSE);	
		}
		
		if(strEqType == "VENTILATION-MODE"){
			if (iValSelected>=100 && iValSelected<=103)
			{
				m_nMode = 1;
				int vm = iValSelected - 100;
				m_Ventilation.SetCurSel(vm);//N1~N4
			}
// 			else if (iValSelected == 0)
// 			{
// 				m_nMode = 1;
// 				m_Ventilation.SetCurSel(4);//Unkown
// 			}
			else
				m_nMode = -1;
		}

		if(strEqType == "GRANT-REQUEST") {
			m_CtlEmer.EnableWindow(FALSE);
		}
		
		GetDlgItem(IDC_RADIO_E)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_SA)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_A)->EnableWindow(FALSE);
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

void CSGTLSCCtrlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP =  m_FunctionControl.IsZoneMatched(SGT_ZONE);

	if (sType.Compare("Shrink") == 0)
	{
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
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
		HideCurrentStatus(TRUE);		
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
CGlobeVar::LSC_ST CSGTLSCCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	
	if (stCurStatus.alarm == "0")	m_strAlarm = "Alarm Off";
	else m_strAlarm = "Alarm On";

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}
	
	if (stCurStatus.request == "0")	
		m_strRequest = "Off";
	else
		m_strRequest = "On";

	if (stCurStatus.sugg_ven_mode)
	{
		int sv = atoi(stCurStatus.sugg_ven_mode);
		switch(sv){
		case 0:
			m_strSugVenMode = "Unknown";
			break;
		case 100:
			m_strSugVenMode = "N1";
			break;
		case 101:
			m_strSugVenMode = "N2";
			break;
		case 102:
			m_strSugVenMode = "N3";
			break;
		case 103:
			m_strSugVenMode = "N4";
			break;
		}
	}

	
	if (stCurStatus.control_mode == "1") 
		m_strState = "FCP Mode";
	if (stCurStatus.control_mode == "2" && stCurStatus.local_mode == "1") 
		m_strState = "LSC Mode";
	if (stCurStatus.control_mode == "2" && stCurStatus.local_mode == "2") 
	{
		int v = atoi(stCurStatus.current_ven_mode);
		switch(v){
		case 0:
			m_strState = "Unknown";
			break;
		case 100:
			m_strState = "N1";
			break;
		case 101:
			m_strState = "N2";
			break;
		case 102:
			m_strState = "N3";
			break;
		case 103:
			m_strState = "N4";
			break;
		}
	}
	if (stCurStatus.control_mode == "2" && stCurStatus.local_mode == "3") 
		m_strState = "Auto Mode";
	if (stCurStatus.control_mode == "2" && stCurStatus.local_mode == "4")
	{
		int z = atoi(stCurStatus.current_mode);
		switch(z){
		case 900:
			m_strState = "STOP ALL";
			break;
		case 901:
			m_strState = "VZS-1";
			break;
		case 902:
			m_strState = "VZN-2";
			break;
		case 903:
			m_strState = "VZK-3";
			break;
		}
	}

	return stCurStatus;
}

int CSGTLSCCtrlDlg::ShowCurrentStatus(CGlobeVar::LSC_ST stCurStatus)
{
	int		iShow = SW_SHOW;
	int		nTemp(0);
	CString	str;
	
	m_Tagging.SetWindowText(GetTaggingDesc(stCurStatus.tagging));
	m_State.SetWindowText(m_strState);
	m_SugVenMode.SetWindowText(m_strSugVenMode);
	m_Alarm.SetWindowText(m_strAlarm);
	m_Request.SetWindowText(m_strRequest);

	UpdateData(FALSE);
	HideNewStatus(FALSE);

	return nTemp;
}

void CSGTLSCCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_Res1.SetWindowText("");	
    m_Res2.SetWindowText("");
	
	
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		m_State.SetWindowText(_T(""));
		m_SugVenMode.SetWindowText(_T(""));
		m_Alarm.SetWindowText(_T(""));
		m_Request.SetWindowText(_T(""));
		m_Tagging.SetWindowText(_T(""));

		m_Ventilation.EnableWindow(FALSE);
		m_CtlEmer.EnableWindow(FALSE);
		
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CSGTLSCCtrlDlg::ClearCurrentStatus()
{	
	GetDlgItem(IDC_RES1)->SetWindowText("");
    GetDlgItem(IDC_RES2)->SetWindowText("");
	
	m_Grant.SetCheck(0);
	m_Ventilation.SetCurSel(-1);
	m_CtlEmer.SetCurSel(-1);

	CButton* pButton1 = (CButton*) GetDlgItem(IDC_RADIO_A);
	pButton1->SetCheck(FALSE);
	CButton* pButton2 = (CButton*) GetDlgItem(IDC_RADIO_SA);
	pButton2->SetCheck(FALSE);
	CButton* pButton3 = (CButton*) GetDlgItem(IDC_RADIO_E);
	pButton3->SetCheck(FALSE);
}

void CSGTLSCCtrlDlg::HideNewStatus(BOOL bHide) 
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
void CSGTLSCCtrlDlg::OnOK() 
{
	UpdateData(TRUE);
	
	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	bDefaultVal = FALSE;
	CString str = "";
	m_Res.GetWindowText(str);
	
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

void CSGTLSCCtrlDlg::OnViewGis() 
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
void CSGTLSCCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nSel(-1);

/*------------If Auto Mode is selected---------*/
   	if (m_nMode == 0)
	{
		m_CtlEmer.EnableWindow(FALSE);
		m_Ventilation.EnableWindow(FALSE);
		sCommand1.Format("ITPMS-MODE-SELECT~%d",3);
	}
/*----------------if Semi-Auto Mode is selected---------------*/
	else if (m_nMode == 1 ){
		m_CtlEmer.EnableWindow(FALSE);
		m_Ventilation.EnableWindow(TRUE);
		nSel = m_Ventilation.GetCurSel();
		sCommand1.Format("ITPMS-MODE-SELECT~%d",2);
		sCommand2.Format("VENTILATION-MODE~%d",nSel+100);
	}
/*----------------if Emergency Mode is selected---------------*/
	else if(m_nMode == 2){
		m_CtlEmer.EnableWindow(TRUE);
		m_Ventilation.EnableWindow(FALSE);
		nSel = m_CtlEmer.GetCurSel();
		if(nSel == CB_ERR){
			IWErrorMsgDlg dlg;
			dlg.nType = 1;
			dlg.m_sMsg = "Please choose a mode";
			dlg.DoModal();
			return;
		}else{
			sCommand1.Format("ITPMS-MODE-SELECT~%d",4);
			sCommand2.Format("EMER-MODE-SELECT~%d",nSel+900);
		}
	}
	else
	{
		sCommand1 = "";
		sCommand2 = "";
	}

/*---------------Control command for direction ComboBox---------------*/

	if (m_Grant.GetCheck() == 1)
	{
		sCommand3.Format("GRANT-REQUEST~%d",1);
	}else{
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

void CSGTLSCCtrlDlg::SendEquipmentControl(CString sEquipID)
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
	
	if ((m_nMode == 0) || (bDefaultVal == TRUE))//auto mode
	{
		sRemoteCtrl.CtrlTypeCode = "ITPMS-MODE-SELECT";
		sMsgValue.Format("%d", 3 );
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTLSC";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		EnableButton_ST(FALSE);										
	}

	else if ((m_nMode == 1) || (bDefaultVal == TRUE))//semi-auto mode
	{
		nSel = m_Ventilation.GetCurSel();
		sRemoteCtrl.CtrlTypeCode = "ITPMS-MODE-SELECT";
		sMsgValue.Format("%d", 2 );
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTLSC";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		
		EnableButton_ST(FALSE);	
		
		if ((nSel >= 0) || (bDefaultVal == TRUE))
		{	
			sRemoteCtrl.CtrlTypeCode = "VENTILATION-MODE";
			sMsgValue.Format("%d", (nSel+100));
			sRemoteCtrl.NewValue = sMsgValue;
			sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			
			if (nApplyBehavior != 2) {										
				tReply.sCommandID = sRemoteCtrl.CmdID;
				tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "SGTLSC";
				tReply.sEqtID = sEquipID;									
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}																
			BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
			
			EnableButton_ST(FALSE);										
		}
	}

	else if ((m_nMode == 2) || (bDefaultVal == TRUE))//emergency mode
	{
        nSel = m_CtlEmer.GetCurSel();
		sRemoteCtrl.CtrlTypeCode = "ITPMS-MODE-SELECT";
		sMsgValue.Format("%d", 4);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTLSC";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		
		EnableButton_ST(FALSE);		
		
		if ((nSel >= 0) || (bDefaultVal == TRUE))
		{	
			sRemoteCtrl.CtrlTypeCode = "EMER-MODE-SELECT";
			sMsgValue.Format("%d", (nSel+900));
			sRemoteCtrl.NewValue = sMsgValue;
			sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			
			if (nApplyBehavior != 2) {										
				tReply.sCommandID = sRemoteCtrl.CmdID;
				tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "SGTLSC";
				tReply.sEqtID = sEquipID;									
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}																
			BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
			
			EnableButton_ST(FALSE);										
		}
		
	}
	else {																
		if (nApplyBehavior != 2) m_Res1.SetWindowText("Not sent");	
	}																	
		
	Sleep(3);

	if ( m_Grant.GetCheck() || (bDefaultVal == TRUE))
	{	
		sRemoteCtrl.CtrlTypeCode = "GRANT-REQUEST";
		sMsgValue.Format("%d", 1);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTLSC";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

    	EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_Res2.SetWindowText("Not sent");	
	}
}

void CSGTLSCCtrlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("ITPMS-MODE-SELECT") == 0 || sCtrlType.Compare("EMER-MODE-SELECT") == 0 ||sCtrlType.Compare("VENTILATION-MODE") == 0)
			m_Res1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("GRANT-REQUEST") == 0)
			m_Res2.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_Res1.GetWindowText(str1);
	m_Res2.GetWindowText(str2);

	if ((str1.GetLength() > 0) && (str2.GetLength() > 0) ) {
		DelayAwhile(); 
		EnableButton_ST(TRUE);
    }
}

void CSGTLSCCtrlDlg::OnBtnDefault() 
{
	m_Res.SetWindowText("Default Setting");
} 

void CSGTLSCCtrlDlg::OnCancel() 
{
	m_Res1.SetWindowText("");
    m_Res2.SetWindowText("");
	m_CtlEmer.SetCurSel(-1);
	m_Ventilation.SetCurSel(-1);
	m_Grant.SetCheck(FALSE);
	m_nMode = -1;
	UpdateData(FALSE);
}

void CSGTLSCCtrlDlg::OnRadioSa() 
{
	m_CtlEmer.SetCurSel(-1);
	m_Ventilation.SetCurSel(-1);
	m_CtlEmer.EnableWindow(FALSE);
	m_Ventilation.EnableWindow(TRUE);
}

void CSGTLSCCtrlDlg::OnRadioA() 
{
	m_CtlEmer.SetCurSel(-1);
	m_Ventilation.SetCurSel(-1);
	m_CtlEmer.EnableWindow(FALSE);
	m_Ventilation.EnableWindow(FALSE);
}

void CSGTLSCCtrlDlg::OnRadioE() 
{
	m_CtlEmer.SetCurSel(-1);
	m_Ventilation.SetCurSel(-1);
	m_CtlEmer.EnableWindow(TRUE);
	m_Ventilation.EnableWindow(FALSE);
}
