// TEDControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: TEDControlDlg.cpp
//
// Objective: This class implements the controls of TED.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "TEDControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTEDControlDlg dialog


CTEDControlDlg::CTEDControlDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTEDControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEDControlDlg)
	m_sOpeState = _T("");
	m_nBrightness = -1;
	//}}AFX_DATA_INIT
	nApplyBehavior = 0;
	bBtnStatus = false;
	bGisEC  = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;
	bReSendCommand = FALSE;
}


void CTEDControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEDControlDlg)
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_VMS_LIB, m_VmsLib);
	DDX_Control(pDX, IDC_NEW_LINE3, m_NewLine3);
	DDX_Control(pDX, IDC_NEW_LINE2, m_NewLine2);
	DDX_Control(pDX, IDC_NEW_LINE1, m_NewLine1);
	DDX_Control(pDX, IDC_NEW_ALT_LINE3, m_NewAltLine3);
	DDX_Control(pDX, IDC_NEW_ALT_LINE2, m_NewAltLine2);
	DDX_Control(pDX, IDC_NEW_ALT_LINE1, m_NewAltLine1);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
	DDX_Control(pDX, IDC_CUR_LINE1, m_CurLine1);
	DDX_Control(pDX, IDC_CUR_LINE2, m_CurLine2);
	DDX_Control(pDX, IDC_CUR_LINE3, m_CurLine3);
	DDX_Control(pDX, IDC_CUR_ALT_LINE3, m_CurAltLine3);
	DDX_Control(pDX, IDC_CUR_ALT_LINE2, m_CurAltLine2);
	DDX_Control(pDX, IDC_CUR_ALT_LINE1, m_CurAltLine1);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, IDC_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTEDControlDlg, CDialog)
	//{{AFX_MSG_MAP(CTEDControlDlg)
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
// CTEDControlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CTEDControlDlg::OnInitDialog() 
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
			DecodeCDLCmd(iValSelected);
		}
		
		if (strEqType.Compare("cdd") == 0) 
		{
			DecodeCDDString(strEqValue);
		}
		
		m_NewLine1.EnableWindow(FALSE);
		m_NewLine2.EnableWindow(FALSE);
		m_NewLine3.EnableWindow(FALSE);
		m_NewAltLine1.EnableWindow(FALSE);
		m_NewAltLine2.EnableWindow(FALSE);
		m_NewAltLine3.EnableWindow(FALSE);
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
		
		if (strEqType.Compare("cdd") == 0)
		{
			DecodeCDDString(strEqValue);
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

	return TRUE;	// return TRUE unless you set the focus to a control
					// EXCEPTION: OCX Property Pages should return FALSE
}

void CTEDControlDlg::DoAction(CString sType, CString sCommand)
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
			SetNewTEDDefaultVMS(sCommand);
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
		GetDlgItem(IDC_STATIC_ORIGINAL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALTERNATIVE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT_LINE1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT_LINE2)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_LINE3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_LINE3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_ALT_LINE3)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ALT_LINE3)->ShowWindow(SW_HIDE);
		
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
CGlobeVar::ST_TED CTEDControlDlg::GetCurrentStatus() 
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

int CTEDControlDlg::ShowCurrentStatus(CGlobeVar::ST_TED stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

	str = stTed.Status;
	nTemp = atoi(str);
	if (nTemp>=0 && nTemp<5)			//*YL*
		m_sOpeState = pFrame->m_Globe.OPE_STATE[nTemp];
	else
		m_sOpeState = pFrame->m_Globe.OPE_STATE[5];		//*YL*
	m_cOpeState.SetWindowText(m_sOpeState);

	m_CurLine1.SetWindowText(stTed.sLine1);
	m_CurLine2.SetWindowText(stTed.sLine2);
	m_CurLine3.SetWindowText(stTed.sLine3);
	
	m_CurAltLine1.SetWindowText(stTed.sLine1a);
	m_CurAltLine2.SetWindowText(stTed.sLine2a);
	m_CurAltLine3.SetWindowText(stTed.sLine3a);


	//if (stTed.iBrightness >= 0)									//*YL*
	if ((stTed.iBrightness >= 0) && (stTed.iBrightness <= 2))		//*YL*
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[stTed.iBrightness]);

	HideCurrentStatus(FALSE);
	m_Default.EnableWindow(TRUE);
	m_VmsLib.EnableWindow(TRUE);

	int cdl_ack,cdd_ack; 
	cdl_ack = stTed.cdl_ack;
	cdd_ack = stTed.cdd_ack;

