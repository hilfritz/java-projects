// LightSTunnelCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: LightSTunnelCtlDlg.cpp
//
// Objective: This class implements the South tunnel controls.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "LightSTunnelCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLightSTunnelCtlDlg dialog


CLightSTunnelCtlDlg::CLightSTunnelCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CLightSTunnelCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CLightSTunnelCtlDlg)
	m_strCurStatus = _T("");
	m_sOpeState = _T("");
	m_nDisable = -1;
	//}}AFX_DATA_INIT
	
	nApplyBehavior = 0;
	bGisEC = false;
	bTagging = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;
}


void CLightSTunnelCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CLightSTunnelCtlDlg)
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_STATUS, m_strCurStatus);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_LINE_LIGHTING_CTRL_DISABLE, m_nDisable);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CLightSTunnelCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CLightSTunnelCtlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLightSTunnelCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CLightSTunnelCtlDlg::OnInitDialog() 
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
		if (strEqType.Compare("cdl") == 0) {
			m_nDisable = iValSelected;
		}
		GetDlgItem(IDC_LINE_LIGHTING_CTRL_DISABLE)->EnableWindow(FALSE);
		GetDlgItem(IDC_LINE_LIGHTING_CTRL_ENABLE)->EnableWindow(FALSE);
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
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdl") == 0) {
			m_nDisable = iValSelected;
		}
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LIGHTING");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton(TRUE);
		if ( (nRes == 2) && (bTagging == false) && bOP)
			EnableButton(TRUE);
		else
			EnableButton(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;
}

void CLightSTunnelCtlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LIGHTING");	//*YL*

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
CGlobeVar::ST_LLS CLightSTunnelCtlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

#if FALSE
	stCurStatus.Dim_Enable = 0;
#endif

	switch (stCurStatus.Dim_Enable)
	{
	case 0:
		m_strCurStatus = "Disabled";
		m_nDisable = 0;					//*YL*
		break;
	case 1:
		m_strCurStatus = "Enabled";
		m_nDisable = 1;					//*YL*
		break;
	default:
		break;
	}

	return stCurStatus;
}

int CLightSTunnelCtlDlg::ShowCurrentStatus(CGlobeVar::ST_LLS stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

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

	int cdl_ack; 
	cdl_ack = stTed.cdl_ack;

	if ( cdl_ack >= 0 && cdl_ack <= 99)
		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);

	return nTemp;
}

void CLightSTunnelCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));	
		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	//*YL*
	}
	else {
		iShow = SW_SHOW;
	}
	//m_CurIcon.ShowWindow(iShow);
}

void CLightSTunnelCtlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_CUR_STATUS)->SetWindowText("");
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
}

void CLightSTunnelCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDLRes.SetWindowText("");	//*YL*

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

	GetDlgItem(IDC_LINE_LIGHTING_CTRL_ENABLE)->ShowWindow(iShow);
	GetDlgItem(IDC_LINE_LIGHTING_CTRL_DISABLE)->ShowWindow(iShow);
	EnableButton(bEnableButton);
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CLightSTunnelCtlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	m_cCDLRes.SetWindowText("");	//*YL*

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
	// ----------- Add  multiple equipment to PP --------------------------- //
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

void CLightSTunnelCtlDlg::OnCancel() 
{
	m_cCDLRes.SetWindowText("");	//*YL*

	m_nDisable = -1;
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CLightSTunnelCtlDlg::OnViewGis() 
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
void CLightSTunnelCtlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	if (m_nDisable >= 0)
	{
		sCommand1.Format("cdl%d", m_nDisable);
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



/*********************************************************************

Send Line Lighting Control Mode Command to EMAS

 Manual mode: cdl ------ 1

 Auto mode: cdl -------- 0
            default dimming level: daytime: cdl 50%    night time: cdn 30%  
			

Yangh xiaobo
version 6.14 

**********************************************************************/
void CLightSTunnelCtlDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton(TRUE);	//*YL*

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	
	emasRemoteCtrl.EquipID = sEquipID;
	

	CEquipCtrlSubDlg::CmdReplyList tReply;


	
	if (m_nDisable >= 0)
	{
		sMsgValue.Format("%d", m_nDisable);
		emasRemoteCtrl.CtrlTypeCode = "cdl";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;	
			tReply.sAbbreveName = "LLS";	
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);

		//if Auto mode
	   if(m_nDisable==0) SendDefaultDimmingLevel(sEquipID);
       

		EnableButton(FALSE);	
	}
	else {															
		if (nApplyBehavior != 2) m_cCDLRes.SetWindowText("Not sent");	
	}




	
}



/*********************************************************************

Send Auto Mode Default Line Lighting Dimming Level Command to EMAS

 Manual mode: cdl ------ 1

 Auto mode: cdl -------- 0
            default dimming level: daytime: cdl 50%    night time: cdn 30%  
			

Yangh xiaobo
version 6.14 

**********************************************************************/
void CLightSTunnelCtlDlg::SendDefaultDimmingLevel(CString sEquipID)
{
	EnableButton(TRUE);	

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;

    sEquipID.Replace("lls","lsw") ;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	

	/////// 6.41 ////////////////////////////////
	CString sNight,sDay;
    sDay = pApp->m_sLineLightingDimmingLevel_Day;
    sNight = pApp->m_sLineLightingDimmingLevel_Night;
    //////////////////////

    //day time : lsw.cdd =0, lsw.cdl=x
	//night time : lsw.cdd =1, lsn.cdn =x 


	if (m_nDisable == 0)  /// Auto Model
	{
    
      //////////////Day Time Value : 50% ////////////////////////
			emasRemoteCtrl.CtrlTypeCode = "cdd";
			emasRemoteCtrl.NewValue = "0";
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if (nApplyBehavior != 2) {	
				tReply.sCommandID = emasRemoteCtrl.CmdID;
				tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "LSW";
				tReply.sEqtID = sEquipID;		
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}	

			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		
		
		    
		
		    emasRemoteCtrl.CtrlTypeCode = "cdl";
			emasRemoteCtrl.NewValue = sDay; // 6.41
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if (nApplyBehavior != 2) {	
				tReply.sCommandID = emasRemoteCtrl.CmdID;
				tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "LSW";
				tReply.sEqtID = sEquipID;		
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}	//*YL*

			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		
     //////////////////////////////////////////////////////////// 
  

     /////////////// Night Time Value : 30% ////////////////////////
	     	emasRemoteCtrl.CtrlTypeCode = "cdd";
			emasRemoteCtrl.NewValue = "1";
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if (nApplyBehavior != 2) {	
				tReply.sCommandID = emasRemoteCtrl.CmdID;
				tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "LSW";
				tReply.sEqtID = sEquipID;		
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}	

			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);	
    
            
			sEquipID.Replace("lsw","lsn") ;
			emasRemoteCtrl.EquipID = sEquipID;

            emasRemoteCtrl.CtrlTypeCode = "cdn";
			emasRemoteCtrl.NewValue = sNight; // 6.41
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if (nApplyBehavior != 2) {	
				tReply.sCommandID = emasRemoteCtrl.CmdID;
				tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "LSN";
				tReply.sEqtID = sEquipID;		
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}	//*YL*

			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		
		
		   
      //////////////////////////////////////////////////////////////// 

		EnableButton(FALSE);
		
		
	}
	else {															
		if (nApplyBehavior != 2) m_cCDLRes.SetWindowText("Not sent");	
	}																	


}

void CLightSTunnelCtlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDL") == 0)
			m_cCDLRes.SetWindowText(REPLY_STATE[nReply]);
	}

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
}
