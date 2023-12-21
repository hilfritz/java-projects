// LUSControlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: LUSControlDlg.cpp
//
// Objective: This class implements the controls of LUS.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "LUSControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLUSControlDlg dialog


CLUSControlDlg::CLUSControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CLUSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CLUSControlDlg)
	m_sOpeState = _T("");
	//}}AFX_DATA_INIT

	//nSelIcon  = 0;	//*YL*
	nSelIcon = -1;		//*YL*
	
	nApplyBehavior = 0;
	bGisEC = false;
	//bTagging = false;
	bPPEdit = false;
	bDisableVMSLibButton = FALSE;
	
	bCurIPStatus = false;
	bReSendCommand = FALSE;
}


void CLUSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CLUSControlDlg)
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_GIS_GRP_SEL, m_GisGroupSel);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, ID_APPLY, m_Apply);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CLUSControlDlg, CDialog)
	//{{AFX_MSG_MAP(CLUSControlDlg)
	ON_BN_CLICKED(IDC_GREEN, OnGreenArrow)
	ON_BN_CLICKED(IDC_RED_CROSS, OnRedCross)
	ON_BN_CLICKED(IDC_AMBER_CROSS, OnAmberCross)
	ON_BN_CLICKED(ID_APPLY, OnApply)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_GIS_GRP_SEL, OnGisGrpSel)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_BLANK, OnBlank)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_LUS_GROUP_SEL, LUSGroupSelection)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLUSControlDlg message handlers
BOOL CLUSControlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	oLusBmIcon[BM_GREEN_DOWN_ARROW].LoadBitmap(IDB_BM_GREEN_DOWN_ARROW);
	oLusBmIcon[BM_RED_CROSS].LoadBitmap(IDB_BM_RED_CROSS);
	oLusBmIcon[BM_AMBER_CROSS].LoadBitmap(IDB_BM_AMBER_CROSS);
	oLusBmIcon[BM_UNDEFINED].LoadBitmap(IDB_BM_UNDEFINED);
	oLusBmIcon[BM_BLANK].LoadBitmap(IDB_BM_BLANK);

	CDialog::OnInitDialog();
	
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
	
		
	     ////////// version 6.37 
		if(	bReSendCommand) {
			EnableButton(TRUE);
			m_Default.EnableWindow(TRUE);
			// Load in Selections
		    SelectRadioBtn();
			SetRadioBtn(TRUE);
        }
		else
		{
			EnableButton(FALSE);
		
		    m_Default.EnableWindow(FALSE);
     		// Load in Selections
		    SelectRadioBtn();
			SetRadioBtn(FALSE);
		}
		///////////////////////
       
		m_ViewGIS.EnableWindow(TRUE);
		


	
		GetDlgItem(IDC_GIS_GRP_SEL)->ShowWindow(SW_HIDE);
	
		UpdateData(FALSE);
	}	
	// ----------- View Activated by PP Configuration (Edit) --------------- //
	if (bPPEdit)
	{
		// Show Current Status, Hide some button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		m_Apply.SetWindowText("Modify");
		m_Cancel.ShowWindow(SW_HIDE);
		m_ViewGIS.EnableWindow(TRUE);
		m_GisGroupSel.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		SelectRadioBtn();
		UpdateData(FALSE);
	}

	//*YL* check authority
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LUS");	//*YL*

	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC == true)
	{
		//*YL*-------------------------------------------------
		//ShowCurrentStatus(GetCurrentStatus());
		//HideNewStatus(FALSE);
		//EnableButton(TRUE);
		//m_GisGroupSel.EnableWindow(FALSE);
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		if (nRes == 2) 		EnableButton(TRUE && bOP);
		else				EnableButton(FALSE);
		m_GisGroupSel.EnableWindow(FALSE);
		//*YL*-------------------------------------------------
	}
	else
	{
		m_GisGroupSel.EnableWindow(TRUE && bOP);	//*YL*
	}
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CLUSControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LUS");	//*YL*

	if (sType.Compare("Shrink")==0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand; // Get Equipment ID
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

		//if (nRes == 2)							//*YL*
		if ((nRes == 2) && (bOP == TRUE))			//*YL*
		{
			EnableButton(TRUE);
	//		m_GisGroupSel.EnableWindow(TRUE);	//*YL*
		}
		else
		{
			EnableButton(FALSE);
	//		m_GisGroupSel.EnableWindow(FALSE);	//*YL*
		}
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
		//m_GisGroupSel.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		return;	
	}
	if ((sType.Compare("EquipMultiSelections")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 2;
		CEquipCtrlSubDlg::cmdReplyList.RemoveAll();
		HideCurrentStatus(TRUE);

		if (bOP == TRUE) {						//*YL*
			EnableButton(TRUE);					//*YL*
//			m_GisGroupSel.EnableWindow(TRUE);	//*YL*
		}										//*YL*
		else {									//*YL*
			EnableButton(FALSE);				//*YL*
//			m_GisGroupSel.EnableWindow(FALSE);	//*YL*
		}										//*YL*
		m_ViewGIS.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);			//*YL*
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
		//m_GisGroupSel.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		return;
	}
	if (sType.Compare("EquipNoSelection") == 0)
	{
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);

		EnableButton(FALSE);
