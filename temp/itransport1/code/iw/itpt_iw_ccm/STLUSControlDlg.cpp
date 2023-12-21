// STLUSControlDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "STLUSControlDlg.h"

#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSTLUSControlDlg dialog


CSTLUSControlDlg::CSTLUSControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CSTLUSControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSTLUSControlDlg)
		m_sOpeState = _T("");
		m_nBrightness = -1;
	//}}AFX_DATA_INIT

	
	nSelIcon = -1;		
	
	nApplyBehavior = 0;
	bGisEC = false;

	bPPEdit = false;
	bDisableVMSLibButton = FALSE;
	
	bCurIPStatus = false;
}


void CSTLUSControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSTLUSControlDlg)
	DDX_Control(pDX, IDC_DEFAULT, m_Default);
	DDX_Control(pDX, IDC_GIS_GRP_SEL, m_GisGroupSel);
	DDX_Control(pDX, IDC_DISP_RES, m_cDispRes);
    DDX_Control(pDX, IDC_DIM_RES, m_cDimRes);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_NEW_ICON, m_NewIcon);
	DDX_Control(pDX, IDC_CUR_ICON, m_CurIcon);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_CANCEL, m_Cancel);
	DDX_Control(pDX, ID_APPLY, m_Apply);
	DDX_Radio(pDX, IDC_RADIO1, m_nBrightness);
	DDX_Control(pDX, IDC_CUR_BRIGHT, m_CurBright);
		// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CSTLUSControlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CSTLUSControlDlg)
	ON_BN_CLICKED(IDC_GREEN, OnGreenArrow)
	ON_BN_CLICKED(IDC_RED_CROSS, OnRedCross)
	ON_BN_CLICKED(IDC_AMBER_CROSS, OnAmberCross)
	ON_BN_CLICKED(ID_APPLY, OnApply)
	ON_BN_CLICKED(IDC_DEFAULT, OnDefault)
	ON_BN_CLICKED(IDC_GIS_GRP_SEL, OnGisGrpSel)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_CANCEL, OnCancel)
	ON_BN_CLICKED(IDC_BLANK, OnBlank)
		// NOTE: the ClassWizard will add message map macros here
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_LUS_GROUP_SEL, LUSGroupSelection)

END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSTLUSControlDlg message handlers


