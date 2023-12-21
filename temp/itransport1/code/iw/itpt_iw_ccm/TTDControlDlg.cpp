// TTDControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: TTDControlDlg.cpp
//
// Objective: This class implements the controls of TTD.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "TTDControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTTDControlDlg dialog


CTTDControlDlg::CTTDControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTTDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTDControlDlg)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	m_bFlashMode = FALSE;
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bBtnStatus = false;
	bGisEC = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;

	// initialize 
	stCurStatus.iBrightness = stNewStatus.iBrightness;
	stCurStatus.iFlashMode = stNewStatus.iFlashMode;
	stCurStatus.Dsp = stNewStatus.Dsp;
	stCurStatus.Ds1 = stNewStatus.Ds1;
	stCurStatus.Ds2 = stNewStatus.Ds2;

	sFlashingDesc[0] = "Not flashing";
	sFlashingDesc[1] = "Flashing";
	sFlashingDesc[2] = "";
	sFlashingDesc[3] = "";

	bReSendCommand = FALSE;

}


void CTTDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTTDControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDB_RES, m_cCDBRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_NEW_ALT1, m_NewAlt1);
	DDX_Control(pDX, IDC_NEW_LINE1, m_NewLine1);
	DDX_Control(pDX, IDC_NEW_ALT2, m_NewAlt2);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_FLASH, m_CurFlash);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Control(pDX, IDC_CUR_ALT2, m_CurAlt2);
	DDX_Control(pDX, IDC_CUR_ALT1, m_CurAlt1);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Check(pDX, IDC_FLASH_MODE, m_bFlashMode);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	DDX_Control(pDX, IDC_DEST1, m_CurDest1);
	DDX_Control(pDX, IDC_DEST1A, m_CurDest1a);
	DDX_Control(pDX, IDC_DEST2, m_CurDest2);
	DDX_Control(pDX, IDC_DEST2A, m_CurDest2a);
	DDX_Control(pDX, IDC_DEST3, m_CurDest3);
	DDX_Control(pDX, IDC_DEST3A, m_CurDest3a);
	DDX_Control(pDX, IDC_TIME1, m_CurTime1);
	DDX_Control(pDX, IDC_TIME1A, m_CurTime1a);
	DDX_Control(pDX, IDC_TIME2, m_CurTime2);
	DDX_Control(pDX, IDC_TIME2A, m_CurTime2a);
	DDX_Control(pDX, IDC_TIME3, m_CurTime3);
	DDX_Control(pDX, IDC_TIME3A, m_CurTime3a);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTTDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTTDControlDlg)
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
// CTTDControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTTDControlDlg::OnInitDialog() 
{
	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL,(FRAME_DEFAULT_X-rc.right+rc.left)/2,(FRAME_DEFAULT_Y-rc.bottom+rc.top)/2,rc.right-rc.left,rc.bottom-rc.top,SWP_SHOWWINDOW);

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
		
		if (strEqType.Compare("cdb") == 0)
		{ // brightness control
			DecodeCDBCmd(iValSelected);
			((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
		}
		
		if (strEqType.Compare("cdl") == 0) 
		{
			DecodeCDLString(strEqValue);
		}

		((CButton*)GetDlgItem(IDC_FLASH_MODE))->EnableWindow(FALSE);
		m_NewLine1.EnableWindow(FALSE);
		m_NewAlt1.EnableWindow(FALSE);
		m_NewAlt2.EnableWindow(FALSE);
		DisableRadioBtn();
	}
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

//		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
		m_Apply.SetWindowText("Modify");
//-------------------------------------------------------
		m_Cancel.ShowWindow(SW_HIDE);
		m_Default.EnableWindow(TRUE);	// Leong HC - 20/01/04
		m_ViewGIS.EnableWindow(TRUE);

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		
		if (strEqType.Compare("cdb") == 0)
		{ // brightness control
			DecodeCDBCmd(iValSelected);
			m_VmsLib.ShowWindow(SW_HIDE);
		}
		
		if (strEqType.Compare("cdl") == 0) 
		{
			DecodeCDLString(strEqValue);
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
			EnableButton(TRUE);
			bBtnStatus = true;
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

void CTTDControlDlg::DoAction(CString sType, CString sCommand)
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
			EnableButton(TRUE);
			bBtnStatus = true;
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
			SetNewTTDDefaultVMS(sCommand);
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
		GetDlgItem(IDC_FLASH_MODE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT2)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_STATIC_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE2)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_STATIC_BRIGHTNESS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RADIO3)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_APPLY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CANCEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VMS_LIB)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VIEW_GIS)->ShowWindow(SW_HIDE);
	
		
		GetDlgItem(IDC_CDB_RES)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CDL_RES)->ShowWindow(SW_HIDE);

	}

}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::ST_TTD CTTDControlDlg::GetCurrentStatus() 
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