//		m_GisGroupSel.EnableWindow(FALSE);	//*YL*
		m_ViewGIS.EnableWindow(FALSE);
		if (bAddEquipPPlan) {
			GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
			m_GisGroupSel.ShowWindow(SW_SHOW);
		}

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
		GetDlgItem(IDC_GREEN)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_GREEN)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_RED)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_RED_CROSS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_AMBER_CROSS)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_YELLOW)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_GRAY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_BLANK)->ShowWindow(SW_HIDE);

		GetDlgItem(IDC_STATIC_NEW_GRAPHIC_CODE)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_NEW_ICON)->ShowWindow(SW_HIDE);
		
		GetDlgItem(IDC_GIS_GRP_SEL)->ShowWindow(SW_HIDE);
		GetDlgItem(ID_APPLY)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_CANCEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_VIEW_GIS)->ShowWindow(SW_HIDE);
	}

}

// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::ST_LUS CLUSControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

	return stCurStatus;

#if FALSE
	stCurStatus.iGraphicCode=0;
	return stCurStatus;
#endif
}

int CLUSControlDlg::ShowCurrentStatus(CGlobeVar::ST_LUS stTed) 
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
	if (stCurStatus.iGraphicCode >= 0)
	{
		m_CurIcon.SetBitmap(oLusBmIcon[stCurStatus.iGraphicCode].operator HBITMAP());
		m_CurIcon.ShowWindow(SW_SHOW);
	}
	HideCurrentStatus(FALSE);

	int cdd_ack; 
	cdd_ack = stTed.cdd_ack;
	
	if ( cdd_ack >= 0 && cdd_ack <= 99 )
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
	
	return nTemp;
}

void CLUSControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDDRes.SetWindowText("");	//*YL*
	
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
	}
	else {
		iShow = SW_SHOW;
	}
	m_CurIcon.ShowWindow(iShow);
}

void CLUSControlDlg::ClearCurrentStatus()
{
	GetDlgItem(IDC_OPE_STATE)->SetWindowText("");
	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
}

void CLUSControlDlg::HideNewStatus(BOOL bHide) 
{

//	m_cCDDRes.SetWindowText("");	//*YL*
	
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

	m_NewIcon.SetBitmap(oLusBmIcon[BM_UNDEFINED].operator HBITMAP());
	//m_NewIcon.ShowWindow(iShow);	//*YL*
//	OnCancel();						//*YL*
	EnableButton(bEnableButton);
}


// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CLUSControlDlg::OnApply() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	if (pFrame->m_pConnectedSock != NULL)
	{
		pFrame->m_pConnectedSock->SendCancelLusSel();//SendRequestLUSRange();
	}

	m_cCDDRes.SetWindowText("");	//*YL*

	switch (nApplyBehavior)
	{
	case 0:
		SendEquipmentControl(sSelEquipID);	
		//EnableButton(FALSE);		//*YL*
		//HideNewStatus(TRUE);		//*YL*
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
		HideNewStatus(TRUE);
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
	// ----------- Multiple Equipment Control from GIS --------------------- //
	case 4:
		for (i=0; i<pFrame->m_Globe.stGisPpLus.iTotalItems; i++)
		{
			pApp->pITSEquipCtrl->GetEquipStatus(pFrame->m_Globe.stGisPpLus.sLusID[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.stat);
			if (nState != 2)
			{
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status, some are not in operational mode!";
				errorDlg.DoModal();
				return;	
			}
		}
		for (i=0; i<pFrame->m_Globe.stGisPpLus.iTotalItems; i++)
		{
			SendEquipmentControl(pFrame->m_Globe.stGisPpLus.sLusID[i]);
		}
		
		EnableButton(FALSE);
		HideNewStatus(TRUE);
		break;
	// ----------- Add Multiple Equipment Control from GIS to PP ----------- //
	case 5:
		for (i=0; i<pFrame->m_Globe.stGisPpLus.iTotalItems; i++)
		{
			AddToCmdList( pFrame->m_Globe.stGisPpLus.sLusID[i]);
		}
		m_Apply.EnableWindow(FALSE);
		break;
	default: 
		break;
	}
}

void CLUSControlDlg::OnGreenArrow() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_GREEN_DOWN_ARROW].operator HBITMAP());
	nSelIcon = 0;
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

void CLUSControlDlg::OnRedCross() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_RED_CROSS].operator HBITMAP());
	nSelIcon = 1;
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

void CLUSControlDlg::OnAmberCross() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_AMBER_CROSS].operator HBITMAP());
	nSelIcon = 2;
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

//*YL*------------------------------------------------------------
void CLUSControlDlg::OnBlank() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_BLANK].operator HBITMAP());
	nSelIcon = 4;	
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}
//*YL*------------------------------------------------------------


void CLUSControlDlg::OnCancel() 
{
	m_cCDDRes.SetWindowText("");	//*YL*

	//if (pResponseDlg != NULL)							//*YL*
	//	pResponseDlg->DoAction("Close Window", "");		//*YL*
	nSelIcon = -1;										//*YL*

	//HideNewStatus(TRUE);
	m_NewIcon.SetBitmap(oLusBmIcon[BM_UNDEFINED].operator HBITMAP());
	CheckRadioBtn(FALSE);
	
}

void CLUSControlDlg::OnViewGis() 
{
#define	SEL_ALARM_ID	0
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

void CLUSControlDlg::OnGisGrpSel() 
{
	// Disable the EqtType, EqtList control
	CEquipCtrlSubDlg *pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
	CEquipControlAllDlg *pAllDlg = (CEquipControlAllDlg*)(pDlg->GetParent());	

	if (pFrame->m_pConnectedSock != NULL)
	{
		// Unselect All items first, then send to socket.		//*YL*
		pAllDlg->m_EquipList.UnSelectAllItems();				//*YL*
		pAllDlg->m_EquipList.EnableWindow(FALSE);				//*YL*
		pAllDlg->m_SelectTree.EnableWindow(FALSE);				//*YL*
		pAllDlg->m_CloseWindow.EnableWindow(FALSE);				// Leong HC - 15/12

		pFrame->m_pConnectedSock->SendRequestLUSRange();
	}	
}

void CLUSControlDlg::OnDefault() 
{
	OnGreenArrow();

	((CButton*)GetDlgItem(IDC_GREEN))->SetCheck(1);
	((CButton*)GetDlgItem(IDC_RED_CROSS))->SetCheck(0);
	((CButton*)GetDlgItem(IDC_AMBER_CROSS))->SetCheck(0);

//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CLUSControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sMsgValue;	
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);
	
	if (nSelIcon >= 0)
	{
		sCommand1.Format("cdd%d", nSelIcon);
	}
	else
	{
		sCommand1 = "";
	}
	
	sMsgValue = sCommand1 + "|" + "";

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
		if (atoi(GetCurrentStatus().stat) != 2)
		{
			AfxMessageBox("equipment ope status is not operational, cannot add this equipment to current IP or AP!");
			return;
		}
	}


	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