/////////////////////////////////////////////////////////////////////////////
// CSTLUSControlDlg message handlers
BOOL CSTLUSControlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
		int		iValSelected;
	CString	strEqType, strEqValue;

	oLusBmIcon[BM_ST_GREEN_DOWN_ARROW].LoadBitmap(IDB_BM_GREEN_DOWN_ARROW);
	oLusBmIcon[BM_ST_RED_CROSS].LoadBitmap(IDB_BM_RED_CROSS);
    oLusBmIcon[BM_ST_UNDEFINED1].LoadBitmap(IDB_BM_UNDEFINED);
	oLusBmIcon[BM_ST_UNDEFINED2].LoadBitmap(IDB_BM_UNDEFINED);
	oLusBmIcon[BM_ST_UNDEFINED3].LoadBitmap(IDB_BM_UNDEFINED);
	oLusBmIcon[BM_ST_AMBER_CROSS].LoadBitmap(IDB_BM_AMBER_CROSS);
	oLusBmIcon[BM_ST_BLANK].LoadBitmap(IDB_BM_BLANK);

	//CDialog::OnInitDialog();
	
	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		HideCurrentStatus(TRUE);
		HideNewStatus(TRUE);
	}
	// ----------- View Activated by PP Implementation --------------------- //
	else
	{
		// Show Current Status, Disable all button controls
		ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_ViewGIS.EnableWindow(TRUE);
		// Load in Selections
		
		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-nPos-1);
		iValSelected= atoi(strEqValue);
		
		if (strEqType.Compare("SET_DIM_LVL") == 0)
		{	
		//	DecodeDimCmd(iValSelected);
				    m_nBrightness = iValSelected;
		}
		
		if (strEqType.Compare("DISP_ASP") == 0) 
		{
			 SelectRadioBtn();
		 
		}
        SetRadioBtn(FALSE);
		DisableRadioBtn();

		GetDlgItem(IDC_GIS_GRP_SEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->EnableWindow(FALSE);     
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

		int nPos = sSelEquipCmd.Find("~");
		strEqType	= sSelEquipCmd.Left(nPos);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-nPos-1);
		iValSelected= atoi(strEqValue);

        if (strEqType.Compare("SET_DIM_LVL") == 0)
		{
			//DecodeDimCmd(iValSelected);
		    m_nBrightness = iValSelected;
			SetRadioBtn(FALSE);

		}
		
		if (strEqType.Compare("DISP_ASP") == 0) {
             SelectRadioBtn();
		     DisableRadioBtn();
	
		}

       m_Apply.EnableWindow(true); 

	//	m_GisGroupSel.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
	
		UpdateData(FALSE);

	}

	//*YL* check authority
	BOOL bOP = m_FunctionControl.IsZoneMatched(FCT_ZONE);  

	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC == true)
	{
		//*YL*-------------------------------------------------
		//ShowCurrentStatus(GetCurrentStatus());
		//HideNewStatus(FALSE);
		//EnableButton_ST(TRUE);
		//m_GisGroupSel.EnableWindow(FALSE);
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		if (nRes == 0) 		{
			m_Apply.EnableWindow(TRUE && bOP);
			m_Cancel.EnableWindow(TRUE && bOP);
		}
		else{
			m_Apply.EnableWindow(FALSE);
			m_Cancel.EnableWindow(FALSE);
		}//EnableButton_ST(FALSE);
	//	m_GisGroupSel.EnableWindow(FALSE);
		//*YL*-------------------------------------------------
	}
	else
	{
	//	m_GisGroupSel.EnableWindow(TRUE && bOP);	//*YL*
	}
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CSTLUSControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP = m_FunctionControl.IsZoneMatched(FCT_ZONE);  
	if (sType.Compare("Shrink")==0)
	{
		ShrinkDialog(&m_Mark);
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand; // Get Equipment ID
	//	CEquipCtrlSubDlg::cmdReplyList.RemoveAll();

		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);

								
		if ((nRes == 0) && (bOP == TRUE))		
		{
			//EnableButton_ST(TRUE);
			m_Apply.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);
	//		m_GisGroupSel.EnableWindow(TRUE);	//*YL*
		}
		else
		{
			//EnableButton_ST(FALSE);
			m_Apply.EnableWindow(FALSE);
			m_Cancel.EnableWindow(FALSE);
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
			//EnableButton_ST(TRUE);
			m_Apply.EnableWindow(TRUE);
			m_Cancel.EnableWindow(TRUE);	//*YL*
//			m_GisGroupSel.EnableWindow(TRUE);	//*YL*
		}										//*YL*
		else {									//*YL*
			//EnableButton_ST(FALSE);	
			m_Apply.EnableWindow(FALSE);
			m_Cancel.EnableWindow(FALSE);//*YL*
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

		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
//		m_GisGroupSel.EnableWindow(FALSE);	//*YL*
		m_ViewGIS.EnableWindow(FALSE);
		if (bAddEquipPPlan) {
			GetDlgItem(IDC_DEFAULT)->ShowWindow(SW_HIDE);
		//	m_GisGroupSel.ShowWindow(SW_SHOW);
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
		GetDlgItem(IDC_DISP_RES)->ShowWindow(SW_HIDE);
		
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
CGlobeVar::LUS_ST CSTLUSControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	CIWErrorLog log;
	log.InsertLog("LUS Control","GetEquipStatus_ST","Success");
	return stCurStatus;

#if FALSE
	stCurStatus.iGraphicCode=0;
	return stCurStatus;
#endif
}

int CSTLUSControlDlg::ShowCurrentStatus(CGlobeVar::LUS_ST stTed) 
{
	int		iShow = SW_SHOW;
	int		nTemp;
	CString str;

	str = stTed.alarm;
	nTemp = atoi(str);
	

    if (nTemp == 0 ) 
		m_sOpeState = "Alarm off";
	else 
		m_sOpeState = "Alarm on" ;


	int iCode= atoi(stCurStatus.disp_status);
	m_cOpeState.SetWindowText(m_sOpeState);
	if ( iCode >= 0)
	{
		m_CurIcon.SetBitmap(oLusBmIcon[iCode].operator HBITMAP());
		m_CurIcon.ShowWindow(SW_SHOW);
	}
	HideCurrentStatus(FALSE);

   	int iBrightness;
    if (stTed.dim_mode == "A")
		iBrightness = 0;
	else {
       iBrightness = atol(stTed.dim_level);
	}
	
	if ((iBrightness >= 0) && (iBrightness <= 2))	
		m_CurBright.SetWindowText(pFrame->m_Globe.VMS_Brightness[iBrightness]);
	


/*	int cdd_ack; 
	cdd_ack = stTed.cdd_ack;
	
	if ( cdd_ack >= 0 && cdd_ack <= 99 )
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);
*/	
	return nTemp;
}

void CSTLUSControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cDispRes.SetWindowText("");	
	
	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		m_cOpeState.SetWindowText(_T(""));
		m_CurBright.SetWindowText(_T(""));
	}
	else {
		iShow = SW_SHOW;
	}
	m_CurIcon.ShowWindow(iShow);
	m_CurBright.ShowWindow(iShow);
}

