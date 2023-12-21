// TMDControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: TMDControlDlg.cpp
//
// Objective: This class implements the controls of TMD.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "TMDControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTMDControlDlg dialog


CTMDControlDlg::CTMDControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTMDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTMDControlDlg)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bBtnStatus = false;
	bGisEC = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;

	sFlashingDesc[0] = "Text and Pic no flashing";
	sFlashingDesc[1] = "Text flashing";
	sFlashingDesc[2] = "Pic flashing";
	sFlashingDesc[3] = "Both flashing";

	bReSendCommand = FALSE;
}


void CTMDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTMDControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_NEW_ALT_LINE1, m_NewAltLine1);
	DDX_Control(pDX, IDC_NEW_ALT_LINE2, m_NewAltLine2);
	DDX_Control(pDX, IDC_NEW_LINE1, m_NewLine1);
	DDX_Control(pDX, IDC_NEW_LINE2, m_NewLine2);
	DDX_Control(pDX, IDC_NEW_FLASH, m_NewFlash);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTMDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTMDControlDlg)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_RADIO1, OnRadioBrightness)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_RADIO2, OnRadioBrightness)
	ON_BN_CLICKED(IDC_RADIO3, OnRadioBrightness)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTMDControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTMDControlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	int		iValSelected;
	CString	strEqType, strEqValue;
	
	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	else
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		  ////////// version 6.37 
		if(	bReSendCommand) {
			EnableButton(TRUE);
			m_VmsLib.EnableWindow(TRUE);
			m_Default.EnableWindow(TRUE);
        }
		else
		{
			EnableButton(FALSE);
			m_VmsLib.EnableWindow(FALSE);
		    m_Default.EnableWindow(FALSE);
		}
		///////////////////////
		///////////////////////


		m_ViewGIS.EnableWindow(TRUE);
		
		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdl") == 0)
		{ 
			// Brightness control
			DecodeCDLCmd(iValSelected);
		}
		
		if (strEqType.Compare("cdd") == 0) 
		{
			DecodeCDDCmd(strEqValue);
		}

		m_NewIcon.EnableWindow(FALSE);
		m_NewFlash.EnableWindow(FALSE);
		m_NewLine1.EnableWindow(FALSE);
		m_NewLine2.EnableWindow(FALSE);
		m_NewAltLine1.EnableWindow(FALSE);
		m_NewAltLine2.EnableWindow(FALSE);
		DisableRadioBtn();
	}
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		m_Apply.SetWindowText("Modify");
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(TRUE);

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdl") == 0)
		{
			// Brightness control
			DecodeCDLCmd(iValSelected);
			m_VmsLib.ShowWindow(SW_HIDE);
		}
		
		if (strEqType.Compare("cdd") == 0)
		{
		
			DecodeCDDCmd(strEqValue);
			m_VmsLib.ShowWindow(SW_SHOW);
			DisableRadioBtn();
		}
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);	//*YL* 041125

		if ((nRes == 2) && bOP) {
			bBtnStatus = true;
			EnableButton(TRUE);
		}
		else {
			EnableButton(FALSE);
			bBtnStatus = false;
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
	}
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CTMDControlDlg::DoAction(CString sType, CString sCommand)
{
	bMutipleEqt = false;

	BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");	//*YL*

	if (sType.Compare("Shrink") == 0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}
	
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;		//*YL*
		sSelEquipID = sCommand;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		ClearAllStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		if ((nRes == 2) && (bOP == TRUE)) {
			bBtnStatus = true;
			EnableButton(TRUE);
		}
		else {
			EnableButton(FALSE);
			bBtnStatus = false;
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);

		if(IsEqtInMultiDefaultList(sCommand))
		{
			SetNewTMDDefaultVMS(sCommand);
			HideNewStatus(FALSE);
			nApplyBehavior = 2;
		}
		else
			m_MultiDefault.clear();

		return;	
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==TRUE))
	{
		nApplyBehavior = 1;
		sSelEquipID = sCommand;

		ClearAllStatus();
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(TRUE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
		bMutipleEqt = true;

		ClearAllStatus();
		HideCurrentStatus(TRUE);

		EnableButton(TRUE && bOP);
		m_ViewGIS.EnableWindow(FALSE);
		//m_Default.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(TRUE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==TRUE)) 
	{
		nApplyBehavior = 3;

		ClearAllStatus();
		HideCurrentStatus(TRUE);

		m_Apply.SetWindowText("Add");
		m_Apply.EnableWindow(TRUE);
		m_Cancel.ShowWindow(SW_HIDE);
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(FALSE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
		m_VmsLib.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);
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

	if (sType.Compare("DISABLE_RADIO") ==0 )
	{
		DisableRadioBtn();
		SetCurIPStatus(true);
	}

	 ////////// version 6.37
	if (sType.Compare("ReSendCommand") == 0)
	{
		nApplyBehavior = 0;
		bDisableVMSLibButton = TRUE;
		bReSendCommand = TRUE;

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;	
	}
	///////////////////////////////////////////////////////////

	if (sType.CompareNoCase("HideNewStatus") == 0)
	{
		GetDlgItem(IDC_STATIC_NEW)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_GRAPHIC_ICON)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ICON)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_FLASHING)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_FLASH)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_STATIC_BRIGHTNESS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO3)->ShowWindow(SW_HIDE);
	
		GetDlgItem(IDC_CDD_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CDL_RES)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_APPLY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CANCEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VMS_LIB)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VIEW_GIS)->ShowWindow(SW_HIDE);
	}
}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::ST_TMD CTMDControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	if (bAddEquipPPlan || (nApplyBehavior == 1))
	{
		// Do not update for New Status
	}
	else
	{
		stNewStatus = stCurStatus;
	}

	return stCurStatus;
}

