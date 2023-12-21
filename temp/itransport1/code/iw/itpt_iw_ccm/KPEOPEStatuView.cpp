// KPEOPEStatuView.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: KPEOPEStatuView.cpp
//
// Objective: This class implements the KPE Equipment List (Configuration and 
//			  Implementation) Dialog
// Author	: Yang xiaobo
// Created	: September 2005
// Modified : 01/10/2005
//
// Remarks	: Note that Class will not implement until the KPE project go LIVE.
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "KPEOPEStatuView.h"
#include "MainFrm.h"

#include "KpeOPEFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CKPEOPEStatuView
const long TIMEOUT_INTERVAL = 300000;
enum LIST_POS
{
	EQT_ID_POS =0,
	EQT_DESC_POS,
	EQT_LAST_CHANGE_DATE_POS,

};

IMPLEMENT_DYNCREATE(CKPEOPEStatuView, CResizableFormView)

CKPEOPEStatuView::CKPEOPEStatuView()
	: CResizableFormView(CKPEOPEStatuView::IDD)
{
	//{{AFX_DATA_INIT(CKPEOPEStatuView)
	m_sCandidate = _T("");
	//}}AFX_DATA_INIT
	
	pApp = (CIWApp *) AfxGetApp();
    pFrame = (CMainFrame *) (pApp->m_pMainWnd);
    InitFilter();
}

CKPEOPEStatuView::~CKPEOPEStatuView()
{
	kpe_ope_status_map.RemoveAll();
}

void CKPEOPEStatuView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CKPEOPEStatuView)
	DDX_Control(pDX, IDC_TECH_ALARM_LIST, m_List);
	DDX_Text(pDX, IDC_EDIT_KPEOPE_SEARCH, m_sCandidate);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CKPEOPEStatuView, CResizableFormView)
	//{{AFX_MSG_MAP(CKPEOPEStatuView)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_BUTTON_KPEOPE_SEARCH, OnButtonKpeopeSearch)
	ON_BN_CLICKED(IDC_BUTTON_KPEOPE_REFRESH, OnButtonKpeopeRefresh)
	ON_BN_CLICKED(IDC_BUTTON_KPEOPE_RESET, OnButtonKpeopeReset)
	ON_BN_CLICKED(IDC_BUTTON_KPEOPE_FILTER, OnButtonKpeopeFilter)
	//}}AFX_MSG_MAP
	ON_MESSAGE(WM_RELOAD_OPE_ALARM_KPE,RetrieveOPEAlarm)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CKPEOPEStatuView diagnostics

#ifdef _DEBUG
void CKPEOPEStatuView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CKPEOPEStatuView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CKPEOPEStatuView message handlers

int CKPEOPEStatuView::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	// TODO: Add your specialized creation code here
	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}


void CKPEOPEStatuView::InitList()
{
	CReportCtrl *pList=&m_List;
	pList->SetGridLines(TRUE);
	pList->SetHeadings(_T("Equipment ID,150;Operational Status,270;Last Change,150"));


}

UINT CKPEOPEStatuView::LoadOPEStatusThread(LPVOID pParam)
{
  	CKPEOPEStatuView *pThis = (CKPEOPEStatuView *) pParam;

	BOOL bResult(FALSE);

	
	itransport::KPEEqtStatusSeq_var  _val = new itransport::KPEEqtStatusSeq ;

	CCorbaIwClient *pCorbaClient;
	pCorbaClient = pThis->pApp->pCorbaIW->GetIwCorbaClient();
	pThis->kpe_ope_status_map.RemoveAll();

	try{
		
		bResult = pCorbaClient->KPE_CO_GetKPEEqtStatus( _val.out());	
		
		if (bResult)
		{
			for (::CORBA::ULong i=0; i<_val->length(); i++)
			{

				pThis->kpe_ope_status_map[_val[i].eqt_id] = _val[i];
			}

		}
		
	}
	
	catch(...)
	{
		
		pThis->log.InsertExceptionError(_T(""), "Failed in loading KPE operating status buffer.");
		return 0;
		
	}

	return 1;
}

