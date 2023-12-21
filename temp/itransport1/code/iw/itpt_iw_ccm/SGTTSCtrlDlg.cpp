// SGTTSCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/05/28
author:		Zhenbiao

purpose:	SGT Traffic Sign
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTTSCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTAVMSCtrlDlg dialog


CSGTTSCtrlDlg::CSGTTSCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTTSCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTTSCtrlDlg)
		m_strCurAlarm = _T("");
		m_nBrightness = -1;
		m_strCurState = _T("");// NOTE: the ClassWizard will add member initialization here
		//}}AFX_DATA_INIT
		nApplyBehavior	= 0;
		bGisEC		= false;
		bTagging	= false;
		bPPEdit		= false;
		bDisableVMSLibButton = FALSE;
}


void CSGTTSCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTAVMSCtrlDlg)
	DDX_Control(pDX, IDC_DISP_RES, m_cDispRes);
	DDX_Control(pDX, IDC_DIM_RES, m_cDimRes);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_TAG_MODE, m_cTagMode);
	DDX_Control(pDX, IDC_COMBO_STATE, m_Ctrl);
	DDX_Text(pDX, IDC_ALARM_STATE, m_strCurAlarm);
	DDX_Text(pDX, IDC_CUR_STATE, m_strCurState);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDC_CUR_BRIGHTNESS, m_CurBright);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTTSCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTAVMSCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)	// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTAVMSCtrlDlg message handlers
BOOL CSGTTSCtrlDlg::OnInitDialog() 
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
        
        if(strEqType == "DISP_ASP") {	
			if (iValSelected == 0)
          		m_Ctrl.SetCurSel(0);
			else if (iValSelected == 6)
				m_Ctrl.SetCurSel(1);
			else if (iValSelected == 1)
				m_Ctrl.SetCurSel(2);
			else if (iValSelected == 3)
				m_Ctrl.SetCurSel(3);
			else 
				m_Ctrl.SetCurSel(-1);
		}

		if (strEqType.Compare("SET_DIM_LVL") == 0)
		{	
			m_nBrightness = iValSelected;
		}

		GetDlgItem(IDC_RADIO1)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO3)->EnableWindow(FALSE);

        m_Ctrl.EnableWindow(FALSE);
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

		if(strEqType == "DISP_ASP") {
			if (iValSelected == 0)
          		m_Ctrl.SetCurSel(0);
			else if (iValSelected == 6)
				m_Ctrl.SetCurSel(1);
			else if (iValSelected == 1)
				m_Ctrl.SetCurSel(2);
			else if (iValSelected == 3)
				m_Ctrl.SetCurSel(3);
			else 
				m_Ctrl.SetCurSel(-1);
		}

		if (strEqType.Compare("SET_DIM_LVL") == 0)
		{	
			m_nBrightness = iValSelected;
		}

		GetDlgItem(IDC_RADIO1)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO3)->EnableWindow(FALSE);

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

void CSGTTSCtrlDlg::DoAction(CString sType, CString sCommand)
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
CGlobeVar::TS_ST CSGTTSCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	
	return stCurStatus;
}

int CSGTTSCtrlDlg::ShowCurrentStatus(CGlobeVar::TS_ST stCurStatus) 
{
	int		iShow = SW_SHOW;
	int		nTemp(-1);
	CString	str;

	str = stCurStatus.alarm;
	nTemp = atoi(str);
	m_cTagMode.SetWindowText(GetTaggingDesc(stCurStatus.tagging));

	if (stCurStatus.alarm == "0") 
		m_strCurAlarm = "Alarm Off";
	else 
		m_strCurAlarm = "Alarm On";

	int iBrightness;
    if (stCurStatus.dim_mode == "A")
		iBrightness = 0;
	else {
		iBrightness = atol(stCurStatus.dim_level);
	}
	if ((iBrightness >= 0) && (iBrightness <= 2))	
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[iBrightness]);


	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

	if (stCurStatus.state == "0") m_strCurState = "Blank";
	if (stCurStatus.state == "6") m_strCurState = "Green";
	if (stCurStatus.state == "1") m_strCurState = "Red";
	if (stCurStatus.state == "3") m_strCurState = "Amber";

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	
	return nTemp;
}

void CSGTTSCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cDispRes.SetWindowText("");	
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATE)->SetWindowText(_T(""));
		GetDlgItem(IDC_TAG_MODE)->SetWindowText(_T(""));
		GetDlgItem(IDC_ALARM_STATE)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_BRIGHTNESS)->SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CSGTTSCtrlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_DISP_RES)->SetWindowText("");
	GetDlgItem(IDC_DIM_RES)->SetWindowText("");

	m_Ctrl.SetCurSel(-1);
	CButton* pButton1 = (CButton*) GetDlgItem(IDC_RADIO1);
	pButton1->SetCheck(FALSE);
	CButton* pButton2 = (CButton*) GetDlgItem(IDC_RADIO2);
	pButton2->SetCheck(FALSE);
	CButton* pButton3 = (CButton*) GetDlgItem(IDC_RADIO3);
	pButton3->SetCheck(FALSE);
}

void CSGTTSCtrlDlg::HideNewStatus(BOOL bHide) 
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
void CSGTTSCtrlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cDispRes.GetWindowText(str);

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

void CSGTTSCtrlDlg::OnCancel() 
{
	m_cDispRes.SetWindowText("");
	m_cDimRes.SetWindowText("");
	m_Ctrl.SetCurSel(-1);
	m_Ctrl.EnableWindow(TRUE);
	UpdateData(FALSE);

}

void CSGTTSCtrlDlg::OnViewGis() 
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
void CSGTTSCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3, sCommand4, sCommand5;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	int nSel = m_Ctrl.GetCurSel();
	switch(nSel){
		case 0:
			sCommand1.Format("DISP_ASP~%d",0);
		break;
		case 1:
			sCommand1.Format("DISP_ASP~%d",6);
		break;
		case 2:
			sCommand1.Format("DISP_ASP~%d",1);
		break;
		case 3:
			sCommand1.Format("DISP_ASP~%d",3);
		break;
		default:
			sCommand1.Format("");
		break;
	}

	if (m_nBrightness >= 0)
		sCommand2.Format("SET_DIM_LVL~%d", m_nBrightness);
	else
		sCommand2 = "";


	if (!sCommand1.IsEmpty() && !sCommand1.IsEmpty())  
		sMsgValue = sCommand1 + "^" + sCommand2;
	
	if (!sCommand1.IsEmpty() && sCommand2.IsEmpty())  
		sMsgValue = sCommand1 ;
	
	if (sCommand1.IsEmpty() && !sCommand2.IsEmpty())  
	   sMsgValue = sCommand2;


	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CSGTTSCtrlDlg::SendEquipmentControl(CString sEquipID)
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

    nSel = m_Ctrl.GetCurSel();
	// direction control
   
	if ((nSel >= 0) || (bDefaultVal == TRUE))
	{	
		sRemoteCtrl.CtrlTypeCode = "DISP_ASP";
		switch(nSel){
		case 0:
			sMsgValue.Format("%d",0);
			break;
		case 1:
			sMsgValue.Format("%d",6);
			break;
		case 2:
			sMsgValue.Format("%d",1);
			break;
		case 3:
			sMsgValue.Format("%d",3);
			break;
		default:
			sMsgValue.Format("");
			break;
		}
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTTS";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		BOOL ret = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		if (ret == TRUE) 
			m_cDispRes.SetWindowText("OK");
		else
           m_cDispRes.SetWindowText("");

    	EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_cDispRes.SetWindowText("Not sent");	
	}

	Sleep(3);
	
	if ( m_nBrightness != -1)	
	{
		//  control, adjust the brightness 
		sMsgValue.Format("%d", 	m_nBrightness);
		sRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		
		if (nApplyBehavior != 2) {
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTTS";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		
		
		BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		
		if (ret2 == TRUE) 
			m_cDimRes.SetWindowText("OK");
		else
			m_cDimRes.SetWindowText("");
		
		
		
		//EnableButton_ST(FALSE);	
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		
	}
	else {															
		if (nApplyBehavior != 2)
			m_cDimRes.SetWindowText("Not sent");	
	}
}

void CSGTTSCtrlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("DISP_ASP") == 0)
			m_cDispRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("SET_DIM_LVL") == 0)
			m_cDimRes.SetWindowText(REPLY_STATE[nReply]);	
	}

	CString str1;
	m_cDispRes.GetWindowText(str1);

	if (str1.GetLength() > 0) {
		DelayAwhile();  
		EnableButton_ST(TRUE);
    }
}

void CSGTTSCtrlDlg::OnBtnDefault() 
{
	m_cDispRes.SetWindowText("Default Setting");
} 
