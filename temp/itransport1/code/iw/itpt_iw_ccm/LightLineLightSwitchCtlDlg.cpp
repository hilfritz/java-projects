// LightLineLightSwitchCtlDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: LightLineLightSwitchCtlDlg.cpp
//
// Objective: This class implements the controls of tunnel light switch.
//
// Author	: Chen Yinghe
// Created	: June 2003
// Modified : Ye Lei    - implement EMAS response message & user profile
//			  Leong HC  - implement PP & Button controls
//
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "IW.h"
#include "LightLineLightSwitchCtlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CLightLineLightSwitchCtlDlg dialog

CLightLineLightSwitchCtlDlg::CLightLineLightSwitchCtlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CLightLineLightSwitchCtlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CLightLineLightSwitchCtlDlg)
	m_strCurLevel = _T("");
	m_strNewLevel = _T("");
	m_strCurLLD = _T("");
	m_nPercent = 0;
	m_sOpeState = _T("");
	m_nStop = -1;
	m_sLLSNName = _T("");
	m_sLLSNMode = _T("");
	//}}AFX_DATA_INIT

	nApplyBehavior = 0;
	bGisEC	= false;
	bTagging= false;
	bPPEdit	= false;
	bDisableVMSLibButton = FALSE;
}


void CLightLineLightSwitchCtlDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CLightLineLightSwitchCtlDlg)
	DDX_Control(pDX, IDC_CBO_CTRL_MODE, m_CboCtrlMode);
	DDX_Control(pDX, IDC_LINE_LIGHTING_DIMMING_STOP, m_cStop);
	DDX_Control(pDX, IDC_LSWITCH_DIM_CTRL, m_StaticDimCtrlFrm);
	DDX_Control(pDX, IDC_TAG_MODE, m_TagMode);
	DDX_Control(pDX, IDC_STATIC_SLIDER_FRM, m_StaticSliderFrm);
	DDX_Control(pDX, IDC_LIGHTING_PERCENT, m_LightingPercent);
	DDX_Control(pDX, IDC_STATIC_PER, m_StaticPer);
	DDX_Control(pDX, IDC_CDL_RES, m_cCDLRes);
	DDX_Control(pDX, IDC_CDD_RES, m_cCDDRes);
	DDX_Control(pDX, IDC_LINE_LIGHTING_DIMMING_LEVEL, m_ctlSlider);
	DDX_Control(pDX, IDC_OPE_STATE, m_cOpeState);
	DDX_Control(pDX, IDC_MARK, m_Mark);
	DDX_Text(pDX, IDC_CUR_LEVEL, m_strCurLevel);
	DDX_Text(pDX, IDC_CUR_LLD, m_strCurLLD);
	DDX_Text(pDX, IDC_LIGHTING_PERCENT, m_nPercent);
	DDV_MinMaxInt(pDX, m_nPercent, 0, 100);
	DDX_Text(pDX, IDC_OPE_STATE, m_sOpeState);
	DDX_Radio(pDX, IDC_LINE_LIGHTING_DIMMING_STOP, m_nStop);
	DDX_Text(pDX, IDC_LLSN_NAME, m_sLLSNName);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Text(pDX, IDC_LLSN_MODE, m_sLLSNMode);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CLightLineLightSwitchCtlDlg, CDialog)
	//{{AFX_MSG_MAP(CLightLineLightSwitchCtlDlg)
	ON_NOTIFY(NM_RELEASEDCAPTURE, IDC_LINE_LIGHTING_DIMMING_LEVEL, OnReleasedcaptureSlider1)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_LINE_LIGHTING_DIMMING_START, OnLineLightingDimmingStart)
	ON_BN_CLICKED(IDC_LINE_LIGHTING_DIMMING_STOP, OnLineLightingDimmingStop)
	ON_CBN_SELCHANGE(IDC_CBO_CTRL_MODE, OnSelchangeCboCtrlMode)
	ON_NOTIFY(NM_CUSTOMDRAW, IDC_LINE_LIGHTING_DIMMING_LEVEL, OnCustomdrawLineLightingDimmingLevel)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CLightLineLightSwitchCtlDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions
//    
//     Modified version 6.14
// ------------------------------------------------------------------------- //
BOOL CLightLineLightSwitchCtlDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

    m_ctlSlider.SetRange(30,100, FALSE);
	m_ctlSlider.SetTicFreq(10);			
	m_ctlSlider.SetPos(30);				
	m_nPercent = m_ctlSlider.GetPos();



	m_strNewLevel = "Level 1";
	
	int		iValSelected;
	CString	strEqType, strEqValue;

	m_iPPControl = 0;
	// ----------- Normal Operations Control ------------------------------- //
	if (bDisableVMSLibButton == FALSE)
	{
		EnableButton(FALSE);
		HideCurrentStatus(TRUE);
		//HideNewStatus(TRUE);		//*YL*
		HideNewStatus(FALSE);		//*YL*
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
		if (strEqType.Compare("cdd") == 0) {
			m_nStop = iValSelected;
			m_nPercent = 0;
		}
		else if (strEqType.Compare("cdl") == 0) {
			m_nStop = -1;
			m_nPercent = iValSelected;
			m_ctlSlider.SetPos(m_nPercent);
			GetDlgItem(IDC_LSWITCH_DIM_CTRL)->EnableWindow(FALSE);
			GetDlgItem(IDC_STATIC_SLIDER_FRM)->EnableWindow(TRUE);
			GetDlgItem(IDC_STATIC_PER)->EnableWindow(TRUE);
		}
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_STOP)->EnableWindow(FALSE);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_START)->EnableWindow(FALSE);
		GetDlgItem(IDC_LIGHTING_PERCENT)->EnableWindow(FALSE);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_LEVEL)->EnableWindow(FALSE);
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
		
		// Enable all controls
		//OnLineLightingDimmingStart();		//*YL*

		// Load in Selections
		strEqType	= sSelEquipCmd.Left(3);
		strEqValue	= sSelEquipCmd.Right(sSelEquipCmd.GetLength()-3);
		iValSelected= atoi(strEqValue);
		if (strEqType.Compare("cdd") == 0) {
			m_nStop = iValSelected;
			GetDlgItem(IDC_LIGHTING_PERCENT)->EnableWindow(FALSE);
			GetDlgItem(IDC_LINE_LIGHTING_DIMMING_LEVEL)->EnableWindow(FALSE);
			m_iPPControl = 1;
		}
		else if (strEqType.Compare("cdl") == 0) {
			m_nStop = -1;
			GetDlgItem(IDC_LINE_LIGHTING_DIMMING_STOP)->EnableWindow(FALSE);
			GetDlgItem(IDC_LINE_LIGHTING_DIMMING_START)->EnableWindow(FALSE);
			m_nPercent = iValSelected;
			m_ctlSlider.SetPos(m_nPercent);
			m_iPPControl = 2;
		}
		UpdateData(FALSE);
	}		
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP = m_FunctionControl.IsZoneMatched(TUNNEL_ZONE) && m_FunctionControl.IsFunctionValid("CTRL_EMAS_LIGHTING");	//*YL*
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		HideNewStatus(FALSE);
		//EnableButton(TRUE);		//*YL*
		
		if ( (nRes == 2) && (bTagging == false) && bOP) 
			if (m_sLLSNMode != "Auto Mode") EnableButton(TRUE);
		else
			EnableButton(FALSE);

		m_ViewGIS.EnableWindow(TRUE);
	}



	UpdateData(FALSE);
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CLightLineLightSwitchCtlDlg::DoAction(CString sType, CString sCommand)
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
		{ 
			
    
         if (m_sLLSNMode != "Auto Mode") EnableButton(TRUE);
   

		} 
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
		HideNewStatus(TRUE);		//*YL*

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
CGlobeVar::ST_LSW CLightLineLightSwitchCtlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus(sSelEquipID, (void *)(&stCurStatus));

#if FALSE	
	stCurStatus.Dim_Enable = 0;
	stCurStatus.Dim_Level = 1;
