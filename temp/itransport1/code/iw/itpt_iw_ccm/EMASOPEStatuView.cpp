// EMASOPEStatuView.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EMASOPEStatuView.h"
#include "UMHandling.h"

#include "UMHCallInDlg.h"
#include "EMasOPEFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEMASOPEStatuView
enum LIST_POS
{
	ALARM_ID_POS =0,
	ALARM_DESC_POS,
	ALARM_LAST_CHANGE_DATE_POS,
	ALLOW_POS
};

IMPLEMENT_DYNCREATE(CEMASOPEStatuView, CResizableFormView)

CEMASOPEStatuView::CEMASOPEStatuView()
	: CResizableFormView(CEMASOPEStatuView::IDD)
{
	//{{AFX_DATA_INIT(CEMASOPEStatuView)
	m_sCandidate = _T("");
	//}}AFX_DATA_INIT

	InitFilter();
}

CEMASOPEStatuView::~CEMASOPEStatuView()
{
}

void CEMASOPEStatuView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEMASOPEStatuView)
	DDX_Text(pDX, IDC_EDIT_EMASOPE_SEARCH, m_sCandidate);
	DDV_MaxChars(pDX, m_sCandidate, 50);
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEMASOPEStatuView, CResizableFormView)
	//{{AFX_MSG_MAP(CEMASOPEStatuView)
	ON_BN_CLICKED(IDC_BUTTON_EMASOPE_FILTER, OnButtonEmasopeFilter)
	ON_BN_CLICKED(IDC_BUTTON_EMASOPE_REFRESH, OnButtonEmasopeRefresh)
	ON_BN_CLICKED(IDC_BUTTON_EMASOPE_SEARCH, OnButtonEmasopeSearch)
	ON_WM_DESTROY()
	ON_WM_CREATE()
	ON_NOTIFY(NM_RCLICK, IDC_TECH_ALARM_LIST, OnRclickTechAlarmList)
	ON_COMMAND(IDC_SEND_TO_UMH, OnSendToUmh)
	ON_BN_CLICKED(IDC_BUTTON_EMASOPE_RESET, OnButtonEmasopeReset)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_RELOAD_OPE_ALARM,RetrieveOPEAlarm)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEMASOPEStatuView diagnostics

#ifdef _DEBUG
void CEMASOPEStatuView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CEMASOPEStatuView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CEMASOPEStatuView message handlers

void CEMASOPEStatuView::OnButtonEmasopeFilter()
{
	CEMasOPEFilterDlg dlg;
	dlg.SetFilter(m_bFilter);
	if (dlg.DoModal() == IDOK)
	{
		// Filter the result
		m_bFilter = dlg.m_Filter;
		FilterList();
	}
}

void CEMASOPEStatuView::OnButtonEmasopeRefresh()
{
	GetCurrentOPEStatus();
	OnButtonEmasopeSearch();
}

void CEMASOPEStatuView::OnButtonEmasopeSearch()
{
	UpdateData(TRUE);

	m_sCandidate.TrimLeft();
	m_sCandidate.TrimRight();
	if (m_sCandidate.CompareNoCase("") == 0)
		return;

	m_List.UnSelectAllItems();
	m_List.SetFocus();

	CString temp;
	int nCount = m_List.GetItemCount();
	int nFound(-1);

	for (int i=0; i<nCount; i++)
	{
		temp = m_List.GetItemText(i, ALARM_ID_POS);
		nFound = temp.Find(m_sCandidate);

		if (nFound >= 0) // highlight the item
		{
			m_List.SelectItem(i);
			nFound = -1;
		}
	}
}

void CEMASOPEStatuView::InitList()
{
	CReportCtrl *pList=&m_List;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Equipment ID,150;Operational Status,270;Last Change,150;Send to UMH, 10"));

	// hide this column, this column is only for whether the menu send to UMH is enabled or disabled
	pList->HideHeaderColumn("Send to UMH", TRUE);
}

void CEMASOPEStatuView::OnInitialUpdate()
{
	AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_STATIC_EMASOPE_EQPTIDSEARCH_LABEL, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_BUTTON_EMASOPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_EDIT_EMASOPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_EMASOPE_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_EMASOPE_REFRESH, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_BUTTON_EMASOPE_RESET, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

	ResizeParentToFit();
	AnchorControls();
	/////////////////////////////////////////////////////////////////
	RECT rc;

	rc.top=0;
	rc.bottom=442+18;   //by yxb to resize the list view. 11/09/2005
	rc.left=640;
	rc.right=640;  	// *1.53226

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("EMAS Equipment Operational Status List");

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	pFrame->m_pOPEStatusView = pParentFrame;
	InitList();

	m_List.SetRedraw(FALSE);

	GetCurrentOPEStatus();

	m_List.SetRedraw(TRUE);
}

