// EAOPEStatuView.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EAOPEStatuView.h"
#include "MainFrm.h"
#include "EaOpeFilterDlg.h"
#include "EquipIdParser.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEAOPEStatuView
const long TIMEOUT_INTERVAL = 30000;
enum LIST_POS
{
	EQT_ID_POS =0,
	EQT_DESC_POS,
	EQT_LAST_CHANGE_DATE_POS,

};

IMPLEMENT_DYNCREATE(CEAOPEStatuView, CResizableFormView)

CEAOPEStatuView::CEAOPEStatuView()
	: CResizableFormView(CEAOPEStatuView::IDD)
{
	//{{AFX_DATA_INIT(CEAOPEStatuView)
	m_sCandidate = _T("");
	//}}AFX_DATA_INIT
	pApp = (CIWApp *) AfxGetApp();
    pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CEAOPEStatuView::~CEAOPEStatuView()
{
}

void CEAOPEStatuView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEAOPEStatuView)
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	DDX_Text(pDX, IDC_EDIT_OPE_SEARCH, m_sCandidate);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEAOPEStatuView, CResizableFormView)
	//{{AFX_MSG_MAP(CEAOPEStatuView)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_BUTTON_OPE_SEARCH, OnButtonOpeSearch)
	ON_BN_CLICKED(IDC_BUTTON_OPE_REFRESH, OnButtonOpeRefresh)
	ON_BN_CLICKED(IDC_BUTTON_OPE_RESET, OnButtonOpeReset)
	ON_BN_CLICKED(IDC_BUTTON_OPE_FILTER, OnButtonOpeFilter)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEAOPEStatuView diagnostics

#ifdef _DEBUG
void CEAOPEStatuView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CEAOPEStatuView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CEAOPEStatuView message handlers

int CEAOPEStatuView::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	pParentFrame=(CMDIChildWnd *)GetParentFrame();
	
	return 0;
}

void CEAOPEStatuView::InitList()
{
	CReportCtrl *pList=&m_List;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Equipment ID,150;Operational Status,270;Last Change,150"));
}

UINT CEAOPEStatuView::LoadOPEStatusThread(LPVOID pParam)
{
  	CEAOPEStatuView *pThis = (CEAOPEStatuView *) pParam;
	pThis->log.Message("CEAOPEStatuView::LoadOPEStatusThread() started", "");

	BOOL bResult(FALSE);

	itransport::EAEqt_Status_Seq_var _val = new itransport::EAEqt_Status_Seq;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();
	pThis->ope_status_map.RemoveAll();

	try
	{
		const char *user_id = pThis->pApp->sUserID;
		bResult = pCorbaClient->EA_CurrentOPEStatus(user_id, _val.out());	

		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{
				pThis->ope_status_map[_val[i].equipID] = _val[i];
			}

		}
		else
			pThis->log.Error("CEAOPEStatuView::LoadOPEStatusThread()", "failed to load ope status");

	}
	
	catch(...)
	{
		pThis->log.InsertExceptionError(_T(""), "Failed in loading EA operating status buffer.");
		return 0;
	}

	pThis->log.Message("CEAOPEStatuView::LoadOPEStatusThread() ended", "");
	return 1;
}

void CEAOPEStatuView::GetCurrentOPEStatus()
{
	// load the buffer from OIE
	m_List.DeleteAllItems();

	pOPEStatusThread = AfxBeginThread(LoadOPEStatusThread, this);

	DWORD rt = WaitForSingleObject(pOPEStatusThread->m_hThread, TIMEOUT_INTERVAL);
	if (rt == WAIT_TIMEOUT) 
	{
		log.InsertExceptionError("CEAOPEStatuView::GetCurrentOPEStatus()", _T("Get Current EA OPE Status Thread Timeout"));
	}

	POSITION pos = ope_status_map.GetStartPosition();
	CString   sKey;

	itransport::EAEqt_Status_var eqt_status = new itransport::EAEqt_Status;
	while (pos != NULL)
	{
		ope_status_map.GetNextAssoc( pos, sKey, eqt_status );
		InsertNewItem(eqt_status);
	}

	m_List.Sort(0, TRUE);
}

void CEAOPEStatuView::OnInitialUpdate() 
{
    AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_STATIC_EAOPE_EQPTIDSEARCH_LABEL, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	
    AddResizedControl(IDC_BUTTON_OPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_EDIT_OPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_OPE_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_OPE_REFRESH, BOTTOM_LEFT, BOTTOM_LEFT);
	
    AddResizedControl(IDC_BUTTON_OPE_RESET, BOTTOM_LEFT, BOTTOM_LEFT);


	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	
    ResizeParentToFit(); 
	AnchorControls();
	
	RECT rc;

	rc.top=0;
	rc.bottom=442+18;   
	rc.left=640;
	rc.right=640;  

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("EA Equipment Operational Status List");
	
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	pFrame->m_pEaOPEStatusView = pParentFrame;

	InitList();

	m_List.SetRedraw(FALSE);

	GetCurrentOPEStatus();
	
	m_List.SetRedraw(TRUE);
}

