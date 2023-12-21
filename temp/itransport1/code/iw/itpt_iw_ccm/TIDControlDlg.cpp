// TIDControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: TIDControlDlg.cpp
//
// Objective: This class implements the controls of TID.
//
// Author	: Zhou Liang
// Created	: June 2003
// Modified : Chen Yinghe
//			  Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "TIDControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include "GlobeVar.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTIDControlDlg dialog

CTIDControlDlg::CTIDControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTIDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIDControlDlg)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bBtnStatus	= false;
	bGisEC	= false;
	bPPEdit	= false;
	bDisableVMSLibButton = FALSE;
	bReSendCommand = FALSE;

	// initialize
	stCurStatus.iFlashMode = stNewStatus.iFlashMode = 0;
	stCurStatus.iBrightness = stNewStatus.iBrightness = 0;
	stCurStatus.Dsp = stNewStatus.Dsp = 0;
	stCurStatus.Ds1 = stNewStatus.Ds1 = 0;
	stCurStatus.Ds2 = stNewStatus.Ds2 = 0;

	sFlashingDesc[0] = "Text and Pic no flashing";
	sFlashingDesc[1] = "Text flashing";
	sFlashingDesc[2] = "Pic flashing";
	sFlashingDesc[3] = "Both flashing";
}

void CTIDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIDControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Control(pDX, IDC_NEW_ALT_LINE2, m_NewAltLine2);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_NEW_LINE2, m_NewLine2);
	DDX_Control(pDX, IDC_NEW_LINE1, m_NewLine1);
	DDX_Control(pDX, IDC_NEW_FLASH, m_NewFlash);
	DDX_Control(pDX, IDC_NEW_BRIGHT, m_NewBright);
	DDX_Control(pDX, IDC_NEW_ALT_LINE1, m_NewAltLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTIDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTIDControlDlg)
	ON_BN_CLICKED(IDC_APPLY, OnApply)
	ON_BN_CLICKED(IDC_VMS_LIB, OnVmsLib)
	ON_BN_CLICKED(IDC_RADIO1, OnRadioBrightness)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_RADIO2, OnRadioBrightness)
	ON_WM_PAINT()
	ON_BN_CLICKED(IDC_RADIO3, OnRadioBrightness)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTIDControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTIDControlDlg::OnInitDialog()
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

		m_ViewGIS.EnableWindow(TRUE);

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);

		if (strEqType.Compare("cdl") == 0)
		{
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
			DecodeCDLCmd(iValSelected);
			m_VmsLib.ShowWindow(SW_HIDE);
		}

		if (strEqType.Compare("cdd") == 0) {
			DecodeCDDCmd(strEqValue);

			m_VmsLib.ShowWindow(SW_SHOW);
			DisableRadioBtn();
			UpdateData(FALSE);
		}
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsFunctionValid("CTRL_EMAS_VMS");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);	//*YL* 041125

		if ((nRes == 2) && (bOP)) {
			bBtnStatus = true;
			EnableButton(TRUE);
		}
		else {
			bBtnStatus = false;
			EnableButton(FALSE);
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CTIDControlDlg::DoAction(CString sType, CString sCommand)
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
		nApplyBehavior = 0;	
		sSelEquipID = sCommand;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		ClearAllStatus();
		OPE_STATUS nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(TRUE);

		if ((nRes == OPE_STATE_OPERATIONAL) && (bOP == TRUE)) {
			bBtnStatus = true;
			EnableButton(TRUE);
		}
		else {
			bBtnStatus = false;
			EnableButton(FALSE);
		}
		m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);
		m_ViewGIS.EnableWindow(TRUE);

		if(IsEqtInMultiDefaultList(sCommand))
		{
			SetNewTIDDefaultVMS(sCommand);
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
		m_Default.EnableWindow(TRUE);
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
		m_VmsLib.EnableWindow(TRUE);
		//m_Default.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(FALSE);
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
		m_Default.EnableWindow(FALSE);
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

	if (sType.Compare("EquipmentStatus") == 0)
	{
		ParseCommand(sCommand);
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

	if (sType.Compare("DISABLE_RADIO") == 0 )
	{
		DisableRadioBtn();
		SetCurIPStatus(true);
	}

	if (sType.Compare("ReSendCommand") == 0)
	{
		nApplyBehavior = 0;
		bDisableVMSLibButton = TRUE;
		bReSendCommand = TRUE;

	    m_VmsLib.EnableWindow(TRUE);
		m_Default.EnableWindow(TRUE);

		int nPos = sCommand.Find("|");
		sSelEquipID	= sCommand.Left(nPos);
		sSelEquipCmd= sCommand.Right(sCommand.GetLength()-nPos-1);
		return;
	}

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

		GetDlgItem(IDC_CDD_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CDL_RES)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_STATIC_BRIGHTNESS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO3)->ShowWindow(SW_HIDE);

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
CGlobeVar::ST_TID CTIDControlDlg::GetCurrentStatus()
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	if (bAddEquipPPlan || (nApplyBehavior == 1)) {
		// Do not update for New Status
	}
	else {
		stNewStatus = stCurStatus;
	}

	return stCurStatus;
}