void CEMASOPEStatuView::OnDestroy()
{
	CResizableFormView::OnDestroy();

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	pFrame->m_pOPEStatusView = NULL;
}

int CEMASOPEStatuView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CEMASOPEStatuView::FilterList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();

   POSITION pos = pApp->pUMHandling->ope_status_map.GetStartPosition();
   CString   sKey;
   itransport::OPE_Status_var eqt_status = new itransport::OPE_Status;

   CString sTemp;
   while (pos != NULL)
   {
      pApp->pUMHandling->ope_status_map.GetNextAssoc( pos, sKey, eqt_status);

	  InsertNewAlarm(eqt_status);
   }

   m_List.SetRedraw(TRUE);

   m_List.Sort(0, TRUE);
}

void CEMASOPEStatuView::GetCurrentOPEStatus()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	m_List.DeleteAllItems();
	pApp->pUMHandling->GetCurOpeStatus();

   POSITION pos = pApp->pUMHandling->ope_status_map.GetStartPosition();
   CString   sKey;
   itransport::OPE_Status_var eqt_status = new itransport::OPE_Status;
   while (pos != NULL)
   {
      pApp->pUMHandling->ope_status_map.GetNextAssoc( pos, sKey, eqt_status );

	  InsertNewAlarm(eqt_status);
   }

   m_List.Sort(0, TRUE);
}

void CEMASOPEStatuView::OnRclickTechAlarmList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CPoint ptCursor;
	GetCursorPos(&ptCursor);
	CMenu oPupUpMenu;
	oPupUpMenu.LoadMenu(IDR_OPE_STATUS_MENU_POPUP);

	// mList
	bool bCondition(false);
	bCondition = CheckSentToUMHMenu(-1);

	int nSel = m_List.GetFirstSelectedItem();

	int nCount = 0;
	nCount = m_List.GetSelectedCount();

	if (nSel < 0 || nCount > 1)
	{
		oPupUpMenu.EnableMenuItem(IDC_SEND_TO_UMH, MF_GRAYED);
	}
	else if (bCondition == false)
	{
			oPupUpMenu.EnableMenuItem(IDC_SEND_TO_UMH, MF_GRAYED);
	}
	else
	{
		CString sEnable = m_List.GetItemText(nSel, ALLOW_POS);
		if (sEnable.CompareNoCase("True") == 0)
			oPupUpMenu.EnableMenuItem(IDC_SEND_TO_UMH, MF_ENABLED);
		else
			oPupUpMenu.EnableMenuItem(IDC_SEND_TO_UMH, MF_GRAYED);
	}

	CMenu * pmnuContext = oPupUpMenu.GetSubMenu(0);
	if(pmnuContext)
		pmnuContext->TrackPopupMenu(
			TPM_LEFTALIGN|TPM_RIGHTBUTTON,
			ptCursor.x,ptCursor.y,
			this,
			NULL);	// TODO: Add your control notification handler code here

	*pResult = 0;
}

