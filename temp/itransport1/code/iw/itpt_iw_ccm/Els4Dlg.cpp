// Els4Dlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "Els4Dlg.h"
#include "MainFrm.h"
#include "FaxTemplateForm.h"
#include "MessagingSvcDlg.h"
#include "SvrConnectedSock.h"
#include "RecommendedAction.h"
#include "EquipIdParser.h"
#include "VmsUtil.h"
#include "ElsAllView.h"
#include "MiscHandling.h"


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEls4Dlg dialog
#define COLUMN_SIZE          8

enum TABLE_LOCATION
{
	PLAN_ID_LOCATION = 0,
	ITS_SYSTEM_LOCATION,
	CTL_TYPE_LOCATION,
	EQUIP_LOCATION,
	CMD_PARAM_LOCATION,
	ACTION_LOCATION,
	REPLY_LOCATIOIN,
	SOURCE_LOCATION
};

enum ACTION_TYPE {
	ACCEPT_POS = 0,
	REJECT_POS,
	NOACTION_POS
};

#define SYSTEM_DOWN_COLOR          RGB(255, 0, 0)
#define EQUIPMENT_DOWN_COLOR       RGB(0, 128, 255)
#define EQUIPMENT_ALARM_COLOR      RGB(255, 153, 255)
#define BACKGROUND_COLOR		   RGB(255, 255, 255)
#define NORMAL_COLOR               RGB(0, 0, 0)

CEls4Dlg::CEls4Dlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEls4Dlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls4Dlg)
	//}}AFX_DATA_INIT

	bLockButton = false;
	nIR_ID = -1;
	lActive_Plan_ID  = 1;			//WangDa modified for change request
	lAP_ID1 = -1;
	lAP_ID2 = -1;
	IPContentArray.RemoveAll();

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	pElsView = (CElsAllView*) GetParent();
}

void CEls4Dlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls4Dlg)
	DDX_Control(pDX, IDC_IP_STATUS, m_cIPStatus);
	DDX_Control(pDX, IDC_GLIDE_IP_ACTION, m_cGComb);
	DDX_Control(pDX, IDC_EMAS_IP_ACTION, m_cEComb);
	DDX_Control(pDX, IDC_PP_COMMAND_ITEM, m_CommandControl);
	DDX_Control(pDX, IDC_TAB, m_TabCtl);
	DDX_Control(pDX, IDC_AP_LIST, m_ActionPlanList);
	DDX_Control(pDX, IDC_ITS, m_ComboITS);
	DDX_Control(pDX, IDC_ITS_IP_ACTION, m_cITSComb);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEls4Dlg, CDialog)
	//{{AFX_MSG_MAP(CEls4Dlg)
	ON_BN_CLICKED(IDC_DELETE, OnDelete)
	ON_BN_CLICKED(IDC_EDIT, OnEditCommand)
	ON_BN_CLICKED(IDC_INSERT, OnInsertCommand)
	ON_NOTIFY(NM_CLICK, IDC_AP_LIST, OnClickApList)
	ON_NOTIFY(LVN_ITEMCHANGED, IDC_AP_LIST, OnItemchangedApList)
	ON_BN_CLICKED(IDC_FAX, OnFax)
	ON_CBN_SELCHANGE(IDC_EMAS_IP_ACTION, OnSelchangeEmasIpAction)
	ON_CBN_SELCHANGE(IDC_GLIDE_IP_ACTION, OnSelchangeGlideIpAction)
	ON_BN_CLICKED(IDC_MANUAL_CONTROL, OnManualControl)
	ON_BN_CLICKED(IDC_RELOAD, OnReload)
	ON_BN_CLICKED(IDC_SMS, OnSms)
	ON_NOTIFY(NM_KILLFOCUS, IDC_AP_LIST, OnKillfocusApList)
	ON_NOTIFY(LVN_KEYDOWN, IDC_AP_LIST, OnKeydownApList)
	ON_BN_CLICKED(IDC_BTN_SIMULATION, OnBtnSimulation)
	ON_CBN_SELCHANGE(IDC_ITS_IP_ACTION, OnSelchangeItsIpAction)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_SET_ITEMS, PopulateComboList)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls4Dlg message handlers

void CEls4Dlg::InitList()
{
	CReportUnSort *pList=&m_ActionPlanList;
	pList->SetExtendedStyle(LVS_EX_FULLROWSELECT );//| LVS_EX_TRACKSELECT);
	pList->SetGridLines(TRUE);

	CRect rect;
	pList->GetWindowRect(&rect);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pList->SetHeadings(_T("IP ID, 50; System, 50; Type, 60; Equip ID, 100;Command, 240;Action, 80;Result, 70; Status, 60"));
		break;
	case FALLBACK_MODE:
		pList->SetHeadings(_T("AP ID, 50; System, 50; Type, 60; Equip ID, 100;Command, 240;Action, 80;Result, 70; Status, 60"));
		break;
	}

	pList->SetComboColumns(ACTION_LOCATION);
}

BOOL CEls4Dlg::OnInitDialog()
{
	try
	{
		CDialog::OnInitDialog();

		m_CommandControl.ResetContent();
		m_CommandControl.AddString("DELAY");
		m_CommandControl.AddString("EMAS CONTROL");
		m_CommandControl.AddString("GLIDE CONTROL");

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:

			break;
		case FALLBACK_MODE:
			SetManualState(FALSE);
			// in Fallback mode, no action option shall be removed
			InitEMASCombo();
			InitITSCombo();
			// in Fallback mode, Glide Combo box shall be disabled.
			DisableGlideCombo();
			break;
		}

		m_CommandControl.AddString("FCT/WVT/SGT CONTROL");      //WangDa modified for WVT version //Zhenbiao modified for SGT version

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			m_CommandControl.AddString("KPE/MCE CONTROL");		//WangDa modified for MCE version
			break;
		case FALLBACK_MODE:
			break;
		}

		m_CommandControl.AddString("EA CONTROL");

		m_CommandControl.SetCurSel(0);
		InitList();
		InitTab();
		// Set the button status for current and history IR
		InitButtonStatus(FALSE);
		SetCtlBtnStatus(FALSE);

		return TRUE;  // return TRUE unless you set the focus to a control
					  // EXCEPTION: OCX Property Pages should return FALSE
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnInitDialog", "Error occurred");
		
		return FALSE;
	}
}

void CEls4Dlg::OnDelete()
{
	try
	{
		CString m_sMsg;

		m_sMsg = _T("Are you sure to delete the selected command? ");
		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			CString sHeadInfo=m_ActionPlanList.GetColumnInfo();
			CReportUnSort *pList = &m_ActionPlanList;

			//Delete from the buffer
			while (TRUE)
			{
				const int n = pList->GetFirstSelectedItem();
				if (n< 0)
					return;
				pList->DeleteItem(n);
				IPContentArray.RemoveAt(n);
			}
		}
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnDelete", "Error occurred");
	}
}

void CEls4Dlg::OnCancel()
{
}

void CEls4Dlg::OnEditCommand()
{
	try
	{
		CReportUnSort *pList=&m_ActionPlanList;
		int nItem (-1);

		nItem = pList->GetFirstSelectedItem(-1);

		if (nItem <0){
				return;
			}

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);

		strSys.MakeUpper();

		if (strSys.CompareNoCase("DL") == 0)
			EditDelayParam(nItem);		// Delay;
		if (strSys.CompareNoCase("EM") == 0)
			EditEMASParam(nItem);		// EMAS
		if (strSys.CompareNoCase("GL") == 0)
			EditGLIDEParam(nItem);		// GLIDE
		if (strSys.CompareNoCase("ST") == 0)
			EditSTParam(nItem);		//		FCT/WVT/SGT
		if (strSys.CompareNoCase("KP") == 0)
			EditKPEParam(nItem);		// KPE Recommendation Action
		if (strSys.CompareNoCase("EA") == 0)
			EditEAParam(nItem);

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnEditCommand", "Error occurred");
	}
}

void CEls4Dlg::OnInsertCommand()
{
	try
	{
		CString	strCmdID;
		int i(-1);
		CReportUnSort *pList=&m_ActionPlanList;
		CActionPlanDelayDlg	delayDlg;
		CJunctionCtrlDlg	junctionCtrlDlg;
		CEquipControlAllDlg	*pEMASDlg = NULL;
		CEquipControlAllDlg	*pEADlg = NULL;
		CEquipControlAllDlg	*pSTDlg = NULL;

		int iCmdSelected = pList->GetFirstSelectedItem(-1);

		if (pList->GetEnabled(iCmdSelected) == FALSE)
		{
			iCmdSelected = IPContentArray.GetSize();
		}
		if ( (iCmdSelected == -1) &&(pList->GetEnabled(iCmdSelected) == TRUE))
		{
			//	iCmdSelected = pList->GetItemCount();
			iCmdSelected = IPContentArray.GetSize();
		}

		CString curSys;
		m_CommandControl.GetLBText(m_CommandControl.GetCurSel(), curSys);
		if (curSys == "DELAY")
		{
			switch(pApp->nCurrentWorkMode)
			{
				case PLATFORM_MODE:
					if((pFrame->bCurrentEmas_Status == false) &&(pFrame->bCurrentGlide_Status == false))
					{
						AfxMessageBox("EMAS and GLIDE system link down, you can not add delay command to the current IP!");
						return;
					}
					break;
				case FALLBACK_MODE:

					break;
			}

			delayDlg.DoAction("IPAddEdit", "");
			if (delayDlg.DoModal() == IDOK)
			{
				// newly added equipment, reject status
				delayDlg.m_IPCmdString.cmd_status = _T("NA");
				delayDlg.m_IPCmdString.First_Char = 'N';
				delayDlg.m_IPCmdString.Second_Char = 'A';
				delayDlg.m_IPCmdString.ack =  -1; // empty. for persistency
				delayDlg.m_IPCmdString.ope_status = 2;
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						delayDlg.m_IPCmdString.Plan_ID = GetActiveIPID();
						break;
					case FALLBACK_MODE:
						delayDlg.m_IPCmdString.Plan_ID = GetAPID1();
						delayDlg.m_IPCmdString.nAP = 1;
						break;
				}

				AddToLocalBuffer(delayDlg.m_IPCmdString, iCmdSelected);
			}
		}
		else if (curSys == "EMAS CONTROL")
		{
			if (pFrame->bCurrentEmas_Status == false)
			{
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						AfxMessageBox("EMAS system link down, you can not add EMAS command to the current IP!");
						break;
					case FALLBACK_MODE:
						AfxMessageBox("EMAS system link down, you can not add EMAS command to the current AP!");
						break;
				}

				return;
			}

			if(pFrame->OnInsertEquipmentControlToIR(this, "EMAS") == true)
			{
				ConvertToLocalBuffer(iCmdSelected);
			}

// 			pEMASDlg = new CEquipControlAllDlg();
// 			CEquipCtrlSubDlg::ppCmdList.RemoveAll(); //Clear the Cmd buffer first before add in
// 			pEMASDlg->EquipmentAddtoPPlan();
// 			pEMASDlg->strTitle = "Insert Control to IR ";
// 
// 			pEMASDlg->strTitle = "Insert Control to IR --- EMAS";
// 			pEMASDlg->m_strITS = "EMAS";
// 
// 			pEMASDlg->SetInferPlan(true);
// 			// Write to the list table by yinghe
// 			if (pEMASDlg->DoModal() == IDOK)
// 			{
// 				ConvertToLocalBuffer(iCmdSelected);
// 			}
// 			delete pEMASDlg;
		}
		else if (curSys == "GLIDE CONTROL")
		{
			if (pFrame->bCurrentGlide_Status == false)
			{
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						AfxMessageBox("GLIDE system link down, you can not add GLIDE command to the current IP!");
						break;
					case FALLBACK_MODE:
						AfxMessageBox("GLIDE system link down, you can not add GLIDE command to the current AP!");
						break;
				}

				return;
			}

			switch(pApp->nCurrentWorkMode)
			{
				case PLATFORM_MODE:
					break;
				case FALLBACK_MODE:
					AfxMessageBox("You can not add GLIDE command to AP!");
					return;
					break;
			}

			junctionCtrlDlg.DoAction("PPAddEdit", "");
			pApp->m_PPCmdDetail.RemoveAll();
			if (junctionCtrlDlg.DoModal() == IDOK) {
				WriteGlideCmdToLocalBuffer(iCmdSelected);
			}
		}
		else if (curSys == "FCT/WVT/SGT CONTROL")    //WangDa modified for WVT version//Zhenbiao modified for SGT version
		{
			if (pFrame->bCurrentST_Status == false)
			{
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						AfxMessageBox("ST system link down, you can not add FCT/WVT/SGT command to the current IP!");     //WangDa modified for WVT version//Zhenbiao modified for SGT version
						break;
					case FALLBACK_MODE:
						AfxMessageBox("ST system link down, you can not add FCT/WVT/SGT command to the current AP!");     //WangDa modified for WVT version//Zhenbiao modified for SGT version
				}

				return;
			}

			pSTDlg = new CEquipControlAllDlg();
			CEquipCtrlSubDlg::ppCmdList.RemoveAll(); //Clear the Cmd buffer first before add in
			pSTDlg->EquipmentAddtoPPlan();
			pSTDlg->strTitle = "Insert Control to IR --- ST";
			pSTDlg->m_strITS = "ST";

			pSTDlg->SetInferPlan(true);  //  for IP only
			// Write to the list table
			if (pSTDlg->DoModal() == IDOK)
			{
				ConvertToLocalBufferST(iCmdSelected);
			}
			delete pSTDlg;
		}
		else if (curSys == "KPE/MCE CONTROL")				//WangDa modified for MCE version
		{
			if (pFrame->bCurrentKpe_Status == false)
			{
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						AfxMessageBox("KPE/MCE system link down, you can not add KPE command to the current IP!");
						break;
					case FALLBACK_MODE:
						AfxMessageBox("KPE/MCE system link down, you can not add KPE command to the current AP!");
						break;
				}

				return;
			}

			int nSize = IPContentArray.GetSize();
			// Only One Recommendation Action in one Set IP list
			for (int i=0; i<nSize; i++) {
				if (IPContentArray.ElementAt(i).System == "KP" && IPContentArray.ElementAt(i).Type == "KPE" ){
					AfxMessageBox("There is already a KPE Recommendation Action Commmand in Current IP list!");
					return;
				}
			}

			CString str = "";
			CRecommendedAction	Action2KPEDlg;

			Action2KPEDlg.pAction  = &str;
			if (Action2KPEDlg.DoModal() == IDOK)
			{
				str.TrimLeft();
				str.TrimRight();
				Action2KPEDlg.m_IPCmdString.Cmd_String = str;
				// newly added equipment, reject status
				Action2KPEDlg.m_IPCmdString.cmd_status = _T("NA");
				Action2KPEDlg.m_IPCmdString.First_Char = 'N';
				Action2KPEDlg.m_IPCmdString.Second_Char = 'A';
				Action2KPEDlg.m_IPCmdString.Ctrl_Type  = _T("");
				Action2KPEDlg.m_IPCmdString.Eqt_SiteID = _T("");
				Action2KPEDlg.m_IPCmdString.ack =  -1; // empty. for persistency
				Action2KPEDlg.m_IPCmdString.ope_status = 2;

				Action2KPEDlg.m_IPCmdString.Plan_ID = GetActiveIPID();

				Action2KPEDlg.m_IPCmdString.Cmd_ID = 0;
				Action2KPEDlg.m_IPCmdString.Sys_ID = _T("KP");
				Action2KPEDlg.m_IPCmdString.Ctrl_Type= _T("KPE");
				Action2KPEDlg.m_IPCmdString.Confirm = 0;

				AddToLocalBuffer(Action2KPEDlg.m_IPCmdString, iCmdSelected);
			}
		}
		else if (curSys == "EA CONTROL")
		{
			log.Message("CEls4Dlg::OnInsertCommand()", "EA CONTROL");
			if (pFrame->bCurrentEA_Status == false)
			{
				switch(pApp->nCurrentWorkMode)
				{
					case PLATFORM_MODE:
						AfxMessageBox("EA system link down, you can not add EA command to the current IP!");
						break;
					case FALLBACK_MODE:
						AfxMessageBox("EA system link down, you can not add EA command to the current AP!");
						break;
				}

				return;
			}

			pEADlg = new CEquipControlAllDlg();
			CEquipCtrlSubDlg::ppCmdList.RemoveAll(); //Clear the Cmd buffer first before add in
			pEADlg->EquipmentAddtoPPlan();
			pEADlg->strTitle = "Insert Control to IR ";

			pEADlg->strTitle = "Insert Control to IR --- EA";
			pEADlg->m_strITS = "EA";

			pEADlg->SetInferPlan(true);
			if (pEADlg->DoModal() == IDOK)
			{
				ConvertToLocalBufferEA(iCmdSelected);
			}
			delete pEADlg;
		}

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnInsertCommand", "Error occurred");
	}
}

void CEls4Dlg::InitTab()
{
	CPoint point;
	RECT rc;
	int nPageID = 0;

	m_TabCtl.GetWindowRect(&rc);
	point.x=rc.left-18;
	//point.y=rc.top-40;

	//version 6.20
	point.y=rc.top- 100;

	m_TabCtl.SetTopLeftCorner(point);
}

void CEls4Dlg::OnClickApList(NMHDR* pNMHDR, LRESULT* pResult)
{
	/// 01/03/2006
	//SelectedItemChanged();
	*pResult = 0;
}

void CEls4Dlg::OnItemchangedApList(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
		NM_LISTVIEW* pNMListView = (NM_LISTVIEW*)pNMHDR;

		if (!bReloadingIPList)
		{
			SelectedItemChanged();
		}

		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnItemchangedApList", "Error occurred");
	}
}