void CKPEOPEStatuView::GetCurrentOPEStatus()
{
	
	// load the buffer from OIE
	m_List.DeleteAllItems();
//	pApp->pUMHandling->GetCurOpeStatus();
    
	pOPEStatusThread = AfxBeginThread(LoadOPEStatusThread, this);

	DWORD rt = WaitForSingleObject(pOPEStatusThread->m_hThread, TIMEOUT_INTERVAL);
	if (rt == WAIT_TIMEOUT) 
	{
		
		log.InsertExceptionError(_T("Get Current KPE OPE Status Thread Timeout"),_T(""));

	}



   POSITION pos = kpe_ope_status_map.GetStartPosition();
   CString   sKey;

   itransport::KPEEqtStatus_var eqt_status = new itransport::KPEEqtStatus;
   while (pos != NULL)
   {
      kpe_ope_status_map.GetNextAssoc( pos, sKey, eqt_status );

	  InsertNewItem(eqt_status);

   }


   m_List.Sort(0, TRUE);


}
void CKPEOPEStatuView::OnInitialUpdate() 
{
	CResizableFormView::OnInitialUpdate();
	
////////////////////////////////////////////
    AddResizedControl(IDC_TECH_ALARM_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_STATIC_KPEOPE_EQPTIDSEARCH_LABEL, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	
    AddResizedControl(IDC_BUTTON_KPEOPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_EDIT_KPEOPE_SEARCH , BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_KPEOPE_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_BUTTON_KPEOPE_REFRESH, BOTTOM_LEFT, BOTTOM_LEFT);
	
    AddResizedControl(IDC_BUTTON_KPEOPE_RESET, BOTTOM_LEFT, BOTTOM_LEFT);


	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	
    
    ResizeParentToFit(); 
	AnchorControls();
	/////////////////////////////////////////////////////////////////
	
	RECT rc;

	rc.top=0;
	rc.bottom=442+18;   
	rc.left=640;
	rc.right=640;  

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("KPE/MCE Equipment Operational Status List");
	


	pFrame->m_pOPEStatusViewKpe= pParentFrame;

	InitList();

	m_List.SetRedraw(FALSE);

	//Get Current OPE status list
	GetCurrentOPEStatus();
	
	m_List.SetRedraw(TRUE);


}



void CKPEOPEStatuView::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	// TODO: Add your message handler code here
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);	
	pFrame->m_pOPEStatusViewKpe = NULL;
}


void CKPEOPEStatuView::InsertNewItem(itransport::KPEEqtStatus_var  ope_status)
{
	long detect_time = ope_status->detectTime/1000;
	CString sID = ope_status->eqt_id;

	CString sTemp("Equipment with problem"); 
     
	if ( IsInsertItem(sID) == true)
		m_List.InsertItem(0,
		sID,
		sTemp,
		CMappingBuffer::ConvertTimeToString(detect_time)
		);
	
	UpdateCount();
	
}

void CKPEOPEStatuView::UpdateCount()
{
	CString str;	
	int nRec = m_List.GetItemCount();
	str.Format("%d", nRec);
	GetDlgItem(IDC_COUNT)->SetWindowText(str);

}

void CKPEOPEStatuView::OnButtonKpeopeSearch() 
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

void CKPEOPEStatuView::OnButtonKpeopeRefresh() 
{
	GetCurrentOPEStatus();
	OnButtonKpeopeSearch();
}

void CKPEOPEStatuView::OnButtonKpeopeReset() 
{
	m_sCandidate = _T("");
	m_List.UnSelectAllItems();

	UpdateData(FALSE);
}

void CKPEOPEStatuView::OnButtonKpeopeFilter() 
{
	CKpeOPEFilterDlg dlg;
	
	dlg.SetFilter(m_bFilter);
	if (dlg.DoModal() == IDOK)
	{
		// Filter the result
		m_bFilter = dlg.m_Filter;
		FilterList();
	}
}


