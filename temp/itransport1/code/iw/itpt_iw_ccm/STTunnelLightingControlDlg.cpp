// STTunnelLightingControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STTunnelLightingControlDlg.h"

#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTTunnelLightingControlDlg dialog


CSTTunnelLightingControlDlg::CSTTunnelLightingControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSTTunnelLightingControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTTunnelLightingControlDlg)
	m_strCurStatus = _T("");
	m_sCurStage = _T("");
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT
	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CSTTunnelLightingControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTTunnelLightingControlDlg)
	DDX_Control(pDX, IDC_RES1, m_cRes1);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Text(pDX, IDC_CUR_STAGE, m_sCurStage);
	DDX_Radio(pDX, IDC_RADIO_A, m_nMode);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTTunnelLightingControlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSTTunnelLightingControlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTTunnelLightingControlDlg message handlers



// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CSTTunnelLightingControlDlg::OnInitDialog() 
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
        


        if(strEqType == "OVERRIDE-MODE") {
			m_nMode = iValSelected-1 ;
		}
		
        
    

		GetDlgItem(IDC_RADIO_A)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_M)->EnableWindow(FALSE);
       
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
        


      if(strEqType == "OVERRIDE-MODE") {
			m_nMode = iValSelected -1 ;
		
		}
     			

		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(FCT_ZONE);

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

void CSTTunnelLightingControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(FCT_ZONE);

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
CGlobeVar::TLS_ST CSTTunnelLightingControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));

	
	if (stCurStatus.override_mode == "1" ) m_strCurStatus = "Auto Mode";
	if (stCurStatus.override_mode == "2" ) m_strCurStatus = "Manual Mode";
 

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
	return stCurStatus;
}

int CSTTunnelLightingControlDlg::ShowCurrentStatus(CGlobeVar::TLS_ST st) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = st.alarm;
	nTemp = atoi(str);

	
	m_cOpeState.SetWindowText(m_sOpeState);

	m_TagMode.SetWindowText(GetTaggingDesc(st.tagging));	



    if(st.switch_stage == "1") m_sCurStage = "Stage 1-Interior Night (X < 20)";	  
	if(st.switch_stage == "2") m_sCurStage = "Stage 2-Interior Day (21 < X < 100)";
	if(st.switch_stage == "3") m_sCurStage = "Stage 3-THRES 1G (101 < X < 400)";
	if(st.switch_stage == "4") m_sCurStage = "Stage 4-THRES 1F (401 < X < 800)";
	if(st.switch_stage == "5") m_sCurStage = "Stage 5-THRES 1E (801 < X < 1500)"; 
	if(st.switch_stage == "6") m_sCurStage = "Stage 6-THRES 1D (1501 < X < 2300)"; 
	if(st.switch_stage == "7") m_sCurStage = "Stage 7-THRES 1C (2301 < X < 3000)"; 
	if(st.switch_stage == "8") m_sCurStage = "Stage 8-THRES 1B (3001 < X < 3800)";
	if(st.switch_stage == "9") m_sCurStage = "Stage 9-THRES 1A (3801 < X < 4500)";

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	

	
	return nTemp;
}

void CSTTunnelLightingControlDlg::HideCurrentStatus(BOOL bHide) 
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

void CSTTunnelLightingControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");
	GetDlgItem(IDC_CUR_STATUS)->SetWindowText("");

	GetDlgItem(IDC_RES1)->SetWindowText("");
    
}

void CSTTunnelLightingControlDlg::HideNewStatus(BOOL bHide) 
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
void CSTTunnelLightingControlDlg::OnOK() 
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

void CSTTunnelLightingControlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");
	m_nMode = -1;

	UpdateData(FALSE);

}

void CSTTunnelLightingControlDlg::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("FCT",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CSTTunnelLightingControlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1;
	CEquipCtrlSubDlg::PPCmdList cmdList;


   	if (m_nMode >= 0)
	{
		sCommand1.Format("OVERRIDE-MODE~%d", (m_nMode+1));
	}
	else
	{
		sCommand1 = "";
	}

	


	sMsgValue = sCommand1 ;
	
	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CSTTunnelLightingControlDlg::SendEquipmentControl(CString sEquipID)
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
	


	if ((m_nMode >= 0) || (bDefaultVal == TRUE))
	{
        
	
		sRemoteCtrl.CtrlTypeCode = "OVERRIDE-MODE";
		sMsgValue.Format("%d", (m_nMode + 1));
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "FCTTLS";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
	//	if (bDefaultVal == FALSE) {
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
	//	}
	//	else {
	//		pApp->pITSEquipCtrl->SendDefaultRemoteControl(sRemoteCtrl);
	//	}


		EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_cRes1.SetWindowText("Not sent");	
	}																	
		





}

void CSTTunnelLightingControlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("OVERRIDE-MODE") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
	//	if (sCtrlType.Compare("CDS") == 0)
	//		m_cCDSRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cRes1.GetWindowText(str1);
//	m_cCDSRes.GetWindowText(str2);
	//if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) EnableButton_ST(TRUE);
   
	if ((str1.GetLength() > 0) ) {
		DelayAwhile();  // version 6.40
		EnableButton_ST(TRUE);
	}

}


void CSTTunnelLightingControlDlg::OnBtnDefault() 
{
	m_cRes1.SetWindowText("Default Setting");

} 