int CTMDControlDlg::ShowCurrentStatus(CGlobeVar::ST_TMD stTmd) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

	str = stTmd.Status;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<5)			//*YL*
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[5];		//*YL*

	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurIcon.SetWindowText(GetPctgmName(atoi(stTmd.sGraphicCode)));	//*YL*
	//m_CurIcon.SetWindowText(stTmd.sGraphicCode);
	m_CurLine1.SetWindowText(stTmd.sLine1);
	m_CurLine2.SetWindowText(stTmd.sLine2);
	
	m_CurAltLine1.SetWindowText(stTmd.sLine1a);
	m_CurAltLine2.SetWindowText(stTmd.sLine2a);


	int nFlashMode = stTmd.iFlashMode;
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_CurFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}
	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
		
	}
				
	//if (stTmd.iBrightness >= 0)								//*YL*
	if ((stTmd.iBrightness >= 0) && (stTmd.iBrightness <= 2))	//*YL*
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTmd.iBrightness]);

	HideCurrentStatus(FALSE);
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);
	
	int cdl_ack,cdd_ack; 
	cdl_ack = stTmd.cdl_ack;
	cdd_ack = stTmd.cdd_ack;

// 	if (cdl_ack >= 0 && cdl_ack <= 99 )
// 		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
// 	if(cdd_ack >= 0 && cdd_ack <= 99)
// 		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	
	return nTemp;
}

void CTMDControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
		m_CurIcon.SetWindowText(_T(""));
		m_CurFlash.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
		m_CurLine1.SetWindowText(_T(""));
		m_CurLine2.SetWindowText(_T(""));
		m_CurAltLine1.SetWindowText(_T(""));
		m_CurAltLine2.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}	
	m_cOpeState.ShowWindow(iShow);
	m_CurIcon.ShowWindow(iShow);
	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
	m_CurLine1.ShowWindow(iShow);
	m_CurLine2.ShowWindow(iShow);
	m_CurAltLine1.ShowWindow(iShow);
	m_CurAltLine2.ShowWindow(iShow);

	EnableButton(FALSE);
}

void CTMDControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	//m_CurIcon.SetWindowText(stTmd.sGraphicCode);
	m_CurIcon.SetWindowText("");	//*YL*
	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	
	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");

	m_CurFlash.SetWindowText("");	
	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
}

void CTMDControlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDDRes.SetWindowText("");	//*YL*
//	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_NewIcon.SetWindowText(_T(""));
		m_NewFlash.SetWindowText(_T(""));
		m_NewLine1.SetWindowText(_T(""));
		m_NewLine2.SetWindowText(_T(""));
		m_NewAltLine1.SetWindowText(_T(""));
		m_NewAltLine2.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	
	m_NewIcon.ShowWindow(iShow);
	m_NewFlash.ShowWindow(iShow);
	m_NewLine1.ShowWindow(iShow);
	m_NewLine2.ShowWindow(iShow);
	m_NewAltLine1.ShowWindow(iShow);
	m_NewAltLine2.ShowWindow(iShow);
}