void CEAOPEStatuView::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	pFrame->m_pEaOPEStatusView = NULL;
}

void CEAOPEStatuView::InsertNewItem(itransport::EAEqt_Status_var  ope_status)
{
	long detect_time = ope_status->detectTime/1000;
	CString sID = ope_status->equipID;
	CString sTemp("Unknown"); 
	if (ope_status->status == 0)
		sTemp = "Error";
	else if (ope_status->status == 1)
		sTemp = "Off";
	else if (ope_status->status == 2)
		sTemp = "Normal";
	else if (ope_status->status == 3)
		sTemp = "Local mode";
	//int status = ope_status->status;
	//CString sTemp = StringUtil::toString(status);

     
	if ( IsInsertItem(sID) == true)
	{
		//AfxMessageBox("Insert " + sID);
		m_List.InsertItem(0,
				sID,
				sTemp,
				CMappingBuffer::ConvertTimeToString(detect_time)
				);
	}
	
	UpdateCount();
}


void CEAOPEStatuView::UpdateCount()
{
	CString str;	
	int nRec = m_List.GetItemCount();
	str.Format("%d", nRec);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);

}

void CEAOPEStatuView::OnButtonOpeSearch()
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
		temp = m_List.GetItemText(i, EQT_ID_POS);
		nFound = temp.Find(m_sCandidate);

		if (nFound >= 0) // highlight the item
		{
			m_List.SelectItem(i);
			nFound = -1;
		}

	}
}

void CEAOPEStatuView::OnButtonOpeRefresh()
{
	GetCurrentOPEStatus();
	OnButtonOpeSearch();
}

void CEAOPEStatuView::OnButtonOpeReset()
{
	m_sCandidate = _T("");
	m_List.UnSelectAllItems();

	UpdateData(FALSE);
}

void CEAOPEStatuView::OnButtonOpeFilter()
{
	CEaOpeFilterDlg dlg;
	dlg.SetFilter(m_bFilter);
	if (dlg.DoModal() == IDOK)
	{
		m_bFilter = dlg.m_Filter;
		FilterList();
	}
}

void CEAOPEStatuView::InitFilter()
{
}

void CEAOPEStatuView::FilterList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();

	POSITION pos = ope_status_map.GetStartPosition();
	CString   sKey;

	itransport::EAEqt_Status_var eqt_status = new itransport::EAEqt_Status;
	while (pos != NULL)
	{
		ope_status_map.GetNextAssoc( pos, sKey, eqt_status );
		InsertNewItem(eqt_status);
	}

	m_List.SetRedraw(TRUE);

	m_List.Sort(0, TRUE);
}

bool CEAOPEStatuView::IsInsertItem(CString sEQTID)
{
	CString equipType = EquipIdParser::GetEaEquipType(sEQTID);

	if (m_bFilter.all == true)
		return true;

	if ((equipType.CompareNoCase("RVMS") == 0) 
			&& (m_bFilter.rvms == true))
		return true;

	if ((equipType.CompareNoCase("CVMS") == 0) 
			&& (m_bFilter.cvms == true))
		return true;

	if ((equipType.CompareNoCase("DCAM") == 0) 
			&& (m_bFilter.dcam == true))
		return true;

	if ((equipType.CompareNoCase("AIRCON") == 0) 
			&& (m_bFilter.aircon == true))
		return true;

	if ((equipType.Find("SW") != -1) 
			&& (m_bFilter.sw == true))
		return true;

	if ((equipType.Find("LK") != -1) 
			&& (m_bFilter.link == true))
		return true;

	if ((equipType.CompareNoCase("VMS1") == 0) 
			&& (m_bFilter.vms1 == true))
		return true;

	if ((equipType.CompareNoCase("VMS2") == 0) 
			&& (m_bFilter.vms2 == true))
		return true;

	if ((equipType.CompareNoCase("CMS") == 0) 
			&& (m_bFilter.cms == true))
		return true;

	if ((equipType.CompareNoCase("LDT") == 0) 
			&& (m_bFilter.ldt == true))
		return true;
	
	return false;
}

LRESULT CEAOPEStatuView::RetrieveOPEAlarm(WPARAM wParam, LPARAM lParam)
{
	OnButtonOpeRefresh();

	return 1L;
}