void CSTLUSControlDlg::ClearCurrentStatus()
{
	
	m_sOpeState ="";
	m_CurBright.SetWindowText("");

	m_cDispRes.SetWindowText("");
	m_cDimRes.SetWindowText("");
}

void CSTLUSControlDlg::HideNewStatus(BOOL bHide) 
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

	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_UNDEFINED1].operator HBITMAP());
	m_Apply.EnableWindow(bEnableButton_ST);
	m_Cancel.EnableWindow(bEnableButton_ST);
	//EnableButton_ST(bEnableButton_ST);
}


// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
void CSTLUSControlDlg::OnApply() 
{
	UpdateData(TRUE);

	int nSel(-1),nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	if (pFrame->m_pConnectedSock != NULL)
	{
		pFrame->m_pConnectedSock->SendCancelLusSel();//SendRequestLUSRange();
	}

	m_cDispRes.SetWindowText("");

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
		
		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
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
			pApp->pITSEquipCtrl->GetEquipStatus_ST(pFrame->m_Globe.stGisPpLus.sLusID[i], (void *)(&stCurStatus));
			nState = atoi(stCurStatus.alarm);
			if (nState != 0)
			{
				errorDlg.nType = 1;
				errorDlg.m_sMsg = "Please check equipment operational status/alarm, some are not in operational mode!";
				errorDlg.DoModal();
				return;	
			}
		}
		for (i=0; i<pFrame->m_Globe.stGisPpLus.iTotalItems; i++)
		{
			SendEquipmentControl(pFrame->m_Globe.stGisPpLus.sLusID[i]);
		}
		
		//EnableButton_ST(FALSE);
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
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

void CSTLUSControlDlg::OnGreenArrow() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_GREEN_DOWN_ARROW].operator HBITMAP());
	nSelIcon = 6;
//-------------------------------------------------------

	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

void CSTLUSControlDlg::OnRedCross() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_RED_CROSS].operator HBITMAP());
	nSelIcon = 1;
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

void CSTLUSControlDlg::OnAmberCross() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_AMBER_CROSS].operator HBITMAP());
	nSelIcon = 5;
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}

