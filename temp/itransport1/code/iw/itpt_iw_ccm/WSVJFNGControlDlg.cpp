// WSVJFNGControlDlg.cpp : implementation file
//
/*-----------------WangDa Created for WVT version---------------*/
#include "stdafx.h"
#include "iw.h"
#include "WSVJFNGControlDlg.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CWSVJFNGControlDlg dialog


CWSVJFNGControlDlg::CWSVJFNGControlDlg(CWnd* pParent /*=NULL*/)
	: CPMCSDialog(CWSVJFNGControlDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CWSVJFNGControlDlg)
	m_strCurMode = _T("");
	m_strSuggestedMode = _T("");
	m_strCurDir = _T("");
	m_strMaintMode = _T("");
	m_tagging = _T("");
	m_alarm = _T("");
	m_nMode = -1;// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	nApplyBehavior	= 0;
	bGisEC		= false;
	bTagging	= false;
	bPPEdit		= false;
	bDisableVMSLibButton = FALSE;
}


void CWSVJFNGControlDlg::DoDataExchange(CDataExchange* pDX)
{
	CPMCSDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CWSVJFNGControlDlg)
	DDX_Control(pDX, IDC_RES1, m_cRes1);
	DDX_Control(pDX, IDC_RES2, m_cRes2);
	DDX_Control(pDX, IDC_CUR_STATUS, m_sstrCurMode);
	DDX_Control(pDX, IDC_SUGGESTED_STATUS, m_sstrSuggestedMode);
	DDX_Control(pDX, IDC_CUR_DIR, m_sstrCurDir);
	DDX_Control(pDX, IDC_CUR_MAINT, m_sstrMaintMode);
	DDX_Control(pDX, IDC_CUR_TAGGING, m_stagging);
	DDX_Control(pDX, IDC_CUR_ALARM, m_salarm);
	DDX_Control(pDX, IDC_BTN_DEFAULT, m_BtnDefault);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDOK, m_Apply);
	DDX_Control(pDX, IDCANCEL, m_Cancel);
	DDX_Control(pDX, IDC_COMBO_DIR, m_CtlDir);
	DDX_Control(pDX, IDC_VEN_MODE, m_Ventilation);
	DDX_Control(pDX, IDC_MAINT_MODE, m_Maint);
	DDX_Radio(pDX, IDC_RADIO_VEN, m_nMode);	// NOTE: the ClassWizard will add DDX and DDV calls here
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CWSVJFNGControlDlg, CPMCSDialog)
	//{{AFX_MSG_MAP(CWSVJFNGControlDlg)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BTN_DEFAULT, OnBtnDefault)// NOTE: the ClassWizard will add message map macros here
	ON_BN_CLICKED(IDC_RADIO_VEN, OnVenMode)
	ON_BN_CLICKED(IDC_RADIO_E, OnEmerMode)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CWSVJFNGControlDlg message handlers