int CTTDControlDlg::ShowCurrentStatus(CGlobeVar::ST_TTD stTid) 
{
	int	iShow = SW_SHOW;
	int nTemp;
	CString str;

	str = stTid.Status;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<5)			//*YL*
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[5];		
	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurLine1.SetWindowText(stTid.sLine1);
	m_CurAlt1.SetWindowText(stTid.sLine1a);
	m_CurAlt2.SetWindowText(stTid.sLine2a);


	//////////// version  6.19 //////////////
   	m_CurDest1.SetWindowText(stTid.sDest1);
    m_CurDest1a.SetWindowText(stTid.sDest1a);
	m_CurDest2.SetWindowText(stTid.sDest2);
	m_CurDest2a.SetWindowText(stTid.sDest2a);
	m_CurDest3.SetWindowText(stTid.sDest3);
	m_CurDest3a.SetWindowText(stTid.sDest3a);


   	m_CurTime1.SetWindowText(stTid.sTime1);
    m_CurTime1a.SetWindowText(stTid.sTime1a);
	m_CurTime2.SetWindowText(stTid.sTime2);
	m_CurTime2a.SetWindowText(stTid.sTime2a);
	m_CurTime3.SetWindowText(stTid.sTime3);
	m_CurTime3a.SetWindowText(stTid.sTime3a);
   //////////////////////////////////////////////////


	int nFlashMode = stTid.iFlashMode ;
	if( nFlashMode>= 0 && nFlashMode < 4){
		m_CurFlash.SetWindowText(sFlashingDesc[nFlashMode]);
	}
				
	else{
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "IW Error";
		ErrorDlg.m_sMsg = "Value of Flashing Mode is out of range !";
		ErrorDlg.DoModal();
	}

	if ((stTid.iBrightness >= 0) && (stTid.iBrightness <= 2))	//*YL*
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);
	//*YL*-----------------------------------------------------------------------------

	HideCurrentStatus(FALSE);
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);

	int cdl_ack,cdb_ack; 
	cdl_ack = stTid.cdl_ack;
	cdb_ack = stTid.cdb_ack;

// 	if (cdl_ack >= 0 && cdl_ack <= 99 )
// 		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
// 	if(cdb_ack >= 0 && cdb_ack <= 99)
// 		m_cCDBRes.SetWindowText(REPLY_STATE[cdb_ack]);
	
	return nTemp;
}

void CTTDControlDlg::HideCurrentStatus(BOOL bHide) 
{
//	m_cCDBRes.SetWindowText("");	//*YL*
//	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));		
		m_CurFlash.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
		m_CurLine1.SetWindowText(_T(""));
		m_CurAlt1.SetWindowText(_T(""));
		m_CurAlt2.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	m_cOpeState.ShowWindow(iShow);
	m_CurFlash.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
	m_CurLine1.ShowWindow(iShow);
	m_CurAlt1.ShowWindow(iShow);
	m_CurAlt2.ShowWindow(iShow);

	EnableButton(FALSE);
}

void CTTDControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	m_CurLine1.SetWindowText("");
	m_CurAlt1.SetWindowText("");
	m_CurAlt2.SetWindowText("");

	m_CurFlash.SetWindowText("");	
	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
	GetDlgItem(IDC_CDB_RES)->SetWindowText("");
}

void CTTDControlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDBRes.SetWindowText("");	//*YL*
//	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_NewLine1.SetWindowText(_T(""));
		m_NewAlt1.SetWindowText(_T(""));
		m_NewAlt2.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}

	((CButton*)GetDlgItem(IDC_FLASH_MODE))->ShowWindow(iShow);
	m_NewLine1.ShowWindow(iShow);
	m_NewAlt1.ShowWindow(iShow);
	m_NewAlt2.ShowWindow(iShow);
}

//*YL*--------------------------------------------------------
/*
void CTTDControlDlg::ShowNewStatus(CGlobeVar::ST_TTD stTid) 
{
	int	iShow=SW_SHOW;
		
	m_NewLine1.SetWindowText(stTid.sLine1);
	m_NewAlt1.SetWindowText(stTid.sLine1a);
	m_NewAlt2.SetWindowText(stTid.sLine2a);

	m_NewBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);

	HideNewStatus(FALSE);
}
*/

void CTTDControlDlg::ShowNewStatus(CGlobeVar::ST_T_TTD stTTtd) 
{
	CString sNoYes[] = {"No", "Yes"};
		
	m_NewLine1.SetWindowText(stTTtd.sLine1);
	m_NewAlt1.SetWindowText(stTTtd.sLine1a);
	m_NewAlt2.SetWindowText(stTTtd.sLine1b);

	// ?????
	//m_NewBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTid.iBrightness]);
	HideNewStatus(FALSE);
}
//*YL*--------------------------------------------------------