/*
 version 6.40.2 log for exception tracking
*/
void CEls4Dlg::SelectedItemChanged()
{
	log.Trace("CEls4Dlg::SelectedItemChanged", "start.");
	SetCtlBtnStatus(TRUE);
	bLockButton = false;

	CReportUnSort *pList=&m_ActionPlanList;
	CEquipEditCtrlDlg dlg;

	int nSelected(-1), nPageID(0);
	CString strSys ;
	nSelected = pList->GetFirstSelectedItem(-1);

	// if selected an invalid item
	log.TraceFormat("CEls4Dlg::SelectedItemChanged", "Selected index - [%d]", nSelected);
	if (nSelected == -1)
	{
		InitButtonStatus(FALSE);
		m_TabCtl.SetRedraw(FALSE);
		m_ActionPlanList.SetRedraw(FALSE);

		ClearAllTabs();
		m_BlankCurStatusTab.Create(IDD_DLG_BLANK, this)	;
		m_TabCtl.AddTab ( &m_BlankCurStatusTab, _T("      Blank     "), nPageID++);

		goto SEL_END;
	}

	try {
		// Add this line to avoid the
		if (GetDlgItem(IDOK)->IsWindowEnabled() == TRUE)
		{
			InitButtonStatus(TRUE);
			//if new added item, then can be deleted, otherwise cannot
			//AfxMessageBox("OPE status = " + StringUtil::toString(IPContentArray.ElementAt(nSelected).ope_status));
			CString sSource = pList->GetItemText(nSelected, SOURCE_LOCATION);
			log.TraceFormat("CEls4Dlg::SelectedItemChanged", "Source - [%s]", sSource);
			if ( (sSource.CompareNoCase("O") == 0) ||(sSource.CompareNoCase("M") == 0) )
				GetDlgItem(IDC_DELETE)->EnableWindow(FALSE);
			else
				GetDlgItem(IDC_DELETE)->EnableWindow(TRUE);

			if (IPContentArray.ElementAt(nSelected).ope_status != 2 && IPContentArray.ElementAt(nSelected).ope_status != 4 )
			{
				if (IPContentArray.ElementAt(nSelected).System =="KP" || IPContentArray.ElementAt(nSelected).System =="ST"  )
					GetDlgItem(IDC_EDIT)->EnableWindow(TRUE);
				// ITPT TODO: Change this back
				//else
					//GetDlgItem(IDC_EDIT)->EnableWindow(FALSE);
			}
			else
				GetDlgItem(IDC_EDIT)->EnableWindow(TRUE);
		}
	}
	catch(...)
	{
		log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.SelectedItemChanged"), "Exception occurred in block 1 ");
		CString slog;
		slog.Format("nSelected: %d, IPContentArray: %d", nSelected, IPContentArray.GetSize());
		log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.SelectedItemChanged"), slog);
		//return;
	}

	//////////////////////////ver 6.30 COR//////////////////////////////
	try{
		bool 	bSimulated(false);
		int nTemp(-1);

		CElsAllView* pElsV = (CElsAllView*) GetParent();
		log.TraceFormat("CEls4Dlg::SelectedItemChanged", "Type - [%d]", pElsV->eElsType);
		if(pElsV->eElsType >= ELS_Art_Accident && pElsV->eElsType < ELS_Tunnel_Accident)
		{ // Arterial Road IR
			nTemp = pElsV->m_ElsArterialBaseDlg.m_cSimulation.GetCheck();
		}
		else  // Expressway or Tunnel IR or EA
		{
			nTemp = pElsV->m_ElsExpressBaseDlg.m_cSimulation.GetCheck();
		}

		if (nTemp == 0)		bSimulated = false;
		if (nTemp == 1)		bSimulated = true;

		if (bSimulated)
		{
			GetDlgItem(IDOK)->EnableWindow(false);
			CFunctionControl m_FunctionControl;
			if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE)
				GetDlgItem(IDC_EDIT)->EnableWindow(false);
			else
				GetDlgItem(IDC_EDIT)->EnableWindow(true);
		}
	}

	catch(...)
	{
		log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.SelectedItemChanged"), "Exception occurred in block 2 ");
	}

	try {
		strSys  = pList->GetItemText(nSelected, ITS_SYSTEM_LOCATION);
		log.TraceFormat("CEls4Dlg::SelectedItemChanged", "System - [%s]", strSys);
		ClearAllTabs();

		// if the equipment belongs to EMAS
		if (strSys.CompareNoCase("EM") == 0)
		{
			SelectEMASTab(nSelected);
		}
		else if (strSys.CompareNoCase("GL") == 0)
		{
			SelectGLIDETab(nSelected);
		}
		else if (strSys.CompareNoCase("ST") == 0)
		{
			SelectSTTab(nSelected);
		}
		else if (strSys == "EA")
		{
			SelectEATab(nSelected);
		}
		else
		{
			m_BlankCurStatusTab.Create(IDD_DLG_BLANK, this)	;
			m_TabCtl.AddTab ( &m_BlankCurStatusTab, _T("      Blank     "),
					nPageID++);
		}
	}

	catch(...){
		log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.SelectedItemChanged"), "Exception occurred in block 3 ");
		//return;
	}

SEL_END:
	m_TabCtl.SetRedraw(TRUE);
	m_ActionPlanList.SetRedraw(TRUE);

	pList->SetFocus();
	log.Trace("CEls4Dlg::SelectedItemChanged", "end.");
}

void CEls4Dlg::UnSelectedItem()
{
	CReportUnSort *pList=&m_ActionPlanList;
	pList->UnSelectAllItems();
}

void CEls4Dlg::OnFax()
{
	try
	{
		// Set the new fax flag,
		if (pElsView != NULL)
			nIR_ID = pElsView->GetIRID();

		// if there is no IR
		if (nIR_ID <= 0 )
		{
			AfxMessageBox("IR ID or ITS IR ID is not valid, unable to send out fax!", MB_ICONSTOP);
			return;
		}

		CFaxTemplateForm::m_FaxType="IR";
		CFaxTemplateForm::m_nIRID = nIR_ID;

		CFaxTemplateForm::m_bDirectSend = false;

		// tell the SMS dialog box the parent type
		if (pElsView->sCurrentIRType.CompareNoCase("Current") == 0)
			CFaxTemplateForm::sParentType = "Current";
		if (pElsView->sCurrentIRType.CompareNoCase("History") == 0 )
			CFaxTemplateForm::sParentType = "History";

		if(pFrame->m_pFaxTemplateForm==NULL)
		{
			pApp->LaunchView("FaxTemplate");
		}
		else
		{
			pFrame->MDIActivate(pFrame->m_pFaxTemplateForm);
			pFrame->m_pFaxTemplateForm->ShowWindow(SW_RESTORE);
		}
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnFax", "Error occurred");
	}
}

void CEls4Dlg::OnOK()
{
	try
	{
		CString m_sMsg;

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			m_sMsg = _T("Are you sure to implement the current IP? ");
			if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
			{
				ImplementIP();
			}
			else
			{
				return;
			}
			break;
		case FALLBACK_MODE:
			m_sMsg = _T("Are you sure to implement the current AP? ");
			if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
			{
				ImplementAP();
			}
			else
			{
				return;
			}
			break;
		}

		SetCtlBtnStatus(FALSE);

		// if implement IP or AP, shall disable the SAVE button
		// until All the Ack comes back, then enable the button
		// Yinghe modidifed 16/08/2004
		pElsView->EnableSaveButton(FALSE);

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnOK", "Error occurred");
	}
}

void CEls4Dlg::SaveCmdListToBuffer()
{
	CReportUnSort *pList=&m_ActionPlanList;
	IPContentArray.RemoveAll();

	IP_Struct ipStruct;
	for (int i=0;i<pList->GetItemCount(); i++)
	{
		ipStruct.Plan_ID = pList->GetItemText(i, 0);
		ipStruct.System = pList->GetItemText(i, 1);
		ipStruct.Type = pList->GetItemText(i, 2);
		ipStruct.Equip_ID = pList->GetItemText(i, 3);
		ipStruct.Command = pList->GetItemText(i, 4);

		IPContentArray.Add(ipStruct);
	}
}

void CEls4Dlg::AddToLocalBuffer(PPCommandStruct m_IPCmdString, int index)
{
	CReportUnSort *pList=&m_ActionPlanList;

	IP_Struct ipStruct;
    try{ // yxb 12/08/2005
	ipStruct.req_id = m_IPCmdString.req_id;
	ipStruct.nAP = m_IPCmdString.nAP;
	ipStruct.Plan_ID.Format("%d", m_IPCmdString.Plan_ID);
	ipStruct.System = m_IPCmdString.Sys_ID;
	ipStruct.Type = m_IPCmdString.Ctrl_Type;
	ipStruct.Equip_ID = m_IPCmdString.Eqt_SiteID;
	ipStruct.Command = m_IPCmdString.Cmd_String;
	ipStruct.ope_status = m_IPCmdString.ope_status;
	ipStruct.cmd_status = m_IPCmdString.cmd_status;
	ipStruct.First_Char = m_IPCmdString.First_Char;
	ipStruct.Second_Char = m_IPCmdString.Second_Char;

	ipStruct.ack = m_IPCmdString.ack;

	// for this IPContentArray buffer, some protection need to be added
	// this function is called from OC_IP
	IPContentArray.InsertAt(index, ipStruct);
	}
	catch(...)
	{ //yxb 12/08/2005
		log.InsertIPLog(_T("Exception|CEls4Dlg::AddToLocalBuffer"), "Exception occurred");
	}

	InsertRecord(index);
}

void CEls4Dlg::UpdateDelayItem(PPCommandStruct m_IPCmdString, int nIndex)
{
	CReportUnSort *pList=&m_ActionPlanList;
	IP_Struct ipStruct;

	ipStruct.System = m_IPCmdString.Sys_ID;
	ipStruct.Type = m_IPCmdString.Ctrl_Type;
	ipStruct.Equip_ID = m_IPCmdString.Eqt_SiteID;
	ipStruct.Command = m_IPCmdString.Cmd_String;
	ipStruct.ope_status = 2;
	ipStruct.cmd_status = _T("NA");
	ipStruct.First_Char = 'N';
	ipStruct.Second_Char = 'A';
	ipStruct.ack = -1;

	IPContentArray.RemoveAt(nIndex);
	IPContentArray.InsertAt(nIndex, ipStruct);

	pList->SetItemText(nIndex, CMD_PARAM_LOCATION, ipStruct.Command);
}

void CEls4Dlg::ConvertToLocalBuffer(int nIndex)
{
	log.TraceFormat("CEls4Dlg::ConvertToLocalBuffer", "start. Index - [%d]", nIndex);

	int iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
	int nCmd_len(-1);
	PPCommandStruct m_IPCmdString;
	CReportUnSort *pList=&m_ActionPlanList;
	CString tempStr, sCtrl_Type;
	CStringArray eqtList;

	for (int i=0; i<iNewCmdSize; i++)
	{
		// newly added equipment, reject status
		m_IPCmdString.nAP = 1;
		m_IPCmdString.cmd_status = "NA";
		m_IPCmdString.First_Char = 'N';
		m_IPCmdString.Second_Char = 'A';
		m_IPCmdString.Cmd_ID = 0;
		m_IPCmdString.Sys_ID.Format("EM");

		// Modified by Yinghe 14/06/2004, IP and AP command string shall be different
		// 1. for IP, command string is delimited by pipe bar, command type shall be different also
		// 2. for AP, command string is delimited by comma
		m_IPCmdString.Eqt_SiteID = CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sEqtID;
		CString sCmd = CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd;
		CString sEqtType = m_IPCmdString.Eqt_SiteID.Mid(2, 3);
		eqtList.Add(m_IPCmdString.Eqt_SiteID + ", " + sCmd);

		if(sEqtType.CompareNoCase("TIP") == 0
			 || sEqtType.CompareNoCase("TEP") == 0
			 || sEqtType.CompareNoCase("TTP") == 0
			 || sEqtType.CompareNoCase("TSP") == 0)
		{
			CString ctrlType = sCmd.Left(3);
			if (ctrlType.CompareNoCase("cdl") == 0)
			{
				// skip the control for full graphic dimming level
				continue;
			}
		}

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			m_IPCmdString.Plan_ID = GetActiveIPID();
			m_IPCmdString.Cmd_String = ConvertToIPFormat(sCmd, sEqtType, sCtrl_Type);
			log.TraceFormat("CEls4Dlg::ConvertToLocalBuffer", "Mode - [%d], CtrlType - [%s]", pApp->nCurrentWorkMode, sCtrl_Type);
			break;
		case FALLBACK_MODE:
			m_IPCmdString.Plan_ID = GetAPID1();
			m_IPCmdString.Cmd_String = ConvertToAPFormat(sCmd, sEqtType, sCtrl_Type);
			log.TraceFormat("CEls4Dlg::ConvertToLocalBuffer", "Mode - [%d], CtrlType - [%s]", pApp->nCurrentWorkMode, sCtrl_Type);
			break;
		}

		m_IPCmdString.Ctrl_Type = sCtrl_Type;

		nCmd_len = m_IPCmdString.Cmd_String.GetLength();
		if (nCmd_len <=0)
			break;

		m_IPCmdString.ope_status = CEquipCtrlSubDlg::ppCmdList[i].ope_status;
		m_IPCmdString.Confirm = 0;

		log.TraceFormat("CEls4Dlg::ConvertToLocalBuffer", "Ack - [%d]", m_IPCmdString.ack);
		AddToLocalBuffer(m_IPCmdString, nIndex+i);
	}

	CString sEqtList;
	StringUtil::Join(sEqtList, '\n', eqtList);
	log.TraceFormat("CEls4Dlg::ConvertToLocalBuffer", "end. Equip count - [%d],  EquipList:\n%s", iNewCmdSize, sEqtList);
}

void CEls4Dlg::ConvertToLocalBufferEA(int nIndex)
{
	log.Message("CEls4Dlg::ConvertToLocalBufferEA()", "Start");
	int iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
	int nCmd_len(-1);
	PPCommandStruct IPCmdString;
	CReportUnSort *pList=&m_ActionPlanList;
	CString tempStr, sCtrl_Type;

	for (int i=0, j = 0; i<iNewCmdSize; i++)
	{
		// newly added equipment, reject status
		IPCmdString.nAP = 1;
		IPCmdString.cmd_status = "NA";
		IPCmdString.First_Char = 'N';
		IPCmdString.Second_Char = 'A';
		IPCmdString.Cmd_ID = 0;
		IPCmdString.Sys_ID.Format("EA");

		IPCmdString.Eqt_SiteID = CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sEqtID;

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			IPCmdString.Plan_ID = GetActiveIPID();
			IPCmdString.Cmd_String = ConvertToIPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd,
					  EquipIdParser::GetEaEquipType(IPCmdString.Eqt_SiteID),
													 sCtrl_Type);

			break;
		case FALLBACK_MODE:
			IPCmdString.Plan_ID = GetAPID1();
			IPCmdString.Cmd_String = ConvertToAPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd,
					  EquipIdParser::GetEaEquipType(IPCmdString.Eqt_SiteID),
														 sCtrl_Type);
			break;
		}

		IPCmdString.Ctrl_Type = sCtrl_Type;

		nCmd_len = IPCmdString.Cmd_String.GetLength();
		if (nCmd_len <=0)
			break;

		IPCmdString.ope_status = CEquipCtrlSubDlg::ppCmdList[i].ope_status;
		IPCmdString.Confirm = 0;

		{
			CStringArray strArray;
			StringUtil::Split(CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd, vms::getTokenDelimiter(), strArray);
			if (strArray.GetSize() != 3) //SET_DIM_LVL
			{
				AddToLocalBuffer(IPCmdString, nIndex+j);
				j++;
			}
		}
	}
	log.Message("CEls4Dlg::ConvertToLocalBufferEA()", "End");
}

void CEls4Dlg::ConvertToLocalBufferST(int nIndex)
{
	int iNewCmdSize	= CEquipCtrlSubDlg::ppCmdList.GetSize();
	int nCmd_len(-1);
	PPCommandStruct m_IPCmdString;
	CReportUnSort *pList=&m_ActionPlanList;
	CString tempStr, sCtrl_Type;

	for (int i=0; i<iNewCmdSize; i++)
	{
		// newly added equipment, reject status
		m_IPCmdString.nAP = 1;
		m_IPCmdString.cmd_status = "NA";
		m_IPCmdString.First_Char = 'N';
		m_IPCmdString.Second_Char = 'A';
		m_IPCmdString.Cmd_ID = 0;
		m_IPCmdString.Sys_ID.Format("ST");

		// 1. for IP, command string is delimited by pipe bar, command type shall be different also
		// 2. for AP, command string is delimited by comma
		m_IPCmdString.Eqt_SiteID = CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sEqtID;

        int iPos = m_IPCmdString.Eqt_SiteID.Find("_");
        CString EquipType = "ST_" +  m_IPCmdString.Eqt_SiteID.Left(iPos);

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			m_IPCmdString.Plan_ID = GetActiveIPID();
			m_IPCmdString.Cmd_String = ConvertToIPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd,
													 EquipType,
													 sCtrl_Type);

			break;
		case FALLBACK_MODE:
			m_IPCmdString.Plan_ID = GetAPID1();
			m_IPCmdString.Cmd_String = ConvertToAPFormatST(CEquipCtrlSubDlg::ppCmdList.ElementAt(i).sCmd,
														 EquipType,
														 sCtrl_Type);
			break;
		}

		m_IPCmdString.Ctrl_Type = sCtrl_Type;

		nCmd_len = m_IPCmdString.Cmd_String.GetLength();
		if (nCmd_len <=0)
			break;

		m_IPCmdString.ope_status = CEquipCtrlSubDlg::ppCmdList[i].ope_status;
		m_IPCmdString.Confirm = 0;

		AddToLocalBuffer(m_IPCmdString, nIndex+i);
	}
}

void CEls4Dlg::WriteGlideCmdToLocalBuffer(int iCmdSelected)
{
	int iNewCmdSize = pApp->m_PPCmdDetail.GetSize();

	PPCommandStruct m_IPCmdString;
	for (int i=0; i<iNewCmdSize; i++)
	{
		m_IPCmdString.cmd_status = "NA";
		m_IPCmdString.First_Char = 'N';
		m_IPCmdString.Second_Char = 'A';
		m_IPCmdString.Cmd_ID = 0;
		m_IPCmdString.Plan_ID = GetActiveIPID();
		m_IPCmdString.Sys_ID.Format("GL");
		m_IPCmdString.Ctrl_Type = pApp->m_PPCmdDetail[i].Ctrl_Type;
		m_IPCmdString.Eqt_SiteID = pApp->m_PPCmdDetail[i].Eqt_SiteID;

		pApp->m_PPCmdDetail[i].Cmd_String.Replace(",", "|");

		m_IPCmdString.Cmd_String = pApp->m_PPCmdDetail[i].Cmd_String;
		m_IPCmdString.Confirm = 0;

		m_IPCmdString.ack = -1;
		AddToLocalBuffer(m_IPCmdString, iCmdSelected+i);
	}
}

CString CEls4Dlg::AbbrevNameMapping(CString sTemp)
{
	if (sTemp.CompareNoCase("VMS") == 0)
		return _T("TID") ;
	else if (sTemp.CompareNoCase("ASI") == 0)
		return _T("TSD");
	else
		return sTemp;
}

void CEls4Dlg::EditDelayParam(int nItem)
{
	CString sCmd;
	CActionPlanDelayDlg	delayDlg;
	CReportUnSort *pList=&m_ActionPlanList;

	sCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
	delayDlg.SetDelayVal(atoi(sCmd));
	delayDlg.DoAction("IPViewEdit", "");
	if (delayDlg.DoModal() == IDOK)
	{
		UpdateDelayItem(delayDlg.m_IPCmdString, nItem);
	}
}

void CEls4Dlg::EditKPEParam(int nItem)
{
	CString str = "";
	CRecommendedAction    Action2KPEDlg;
	CReportUnSort *pList=&m_ActionPlanList;
	str = pList->GetItemText(nItem, CMD_PARAM_LOCATION);

	Action2KPEDlg.pAction  = &str;
	if (Action2KPEDlg.DoModal() == IDOK )
	{
		UpdateKPEItem(Action2KPEDlg.m_IPCmdString, nItem);

		//pList->SetItemText(nItem, CMD_PARAM_LOCATION, str );
	}
}

void CEls4Dlg::UpdateKPEItem(PPCommandStruct m_IPCmdString, int nIndex)
{
	CReportUnSort *pList=&m_ActionPlanList;
	IP_Struct ipStruct;

    ipStruct = IPContentArray.ElementAt(nIndex);
    ipStruct.Command = m_IPCmdString.Cmd_String;

	if ((IPContentArray.ElementAt(nIndex).First_Char == 'O') ||(IPContentArray.ElementAt(nIndex).First_Char == 'M'))
		ipStruct.First_Char = 'M';
	else
		ipStruct.First_Char = 'N';

	IPContentArray.RemoveAt(nIndex);
	IPContentArray.InsertAt(nIndex, ipStruct);

	pList->SetItemText(nIndex, CMD_PARAM_LOCATION, ipStruct.Command);
}