// ------------------------------------------------------------------------- //
//       Initialization Functions
// ------------------------------------------------------------------------- //
BOOL CWSVJFNGControlDlg::OnInitDialog() 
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
        
        if(strEqType == "VENTILATION-MODE") {	
			if (iValSelected == 100
				||iValSelected == 101
				||iValSelected == 102
				||iValSelected == 200
				||iValSelected == 201
				||iValSelected == 202
				||iValSelected == 300
				||iValSelected == 301
				||iValSelected == 302
				||iValSelected == 000)
          	 m_nMode = 1;
			else 
             m_nMode = -1;
		}

		if(strEqType == "MAINT-MODE"){
			if (iValSelected == 1){
				m_nMode = 0;
			}else
				m_nMode = -1;
		}
		
		if(strEqType == "DIRECTION") {
			m_CtlDir.SetCurSel(iValSelected-1);
		}
		
		m_Ventilation.EnableWindow(FALSE);
		m_Maint.EnableWindow(FALSE);
        m_CtlDir.EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_VEN)->EnableWindow(FALSE);
        GetDlgItem(IDC_RADIO_E)->EnableWindow(FALSE);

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
        
		if(strEqType == "VENTILATION-MODE") {	
			if (iValSelected == 100
				||iValSelected == 101
				||iValSelected == 102
				||iValSelected == 200
				||iValSelected == 201
				||iValSelected == 202
				||iValSelected == 300
				||iValSelected == 301
				||iValSelected == 302
				||iValSelected == 000)
          	 m_nMode = 1;
			else 
             m_nMode = -1;
			m_Maint.EnableWindow(FALSE);
			m_CtlDir.EnableWindow(FALSE);
		}

		if(strEqType == "MAINT-MODE"){
			if (iValSelected == 1){
				m_nMode = 0;
			}else
				m_nMode = -1;
			m_Ventilation.EnableWindow(FALSE);
			m_CtlDir.EnableWindow(FALSE);
			
		}
		
		if(strEqType == "DIRECTION") {
			m_CtlDir.SetCurSel(iValSelected-1);
			m_Ventilation.EnableWindow(FALSE);
			m_Maint.EnableWindow(FALSE);
		}
	
		GetDlgItem(IDC_RADIO_VEN)->EnableWindow(FALSE);
		GetDlgItem(IDC_RADIO_E)->EnableWindow(FALSE);
		UpdateData(FALSE);
	}
	// ----------- View Activated by GIS ----------------------------------- //
	if (bGisEC)
	{
		BOOL bOP =  m_FunctionControl.IsZoneMatched(WVT_ZONE) ; 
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

void CWSVJFNGControlDlg::DoAction(CString sType, CString sCommand)
{
	BOOL bOP =  m_FunctionControl.IsZoneMatched(WVT_ZONE);  
	if (sType.Compare("Shrink") == 0)
	{
		return;
	}
	if ((sType.Compare("EquipSingleSelection")==0) && (bAddEquipPPlan==FALSE))
	{
		nApplyBehavior = 0;
		sSelEquipID = sCommand;
		ClearCurrentStatus();
		int nRes = ShowCurrentStatus(GetCurrentStatus());
		initCombo();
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
		HideCurrentStatus(TRUE);		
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

void CWSVJFNGControlDlg::initCombo()				//Init the combo box for Ventilation Mode for MCN, MCS, MAC tunnels
{
	if (m_strSuggestedMode.Left(3) == "VCN"){
		m_Ventilation.ResetContent();
		m_Ventilation.AddString("VCN-1");
		m_Ventilation.AddString("VCN-2");
		m_Ventilation.AddString("VCN-3");
	}
	else if (m_strSuggestedMode.Left(3) == "VCS"){
		m_Ventilation.ResetContent();
		m_Ventilation.AddString("VCS-1");
		m_Ventilation.AddString("VCS-2");
		m_Ventilation.AddString("VCS-3");
	}
	else if (m_strSuggestedMode.Left(3) == "VCM"){
		m_Ventilation.ResetContent();
		m_Ventilation.AddString("VCM-1");
		m_Ventilation.AddString("VCM-2");
		m_Ventilation.AddString("VCM-3");
	}
	else
	{
		m_Ventilation.ResetContent();
	}
}


// ------------------------------------------------------------------------- //
//       Functions for Status Display
// ------------------------------------------------------------------------- //
CGlobeVar::JFN_ST CWSVJFNGControlDlg::GetCurrentStatus() 
{
	pApp->pITSEquipCtrl->GetEquipStatus_ST(sSelEquipID, (void *)(&stCurStatus));
	if (stCurStatus.maint_mode == "1") m_strMaintMode = "Active";
	else if (stCurStatus.maint_mode == "0") m_strMaintMode = "Not Active";
	else m_strMaintMode = "";
	
	if (stCurStatus.alarm == "0") m_alarm = "Alarm Off";
	else m_alarm = "Alarm On";
	
	if (stCurStatus.tagging != 1)
	{
		bTagging = true;
	}
	else
	{
		bTagging = false;
	}

	if (stCurStatus.local_mode == "100") m_strSuggestedMode = "VCN-1";
	else if (stCurStatus.local_mode == "101") m_strSuggestedMode = "VCN-2";
	else if (stCurStatus.local_mode == "102") m_strSuggestedMode = "VCN-3";
	else if (stCurStatus.local_mode == "200") m_strSuggestedMode = "VCS-1";
	else if (stCurStatus.local_mode == "201") m_strSuggestedMode = "VCS-2";
	else if (stCurStatus.local_mode == "202") m_strSuggestedMode = "VCS-3";
	else if (stCurStatus.local_mode == "300") m_strSuggestedMode = "VCM-1";
	else if (stCurStatus.local_mode == "301") m_strSuggestedMode = "VCM-2";
	else if (stCurStatus.local_mode == "302") m_strSuggestedMode = "VCM-3";
	else m_strSuggestedMode = "";
	
	if (stCurStatus.curr_mode == "100") m_strCurMode = "VCN-1";
	else if (stCurStatus.curr_mode == "101") m_strCurMode = "VCN-2";
	else if (stCurStatus.curr_mode == "102") m_strCurMode = "VCN-3";
	else if (stCurStatus.curr_mode == "200") m_strCurMode = "VCS-1";
	else if (stCurStatus.curr_mode == "201") m_strCurMode = "VCS-2";
	else if (stCurStatus.curr_mode == "202") m_strCurMode = "VCS-3";
	else if (stCurStatus.curr_mode == "300") m_strCurMode = "VCM-1";
	else if (stCurStatus.curr_mode == "301") m_strCurMode = "VCM-2";
	else if (stCurStatus.curr_mode == "302") m_strCurMode = "VCM-3";
	else if (stCurStatus.curr_mode == "000") m_strCurMode = "UNKNOWN";
	else m_strCurMode = "";
	
	if (stCurStatus.dir_status == "2" ) m_strCurDir = "Forward";
    else if (stCurStatus.dir_status == "1" ) m_strCurDir = "Reverse";
	else m_strCurDir = "";

	return stCurStatus;
}

int CWSVJFNGControlDlg::ShowCurrentStatus(CGlobeVar::JFN_ST stCurStatus) 
{
	int		iShow = SW_SHOW;
	int		nTemp(-1);
	CString	str;

	str = stCurStatus.alarm;
	nTemp = atoi(str);
	m_stagging.SetWindowText(GetTaggingDesc(stCurStatus.tagging));
	m_sstrMaintMode.SetWindowText(m_strMaintMode);
	m_salarm.SetWindowText(m_alarm);
	m_sstrCurDir.SetWindowText(m_strCurDir);
	m_sstrSuggestedMode.SetWindowText(m_strSuggestedMode);
	m_sstrCurMode.SetWindowText(m_strCurMode);

	UpdateData(FALSE);
	HideCurrentStatus(FALSE);
	
	return nTemp;
}

void CWSVJFNGControlDlg::HideCurrentStatus(BOOL bHide) 
{
	m_cRes1.SetWindowText("");	
    m_cRes2.SetWindowText("");


	int	iShow = SW_HIDE;
	
	if (bHide)
	{
		iShow = SW_HIDE;
		GetDlgItem(IDC_CUR_STATUS)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_DIR)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_MAINT)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_TAGGING)->SetWindowText(_T(""));
		GetDlgItem(IDC_CUR_ALARM)->SetWindowText(_T(""));
		GetDlgItem(IDC_SUGGESTED_STATUS)->SetWindowText(_T(""));

	}
	else
	{
		iShow = SW_SHOW;
	}
}