void CTTDControlDlg::ClearAllStatus()
{
	stNewStatus.sLine1 = _T("");
	stNewStatus.sLine1a = _T("");
	stNewStatus.sLine2a = _T("");
	stNewStatus.iBrightness = -1;

	stCurStatus = stNewStatus;

	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	UncheckRadioBtn();
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTTDControlDlg::OnApply() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	stNewStatus.iBrightness = m_nBrightness;

	if (m_bFlashMode == TRUE) {
		stNewStatus.iFlashMode = 1;
	}
	else {
		stNewStatus.iFlashMode = 0;
	}

	m_cCDBRes.SetWindowText("");	//*YL*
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

		for (i=0; i<nSize;i++)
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

void CTTDControlDlg::OnCancel() 
{
	m_cCDBRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	m_NewLine1.SetWindowText(_T(""));
	m_NewAlt1.SetWindowText(_T(""));
	m_NewAlt2.SetWindowText(_T(""));
	
	((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	
	UncheckRadioBtn();
	HideNewStatus(TRUE);
	//if (pResponseDlg!=NULL)
	//	pResponseDlg->DoAction("Close Window", "");
	
}

void CTTDControlDlg::OnViewGis() 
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

void CTTDControlDlg::OnVmsLib() 
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "TTD");
	if (vmsLibDlg.DoModal() == IDOK)
	{
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (stCurStatus.Status == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------
		ShowNewStatus(vmsLibDlg.m_TTDLibDlg.stCurLibStatus);
		
		//Set New Status here
		stNewStatus.sLine1 = vmsLibDlg.m_TTDLibDlg.stCurLibStatus.sLine1;
		stNewStatus.sLine1a = vmsLibDlg.m_TTDLibDlg.stCurLibStatus.sLine1a;
		stNewStatus.sLine2a = vmsLibDlg.m_TTDLibDlg.stCurLibStatus.sLine1b;
		
		if (bBtnStatus)
			EnableButton(TRUE);
	}
}

void CTTDControlDlg::OnRadioBrightness() 
{
	//if (bBtnStatus)			//*YL*
	//EnableButton(TRUE);		//*YL*
}

/***************************
  Get default value for TTD 
  Yang xiaobo
  01/07/2006 modified
**************************/
void CTTDControlDlg::OnDefault() 
{
// 	int idx;
// 	CString sMsg,sTemp;
// 	CString sLine1 = "";
// 	CString sLine1a = "";
// 	CString sLine1b = "";
// 
// 	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));
// 	
// 	// flashing mode
// 	/////////////////////////////////////////
// 	idx = sMsg.Find(',');
//     sTemp = sMsg.Left(idx); 
//     stNewStatus.iFlashMode = atoi(sTemp); 
// 	m_bFlashMode = stNewStatus.iFlashMode;
//     ///////////////////////////////////
// 
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	// Get 1st line
// 	idx = sMsg.Find('/');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sLine1 = sMsg.Left(idx);
// 	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	// Get alt line a & alt line b
// 	idx = sMsg.Find('/');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sLine1b = sMsg.Right(sMsg.GetLength() - idx - 1);
// 	sLine1a = sMsg.Left(idx);
// 
// 	// Display
// 	m_nBrightness = -1;		//*YL*
// 	UpdateData(false);		//*YL*
// 
// 	m_NewLine1.SetWindowText(sLine1); 
// 	m_NewAlt1.SetWindowText(sLine1a);
// 	m_NewAlt2.SetWindowText(sLine1b);
// 
// 	stNewStatus.sLine1 = sLine1;
// 	stNewStatus.sLine1a = sLine1a;
// 	stNewStatus.sLine2a = sLine1b;
// 
// 	HideNewStatus(FALSE);
// 	if (bBtnStatus)
// 		EnableButton(TRUE);

	if(!bMutipleEqt){
		SetNewTTDDefaultVMS(sSelEquipID);
		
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
			TTDMultiDefault stTemp;
			
			for (int i=0; i<nSize; i++)
			{
				try{
					SetNewTTDDefaultVMS(pDlg->sSelIDArray[i]);
					stTemp.eqtid = pDlg->sSelIDArray[i];
					stTemp.ttdvms = stNewStatus;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CTTDControlDlg::OnDefault", "Error occurred");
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

void CTTDControlDlg::SetNewTTDDefaultVMS(CString EquipmentID)
{
	int idx;
	CString sMsg,sTemp;
	CString sLine1 = "";
	CString sLine1a = "";
	CString sLine1b = "";

	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&sMsg));
	
	// flashing mode
	/////////////////////////////////////////
	idx = sMsg.Find(',');
    sTemp = sMsg.Left(idx); 
    stNewStatus.iFlashMode = atoi(sTemp); 
	m_bFlashMode = stNewStatus.iFlashMode;
    ///////////////////////////////////

	if (idx == -1) idx = sMsg.GetLength();
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	// Get 1st line
	idx = sMsg.Find('/');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	// Get alt line a & alt line b
	idx = sMsg.Find('/');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1b = sMsg.Right(sMsg.GetLength() - idx - 1);
	sLine1a = sMsg.Left(idx);

	// Display
	m_nBrightness = -1;		//*YL*
	UpdateData(false);		//*YL*

	m_NewLine1.SetWindowText(sLine1); 
	m_NewAlt1.SetWindowText(sLine1a);
	m_NewAlt2.SetWindowText(sLine1b);

	stNewStatus.sLine1 = sLine1;
	stNewStatus.sLine1a = sLine1a;
	stNewStatus.sLine2a = sLine1b;
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTTDControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue, sMsgOut;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);

	if (stNewStatus.iBrightness >= 0)
		sCommand1.Format("cdb%d", stNewStatus.iBrightness);
	else
		sCommand1 = "";
	
	// State of line message window box determine if 
	// an empty message or no message selection is chosen
	if (m_NewLine1.IsWindowVisible() == TRUE) {
		LineMsgOutput(sMsgOut);
		sCommand2.Format("cdl%d,%s", stNewStatus.iFlashMode, sMsgOut);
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

void CTTDControlDlg::SendEquipmentControl(CString sEquipID)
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

	CString sMsgValue, sPart1, sOther;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl ;		
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;

	//if (( stNewStatus.iBrightness != stCurStatus.iBrightness) && (stNewStatus.iBrightness !=-1))	//*YL*
	if (stNewStatus.iBrightness != -1)	//*YL*
	{
		// cdb control, adjust the brightness 
		sMsgValue.Format("%d", stNewStatus.iBrightness);
		emasRemoteCtrl.CtrlTypeCode = "cdb";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "TTD";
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
			m_cCDBRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
	
	Sleep(3);

	stNewStatus.sLine1.TrimRight();
	stNewStatus.sLine1a.TrimRight();
	stNewStatus.sLine2a.TrimRight();

	stCurStatus.sLine1.TrimRight();
	stCurStatus.sLine1a.TrimRight();
	stCurStatus.sLine2a.TrimRight();
	
	//do not check the messages are changed or not	//*YL*
	//if ((stNewStatus.sLine1 == stCurStatus.sLine1) && (stNewStatus.sLine1a == stCurStatus.sLine1a)
	//	&& (stNewStatus.sLine2a == stCurStatus.sLine2a) && (stNewStatus.iFlashMode == stCurStatus.iFlashMode))
	//{
	//	// No change is done
	//	if (nApplyBehavior != 2)
	//		m_cCDLRes.SetWindowText("Not sent");	//*YL*
	//	return;
	//}

	// State of message box determine if an empty message or no message selection is chosen
	if (m_NewLine1.IsWindowVisible() == FALSE) 
	{
		if (nApplyBehavior != 2)
			m_cCDLRes.SetWindowText("Not sent");	//*YL*
		return;
	}

	sOther.Format("%d,", stNewStatus.iFlashMode);
	LineMsgOutput(sPart1);
	
	sMsgValue = sOther + sPart1;
	emasRemoteCtrl.CtrlTypeCode = "cdl";
	//		sMsgValue.Format("%d, %s/%s/%s", stNewStatus.iFlashMode, stNewStatus.sLine1,
	//						 stNewStatus.sLine1a, stNewStatus.sLine2a);
	emasRemoteCtrl.NewValue = sMsgValue;
	emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
	
	if (nApplyBehavior != 2) {	//*YL*
		tReply.sCommandID = emasRemoteCtrl.CmdID;
		tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName = "TTD";
		tReply.sEqtID = sEquipID;		//*YL*
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}	//*YL*
		
	pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
	EnableButton(FALSE);	//*YL*
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
}

void CTTDControlDlg::SendMultiEquipmentControl()
{
	CString sMsg;
	log.Message("CTTDControlDlg::SendMultiEquipmentControl() starts", "");

	EnableButton(TRUE);

	if (pFrame->bCurrentEmas_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
	
	CString sMsgValue, sPart1, sOther;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	std::vector<TTDMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = it->eqtid;

		if (it->ttdvms.iBrightness != -1)	//*YL*
		{
			sMsgValue.Format("%d", stNewStatus.iBrightness);
			emasRemoteCtrl.CtrlTypeCode = "cdb";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
			{
				log.Message("CTTDControlDlg::SendRemoteControl() failed", it->eqtid);
				FailedEqt.push_back(it->eqtid);
			}
			EnableButton(FALSE);
		}

		it->ttdvms.sLine1.TrimRight();
		it->ttdvms.sLine1a.TrimRight();
		it->ttdvms.sLine2a.TrimRight();

		sOther.Format("%d,", it->ttdvms.iFlashMode);
		LineMsgOutput(sPart1, it->ttdvms);

		sMsgValue = sOther + sPart1;
		emasRemoteCtrl.CtrlTypeCode = "cdl";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
		{
			log.Message("CTTDControlDlg::SendRemoteControl() failed", it->eqtid);
			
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
		log.Message("CTTDControlDlg::SendMultiEquipmentControl()", sMsg);
		AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
	}
}

void CTTDControlDlg::LineMsgOutput(CString &sMsgOut)
{
	CString sPart1;

	//-------------Part 1 ------------------------------------------
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a != "") && (stNewStatus.sLine2a != ""))
	{
		sPart1 = stNewStatus.sLine1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine1a;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine2a;
	}
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a == "") && (stNewStatus.sLine2a == ""))
	{
		sPart1 = stNewStatus.sLine1;
	}
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a != "") && (stNewStatus.sLine2a == ""))
	{
		sPart1 = stNewStatus.sLine1;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine1a;
	}
	if ((stNewStatus.sLine1 != "") && (stNewStatus.sLine1a == "") && (stNewStatus.sLine2a != ""))
	{
		sPart1 = stNewStatus.sLine1;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine2a;
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a != "") && (stNewStatus.sLine2a == ""))
	{
		sPart1 = stNewStatus.sLine1a;
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a == "") && (stNewStatus.sLine2a != ""))
	{
		sPart1 = stNewStatus.sLine2a;
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a != "") && (stNewStatus.sLine2a != ""))
	{
		sPart1 = stNewStatus.sLine1a;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stNewStatus.sLine2a;
	}
	if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a == "") && (stNewStatus.sLine2a == ""))
	{
		sPart1 = "";
	}
	
	sMsgOut = sPart1;
}