void CEls4Dlg::EditEMASParam(int nItem)
{
	log.TraceFormat("CEls4Dlg::EditEMASParam", "start. Index - [%d]", nItem);
	if (pApp->sTestMode.Compare("TEM") != 0)
	{
		if (pFrame->bCurrentEmas_Status == false)
		{
			AfxMessageBox(" EMAS system link down, the selected equipment cannot be edited");
			return;
		}
	}

	//determine if the current equipment operational status is
	//operation or not, if not, do not allow the operator to edit
	//the selected equipment
	if (pApp->sTestMode.Compare("TEM") != 0)
	{
		if (IPContentArray.ElementAt(nItem).ope_status != 2 && IPContentArray.ElementAt(nItem).ope_status != 4)
		{
			AfxMessageBox(" The selected equipment cannot be edited, because the ope status is not operational.");
			return;
		}
	}

	CEquipEditCtrlDlg dlg;
	CReportUnSort *pList=&m_ActionPlanList;

	CString sTemp;
	CString strCombined;

	CString strEqt = pList->GetItemText(nItem, EQUIP_LOCATION);
	////CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
	CString strCmd = GetCommandByEqtId(strEqt, nItem);

	// if there is '&& ' sub-string in the string, then replace it with '&'
	strCmd = FormatConvert(strCmd, false);
	sTemp = strEqt;
	sTemp = sTemp.Left(5);
	sTemp = sTemp.Right(3);
	sTemp.MakeUpper();

	for (int i=0; i<m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
	{
		if (sTemp == m_EquipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName)
		{
				//sTemp = AbbrevNameMapping(sTemp);
				dlg.sEqtType = sTemp;
				dlg.sEqtID = strEqt;
				strCombined = dlg.sEqtType + "|" + strEqt + "|" + RestoreToIWFormat(sTemp, strCmd);
				dlg.DoAction("PPViewEdit", strCombined);
				if (dlg.DoModal() == IDOK)
				{
					UpdateEMASItem(nItem);
				}
				break;
		}
	}

	log.Trace("CEls4Dlg::EditEMASParam", "end.");
}

void CEls4Dlg::EditEAParam(int nItem)
{
	log.Message("CEls4Dlg::EditEAParam()", "Start");

	if (pApp->sTestMode.Compare("TEM") != 0)
	{
		if (pFrame->bCurrentEA_Status == false)
		{
			AfxMessageBox(" EA system link down, the selected equipment cannot be edited");
			return;
		}
	}

	if (pApp->sTestMode.Compare("TEM") != 0)
	{
		if (IPContentArray.ElementAt(nItem).ope_status != 2 && IPContentArray.ElementAt(nItem).ope_status != 4)
		{
			AfxMessageBox(" The selected equipment cannot be edited, because the ope status is not operational (status code = " + StringUtil::toString(IPContentArray.ElementAt(nItem).ope_status) + ").");
			return;
		}
	}

	CEquipEditCtrlDlg dlg;
	CReportUnSort *pList=&m_ActionPlanList;

	CString strEqt = pList->GetItemText(nItem, EQUIP_LOCATION);
	//CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
	CString strCmd = GetCommandByEqtId(strEqt, nItem);

	CString sTemp = EquipIdParser::GetEaEquipType(strEqt);
	sTemp.MakeUpper();

	for (int i=0; i<m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
	{
		if (sTemp == m_EquipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName)
		{
			dlg.sEqtType = sTemp;
			dlg.sEqtID = strEqt;
			//log.Message("CEls4Dlg::EditEAParam()", "strCmd = " + strCmd);
			CString strCombined = dlg.sEqtType + "|" + strEqt + "|" + "DISP_TXT_MSG" + "~" + RestoreToIWFormat(sTemp, strCmd);
			dlg.DoAction("PPViewEdit", strCombined);
			//log.Message("CEls4Dlg::EditEAParam()", "Send PPViewEdit cmd to ctrl dlg. strCombined = " + strCombined);
			if (dlg.DoModal() == IDOK)
			{
				UpdateEAItem(nItem);
			}
			break;
		}
	}
	log.Message("CEls4Dlg::EditEAParam()", "End");
}

void CEls4Dlg::EditSTParam(int nItem)
{
	if (pFrame->bCurrentST_Status == false)
	{
		AfxMessageBox(" Short Tunnel system link down, the selected equipment cannot be edited");
		return;
	}

	CEquipEditCtrlDlg dlg;
	CReportUnSort *pList=&m_ActionPlanList;

	CString sTemp;
	CString strCombined;
	CString tunnelname;
	CString strEqt = pList->GetItemText(nItem, EQUIP_LOCATION);
	CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
	if (strEqt.Find("_02_")!=-1)					//Zhenbiao added for SGT version
	{
		tunnelname = "SGT";
	}
	else if (strEqt.Find("_01_")!=-1)				//WangDa added for WVT version
	{
		tunnelname = "WVT";
	} else {
		tunnelname = "FCT";
	}

	// if there is '&& ' sub-string in the string, then replace it with '&'
	strCmd = FormatConvert(strCmd, false);
	sTemp = strEqt;
	int iPos = sTemp.Find("_");
	sTemp = tunnelname + sTemp.Left(iPos);				
	sTemp.MakeUpper();

//	sTemp = AbbrevNameMapping(sTemp);
	for (int i=0; i<m_EquipCtrlSubDlg.iTotalEquipmentCtl; i++)
	{
		if (sTemp == m_EquipCtrlSubDlg.stEquipmentCtl[i].sAbbrevName)
		{
				dlg.sEqtType = sTemp;
				dlg.sEqtID = strEqt;
				strCombined = dlg.sEqtType + "|" + strEqt + "|" + RestoreToIWFormatST(sTemp, strCmd);
				dlg.DoAction("PPViewEdit", strCombined);
				if (dlg.DoModal() == IDOK)
				{
					UpdateSTItem(nItem);
				}
				break;
		}
	}
}

void CEls4Dlg::UpdateSTItem(int nItem)
{
	CReportUnSort *pList=&m_ActionPlanList;
	CString sCtrl_type, sEquipType;
	IP_Struct ipStruct;

	int nSize = CEquipCtrlSubDlg::ppCmdList.GetSize();

	if (nSize <= 0) // no elements in the buffer
		return;

	CString strEqtID = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sEqtID;
	CString strCmd = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd;

	int iPos = strEqtID.Find("_");

    sEquipType = "ST_" +strEqtID.Left(iPos);

	switch(pApp->nCurrentWorkMode) {
	case PLATFORM_MODE:
		strCmd = ConvertToIPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  sEquipType,
					  sCtrl_type);

		break;
	case FALLBACK_MODE:
		strCmd = ConvertToAPFormatST(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  sEquipType,
					  sCtrl_type);

		break;
	}

	ipStruct.Plan_ID.Format("%d", GetActiveIPID());
   // ipStruct.Plan_ID = GetActiveIPID();
	ipStruct.req_id = IPContentArray.ElementAt(nItem).req_id;
	ipStruct.Type = sCtrl_type;
	ipStruct.System = "ST";
	ipStruct.Equip_ID = strEqtID;
	ipStruct.Command = strCmd;
	ipStruct.Second_Char = IPContentArray.ElementAt(nItem).Second_Char;
	ipStruct.ope_status  = IPContentArray.ElementAt(nItem).ope_status;
	ipStruct.tagging_status  = IPContentArray.ElementAt(nItem).tagging_status;
	ipStruct.Type = IPContentArray.ElementAt(nItem).Type;
	ipStruct.nAP = IPContentArray.ElementAt(nItem).nAP;

	if ((IPContentArray.ElementAt(nItem).First_Char == 'O') ||(IPContentArray.ElementAt(nItem).First_Char == 'M'))
		ipStruct.First_Char = 'M';
	else
		ipStruct.First_Char = 'N';

	CString sSrc;
	sSrc.Format("%c", ipStruct.First_Char);

	IPContentArray.RemoveAt(nItem);
	IPContentArray.InsertAt(nItem, ipStruct);

	pList->SetItemText(nItem, CMD_PARAM_LOCATION, ipStruct.Command);
	pList->SetItemText(nItem, SOURCE_LOCATION, sSrc);

	CEquipCtrlSubDlg::ppCmdList.RemoveAll();
}

void CEls4Dlg::UpdateEMASItem(int nItem)
{
	CReportUnSort *pList=&m_ActionPlanList;
	CString sCtrl_type;
	IP_Struct ipStruct;

	int nSize = CEquipCtrlSubDlg::ppCmdList.GetSize();

	if (nSize <= 0) // no elements in the buffer
		return;

	CString strEqtID = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sEqtID;
	CString strCmd = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd;

	switch(pApp->nCurrentWorkMode) {
	case PLATFORM_MODE:
		strCmd = ConvertToIPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  strEqtID.Mid(2, 3),
					  sCtrl_type);

		break;
	case FALLBACK_MODE:
		strCmd = ConvertToAPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  strEqtID.Mid(2, 3),
					  sCtrl_type);

		break;
	}

	ipStruct.Plan_ID.Format("%d", GetActiveIPID());
	ipStruct.req_id = IPContentArray.ElementAt(nItem).req_id;
	ipStruct.Type = sCtrl_type;
	ipStruct.System = "EM";
	ipStruct.Equip_ID = strEqtID;
	ipStruct.Command = strCmd;
	ipStruct.Second_Char = IPContentArray.ElementAt(nItem).Second_Char;
	ipStruct.ope_status  = IPContentArray.ElementAt(nItem).ope_status;
	ipStruct.tagging_status  = IPContentArray.ElementAt(nItem).tagging_status;
	ipStruct.Type = IPContentArray.ElementAt(nItem).Type;
	ipStruct.nAP = IPContentArray.ElementAt(nItem).nAP;

	if ((IPContentArray.ElementAt(nItem).First_Char == 'O') ||(IPContentArray.ElementAt(nItem).First_Char == 'M'))
		ipStruct.First_Char = 'M';
	else
		ipStruct.First_Char = 'N';

	CString sSrc;
	sSrc.Format("%c", ipStruct.First_Char);

	IPContentArray.RemoveAt(nItem);
	IPContentArray.InsertAt(nItem, ipStruct);

	pList->SetItemText(nItem, CMD_PARAM_LOCATION, ipStruct.Command);
	pList->SetItemText(nItem, SOURCE_LOCATION, sSrc);

	CEquipCtrlSubDlg::ppCmdList.RemoveAll();
}

void CEls4Dlg::UpdateEAItem(int nItem)
{
	CReportUnSort *pList=&m_ActionPlanList;
	CString sCtrl_type;
	IP_Struct ipStruct;

	int nSize = CEquipCtrlSubDlg::ppCmdList.GetSize();

	if (nSize <= 0) // no elements in the buffer
		return;

	CString strEqtID = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sEqtID;
	CString strCmd = CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd;
	//log.Message("CEls4Dlg::UpdateEAItem()", "strCmd = " + strCmd);

	switch(pApp->nCurrentWorkMode) {
	case PLATFORM_MODE:
		strCmd = ConvertToIPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  EquipIdParser::GetEaEquipType(strEqtID),
					  sCtrl_type);

		break;
	case FALLBACK_MODE:
		strCmd = ConvertToAPFormat(CEquipCtrlSubDlg::ppCmdList.ElementAt(0).sCmd,
					  EquipIdParser::GetEaEquipType(strEqtID),
					  sCtrl_type);

		break;
	}

	ipStruct.Plan_ID.Format("%d", GetActiveIPID());
	ipStruct.req_id = IPContentArray.ElementAt(nItem).req_id;
	ipStruct.Type = sCtrl_type;
	ipStruct.System = "EA";
	ipStruct.Equip_ID = strEqtID;
	ipStruct.Command = strCmd;
	ipStruct.Second_Char = IPContentArray.ElementAt(nItem).Second_Char;
	ipStruct.ope_status  = IPContentArray.ElementAt(nItem).ope_status;
	ipStruct.tagging_status  = IPContentArray.ElementAt(nItem).tagging_status;
	ipStruct.Type = IPContentArray.ElementAt(nItem).Type;
	ipStruct.nAP = IPContentArray.ElementAt(nItem).nAP;

	//If not new (original or modified)-> modified
	if ((IPContentArray.ElementAt(nItem).First_Char == 'O')
			||(IPContentArray.ElementAt(nItem).First_Char == 'M'))
		ipStruct.First_Char = 'M';
	else
		ipStruct.First_Char = 'N';

	CString sSrc;
	sSrc.Format("%c", ipStruct.First_Char);

	IPContentArray.RemoveAt(nItem);
	IPContentArray.InsertAt(nItem, ipStruct);

	//log.Message("CEls4Dlg::UpdateEAItem()", "ipStruct.Command = " + ipStruct.Command);
	pList->SetItemText(nItem, CMD_PARAM_LOCATION, ConvertToReadableFormat(ipStruct.Command));
	pList->SetItemText(nItem, SOURCE_LOCATION, sSrc);

	CEquipCtrlSubDlg::ppCmdList.RemoveAll();
}

void CEls4Dlg::EditGLIDEParam(int nItem)
{
	if (pFrame->bCurrentGlide_Status == false)
	{
		AfxMessageBox(" GLIDE system link down, the selected equipment cannot be edited");
		return;
	}

	CJunctionCtrlDlg	junctionCtrlDlg;
	CReportUnSort *pList=&m_ActionPlanList;

	int nSize = IPContentArray.GetSize();
	pApp->m_PPCmdDetail.SetSize(nSize);

	CString sIndex;

	sIndex.Format("%d", nItem);

	// Convert the local buffer to the Globe buffer, cater for the Junction Control
	for (int i=0; i<nSize; i++)
	{
		pApp->m_PPCmdDetail.ElementAt(i).Cmd_String = IPContentArray.ElementAt(i).Command;
		pApp->m_PPCmdDetail.ElementAt(i).Ctrl_Type = IPContentArray.ElementAt(i).Type;
		pApp->m_PPCmdDetail.ElementAt(i).Eqt_SiteID = IPContentArray.ElementAt(i).Equip_ID;
		pApp->m_PPCmdDetail.ElementAt(i).Sys_ID = IPContentArray.ElementAt(i).System;
	}

	CString pre_string = pApp->m_PPCmdDetail.ElementAt(nItem).Cmd_String;

	junctionCtrlDlg.DoAction("IPViewEdit", sIndex);
	if (junctionCtrlDlg.DoModal() == IDOK) {
		IP_Struct ipStruct;
		ipStruct.System = "GL";
		ipStruct.Type = pApp->m_PPCmdDetail.ElementAt(nItem).Ctrl_Type;
		ipStruct.Equip_ID = pApp->m_PPCmdDetail.ElementAt(nItem).Eqt_SiteID;
		ipStruct.Command = pApp->m_PPCmdDetail.ElementAt(nItem).Cmd_String;

		ipStruct.Command.Replace(",", "|"); // Glide command after view/edit, shall separated by pipe bar.

		ipStruct.First_Char = IPContentArray.ElementAt(nItem).First_Char;
		ipStruct.Second_Char = IPContentArray.ElementAt(nItem).Second_Char;
		ipStruct.Plan_ID = IPContentArray.ElementAt(nItem).Plan_ID;

		if (pre_string != ipStruct.Command)
		{
			if ((IPContentArray.ElementAt(nItem).First_Char == 'O') ||(IPContentArray.ElementAt(nItem).First_Char == 'M'))
				ipStruct.First_Char = 'M';
			else
				ipStruct.First_Char = 'N';
		}

		IPContentArray.RemoveAt(nItem);
		IPContentArray.InsertAt(nItem, ipStruct);

		CString sSrc;
		sSrc.Format("%c", ipStruct.First_Char);

		pList->SetItemText(nItem, CTL_TYPE_LOCATION, ipStruct.Type);
		pList->SetItemText(nItem, CMD_PARAM_LOCATION, ipStruct.Command);
		pList->SetItemText(nItem, SOURCE_LOCATION, sSrc);

		pApp->m_PPCmdDetail.RemoveAll();
		}
}

void CEls4Dlg::FillIPBuffer(long ip_id)
{
	CReportUnSort *pList=&m_ActionPlanList;
	pList->SetRedraw(FALSE);

	int nIndex(0);

	PPCommandStruct m_IPCmdString;

	for (int i=0; i<pApp->pIRHandling->tempIPBuffer.GetSize(); i++)
	{
		m_IPCmdString.Plan_ID = ip_id;
		m_IPCmdString.Cmd_ID = pApp->pIRHandling->tempIPBuffer.ElementAt(i).cmd_id;
		m_IPCmdString.Sys_ID = pApp->pIRHandling->tempIPBuffer.ElementAt(i).sys_id;
		m_IPCmdString.Ctrl_Type =  pApp->pIRHandling->tempIPBuffer.ElementAt(i).eqt_ctrl_type;
		m_IPCmdString.Eqt_SiteID = pApp->pIRHandling->tempIPBuffer.ElementAt(i).eqt_site_id;
		m_IPCmdString.Cmd_String = pApp->pIRHandling->tempIPBuffer.ElementAt(i).cmd_parameter_list;
		m_IPCmdString.ope_status = atoi(pApp->pIRHandling->tempIPBuffer.ElementAt(i).eqt_ope_status);
		m_IPCmdString.tagging =  atoi(pApp->pIRHandling->tempIPBuffer.ElementAt(i).eqt_tagging_status);
		m_IPCmdString.cmd_status = pApp->pIRHandling->tempIPBuffer.ElementAt(i).cmd_status;
		m_IPCmdString.First_Char = pApp->pIRHandling->tempIPBuffer.ElementAt(i).cmd_status.GetAt(0);
		m_IPCmdString.Second_Char = pApp->pIRHandling->tempIPBuffer.ElementAt(i).cmd_status.GetAt(1);

		m_IPCmdString.ack = pApp->pIRHandling->tempIPBuffer.ElementAt(i).ack;
		// Wite to log
		WriteToLog(_T("CEls4Dlg::FillIPBuffer"), m_IPCmdString);

		// Add the incoming IP to the local buffer
		nIndex = IPContentArray.GetSize();
		AddToLocalBuffer(m_IPCmdString, nIndex);
	}

	pList->SetRedraw(TRUE);
	pList->Invalidate(FALSE);
	pList->UpdateWindow();
	m_TabCtl.SetRedraw(TRUE);
	m_ActionPlanList.SetRedraw(TRUE);
}

bool CEls4Dlg::FillIPContents(long ip_id, CIRHandling::CCM_structIPCmd ip_cmd)
{
	// step 2, fill in the new IP
	CReportUnSort *pList=&m_ActionPlanList;
	CString sMsg_m_IPCmdString, sMsg_ip_cmd;
	PPCommandStruct m_IPCmdString;

	UpdateData(FALSE);

	int nIndex = IPContentArray.GetSize();

	try {
		m_IPCmdString.Plan_ID = ip_id;
		m_IPCmdString.Cmd_ID = ip_cmd.cmd_id;
		m_IPCmdString.Sys_ID = ip_cmd.sys_id;
		m_IPCmdString.Ctrl_Type =  ip_cmd.eqt_ctrl_type;
		m_IPCmdString.Eqt_SiteID = ip_cmd.eqt_site_id;
		m_IPCmdString.Cmd_String = ip_cmd.cmd_parameter_list;
		m_IPCmdString.ope_status = atoi(ip_cmd.eqt_ope_status);
		m_IPCmdString.tagging =  atoi(ip_cmd.eqt_tagging_status);
		m_IPCmdString.cmd_status = ip_cmd.cmd_status;
		m_IPCmdString.First_Char = ip_cmd.cmd_status.GetAt(0);
		m_IPCmdString.Second_Char = ip_cmd.cmd_status.GetAt(1);
		m_IPCmdString.ack = ip_cmd.ack;
	}
	catch(...) {
    log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents"), "Exception occurred");

	sMsg_ip_cmd.Format(" nIndex : %d, Plan ID: %d, Cmd ID: %d, Sys ID: %s, Ctrl Type: %s, Eqt SiteID: %s, Cmd String: %s Ope Status: %s, Tagging: %s, Cmd Status: %s, First Char: %c, Second Char: %c, Ack: %d",
				nIndex,
		        ip_id,
				ip_cmd.cmd_id,
				ip_cmd.sys_id,
				ip_cmd.eqt_ctrl_type,
				ip_cmd.eqt_site_id,
				ip_cmd.cmd_parameter_list,
				ip_cmd.eqt_ope_status,
				ip_cmd.eqt_tagging_status,
				ip_cmd.cmd_status,
				ip_cmd.cmd_status.GetAt(0),
				ip_cmd.cmd_status.GetAt(1),
				m_IPCmdString.ack
				);

	log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.ip_cmd:"), sMsg_ip_cmd);

	sMsg_m_IPCmdString.Format(" nIndex : %d, Plan ID: %d, Cmd ID: %d, Sys ID: %s, Ctrl Type: %s, Eqt SiteID: %s, Cmd String: %s Ope Status: %d, Tagging: %d, Cmd Status: %s, First Char: %c, Second Char: %c, Ack: %d",
				nIndex,
		        m_IPCmdString.Plan_ID,
				m_IPCmdString.Cmd_ID,
				m_IPCmdString.Sys_ID,
				m_IPCmdString.Ctrl_Type,
				m_IPCmdString.Eqt_SiteID,
				m_IPCmdString.Cmd_String,
				m_IPCmdString.ope_status,
				m_IPCmdString.tagging,
				m_IPCmdString.cmd_status,
				m_IPCmdString.First_Char,
				m_IPCmdString.Second_Char,
				m_IPCmdString.ack
				);

	  log.InsertIPLog(_T("Exception|CEls4Dlg::FillIPContents.m_IPCmdString: "), sMsg_m_IPCmdString);
	  return false ;
	}
	WriteToLog(_T("CEls4Dlg::FillIPContents"), m_IPCmdString);

	// Add the incoming IP to the local buffer
	AddToLocalBuffer(m_IPCmdString, nIndex);
	Invalidate(FALSE);

	return true;
}