void CEMASOPEStatuView::OnSendToUmh()
{
	// TODO: Add your command handler code here
	CString temp;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	int nSel = m_List.GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
		return;

	temp = m_List.GetItemText(nSel, ALARM_ID_POS);

	//check the UMH status, if down, not allowed to send the message
#if TRUE
	if (pFrame->bCurrentUMH_Status == false)
	{
		IWErrorMsgDlg dlg;
		CString sMsg;
		sMsg = "UMH link is down.\r\n";
		sMsg = sMsg + "Please resend EMAS equipment operational status for ";
		sMsg = sMsg + temp;
		sMsg = sMsg + " when UMH link is up.";

		dlg.m_sMsg = sMsg;
		dlg.DoModal();
		return;
	}
#endif

	itransport::OPE_Status_var eqt_status = new itransport::OPE_Status;

	BOOL bFound = pApp->pUMHandling->ope_status_map.Lookup(temp, eqt_status);

	if (bFound == FALSE)
		return;

	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->ope_status = eqt_status;
	pdlg->SetType(UMH_OPE);

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CEMASOPEStatuView::InsertNewAlarm(itransport::OPE_Status_var ope_status)
{
	long detect_time = ope_status->detectTime/1000;
	CString sID = ope_status->equipID;
	CString sVal = ope_status->opeValue;

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	sVal.TrimRight();
	sVal.TrimLeft();
	int nVal = atoi(sVal);

	if (nVal < 0 || nVal >3)
	{
		CIWErrorLog log;
		log.InsertExceptionError(_T("CEMASOPEStatuView::InsertNewAlarm ope val is: "),
			sVal);
		return;
	}

	CString sTemp;
	sTemp.Format("OPE%d", nVal);
	sTemp = sTemp + " - ";
	sTemp = sTemp + pFrame->m_Globe.OPE_STATE[nVal];

	CString sSendAllowed;

	if (nVal == 2)
		sSendAllowed = "False";
	else
		sSendAllowed = "True";

	if ( IsInsertItem((CString)ope_status->equipID) == true)
		m_List.InsertItem(0,
		sID,
		sTemp,
		CMappingBuffer::ConvertTimeToString(detect_time),
		sSendAllowed);

	UpdateCount();
}

bool CEMASOPEStatuView::IsInsertItem(CString sAlarmID)
{
	if (m_bFilter.all == true)
	{
		return true;
	}

	CString sMidThreeChars;
	sMidThreeChars = sAlarmID.Mid(2,3);

// 	if (sMidThreeChars.CompareNoCase("TED") == 0)
// 	{
// 		if (m_bFilter.ted == true)
// 			return true;
// 	}
// 
// 	if (sMidThreeChars.CompareNoCase("TMD") == 0)
// 	{
// 		if (m_bFilter.tmd == true)
// 			return true;
// 	}

	if (sMidThreeChars.CompareNoCase("LUS") == 0
			||
			sMidThreeChars.CompareNoCase("LLK") == 0				//WangDa added for TT172
			||
			sMidThreeChars.CompareNoCase("LTC") == 0
			||
			sMidThreeChars.CompareNoCase("NLU") == 0 // new lus
			||
			sMidThreeChars.CompareNoCase("TRS") == 0 // traffic signal
			)

	{
		if (m_bFilter.lus == true)
			return true;
	}

// 	else if (sMidThreeChars.CompareNoCase("VMS") == 0)
// 	{
// 		if (m_bFilter.tid == true)
// 			return true;
// 	}

	else if (sMidThreeChars.CompareNoCase("TIP") == 0)
	{
		if (m_bFilter.tip == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("TEP") == 0)
	{
		if (m_bFilter.tep == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("TTP") == 0)
	{
		if (m_bFilter.ttp == true)
			return true;
	}
	
	else if (sMidThreeChars.CompareNoCase("TSP") == 0)
	{
		if (m_bFilter.tsp == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("TIC") == 0)
	{
		if (m_bFilter.tic == true)
			return true;
	}

// 	else if (sMidThreeChars.CompareNoCase("TTD") == 0)
// 	{
// 		if (m_bFilter.ttd == true)
// 			return true;
// 	}
// 
// 	else if (sMidThreeChars.CompareNoCase("ASI") == 0)
// 	{
// 		if (m_bFilter.tsd == true)
// 			return true;
// 	}

	else if (sMidThreeChars.CompareNoCase("FIR") == 0)
	{
		if (m_bFilter.fire == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("VTR") == 0
			||
			sMidThreeChars.CompareNoCase("DET") == 0
			||
			sMidThreeChars.CompareNoCase("DTT") == 0
			||
			sMidThreeChars.CompareNoCase("MON") == 0
			)
	{
	if (m_bFilter.traffic == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("MAT") == 0
			||
			sMidThreeChars.CompareNoCase("WCS") == 0
			||
			sMidThreeChars.CompareNoCase("PTZ") == 0
			||
			sMidThreeChars.CompareNoCase("WEB") == 0
			) // version 6.18, Include Web camera.
	{
		if (m_bFilter.video == true)
			return true;
	}

    else if (sMidThreeChars.CompareNoCase("ROU") == 0
				||
			sMidThreeChars.CompareNoCase("FWL") == 0
				||
			sMidThreeChars.CompareNoCase("R3G") == 0
				||
			sMidThreeChars.CompareNoCase("WCA") == 0
		)
	{
       if (m_bFilter.web == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("NES") == 0		//WangDa added for TT172
		||
		sMidThreeChars.CompareNoCase("NWS") == 0
		||
		sMidThreeChars.CompareNoCase("NMA") == 0
		||
		sMidThreeChars.CompareNoCase("NMN") == 0
		||
		sMidThreeChars.CompareNoCase("LA2") == 0
		||
		sMidThreeChars.CompareNoCase("LA3") == 0
		||
		sMidThreeChars.CompareNoCase("NEW") == 0
		||
		sMidThreeChars.CompareNoCase("NAV") == 0
		)
	{
		if (m_bFilter.nms == true)
			return true;
	}

    else if (sMidThreeChars.CompareNoCase("UP1") == 0)
	{
       if (m_bFilter.emas_ups == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("CES") == 0
		||
		sMidThreeChars.CompareNoCase("MES") == 0
		||
		sMidThreeChars.CompareNoCase("DBS") == 0
		||
		sMidThreeChars.CompareNoCase("CMH") == 0
		||
		sMidThreeChars.CompareNoCase("DCI") == 0
		||
		sMidThreeChars.CompareNoCase("SCI") == 0
		||
		sMidThreeChars.CompareNoCase("TCI") == 0
		||
		sMidThreeChars.CompareNoCase("WCI") == 0
		||
		sMidThreeChars.CompareNoCase("ECI") == 0
		||
		sMidThreeChars.CompareNoCase("UP2") == 0
		)
	{
		if (m_bFilter.fe == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("SYM") == 0
		||
		sMidThreeChars.CompareNoCase("NSM") == 0
		||
		sMidThreeChars.CompareNoCase("RAS") == 0
		||
		sMidThreeChars.CompareNoCase("UDI") == 0
		||
		sMidThreeChars.CompareNoCase("DEU") == 0
		||
		sMidThreeChars.CompareNoCase("PSC") == 0
		||
		sMidThreeChars.CompareNoCase("TSC") == 0
		||
		sMidThreeChars.CompareNoCase("THC") == 0
		||
		sMidThreeChars.CompareNoCase("PVM") == 0
		||
		sMidThreeChars.CompareNoCase("IMS") == 0
		||
		sMidThreeChars.CompareNoCase("WEC") == 0
		)
	{
		if (m_bFilter.scss_wcss == true)
			return true;
	}

	else if (sMidThreeChars.CompareNoCase("FRR") == 0
		||
		sMidThreeChars.CompareNoCase("FRS") == 0
		||
		sMidThreeChars.CompareNoCase("FOU") == 0
		||
		sMidThreeChars.CompareNoCase("TSW") == 0
		)
	{
		if (m_bFilter.cte_tunnel_fo == true)
			return true;
	}

	else
	{
		if (m_bFilter.pmcs == true)
			return true;
	}

	return false;
}

// unselect all the selected equipment
void CEMASOPEStatuView::OnButtonEmasopeReset()
{
	m_sCandidate = _T("");
	m_List.UnSelectAllItems();

	UpdateData(FALSE);
}

void CEMASOPEStatuView::InitFilter()
{
		m_bFilter.fire = true;
		m_bFilter.lus = true;
		m_bFilter.pmcs = true;
// 		m_bFilter.ted = true;
// 		m_bFilter.tid = true;
// 		m_bFilter.tmd = true;
		m_bFilter.traffic = true;
// 		m_bFilter.tsd = true;
// 		m_bFilter.ttd = true;
		m_bFilter.video = true;
		m_bFilter.web = true;
		m_bFilter.emas_ups = true;
		m_bFilter.nms = true;
		m_bFilter.tip = true;
		m_bFilter.tep = true;
		m_bFilter.ttp = true;
		m_bFilter.tsp = true;
		m_bFilter.tic = true;
		m_bFilter.all = true;
}

//postmessage does not arrive here, ???
LRESULT CEMASOPEStatuView::RetrieveOPEAlarm(WPARAM wParam, LPARAM lParam)
{
	OnButtonEmasopeRefresh();

	return 1L;
}

void CEMASOPEStatuView::ReloadOPEAlarm()
{
	OnButtonEmasopeRefresh();
}

bool CEMASOPEStatuView::CheckSentToUMHMenu(int nSel)
{
	//check profile
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CFunctionControl m_FunctionControl;

	bool res(false);
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		if (m_FunctionControl.IsFunctionValid("MANAGE_TECH_ALARM") == FALSE)
			res = false;
		else
			res = true;
		break;
	case FALLBACK_MODE:
		return false;
		break;
	}

	return res;
}

void CEMASOPEStatuView::UpdateCount()
{
	CString str;
	int nRec = m_List.GetItemCount();
	str.Format("%d", nRec);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);
}