#endif 

	switch (stCurStatus.Dim_Enable)
	{
	
    case 0:
		m_strCurLLD = "Not dimmed"; //0 - Not dimmed, 1 - Dimmed (line lighting dimmed for 50%)
		break;
	case 1:
		m_strCurLLD = "Dimmed";		//0 - Not dimmed, 1 - Dimmed (line lighting dimmed for 50%)
		break;

	
	default:
		break;
	}

	/* Modified to cater for the display, 
	   previous returned value is the percentage value. 
	   do conversion here. Yinghe 13/01/2004
	*/
	switch ((int)floor(stCurStatus.Dim_Level/20.0))
	{
	case 1:
		m_strCurLevel = "Range [0..20]";
		break;
	case 2:
		m_strCurLevel = "Range [21..40]";
		break;
	case 3:
		m_strCurLevel = "Range [41..60]";
		break;
	case 4:
		m_strCurLevel = "Range [61..80]";
		break;
	case 5:
		m_strCurLevel = "Range [81..100]";
		break;
	default:
		break;
	}

	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}





   	
	CGlobeVar::ST_LLN stLLNStatus;
    CGlobeVar::ST_LLS stLLSStatus;
    CString sLLSEquip , sLLNEquip;
	CString sLLSNID;
	long iMode(-1);
    CString  sStat;
	sStat =_T("");

	 sLLNEquip = sSelEquipID ;
	 sLLNEquip.Replace("lsw","lln"); 	
	 pApp->pITSEquipCtrl->GetEquipStatus(sLLNEquip, (void *)(&stLLNStatus));
     sLLSNID = sLLNEquip ;
	 iMode = stLLNStatus.Dim_Enable;
     sStat = stLLNStatus.stat; 
	/// if can not get iMode, it shall be a  
    if ( sStat.IsEmpty() )
	{
		sLLSEquip = sSelEquipID ;
	    sLLSEquip.Replace("lsw","lls"); 	
	    pApp->pITSEquipCtrl->GetEquipStatus(sLLSEquip, (void *)(&stLLSStatus));
		 iMode = stLLSStatus.Dim_Enable;	
        sLLSNID = sLLSEquip ;
    }


       switch (iMode)
			{
		     /////////// Auto mode
	         case 0:
              m_sLLSNName = sLLSNID + " Working Mode:";
           	  m_sLLSNMode = "Auto Mode";	
	          m_ctlSlider.EnableWindow(FALSE);
	          m_Apply.EnableWindow(FALSE);
		      break;
             /////////// Manual mode
	         case 1:
              m_sLLSNName = sLLSNID + " Working Mode:";
           	  m_sLLSNMode = "Manual Mode";
		      m_ctlSlider.EnableWindow(TRUE);
	          m_Apply.EnableWindow(TRUE);
		      break;
	         default:
		     break;
			}






	return stCurStatus;
}

int CLightLineLightSwitchCtlDlg::ShowCurrentStatus(CGlobeVar::ST_LSW stTed) 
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

	int cdl_ack, cdd_ack; 
	cdl_ack = stTed.cdl_ack;
	cdd_ack = stTed.cdd_ack;
	
	if ( cdl_ack >= 0 && cdl_ack <= 99)
		m_cCDLRes.SetWindowText(REPLY_STATE[cdl_ack]);
	if ( cdd_ack >= 0 && cdd_ack <= 99)	
		m_cCDDRes.SetWindowText(REPLY_STATE[cdd_ack]);


	return nTemp;
}

void CLightLineLightSwitchCtlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cCDLRes.SetWindowText("");	//*YL*
	m_cCDDRes.SetWindowText("");	//*YL*

	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		
		m_strCurLLD = _T("");
        m_strCurLevel = _T("");
		m_sOpeState = _T("");

		m_cOpeState.SetWindowText(_T(""));
		m_TagMode.SetWindowText(_T(""));	
		m_sLLSNName = _T("");
		m_sLLSNMode = _T("");
        
	}
	else {
		iShow = SW_SHOW;
	}

	//m_CurIcon.ShowWindow(iShow);

}

void CLightLineLightSwitchCtlDlg::ClearCurrentStatus()
{
	m_strCurLLD = _T("");
    m_strCurLevel = _T("");
	
    m_sOpeState = _T("");

	
	GetDlgItem(IDC_CDD_RES)->SetWindowText("");
	GetDlgItem(IDC_CDL_RES)->SetWindowText("");

	m_sLLSNName = _T("");
	m_sLLSNMode = _T("");
}