void CEls4Dlg::FillAPContents(long ap_id, CIRHandling::CCM_structAPCmd ap_cmd)
{
	// step 2, fill in the new AP
	CReportUnSort *pList=&m_ActionPlanList;

	int nIndex = IPContentArray.GetSize();

	PPCommandStruct m_IPCmdString;

	m_IPCmdString.nAP     = ap_cmd.nAP;
	m_IPCmdString.Plan_ID = ap_id;
	m_IPCmdString.sCmd_ID = ap_cmd.cmd_id;
	m_IPCmdString.req_id  = ap_cmd.req_id;
	m_IPCmdString.Sys_ID = ap_cmd.sys_id;
	m_IPCmdString.Ctrl_Type =  ap_cmd.eqt_ctrl_type;
	m_IPCmdString.Eqt_SiteID = ap_cmd.eqt_site_id;
	m_IPCmdString.Cmd_String = ap_cmd.cmd_parameter_list;
	m_IPCmdString.ope_status = atoi(ap_cmd.eqt_ope_status);
	m_IPCmdString.tagging =  atoi(ap_cmd.eqt_tagging_status);
	m_IPCmdString.cmd_status = ap_cmd.cmd_status;
	m_IPCmdString.First_Char = ap_cmd.cmd_status.GetAt(0);
	m_IPCmdString.Second_Char = ap_cmd.cmd_status.GetAt(1);

	// Write to log
	WriteToLog(_T("CEls4Dlg::FillAPContents"), m_IPCmdString);

	AddToLocalBuffer(m_IPCmdString, nIndex);

	Invalidate(FALSE);
}

void CEls4Dlg::DisablePreIP()
{
	// step 1, disable the previous IP
	CReportUnSort *pList=&m_ActionPlanList;
	BOOL bState(FALSE);
	int nSize = pList->GetItemCount();

	// Reset the EMAS and GLIDE Combo box
	m_cEComb.SetCurSel(-1);
	m_cGComb.SetCurSel(-1);

	m_cITSComb.SetCurSel(-1);

	// Get the first Item's IP ID
	IPContentArray.RemoveAll();

	for (int i=0; i<nSize; i++)
	{
		pList->EnableItem(i, FALSE);
	}
}

void CEls4Dlg::ImplementIP()
{
	CIRHandling *pIRHandling = pApp->pIRHandling;
	long ip_id;

	log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), _T("start"));
	try
	{
		long ir_id = pElsView->GetIRID();
		CIRHandling::CCM_structIPCmd ip_cmd;
		CString sMsg;
		int nSize = IPContentArray.GetSize();

		CString SGT_Type = "_02_";
		CString ignoredID = "";

		// this condition is added avoid the crash of the CCM
		if( nSize == 0)
		{
			log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), _T("the size of IPContentArray is zero"));
			log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), _T("end"));
			return;
		}

		pIRHandling->active_ip_list.RemoveAll();

		// clear the active IP ack field
		log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), "clear active IP ack.");
		ClearActiveIPAck(IPContentArray.ElementAt(0).Plan_ID);

		for (int i=0; i<nSize; i++)
		{
			//if (IPContentArray.ElementAt(i).Equip_ID.Find(SGT_Type)== -1) {
				log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), "IR handling assignment start. " + StringUtil::toString(i));
				sMsg = _T("");

				ip_id = atol(IPContentArray.ElementAt(i).Plan_ID);
				ip_cmd.sys_id = IPContentArray.ElementAt(i).System;
				ip_cmd.cmd_id = i+1;
				ip_cmd.eqt_site_id = IPContentArray.ElementAt(i).Equip_ID;
				ip_cmd.eqt_ctrl_type = IPContentArray.ElementAt(i).Type;
				ip_cmd.cmd_parameter_list = IPContentArray.ElementAt(i).Command;
				IPContentArray.ElementAt(i).Second_Char  = GetSecondCharacter(i);
				ip_cmd.Second_Char = IPContentArray.ElementAt(i).Second_Char;
				ip_cmd.cmd_status.Format("%c%c", IPContentArray.ElementAt(i).First_Char, ip_cmd.Second_Char);
				ip_cmd.eqt_ope_status.Format("%d", IPContentArray.ElementAt(i).ope_status);

				ip_cmd.ack = -1; // persistency
				log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), "IR handling assignment completed. " + StringUtil::toString(i));

				sMsg.Format("ip id: %d, sys id: %s cmd id: %d, equip site id: %s, cmd ctrl type: %s, cmd param list: %s, cmd status: %s, eqt ope status: %s\n",
					ip_id,
					ip_cmd.sys_id,
					ip_cmd.cmd_id,
					ip_cmd.eqt_site_id,
					ip_cmd.eqt_ctrl_type,
					ip_cmd.cmd_parameter_list,
					ip_cmd.cmd_status,
					ip_cmd.eqt_ope_status
					);

				log.InsertIPLog(_T("sent to OIE--->"), sMsg);

				pIRHandling->active_ip_list.Add(ip_cmd);
// 			} else {
// 				ignoredID += IPContentArray.ElementAt(i).Equip_ID;
// 				ignoredID += ";";
// 
// 			}
		}

// 		if (ignoredID.CompareNoCase("") != 0) {
// 			log.InsertIPLog(_T("Ignore user sending SGT IP:"), ignoredID);
// 			AfxMessageBox("SGT Control Rejected: " + ignoredID);
// 		}

		int nIPSize = pIRHandling->active_ip_list.GetSize();

		if (nIPSize <=0)
			return;

		nIPCount = 0;
		pIRHandling->Activate_IP(ir_id, ip_id);
	}

	catch(...)
	{
		log.InsertExceptionError(_T("CEls4Dlg::ImplementIP()"), _T("failed"));
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Implement IP failed!";
		Dlg.m_sTitle = "Implement IP";
		Dlg.DoModal();
	}

	log.InsertIPLog(_T("CEls4Dlg::ImplementIP"), _T("end"));
}

void CEls4Dlg::SetActiveIPID(long ip_id)
{
	lActive_Plan_ID = ip_id;
}

long CEls4Dlg::GetActiveIPID()
{
	return lActive_Plan_ID;
}

void CEls4Dlg::SetAPID1(long ap_id)
{
	lAP_ID1 = ap_id;
}

void CEls4Dlg::SetAPID2(long ap_id)
{
	lAP_ID2 = ap_id;
}

long CEls4Dlg::GetAPID1()
{
	return lAP_ID1;
}

long CEls4Dlg::GetAPID2()
{
	return lAP_ID2;
}

void CEls4Dlg::SetInitComboStatus(int index, int nSubItem, CString cmd_status, COLORREF bCurColor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nRes = DecodeCMDStatus(cmd_status);

	CString sAction, sLog;

	try{
		if (nRes <3)
		{
			SetActionStatus(index, nRes);
			return;
		}

		switch(pApp->nCurrentWorkMode)
		{
			case PLATFORM_MODE:
				sAction = _T("No Action");
				break;
			case FALLBACK_MODE:
				sAction = _T("Reject");
				break;
		}

		/////////// open marked code for unavailable case color showing 01/11/2005
		if (nRes == 3 )
		{
			bCurColor = EQUIPMENT_DOWN_COLOR;
		}


		//highlight in red for "OL"
		if (nRes == 4)
		{
			bCurColor = SYSTEM_DOWN_COLOR;
		}

		//highlight in pink for "OT"
		if (nRes == 5)
		{
			bCurColor = EQUIPMENT_ALARM_COLOR;
		}
		   
		/*
		 *
		 if (ope_status == 2)
		 {
		 bCurColor = NORMAL_COLOR;
		 }

		 else
		 {
		 bCurColor = EQ UIPMENT_DOWN_COLOR;
		 }

*/
		pList->SetItemText(index, nSubItem, sAction);
		pList->SetItemColor(index, bCurColor);//, BACKGROUND_COLOR);
	}
 catch(...)
			{
		log.InsertIPLog(_T("Exception|CEls4Dlg::SetInitComboStatus"), "Exception occurred");

		sLog.Format(" Index : %d, Size: %d, str: %s",
				index,
                nSubItem,
				cmd_status);

		log.InsertIPLog(_T("Exception|CEls4Dlg::SetInitComboStatus: "), sLog);
			}
}

int CEls4Dlg::DecodeCMDStatus(CString cmd_status)
{
	cmd_status.TrimLeft();
	cmd_status.TrimRight();

	char Action = cmd_status.GetAt(1);

	int nVal(-1);
	switch(Action)
	{
		case 'A':
		case 'a':
			nVal = 0;
			break;
		case 'R':
		case 'r':
			nVal = 1;
			break;
		case 'D':
		case 'd':
			nVal = 2;
			break;
		case 'U':
		case 'u':
			nVal = 3;
			break;
		case 'L':
		case 'l':
			nVal = 4;
			break;
		case 'T':
		case 't':
			nVal = 5;
			break;
		default:
			nVal = -1;
			break;
	}
	return nVal;
}

void CEls4Dlg::ScanActiveIP()
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	for (int i=0; i<nSize; i++)
	{
		if (pList->GetEnabled(i) == TRUE)
		{
		}
	}
}

char CEls4Dlg::GetSecondCharacter(int i)
{
	CReportUnSort *pList=&m_ActionPlanList;
	CString sAction = pList->GetItemText(i, ACTION_LOCATION);

	char sec_char;

	if (sAction.CompareNoCase("Accept") == 0)
		sec_char = 'A';
	if (sAction.CompareNoCase("Reject") == 0)
		sec_char = 'R';
	if (sAction.CompareNoCase("Duplicate") == 0)
		sec_char = 'D';
	if (sAction.CompareNoCase("No Action") == 0)
		sec_char = 'D';

	return sec_char;
}

CString CEls4Dlg::ConvertToIPFormat(CString sCmd_Str, CString sEqt_Type,
		CString &sCtrl_Type)
{
	log.TraceFormat("CEls4Dlg::ConvertToIPFormat", "start. EqtType - [%s], CmdString - [%s]", sEqt_Type, sCmd_Str);
	CString sRet;
	int nPos(-1), iCtrlTypeIndex(-1);

	if (sEqt_Type.CompareNoCase("VMS") == 0 )
	{
		sCtrl_Type  = _T("TID");

		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-4);
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		return sRet;
	}

	if (sEqt_Type.CompareNoCase("TED") == 0 )
	{
		sCtrl_Type  = _T("TED");
		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-4);
		return sRet;
	}

	if (sEqt_Type.CompareNoCase("TMD") == 0 )
	{
		sCtrl_Type  = _T("TMD");

		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-4);
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		return sRet;
	}

	if (sEqt_Type.CompareNoCase("TTD") == 0 )
	{
		sCtrl_Type  =  _T("TTD");

		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-4);
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		return sRet;
	}

	if(sEqt_Type.CompareNoCase("ASI") == 0)
	{
		sCtrl_Type  = _T("TSD");

		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-3);
		nPos = sRet.Find(',');
		sRet.SetAt(nPos, '|');
		nPos = sRet.ReverseFind('|');
		sRet = sRet.Left(nPos);
		return sRet;
	}

	if(sEqt_Type.CompareNoCase("LUS") == 0)
	{
		sCtrl_Type = _T("LUS");

		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-3);
		nPos = sRet.Find('|');
		sRet = sRet.Left(nPos);
		return sRet;
	}

	 if (sEqt_Type.CompareNoCase("ST_TMD") == 0 )
	{
		sCtrl_Type  = _T("TMD");

          iCtrlTypeIndex = sCmd_Str.Find('~');

		  //if (iCtrlTypeIndex !=-1) CtrlString.szCtrlType = sCmd_Str.Left(iCtrlTypeIndex);

		  sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);

		return sRet;
	}

	 if (sEqt_Type.CompareNoCase("ST_EVMS") == 0 )					//WangDa added for WVT version
	 {
		 sCtrl_Type  = _T("EVMS");
		 
		 iCtrlTypeIndex = sCmd_Str.Find('~');
		 
		 //if (iCtrlTypeIndex !=-1) CtrlString.szCtrlType = sCmd_Str.Left(iCtrlTypeIndex);
		 
		 sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);
		 
		 return sRet;
	}

	 if (sEqt_Type.CompareNoCase("ST_AVMS") == 0 )
	{
		sCtrl_Type  = _T("AVMS");

		 iCtrlTypeIndex = sCmd_Str.Find('~');
		  sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);
		return sRet;
	}

	 if (sEqt_Type.CompareNoCase("ST_LUS") == 0 )
	 {
		 sCtrl_Type  = _T("LUS");

		 iCtrlTypeIndex = sCmd_Str.Find('~');
		 sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);
		 return sRet;
	 }


	 if ((sEqt_Type.CompareNoCase("RVMS") == 0) || (sEqt_Type.CompareNoCase("CVMS") == 0))
	 {
		 sCtrl_Type  = sEqt_Type;
		 sCtrl_Type.MakeUpper();
		 sRet = ConvertToIPFormatEA(sCmd_Str, sEqt_Type);
		 return sRet;
	 }

	 if(sEqt_Type.CompareNoCase("TIP") == 0
		 || sEqt_Type.CompareNoCase("TEP") == 0
		 || sEqt_Type.CompareNoCase("TTP") == 0
		 || sEqt_Type.CompareNoCase("TSP") == 0)
	 {
		 sCtrl_Type  = sEqt_Type;
		 sCtrl_Type.MakeUpper();
		 sRet = ConvertToIPFormatEMAS(sCmd_Str, sEqt_Type);
		 return sRet;
	 }
	 
	 log.WarningFormat("CEls4Dlg::ConvertToIPFormat", "Unhandled equipment type - [%s]", sEqt_Type);
	 return sRet;
}

CString CEls4Dlg::ConvertToIPFormatEA(CString sCmd_Str, CString sEqt_Type)
{
	log.MessageFormat("CEls4Dlg::ConvertToIPFormatEA()", "start. EqtType - [%s], CmdString - [%s]", sEqt_Type, sCmd_Str);

	CString sRet;
	int nPos = sCmd_Str.Find(vms::getTokenDelimiter());
	CString cmdValue = sCmd_Str.Mid(nPos+1);

	//Skip display mode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString displayMode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Display Mode","Equipment"+sEqt_Type,displayMode);

	//Skip toggle mode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString toggleMode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Toggle Mode","Equipment"+sEqt_Type,toggleMode);

	//Extract flash code
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString flashCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Flash Code","Equipment"+sEqt_Type,flashCode);

	//Extract templateId
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString templateId = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Template ID","Equipment"+sEqt_Type,templateId);

	//Extract picCode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString picCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Pic ID","Equipment"+sEqt_Type,picCode);

	//Extract colorCode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString colorCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.InsertLog("ForDecodingCommand-Color Code","Equipment"+sEqt_Type,colorCode);

	//Extract text
	CString text = cmdValue;
	log.InsertLog("ForDecodingCommand-Text","Equipment"+sEqt_Type,text);

	//Construct command in IP format
	CString tokenDelim(vms::getTokenDelimiter());
	sRet = displayMode + tokenDelim + toggleMode + tokenDelim +  templateId + tokenDelim + picCode + tokenDelim + flashCode + tokenDelim + colorCode + tokenDelim + text;	return sRet;

	log.MessageFormat("CEls4Dlg::ConvertToIPFormatEA()", "end. Result - [%s]", sRet);
	return sRet;
}

CString CEls4Dlg::ConvertToIPFormatEMAS(CString sCmd_Str, CString sEqt_Type)
{
	log.MessageFormat("CEls4Dlg::ConvertToIPFormatEMAS()", "start. EqtType - [%s], CmdString - [%s]", sEqt_Type, sCmd_Str);

	CString sRet;
	int nPos;
	CString ctrlType = sCmd_Str.Left(3); // Message control: CDD, Dimming level: CDL
	CString cmdValue = sCmd_Str.Right(sCmd_Str.GetLength()-3);

	//Skip display mode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString displayMode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Display Mode - [%s]", displayMode);

	//Skip toggle mode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString toggleMode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Toggle Mode - [%s]", toggleMode);

	//Extract message priority
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString msgPriorityCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Message Priority - [%s]", msgPriorityCode);

	//Extract flash code
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString flashCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Flash Code - [%s]", flashCode);

	//Extract templateId
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString templateId = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Template ID - [%s]", templateId);

	//Extract toggle duration
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString toggleDurationId = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Toggle duration - [%s]", toggleDurationId);

	//Extract picCode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString picCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Pic ID - [%s]", picCode);

	//Extract colorCode
	nPos = cmdValue.Find(vms::getTokenDelimiter());
	CString colorCode = cmdValue.Left(nPos);
	cmdValue = cmdValue.Right(cmdValue.GetLength()-nPos-1);
	log.TraceFormat("ForDecodingCommand", "Color Code - [%s]", colorCode);

	//Extract text
	CString text = cmdValue;
	log.TraceFormat("ForDecodingCommand", "Text - [%s]", text);

	//Construct command in IP format
	CStringArray tokenList;
	tokenList.Add(displayMode);
	tokenList.Add(toggleMode);
	tokenList.Add(msgPriorityCode);
	tokenList.Add(flashCode);
	tokenList.Add(templateId);
	tokenList.Add(toggleDurationId);
	tokenList.Add(picCode);
	tokenList.Add(colorCode);
	tokenList.Add(text);
	StringUtil::Join(sRet, vms::getTokenDelimiter(), tokenList);

	log.MessageFormat("CEls4Dlg::ConvertToIPFormatEMAS()", "end. Result - [%s]", sRet);
	return sRet;
}

CString CEls4Dlg::ConvertToAPFormatST(CString sCmd_Str, CString sEqt_Type, CString &sCtrl_Type)
{
	CString sRet;

	int nPos(-1), iCtrlTypeIndex(-1);

	if(sEqt_Type.CompareNoCase("ST_LUS") == 0 || sEqt_Type.CompareNoCase("LUS") == 0 )
	{
		iCtrlTypeIndex = sCmd_Str.Find('~');
		sCtrl_Type = sCmd_Str.Left(iCtrlTypeIndex);
		sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);
		return sRet;
	}

	if (sEqt_Type.CompareNoCase("ST_TMD") == 0 ||sEqt_Type.CompareNoCase("TMD") == 0 )
	{
		iCtrlTypeIndex = sCmd_Str.Find('~');
		sCtrl_Type = sCmd_Str.Left(iCtrlTypeIndex);
		sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);

		return sRet;
	}

	if (sEqt_Type.CompareNoCase("ST_EVMS") == 0 ||sEqt_Type.CompareNoCase("EVMS") == 0 )				//WangDa created for WVT version
	{
		iCtrlTypeIndex = sCmd_Str.Find('~');
		sCtrl_Type = sCmd_Str.Left(iCtrlTypeIndex);
		sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);

		return sRet;
	}

	if (sEqt_Type.CompareNoCase("ST_AVMS") == 0 || sEqt_Type.CompareNoCase("AVMS") == 0 )
	{
		iCtrlTypeIndex = sCmd_Str.Find('~');
		sCtrl_Type = sCmd_Str.Left(iCtrlTypeIndex);
		sRet = sCmd_Str.Mid(iCtrlTypeIndex+1);
		return sRet;
	}

	return sRet;
}

CString CEls4Dlg::ConvertToAPFormat(CString sCmd_Str, CString sEqt_Type, CString &sCtrl_Type)
{
	CString sRet;
	int nPos(-1);

	if(sEqt_Type.CompareNoCase("LUS") == 0)
	{
		sCtrl_Type = sCmd_Str.Left(3);
		sRet.Format("%c", sCmd_Str.GetAt(3));
	}
	else
	{
		sCtrl_Type = sCmd_Str.Mid(1, 3);
		sRet = sCmd_Str.Right(sCmd_Str.GetLength()-4);
	}

	return sRet;
}