//*YL*--------------------------------------------------------
void CTMDControlDlg::ShowNewStatus(CGlobeVar::ST_T_TMD stTTmd) 
{
	CString sNoYes;


	int nFlashMode = stTTmd.rFlashing ;
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}
				
	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	m_NewLine1.SetWindowText(stTTmd.sLine1);
	m_NewLine2.SetWindowText(stTTmd.sLine2);
	m_NewAltLine1.SetWindowText(stTTmd.sLine1a);
	m_NewAltLine2.SetWindowText(stTTmd.sLine2a);
	m_NewIcon.SetWindowText(GetPctgmName(stTTmd.rGraphicCode));

	HideNewStatus(FALSE);
}

void CTMDControlDlg::ClearAllStatus()
{
	stNewStatus.sLine1 = _T("");
	stNewStatus.sLine1a = _T("");
	stNewStatus.sLine2 = _T("");
	stNewStatus.sLine2a = _T("");
	stNewStatus.iBrightness =  -1;

	stCurStatus = stNewStatus;

	UncheckRadioBtn();

}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTMDControlDlg::OnApply() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CString sMsgValue, sCommand1, sCommand2;
	IWErrorMsgDlg errorDlg;

	CEquipCtrlSubDlg *pDlg ;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	
	////////////////////////////////////////////////////////////////
	// 0 automatic, 1 forced to day, 2 forced to night
	stNewStatus.iBrightness = m_nBrightness;

	m_cCDDRes.SetWindowText("");	//*YL*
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
		if(m_MultiDefault.size()==0)
		{
			pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
			nSize = pDlg->sSelIDArray.GetSize();
			for (i=0; i<nSize; i++)
			{
				pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
				nState = atoi(stCurStatus.Status);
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
				pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stCurStatus));
				SendEquipmentControl(pDlg->sSelIDArray[i]);
			}
			//HideNewStatus(TRUE);
		}
		else
		{
			FailedEqt.clear();
			SendMultiEquipmentControl();
		}
		break;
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
	//m_nBrightness = -1;		//*YL*
	UpdateData(FALSE);
}

void CTMDControlDlg::OnCancel() 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	m_NewLine1.SetWindowText(_T(""));
	m_NewLine2.SetWindowText(_T(""));
	
	m_NewAltLine1.SetWindowText(_T(""));
	m_NewAltLine2.SetWindowText(_T(""));
	
	m_NewIcon.SetWindowText(_T(""));
	m_NewFlash.SetWindowText(_T(""));
	//m_NewBright.SetWindowText(_T(""));

	UncheckRadioBtn();
	HideNewStatus(TRUE);
	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CTMDControlDlg::OnViewGis() 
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

void CTMDControlDlg::OnVmsLib() 
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init","TMD");

	if (vmsLibDlg.DoModal() == IDOK)
	{
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------
	
		ShowNewStatus(vmsLibDlg.m_TMDLibDlg.stCurLibStatus);
		
		//Set New Status here
		stNewStatus.iFlashMode  = vmsLibDlg.m_TMDLibDlg.stCurLibStatus.rFlashing ;
		stNewStatus.sGraphicCode.Format("%d", vmsLibDlg.m_TMDLibDlg.stCurLibStatus.rGraphicCode);
		stNewStatus.sLine1 = vmsLibDlg.m_TMDLibDlg.stCurLibStatus.sLine1;
		stNewStatus.sLine1a = vmsLibDlg.m_TMDLibDlg.stCurLibStatus.sLine1a;
		stNewStatus.sLine2 = vmsLibDlg.m_TMDLibDlg.stCurLibStatus.sLine2;
		stNewStatus.sLine2a = vmsLibDlg.m_TMDLibDlg.stCurLibStatus.sLine2a;

		if (bBtnStatus)
			EnableButton(TRUE);
	}
}

void CTMDControlDlg::OnRadioBrightness() 
{
	//if (bBtnStatus)		//*YL*
	//EnableButton(TRUE);	//*YL*
}