// 	if (cdl_ack >= 0 && cdl_ack <= 99 )
// 		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
// 	if (cdd_ack >= 0 && cdd_ack <= 99) 
// 		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	
	
	return nTemp;
}

void CTEDControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
		m_CurLine1.SetWindowText(_T(""));
		m_CurLine2.SetWindowText(_T(""));
		m_CurLine3.SetWindowText(_T(""));
		m_CurAltLine1.SetWindowText(_T(""));
		m_CurAltLine2.SetWindowText(_T(""));
		m_CurAltLine3.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}
	m_cOpeState.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
	m_CurLine1.ShowWindow(iShow);
	m_CurLine2.ShowWindow(iShow);
	m_CurLine3.ShowWindow(iShow);
	m_CurAltLine1.ShowWindow(iShow);
	m_CurAltLine2.ShowWindow(iShow);
	m_CurAltLine3.ShowWindow(iShow);

	EnableButton(FALSE);
}

void CTEDControlDlg::ClearCurrentStatus()
{
	m_cOpeState.SetWindowText("");

	m_CurLine1.SetWindowText("");
	m_CurLine2.SetWindowText("");
	m_CurLine3.SetWindowText("");
	
	m_CurAltLine1.SetWindowText("");
	m_CurAltLine2.SetWindowText("");
	m_CurAltLine3.SetWindowText("");

	m_CurBright.SetWindowText("");

	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");
}

void CTEDControlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDDRes.SetWindowText("");	//*YL*
//	m_cCDLRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;

		//m_NewBright.SetWindowText(_T(""));
		m_NewLine1.SetWindowText(_T(""));
		m_NewLine2.SetWindowText(_T(""));
		m_NewLine3.SetWindowText(_T(""));
		m_NewAltLine1.SetWindowText(_T(""));
		m_NewAltLine2.SetWindowText(_T(""));
		m_NewAltLine3.SetWindowText(_T(""));
	}
	else
	{
		iShow = SW_SHOW;
	}

	//m_NewBright.ShowWindow(iShow);
	m_NewLine1.ShowWindow(iShow);
	m_NewLine2.ShowWindow(iShow);
	m_NewLine3.ShowWindow(iShow);
	m_NewAltLine1.ShowWindow(iShow);
	m_NewAltLine2.ShowWindow(iShow);
	m_NewAltLine3.ShowWindow(iShow);
}

//*YL*--------------------------------------------------
void CTEDControlDlg::ShowNewStatus(CGlobeVar::ST_T_TED stTTed) 
{
	m_NewLine1.SetWindowText(stTTed.sLine1);
	m_NewLine2.SetWindowText(stTTed.sLine2);
	m_NewLine3.SetWindowText(stTTed.sLine3);
	
	m_NewAltLine1.SetWindowText(stTTed.sLine1a);
	m_NewAltLine2.SetWindowText(stTTed.sLine2a);
	m_NewAltLine3.SetWindowText(stTTed.sLine3a);

	HideNewStatus(FALSE);
}
//*YL*--------------------------------------------------

void CTEDControlDlg::ClearAllStatus()
{
	stNewStatus.sLine1 = _T("");
	stNewStatus.sLine1a = _T("");
	stNewStatus.sLine2 = _T("");
	stNewStatus.sLine2a = _T("");
	stNewStatus.sLine3 = _T("");
	stNewStatus.sLine3a = _T("");
	stNewStatus.iBrightness = -1;

	stCurStatus = stNewStatus;

	UncheckRadioBtn();
}

// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CTEDControlDlg::OnApply() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	// 0 - Automatic, 1 - Forced to day, 2 - Forced to night
	stNewStatus.iBrightness = m_nBrightness;
	//m_NewLine1.GetWindowText(stNewStatus.sLine1);
	//m_NewLine2.GetWindowText(stNewStatus.sLine2);
	//m_NewLine3.GetWindowText(stNewStatus.sLine3);
	//m_NewAltLine1.GetWindowText(stNewStatus.sLine1a);
	//m_NewAltLine2.GetWindowText(stNewStatus.sLine2a);
	//m_NewAltLine3.GetWindowText(stNewStatus.sLine3a);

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
				pApp->pITSEquipCtrl->GetEquipStatus(pDlg->sSelIDArray[i], (void *)(&stTagStatus));
				nState = atoi(stTagStatus.Status);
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