CString CEls4Dlg::RestoreToIWFormat(CString sEqt_Type, CString sCmd)
{
	log.TraceFormat("CEls4Dlg::RestoreToIWFormat", "Type - [%s], Cmd - [%s]", sEqt_Type, sCmd);
	CString sRetored;
	int nPos(-1);

	// version 6.26
	if (sEqt_Type.CompareNoCase("TID") == 0 || sEqt_Type.CompareNoCase("VMS") == 0)
	{
		sRetored = _T("cdd")+sCmd;
		nPos = sRetored.Find('|');
		sRetored.SetAt(nPos, ',');
		nPos = sRetored.Find('|');
		sRetored.SetAt(nPos, ',');

		CFunctionControl funcCtrl;
		/*if (funcCtrl.IsFunctionValid("DEV_DEBUG"))				//WangDa removed for WVT version
		{
			AfxMessageBox("Eqt type = " + sEqt_Type + "\ncmd = " + sCmd + "\nrestored = " + sRetored);
		}*/
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("TED") == 0)
	{
		sRetored = _T("cdd")+sCmd;
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("TSD") == 0)
	{
		sRetored = _T("cdd")+sCmd;
		int nPos = sRetored.ReverseFind('|');
		sRetored.SetAt(nPos, ',');
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("TMD") == 0)
	{
		sRetored = _T("cdd")+sCmd;
		nPos = sRetored.Find('|');
		sRetored.SetAt(nPos, ',');
		nPos = sRetored.Find('|');
		sRetored.SetAt(nPos, ',');

		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("TTD") == 0)
	{
		sRetored = _T("cdl")+sCmd;
		nPos = sRetored.Find('|');
		sRetored.SetAt(nPos, ',');

		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("TIP") == 0
		|| sEqt_Type.CompareNoCase("TEP") == 0
		|| sEqt_Type.CompareNoCase("TTP") == 0
		|| sEqt_Type.CompareNoCase("TSP") == 0
		|| sEqt_Type.CompareNoCase("TIC") == 0)
	{
		sRetored = _T("cdd~")+sCmd;
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("LUS") == 0)
	{
		sRetored = _T("cdd")+sCmd;
		return sRetored;
	}

	if ((sEqt_Type == "RVMS") || (sEqt_Type == "CVMS"))
	{
		//Retrieve display mode
		int nPos = sCmd.Find(vms::getTokenDelimiter());
		CString displayMode = sCmd.Left(nPos);
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve toggle mode
		nPos = sCmd.Find(vms::getTokenDelimiter());
		CString toggleMode = sCmd.Left(nPos);
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve templateId
		nPos = sCmd.Find(vms::getTokenDelimiter());
		CString templateId = sCmd.Left(nPos);
		if (templateId == "null")
			templateId = "3";
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve picCode
		nPos = sCmd.Find(vms::getTokenDelimiter());
		CString picCode = sCmd.Left(nPos);
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve flashCode
		nPos = sCmd.Find(vms::getTokenDelimiter());
		CString flashCode = sCmd.Left(nPos);
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve colorCode
		nPos = sCmd.Find(vms::getTokenDelimiter());
		CString colorCode = sCmd.Left(nPos);
		sCmd = sCmd.Right(sCmd.GetLength()-nPos-1);

		//Retrieve text
		CString text = sCmd;

		CString tokenDelim(vms::getTokenDelimiter());
		return displayMode + tokenDelim + toggleMode
			+ tokenDelim + flashCode + tokenDelim + templateId +
			tokenDelim + picCode + tokenDelim + colorCode +
			tokenDelim + text;
	}

	return _T("");
}

CString CEls4Dlg::RestoreToIWFormatST(CString sEqt_Type,
	   	CString sCmd)
{
	CString sRetored;
	int nPos(-1);

	if (sEqt_Type.CompareNoCase("FCTAVMS") == 0
		||sEqt_Type.CompareNoCase("WVTAVMS") == 0
		||sEqt_Type.CompareNoCase("WVTEVMS") == 0
		||sEqt_Type.CompareNoCase("STAVMS") == 0
		||sEqt_Type.CompareNoCase("SGTAVMS") ==0
		||sEqt_Type.CompareNoCase("SGTEVMS") ==0) //Zhenbiao added for SGT version
	{
		sRetored = _T("DISP_AH_MSG~")+sCmd;
	//	nPos = sRetored.Find('|');
	//	sRetored.SetAt(nPos, ', ');
	//	nPos = sRetored.Find('|');
	//	sRetored.SetAt(nPos, ', ');

		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("FCTTMD") == 0
		||sEqt_Type.CompareNoCase("STTMD") == 0)
	{
		sRetored = _T("DISP_AH_MSG~")+sCmd;
	//	nPos = sRetored.Find('|');
	//	sRetored.SetAt(nPos, ', ');
	//	nPos = sRetored.Find('|');
	//	sRetored.SetAt(nPos, ', ');

		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("FCTLUS") == 0)
	{
		sRetored = _T("DISP_ASP~") + sCmd;
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("WVTLUS") == 0)			//WangDa added for WVT version
	{
		sRetored = _T("DISP_ASP~") + sCmd;
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("SGTLUS") == 0)			//Zhenbiao added for SGT version
	{
		sRetored = _T("DISP_ASP~") + sCmd;
		return sRetored;
	}

	if (sEqt_Type.CompareNoCase("STLUS") == 0)			//WangDa added for WVT version
	{
		sRetored = _T("DISP_ASP~") + sCmd;
		return sRetored;
	}

	return _T("");
}

CString CEls4Dlg::ConvertToReadableFormat(CString eaTemCmd)
{
	//Retrieve display mode
	int nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString displayMode = eaTemCmd.Left(nPos);
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve toggle mode
	nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString toggleMode = eaTemCmd.Left(nPos);
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve templateId
	nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString templateId = eaTemCmd.Left(nPos);
	if (templateId == "null")
		templateId = "3";
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve picCode
	nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString picCode = eaTemCmd.Left(nPos);
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve flashCode
	nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString flashCode = eaTemCmd.Left(nPos);
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve colorCode
	nPos = eaTemCmd.Find(vms::getTokenDelimiter());
	CString colorCode = eaTemCmd.Left(nPos);
	eaTemCmd = eaTemCmd.Right(eaTemCmd.GetLength()-nPos-1);

	//Retrieve text
	CString text = eaTemCmd;

	CString tokenDelim(vms::getTokenDelimiter());

	return templateId + tokenDelim + picCode + tokenDelim + text;
}

CString CEls4Dlg::ConvertToReadableEmasFormat(CString emasTemCmd)
{
	//Retrieve display mode
	int nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString displayMode = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve toggle mode
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString toggleMode = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve message priority
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString msgPriority = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve flashCode
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString flashCode = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve templateId
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString templateId = emasTemCmd.Left(nPos);
	if (templateId == "null")
		templateId = "3";
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve toggle duration
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString toggleDuration = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve picCode
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString picCode = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve colorCode
	nPos = emasTemCmd.Find(vms::getTokenDelimiter());
	CString colorCode = emasTemCmd.Left(nPos);
	emasTemCmd = emasTemCmd.Right(emasTemCmd.GetLength()-nPos-1);

	//Retrieve text
	CString text = emasTemCmd;

	CString tokenDelim(vms::getTokenDelimiter());

	return templateId + tokenDelim + picCode + tokenDelim + text;
}

/*
  Set System Link Staus relate to IP.
  Yang xiaobo
  Modified 01/06/2006
*/
void CEls4Dlg::SystemLinkdown(CString sSystem, BOOL bStatus)
{
	if (sSystem.CompareNoCase("EMAS") == 0)
		ProcessEMASDown(bStatus);
	if (sSystem.CompareNoCase("EA") == 0)
		ProcessEADown(bStatus);
	if (sSystem.CompareNoCase("GLIDE") == 0)
		ProcessGLIDEDown(bStatus);
    if (sSystem.CompareNoCase("KPE") == 0)
		ProcessKPEDown(bStatus);
	if (sSystem.CompareNoCase("ST") == 0)
		ProcessSTDown(bStatus);
}

int CEls4Dlg::GetOpeStatus(CString sEqt_ID)
{
	int ope_status(-1);
	int nSize = IPContentArray.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (IPContentArray.ElementAt(i).Equip_ID.CompareNoCase(sEqt_ID) == 0)
		{
			ope_status = IPContentArray.ElementAt(i).ope_status;
			break;
		}
	}

	return ope_status;
}

void CEls4Dlg::InsertRecord(int index)
{
	log.TraceFormat("CEls4Dlg::InsertRecord", "start. Index - [%d]", index);
	bReloadingIPList = true;
	CString str;
	CString sAction =_T(""), sResult=_T("");
	CReportUnSort *pList=&m_ActionPlanList;
	COLORREF bCurColor = NORMAL_COLOR;
	CString sLog;

	try
	{ // yxb 12/08/2005
		str = IPContentArray.ElementAt(index).First_Char;
		sResult=GetReplyCodeDesc(TranslateToDisplayCode(IPContentArray.ElementAt(index).ack));
		log.TraceFormat("CEls4Dlg::InsertRecord", "Ack - [%d]", IPContentArray.ElementAt(index).ack);

		CString sCommand = FormatConvert(IPContentArray.ElementAt(index).Command, true);
		CString sSystem = IPContentArray.ElementAt(index).System;
		if (sSystem.CompareNoCase("EA") == 0)
		{
			sCommand = ConvertToReadableFormat(sCommand);
		}
		else if (sSystem.CompareNoCase("EM") == 0)
		{
			CString sType = IPContentArray.ElementAt(index).Type;
			if (sType.CompareNoCase("TIP") == 0
				|| sType.CompareNoCase("TEP") == 0
				|| sType.CompareNoCase("TTP") == 0
				|| sType.CompareNoCase("TSP") == 0
				|| sType.CompareNoCase("TIC") == 0)
			{
				sCommand = ConvertToReadableEmasFormat(sCommand);
			}
		}

		pList->InsertItem(index,
				bCurColor,
				IPContentArray.ElementAt(index).Plan_ID,
				IPContentArray.ElementAt(index).System,
				IPContentArray.ElementAt(index).Type,
				IPContentArray.ElementAt(index).Equip_ID,
				sCommand,
				sAction,
				sResult,
				str
				);
	}
	catch(...)
	{
		log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord Block 1"), "Exception occurred");

		sLog.Format(" Index : %d, Size: %d, str: %s",
				index,
				IPContentArray.GetSize(),
				str);

		log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord:"), sLog);
	}

	try
	{
		if (CheckEquipDown(index, sAction, bCurColor) == true)
		{
			try
			{
				pList->SetItemText(index, ACTION_LOCATION, sAction);
				pList->SetItemColor(index, bCurColor);//, BACKGROUND_COLOR);
			}
			catch(...)
			{
				log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord Block 2"), "Exception occurred");

				sLog.Format(" Index : %d, Size: %d, str: %s",
						index,
						IPContentArray.GetSize(),
						str);

				log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord: "), sLog);
			}
		}
		else
		{
				SetInitComboStatus(index, ACTION_LOCATION, IPContentArray.ElementAt(index).cmd_status, bCurColor);
		}
	}
	catch(...)
	{
		log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord Block 4"), "Exception occurred");

		sLog.Format(" Index : %d, Size: %d, str: %s",
				index,
                IPContentArray.GetSize(),
				str);

		log.InsertIPLog(_T("Exception|CEls4Dlg::InsertRecord: "), sLog);
    }

	bReloadingIPList = false;
	log.Trace("CEls4Dlg::InsertRecord", "end.");
}

char CEls4Dlg::GetFirstCharacter(CString sEqt_ID)
{
	char first_char = ' ';

	int nSize = IPContentArray.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (IPContentArray.ElementAt(i).Equip_ID.CompareNoCase(sEqt_ID) == 0)
		{
			first_char = IPContentArray.ElementAt(i).First_Char;
			break;
		}
	}

	return first_char;
}

char CEls4Dlg::GetSecondCharacter(CString sEqt_ID)
{
	char sec_char = ' ';

	int nSize = IPContentArray.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (IPContentArray.ElementAt(i).Equip_ID.CompareNoCase(sEqt_ID) == 0)
		{
			sec_char = IPContentArray.ElementAt(i).Second_Char;
			break;
		}
	}

	return sec_char;
}

// Update the IP execution result, also counting the number of replies
void CEls4Dlg::UpdateIPResult(long cmd_id, long reply_code)
{
	nIPCount++;

	CString sTemp;
	CString sEqtType;
	CGlobeVar::ST_EMASVMS_Ctrl stEmasVms;
	sTemp.Format("cmd id: %d, reply code: %d", cmd_id, reply_code);
	log.InsertIPLog(_T("CEls4Dlg::UpdateIPResult"), sTemp);
	// if all the IP ACK returned

	int nSize = IPContentArray.GetSize();

	// if there are already no IP command in the buffer, return.
	if (nSize == 0){
		log.InsertIPLog(_T("CEls4Dlg::UpdateIPResult"), _T("the size of the IP content is 0"));
		return;
	}

//	if (nIPCount == IPContentArray.GetSize())			//WangDa modified for change request
//	{
		SetCtlBtnStatus(TRUE);
		// Enable the save button again.
		pElsView->EnableSaveButton(TRUE);
//	}

	IPContentArray.ElementAt(cmd_id-1).ack = reply_code; // for IP persistency
	sEqtType = IPContentArray.ElementAt(cmd_id-1).Equip_ID.Mid(2,3);

	if ((reply_code==0)&&(sEqtType.CompareNoCase("TIP") == 0
		|| sEqtType.CompareNoCase("TEP") == 0
		|| sEqtType.CompareNoCase("TTP") == 0
		|| sEqtType.CompareNoCase("TSP") ==0
		|| sEqtType.CompareNoCase("TIC") ==0))
	{
		bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(IPContentArray.ElementAt(cmd_id-1).Equip_ID, (void *)(&stEmasVms), false);
		//Update GIS when click the equipment id
		pApp->pMiscHandling->UpdateEqtInfoGIS(IPContentArray.ElementAt(cmd_id-1).Equip_ID,"RT");

		CString sMsg;
		sMsg.Format("Send Socket message to update %s on GIS", IPContentArray.ElementAt(cmd_id-1).Equip_ID);
		log.Message("CEls4Dlg::UpdateIPResult", sMsg);
	}

	UpdateExeResult(cmd_id, reply_code);
}

// Update the AP execution result, also counting the number of replies
void CEls4Dlg::UpdateAPResult(long cmd_id, long reply_code)
{
	nIPCount++;

	// if all the IP ACK returned
	//if (nIPCount == IPContentArray.GetSize())				//WangDa modified for change request
	//{
		SetCtlBtnStatus(TRUE);
		// Enable the save button again.
		pElsView->EnableSaveButton(TRUE);
	//}

	UpdateExeResult(cmd_id, reply_code);
}

int CEls4Dlg::TranslateToDisplayCode(int ReplyCode)
{
	if (ReplyCode == 0)
		return 1;
	else if (ReplyCode == 99)
		return 2;
	else if (ReplyCode == 88)
		return 4; ////error code for a remote control trying to control a tagged equipment
	else if (ReplyCode == 89)
		return 5;////error code for a remote control trying to control a non-ope equipment
	else if (ReplyCode == 90)
		return 6; //invalid
	else if (ReplyCode == 87)
		return 7; // Fax, page, phone, delay
	else if (ReplyCode == -1)
		return 0;

    //KPE ACK recommended Action
	else if (ReplyCode == 80)   //Taken
        return 8;
    else if (ReplyCode == 81)   // NotTaken
	    return 9;
	else
		return 3;
}

CString CEls4Dlg::GetReplyCodeDesc(int iDisplayStatus)
{
	CString str;
	switch(iDisplayStatus)
	{
	case 0:
		str =  _T("");
		break;
	case 1:
		str = _T("OK");
		break;
	case 2:
		str =  _T("Timeout");
		break;
	case 3:
		str =  _T("Failed");
		break;
	case 4:
		str =  _T("Tagged Eqt");
		break;
	case 5:
		str = _T("Non-operational");
		break;
	case 6:
		str = _T("Invalid Param");
		break;
	case 7:
		str = _T("");
		break;
	case 99:
		str = _T("Timeout");
		break;
    case 8:
		str = _T("Taken");
		break;
	case 9:
		str = _T("NotTaken");
		break;
	default:
		str = _T("");
		break;
	}

	return str;
}

void CEls4Dlg::ImplementAP()
{
	CReportUnSort *pList=&m_ActionPlanList;
	CIRHandling *pIRHandling = pApp->pIRHandling;

	long ap_id(-1), ap_id1(-1), ap_id2(-1);
	long ir_id = pElsView->GetIRID();
	CString sMsg;

	CIRHandling::CCM_structAPCmd ap_cmd;

	int nSize = IPContentArray.GetSize();

	pIRHandling->active_ap_list1.RemoveAll();
	pIRHandling->active_ap_list2.RemoveAll();

	for (int i=0; i<nSize; i++)
	{
		ap_id                      =     atol(IPContentArray.ElementAt(i).Plan_ID);
		ap_cmd.eqt_ctrl_type       =     IPContentArray.ElementAt(i).Type;
		ap_cmd.sys_id              =     IPContentArray.ElementAt(i).System;
		ap_cmd.req_id              =     IPContentArray.ElementAt(i).req_id;
		ap_cmd.cmd_id.Format("%d", i+1);
		ap_cmd.eqt_site_id         =     IPContentArray.ElementAt(i).Equip_ID;
		ap_cmd.cmd_parameter_list  =     IPContentArray.ElementAt(i).Command;

		if (IsFaxPagePhone(ap_cmd.eqt_ctrl_type) == false)
		{
			IPContentArray.ElementAt(i).Second_Char		=		 GetSecondCharacter(i);
		}
		ap_cmd.Second_Char							=		 IPContentArray.ElementAt(i).Second_Char;
		ap_cmd.cmd_status.Format("%c%c", IPContentArray.ElementAt(i).First_Char, ap_cmd.Second_Char);
		ap_cmd.eqt_ope_status.Format("%d", IPContentArray.ElementAt(i).ope_status);

		sMsg.Format("ap id: %d, sys id: %s, cmd id: %s, equip site id: %s, cmd ctrl type: %s, cmd param list: %s, cmd status: %s, eqt ope status: %s\n",
					ap_id,
					ap_cmd.sys_id,
					ap_cmd.cmd_id,
					ap_cmd.eqt_site_id,
					ap_cmd.eqt_ctrl_type,
					ap_cmd.cmd_parameter_list,
					ap_cmd.cmd_status,
					ap_cmd.eqt_ope_status
					);

		log.InsertIPLog(_T("sent to OIE--->"), sMsg);

		switch(IPContentArray.ElementAt(i).nAP)
		{
		case 1: // if this is for ELS ID 1
			pIRHandling->active_ap_list1.Add(ap_cmd);
			ap_id1 = ap_id;
			break;
		case 2: // if this is for ELS ID 2
			pIRHandling->active_ap_list2.Add(ap_cmd);
			ap_id2 = ap_id;
			break;
		}
	}

	int nAPSize1 = pIRHandling->active_ap_list1.GetSize();

	if (nAPSize1 <=0)
		return;

	pIRHandling->Activate_AP(ir_id, ap_id1, ap_id2);
}

void CEls4Dlg::OnSelchangeEmasIpAction()
{
	try
	{
		int nSel = m_cEComb.GetCurSel();
		CReportUnSort *pList=&m_ActionPlanList;
		int nSize = pList->GetItemCount();
		CString sSys;

		// 1. system down, then not allowed to do the action

		if (pFrame->bCurrentEmas_Status == false)
		{
			AfxMessageBox("EMAS System Link down, cannot modify the action");
			return;
		}

		for (int i=0; i<nSize; i++)
		{
			if (pList->GetEnabled(i) == TRUE)
			{
				sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
				if ((sSys.CompareNoCase("EM") == 0) || (sSys.CompareNoCase("DL") == 0))
				{
					CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);

					if (IsFaxPagePhone(sType) == true)
						continue;

					if ((IPContentArray.ElementAt(i).ope_status != 2 &&
								IPContentArray.ElementAt(i).ope_status != 4)
							&&(sSys.CompareNoCase("EM") == 0))
						continue;

					SetActionStatus(i, nSel-1);
				}
			}
		}

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnReload", "Error occurred");
	}
}

