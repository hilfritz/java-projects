// SGTEDRCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/06/09
author:		Zhenbiao

purpose:	SGT Emergency Escape Staircase Door
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTEDRCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTEDRCtrlDlg dialog


CSGTEDRCtrlDlg::CSGTEDRCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTEDRCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTEDRCtrlDlg)
	m_strCurStatus = _T("");
	m_strCurAlarm = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CSGTEDRCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTEDRCtrlDlg)
	DDX_Control(pDX, IDC_RES_ALARM, m_cRes1);
	DDX_Control(pDX, IDC_RES_UNLOCK, m_cRes2);
	DDX_Control(pDX, IDC_CHECK_UNLOCK, m_unlock);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_DOORLOCK_STATUS, m_strLockStatus);
	DDX_Text(pDX, IDC_CUR_ALARM, m_strCurAlarm);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Radio(pDX, IDC_RADIO1, m_nTurnOn);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTEDRCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTEDRCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTEDRCtrlDlg message handlers
BOOL CSGTEDRCtrlDlg::OnInitDialog() 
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
        
		if(strEqType == "DISABLE-DOOR-ALARM") {
		 m_nTurnOn = iValSelected-1 ;
        }

		if(strEqType == "UNLCOK-DOOR-CONTROL") {
			m_unlock.SetCheck(iValSelected);
		}
	    m_unlock.EnableWindow(FALSE);

		GetDlgItem(IDC_RADIO1)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);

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

		if(strEqType == "DISABLE-DOOR-ALARM") {
		    m_nTurnOn = iValSelected -1 ;
        }

		if(strEqType == "UNLCOK-DOOR-CONTROL") {
			m_unlock.SetCheck(iValSelected);
		}
	    m_unlock.EnableWindow(FALSE);

		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP =  m_FunctionControl.IsZoneMatched(SGT_ZONE); 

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

void CSGTEDRCtrlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP =  m_FunctionControl.IsZoneMatched(SGT_ZONE); 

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
CGlobeVar::EDR_ST CSGTEDRCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	return stCurStatus;
}

int CSGTEDRCtrlDlg::ShowCurrentStatus(CGlobeVar::EDR_ST stCurStatus) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = stCurStatus.alarm;
	nTemp = atoi(str);

	if (stCurStatus.state == "1" ) m_strCurStatus = "Open";
	if (stCurStatus.state == "0" ) m_strCurStatus = "Closed";

	if (stCurStatus.lockstatus == "0" ) m_strLockStatus = "Unlock";
	if (stCurStatus.lockstatus == "1" ) m_strLockStatus = "Lock";

	if (stCurStatus.alarm == "0" ) 
		m_strCurAlarm = "Alarm Off";
	else 
		m_strCurAlarm = "Alarm On";
	

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}
	m_TagMode.SetWindowText(GetTaggingDesc(stCurStatus.tagging));	//*YL*

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);

	return nTemp;
}

void CSGTEDRCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cRes1.SetWindowText("");
	m_cRes2.SetWindowText("");
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
		GetDlgItem(IDC_DOORLOCK_STATUS)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_ALARM)->SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));		
	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CSGTEDRCtrlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_RES_ALARM)->SetWindowText("");
	GetDlgItem(IDC_RES_UNLOCK)->SetWindowText("");

	m_unlock.SetCheck(0);

	CButton* pButton1 = (CButton*) GetDlgItem(IDC_RADIO1);
	pButton1->SetCheck(FALSE);
	
	CButton* pButton2 = (CButton*) GetDlgItem(IDC_RADIO2);
	pButton2->SetCheck(FALSE);
}

void CSGTEDRCtrlDlg::HideNewStatus(BOOL bHide) 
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
void CSGTEDRCtrlDlg::OnOK() 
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

void CSGTEDRCtrlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");
	m_nTurnOn = -1;	
	UpdateData(FALSE);

}

void CSGTEDRCtrlDlg::OnViewGis() 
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
void CSGTEDRCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2;
	CEquipCtrlSubDlg::PPCmdList cmdList;

	
	if (m_nTurnOn >= 0)
	{
		sCommand1.Format("DISABLE-DOOR-ALARM~%d", (m_nTurnOn+1));
	}
	else
	{
		sCommand1 = "";
	}

	if (m_unlock.GetCheck() == 1)
	{
		sCommand2.Format("UNLCOK-DOOR-CONTROL~%d", m_unlock.GetCheck());
	}
	else
	{
		sCommand2 = "";
	}

	if(!sCommand1.IsEmpty() && !sCommand2.IsEmpty()){  
		sMsgValue = sCommand1 + "^" + sCommand2 ;
	}
    
	if(!sCommand1.IsEmpty() && sCommand2.IsEmpty()){  
		sMsgValue = sCommand1 ;
	}
	
	if(sCommand1.IsEmpty() && !sCommand2.IsEmpty()){  
		sMsgValue = sCommand2 ;
	}

	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CSGTEDRCtrlDlg::SendEquipmentControl(CString sEquipID)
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

	if ((m_nTurnOn >= 0) || (bDefaultVal == TRUE))
	{
        
		sMsgValue.Format("%d", nSel);
		sRemoteCtrl.CtrlTypeCode = "DISABLE-DOOR-ALARM";
		sMsgValue.Format("%d", (m_nTurnOn + 1));
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTEDR";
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

	if (m_unlock.GetCheck() == 1)
	{
		sRemoteCtrl.CtrlTypeCode = "DOOR-UNLCK-CONTROL";
		sMsgValue.Format("%d", 1);
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {	
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTEDR";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		
		
		EnableButton_ST(FALSE);	
	}
	else {																
		if (nApplyBehavior != 2) m_cRes2.SetWindowText("Not sent");	
	}
}

void CSGTEDRCtrlDlg::DisplayResult(CString sReply)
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
       	if (sCtrlType.Compare("DISABLE-DOOR-ALARM") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("DOOR-UNLCK-CONTROL") == 0)
			m_cRes2.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cRes1.GetWindowText(str1);
	m_cRes2.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  
		EnableButton_ST(TRUE);
    }
}

void CSGTEDRCtrlDlg::OnBtnDefault() 
{
	m_cRes1.SetWindowText("Default Setting");
	m_nTurnOn = 0;
} 