void CKPEOPEStatuView::InitFilter()
{
		m_bFilter.lus   =  true;
		m_bFilter.tid =  true;
		m_bFilter.avms	=  true;
		m_bFilter.evms	=  true;
		m_bFilter.tvms =  true;
		m_bFilter.tled =  true;
		m_bFilter.tfs =  true;
		m_bFilter.vsl = true; 
		m_bFilter.cctc = true; 
		m_bFilter.bar= true;
		m_bFilter.aidc= true;
		m_bFilter.all = true; 
}



void CKPEOPEStatuView::FilterList()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();

	m_List.SetRedraw(FALSE);
	m_List.DeleteAllItems();
	
   POSITION pos = kpe_ope_status_map.GetStartPosition();
   CString   sKey;

   itransport::KPEEqtStatus_var eqt_status = new itransport::KPEEqtStatus;
   while (pos != NULL)
   {
      kpe_ope_status_map.GetNextAssoc( pos, sKey, eqt_status );

	  InsertNewItem(eqt_status);

   }


   m_List.SetRedraw(TRUE);

   m_List.Sort(0, TRUE);
}



bool CKPEOPEStatuView::IsInsertItem(CString sEQTID)
{
	CString sChars; 
    

	int nPos = sEQTID.Find("_");
			
	sChars  = sEQTID.Left(nPos);

	

	if (m_bFilter.all == true)
		return true;
	
	if (sChars.CompareNoCase("LUS") == 0				//WangDa modified for MCE version
		|| sChars.CompareNoCase("LUSA") == 0
		|| sChars.CompareNoCase("LUSM") == 0)
	{
		if (m_bFilter.lus == true)
			return true;
	}

	if (sChars.CompareNoCase("TID") == 0)
	{
		if (m_bFilter.tid == true)
			return true;
	}

	else if (sChars.CompareNoCase("AVMS") == 0
			)

	{
		if (m_bFilter.avms == true)
			return true;
	}

	else if (sChars.CompareNoCase("EVMS") == 0)
	{
		if (m_bFilter.evms == true) 
			return true;
	}


	else if (sChars.CompareNoCase("VMS") == 0)
	{
		if (m_bFilter.tvms == true)
			return true;
	}

	else if (sChars.CompareNoCase("TLED") == 0)
	{
		if (m_bFilter.tled == true) 
			return true; 
	}

	else if (sChars.CompareNoCase("TFS") == 0)
	{
		if (m_bFilter.tfs == true) 
			return true; 
	}

	else if (sChars.CompareNoCase("VSL") == 0)
	{
		
		if (m_bFilter.vsl == true)
			return true;
	}

	else if (sChars.CompareNoCase("CCTC") == 0)
	{

		if (m_bFilter.cctc == true)
			return true;
	}

	
	else if (sChars.CompareNoCase("BAR") == 0)
	{
		if (m_bFilter.bar == true)
			return true;
	}

	else if (sChars.CompareNoCase("AIDC") == 0)
	{
		if (m_bFilter.aidc == true)
			return true;
	}

	//WangDa added for MCE version
	
	else if (sChars.CompareNoCase("MIDC") == 0)
	{
		if (m_bFilter.midc == true)
			return true;
	}

	else if (sChars.CompareNoCase("AVMM") == 0)
	{
		if (m_bFilter.avmm == true)
			return true;
	}

	else if (sChars.CompareNoCase("EVMM") == 0)
	{
		if (m_bFilter.evmm == true)
			return true;
	}

	else if (sChars.CompareNoCase("MVMS") == 0)
	{
		if (m_bFilter.mvms == true)
			return true;
	}

	else if (sChars.CompareNoCase("VSLM") == 0
			|| sChars.CompareNoCase("VSLR") == 0)
	{
		if (m_bFilter.vslm == true)
			return true;
	}

	else if (sChars.CompareNoCase("TCLM") == 0)
	{
		if (m_bFilter.tclm == true)
			return true;
	}

	else if (sChars.CompareNoCase("TFSM") == 0)
	{
		if (m_bFilter.tfsm == true)
			return true;
	}

	return false;
}

LRESULT CKPEOPEStatuView::RetrieveOPEAlarm(WPARAM wParam, LPARAM lParam)
{
	OnButtonKpeopeRefresh();

	return 1L;
}