void CEls4Dlg::OnSelchangeGlideIpAction()
{
	try
	{
		int nSel = m_cGComb.GetCurSel();
		CReportUnSort *pList=&m_ActionPlanList;
		int nSize = pList->GetItemCount();
		CString sSys;

		if (pFrame->bCurrentGlide_Status == false)
		{
			AfxMessageBox("GLIDE System Link down, cannot modify the action");
			return;
		}

		for (int i=0; i<nSize; i++)
		{
			if (pList->GetEnabled(i) == TRUE)
			{
				sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
				if (sSys.CompareNoCase("GL") == 0)
				{
					if( IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OU") ==0)
						continue;
					if(IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OL") == 0)
						continue;

					SetActionStatus(i, nSel-1);
				}
			}
		}

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnSelchangeGlideIpAction", "Error occurred");
	}
}

void CEls4Dlg::OnManualControl()
{
	try
	{
		CIRHandling *pIRHandling = pApp->pIRHandling;
		CString m_sMsg;
		m_sMsg = _T("Are you sure to do the manual control? ");

		if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
		{
			long ir_id = pElsView->GetIRID();

			// true, stop the IP,
			// false, start the IP
			pIRHandling->IP_Manual(ir_id, true);

			SetManualState(FALSE);
		}
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnManualControl", "Error occurred");
	}
}

void CEls4Dlg::OnReload()
{
	try
	{
		CReportUnSort *pList=&m_ActionPlanList;

		//Remove the current active IP first
		pList->SetRedraw(FALSE);

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			ReloadIPContent();
			break;
		case FALLBACK_MODE:
			ReloadAPContent();
			break;
		}

		pList->SetRedraw(TRUE);

		// Reset the EMAS and GLIDE Combo box
		m_cEComb.SetCurSel(-1);
		m_cGComb.SetCurSel(-1);

		m_cITSComb.SetCurSel(-1);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnReload", "Error occurred");
	}
}

void CEls4Dlg::SetManualState(BOOL bState)
{
	GetDlgItem(IDC_MANUAL_CONTROL)->EnableWindow(bState);
}

void CEls4Dlg::OnSms()
{
	try
	{
		long ir_id;

		if (pElsView != NULL)
			ir_id = pElsView->GetIRID();
		else
			ir_id =-1 ;

		// if there is no IR ID
		if (ir_id <= 0 )
		{
			AfxMessageBox("IR ID or ITS IR ID is not valid, unable to send out SMS!");
			return;
		}

		if (IsObstacleFieldEmpty())
		{
			AfxMessageBox("Obstacle Type needs to be filled in before you can send out the SMS, please update the obstacle type!");
			return;
		}

		CMessagingSvcDlg::m_nIRID = ir_id;
		CMessagingSvcDlg dlg;
		CMessagingSvcDlg::m_MsgType = "IR";

		// tell the SMS dialog box the parent type
		if (pElsView->sCurrentIRType.CompareNoCase("Current") == 0)
			dlg.sParentType = "Current";
		if (pElsView->sCurrentIRType.CompareNoCase("History") == 0 )
			dlg.sParentType = "History";

		dlg.DoModal();
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnSms", "Error occurred");
	}
}

void CEls4Dlg::InitButtonStatus(BOOL bStatus)
{
	GetDlgItem(IDC_EDIT)->EnableWindow(bStatus);
	GetDlgItem(IDC_DELETE)->EnableWindow(bStatus);
}

void CEls4Dlg::SetCtlBtnStatus(BOOL bStatus)
{
	// if this flag is set, not allow the change of the button status
	try{
	if (//bAllowControl == false ||
		bLockButton == true)
		return;
	GetDlgItem(IDOK)->EnableWindow(bStatus);
	GetDlgItem(IDC_RELOAD)->EnableWindow(bStatus);
    GetDlgItem(IDC_PP_COMMAND_ITEM)->EnableWindow(bStatus);
	GetDlgItem(IDC_INSERT)->EnableWindow(bStatus);
	GetDlgItem(IDC_EDIT)->EnableWindow(bStatus);
	GetDlgItem(IDC_EMAS_IP_ACTION)->EnableWindow(bStatus);

	GetDlgItem(IDC_FAX)->EnableWindow(bStatus);
	GetDlgItem(IDC_SMS)->EnableWindow(bStatus);

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			GetDlgItem(IDC_GLIDE_IP_ACTION)->EnableWindow(bStatus);
			break;
		case FALLBACK_MODE:
			DisableGlideCombo();
			break;
	}

	 ///////////////////////////////////////////////////////////////////////
    //// 08/08/2005  yxb  // The simulated IR  do not allow to Implement
    bool 	bSimulated(false);
    int nTemp(-1);

	CElsAllView* pElsV = (CElsAllView*) GetParent();

    if(pElsV->eElsType >= ELS_Art_Accident && pElsV->eElsType < ELS_Tunnel_Accident)
    { // Arterial Road IR
		nTemp = pElsV->m_ElsArterialBaseDlg.m_cSimulation.GetCheck();
	}
    else  	// Expressway or Tunnel IR
	{
		nTemp = pElsV->m_ElsExpressBaseDlg.m_cSimulation.GetCheck();
	}

	if (nTemp == 0)
		bSimulated = false;
	if (nTemp == 1)
		bSimulated = true;

	if (bSimulated)
	{
		GetDlgItem(IDOK)->EnableWindow(false);
		GetDlgItem(IDC_EDIT)->EnableWindow(true); // ver 6.30 COR by H.B
		//GetDlgItem(IDC_DELETE)->EnableWindow(true); // ver 6.30 COR by H.B
	}

   //////////////////////////////////////////////////////////////////
	}

	catch (...)
	{
		log.InsertExceptionError(_T("CEls4Dlg::SetCtlBtnStatus"), _T("error"));
	}
}

void CEls4Dlg::DisableGlideCombo()
{
	GetDlgItem(IDC_GLIDE_IP_ACTION)->EnableWindow(FALSE);
}

void CEls4Dlg::DisableSimulateIP(bool flag)
{
	GetDlgItem(IDC_BTN_SIMULATION)->EnableWindow(flag);
}

//////////////////////////////////////////////////////////////////////////
// Set current IR IP / AP status
//////////////////////////////////////////////////////////////////////////
void CEls4Dlg::SetIPStatus(BYTE IFM_STATUS)
{
	log.Message("CEls4Dlg::SetIPStatus()", "Start");
	short nIFM(-1);
	if (IFM_STATUS > 128)
	{
		nIFM = IFM_STATUS - 256;
	}
	else
	{
		nIFM = IFM_STATUS;
	}

	log.Message("CEls4Dlg::SetIPStatus()", "status code = " + StringUtil::toString(nIFM));
	sIPStatus = GetIFMAPStatusDesc(nIFM);
	// If request IP or AP again, no geo-info has been changed
	// then the No Update value returned, in this case,
	// shall allow the operator to implement again.
	log.Message("CEls4Dlg::SetIPStatus()", "status desc = " + sIPStatus);
	m_cIPStatus.SetWindowText(sIPStatus);

	if (sIPStatus.CompareNoCase("No Update") == 0)		 
	{
		SetCtlBtnStatus(TRUE);
	}
	//fix bug by Zhenbiao-20141230
	if (sIPStatus.CompareNoCase("No Plan") == 0)		 
	{
		DisablePreIP();
		log.Message("CEls4Dlg::SetIPStatus()", "No Plan to disable all previous IPs");
	}

	if (nIFM == -7){					//WangDa modified for change request
		GetDlgItem(IDC_PP_COMMAND_ITEM)->EnableWindow(TRUE);
		GetDlgItem(IDC_INSERT)->EnableWindow(TRUE);
		GetDlgItem(IDC_EDIT)->EnableWindow(TRUE);
		GetDlgItem(IDC_DELETE)->EnableWindow(TRUE);
		GetDlgItem(IDOK)->EnableWindow(TRUE);
		GetDlgItem(IDC_RELOAD)->EnableWindow(TRUE);
		GetDlgItem(IDC_PP_COMMAND_ITEM)->EnableWindow(TRUE);
		GetDlgItem(IDC_EMAS_IP_ACTION)->EnableWindow(TRUE);	
		GetDlgItem(IDC_FAX)->EnableWindow(TRUE);
		GetDlgItem(IDC_SMS)->EnableWindow(TRUE);
	}
	// temp solution, if the IP in progress, the save button is gray off
	pElsView = (CElsAllView*) GetParent();

	if (sIPStatus.CompareNoCase(_T("In Progress")) == 0)
	{
		//CFunctionControl func_ctrl;
		//if (!func_ctrl.IsFunctionValid("DEV_DEBUG"))
			pElsView->EnableSaveButton(FALSE);
		//else
			//pElsView->EnableSaveButton(TRUE);
	}
	else
	{     /////To fix bug at 10/10/2005   add if statement --
	    if (pElsView->bEditEnable)
			pElsView->EnableSaveButton(TRUE);
	}

	log.Message("CEls4Dlg::SetIPStatus()", "End");
}

//////////////////////////////////////////////////////////////////////////
// Get current IR IP / AP status
//////////////////////////////////////////////////////////////////////////
CString CEls4Dlg::GetIPStatus()
{
	return sIPStatus;
}

CString CEls4Dlg::GetIFMAPStatusDesc(short nIP_Status)
{
	CString strPlan = _T("");
	int nBufferCount = pApp->pIRHandling->IrTemApStatusBuffer.GetSize();
	log.Message("CEls4Dlg::GetIFMAPStatusDesc()", "buffer size = " +
			StringUtil::toString(nBufferCount));
	for (int k=0;k<nBufferCount;k++)
	{
		//log.Message("CEls4Dlg::GetIFMAPStatusDesc()", "status code = " + StringUtil::toString(
					//pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_ID) +  "status desc = " +
				//pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_DESC);
		if (pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_ID == nIP_Status)
		{
			strPlan = pApp->pIRHandling->IrTemApStatusBuffer[k].TEM_AP_STATUS_DESC;
			break;
		}
	}

	return strPlan;
}

void CEls4Dlg::InitEMASCombo()
{
	m_cEComb.ResetContent();
	m_cEComb.AddString(_T(""));
	m_cEComb.AddString(_T("Reject All"));
	m_cEComb.AddString(_T("Accept All"));
}

void CEls4Dlg::InitITSCombo()
{
	m_cITSComb.ResetContent();
	m_cITSComb.AddString(_T(""));
	m_cITSComb.AddString(_T("Accept All"));
	m_cITSComb.AddString(_T("Reject All"));
}

CString CEls4Dlg::FormatConvert(CString str, bool IsInTable)
{
	CString sOld = "&";
	CString sNew = "&&";
	if (IsInTable == true)
		str.Replace(sOld, sNew);
	else
		str.Replace(sNew, sOld);

	return str;
}

/*
	Check if the equipment is down, return value true stands for equipment is down,
	false means system is ok.
	if EMAS system down, all the emas equipments down
	if GLIDE system down, all the glide quipments down,
	if system is down, then the combo box shall not shown to the operator
	Midified by yang xiaobo 01/03/2006
*/
bool CEls4Dlg::CheckEquipDown(int index, CString & sAction, COLORREF &bCurColor)
{
	///////////////////// 01/03/2006 ///////////////////////
    if (pElsView == NULL)  return false;
    ////////////////////////////////////////////////////////

	if (pElsView->sCurrentIRType.CompareNoCase("History") == 0 )
		return false;

	// emas system down
	if ((pFrame->bCurrentEmas_Status == false)
		&&
		(IPContentArray.ElementAt(index).System == "EM")
	   )
	{
		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			sAction = _T("No Action");
			break;
		case FALLBACK_MODE:
			sAction = _T("Reject");
			break;
		}

		bCurColor = SYSTEM_DOWN_COLOR;
		return true;
	}

	// glide system down
	if( (pFrame->bCurrentGlide_Status == false)
		&&
		(IPContentArray.ElementAt(index).System == "GL")
	  )
	{
		sAction = _T("No Action");
		bCurColor = SYSTEM_DOWN_COLOR;
		return true;
	}

	// for fax, phone, sms, shall not disable the combo box
	CString sType = (IPContentArray.ElementAt(index)).Type;

	if ( IsFaxPagePhone(sType) == true)
	{
		sAction = _T("Accept");
		bCurColor = EQUIPMENT_DOWN_COLOR;
		return true;
	}

	// emas single equipment down
	if( ( IPContentArray.ElementAt(index).System == "EM")
		&&
		( IPContentArray.ElementAt(index).ope_status != 2 && IPContentArray.ElementAt(index).ope_status != 4)
	  )
	{
		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			sAction = _T("No Action");
			break;
		case FALLBACK_MODE:
			sAction = _T("Reject");
			break;
		}

		bCurColor = EQUIPMENT_DOWN_COLOR;
		return true;
	}

      //KPE system down
	if( (pFrame->bCurrentKpe_Status == false)
		&&
		(IPContentArray.ElementAt(index).System == "KP")
	  )
	{
		sAction = _T("No Action");
		bCurColor = SYSTEM_DOWN_COLOR;
		return true;
	}

		// st system down
	if ((pFrame->bCurrentST_Status == false)
		&&
		(IPContentArray.ElementAt(index).System == "ST")
	   )
	{
		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			sAction = _T("No Action");
			break;
		case FALLBACK_MODE:
			sAction = _T("Reject");
			break;
		}

		bCurColor = SYSTEM_DOWN_COLOR;
		return true;
	}

	bCurColor = NORMAL_COLOR;
	return false;
}

bool CEls4Dlg::IsFaxPagePhone(CString sCtrlType)
{
	if (sCtrlType.CompareNoCase("FAX") == 0)
	{
		return true;
	}
	if (sCtrlType.CompareNoCase("PAGE") == 0)
	{
		return true;
	}
	if (sCtrlType.CompareNoCase("PHONE") == 0)
	{
		return true;
	}

	return false;
}

void CEls4Dlg::ProcessEMASDown(bool bEMASDown)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();
	CString strSys, eqt_id;
	int ope_status(-1);

	// if EMAS Link is down, the drop down list shall be disabled
	if (bEMASDown == true)
	{
		GetDlgItem(IDC_EMAS_IP_ACTION)->EnableWindow(TRUE);
	}
	else
	{
		GetDlgItem(IDC_EMAS_IP_ACTION)->EnableWindow(FALSE);
	}

	for (int i=0; i<nSize; i++)
	{
		strSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

		if (pList->GetEnabled(i) == TRUE)
		{
			if (strSys.CompareNoCase("EM") ==0)
			{
				pList->DeleteItem(i);
				InsertRecord(i);
			}
		}
	}
}

void CEls4Dlg::ProcessEADown(bool bEADown)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();
	CString strSys, eqt_id;
	int ope_status(-1);

	for (int i=0; i<nSize; i++)
	{
		strSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

		if (pList->GetEnabled(i) == TRUE)
		{
			if (strSys.CompareNoCase("EA") ==0)
			{
				pList->DeleteItem(i);
				InsertRecord(i);
			}
		}
	}
}

void CEls4Dlg::ProcessGLIDEDown(bool bGLIDEDown)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();
	CString strSys, eqt_id;
	int ope_status(-1);

	// if GLIDE Link is down, the drop down list shall be disabled
	if (bGLIDEDown == true)
	{
		GetDlgItem(IDC_GLIDE_IP_ACTION)->EnableWindow(TRUE);
	}
	else
	{
		GetDlgItem(IDC_GLIDE_IP_ACTION)->EnableWindow(FALSE);
	}

	for (int i=0; i<nSize; i++)
	{
		strSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

		if (pList->GetEnabled(i) == TRUE)
		{
			if (strSys.CompareNoCase("GL") ==0)
			{
				pList->DeleteItem(i);
				InsertRecord(i);
			}
		}
	}
}

/*
 Set KPE related IP KPE system status.
*/
void CEls4Dlg::ProcessKPEDown(bool bKPEDown)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();
	CString strSys, eqt_id;
	int ope_status(-1);

	for (int i=0; i<nSize; i++)
	{
		strSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

		if (pList->GetEnabled(i) == TRUE)
		{
			if (strSys.CompareNoCase("KP") ==0)
			{
				pList->DeleteItem(i);
				InsertRecord(i);
			}
		}
	}
}

void CEls4Dlg::ProcessSTDown(bool bSTDown)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();
	CString strSys, eqt_id;
	int ope_status(-1);

	for (int i=0; i<nSize; i++)
	{
		strSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

		if (pList->GetEnabled(i) == TRUE)
		{
			if (strSys.CompareNoCase("ST") ==0)
			{
				pList->DeleteItem(i);
				InsertRecord(i);
			}
		}
	}
}

void CEls4Dlg::OnKillfocusApList(NMHDR* pNMHDR, LRESULT* pResult)
{
	try
	{
	//	CReportUnSort *pList=&m_ActionPlanList;
	//	m_EquipCtrlSubDlg.m_TabCtl.SelectTab(0);
	//	pList->SelectItem(-1, FALSE);
	//	InitButtonStatus(FALSE);

		*pResult = 0;
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnKillfocusApList", "Error occurred");
	}
}

void CEls4Dlg::ReloadIPContent()
{
	long ip_id = GetActiveIPID();

	CReportUnSort *pList=&m_ActionPlanList;
	CIRHandling *pIRHandling = pApp->pIRHandling;

	long ir_id = pElsView->GetIRID();
	CIRHandling::CCM_structIPCmd ip_cmd;
	CString sMsg;
	int nSize = IPContentArray.GetSize();

	pIRHandling->active_ip_list.RemoveAll();
	for (int i=0; i<nSize; i++)
	{
		sMsg = _T("");

		ip_id = atol(IPContentArray.ElementAt(i).Plan_ID);
		ip_cmd.sys_id = IPContentArray.ElementAt(i).System;
		ip_cmd.cmd_id = i;
		ip_cmd.eqt_site_id = IPContentArray.ElementAt(i).Equip_ID;
		ip_cmd.eqt_ctrl_type = IPContentArray.ElementAt(i).Type;
		ip_cmd.cmd_parameter_list = IPContentArray.ElementAt(i).Command;
		IPContentArray.ElementAt(i).Second_Char  = GetSecondCharacter(i);
		ip_cmd.Second_Char = IPContentArray.ElementAt(i).Second_Char;
		ip_cmd.cmd_status.Format("%c%c", IPContentArray.ElementAt(i).First_Char, ip_cmd.Second_Char);
		ip_cmd.eqt_ope_status.Format("%d", IPContentArray.ElementAt(i).ope_status);
		ip_cmd.ack = IPContentArray.ElementAt(i).ack;

		sMsg.Format("ip id: %d, sys id: %s, cmd id: %d, equip site id: %s, cmd ctrl type: %s, cmd param list:%s, cmd status: %s, eqt ope status: %s, ack: %d",
					ip_id,
					ip_cmd.sys_id,
					ip_cmd.cmd_id,
					ip_cmd.eqt_site_id,
					ip_cmd.eqt_ctrl_type,
					ip_cmd.cmd_parameter_list,
					ip_cmd.cmd_status,
					ip_cmd.eqt_ope_status,
					ip_cmd.ack
					);

		log.InsertIPLog(_T("reload from oie-->"), sMsg);

		pIRHandling->active_ip_list.Add(ip_cmd);
	}

	int nIPSize = pIRHandling->active_ip_list.GetSize();

	if (nIPSize <=0)
		return;

	IPContentArray.RemoveAll();

	// remove all the list contents.
	int nListSize = pList->GetItemCount();
	for (i=0; i<nListSize; i++)
	{
		if (pList->GetEnabled(0) == TRUE)
			pList->DeleteItem(0);
	}

	pIRHandling->Reload_IP((LPVOID)this, ir_id, ip_id);
}