OPE_STATUS CTIDControlDlg::ShowCurrentStatus(CGlobeVar::ST_TID stTid)
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

	str = stTid.Status;
	nTemp = atoi(str);
	if (nTemp>=OPE_STATE_NO_CONNECTION && nTemp< OPE_STATE_UNKNOWN)
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[OPE_STATE_UNKNOWN];
	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurIcon.SetWindowText(GetPctgmName(atoi(stTid.sGraphicCode)));
	m_CurLine1.SetWindowText(stTid.sLine1);
	m_CurLine2.SetWindowText(stTid.sLine2);

	m_CurAltLine1.SetWindowText(stTid.sLine1a);
	m_CurAltLine2.SetWindowText(stTid.sLine2a);

	int nFlashMode = stTid.iFlashMode;
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_CurFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	if ((stTid.iBrightness >= 0) && (stTid.iBrightness <= 2))
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);

	HideCurrentStatus(FALSE);
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);

	int cdl_ack,cdd_ack;
	cdl_ack = stTid.cdl_ack;
	cdd_ack = stTid.cdd_ack;

// 	if (cdl_ack >= 0 && cdl_ack <= 99 )
// 		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
// 	if(cdd_ack >= 0 && cdd_ack <= 99)
// 		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);

	return static_cast<OPE_STATUS>(nTemp);
}

void CTIDControlDlg::HideCurrentStatus(BOOL bHide)
{
	m_cCDDRes.SetWindowText("");
	m_cCDLRes.SetWindowText("");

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

void CTIDControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	m_CurIcon.SetWindowText("");
	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");

	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");

	m_CurFlash.SetWindowText("");
	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
}

void CTIDControlDlg::HideNewStatus(BOOL bHide)
{
	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_NewIcon.SetWindowText(_T(""));
		m_NewFlash.SetWindowText(_T(""));
		//m_NewBright.SetWindowText(_T(""));
		m_NewLine1.SetWindowText(_T(""));
		m_NewLine2.SetWindowText(_T(""));
		m_NewAltLine1.SetWindowText(_T(""));
		m_NewAltLine2.SetWindowText(_T(""));
	}
	else {
		iShow = SW_SHOW;
	}

	m_NewIcon.ShowWindow(iShow);
	m_NewFlash.ShowWindow(iShow);
	//m_NewBright.ShowWindow(iShow);
	m_NewLine1.ShowWindow(iShow);
	m_NewLine2.ShowWindow(iShow);
	m_NewAltLine1.ShowWindow(iShow);
	m_NewAltLine2.ShowWindow(iShow);
}