void CTTDControlDlg::LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TTD &stTtd)
{
	CString sPart1;
	
	//-------------Part 1 ------------------------------------------
	if ((stTtd.sLine1 != "") && (stTtd.sLine1a != "") && (stTtd.sLine2a != ""))
	{
		sPart1 = stTtd.sLine1 + "/";
		sPart1 = sPart1 + stTtd.sLine1a;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stTtd.sLine2a;
	}
	if ((stTtd.sLine1 != "") && (stTtd.sLine1a == "") && (stTtd.sLine2a == ""))
	{
		sPart1 = stTtd.sLine1;
	}
	if ((stTtd.sLine1 != "") && (stTtd.sLine1a != "") && (stTtd.sLine2a == ""))
	{
		sPart1 = stTtd.sLine1;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stTtd.sLine1a;
	}
	if ((stTtd.sLine1 != "") && (stTtd.sLine1a == "") && (stTtd.sLine2a != ""))
	{
		sPart1 = stTtd.sLine1;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stTtd.sLine2a;
	}
	if ((stTtd.sLine1 == "") && (stTtd.sLine1a != "") && (stTtd.sLine2a == ""))
	{
		sPart1 = stTtd.sLine1a;
	}
	if ((stTtd.sLine1 == "") && (stTtd.sLine1a == "") && (stTtd.sLine2a != ""))
	{
		sPart1 = stTtd.sLine2a;
	}
	if ((stTtd.sLine1 == "") && (stTtd.sLine1a != "") && (stTtd.sLine2a != ""))
	{
		sPart1 = stTtd.sLine1a;
		sPart1 = sPart1 + "/";
		sPart1 = sPart1 + stTtd.sLine2a;
	}
	if ((stTtd.sLine1 == "") && (stTtd.sLine1a == "") && (stTtd.sLine2a == ""))
	{
		sPart1 = "";
	}
	
	sMsgOut = sPart1;
}


void CTTDControlDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx = sReply.Find('|');
	sEqtID = sReply.Left(idx);
	sReply = sReply.Mid(idx + 1);
	
	//sCtrlType = sReply.Left(3);
	//sCode = sReply.Mid(3);
	
		idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

	sCtrlType.MakeUpper();
	int nReply = atoi(sCode);

	if (sEqtID == sSelEquipID) {
		if (sCtrlType.Compare("CDB") == 0)
			m_cCDBRes.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("CDL") == 0)
			m_cCDLRes.SetWindowText(REPLY_STATE[nReply]);
	}

	CString str1, str2;
	m_cCDBRes.GetWindowText(str1);
	m_cCDLRes.GetWindowText(str2);
	if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) {
	DelayAwhile();  // version 6.40
		EnableButton(TRUE);
		m_Default.EnableWindow(TRUE);
		m_VmsLib.EnableWindow(TRUE);
	}
	
}

void CTTDControlDlg::ParseCommand(CString sCommand)
{
	CString sTemp, sLine1,sLine1a,sLine1b,sSubCmd;

	sSubCmd = sCommand.Right(4);
	sCommand = sCommand.Left(sCommand.GetLength()-4);
	int nPos= sCommand.Find("/");

	if (nPos < 0)
	{
		return;
	}

	sLine1 =sCommand.Left(nPos);
	sTemp =sCommand.Right(sCommand.GetLength()-(nPos+1));

	nPos = sTemp.Find("/");

	if (nPos < 0)
	{
		sLine1a = sTemp;
		sLine1b = _T("");
	}

	else
	{
		sLine1a = sTemp.Left(nPos);
		sLine1b = sTemp.Right(sTemp.GetLength()-(nPos+1));
	}

	sSubCmd = sSubCmd.Right(3);
	nPos = sSubCmd.Find("|");
	sTemp = sSubCmd.Left(nPos);
	stCurStatus.iFlashMode=atoi(sTemp);

	sTemp = sSubCmd.Right(sSubCmd.GetLength()-(nPos+1));
	stCurStatus.iBrightness=atoi(sTemp);

	stCurStatus.iFlashMode=0;
	stCurStatus.iBrightness=0;
	stCurStatus.sLine1=sLine1;
	stCurStatus.sLine1a=sLine1a;
	stCurStatus.sLine2a=sLine1b;
	ShowCurrentStatus(stCurStatus);
}