void CEls4Dlg::ReloadAPContent()
{
	//////////////////////////////////////////////////////////////////////////
	CReportUnSort *pList=&m_ActionPlanList;
	CIRHandling *pIRHandling = pApp->pIRHandling;
	CString sMsg;

	long ap_id(-1), ap_id1(-1), ap_id2(-1);
	long ir_id = pElsView->GetIRID();
	CIRHandling::CCM_structAPCmd ap_cmd;

	int nSize = IPContentArray.GetSize();

	pIRHandling->active_ap_list1.RemoveAll();
	pIRHandling->active_ap_list2.RemoveAll();

	//////////////////////////////////////////////////////////////////////////

	for (int i=0; i<nSize; i++)
	{
		ap_id										=		 atol(IPContentArray.ElementAt(i).Plan_ID);
		ap_cmd.eqt_ctrl_type                        =        IPContentArray.ElementAt(i).Type;
		ap_cmd.sys_id								=		 IPContentArray.ElementAt(i).System;
		ap_cmd.req_id                               =        IPContentArray.ElementAt(i).req_id;
		ap_cmd.cmd_id.Format("%d", i);
		ap_cmd.eqt_site_id							=		 IPContentArray.ElementAt(i).Equip_ID;
		ap_cmd.cmd_parameter_list					=		 IPContentArray.ElementAt(i).Command;

		if (IsFaxPagePhone(ap_cmd.eqt_ctrl_type) == false)
		{
//		if (ap_cmd.eqt_ctrl_type.CompareNoCase("FAX") !=0){
			IPContentArray.ElementAt(i).Second_Char		=		 GetSecondCharacter(i);
		}
		ap_cmd.Second_Char							=		 IPContentArray.ElementAt(i).Second_Char;
		ap_cmd.cmd_status.Format("%c%c", IPContentArray.ElementAt(i).First_Char, ap_cmd.Second_Char);
		ap_cmd.eqt_ope_status.Format("%d", IPContentArray.ElementAt(i).ope_status);

		sMsg.Format("ap id: %d, sys id: %s, cmd id: %d, equip site id: %s, cmd ctrl type: %s, cmd param list: %s, cmd status: %s, eqt ope status: %s\n",
					ap_id,
					ap_cmd.sys_id,
					ap_cmd.cmd_id,
					ap_cmd.eqt_site_id,
					ap_cmd.eqt_ctrl_type,
					ap_cmd.cmd_parameter_list,
					ap_cmd.cmd_status,
					ap_cmd.eqt_ope_status
					);

		log.InsertIPLog(_T("reload from oie-->"), sMsg);

		switch(IPContentArray.ElementAt(i).nAP)
		{
		case 1: // if this is for ELS ID 1
			pIRHandling->active_ap_list1.Add(ap_cmd);
			ap_id1 = ap_id;
			break;
		case 2: // if this is for ELS ID 2
			pIRHandling->active_ap_list2.Add(ap_cmd);
			ap_id2 = ap_id;
			break;
		}
	}

	int nAPSize1 = pIRHandling->active_ap_list1.GetSize();

	if (nAPSize1 <=0)
		return;

	pIRHandling->Reload_AP((LPVOID)this, ir_id, ap_id1, ap_id2);
}

void CEls4Dlg::OnKeydownApList(NMHDR* pNMHDR, LRESULT* pResult)
{
	return;
	//	LV_KEYDOWN* pLVKeyDow = (LV_KEYDOWN*)pNMHDR;
	//	*pResult = 0;
}

void CEls4Dlg::WriteToLog(CString sMethodName, PPCommandStruct m_IPCmdString)
{
	CString sMsg;

	sMsg.Format("Plan ID: %d, Cmd ID: %d, Sys ID: %s, Ctrl Type: %s, Eqt SiteID: %s, Cmd String: %s Ope Status: %d, Tagging: %d, Cmd Status: %s, First Char: %c, Second Char: %c, Ack: %d",
				m_IPCmdString.Plan_ID,
				m_IPCmdString.Cmd_ID,
				m_IPCmdString.Sys_ID,
				m_IPCmdString.Ctrl_Type,
				m_IPCmdString.Eqt_SiteID,
				m_IPCmdString.Cmd_String,
				m_IPCmdString.ope_status,
				m_IPCmdString.tagging,
				m_IPCmdString.cmd_status,
				m_IPCmdString.First_Char,
				m_IPCmdString.Second_Char,
				m_IPCmdString.ack
				);

	log.InsertIPLog(_T("recv from OIE<---"), "(" + sMethodName + ")" + sMsg);
}

// This function is used to fasten the close of the window
// it has been investigated that when the contents in the ListCtrl
// are quite more, the close speed slows dow dramatically.

void CEls4Dlg::ClearWindow()
{
//	ShowWindow(SW_HIDE);
	LockWindowUpdate();
	CReportUnSort *pList = &m_ActionPlanList;
	int nSel = pList->GetFirstSelectedItem();
	pList->UnSelectItem(nSel);

	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();
	pList->SetRedraw(TRUE);

	ClearAllTabs();

	IPContentArray.RemoveAll();

	m_PPCmdLocalBuffer.RemoveAll();
	m_EMASCmdBuffer.RemoveAll();
	PPNewCmdString.RemoveAll();
	m_PPCmdDetail.RemoveAll();
}

LRESULT CEls4Dlg::PopulateComboList(WPARAM wParam, LPARAM lParam)
{
	int nSel = m_ActionPlanList.GetFirstSelectedItem(-1);
	if (nSel <0){
		return false;
	}

	bool bAvailable(false);
	CString strEqt = m_ActionPlanList.GetItemText(nSel, EQUIP_LOCATION);

	for (int k=0; k<IPContentArray.GetSize(); k++)
	{
		if (IPContentArray.ElementAt(k).Equip_ID.CompareNoCase(strEqt) == 0)
		{
			break;
		}
	}

	if (IPContentArray.ElementAt(k).ope_status == 2 || IPContentArray.ElementAt(k).ope_status == 4)
	{
		bAvailable = true;
	}

     if (IPContentArray.ElementAt(k).System == "KP")
	 {
		 	bAvailable = true;
	 }

	if (bAvailable == false)
		m_ActionPlanList.UnSelectItem(nSel);

	// Get the Combobox window pointer
	CComboBox* pInPlaceCombo = static_cast<CComboBox*> (GetFocus());

	// Get the inplace combbox top left
	CRect obWindowRect;

	pInPlaceCombo->GetWindowRect(&obWindowRect);

	CPoint obInPlaceComboTopLeft(obWindowRect.TopLeft());

	// Get the active list
	// Get the control window rect
	// If the inplace combobox top left is in the rect then
	// The control is the active control
	m_ActionPlanList.GetWindowRect(&obWindowRect);

	int iColIndex = wParam;

	CStringList* pComboList = reinterpret_cast<CStringList*>(lParam);
	pComboList->RemoveAll();

	if (obWindowRect.PtInRect(obInPlaceComboTopLeft))
	{
		if (ACTION_LOCATION == iColIndex)
		{
			switch(pApp->nCurrentWorkMode)
			{
			case PLATFORM_MODE:
				pComboList->AddTail("Accept");
				pComboList->AddTail("Reject");
				pComboList->AddTail("No Action");
				break;
			case FALLBACK_MODE:
				pComboList->AddTail("Accept");
				pComboList->AddTail("Reject");
				break;
			}
		}
	}

	return true;
}

void CEls4Dlg::SetActionStatus(int index, int nAction)
{
	CReportUnSort *pList=&m_ActionPlanList;
	switch(nAction)
	{
		case 0:
			pList->SetItemText(index, ACTION_LOCATION, _T("Accept"));
			break;
		case 1:
			pList->SetItemText(index, ACTION_LOCATION, _T("Reject"));
			break;
		case 2:
			pList->SetItemText(index, ACTION_LOCATION, _T("No Action"));
			break;
	}
}

void CEls4Dlg::UpdateExeResult(long cmd_id, long reply_code)
{
    CString sCtrlType=_T("");
	CReportUnSort *pList=&m_ActionPlanList;

	CString sDesc = GetReplyCodeDesc(TranslateToDisplayCode(reply_code));

	int nCount = pList->GetItemCount();

	if (nCount <=0 )
		return;

	for (int i=0; i<nCount; i++)
	{
		if (pList->GetEnabled(i) == TRUE)
		{
			//here cmd_id -1 is useful, to avoid the shift
			//because command ID starts from 1 instead of 0
			pList->SetItemText(cmd_id-1, REPLY_LOCATIOIN, sDesc);

			// if the status is ok, then set the action: No Action
			if (sDesc.CompareNoCase(_T("OK")) == 0)
			{
				SetActionStatus(cmd_id-1, NOACTION_POS);
			}

			// if the status is Tiemout, then keep the current action
			if (sDesc.CompareNoCase(_T("Timeout")) == 0)
			{
				SetActionStatus(cmd_id-1, ACCEPT_POS);
			}

			// if the status is failed, then keep the current action
			if (sDesc.CompareNoCase(_T("Failed")) == 0)
			{
				SetActionStatus(cmd_id-1, ACCEPT_POS);
			}

			if (sDesc.CompareNoCase(_T("Taken")) == 0 || sDesc.CompareNoCase(_T("NotTaken")) == 0 )
			{
				SetActionStatus(cmd_id-1, NOACTION_POS);
			}
		}
	}
}

void CEls4Dlg::UpdateAction()
{
    CString sDesc=_T("");
	CReportUnSort *pList=&m_ActionPlanList;

	int nCount = pList->GetItemCount();

	if (nCount <=0 )
		return;

	for (int i=0; i<nCount; i++)
	{
		if (pList->GetEnabled(i) == TRUE)
		{
            sDesc=pList->GetItemText(i, REPLY_LOCATIOIN);

			// if the status is ok, then set the action: No Action
			if (sDesc.CompareNoCase(_T("OK")) == 0)
			{
				SetActionStatus(i, NOACTION_POS);
			}

			// if the status is Tiemout, then keep the current action
			if (sDesc.CompareNoCase(_T("Timeout")) == 0)
			{
				SetActionStatus(i, ACCEPT_POS);
			}

			// if the status is failed, then keep the current action
			if (sDesc.CompareNoCase(_T("Failed")) == 0)
			{
				SetActionStatus(i, ACCEPT_POS);
			}

			if (sDesc.CompareNoCase(_T("Taken")) == 0 || sDesc.CompareNoCase(_T("NotTaken")) == 0 )
			{
				SetActionStatus(i, NOACTION_POS);
			}
		}
	}
}