void CTEDControlDlg::OnCancel() 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	m_cCDLRes.SetWindowText("");	//*YL*

	m_NewLine1.SetWindowText(_T(""));
	m_NewLine2.SetWindowText(_T(""));
	m_NewLine3.SetWindowText(_T(""));
	m_NewAltLine1.SetWindowText(_T(""));
	m_NewAltLine2.SetWindowText(_T(""));
	m_NewAltLine3.SetWindowText(_T(""));

	UncheckRadioBtn();
	HideNewStatus(TRUE);
	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CTEDControlDlg::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");
}

void CTEDControlDlg::OnVmsLib() 
{
	CVmsLibDlg vmsLibDlg;
	vmsLibDlg.DoAction("Init", "TED");

	if (vmsLibDlg.DoModal() == IDOK)
	{
		
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

		ShowNewStatus(vmsLibDlg.m_TEDLibDlg.stCurLibStatus);

		// Set New Status here
		stNewStatus.sLine1 = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine1;
		stNewStatus.sLine1a = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine1a;
		stNewStatus.sLine2 = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine2;
		stNewStatus.sLine2a = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine2a;
		stNewStatus.sLine3  = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine3;
		stNewStatus.sLine3a = vmsLibDlg.m_TEDLibDlg.stCurLibStatus.sLine3a;
			
		if (bBtnStatus)
			EnableButton(TRUE);
	}
}

void CTEDControlDlg::OnRadioBrightness() 
{
	//if (bBtnStatus)			//*YL*
	//	EnableButton(TRUE);	//*YL*
}