//*YL*------------------------------------------------------------
void CSTLUSControlDlg::OnBlank() 
{
	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_BLANK].operator HBITMAP());
	nSelIcon = 0;	
//-------------------------------------------------------
//		by yinghe 2004-09-17 14:30 , IFM SAT ----
//	if (atoi(stCurStatus.stat) == 2)
	if (bPPEdit)
		m_Apply.EnableWindow(TRUE);
//-------------------------------------------------------

}
//*YL*------------------------------------------------------------


void CSTLUSControlDlg::OnCancel() 
{
	m_cDispRes.SetWindowText("");	
	m_cDimRes.SetWindowText("");


	nSelIcon = -1;									

	//HideNewStatus(TRUE);
	m_NewIcon.SetBitmap(oLusBmIcon[BM_ST_UNDEFINED1].operator HBITMAP());
	CheckRadioBtn(FALSE);
	
}

void CSTLUSControlDlg::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("FCT",stSendGisTAPos);
	}
	else
		AfxMessageBox("GIS is not ready!");		
}

void CSTLUSControlDlg::OnGisGrpSel() 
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

void CSTLUSControlDlg::OnDefault() 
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
void CSTLUSControlDlg::AddToCmdList(CString sEquipID)
{
	CString sCommand1, sCommand2, sMsgValue;	
	CEquipCtrlSubDlg::PPCmdList cmdList;
	int nLen(-1);
	
	if (nSelIcon >= 0)
	{
		sCommand1.Format("DISP_ASP~%d", nSelIcon);
	}
	else
	{
		sCommand1 = "";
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
		if (atoi(GetCurrentStatus().alarm) != 0)
		{
			AfxMessageBox("equipment ope status is not operational/alarm on, cannot add this equipment to current IP or AP!");
			return;
		}
	}


	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
//	cmdList.ope_status = atoi(stCurStatus.stat);
	sSelEquipID = sEquipID;
	cmdList.ope_status = atoi(GetCurrentStatus().alarm);
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CSTLUSControlDlg::SendEquipmentControl(CString sEquipID)
{
	//EnableButton_ST(TRUE);	
	m_Apply.EnableWindow(TRUE);
	m_Cancel.EnableWindow(TRUE);

	if (pFrame->bCurrentST_Status == false)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Short Tunnel system link error, cannot send the remote control command!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	CString sMsgValue;

	CITSEquipCtrl::ST_EMAS_REMOTE_CTRL emasRemoteCtrl;
	emasRemoteCtrl.UserID = pFrame->m_Globe.sCurrentUserID;
	emasRemoteCtrl.EquipID = sEquipID;

	CEquipCtrlSubDlg::CmdReplyList tReply;
	
	if (nSelIcon >= 0)
	{
		emasRemoteCtrl.CtrlTypeCode = "DISP_ASP";
		sMsgValue.Format("%d", nSelIcon);
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {	
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "FCTLUS";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	

		int ret = ((CIWApp*) AfxGetApp())->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl);
	   
		if (ret == TRUE) 
           m_cDispRes.SetWindowText("OK");
		else
           m_cDispRes.SetWindowText("");

		
		//EnableButton_ST(FALSE);	
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
	}
	else {																
		if (nApplyBehavior != 2) m_cDispRes.SetWindowText("Not sent");	
	}			
	
	Sleep(3);

	if ( m_nBrightness != -1)	
	{
		//  control, adjust the brightness 
		sMsgValue.Format("%d", 	m_nBrightness);
		emasRemoteCtrl.CtrlTypeCode = "SET_DIM_LVL";
		emasRemoteCtrl.NewValue = sMsgValue;
		emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
	

		if (nApplyBehavior != 2) {
			tReply.sCommandID = emasRemoteCtrl.CmdID;
			tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "FCTLUS";
			tReply.sEqtID = sEquipID;		
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}	

	
		
		BOOL ret = pApp->pITSEquipCtrl->SendRemoteControl_ST(emasRemoteCtrl);



		//EnableButton_ST(FALSE);	
		m_Apply.EnableWindow(FALSE);
		m_Cancel.EnableWindow(FALSE);
		m_Default.EnableWindow(FALSE);

	}
	else {															
		if (nApplyBehavior != 2)
			m_cDimRes.SetWindowText("Not sent");	
	}

}

void CSTLUSControlDlg::DisplayResult(CString sReply)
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

	DelayAwhile();  // version 6.40
//	EnableButton_ST(TRUE);
	m_Apply.EnableWindow(TRUE);
	m_Cancel.EnableWindow(TRUE);
	
	
}