void CEls4Dlg::SelectEMASTab(int nSelected)
{
	log.TraceFormat("CEls4Dlg::SelectEMASTab", "start. Selected index - [%d]", nSelected);
	CReportUnSort *pList=&m_ActionPlanList;
	int nPageID = 0;

	CString strEqt  = pList->GetItemText(nSelected, EQUIP_LOCATION);
	CString strEqtType = pList->GetItemText(nSelected, CTL_TYPE_LOCATION);
	CString strCmd = pList->GetItemText(nSelected, CMD_PARAM_LOCATION);

	CString strAbbrev;
	strAbbrev = strEqt.Mid(2, 3);

	strAbbrev.MakeUpper();
	strEqtType.MakeUpper();
	log.TraceFormat("CEls4Dlg::SelectEMASTab", "VMS Type Location - [%s], VMS Type - [%s]", strEqtType, strAbbrev);

	if (strAbbrev.CompareNoCase("VMS") == 0)
	{
		m_TidCurStatusTab.Create(IDD_DLG_TID_CTL, this);
		m_TabCtl.AddTab ( &m_TidCurStatusTab, _T("       TID     "), nPageID++);
		m_TidCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TidCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TED") == 0)
	{
		m_TedCurStatusTab.Create(IDD_DLG_TED_CTL, this);
		m_TabCtl.AddTab ( &m_TedCurStatusTab, _T("       TID     "), nPageID++);
		m_TedCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TedCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("ASI") == 0)
	{
		m_TsdCurStatusTab.Create(IDD_DLG_TSD_CTL, this);
		m_TabCtl.AddTab ( &m_TsdCurStatusTab, _T("       TSD     "), nPageID++);
		m_TsdCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TsdCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TMD") == 0)
	{
		m_TmdCurStatusTab.Create(IDD_DLG_TMD_CTL, this);
		m_TabCtl.AddTab ( &m_TmdCurStatusTab, _T("       TMD     "), nPageID++);
		m_TmdCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TmdCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TTD") == 0)
	{
		m_TtdCurStatusTab.Create(IDD_DLG_TTD_CTL, this);
		m_TabCtl.AddTab ( &m_TtdCurStatusTab, _T("       TTD     "), nPageID++);
		m_TtdCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TtdCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("LUS") == 0)
	{
		m_LusCurStatusTab.Create(IDD_DLG_LUS_CTL, this);
		m_TabCtl.AddTab ( &m_LusCurStatusTab, _T("       LUS     "), nPageID++);
		m_LusCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_LusCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TIP") == 0)
	{
		m_TipCurStatusTab.Create(IDD_DLG_TIP_STATUS, this);
		m_TabCtl.AddTab ( &m_TipCurStatusTab, _T("       TIP     "), nPageID++);
		m_TipCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TipCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TEP") == 0)
	{
		m_TepCurStatusTab.Create(IDD_DLG_TEP_STATUS, this);
		m_TabCtl.AddTab ( &m_TepCurStatusTab, _T("       TEP     "), nPageID++);
		m_TepCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TepCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TTP") == 0)
	{
		m_TtpCurStatusTab.Create(IDD_DLG_TTP_STATUS, this);
		m_TabCtl.AddTab ( &m_TtpCurStatusTab, _T("       TTP     "), nPageID++);
		m_TtpCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TtpCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TSP") == 0)
	{
		m_TspCurStatusTab.Create(IDD_DLG_TSP_STATUS, this);
		m_TabCtl.AddTab ( &m_TspCurStatusTab, _T("       TSP     "), nPageID++);
		m_TspCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TspCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TIC") == 0)
	{
		m_TicCurStatusTab.Create(IDD_DLG_TIC_STATUS, this);
		m_TabCtl.AddTab ( &m_TicCurStatusTab, _T("       TIC     "), nPageID++);
		m_TicCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_TicCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else
	{
		m_BlankCurStatusTab.Create(IDD_DLG_BLANK, this)	;
		m_TabCtl.AddTab ( &m_BlankCurStatusTab, _T("      Blank     "), nPageID++);
	}

	log.Trace("CEls4Dlg::SelectEMASTab", "end.");
}

void CEls4Dlg::SelectEATab(int nSelected)
{
	log.Message("CEls4Dlg::SelectEATab()", "Start");
	CReportUnSort *pList=&m_ActionPlanList;
	int nPageID = 0;

	CString strEqt  = pList->GetItemText(nSelected, EQUIP_LOCATION);
	//CString strCmd = pList->GetItemText(nSelected, CMD_PARAM_LOCATION);
	CString strAbbrev;
	strAbbrev = EquipIdParser::GetEaEquipType(strEqt);
	log.Message("CEls4Dlg::SelectEATab()", "Equipment type = " + strAbbrev);

	strAbbrev.MakeUpper();

	if (strAbbrev.CompareNoCase("RVMS") == 0)
	{
		m_RvmsCurStatusTab.Create(IDD_DLG_RVMS_STATUS, this);
		m_TabCtl.AddTab ( &m_RvmsCurStatusTab, _T("       RVMS     "), nPageID++);
		m_RvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
	}
	else if (strAbbrev.CompareNoCase("CVMS") == 0)
	{
		m_CvmsCurStatusTab.Create(IDD_DLG_CVMS_STATUS, this);
		m_TabCtl.AddTab ( &m_CvmsCurStatusTab, _T("       CVMS     "), nPageID++);
		m_CvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
	}
	else
	{
		m_BlankCurStatusTab.Create(IDD_DLG_BLANK, this)	;
		m_TabCtl.AddTab ( &m_BlankCurStatusTab, _T("      Blank     "), nPageID++);
	}
	log.Message("CEls4Dlg::SelectEATab()", "End");
}

void CEls4Dlg::SelectSTTab(int nSelected)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nPageID = 0;

	CString strEqt  = pList->GetItemText(nSelected, EQUIP_LOCATION);
	CString strCmd = pList->GetItemText(nSelected, CMD_PARAM_LOCATION);
	CString tunnelname;

	if (strEqt.Find("_02_")!=-1)					//Zhenbiao added for SGT version
	{
		tunnelname = "SGT";
	}
	else if (strEqt.Find("_01_")!=-1)				//WangDa added for WVT version
	{
		tunnelname = "WVT";
	} else {
		tunnelname = "FCT";
	}


	CString strAbbrev;

	int iPos = strEqt.Find("_", 0) ;
	strAbbrev = strEqt.Left(iPos)  ;

	strAbbrev.MakeUpper();

	if (strAbbrev.CompareNoCase("AVMS") == 0 && tunnelname == "FCT")				//WangDa modified for WVT version
	{
		m_STSvmsCurStatusTab.Create(IDD_DLG_ST_SVMS_CTL, this);
		m_TabCtl.AddTab ( &m_STSvmsCurStatusTab, _T("       ST_AVMS     "), nPageID++);
		m_STSvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STSvmsCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("AVMS") == 0 && tunnelname == "WVT")				//WangDa added for WVT version
	{
		m_STSvmsCurStatusTab.Create(IDD_DLG_ST_SVMS_CTL, this);
		m_TabCtl.AddTab ( &m_STSvmsCurStatusTab, _T("       ST_AVMS     "), nPageID++);
		m_STSvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STSvmsCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("AVMS") == 0 && tunnelname == "SGT")				//Zhenbiao added for SGT version
	{
		m_STSvmsCurStatusTab.Create(IDD_DLG_ST_SVMS_CTL, this);
		m_TabCtl.AddTab ( &m_STSvmsCurStatusTab, _T("       ST_AVMS     "), nPageID++);
		m_STSvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STSvmsCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("TMD") == 0)
	{
		m_STBvmsCurStatusTab.Create(IDD_DLG_ST_BVMS_CTL, this);
		m_TabCtl.AddTab ( &m_STBvmsCurStatusTab, _T("       ST_TMD     "), nPageID++);
		m_STBvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STBvmsCurStatusTab.DoAction("HideNewStatus", _T(""));
	}

	else if (strAbbrev.CompareNoCase("LUS") == 0 && tunnelname == "FCT")					//WangDa added for WVT version
	{
		m_STLusCurStatusTab.Create(IDD_DLG_ST_LUS_CTL, this);
		m_TabCtl.AddTab ( &m_STLusCurStatusTab, _T("       LUS     "), nPageID++);
		m_STLusCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STLusCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("LUS") == 0 && tunnelname == "WVT")				//WangDa added for WVT version
	{
		m_WSVLusCurStatusTab.Create(IDD_DLG_WSV_LUS_CTL, this);
		m_TabCtl.AddTab ( &m_WSVLusCurStatusTab, _T("       LUS     "), nPageID++);
		m_WSVLusCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_WSVLusCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("LUS") == 0 && tunnelname == "SGT")				//Zhenbiao added for SGT version
	{
		m_SGTLusCurStatusTab.Create(IDD_DLG_SGT_LUS_CTL, this);
		m_TabCtl.AddTab ( &m_SGTLusCurStatusTab, _T("       LUS     "), nPageID++);
		m_SGTLusCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_SGTLusCurStatusTab.DoAction("HideNewStatus", _T(""));
	}
	else if (strAbbrev.CompareNoCase("EVMS") == 0)
	{

		m_STEvmsCurStatusTab.Create(IDD_DLG_ST_EVMS_CTL, this);
		m_TabCtl.AddTab ( &m_STEvmsCurStatusTab, _T("       ST_EVMS     "), nPageID++);
		m_STEvmsCurStatusTab.DoAction("EquipSingleSelection", strEqt);
		m_STEvmsCurStatusTab.DoAction("HideNewStatus", _T(""));
	}

	else
	{
		m_BlankCurStatusTab.Create(IDD_DLG_BLANK, this)	;
		m_TabCtl.AddTab ( &m_BlankCurStatusTab, _T("      Blank     "), nPageID++);
	}
}

void CEls4Dlg::SelectGLIDETab(int nSelected)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nPageID = 0;

	CString strEqt  = pList->GetItemText(nSelected, EQUIP_LOCATION);
	long id = atol(strEqt);
	m_GlideCurStatusTab.SetSiteID(id);

	m_GlideCurStatusTab.Create(IDD_DLG_GLIDE_CUR_STATUS, this);
	m_TabCtl.AddTab ( &m_GlideCurStatusTab, _T("       Glide     "), nPageID++);
}

void CEls4Dlg::ClearAllTabs()
{
	m_TabCtl.SetRedraw(FALSE);
	if (m_TabCtl.GetSafeHwnd() != NULL)
		m_TabCtl.DeleteAllTabs();

	if (m_TidCurStatusTab.GetSafeHwnd() != NULL)
		m_TidCurStatusTab.DestroyWindow();

	if (m_TedCurStatusTab.GetSafeHwnd() != NULL)
		m_TedCurStatusTab.DestroyWindow();

	if (m_TsdCurStatusTab.GetSafeHwnd() != NULL)
		m_TsdCurStatusTab.DestroyWindow();

	if (m_TtdCurStatusTab.GetSafeHwnd() != NULL)
		m_TtdCurStatusTab.DestroyWindow();

	if (m_TmdCurStatusTab.GetSafeHwnd() != NULL)
		m_TmdCurStatusTab.DestroyWindow();

	if (m_TipCurStatusTab.GetSafeHwnd() != NULL)
		m_TipCurStatusTab.DestroyWindow();

	if (m_TepCurStatusTab.GetSafeHwnd() != NULL)
		m_TepCurStatusTab.DestroyWindow();

	if (m_TtpCurStatusTab.GetSafeHwnd() != NULL)
		m_TtpCurStatusTab.DestroyWindow();

	if (m_TspCurStatusTab.GetSafeHwnd() != NULL)
		m_TspCurStatusTab.DestroyWindow();

	if (m_TicCurStatusTab.GetSafeHwnd() != NULL)
		m_TicCurStatusTab.DestroyWindow();

	if (m_LusCurStatusTab.GetSafeHwnd() != NULL)
		m_LusCurStatusTab.DestroyWindow();

	if (m_BlankCurStatusTab.GetSafeHwnd() != NULL)
		m_BlankCurStatusTab.DestroyWindow();

	if (m_GlideCurStatusTab.GetSafeHwnd() != NULL)
		m_GlideCurStatusTab.DestroyWindow();

	if (m_STLusCurStatusTab.GetSafeHwnd() != NULL)
		m_STLusCurStatusTab.DestroyWindow();

	if (m_STSvmsCurStatusTab.GetSafeHwnd() != NULL)
		m_STSvmsCurStatusTab.DestroyWindow();

	if (m_STBvmsCurStatusTab.GetSafeHwnd() != NULL)
		m_STBvmsCurStatusTab.DestroyWindow();

	if (m_STEvmsCurStatusTab.GetSafeHwnd() != NULL)				//WangDa added for WVT version
		m_STEvmsCurStatusTab.DestroyWindow();

	if (m_WSVLusCurStatusTab.GetSafeHwnd() != NULL)				//Zhenbiao added for WVT version
		m_WSVLusCurStatusTab.DestroyWindow();

	if (m_SGTLusCurStatusTab.GetSafeHwnd() != NULL)				//Zhenbiao added for SGT version
		m_SGTLusCurStatusTab.DestroyWindow();
	
	if (m_RvmsCurStatusTab.GetSafeHwnd() != NULL)
		m_RvmsCurStatusTab.DestroyWindow();

	if (m_CvmsCurStatusTab.GetSafeHwnd() != NULL)
		m_CvmsCurStatusTab.DestroyWindow();

	if (m_Vms1CurStatusTab.GetSafeHwnd() != NULL)
		m_Vms1CurStatusTab.DestroyWindow();

	if (m_Vms2CurStatusTab.GetSafeHwnd() != NULL)
		m_Vms2CurStatusTab.DestroyWindow();

	m_TabCtl.SetRedraw(TRUE);
}

void CEls4Dlg::LockButton(bool bLock)
{
	if (bLock == true)
	{
		SetCtlBtnStatus(FALSE);
		bLockButton = bLock;
	}
}

void CEls4Dlg::SetMainIRType(IW_IR_TYPE type)
{
	cur_main_ir_type = type;
}

IW_IR_TYPE CEls4Dlg::GetIRMainType()
{
	return cur_main_ir_type;
}

void CEls4Dlg::ClearActiveIPAck(CString sActiveIP)
{
	CReportUnSort *pList=&m_ActionPlanList;

	CString sTempID;
	int nSize = pList->GetItemCount();

	for (int i=0; i<nSize; i++)
	{
		sTempID = pList->GetItemText(i, PLAN_ID_LOCATION);
		if (sTempID.CompareNoCase(sActiveIP) == 0)
			pList->SetItemText(i, REPLY_LOCATIOIN, _T(""));
	}
}

// for Obstacle ir, if the Obstacle field is empty, do not allow sms
bool CEls4Dlg::IsObstacleFieldEmpty()
{
	CString sTemp;

	// arterial obstacle
	if(pElsView->eElsType==ELS_Art_Obstacles)
	{
		sTemp = GetObstacleIRType();

		sTemp.TrimLeft();
		sTemp.TrimRight();

		if (sTemp == "")
			return true;
		else
			return false;
	}

	// expressway or tunnel obstacle
	if( (pElsView->eElsType==ELS_Obstacles)
		||
		(pElsView->eElsType== ELS_Tunnel_Obstacles)
	   )
	{
		sTemp = GetObstacleIRType();
		sTemp.TrimLeft();
		sTemp.TrimRight();

		if (sTemp == "")
			return true;
		else
			return false;
	}

	return false;
}

CString CEls4Dlg::GetObstacleIRType()
{
	CString msg;
	BOOL CorbaResult;

	CCorbaIwClient *pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();;
	::itransport::Itpt_IR_var retIR;
	itransport::IR_Obstacle	_obstval;
	CIRHandling*		 IRInterpretor;

	unsigned char bEditable;

	long m_nIRID = pElsView->GetIRID();

	if (pElsView->sCurrentIRType.CompareNoCase("Current") == 0)
		CorbaResult = pCorbaClient->GetIR(pFrame->m_Globe.sCurrentUserID,
									  m_nIRID, retIR.out(), bEditable);

	if (pElsView->sCurrentIRType.CompareNoCase("History") == 0 )
		CorbaResult = pCorbaClient->GetHistIR(pFrame->m_Globe.sCurrentUserID,
									  m_nIRID, retIR.out());

	// Get IR pointer from IW class
	IRInterpretor = pApp->pIRHandling;

	itransport::_extract_from_any(retIR->irtype, _obstval);

	// Interpret Obstaclet Type
	int nSize=IRInterpretor->IrObstacleTypeBuffer.GetSize();
	for (int i=0; i<nSize; i++)
	{
		if(_obstval.OBSTACLE_TYPE==IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_ID)
		{
			msg = IRInterpretor->IrObstacleTypeBuffer[i].OBSTACLE_TYPE_DESC;
			msg.MakeUpper();
			break;
		}
	}

	pCorbaClient->ReleaseIR(pFrame->m_Globe.sCurrentUserID, m_nIRID);

	return msg;
}

void CEls4Dlg::OnBtnSimulation()
{
	try
	{
		CString m_sMsg;

		switch(pApp->nCurrentWorkMode)
		{
		case PLATFORM_MODE:
			m_sMsg = _T("Are you sure to start simulation for the current IP? ");
			if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
			{
				SimulateIP();
			}

			else
			{
				return;
			}
			break;
		case FALLBACK_MODE:
			break;
		}
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnBtnSimulation", "Error occurred");
	}
}

void CEls4Dlg::SimulateIP()
{
	if (pFrame->m_pConnectedSock == NULL)
		return;

	GisProtocol::SendGisSimulation stSendGisSimulation;

	CString		strEqtType;

	int	i, iItemforSIM;
	int	iItemInPP = IPContentArray.GetSize();

	//version 6.26
    if ( iItemInPP <= 0 ){
      return ;
	}

    CString sITSType = IPContentArray[0].System;

	/// Simulate CTE Tunnel IP
	if (sITSType == "EM") {
	iItemforSIM = 0;
	for (i=0; i<iItemInPP; i++) {
		strEqtType = IPContentArray[i].Type;
		strEqtType.MakeUpper();
		if ((strEqtType.Compare("TED") == 0) ||
			(strEqtType.Compare("TMD") == 0) ||
			(strEqtType.Compare("TTD") == 0) ||
			(strEqtType.Compare("LUS") == 0)) {
			stSendGisSimulation.sEqtID[iItemforSIM] = IPContentArray[i].Equip_ID;
			stSendGisSimulation.sEqtCmd[iItemforSIM]= IPContentArray[i].Command;
			stSendGisSimulation.sEqtCmd[iItemforSIM].Replace("|", ", ");
			iItemforSIM++;
		}
		if (IPContentArray[i].Equip_ID.Compare("DL") == 0) {
			stSendGisSimulation.sEqtID[iItemforSIM].Format("delay");
			stSendGisSimulation.sEqtCmd[iItemforSIM]= IPContentArray[i].Command;
			iItemforSIM++;
		}
	}
	stSendGisSimulation.iTotalItems = iItemforSIM;
	pFrame->m_pConnectedSock->SendRequestSimulation("SIM", stSendGisSimulation);
	}

	// Simulate FCT Tunnel IP
	if (sITSType == "ST") {
	iItemforSIM = 0;
	CString tunnelname;				//WangDa added for WVT version
	for (i=0; i<iItemInPP; i++) {
		strEqtType = IPContentArray[i].Type;

		if (IPContentArray[i].Equip_ID.Find("_02_")!=-1)					//Zhenbiao added for SGT version
		{
			tunnelname = "SGT";
		}
		else if (IPContentArray[i].Equip_ID.Find("_01_")!=-1)				//WangDa added for WVT version
		{
			tunnelname = "WVT";
		} else {
			tunnelname = "FCT";
	}

		strEqtType.MakeUpper();
		if ((strEqtType.Compare("TMD") == 0) ||
			(strEqtType.Compare("AVMS") == 0) ||
			(strEqtType.Compare("EVMS") == 0) ||				//WangDa added for WVT version
			(strEqtType.Compare("NES") == 0) ||
			(strEqtType.Compare("NLTS") == 0) ||
			(strEqtType.Compare("LUS") == 0)) {
			stSendGisSimulation.sEqtID[iItemforSIM] = IPContentArray[i].Equip_ID;
			stSendGisSimulation.sEqtCmd[iItemforSIM]= IPContentArray[i].Command;
		//	stSendGisSimulation.sEqtCmd[iItemforSIM].Replace("|", ",");
			iItemforSIM++;
		}
		if (IPContentArray[i].Equip_ID.Compare("DL") == 0) {
			stSendGisSimulation.sEqtID[iItemforSIM].Format("delay");
			stSendGisSimulation.sEqtCmd[iItemforSIM]= IPContentArray[i].Command;
			iItemforSIM++;
		}
	}
	stSendGisSimulation.iTotalItems = iItemforSIM;
	pFrame->m_pConnectedSock->SendRequestSimulation(tunnelname, stSendGisSimulation);			//WangDa added for WVT version
	}
}

void CEls4Dlg::SimulateAP()
{
}

void CEls4Dlg::OnSelchangeItsIpAction()
{
	try
	{
		CReportUnSort *pList=&m_ActionPlanList;
		int nSize = pList->GetItemCount();
		CString sSys;
		int i;
		int nSel = m_cITSComb.GetCurSel();

		switch (m_ComboITS.GetCurSel())
		{
			case 0:// Select ALL

				// 1. system down, then not allowed to do the action

				if (pFrame->bCurrentEmas_Status == false)
				{
					AfxMessageBox("EMAS System Link down, cannot modify the action");
					return;
				}

				for ( i=0; i<nSize; i++)
				{
					if (pList->GetEnabled(i) == TRUE)
					{
						sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);

						if ((sSys.CompareNoCase("EM") == 0) || (sSys.CompareNoCase("DL") == 0))
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);

							if (IsFaxPagePhone(sType) == true)
								continue;

							if ((IPContentArray.ElementAt(i).ope_status != 2 && IPContentArray.ElementAt(i).ope_status != 4) &&(sSys.CompareNoCase("EM") == 0))
								continue;

							SetActionStatus(i, nSel-1);
						}

						if ((sSys.CompareNoCase("EA") == 0))
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);

							if ((IPContentArray.ElementAt(i).ope_status != 2 && IPContentArray.ElementAt(i).ope_status != 4) &&(sSys.CompareNoCase("EA") == 0))
								continue;

							SetActionStatus(i, nSel-1);
						}

// 						if (sSys.CompareNoCase("GL") == 0)
// 						{
// 							if( IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OU") ==0)
// 								continue;
// 							if(IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OL") == 0)
// 								continue;
// 
// 							SetActionStatus(i, nSel-1);
// 						}

						if ((sSys.CompareNoCase("ST") == 0) )
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);

							SetActionStatus(i, nSel-1);
						}
					}
				}
				break;

			case 1:// Select EMAS
				// 1. system down, then not allowed to do the action

				if (pFrame->bCurrentEmas_Status == false)
				{
					AfxMessageBox("EMAS System Link down, cannot modify the action");
					return;
				}

				for ( i=0; i<nSize; i++)
				{
					if (pList->GetEnabled(i) == TRUE)
					{
						sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
						if ((sSys.CompareNoCase("EM") == 0) || (sSys.CompareNoCase("DL") == 0))
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);

							if (IsFaxPagePhone(sType) == true)
								continue;

							if ((IPContentArray.ElementAt(i).ope_status != 2 && IPContentArray.ElementAt(i).ope_status != 4) &&(sSys.CompareNoCase("EM") == 0))
								continue;

							SetActionStatus(i, nSel-1);
						}
					}
				}
				break;

			case 2:// Glide

				if (pFrame->bCurrentGlide_Status == false)
				{
					AfxMessageBox("GLIDE System Link down, cannot modify the action");
					return;
				}

				for ( i=0; i<nSize; i++)
				{
					if (pList->GetEnabled(i) == TRUE)
					{
						sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
						if (sSys.CompareNoCase("GL") == 0)
						{
							if( IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OU") ==0)
								continue;
							if(IPContentArray.ElementAt(i).cmd_status.CompareNoCase("OL") == 0)
								continue;

							SetActionStatus(i, nSel-1);
						}
					}
				}

				break;

			case 3: // FCT

				if (pFrame->bCurrentST_Status == false)
				{
					AfxMessageBox("ST System Link down, cannot modify the action");
					return;
				}

				for ( i=0; i<nSize; i++)
				{
					if (pList->GetEnabled(i) == TRUE)
					{
						sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
						if ((sSys.CompareNoCase("ST") == 0) )
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);
							SetActionStatus(i, nSel-1);
						}
					}
				}
				break;
			case 4: //EA
				if (pFrame->bCurrentEA_Status == false)
				{
					AfxMessageBox("EA System Link down, cannot modify the action");
					return;
				}

				for ( i=0; i<nSize; i++)
				{
					if (pList->GetEnabled(i) == TRUE)
					{
						sSys = pList->GetItemText(i, ITS_SYSTEM_LOCATION);
						if ((sSys.CompareNoCase("EA") == 0) )
						{
							CString sType = pList->GetItemText(i, CTL_TYPE_LOCATION);
							SetActionStatus(i, nSel-1);
						}
					}
				}
				break;
		}

		Invalidate(FALSE);
	}
	catch (...)
	{
		log.Error("CEls4Dlg::OnSelchangeItsIpAction", "Error occurred");
	}
}

int CEls4Dlg::CreateContent(CDC *pDC, int YCoor)
{
	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize >= 48)
		nSize = 48;

	CString tempId; /* ver 6.36 print line*/

	for(int nItem =0; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 0 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);
		//CString strRep = pList->GetItemText(nItem, REPLY_LOCATIOIN);
		//CString strSou = pList->GetItemText(nItem, SOURCE_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
				strPlan,
				strSys,
				strType,
				strEqip,
				strCmd,
				strAct
				);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext(CDC *pDC, int YCoor){
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 48)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =48;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 96;

	CString tempId; /* ver 6.36 print line*/

	for(nItem =48; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 48 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);
		//CString strRep = pList->GetItemText(nItem, REPLY_LOCATIOIN);
		//CString strSou = pList->GetItemText(nItem, SOURCE_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_2(CDC *pDC, int YCoor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 96)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =96;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 144;

	CString tempId; /* ver 6.36 print line*/

	for(nItem =96; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 96 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);
		//CString strRep = pList->GetItemText(nItem, REPLY_LOCATIOIN);
		//CString strSou = pList->GetItemText(nItem, SOURCE_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_3(CDC *pDC, int YCoor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 144)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =144;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 190;

	CString tempId; /* ver 6.36 print line*/
	for(nItem =144; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 144 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_4(CDC *pDC, int YCoor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 192)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =192;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 240;

	CString tempId; /* ver 6.36 print line*/
	for(nItem =192; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 192 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_5(CDC *pDC, int YCoor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 240)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =240;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 288;

	CString tempId; /* ver 6.36 print line*/
	for(nItem =240; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 240 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;
		///////////////////////////

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);
		//CString strRep = pList->GetItemText(nItem, REPLY_LOCATIOIN);
		//CString strSou = pList->GetItemText(nItem, SOURCE_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		/* ver 6.36 print line*/
		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}
		////////////////////////////////

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_6(CDC *pDC, int YCoor){
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if(nSize < 288)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =288;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 336;

	CString tempId; /* ver 6.36 print line*/
	for(nItem =288; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		/* ver 6.36 print line*/
		BOOL flag = FALSE;
		if(nItem > 288 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

int CEls4Dlg::CreateContent_Ext_7(CDC *pDC, int YCoor)
{
	CReportUnSort *pList=&m_ActionPlanList;
	int nSize = pList->GetItemCount();

	if (nSize < 336)
		return YCoor;

	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	pDC->TextOut( XSTART, YCoor, "Action Plan List" );

	pDC->SelectObject(&NormalFont);

	int nItem =336;
	int temp = nSize - nItem;
	if(temp > 48)
		nSize = 384;

	CString tempId; /* ver 6.36 print line*/
	for(nItem =336; nItem< nSize; nItem++)
	{
		YCoor -= NEXTLINE;
		CString strPlan = pList->GetItemText(nItem, PLAN_ID_LOCATION);

		BOOL flag = FALSE;
		if(nItem > 336 && tempId.CompareNoCase(strPlan)!=0)
			flag = TRUE;

		CString strSys = pList->GetItemText(nItem, ITS_SYSTEM_LOCATION);
		CString strType = pList->GetItemText(nItem, CTL_TYPE_LOCATION);
		CString strEqip = pList->GetItemText(nItem, EQUIP_LOCATION);
		CString strCmd = pList->GetItemText(nItem, CMD_PARAM_LOCATION);
		CString strAct = pList->GetItemText(nItem, ACTION_LOCATION);

		CString sMsg;
		sMsg.Format("ID: %s, %s, %s, %s, %s, %s",
					strPlan,
					strSys,
					strType,
					strEqip,
					strCmd,
					strAct
					);

		tempId = strPlan;
		if(flag == TRUE)
		{
			pDC->MoveTo(XSTART, YCoor);
			pDC->LineTo(XEND, YCoor);
			YCoor -= NEXTLINE;
		}

		pDC->TextOut( XSTART, YCoor, sMsg);
	}

	return YCoor;
}

CString CEls4Dlg::GetCommandByEqtId(CString eqtId, int index)
{
	for (int i = 0; i < IPContentArray.GetSize(); ++i)
	{
		if (IPContentArray[i].Equip_ID == eqtId)
		{
			if (i != index)
				continue;

			return IPContentArray[i].Command;
		}
	}
	return "";
}