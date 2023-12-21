// SGTRBIWCtrlDlg.cpp : implementation file
/********************************************************************
created:	2014/06/06
author:		Zhenbiao

purpose:	SGT RBIW
 *********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "SGTRBIWCtrlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "STPreviewRBIW.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSGTRBIWCtrlDlg dialog


CSGTRBIWCtrlDlg::CSGTRBIWCtrlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSGTRBIWCtrlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSGTRBIWCtrlDlg)
	m_sOpeState = _T("");
	m_bPlayLoop =false;
	//}}AFX_DATA_INIT

	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CSGTRBIWCtrlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSGTRBIWCtrlDlg)
	DDX_Control(pDX, IDC_RES1, m_cRes1);
	DDX_Control(pDX, IDC_RES2, m_cRes2);
	DDX_Check(pDX, IDC_CHK_PLAYLOOP, m_bPlayLoop);
	DDX_Control(pDX, IDC_CHK_PLAYLOOP, m_PlayLoop);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDC_COMBO_MSG, m_RBBIMsg);
	DDX_Control(pDX, IDC_COMBO_CHANNEL, m_Channel);
	DDX_Radio(pDX, IDC_RADIO_P, m_nPlayStop);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSGTRBIWCtrlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSGTRBIWCtrlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)
	ON_BN_CLICKED(IDC_RADIO_P, OnPlay)
	ON_BN_CLICKED(IDC_RADIO_S, OnStop)
	ON_BN_CLICKED(IDC_CHK_PLAYLOOP, OnLoopCheck)
	ON_BN_CLICKED(IDC_PREVIEW_RBIW,OnPreviewRBBI)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSGTRBIWCtrlDlg message handlers
//CIWErrorLog Log;



// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CSGTRBIWCtrlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	int		iValSelected, iLoop, iChanelSelected;
	CString	strEqType, strEqValue;
    int nCurSel;
	
	
	LoadRBBIMessage();
	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		//Log.InsertLog("Normal Operations Control","bDisableVMSLibButton","FALSE");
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
		
        		
		int ipos = strEqValue.Find(',') ;
		if (ipos > 0) {
			iValSelected= atoi(strEqValue.Left(ipos));
			iChanelSelected = atoi(strEqValue.Mid(2,1));
			iLoop = atoi(strEqValue.Right(ipos));
		}  
		else{
			iValSelected= atoi(strEqValue);
		}
		
		if(strEqType == "STOP_PLAY") {
			int	iSize = aRBBIMsg.GetSize();
			for (int i = 0; i < iSize; i++) {
				if (atoi(aRBBIMsg[i].sMsg_ID) == iValSelected) 
					nCurSel = i ;
			}
            
			m_RBBIMsg.SetCurSel(nCurSel);
			if(iChanelSelected==9)
				m_Channel.SetCurSel(0);
			else
				m_Channel.SetCurSel(iChanelSelected);
			
			m_nPlayStop = 1;
			m_bPlayLoop = false ;
			m_PlayLoop.EnableWindow(false);
			
		}
		
		if(strEqType == "PLY_MSG") {
		     
			int	iSize = aRBBIMsg.GetSize();
			for (int i = 0; i < iSize; i++) {
				
				if (atoi(aRBBIMsg[i].sMsg_ID) == iValSelected) 
					nCurSel = i ;
			}
			
			m_RBBIMsg.SetCurSel(nCurSel);
			if(iChanelSelected==9)
				m_Channel.SetCurSel(0);
			else
				m_Channel.SetCurSel(iChanelSelected);
			
			m_nPlayStop = 0;
			m_bPlayLoop = true ;

			if(iLoop==1)
				m_PlayLoop.EnableWindow(true);
			else
				m_PlayLoop.EnableWindow(false);
			
		}
		
		m_PlayLoop.EnableWindow(FALSE);
        m_RBBIMsg.EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_P)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_S)->EnableWindow(FALSE);
     

		UpdateData(FALSE);
	}
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		EnableButton_ST(TRUE);
		m_Apply.SetWindowText("Modify");
		m_Cancel.ShowWindow(SW_HIDE);
		m_ViewGIS.EnableWindow(TRUE);
		m_BtnDefault.EnableWindow(FALSE);	

		// Load in Selections
		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength() - nPos -1 );
		
		int ipos = strEqValue.Find(',') ;
		if (ipos > 0) {
			iValSelected = atoi(strEqValue.Left(ipos));
			iChanelSelected = atoi(strEqValue.Mid(2,1));
			iLoop = atoi(strEqValue.Right(ipos));
		}  
		else{
			iValSelected= atoi(strEqValue);
		}
		
		if(strEqType == "STOP_PLAY") {
			int	iSize = aRBBIMsg.GetSize();
			for (int i = 0; i < iSize; i++) {
				if (atoi(aRBBIMsg[i].sMsg_ID) == iValSelected) 
					nCurSel = i ;
			}
            
			m_RBBIMsg.SetCurSel(nCurSel);

			if(iChanelSelected==9)
				m_Channel.SetCurSel(0);
			else
				m_Channel.SetCurSel(iChanelSelected);
			
			m_nPlayStop = 1;
			m_bPlayLoop = false ;
			m_PlayLoop.EnableWindow(false);
			
		}
		
		if(strEqType == "PLY_MSG") {
		     
			int	iSize = aRBBIMsg.GetSize();
			for (int i = 0; i < iSize; i++) {
				if (atoi(aRBBIMsg[i].sMsg_ID) == iValSelected) 
					nCurSel = i ;
			}
			
			m_RBBIMsg.SetCurSel(nCurSel);
			if(iChanelSelected==9)
				m_Channel.SetCurSel(0);
			else
				m_Channel.SetCurSel(iChanelSelected);
			
			m_nPlayStop = 0;
			m_bPlayLoop = true ;
			if(iLoop==1)
				m_PlayLoop.EnableWindow(true);
			else
				m_PlayLoop.EnableWindow(false);
			
		}

	
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(SGT_ZONE);  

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

void CSGTRBIWCtrlDlg::DoAction(CString sType, CString sCommand)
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
CGlobeVar::RBBI_ST CSGTRBIWCtrlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	
	if (stCurStatus.alarm == "0" ) 
	{
		m_sOpeState = "Alarm off";
	}
	else 
	{
		m_sOpeState = "Alarm on" ;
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

int CSGTRBIWCtrlDlg::ShowCurrentStatus(CGlobeVar::RBBI_ST stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString	str;

	str = stTed.alarm;
	nTemp = atoi(str);

	
	m_cOpeState.SetWindowText(m_sOpeState);



	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	

	
	return nTemp;
}

void CSGTRBIWCtrlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cRes1.SetWindowText("");	
    m_cRes2.SetWindowText("");


	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));

	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CSGTRBIWCtrlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	GetDlgItem(IDC_RES1)->SetWindowText("");
    GetDlgItem(IDC_RES2)->SetWindowText("");
}

void CSGTRBIWCtrlDlg::HideNewStatus(BOOL bHide) 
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
void CSGTRBIWCtrlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cRes1.GetWindowText(str);
    m_cRes2.GetWindowText(str);

   
	if (str.CompareNoCase("Default Setting") == 0) 
		bDefaultVal = TRUE;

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

void CSGTRBIWCtrlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");
    m_cRes2.SetWindowText("");


    m_PlayLoop.SetCheck(0);

	
	m_RBBIMsg.SetCurSel(-1);
    m_Channel.SetCurSel(-1);		
	m_nPlayStop = -1;

	UpdateData(FALSE);

}

void CSGTRBIWCtrlDlg::OnViewGis() 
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
void CSGTRBIWCtrlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3, sCommand4;
	CEquipCtrlSubDlg::PPCmdList cmdList;
   

   
	int nCurSel = m_RBBIMsg.GetCurSel(); 

	    if ( nCurSel < 0) {
			
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Please select a msg to be played";
			Dlg.DoModal();
			return;
		}

	int nSel = m_Channel.GetCurSel(); 
		
		if ( nSel < 0) {
			
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Please select a msg channel";
			Dlg.DoModal();
			return;
		}

    int nMsgID;

   	if (m_nPlayStop >= 0)
	{

	    if ( nCurSel <= aRBBIMsg.GetSize())
		        nMsgID =  atoi(aRBBIMsg[nCurSel].sMsg_ID);

		if ( m_nPlayStop ==0){
		   sCommand1.Format("PLY_MSG~%d", nMsgID);

		  CString sInterval;
		  if(m_bPlayLoop)
			  sInterval.Format("%d", 1);
		  else
			  sInterval.Format("%d", 0);

		  CString channel;
		  if(nSel!=0)
			  channel.Format("%d", nSel);
		  else
			  channel.Format("%d", 9);

		   sCommand1 = sCommand1 + "," + channel + "," + sInterval;
		}
		else
		{
           sCommand1.Format("STOP_PLAY~%d", nMsgID);
		   CString sInterval;
		   sInterval.Format("%d",  0);
		   CString channel;
		   if(nSel!=0)
			   channel.Format("%d", nSel);
		   else
			   channel.Format("%d", 9);


		   sCommand1 = sCommand1 + "," + channel + "," + sInterval;
		}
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

void CSGTRBIWCtrlDlg::SendEquipmentControl(CString sEquipID)
{
	EnableButton_ST(TRUE);	
    int nMsgID;
	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "Short Tunnel system link error, cannot send the remote control command!";
		Dlg.DoModal();
		return;
	}
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL sRemoteCtrl;
	CString sMsgValue;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	sRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	sRemoteCtrl.EquipID = sEquipID;
	
	int nCurSel = m_RBBIMsg.GetCurSel();  
	int nSel = m_Channel.GetCurSel();

		if ( nCurSel < 0) {
			
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Please select a msg to be played";
			Dlg.DoModal();
			return;
		}

		if ( nSel < 0) {
			
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Please select a msg channel";
			Dlg.DoModal();
			return;
		}

	    if ( nCurSel <= aRBBIMsg.GetSize())
		        nMsgID =  atoi(aRBBIMsg[nCurSel].sMsg_ID);


	if ((m_nPlayStop == 0) || (bDefaultVal == TRUE))
	{
       	
        CString sInterval;
		CString channel;
		if(m_bPlayLoop)
			sInterval.Format("%d", 1);
		else
			sInterval.Format("%d", 0);

		if (nSel != 0)
		{
			channel.Format("%d", nSel);
		} else {	
			channel.Format("%d", 9);
		}
		sRemoteCtrl.CtrlTypeCode = "PLY_MSG";
		sMsgValue.Format("%d", nMsgID);
		sMsgValue = sMsgValue + "," + channel + "," + sInterval;
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTRBBI";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);	

		EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_cRes1.SetWindowText("Not sent");	
	}			



	if ((m_nPlayStop == 1) || (bDefaultVal == TRUE))
	{
        
		CString sInterval;
		sInterval.Format("%d",  0);
		CString channel;
		if(nSel!=0)
			channel.Format("%d", nSel);
		else
			channel.Format("%d", 9);

		sRemoteCtrl.CtrlTypeCode = "STOP_PLAY";
		sMsgValue.Format("%d", nMsgID);
		sMsgValue = sMsgValue + "," + channel + "," + sInterval;
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "SGTRBBI";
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

void CSGTRBIWCtrlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("PLY_MSG") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("STOP_PLAY") == 0)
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


void CSGTRBIWCtrlDlg::OnBtnDefault() 
{
	m_cRes1.SetWindowText("Default Setting");
	m_cRes2.SetWindowText("Default Setting");
} 


void CSGTRBIWCtrlDlg::LoadRBBIMessage()
{
	
	int i, iSize;

	aRBBIMsg.RemoveAll();
	if ( pApp->pITSEquipCtrl->Get_RBBIWSGTMessageList(&aRBBIMsg) == FALSE)
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "RBIW Message";
		ErrorDlg.m_sMsg = "RBIW Message list load failed ! ";
		ErrorDlg.DoModal();
	}

	// add into dropdown list
	m_RBBIMsg.ResetContent();
	iSize = aRBBIMsg.GetSize();
	for (i = 0; i < iSize; i++) {
		//CIWErrorLog log;
		//Log.InsertLog("RBIW Message",aRBBIMsg[i].sMsg_ID,aRBBIMsg[i].sMsg_Title);
		m_RBBIMsg.AddString(aRBBIMsg[i].sMsg_ID + "-" + aRBBIMsg[i].sMsg_Title );
	}
}


void CSGTRBIWCtrlDlg::OnPlay()
{
   m_bPlayLoop = true ;
   m_PlayLoop.EnableWindow(true);
   m_nPlayStop = 0;
   UpdateData(false);
}

void CSGTRBIWCtrlDlg::OnStop()
{
   m_bPlayLoop = false ;
   m_PlayLoop.EnableWindow(false);
   m_nPlayStop = 1;
   UpdateData(false);
  
}


void CSGTRBIWCtrlDlg::OnLoopCheck() 
{
	// TODO: Add your control notification handler code here
	UpdateData(true);

}


void CSGTRBIWCtrlDlg::OnPreviewRBBI() 
{
	CSTPreviewRBIW	previewDlg;
	previewDlg.DoAction("SGT");
	previewDlg.DoModal();
}