void CTIDControlDlg::ShowNewStatus(CGlobeVar::ST_T_TID stTTid)
{
	CString sNoYes;

	int nFlashMode = stTTid.rFlashing;
	if(nFlashMode>= 0 && nFlashMode < 4){
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

 	m_NewLine1.SetWindowText(stTTid.sLine1);
	m_NewLine2.SetWindowText(stTTid.sLine2);
	m_NewAltLine1.SetWindowText(stTTid.sLine1a);
	m_NewAltLine2.SetWindowText(stTTid.sLine2a);
	m_NewIcon.SetWindowText(GetPctgmName(stTTid.rGraphicCode));

	HideNewStatus(FALSE);
}

void CTIDControlDlg::ClearAllStatus()
{
	stNewStatus.sLine1 = _T("");
	stNewStatus.sLine1a = _T("");
	stNewStatus.sLine2 = _T("");
	stNewStatus.sLine2a = _T("");
	stNewStatus.iBrightness = -1;

	stCurStatus = stNewStatus;

	UncheckRadioBtn();
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTIDControlDlg::OnApply()
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CString sTemp;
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
			AddToCmdList(pDlg->sSelIDArray[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default:
		break;
	}
	//m_nBrightness = -1;		//*YL*
	UpdateData(FALSE);
}

void CTIDControlDlg::OnCancel()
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

void CTIDControlDlg::OnViewGis()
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
			
			pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
			pAllDlg = (CEquipControlAllDlg*) (pDlg->GetParent());
			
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

void CTIDControlDlg::OnVmsLib()
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "TID");

	if (vmsLibDlg.DoModal() == IDOK) {
		if (bPPEdit)
			m_Apply.EnableWindow(TRUE);

		ShowNewStatus(vmsLibDlg.m_TIDLibDlg.stCurLibStatus);

		//Set New Status here
		stNewStatus.iFlashMode  = vmsLibDlg.m_TIDLibDlg.stCurLibStatus.rFlashing ;
		stNewStatus.sGraphicCode.Format("%d", vmsLibDlg.m_TIDLibDlg.stCurLibStatus.rGraphicCode);
		stNewStatus.sLine1 = vmsLibDlg.m_TIDLibDlg.stCurLibStatus.sLine1;
		stNewStatus.sLine1a = vmsLibDlg.m_TIDLibDlg.stCurLibStatus.sLine1a;
		stNewStatus.sLine2 = vmsLibDlg.m_TIDLibDlg.stCurLibStatus.sLine2;
		stNewStatus.sLine2a = vmsLibDlg.m_TIDLibDlg.stCurLibStatus.sLine2a;

		if (bBtnStatus)
			EnableButton(TRUE);
	}
}

void CTIDControlDlg::OnRadioBrightness()
{
	//if (bBtnStatus)			//*YL*
	//EnableButton(TRUE);		//*YL*
}

void CTIDControlDlg::OnDefault()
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
// 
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
// 		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
// 	}
// 
// 	else {
// 		IWErrorMsgDlg ErrorDlg;
// 		ErrorDlg.m_sTitle = "IW Error";
// 		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
// 		ErrorDlg.DoModal();
// 	}
// 
// 	m_NewLine1.SetWindowText(sLine1);
// 	m_NewAltLine1.SetWindowText(sLine1a);
// 	m_NewLine2.SetWindowText(sLine2);
// 	m_NewAltLine2.SetWindowText(sLine2a);
// 
// 	// Set Value in stNewStatus
// 	stNewStatus.sGraphicCode = sIconCode;
// 	stNewStatus.iFlashMode = atoi(sFlashMode);
// 	stNewStatus.sLine1 = sLine1;
// 	stNewStatus.sLine2 = sLine2;
// 	stNewStatus.sLine1a = sLine1a;
// 	stNewStatus.sLine2a = sLine2a;