void CTEDControlDlg::OnDefault() 
{
// 	int idx;
// 	CString sMsg;
// 	CString sLine1	= "";
// 	CString sLine1a	= "";
// 	CString sLine2	= "";
// 	CString sLine2a	= "";
// 	CString sLine3	= "";
// 	CString sLine3a	= "";
// 
// 	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(sSelEquipID, (void *) (&sMsg));
// 
// 	// Get 1st line
// 	idx = sMsg.Find(',');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sLine1 = sMsg.Left(idx);
// 	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	// Get 2nd line & 3rd line
// 	idx = sMsg.Find(',');
// 	if (idx == -1) idx = sMsg.GetLength();
// 	sLine2 = sMsg.Left(idx);
// 	sLine3 = sMsg.Right(sMsg.GetLength() - idx - 1);
// 
// 	// Get line1 & line1a
// 	idx = sLine1.Find('/');
// 	if (idx == -1) idx = sLine1.GetLength();
// 	sLine1a = sLine1.Right(sLine1.GetLength() - idx - 1);
// 	sLine1 = sLine1.Left(idx);
// 
// 	// Get line2 & line2a
// 	idx = sLine2.Find('/');
// 	if (idx == -1) idx = sLine2.GetLength();
// 	sLine2a = sLine2.Right(sLine2.GetLength() - idx - 1);
// 	sLine2 = sLine2.Left(idx);
// 
// 	// Get line3 & line3a
// 	idx = sLine3.Find('/');
// 	if (idx == -1) idx = sLine3.GetLength();
// 	sLine3a = sLine3.Right(sLine3.GetLength() - idx - 1);
// 	sLine3 = sLine3.Left(idx);
// 
// 	// Display
// 	m_nBrightness = -1;		//*YL*
// 	UpdateData(false);		//*YL*
// 
// 	m_NewLine1.SetWindowText(sLine1); 
// 	m_NewAltLine1.SetWindowText(sLine1a);
// 	m_NewLine2.SetWindowText(sLine2);
// 	m_NewAltLine2.SetWindowText(sLine2a);
// 	m_NewLine3.SetWindowText(sLine3);
// 	m_NewAltLine3.SetWindowText(sLine3a);
// 
// 	stNewStatus.sLine1 = sLine1;
// 	stNewStatus.sLine2 = sLine2;
// 	stNewStatus.sLine3 = sLine3;
// 	stNewStatus.sLine1a = sLine1a;
// 	stNewStatus.sLine2a = sLine2a;
// 	stNewStatus.sLine3a = sLine3a;
	
// 	HideNewStatus(FALSE);
// 	if (bBtnStatus)
// 		EnableButton(TRUE);

	if(!bMutipleEqt){
		SetNewTEDDefaultVMS(sSelEquipID);
		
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
			TEDMultiDefault stTemp;
			
			for (int i=0; i<nSize; i++)
			{
				try{
					SetNewTEDDefaultVMS(pDlg->sSelIDArray[i]);
					stTemp.eqtid = pDlg->sSelIDArray[i];
					stTemp.tedvms = stNewStatus;
					m_MultiDefault.push_back(stTemp);
				}
				catch (...)
				{
					log.Error("CTEDControlDlg::OnDefault", "Error occurred");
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

void CTEDControlDlg::SetNewTEDDefaultVMS(CString EquipmentID)
{
	int idx;
	CString sMsg;
	CString sLine1	= "";
	CString sLine1a	= "";
	CString sLine2	= "";
	CString sLine2a	= "";
	CString sLine3	= "";
	CString sLine3a	= "";

	pApp->m_OIVmsDefaultCfg.Get_VMSDefMsg(EquipmentID, (void *) (&sMsg));

	// Get 1st line
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine1 = sMsg.Left(idx);
	sMsg = sMsg.Right(sMsg.GetLength() - idx - 1);

	// Get 2nd line & 3rd line
	idx = sMsg.Find(',');
	if (idx == -1) idx = sMsg.GetLength();
	sLine2 = sMsg.Left(idx);
	sLine3 = sMsg.Right(sMsg.GetLength() - idx - 1);

	// Get line1 & line1a
	idx = sLine1.Find('/');
	if (idx == -1) idx = sLine1.GetLength();
	sLine1a = sLine1.Right(sLine1.GetLength() - idx - 1);
	sLine1 = sLine1.Left(idx);

	// Get line2 & line2a
	idx = sLine2.Find('/');
	if (idx == -1) idx = sLine2.GetLength();
	sLine2a = sLine2.Right(sLine2.GetLength() - idx - 1);
	sLine2 = sLine2.Left(idx);

	// Get line3 & line3a
	idx = sLine3.Find('/');
	if (idx == -1) idx = sLine3.GetLength();
	sLine3a = sLine3.Right(sLine3.GetLength() - idx - 1);
	sLine3 = sLine3.Left(idx);

	// Display
	m_nBrightness = -1;		//*YL*
	UpdateData(false);		//*YL*

	m_NewLine1.SetWindowText(sLine1); 
	m_NewAltLine1.SetWindowText(sLine1a);
	m_NewLine2.SetWindowText(sLine2);
	m_NewAltLine2.SetWindowText(sLine2a);
	m_NewLine3.SetWindowText(sLine3);
	m_NewAltLine3.SetWindowText(sLine3a);

	stNewStatus.sLine1 = sLine1;
	stNewStatus.sLine2 = sLine2;
	stNewStatus.sLine3 = sLine3;
	stNewStatus.sLine1a = sLine1a;
	stNewStatus.sLine2a = sLine2a;
	stNewStatus.sLine3a = sLine3a;
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CTEDControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue, sMsgOut;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);

	if (stNewStatus.iBrightness >= 0)
		sCommand1.Format("cdl%d", stNewStatus.iBrightness);
	else
		sCommand1 = "";

	if (m_NewLine1.IsWindowVisible() == TRUE) {
		LineMsgOutput(sMsgOut);
		sCommand2 = "cdd" + sMsgOut;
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

void CTEDControlDlg::SendEquipmentControl(CString sEquipID)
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
	CString	sMsgValue;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;
		
	//if ((stNewStatus.iBrightness != stCurStatus.iBrightness) && (stNewStatus.iBrightness != -1))	//*YL*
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
			tReply.sAbbreveName = "TED";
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
	// Sleep to avoid the same Command ID
	Sleep(3); 
	
	stNewStatus.sLine1.TrimRight();
	stNewStatus.sLine1a.TrimRight();
	stNewStatus.sLine2.TrimRight();
	stNewStatus.sLine2a.TrimRight();
	stNewStatus.sLine3.TrimRight();
	stNewStatus.sLine3a.TrimRight();

	stCurStatus.sLine1.TrimRight();
	stCurStatus.sLine1a.TrimRight();
	stCurStatus.sLine2.TrimRight();
	stCurStatus.sLine2a.TrimRight();
	stCurStatus.sLine3.TrimRight();
	stCurStatus.sLine3a.TrimRight();

	//do not check the messages are changed or not	//*YL*
	//if ((stNewStatus.sLine1 == stCurStatus.sLine1) && (stNewStatus.sLine1a == stCurStatus.sLine1a)
	//	&& (stNewStatus.sLine2 == stCurStatus.sLine2) && (stNewStatus.sLine2a == stCurStatus.sLine2a)
	//	&& (stNewStatus.sLine3 == stCurStatus.sLine3) && (stNewStatus.sLine3a == stCurStatus.sLine3a))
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

	//if ((stNewStatus.sLine1 == "") && (stNewStatus.sLine1a =="")&& (stNewStatus.sLine2 =="")
	//		&& (stNewStatus.sLine2a =="")&& (stNewStatus.sLine3 =="")&& (stNewStatus.sLine3a =="")
	//	)
	//{
	//	return;
	//}

	LineMsgOutput(sMsgValue);

	emasRemoteCtrl.CtrlTypeCode	= "cdd";
	emasRemoteCtrl.NewValue		= sMsgValue;
	emasRemoteCtrl.CmdID		= pFrame->CreateTimeStamp();
	emasRemoteCtrl.EquipID		= sEquipID;

	if (nApplyBehavior != 2) {										//*YL*
		tReply.sCommandID	= emasRemoteCtrl.CmdID;
		tReply.sControlType	= emasRemoteCtrl.CtrlTypeCode ;
		tReply.sAbbreveName	= "TED";
		tReply.sEqtID		= sEquipID;								//*YL*
		CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
	}																//*YL*

	pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
	EnableButton(FALSE);											//*YL*
	m_Default.EnableWindow(FALSE);
	m_VmsLib.EnableWindow(FALSE);
}

void CTEDControlDlg::SendMultiEquipmentControl()
{
	CString sMsg;
	log.Message("CTEDControlDlg::SendMultiEquipmentControl() starts", "");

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
	CString	sMsgValue;
	
	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;

	std::vector<TEDMultiDefault>::iterator it;
	for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
	{
		emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
		emasRemoteCtrl.EquipID = it->eqtid;

		if (it->tedvms.iBrightness != -1)	//*YL*
		{
			sMsgValue.Format("%d", stNewStatus.iBrightness);
			emasRemoteCtrl.CtrlTypeCode = "cdl";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
			{
				log.Message("CTEDControlDlg::SendRemoteControl() failed", it->eqtid);
				FailedEqt.push_back(it->eqtid);
			}
			EnableButton(FALSE);
		}

		it->tedvms.sLine1.TrimRight();
		it->tedvms.sLine1a.TrimRight();
		it->tedvms.sLine2.TrimRight();
		it->tedvms.sLine2a.TrimRight();
		it->tedvms.sLine3.TrimRight();
		it->tedvms.sLine3a.TrimRight();

		LineMsgOutput(sMsgValue, it->tedvms);

		emasRemoteCtrl.CtrlTypeCode	= "cdd";
		emasRemoteCtrl.NewValue		= sMsgValue;
		emasRemoteCtrl.CmdID		= pFrame->CreateTimeStamp();

		if(!pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl))
		{
			log.Message("CTEDControlDlg::SendRemoteControl() failed", it->eqtid);
			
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
		log.Message("CTEDControlDlg::SendMultiEquipmentControl()", sMsg);
		AfxMessageBox(sMsg, MB_ICONWARNING|MB_OK);		
	}
}

void CTEDControlDlg::LineMsgOutput(CString &sMsgOut)
{
	CString sPart1, sPart2, sPart3;
	BOOL bSlash1 = false;	//*YL*
	BOOL bSlash2 = false;	//*YL*
	BOOL bSlash3 = false;	//*YL*

	// ----------- Part 1 -------------------------------------------------- //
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

	// ----------- Part 2 -------------------------------------------------- //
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
	//sPart2 = sPart2 + ",";	//*YL*

	// ----------- Part 3 -------------------------------------------------- //
	if ((stNewStatus.sLine3 != "") && (stNewStatus.sLine3a != ""))
	{
		sPart3 = stNewStatus.sLine3 + "/";
		sPart3 = sPart3 + stNewStatus.sLine3a;
		bSlash3 = true;	//*YL*
	}
	if ((stNewStatus.sLine3 != "") && (stNewStatus.sLine3a == ""))
	{
		sPart3 = stNewStatus.sLine3;
	}
	if ((stNewStatus.sLine3 == "") && (stNewStatus.sLine3a != ""))
	{
		//sPart3 = stNewStatus.sLine3a;		//*YL*
		sPart3 = "/" + stNewStatus.sLine3a;	//*YL*
		bSlash3 = true;						//*YL*
	}
	if ((stNewStatus.sLine3 == "") && (stNewStatus.sLine3a == ""))
	{
		sPart3 = "";
	}
	
	// ----------- Format message to send ---------------------------------- //
	//sMsgOut = sPart1 + sPart2 + sPart3;				//*YL*
	if (bSlash1 || bSlash2 || bSlash3) {				//*YL*
		if (bSlash1 == false) sPart1 = sPart1 + "/";	//*YL*
		if (bSlash2 == false) sPart2 = sPart2 + "/";	//*YL*
		if (bSlash3 == false) sPart3 = sPart3 + "/";	//*YL*
	}													//*YL*
	sMsgOut = sPart1 + "," + sPart2 + "," + sPart3;		//*YL*
}

void CTEDControlDlg::LineMsgOutput(CString &sMsgOut, const CGlobeVar::ST_TED &stTed)
{
	CString sPart1, sPart2, sPart3;
	BOOL bSlash1 = false;	//*YL*
	BOOL bSlash2 = false;	//*YL*
	BOOL bSlash3 = false;	//*YL*

	// ----------- Part 1 -------------------------------------------------- //
	if ((stTed.sLine1 != "") && (stTed.sLine1a != ""))
	{
		sPart1 = stTed.sLine1 + "/";
		sPart1 = sPart1 + stTed.sLine1a;
		bSlash1 = true;	//*YL*
	}
	if ((stTed.sLine1 != "") && (stTed.sLine1a == ""))
	{
		sPart1 = stTed.sLine1;
	}
	if ((stTed.sLine1 == "") && (stTed.sLine1a != ""))
	{
		//sPart1 = stNewStatus.sLine1a;		//*YL*
		sPart1 = "/" + stTed.sLine1a;	//*YL*
		bSlash1 = true;						//*YL*
	}
	if ((stTed.sLine1 == "") && (stTed.sLine1a == ""))
	{
		sPart1 = "";
	}
	//sPart1 = sPart1 + ",";	//*YL*

	// ----------- Part 2 -------------------------------------------------- //
	if ((stTed.sLine2 != "") && (stTed.sLine2a != ""))
	{
		sPart2 = stTed.sLine2 + "/";
		sPart2 = sPart2 + stTed.sLine2a;
		bSlash2 = true;	//*YL*
	}
	if ((stTed.sLine2 != "") && (stTed.sLine2a == ""))
	{
		sPart2 = stTed.sLine2;
	}
	if ((stTed.sLine2 == "") && (stTed.sLine2a != ""))
	{
		//sPart2 = stNewStatus.sLine2a;		//*YL*
		sPart2 = "/" + stTed.sLine2a;	//*YL*
		bSlash2 = true;						//*YL*
	}
	if ((stTed.sLine2 == "") && (stTed.sLine2a == ""))
	{
		sPart2 = "";
	}
	//sPart2 = sPart2 + ",";	//*YL*

	// ----------- Part 3 -------------------------------------------------- //
	if ((stTed.sLine3 != "") && (stTed.sLine3a != ""))
	{
		sPart3 = stTed.sLine3 + "/";
		sPart3 = sPart3 + stTed.sLine3a;
		bSlash3 = true;	//*YL*
	}
	if ((stTed.sLine3 != "") && (stTed.sLine3a == ""))
	{
		sPart3 = stTed.sLine3;
	}
	if ((stTed.sLine3 == "") && (stTed.sLine3a != ""))
	{
		//sPart3 = stNewStatus.sLine3a;		//*YL*
		sPart3 = "/" + stTed.sLine3a;	//*YL*
		bSlash3 = true;						//*YL*
	}
	if ((stTed.sLine3 == "") && (stTed.sLine3a == ""))
	{
		sPart3 = "";
	}
	
	// ----------- Format message to send ---------------------------------- //
	//sMsgOut = sPart1 + sPart2 + sPart3;				//*YL*
	if (bSlash1 || bSlash2 || bSlash3) {				//*YL*
		if (bSlash1 == false) sPart1 = sPart1 + "/";	//*YL*
		if (bSlash2 == false) sPart2 = sPart2 + "/";	//*YL*
		if (bSlash3 == false) sPart3 = sPart3 + "/";	//*YL*
	}													//*YL*
	sMsgOut = sPart1 + "," + sPart2 + "," + sPart3;		//*YL*
}

void CTEDControlDlg::DisplayResult(CString sReply)
{


	CString sCode, sCtrlType, sEqtID;
	int idx;
	
	idx		= sReply.Find('|');
	sEqtID	= sReply.Left(idx);
	sReply	= sReply.Mid(idx + 1);

	idx = sReply.Find('|');
	sCtrlType = sReply.Left(idx);
	sCode = sReply.Mid(idx + 1);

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

}

void CTEDControlDlg::DecodeCDDString(CString strEqValue)
{
	CString sTemp = strEqValue;
	int nL1, nL2;
	CString sL1, sL2, sL3;
	CString sNew, sAltNew;
	int nNew;
	nL1 = sTemp.Find(",");
	sL1 = sTemp.Left(nL1);
	
	nNew = sL1.Find("/");
	
	if (nNew >=0){
		sNew = sL1.Left(nNew);
		sAltNew = sL1.Right(sL1.GetLength() - nNew-1);
		
	}
	
	else{
		sNew = sL1;
		sAltNew = _T("");
		
	}
	
	stNewStatus.sLine1 = sNew;
	stNewStatus.sLine1a = sAltNew;
	
	
	sTemp = sTemp.Right(sTemp.GetLength() - nL1-1);
	
	nL2 = sTemp.Find(",");
	sL2 = sTemp.Left(nL2);
	nNew = sL2.Find("/");
	
	if (nNew >=0){
		sNew = sL2.Left(nNew);
		sAltNew = sL2.Right(sL2.GetLength()- nNew-1);
	}
	
	else{
		sNew = sL2;
		sAltNew = _T("");
	}
	
	stNewStatus.sLine2 = sNew;
	stNewStatus.sLine2a = sAltNew;

	
	sL3 = sTemp.Right(sTemp.GetLength() - nL2-1);
	
	
	nNew = sL3.Find("/");
	
	if (nNew >=0){
		sNew = sL3.Left(nNew);
		sAltNew = sL3.Right(sL3.GetLength()- nNew-1);
	}
	
	else{		
		sNew = sL3;
		sAltNew = _T("");				
	}
	
	stNewStatus.sLine3 = sNew;
	stNewStatus.sLine3a = sAltNew;


	m_NewLine1.SetWindowText(stNewStatus.sLine1);
	m_NewAltLine1.SetWindowText(stNewStatus.sLine1a);

	m_NewLine2.SetWindowText(stNewStatus.sLine2);
	m_NewAltLine2.SetWindowText(stNewStatus.sLine2a);

	m_NewLine3.SetWindowText(stNewStatus.sLine3);
	m_NewAltLine3.SetWindowText(stNewStatus.sLine3a);
	
	UpdateData(FALSE);
}

void CTEDControlDlg::DecodeCDLCmd(int iValSelected)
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
	m_NewLine2.ShowWindow(SW_HIDE);
	m_NewLine3.ShowWindow(SW_HIDE);
	m_NewAltLine1.ShowWindow(SW_HIDE);
	m_NewAltLine2.ShowWindow(SW_HIDE);
	m_NewAltLine3.ShowWindow(SW_HIDE);
				
}

bool CTEDControlDlg::IsEqtInMultiDefaultList(CString equipID)
{
	if(m_MultiDefault.size()==0)
		return false;
	else
	{
		std::vector<TEDMultiDefault>::iterator it;
		for(it = m_MultiDefault.begin(); it != m_MultiDefault.end(); ++ it)
		{
			if(equipID == it->eqtid)
				return true;
		}
		
		return false;
	}
}