void CLightLineLightSwitchCtlDlg::HideNewStatus(BOOL bHide) 
{
//	m_cCDLRes.SetWindowText("");	//*YL*
//	m_cCDDRes.SetWindowText("");	//*YL*

	int		iShow = SW_HIDE;
	//bool	bEnableButton;
	
	if (bHide)
	{
		iShow = SW_HIDE;
	//	bEnableButton = FALSE;
	}
	else
	{
		iShow = SW_SHOW;
		//bEnableButton = TRUE;
	}

	//EnableButton(bHide);

	//*YL*-------------------------------------------------------
	if (m_CboCtrlMode.GetCurSel() == 0) {
		m_StaticDimCtrlFrm.ShowWindow(SW_SHOW);
		m_cCDDRes.ShowWindow(SW_SHOW);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_START)->ShowWindow(iShow);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_STOP)->ShowWindow(iShow);
		m_StaticSliderFrm.ShowWindow(SW_HIDE);
		m_cCDLRes.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_LEVEL)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_LIGHTING_PERCENT)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_PER)->ShowWindow(SW_HIDE);
	}
	else {
		m_StaticDimCtrlFrm.ShowWindow(SW_HIDE);
		m_cCDDRes.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_START)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_STOP)->ShowWindow(SW_HIDE);
		m_StaticSliderFrm.ShowWindow(SW_SHOW);
		m_cCDLRes.ShowWindow(SW_SHOW);
		GetDlgItem(IDC_LINE_LIGHTING_DIMMING_LEVEL)->ShowWindow(iShow);
		GetDlgItem(IDC_LIGHTING_PERCENT)->ShowWindow(iShow);
		GetDlgItem(IDC_STATIC_PER)->ShowWindow(iShow);


	}

	m_nStop = 0;
	UpdateData(FALSE);
	//OnLineLightingDimmingStop();
	//*YL*-------------------------------------------------------
}

void CLightLineLightSwitchCtlDlg::EnableButton(BOOL bEnable) 
{
	m_Cancel.EnableWindow(bEnable);
	m_Apply.EnableWindow(bEnable);
}


void CLightLineLightSwitchCtlDlg::OnReleasedcaptureSlider1(NMHDR* pNMHDR, LRESULT* pResult) 
{
	/*
	int tmpVal(-1);

	tmpVal = m_ctlSlider.GetPos();
	m_nPercent = tmpVal;

	UpdateData(FALSE);
	*pResult = 0;

	if (!bPPEdit)		// Leong HC - 06/12
		m_nStop = 1;	//*YL*
	*/

	*pResult = 0;
}


// ------------------------------------------------------------------------- //
//       Functions for Operator Control Selection
// ------------------------------------------------------------------------- //
// same as OnApply in other functions.
void CLightLineLightSwitchCtlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSize(-1), i(-1), nState(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;
	
	m_cCDLRes.SetWindowText("");	//*YL*
	m_cCDDRes.SetWindowText("");	//*YL*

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

void CLightLineLightSwitchCtlDlg::OnCancel() 
{
	m_cCDLRes.SetWindowText("");	//*YL*
	m_cCDDRes.SetWindowText("");	//*YL*

	//m_nStop = -1;					//*YL*
	m_nStop = 0;					//*YL*
	//OnLineLightingDimmingStop();	//*YL*

	m_nPercent = 0;
	m_ctlSlider.SetPos(m_nPercent);
	UpdateData(FALSE);

	//if (pResponseDlg != NULL)
	//	pResponseDlg->DoAction("Close Window", "");
}

void CLightLineLightSwitchCtlDlg::OnViewGis() 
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
void CLightLineLightSwitchCtlDlg::AddToCmdList(CString sEquipID)
{
	//*YL*------------------------------------------------------------
	/*
	CString sCommand1, sCommand2,sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	if (m_nStop >= 0)
	{
		sCommand1.Format("cdd%d", m_nStop);
	}
	else
	{
		sCommand1 = "";
	}
	
	if (m_nPercent >= 0 && m_nPercent <= 100)
	{
		if (m_iPPControl == 1)
			sCommand2.Format("");
		else
			sCommand2.Format("cdl%d", m_nPercent);
	}
	else
	{
		sCommand2 = "";
	}
	
	sMsgValue = sCommand1 + "|" + sCommand2;
	
	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
	*/
	
	CString sCommand1, sCommand2,sMsgValue;
	CEquipCtrlSubDlg::PPCmdList cmdList;
	
	if (m_CboCtrlMode.GetCurSel() == 0) {
		if (m_nStop >= 0) {
			sCommand1.Format("cdd%d", m_nStop);
		}
		else {
			sCommand1 = "";
		}
		sMsgValue = sCommand1;
	}
	else {
		if (m_nPercent >= 0 && m_nPercent <= 100) {
			if (m_iPPControl == 1)
				sCommand2.Format("");
			else
				sCommand2.Format("cdl%d", m_nPercent);
		}
		else {
			sCommand2 = "";
		}
		sMsgValue = sCommand2;
	}
		
	cmdList.sEqtID = sEquipID;
	cmdList.sCmd = sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);	
	//*YL*------------------------------------------------------------
}