LRESULT CSTLUSControlDlg::LUSGroupSelection(WPARAM, LPARAM)
{
	CEquipCtrlSubDlg *pDlg = (CEquipCtrlSubDlg*)(this->GetParent());
	CEquipControlAllDlg *pAllDlg = (CEquipControlAllDlg*)(pDlg->GetParent());	

	pAllDlg->m_EquipList.EnableWindow(TRUE);
	pAllDlg->m_SelectTree.EnableWindow(TRUE);
	pAllDlg->m_SelectTree.SetFocus();
	pAllDlg->m_CloseWindow.EnableWindow(TRUE);				// Leong HC - 15/12

	//EnableButton_ST(TRUE);
	m_Apply.EnableWindow(TRUE);
	m_Cancel.EnableWindow(TRUE);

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




void CSTLUSControlDlg::SetRadioBtn(BOOL bState)
{
		((CButton*)GetDlgItem(IDC_GREEN))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_RED_CROSS))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_AMBER_CROSS))->EnableWindow(bState);
		((CButton*)GetDlgItem(IDC_BLANK))->EnableWindow(bState);


}

void CSTLUSControlDlg::CheckRadioBtn(BOOL bState)
{
	((CButton*)GetDlgItem(IDC_GREEN))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_RED_CROSS))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_AMBER_CROSS))->SetCheck(bState);
	((CButton*)GetDlgItem(IDC_BLANK))->SetCheck(bState);		//*YL*
}

void CSTLUSControlDlg::SelectRadioBtn()
{
	CString strEqType, strEqValue;
	int		iValSelected(-1);
	int iPos = sSelEquipCmd.Find("~"); 
	strEqType	= sSelEquipCmd.Left(iPos);
	strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-iPos-1);
	iValSelected= atoi(strEqValue);
	if (strEqType.Compare("DISP_ASP") == 0)
	{
		switch(atoi(strEqValue)) 
		{
		case 6:
			((CButton*)GetDlgItem(IDC_GREEN))->SetCheck(1);
			OnGreenArrow();
			break;
		case 1:
			((CButton*)GetDlgItem(IDC_RED_CROSS))->SetCheck(1);
			OnRedCross();
			break;
		case 5:
			((CButton*)GetDlgItem(IDC_AMBER_CROSS))->SetCheck(1);
			OnAmberCross();
			break;
		case 0:
			((CButton*)GetDlgItem(IDC_BLANK))->SetCheck(1);
			OnBlank();
			break;
		}
	}


	if (bPPEdit)
		m_Apply.EnableWindow(FALSE);
//-------------------------------------------------------

}

void CSTLUSControlDlg::SetCurIPStatus(bool bStatus)
{
	bCurIPStatus = bStatus;

}

bool CSTLUSControlDlg::GetCurIPStatus()
{
	return bCurIPStatus;
}


void CSTLUSControlDlg::DecodeDimCmd(int iValSelected)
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
	
				
}


void CSTLUSControlDlg::DisableRadioBtn()
{

	GetDlgItem(IDC_RADIO1)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO2)->EnableWindow(FALSE);
	GetDlgItem(IDC_RADIO3)->EnableWindow(FALSE);
}