void CTMDControlDlg::OnDefault() 
{
// 	CString sMsg;
// 	CString sNoYes = "???";
// 	CString sIconCode = "0";
// 	CString sFlashMode = "0";
// 	CString sLine1 = "";
// 	CString sLine1a = "";
// 	CString sLine2 = "";
// 	CString sLine2a = "";
// 	int idx;
// 	int iIconCode;
// 
// 	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));
// 	//get graphic code
// 	idx = sMsg.Find(',');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sIconCode = sMsg.Left(idx);
// 	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	//get flashing mode
// 	idx = sMsg.Find(',');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sFlashMode = sMsg.Left(idx);
// 	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	//get 2 lines
// 	idx = sMsg.Find(',');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sLine1 = sMsg.Left(idx);
// 	sLine2 = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	//get line1 & line1a
// 	idx = sLine1.Find('/');
// 	if (idx == -1) idx = sLine1.GetLength();
// 	sLine1a = sLine1.Right(sLine1.GetLength() - idx - 1);
// 	sLine1 = sLine1.Left(idx);
// 
// 	//get line2 & line2a
// 	idx = sLine2.Find('/');
// 	if (idx == -1) idx = sLine2.GetLength();
// 	sLine2a = sLine2.Right(sLine2.GetLength() - idx - 1);
// 	sLine2 = sLine2.Left(idx);
// 
// 	//display
// 	m_nBrightness = -1;		//*YL*
// 	UpdateData(false);		//*YL*
// 
// 	iIconCode = atoi(sIconCode);
// 	if ((iIconCode >= 0) && (iIconCode < PICTOGRAM_MAX_ITEM_EMAS)) {
// 		m_NewIcon.SetWindowText(GetPctgmName(iIconCode)); 
// 	}
// 
// 	int nFlashMode = atoi(sFlashMode);
// 	if( nFlashMode>= 0 && nFlashMode < 4){
// 		m_NewFlash.SetWindowText(sFlashingDesc[atoi(sFlashMode)]);
// 	}
// 
// 	else
// 	{
// 		IWErrorMsgDlg ErrorDlg;
// 		ErrorDlg.m_sTitle = "IW Error";
// 		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
// 		ErrorDlg.DoModal();
// 		
// 	}
// 
// 	m_NewLine1.SetWindowText(sLine1); 
// 	m_NewAltLine1.SetWindowText(sLine1a);
// 	m_NewLine2.SetWindowText(sLine2);
// 	m_NewAltLine2.SetWindowText(sLine2a);
// 
// 	// Set Value in stNewStatus.
// 	stNewStatus.iFlashMode = atoi(sFlashMode);
// 	stNewStatus.sGraphicCode = sIconCode;
// 	stNewStatus.sLine1 = sLine1;
// 	stNewStatus.sLine2 = sLine2;
// 	stNewStatus.sLine1a = sLine1a;
// 	stNewStatus.sLine2a = sLine2a;

	if(!bMutipleEqt){
		SetNewTMDDefaultVMS(sSelEquipID);
		
		HideNewStatus(FALSE);
		if (bBtnStatus)
		EnableButton(TRUE);
	}
	else
	{
		m_MultiDefault.clear();
		std::vector<CString> vTemp;
		CEquipCtrlSubDlg *pDlg ;
		
		CString m_sMsg = _T("Are you sure to implement multiple default VMS?");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
			int nSize = pDlg->sSelIDArray.GetSize();
			TMDMultiDefault stTemp;

			for (int i=0; i<nSize; i++)
			{
				try{
					SetNewTMDDefaultVMS(pDlg->sSelIDArray[i]);
					stTemp.eqtid = pDlg->sSelIDArray[i];
					stTemp.tmdvms = stNewStatus;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CTMDControlDlg::OnDefault", "Error occurred");
				}
				
			}

		}
	}



//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