void CWSVJFNGControlDlg::ClearCurrentStatus()
{

	GetDlgItem(IDC_CUR_STATUS)->SetWindowText("");
    GetDlgItem(IDC_CUR_DIR)->SetWindowText(_T(""));
	GetDlgItem(IDC_CUR_TAGGING)->SetWindowText(_T(""));
	GetDlgItem(IDC_CUR_ALARM)->SetWindowText(_T(""));
	GetDlgItem(IDC_CUR_MAINT)->SetWindowText(_T(""));
	GetDlgItem(IDC_SUGGESTED_STATUS)->SetWindowText(_T(""));

	GetDlgItem(IDC_RES1)->SetWindowText("");
    GetDlgItem(IDC_RES2)->SetWindowText("");

}

void CWSVJFNGControlDlg::HideNewStatus(BOOL bHide) 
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
void CWSVJFNGControlDlg::OnOK() 
{
	UpdateData(TRUE);

	int nSel(-1), nSize(-1), nState(-1), i(-1);
	CEquipCtrlSubDlg *pDlg ;
	IWErrorMsgDlg errorDlg;

	bDefaultVal = FALSE;
	CString str = "";
	m_cRes1.GetWindowText(str);
    m_cRes2.GetWindowText(str);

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

void CWSVJFNGControlDlg::OnCancel() 
{
	m_cRes1.SetWindowText("");
    m_cRes2.SetWindowText("");
	m_Ventilation.SetCurSel(-1);
	m_Maint.SetCurSel(-1);
	m_CtlDir.SetCurSel(-1);
	m_nMode = -1;
	m_Maint.EnableWindow(TRUE);
	m_Ventilation.EnableWindow(TRUE);
	m_Ventilation.SetCurSel(-1);
	m_Maint.SetCurSel(-1);
	UpdateData(FALSE);

}

void CWSVJFNGControlDlg::OnViewGis() 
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
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("WVT",stSendGisTAPos); 
	}
	else
		AfxMessageBox("GIS is not ready!");
}