// 	HideNewStatus(FALSE);
// 	if (bBtnStatus)
// 		EnableButton(TRUE);

	if(!bMutipleEqt){
		SetNewTIDDefaultVMS(sSelEquipID);
		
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
			TIDMultiDefault stTemp;
			
			for (int i=0; i<nSize; i++)
			{
				try{
					SetNewTIDDefaultVMS(pDlg->sSelIDArray[i]);
					stTemp.eqtid = pDlg->sSelIDArray[i];
					stTemp.tidvms = stNewStatus;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CTIDControlDlg::OnDefault", "Error occurred");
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

void CTIDControlDlg::SetNewTIDDefaultVMS(CString EquipmentID)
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
		m_NewFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}

	else {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	m_NewLine1.SetWindowText(sLine1);
	m_NewAltLine1.SetWindowText(sLine1a);
	m_NewLine2.SetWindowText(sLine2);
	m_NewAltLine2.SetWindowText(sLine2a);

	// Set Value in stNewStatus
	stNewStatus.sGraphicCode = sIconCode;
	stNewStatus.iFlashMode = atoi(sFlashMode);
	stNewStatus.sLine1 = sLine1;
	stNewStatus.sLine2 = sLine2;
	stNewStatus.sLine1a = sLine1a;
	stNewStatus.sLine2a = sLine2a;
}


// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTIDControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue, sMsgOut;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);

	if (stNewStatus.iBrightness >= 0)
		sCommand1.Format("cdl%d", stNewStatus.iBrightness);
	else
		sCommand1 = "";

	// State of line message window box determine if
	// an empty message or no message selection is chosen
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

void CTIDControlDlg::SendEquipmentControl(CString sEquipID)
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

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CString sMsgValue, sCommand1, sCommand2;
	CString sOther, sPart, sMsgPart;
	CString sTemp;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	if (stNewStatus.iBrightness != -1)	//*YL*
	{
		sMsgValue.Format("%d", stNewStatus.iBrightness);
		emasRemoteCtrl.CtrlTypeCode = "cdl";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "VMS";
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

	// State of message box determine if an empty message or no message selection is chosen
	if (m_NewLine1.IsWindowVisible() == FALSE) {
		if (nApplyBehavior != 2)
			m_cCDDRes.SetWindowText("Not sent");	//*YL*
		return;
	}

	sOther.Format("%s,%d,", stNewStatus.sGraphicCode, stNewStatus.iFlashMode);
	LineMsgOutput(sMsgPart);

	sMsgValue = sOther + sMsgPart;
	emasRemoteCtrl.CtrlTypeCode = "cdd";
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

	if (nApplyBehavior != 2) {	//*YL*
		tReply.sCommandID	= emasRemoteCtrl.CmdID;
		tReply.sControlType	= emasRemoteCtrl.CtrlTypeCode;
		tReply.sAbbreveName	= "VMS";
		tReply.sEqtID		= sEquipID;		//*YL*
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}

	pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
	EnableButton(FALSE);
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
}

void CTIDControlDlg::SendMultiEquipmentControl()
{
	CString sMsg;
	log.Message("CTIDControlDlg::SendMultiEquipmentControl() starts", "");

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
	CString sMsgValue, sCommand1, sCommand2;
	CString sOther, sPart, sMsgPart;
	CString sTemp;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	std::vector<TIDMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = it->eqtid;

		if (it->tidvms.iBrightness != -1)	//*YL*
		{
			sMsgValue.Format("%d", stNewStatus.iBrightness);
			emasRemoteCtrl.CtrlTypeCode = "cdl";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
			{
				log.Message("CTIDControlDlg::SendRemoteControl() failed", it->eqtid);
				FailedEqt.push_back(it->eqtid);
			}
			EnableButton(FALSE);
		}

		it->tidvms.sLine1.TrimRight();
		it->tidvms.sLine1a.TrimRight();
		it->tidvms.sLine2.TrimRight();
		it->tidvms.sLine2a.TrimRight();

		sOther.Format("%s,%d,", it->tidvms.sGraphicCode, it->tidvms.iFlashMode);
		LineMsgOutput(sMsgPart, it->tidvms);

		sMsgValue = sOther + sMsgPart;
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
		{
			log.Message("CTIDControlDlg::SendRemoteControl() failed", it->eqtid);
			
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
		log.Message("CTIDControlDlg::SendMultiEquipmentControl()", sMsg);
		AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
	}
}

void CTIDControlDlg::LineMsgOutput(CString &sMsgOut)
{
	CString sPart1, sPart2;
	BOOL bSlash1 = false;
	BOOL bSlash2 = false;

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
	if (bSlash1 || bSlash2) {
		if (bSlash1 == false) sPart1 = sPart1 + "/";
		if (bSlash2 == false) sPart2 = sPart2 + "/";
	}
	//sMsgOut = sPart1 + sPart2;
	sMsgOut = sPart1 + "," + sPart2;
}

void CTIDControlDlg::LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TID &stTid)
{
	CString sPart1, sPart2;
	BOOL bSlash1 = false;
	BOOL bSlash2 = false;

	//-------------Part 1 ------------------------------------------
	if ((stTid.sLine1 != "") && (stTid.sLine1a != ""))
	{
		sPart1 = stTid.sLine1 + "/";
		sPart1 = sPart1 + stTid.sLine1a;
		bSlash1 = true;	//*YL*
	}
	if ((stTid.sLine1 != "") && (stTid.sLine1a == ""))
	{
		sPart1 = stTid.sLine1;
	}
	if ((stTid.sLine1 == "") && (stTid.sLine1a != ""))
	{
		//sPart1 = stNewStatus.sLine1a;		//*YL*
		sPart1 = "/" + stTid.sLine1a;	//*YL*
		bSlash1 = true;						//*YL*
	}
	if ((stTid.sLine1 == "") && (stTid.sLine1a == ""))
	{
		sPart1 = "";
	}
	//sPart1 = sPart1 + ",";	//*YL*

	// --------------Part 2 -----------------------------------------
	if ((stTid.sLine2 != "") && (stTid.sLine2a != ""))
	{
		sPart2 = stTid.sLine2 + "/";
		sPart2 = sPart2 + stTid.sLine2a;
		bSlash2 = true;	//*YL*
	}
	if ((stTid.sLine2 != "") && (stTid.sLine2a == ""))
	{
		sPart2 = stTid.sLine2;
	}
	if ((stTid.sLine2 == "") && (stTid.sLine2a != ""))
	{
		//sPart2 = stNewStatus.sLine2a;		//*YL*
		sPart2 = "/" + stTid.sLine2a;	//*YL*
		bSlash2 = true;						//*YL*
	}
	if ((stTid.sLine2 == "") && (stTid.sLine2a == ""))
	{
		sPart2 = "";
	}

	//----------------- check slash ---------------
	if (bSlash1 || bSlash2) {
		if (bSlash1 == false) sPart1 = sPart1 + "/";
		if (bSlash2 == false) sPart2 = sPart2 + "/";
	}
	//sMsgOut = sPart1 + sPart2;
	sMsgOut = sPart1 + "," + sPart2;
}

void CTIDControlDlg::DisplayResult(CString sReply)
{
	CString sCode, sCtrlType, sEqtID;
	int idx;

	idx		= sReply.Find('|');
	sEqtID	= sReply.Left(idx);
	sReply	= sReply.Mid(idx + 1);
	sCtrlType	= sReply.Left(3);
	sCode		= sReply.Mid(3);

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
		DelayAwhile();
		EnableButton(TRUE);
		m_Default.EnableWindow(TRUE);
		m_VmsLib.EnableWindow(TRUE);
	}
}