void CTTDControlDlg::DecodeCDLString(CString strEqValue)
{
	CString sTemp = strEqValue;
	CString sFlash, sL1, sL1a, sL2a;
	CString sNew, sAltNew;
	int nPos, nAlt;
	
	// Get the flashing 
	nPos	= sTemp.Find(",");
	sFlash	= sTemp.Left(nPos);

	stNewStatus.iFlashMode = atoi(sFlash);
	if (atoi(sFlash) == 1) {
		((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(1);
	}
	else {
		((CButton*)GetDlgItem(IDC_FLASH_MODE))->SetCheck(0);
	}
	
	sTemp = sTemp.Right(sTemp.GetLength() - nPos -1);
	// Get Line1/Line1a/Line2a
	
	nAlt = sTemp.Find("/");
				if (nAlt >= 0){
					sNew = sTemp.Left(nAlt);
					sTemp = sTemp.Right(sTemp.GetLength()-nAlt-1);
					nAlt = sTemp.Find("/");
					if (nAlt >= 0){
						sL1a = sTemp.Left(nAlt);
						sL2a = sTemp.Right(sTemp.GetLength() -nAlt-1);
					}
					else{
						sL1a = sTemp;
						sL2a = _T("");
					}
					
				}
				
				else{
					sNew = sTemp;
					sL1a = _T("");
					sL2a = _T("");
				}
				
				
				
				stNewStatus.sLine1 = sNew;
				stNewStatus.sLine1a = sL1a;
				stNewStatus.sLine2a = sL2a;
				
				m_NewLine1.SetWindowText(sNew);
				m_NewAlt1.SetWindowText(sL1a);
				m_NewAlt2.SetWindowText(sL2a);
				
				UncheckRadioBtn();
}

void CTTDControlDlg::DecodeCDBCmd(int iValSelected)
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

	m_NewLine1.ShowWindow(SW_HIDE);
	m_NewAlt1.ShowWindow(SW_HIDE);
	m_NewAlt2.ShowWindow(SW_HIDE);

	((CButton*)GetDlgItem(IDC_FLASH_MODE))->ShowWindow(SW_HIDE);
	
}

bool CTTDControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<TTDMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}