// ------------------------------------------------------------------------- //
//       General Functions
// ------------------------------------------------------------------------- //
void CWSVJFNGControlDlg::AddToCmdList(CString sEquipID)
{
	CString sMsgValue, sCommand1, sCommand2, sCommand3, sCommand4, sCommand5;
	CEquipCtrlSubDlg::PPCmdList cmdList;

/*------------If Ventilation Mode is selected---------*/
   	if (m_nMode == 0)
	{
		int nSel = m_Ventilation.GetCurSel();
		if(nSel == CB_ERR){
			IWErrorMsgDlg dlg;
			dlg.nType = 1;
			dlg.m_sMsg = "Please choose a mode";
			dlg.DoModal();
			return;
		}else{
			if (m_strSuggestedMode.Left(3) == "VCN"){
				switch(nSel){
					case 0:
						sCommand1.Format("VENTILATION-MODE~%d",000);
					break;
					case 1:
						sCommand1.Format("VENTILATION-MODE~%d",100);
					break;
					case 2:
						sCommand1.Format("VENTILATION-MODE~%d",101);
					break;
					case 3:
						sCommand1.Format("VENTILATION-MODE~%d",102);
					break;
				}
			}
			else if (m_strSuggestedMode.Left(3) == "VCS"){
				switch(nSel){
					case 0:
					sCommand1.Format("VENTILATION-MODE~%d",000);
					break;
					case 1:
						sCommand1.Format("VENTILATION-MODE~%d",200);
					break;
					case 2:
						sCommand1.Format("VENTILATION-MODE~%d",201);
					break;
					case 3:
						sCommand1.Format("VENTILATION-MODE~%d",202);
					break;
				}
			}
			else if (m_strSuggestedMode.Left(3) == "VCM"){
				switch(nSel){
					case 0:
					sCommand1.Format("VENTILATION-MODE~%d",000);
					break;
					case 1:
						sCommand1.Format("VENTILATION-MODE~%d",300);
					break;
					case 2:
						sCommand1.Format("VENTILATION-MODE~%d",301);
					break;
					case 3:
						sCommand1.Format("VENTILATION-MODE~%d",302);
					break;
				}
			}
		}
	}
/*----------------if Maintenance Mode is selected---------------*/
	else if (m_nMode == 1 ){
		int nSel = m_Ventilation.GetCurSel();
		if(nSel == CB_ERR){
			IWErrorMsgDlg dlg;
			dlg.nType = 1;
			dlg.m_sMsg = "Please choose a mode";
			dlg.DoModal();
			return;
		}else{
			sCommand1.Format("MAINT-MODE~%d",(nSel+1));
		}
	}
	else
	{
		sCommand1 = "";
	}

/*---------------Control command for direction ComboBox---------------*/
	int nSel = m_CtlDir.GetCurSel();
	if(nSel == CB_ERR)
	{
		IWErrorMsgDlg dlg;
		dlg.nType = 1;
		dlg.m_sMsg = "Please choose a mode";
		dlg.DoModal();
		return;
	}

	if (nSel >= 0)
	{
		sCommand2.Format("DIRECTION~%d", (nSel+1));
	}
	else
	{
		sCommand2 = "";
	}


    if(!sCommand1.IsEmpty() && !sCommand2.IsEmpty()){  
	 sMsgValue = sCommand1 + "^" + sCommand2 ;
	}
    
     if(!sCommand1.IsEmpty() && sCommand2.IsEmpty()){  
	   sMsgValue = sCommand1 ;
	}
	 
	 if(sCommand1.IsEmpty() && !sCommand2.IsEmpty()){  
	 sMsgValue = sCommand2 ;
	}

	cmdList.sEqtID	= sEquipID;
	cmdList.sCmd	= sMsgValue;
	CEquipCtrlSubDlg::ppCmdList.Add(cmdList);
}