CString CTIDControlDlg::GetPctgmName(unsigned short rCode)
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

void CTIDControlDlg::ParseCommand(CString sCommand)
{
	CString sTemp, sLine1,sLine2,sSubCmd;
	sSubCmd = sCommand.Right(4);
	sCommand = sCommand.Left(sCommand.GetLength()-4);
	int nPos= sCommand.Find("|");

	if (nPos < 0)
	{
		return;
	}

	//position of the ICON
	sTemp =sCommand.Left(nPos);
	int nVal = atoi(sTemp);

	sTemp = sCommand.Right(sCommand.GetLength()-(nPos+1));
	nPos = sTemp.Find(",");

	if (nPos < 0)
	{
		return;
	}

	sLine1 = sTemp.Left(nPos);
	sLine2 = sTemp.Right(sTemp.GetLength()-(nPos+1));

	nPos = sLine1.Find("/");

	if (nPos<0)
	{
		//means no alternative msg
		stCurStatus.sLine1 = sLine1;
		stCurStatus.sLine1a=_T("");
	}

	else
	{
		stCurStatus.sLine1 = sLine1.Left(nPos);
		stCurStatus.sLine1a=sLine1.Right(sLine1.GetLength()-(nPos+1));
	}

	nPos = sLine2.Find("/");

	if (nPos<0)
	{
		//means no alternative msg
		stCurStatus.sLine2 = sLine2;
		stCurStatus.sLine2a=_T("");
	}

	else
	{
		stCurStatus.sLine2 = sLine2.Left(nPos);
		stCurStatus.sLine2a=sLine2.Right(sLine2.GetLength()-(nPos+1));
	}

	stCurStatus.sGraphicCode= pFrame->m_Globe.aPictogramData[nVal].sPath;

	sSubCmd = sSubCmd.Right(3);
	nPos = sSubCmd.Find("|");
	sTemp = sSubCmd.Left(nPos);
	stCurStatus.iFlashMode=atoi(sTemp);

	sTemp = sSubCmd.Right(sSubCmd.GetLength()-(nPos+1));
	stCurStatus.iBrightness=atoi(sTemp);
	ShowCurrentStatus(stCurStatus);
}

void CTIDControlDlg::DecodeCDLCmd(int iValSelected)
{
	switch (iValSelected)
	{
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

void CTIDControlDlg::DecodeCDDCmd(CString strEqValue)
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
	if (nAlt >= 0) // if "/" is found
	{
		sNew = sL1.Left(nAlt);
		sAltNew = sL1.Right(sL1.GetLength()-nAlt-1);
	}

	else
	{
		sNew = sL1;
		sAltNew = _T("");
	}

	m_NewLine1.SetWindowText(sNew);
	m_NewAltLine1.SetWindowText(sAltNew);

	// Get Line2/ Line2a
	nAlt = sTemp.Find("/");

	if (nAlt >=0){
		sNew = sTemp.Left(nAlt);
		sAltNew = sTemp.Right(sTemp.GetLength() - nAlt -1);
	}

	else{
		sNew = sTemp;
		sAltNew = _T("");
	}

	m_NewLine2.SetWindowText(sNew);
	m_NewAltLine2.SetWindowText(sAltNew);

	stNewStatus.sLine2 = sNew;
	stNewStatus.sLine2a = sAltNew;

	UpdateData(FALSE);
}

bool CTIDControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<TIDMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}