void CTMDControlDlg::SetNewTMDDefaultVMS(CString EquipmentID)
{
	CString sMsg;
	CString sNoYes = "???";
	CString sIconCode = "0";
	CString sFlashMode = "0";
	CString sLine1 = "";
	CString sLine1a = "";
	CString sLine2 = "";
	CString sLine2a = "";
	int idx;
	int iIconCode;

	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&sMsg));
	//get graphic code
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sIconCode = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get flashing mode
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sFlashMode = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get 2 lines
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sLine2 = sMsg.Right(sMsg.GetLength() - idx - 1);

	//get line1 & line1a
	idx = sLine1.Find('/');
	if (idx == -1) idx = sLine1.GetLength();
	sLine1a = sLine1.Right(sLine1.GetLength() - idx - 1);
	sLine1 = sLine1.Left(idx);

	//get line2 & line2a
	idx = sLine2.Find('/');
	if (idx == -1) idx = sLine2.GetLength();
	sLine2a = sLine2.Right(sLine2.GetLength() - idx - 1);
	sLine2 = sLine2.Left(idx);

	//display
	m_nBrightness = -1;		//*YL*
	UpdateData(false);		//*YL*

	iIconCode = atoi(sIconCode);
	if ((iIconCode >= 0) && (iIconCode < PICTOGRAM_MAX_ITEM_EMAS)) {
		m_NewIcon.SetWindowText(GetPctgmName(iIconCode)); 
	}

	int nFlashMode = atoi(sFlashMode);
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_NewFlash.SetWindowText(sFlashingDesc[atoi(sFlashMode)]);
	}

	else
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
		
	}

	m_NewLine1.SetWindowText(sLine1); 
	m_NewAltLine1.SetWindowText(sLine1a);
	m_NewLine2.SetWindowText(sLine2);
	m_NewAltLine2.SetWindowText(sLine2a);

	// Set Value in stNewStatus.
	stNewStatus.iFlashMode = atoi(sFlashMode);
	stNewStatus.sGraphicCode = sIconCode;
	stNewStatus.sLine1 = sLine1;
	stNewStatus.sLine2 = sLine2;
	stNewStatus.sLine1a = sLine1a;
	stNewStatus.sLine2a = sLine2a;
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTMDControlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sMsgOut;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);
	
	if (stNewStatus.iBrightness >= 0)
		sCommand1.Format("cdl%d", stNewStatus.iBrightness);
	else
		sCommand1 = "";
	
	if (m_NewLine1.IsWindowVisible() == TRUE) {
		LineMsgOutput(sMsgOut);
		sCommand2.Format("cdd%s,%d,%s", stNewStatus.sGraphicCode,
			stNewStatus.iFlashMode, sMsgOut);
	}
	else {
		sCommand2 = "";
	}

	
	sMsgValue = sCommand1 + "|" + sCommand2;

	//////////////////////////////////////////////////////////////////////////
	//	condition 1: if no command is selected
	//////////////////////////////////////////////////////////////////////////
	nLen = sMsgValue.GetLength();
	if (nLen <= 1) // if only contains a pipe bar only
		return;

	//////////////////////////////////////////////////////////////////////////
	//	condition 2: for Inference, if the ope status is not equal to 2
	//////////////////////////////////////////////////////////////////////////
	if (GetCurIPStatus() == true)
	{
		if (atoi(GetCurrentStatus().Status) != 2)
		{
			AfxMessageBox("equipment ope status is not operational, cannot add this equipment to current IP or AP!");
			return;
		}
	}


	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	sSelEquipID = sEquipID;
	cmdList.ope_status = atoi(GetCurrentStatus().Status);
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CTMDControlDlg::SendEquipmentControl(CString sEquipID)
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
	
	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CString sMsgValue, sCommand1, sCommand2, sMsgPart, sOther;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	//if ( (stNewStatus.iBrightness != stCurStatus.iBrightness) && (stNewStatus.iBrightness !=-1))	//*YL*
	if (stNewStatus.iBrightness != -1)	//*YL*
	{
		// cdl control, adjust the brightness 
		sMsgValue.Format("%d", stNewStatus.iBrightness);
		emasRemoteCtrl.CtrlTypeCode = "cdl";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "TMD";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
		m_Default.EnableWindow(FALSE);
		m_VmsLib.EnableWindow(FALSE);
	}
	else {																//*YL*
		if (nApplyBehavior != 2)
			m_cCDLRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*	
	
	Sleep(3);
	
	stNewStatus.sLine1.TrimRight();
	stNewStatus.sLine1a.TrimRight();
	stNewStatus.sLine2.TrimRight();
	stNewStatus.sLine2a.TrimRight();

	stCurStatus.sLine1.TrimRight();
	stCurStatus.sLine1a.TrimRight();
	stCurStatus.sLine2.TrimRight();
	stCurStatus.sLine2a.TrimRight();

	//do not check the messages are changed or not	//*YL*
	//if ((stNewStatus.sLine1 == stCurStatus.sLine1) && (stNewStatus.sLine1a == stCurStatus.sLine1a)
	//	&& (stNewStatus.sLine2 == stCurStatus.sLine2) && (stNewStatus.sLine2a == stCurStatus.sLine2a)
	//	&& (stNewStatus.sGraphicCode == stCurStatus.sGraphicCode)
	//	&& (stNewStatus.iFlashMode == stCurStatus.iFlashMode))
	//{
	//	// No change is done
	//	if (nApplyBehavior != 2)
	//		m_cCDDRes.SetWindowText("Not sent");	//*YL*
	//	return;
	//}

	// State of message box determine if an empty message or no message selection is chosen
	if (m_NewLine1.IsWindowVisible() == FALSE) 
	{
		if (nApplyBehavior != 2)
			m_cCDDRes.SetWindowText("Not sent");	//*YL*
		return;
	}
	
	sOther.Format("%s,%d,", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);
	LineMsgOutput(sMsgPart);

	//cdd control, change the text of TED, 
	// just in case no new line 
	//	sMsgValue.Format("cdd%s/%s,%s/%s", 
	//		stNewStatus.sLine1,stNewStatus.sLine1a,
	//		stNewStatus.sLine2,stNewStatus.sLine2a);
		
	sMsgValue = sOther + sMsgPart;
	emasRemoteCtrl.CtrlTypeCode = "cdd";
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

	if (nApplyBehavior != 2) {	//*YL*
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "TMD";
		tReply.sEqtID = sEquipID;		//*YL*
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}	//*YL*
		
	pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
	EnableButton(FALSE);	//*YL*
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
}