void CWSVJFNGControlDlg::SendEquipmentControl(CString sEquipID)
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
	if ((m_nMode == 0) || (bDefaultVal == TRUE))
	{
	    int z = m_Ventilation.GetCurSel();
		if (z == 0)
		{
			z = 000;
		}else{
			if (m_strSuggestedMode.Left(3) == "VCN")
				z = z+100-1;
			else if (m_strSuggestedMode.Left(3) == "VCS")
				z = z+200-1;
			else if (m_strSuggestedMode.Left(3) == "VCM")
				z = z+300-1;
		}

		sRemoteCtrl.CtrlTypeCode = "VENTILATION-MODE";
		sMsgValue.Format("%d", z  );
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "WVTJFNG";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

		EnableButton_ST(FALSE);										
	}

	else if ((m_nMode == 1) || (bDefaultVal == TRUE))
	{
		int z = m_Maint.GetCurSel() + 1;
		sRemoteCtrl.CtrlTypeCode = "MAINT-MODE";
		sMsgValue.Format("%d", z  );
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();
		
		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "WVTJFNG";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		
		BOOL ret1 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);
		
		EnableButton_ST(FALSE);										
	}

	else {																
		if (nApplyBehavior != 2) m_cRes1.SetWindowText("Not sent");	
	}																	
		
	Sleep(3);

    nSel = m_CtlDir.GetCurSel();
	// direction control
   
	if ((nSel >= 0) || (bDefaultVal == TRUE))
	{	
		sRemoteCtrl.CtrlTypeCode = "DIRECTION";
		sMsgValue.Format("%d", (nSel+1));
		sRemoteCtrl.NewValue = sMsgValue;
		sRemoteCtrl.CmdID = pFrame->CreateTimeStamp();

		if (nApplyBehavior != 2) {										
			tReply.sCommandID = sRemoteCtrl.CmdID;
			tReply.sControlType = sRemoteCtrl.CtrlTypeCode ;
			tReply.sAbbreveName = "WVTJFNG";
			tReply.sEqtID = sEquipID;									
			CEquipCtrlSubDlg::cmdReplyList.Add(tReply);
		}																
		BOOL ret2 = pApp->pITSEquipCtrl->SendRemoteControl_ST(sRemoteCtrl);

    	EnableButton_ST(FALSE);										
	}
	else {																
		if (nApplyBehavior != 2) m_cRes2.SetWindowText("Not sent");	
	}
}

void CWSVJFNGControlDlg::DisplayResult(CString sReply)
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
		if (sCtrlType.Compare("VENTILATION-MODE") == 0 || sCtrlType.Compare("MAINT-MODE") == 0)
			m_cRes1.SetWindowText(REPLY_STATE[nReply]);
		if (sCtrlType.Compare("DIRECTION") == 0)
			m_cRes2.SetWindowText(REPLY_STATE[nReply]);
	
	}

	CString str1, str2;
	m_cRes1.GetWindowText(str1);
	m_cRes2.GetWindowText(str2);

	if ((str1.GetLength() > 0) && (str2.GetLength() > 0) ) {
		DelayAwhile();  
		EnableButton_ST(TRUE);
    }


}

void CWSVJFNGControlDlg::OnBtnDefault() 
{
	m_cRes1.SetWindowText("Default Setting");
	m_cRes2.SetWindowText("Default Setting");
} 

void CWSVJFNGControlDlg::OnEmerMode() 
{
	m_nMode = 1;
	GetDlgItem(IDC_VEN_MODE)->EnableWindow(FALSE);
		m_Ventilation.SetCurSel(-1);
	GetDlgItem(IDC_MAINT_MODE)->EnableWindow(TRUE);
	m_cRes1.SetWindowText("");
	m_cRes2.SetWindowText("");
} 

void CWSVJFNGControlDlg::OnVenMode() 
{
	m_nMode = 0;
	GetDlgItem(IDC_VEN_MODE)->EnableWindow(TRUE);
	GetDlgItem(IDC_MAINT_MODE)->EnableWindow(FALSE);
		m_Maint.SetCurSel(-1);
	m_cRes1.SetWindowText("");
	m_cRes2.SetWindowText("");
} 