/*********************************************************************

Send Line Lighting Dimming level command to EMAS
Dimming level control will not go below 30% both in day and night
Yangh xiaobo
version 6.14 

version 6.16 To set cdd=0  before set cdl values
**********************************************************************/
void CLightLineLightSwitchCtlDlg::SendEquipmentControl(CString sEquipID)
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

	

   
	
		if ((m_nPercent >= 0) && (m_nPercent <= 100))
		{
		
			/////////////////////////////
			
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
		
			
			
			///////////////////////////
			
			sMsgValue.Format("%d", m_nPercent);
			emasRemoteCtrl.CtrlTypeCode = "cdl";
			emasRemoteCtrl.NewValue = sMsgValue;
			emasRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

			if (nApplyBehavior != 2) {	
				tReply.sCommandID = emasRemoteCtrl.CmdID;
				tReply.sControlType = emasRemoteCtrl.CtrlTypeCode ;
				tReply.sAbbreveName = "LSW";
				tReply.sEqtID = sEquipID;		
				CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
			}	

			pApp->pITSEquipCtrl->SendRemoteControl(emasRemoteCtrl);




			EnableButton(FALSE);	
		}
		else {																
			if (nApplyBehavior != 2) m_cCDLRes.SetWindowText("Not sent");	
		}																	
	
	






}


void CLightLineLightSwitchCtlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("CDD") == 0)
			m_cCDDRes.SetWindowText(REPLY_STATE[nReply]);

		if (sCtrlType.Compare("CDL") == 0)
			m_cCDLRes.SetWindowText(REPLY_STATE[nReply]);
	}

	//CString str1, str2;
	//m_cCDDRes.GetWindowText(str1);
	//m_cCDLRes.GetWindowText(str2);
	//if ((str1.GetLength() > 0) && (str2.GetLength() > 0)) EnableButton(TRUE);

	DelayAwhile();  // version 6.40
	EnableButton(TRUE);
	
}


//*YL*--------------------------------------------------------------
void CLightLineLightSwitchCtlDlg::OnLineLightingDimmingStart() 
{
	/*
	m_StaticSliderFrm.EnableWindow(TRUE);
	m_StaticPer.EnableWindow(TRUE);
	m_ctlSlider.EnableWindow(TRUE);
	m_LightingPercent.EnableWindow(TRUE);	
	UpdateData(TRUE);
	//m_ctlSlider.SetPos(50);				
	//m_nPercent = m_ctlSlider.GetPos();

	// Leong HC - 05/12
	if (bPPEdit) {
		if (m_iPPControl == 1) {
			GetDlgItem(IDC_LIGHTING_PERCENT)->EnableWindow(FALSE);
			GetDlgItem(IDC_LINE_LIGHTING_DIMMING_LEVEL)->EnableWindow(FALSE);
		}
	}
	else {
		m_ctlSlider.SetPos(50);				
		m_nPercent = m_ctlSlider.GetPos();
	}
	UpdateData(FALSE);
	*/
}


void CLightLineLightSwitchCtlDlg::OnLineLightingDimmingStop() 
{
	/*
	m_StaticSliderFrm.EnableWindow(FALSE);
	m_StaticPer.EnableWindow(FALSE);
	m_ctlSlider.EnableWindow(FALSE);
	m_LightingPercent.EnableWindow(FALSE);	
	*/
}


void CLightLineLightSwitchCtlDlg::OnSelchangeCboCtrlMode() 
{
	HideNewStatus(FALSE);
}


void CLightLineLightSwitchCtlDlg::OnCustomdrawLineLightingDimmingLevel(NMHDR* pNMHDR, LRESULT* pResult) 
{
	int tmpVal(-1);

	tmpVal = m_ctlSlider.GetPos();
	m_nPercent = tmpVal;

	UpdateData(FALSE);
	*pResult = 0;
}
//*YL*--------------------------------------------------------------