void CTMDControlDlg::SendMultiEquipmentControl()
{
	CString sMsg;
	log.Message("CTMDControlDlg::SendMultiEquipmentControl() starts", "");

	EnableButton(TRUE);

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
	
	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CString sMsgValue, sCommand1, sCommand2, sMsgPart, sOther;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	std::vector<TMDMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = it->eqtid;

		if (it->tmdvms.iBrightness != -1)	//*YL*
		{
			// cdl control, adjust the brightness 
			sMsgValue.Format("%d", it->tmdvms.iBrightness);
			emasRemoteCtrl.CtrlTypeCode = "cdl";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
			
			if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
			{
				log.Message("CTMDControlDlg::SendRemoteControl() failed", it->eqtid);
				FailedEqt.push_back(it->eqtid);
			}
			EnableButton(FALSE);
		}

		it->tmdvms.sLine1.TrimRight();
		it->tmdvms.sLine1a.TrimRight();
		it->tmdvms.sLine2.TrimRight();
		it->tmdvms.sLine2a.TrimRight();

		sOther.Format("%s,%d,", it->tmdvms.sGraphicCode, it->tmdvms.iFlashMode);
		LineMsgOutput(sMsgPart, it->tmdvms);

		sMsgValue = sOther + sMsgPart;
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
		{
			log.Message("CTMDControlDlg::SendRemoteControl() failed", it->eqtid);
			
			//Store new equipid into vector FailedEqt
			std::vector<CString>::iterator tIt;
			bool tExist = false;
			
			for(tIt = FailedEqt.begin(); tIt != FailedEqt.end(); ++ tIt)
			{
				if(it->eqtid.Compare(*tIt) == 0)
					tExist = true;
			}
			
			if(!tExist)
				FailedEqt.push_back(it->eqtid);
		}

		EnableButton(FALSE);
	}

	//Pop up dialog to inform the result to user
	if(FailedEqt.size()==0)
	{
		sMsg.Format("The default VMS of %d selected equipments have been implemented successfully", m_MultiDefault.size());
		AfxMessageBox(sMsg, MB_ICONINFORMATION|MB_OK);
	}
	else
	{
		//sMsg.Format("The default VMS of %d selected equipments haven't been implemented successfully\n", FailedEqt.size());
		sMsg.Format("Failed to implement default VMS for equipment (total %d):\n", FailedEqt.size());
		std::vector<CString>::iterator it;
		for(it = FailedEqt.begin(); it != FailedEqt.end(); ++ it)
		{
			sMsg+=*it;
			sMsg+=_T("\n");
		}
		log.Message("CTMDControlDlg::SendMultiEquipmentControl()", sMsg);
		AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
	}
}