//	cmdList.ope_status = atoi(stCurStatus.stat);
	sSelEquipID = sEquipID;
	cmdList.ope_status = atoi(GetCurrentStatus().stat);
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CLUSControlDlg::SendEquipmentControl(CString sEquipID)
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
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	// Run time test
	if (nSelIcon >= 0)
	{
		emasRemoteCtrl.CtrlTypeCode = "cdd";
		sMsgValue.Format("%d", nSelIcon);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	//*YL*
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "LUS";
			tReply.sEqtID = sEquipID;		//*YL*
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	//*YL*

		((CIWApp*) AfxGetApp())->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);
		EnableButton(FALSE);	//*YL*
	}
	else {																//*YL*
		if (nApplyBehavior != 2) m_cCDDRes.SetWindowText("Not sent");	//*YL*
	}																	//*YL*
}

void CLUSControlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);
	}

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);

}

LRESULT CLUSControlDlg::LUSGroupSelection(WPARAM, LPARAM)
{
	CEquipCtrlSubDlg *pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
	CEquipControlAllDlg *pAllDlg = (CEquipControlAllDlg*)(pDlg->GetParent());	

	pAllDlg->m_EquipList.EnableWindow(TRUE);
	pAllDlg->m_SelectTree.EnableWindow(TRUE);
	pAllDlg->m_SelectTree.SetFocus();
	pAllDlg->m_CloseWindow.EnableWindow(TRUE);				// Leong HC - 15/12

	EnableButton(TRUE);

	if (bAddEquipPPlan == FALSE)	// suppose it is equipment control
		nApplyBehavior = 4;

	if (bAddEquipPPlan == TRUE)		// suppose it is Add equiment control to PP
		nApplyBehavior = 5;

	for (int i=0; i<pFrame->m_Globe.stGisPpLus.iTotalItems; i++)
	{
		for (int j=0; j<pAllDlg->m_EquipList.GetItemCount(); j++)
		{
			if (pAllDlg->m_EquipList.GetItemText(j, 0) == pFrame->m_Globe.stGisPpLus.sLusID[i])
			{
				pAllDlg->m_EquipList.SelectItem(j, FALSE);
				break;
			}
		}
	}

	return 1;
}




void CLUSControlDlg::SetRadioBtn(BOOL bState)
{
		((CButton*)GetDlgItem(IDC_GREEN))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_RED_CROSS))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_AMBER_CROSS))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_BLANK))->EnableWindow(bState);


}

void CLUSControlDlg::CheckRadioBtn(BOOL bState)
{
	((CButton*)GetDlgItem(IDC_GREEN))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_RED_CROSS))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_AMBER_CROSS))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_BLANK))->SetCheck(bState);		//*YL*
}

void CLUSControlDlg::SelectRadioBtn()
{
	CString strEqType, strEqValue;
	int		iValSelected(-1);
	
	strEqType	= sSelEquipCmd.Left(3);
	strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
	iValSelected= atoi(strEqValue);
	if (strEqType.Compare("cdd") == 0)
	{
		switch(atoi(strEqValue)) 
		{
		case 0:
			((CButton*)GetDlgItem(IDC_GREEN))->SetCheck(1);
			OnGreenArrow();
			break;
		case 1:
			((CButton*)GetDlgItem(IDC_RED_CROSS))->SetCheck(1);
			OnRedCross();
			break;
		case 2:
			((CButton*)GetDlgItem(IDC_AMBER_CROSS))->SetCheck(1);
			OnAmberCross();
			break;
		case 4:
			((CButton*)GetDlgItem(IDC_BLANK))->SetCheck(1);
			OnBlank();
			break;
		}
	}

//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(FALSE);
//-------------------------------------------------------

}

void CLUSControlDlg::SetCurIPStatus(bool bStatus)
{
	bCurIPStatus = bStatus;

}

bool CLUSControlDlg::GetCurIPStatus()
{
	return bCurIPStatus;
}