void CTMDControlDlg::LineMsgOutput(CString &sMsgOut)
{
	CString sPart1, sPart2;
	BOOL bSlash1 = false;	//*YL*
	BOOL bSlash2 = false;	//*YL*

	//-------------Part 1 ------------------------------------------
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a != ""))
	{
		sPart1 = stNewStatus.sLine1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine1a;
		bSlash1 = true;	//*YL*
	}
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a == ""))
	{
		sPart1 = stNewStatus.sLine1;
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a != ""))
	{
		//sPart1 = stNewStatus.sLine1a;		//*YL*
		sPart1 = "/" + stNewStatus.sLine1a;	//*YL*
		bSlash1 = true;						//*YL*
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a == ""))
	{
		sPart1 = "";
	}
	//sPart1 = sPart1 + ",";	//*YL*

	// --------------Part 2 -----------------------------------------
	if ((stNewStatus.sLine2 != "") && (stNewStatus.sLine2a != ""))
	{
		sPart2 = stNewStatus.sLine2 + "/";
		sPart2 = sPart2 + stNewStatus.sLine2a;
		bSlash2 = true;	//*YL*
	}
	if ((stNewStatus.sLine2 != "") && (stNewStatus.sLine2a == ""))
	{
		sPart2 = stNewStatus.sLine2;
	}
	if ((stNewStatus.sLine2 == "") && (stNewStatus.sLine2a != ""))
	{
		//sPart2 = stNewStatus.sLine2a;		//*YL*
		sPart2 = "/" + stNewStatus.sLine2a;	//*YL*
		bSlash2 = true;						//*YL*
	}	
	if ((stNewStatus.sLine2 == "") && (stNewStatus.sLine2a == ""))
	{
		sPart2 = "";
	}	

	//----------------- check slash ---------------
	if (bSlash1 || bSlash2) {							//*YL*
		if (bSlash1 == false) sPart1 = sPart1 + "/";	//*YL*
		if (bSlash2 == false) sPart2 = sPart2 + "/";	//*YL*
	}													//*YL*
	//sMsgOut = sPart1 + sPart2;						//*YL*
	sMsgOut = sPart1 + "," + sPart2;
}

void CTMDControlDlg::LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TMD &stTmd)
{
	CString sPart1, sPart2;
	BOOL bSlash1 = false;	//*YL*
	BOOL bSlash2 = false;	//*YL*

	//-------------Part 1 ------------------------------------------
	if ((stTmd.sLine1 != "") && (stTmd.sLine1a != ""))
	{
		sPart1 = stTmd.sLine1 + "/";
		sPart1 = sPart1 + stTmd.sLine1a;
		bSlash1 = true;	//*YL*
	}
	if ((stTmd.sLine1 != "") && (stTmd.sLine1a == ""))
	{
		sPart1 = stTmd.sLine1;
	}
	if ((stTmd.sLine1 == "") && (stTmd.sLine1a != ""))
	{
		//sPart1 = stNewStatus.sLine1a;		//*YL*
		sPart1 = "/" + stTmd.sLine1a;	//*YL*
		bSlash1 = true;						//*YL*
	}
	if ((stTmd.sLine1 == "") && (stTmd.sLine1a == ""))
	{
		sPart1 = "";
	}
	//sPart1 = sPart1 + ",";	//*YL*

	// --------------Part 2 -----------------------------------------
	if ((stTmd.sLine2 != "") && (stTmd.sLine2a != ""))
	{
		sPart2 = stTmd.sLine2 + "/";
		sPart2 = sPart2 + stTmd.sLine2a;
		bSlash2 = true;	//*YL*
	}
	if ((stTmd.sLine2 != "") && (stTmd.sLine2a == ""))
	{
		sPart2 = stTmd.sLine2;
	}
	if ((stTmd.sLine2 == "") && (stTmd.sLine2a != ""))
	{
		//sPart2 = stNewStatus.sLine2a;		//*YL*
		sPart2 = "/" + stTmd.sLine2a;	//*YL*
		bSlash2 = true;						//*YL*
	}	
	if ((stTmd.sLine2 == "") && (stTmd.sLine2a == ""))
	{
		sPart2 = "";
	}	

	//----------------- check slash ---------------
	if (bSlash1 || bSlash2) {							//*YL*
		if (bSlash1 == false) sPart1 = sPart1 + "/";	//*YL*
		if (bSlash2 == false) sPart2 = sPart2 + "/";	//*YL*
	}													//*YL*
	//sMsgOut = sPart1 + sPart2;						//*YL*
	sMsgOut = sPart1 + "," + sPart2;
}

void CTMDControlDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);

		idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

//	sCtrlType = sReply.Left(3);
//	sCode = sReply.Mid(3);
	
	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDL") == 0)
			m_cCDLRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cCDDRes.GetWindowText(str1);
	m_cCDLRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
		DelayAwhile();  // version 6.40
		EnableButton(TRUE);
		m_Default.EnableWindow(TRUE);
		m_VmsLib.EnableWindow(TRUE);
	}
	//*YL*-----------------------------------------------------------------
}

CString CTMDControlDlg::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";

	int i, iSize = pFrame->m_Globe.aPictogramData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == pFrame->m_Globe.aPictogramData[i].rID) 
		{
			sResult = pFrame->m_Globe.aPictogramData[i].sPath; 
			break;
		}
	}
	return sResult;
}
//*YL*--------------------------------------------------------

void CTMDControlDlg::DecodeCDLCmd(int iValSelected)
{
	switch (iValSelected) {
	case 0:
		((CButton*)GetDlgItem(IDC_RADIO1))->SetCheck(1);
		break;
	case 1:
		((CButton*)GetDlgItem(IDC_RADIO2))->SetCheck(1);
		break;
	case 2:
		((CButton*)GetDlgItem(IDC_RADIO3))->SetCheck(1);
		break;
	default:
		break;
	}
	
	m_NewIcon.ShowWindow(SW_HIDE);
	m_NewFlash.ShowWindow(SW_HIDE);
	m_NewLine1.ShowWindow(SW_HIDE);
	m_NewLine2.ShowWindow(SW_HIDE);
	m_NewAltLine1.ShowWindow(SW_HIDE);
	m_NewAltLine2.ShowWindow(SW_HIDE);
	
}

void CTMDControlDlg::DecodeCDDCmd(CString strEqValue)
{
	CString sTemp = strEqValue;
	CString sGraphic, sFlash, sL1, sL1a, sL2, sL2a;
	CString sNew, sAltNew;
	int nPos, nAlt;
	
	// Get the graphic code first
	nPos = sTemp.Find(",");
	sGraphic = sTemp.Left(nPos);
	m_NewIcon.SetWindowText(GetPctgmName(atoi(sGraphic)));	//*YL*
	sTemp = sTemp.Right(sTemp.GetLength() - nPos -1);
	
	// Get the flashing 
	nPos = sTemp.Find(",");
	sFlash = sTemp.Left(nPos);
	
	int nFlashMode = atoi(sFlash);
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}
	
	else
	{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
		
	}
	
	sTemp = sTemp.Right(sTemp.GetLength() - nPos -1);
	// Get Line1/Line1a
	nPos = sTemp.Find(",");
	sL1 = sTemp.Left(nPos);
	
	sTemp = sTemp.Right(sTemp.GetLength() - nPos -1);
	
	nAlt = sL1.Find("/");
	
	if (nAlt >= 0){
		sNew = sL1.Left(nAlt);
		sAltNew = sL1.Right(sL1.GetLength()-nAlt-1);
	}
	
	else {
		sNew = sL1;
		sAltNew = _T("");
	}
	
	m_NewLine1.SetWindowText(sNew);
	m_NewAltLine1.SetWindowText(sAltNew);
	
	// Get Line2/ Line2a
	nAlt = sTemp.Find("/");
			 
	if (nAlt >=0)
	{
		 sNew = sTemp.Left(nAlt);
		 sAltNew = sTemp.Right(sTemp.GetLength() - nAlt -1);	 
	}
	
	else
	{
		 sNew = sTemp;
		 sAltNew = _T("");
	}
			 
	 m_NewAltLine2.SetWindowText(sAltNew);
	 m_NewLine2.SetWindowText(sNew);
			 
	 UpdateData(FALSE);
			 
}

bool CTMDControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<TMDMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}
