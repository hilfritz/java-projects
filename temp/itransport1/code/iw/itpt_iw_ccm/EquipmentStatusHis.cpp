// EquipmentStatusHis.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EquipmentStatusHis.h"
#include "MainFrm.h"
#include "SvrConnectedSock.h"
#include <PROCESS.H>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define TIME_OUT_INTERVAL_ESH 60000				//*YL*
const long TIME_RANGE_THRESHOLD = 7*24*3600;	// 7 days limit

/////////////////////////////////////////////////////////////////////////////
// CEquipmentStatusHis

IMPLEMENT_DYNCREATE(CEquipmentStatusHis, CResizableFormView)

CEquipmentStatusHis::CEquipmentStatusHis()
	: CResizableFormView(CEquipmentStatusHis::IDD)
{
	//{{AFX_DATA_INIT(CEquipmentStatusHis)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}

CEquipmentStatusHis::~CEquipmentStatusHis()
{
}

void CEquipmentStatusHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEquipmentStatusHis)
	DDX_Control(pDX, IDC_TRA_ENDTIME, m_EquipStatusHisET);
	DDX_Control(pDX, IDC_TRA_STARTTIME, m_EquipStatusHisST);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_EQUIP_STATUS_HIS_LIST, m_EquipStatusHisList);
	DDX_Control(pDX, IDC_TRABTN_ET, m_EndTimeBtn);
	DDX_Control(pDX, IDC_TRABTN_ST, m_StartTimeBtn);
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEquipmentStatusHis, CResizableFormView)
	//{{AFX_MSG_MAP(CEquipmentStatusHis)
	ON_WM_DESTROY()
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_TRABTN_ST, OnTrabtnSt)
	ON_BN_CLICKED(IDC_TRABTN_ET, OnTrabtnEt)
	ON_BN_CLICKED(IDC_TRA_STARTTIME, OnTraStarttime)
	ON_BN_CLICKED(IDC_TRA_ENDTIME, OnTraEndtime)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_NOTIFY(NM_CLICK, IDC_EQUIP_STATUS_HIS_LIST, OnClickEquipStatusHisList)
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEquipmentStatusHis diagnostics

#ifdef _DEBUG
void CEquipmentStatusHis::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CEquipmentStatusHis::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CEquipmentStatusHis message handlers

void CEquipmentStatusHis::OnInitialUpdate() 
{
	
		
    /////////////////////////////////////////////////////
	AddResizedControl(IDC_EQUIP_STATUS_HIS_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, TOP_LEFT, TOP_LEFT);
	
	AddResizedControl(IDC_STATIC_ET, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_ST, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_TRA_STARTTIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_TRA_ENDTIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_TRABTN_ST, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_TRABTN_ET, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_SEARCH, TOP_LEFT, TOP_LEFT);



	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);
	
	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_VIEW_GIS, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);


	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();
	

    //CRect rectFrame;
    //pParentFrame->GetWindowRect(rectFrame);
   // CSize size = rectFrame.Size();

    ResizeParentToFit(); 
	AnchorControls();

    //pParentFrame->MoveWindow(rectFrame, TRUE);
   /////////////////////////////////////////////////////////////////////////





	RECT rc;

	rc.top=0;
	rc.bottom=665;
	rc.left=0;
	rc.right=1090;  	// *1.53226

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pEquipStatusHis = pParentFrame;

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Equipment Status History List");

	if (!m_StartTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_EndTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	CReportCtrl *pListView = &m_EquipStatusHisList;
	pListView->SetGridLines(TRUE);
	pListView->SetHeadings(_T("Equipment ID,220; Attr Type,120; Attr Value,120; Time, 250"));

	m_ViewGIS.EnableWindow(FALSE);

	sUserID = pFrame->m_Globe.sCurrentUserID;	//*YL*
	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;
}


void CEquipmentStatusHis::OnDestroy() 
{
	CResizableFormView::OnDestroy();

	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pEquipStatusHis = NULL;	
}


int CEquipmentStatusHis::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	// TODO: Add your specialized creation code here
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	

	return 0;
}


void CEquipmentStatusHis::OnTrabtnSt() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_EquipStatusHisST.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second		
}


void CEquipmentStatusHis::OnTrabtnEt() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_EquipStatusHisET.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second		
}


void CEquipmentStatusHis::OnTraStarttime() 
{
	CTime myTime = lStart_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) 
	{
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_EquipStatusHisST.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}	
}


void CEquipmentStatusHis::OnTraEndtime() 
{
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;
	
	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) {
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_EquipStatusHisET.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}		
}


void CEquipmentStatusHis::OnClose() 
{
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	pParentFrame->PostMessage(WM_CLOSE,0,0);	
}


void CEquipmentStatusHis::OnClickEquipStatusHisList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CReportCtrl *pList = &m_EquipStatusHisList;

	m_ViewGIS.EnableWindow(FALSE);
	
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) m_ViewGIS.EnableWindow(TRUE);

	*pResult = 0;
}


void CEquipmentStatusHis::OnSearch() 
{


	if ((lStart_Time_In_Secs == 0) || (lEnd_Time_In_Secs == 0)) {		
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Status History";
		ErrorDlg.m_sMsg = "Please choose a date range ! ";
		ErrorDlg.DoModal();
		return;
	}

	long lTimeFrame = lEnd_Time_In_Secs - lStart_Time_In_Secs;
	
	if (lTimeFrame > TIME_RANGE_THRESHOLD) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Status History";
		ErrorDlg.m_sMsg = "Date range selected exceed 7 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();		
		return;
	}

	if (lTimeFrame < 0) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Equipment Status History";
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time! ";
		ErrorDlg.DoModal();		
		return;
	}


	//_beginthread(GetEqtStatusThread, 0, this);
   	CWinThread* pWinThread  = AfxBeginThread(GetEqtStatusThread, this);


}




void CEquipmentStatusHis::OnFilterEquipStatusHis()
{
	CReportCtrl *pList = &m_EquipStatusHisList;

	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();

	int i , iSize = aEquipStatusHisData.GetSize();
	for (i = 0; i < iSize; i++) {
		pList->InsertItem(0, aEquipStatusHisData[i].equipID, 
							aEquipStatusHisData[i].attrType,
							aEquipStatusHisData[i].attrValue,
							CMappingBuffer::ConvertTimeToString(aEquipStatusHisData[i].Time));
	}

	pList->SetRedraw(TRUE);
	// currently, do nothing
	// ...
}


void CEquipmentStatusHis::OnViewGis() 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		
		CString sEqtID;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		
		CReportCtrl *pList = &m_EquipStatusHisList;
		
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		sEqtID = pList->GetItemText(nSel, 0);
		stSendGisTAPos.sEqtID = sEqtID;	
		
		if (pFrame->m_pConnectedSock != NULL)
			pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS", stSendGisTAPos);	
	}
	else
		AfxMessageBox("GIS is not ready!");	
}


void CEquipmentStatusHis::OnFilter() 
{
	// currently, do nothing
	// ...
	// ...
	// should call OnFilterEquipStatusHis() later
}


//*YL*----------------------------------------------------------------
void CEquipmentStatusHis::OnFilePrintReport() 
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();	
}


BOOL CEquipmentStatusHis::OnPreparePrinting(CPrintInfo* pInfo) 
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}


void CEquipmentStatusHis::OnPrint(CDC* pDC, CPrintInfo* pInfo) 
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	//header
	m_PrntReport.PrintPageHeader(pDC, pInfo);
	// footer
	m_PrntReport.PrintPageFooter(pDC, pInfo);


	//column
	if (m_PrntReport.bSetListColumn == FALSE) {
		CPrntReport::ST_COLUMN stColumn;
		CArray <CPrntReport::ST_COLUMN, CPrntReport::ST_COLUMN> aColumnList;

		stColumn.sColumn = "Equipment ID";
		stColumn.iTab = 220;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Attr Type";
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Attr Value";
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Time";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}


	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
			
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_EquipStatusHisList;

		int i = 0;
		int iStart = m_PrntReport.iLineInPage * (pInfo->m_nCurPage - 1);
		int iEnd = iStart + m_PrntReport.iLineInPage;
		if (iEnd > pList->GetItemCount()) iEnd = pList->GetItemCount();

		CString str;
		CArray <CString, CString> aLine;
		for (i = iStart; i < iEnd; i++) {
			
			aLine.RemoveAll();

			str = pList->GetItemText(i, 0);
			aLine.Add(str);
			str = pList->GetItemText(i, 1);
			aLine.Add(str);
			str = pList->GetItemText(i, 2);
			aLine.Add(str);
			str = pList->GetItemText(i, 3);
			aLine.Add(str);
			
			m_PrntReport.PrintListData(pDC, pInfo, i % m_PrntReport.iLineInPage, &aLine);
		}
	}
	else {
		//err msg
		CString str = "Wrong Data !";
		m_PrntReport.PrintErrMsg(pDC, pInfo, str);
	}
		
	CResizableFormView::OnPrint(pDC, pInfo);
}


void CEquipmentStatusHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo) 
{
	CReportCtrl *pList = &m_EquipStatusHisList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";
	
	m_EquipStatusHisST.GetWindowText(sSt);
	m_EquipStatusHisET.GetWindowText(sEt);
	m_cCount.GetWindowText(sCt);

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "Data Range From <";
	sHeader += sSt + "> To <" + sEt + ">";
	sHeader += sSpc + sCt;

	m_PrntReport.sHeader = sHeader;
	
	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}
//*YL*----------------------------------------------------------------



void CEquipmentStatusHis::OnHelp() 
{
	// TODO: Add your command handler code here
		// TODO: Add your command handler code here
	HWND hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Equipment Status/Search Historical Eqt Status.htm",		
				HH_DISPLAY_TOPIC,
				NULL) ;
		// TODO: Add your command handler code here
}

void CEquipmentStatusHis::OnHelpFinder() 
{
	// TODO: Add your command handler code here
	
}

/*
  Get the Equipemnt status  Thread
  Yang xiaobo 
  01/07/2006 modified

*/
UINT CEquipmentStatusHis::GetEqtStatusThread(LPVOID pParam)
{
	BOOL bRet = FALSE;
	CString str;
	CCorbaIwClient *pCorbaClient;
	::itransport::His_Equip_Status_Seq_var Equip_Status_List;
    BOOL bCorbaResult;
	CIWErrorLog log;
	
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	
	CEquipmentStatusHis *pThis = (CEquipmentStatusHis *) pParam;
	
	try{
		
		CReportCtrl *pList = &(	pThis->m_EquipStatusHisList);
		pList->SetRedraw(FALSE);
		pList->DeleteAllItems();
		
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);
		
		str.Format("Searching in progress, please wait...");
		pThis->m_cCount.SetWindowText(str);
		
		pCorbaClient = pApp->pCorbaIW->GetIwCorbaClient();
		
		bCorbaResult = pCorbaClient->Get_Hist_EquipmentStatus(pApp->sUserID, 
			pThis->lStart_Time_In_Secs , 
			pThis->lEnd_Time_In_Secs, 
			Equip_Status_List) ; 
		
        
		if (bCorbaResult == FALSE)
		{ 
			log.InsertLog(_T("GetEqtStatusThread"), _T(" "),_T("Corba function error"));
			return 0;
        }
	    

		//  display to the GUI 
		for (CORBA::ULong i= 0; i<Equip_Status_List->length(); i++)
		{
		
			if (pFrame->m_pEquipStatusHis == NULL) return 0;

			pList->InsertItem(0, (CString)Equip_Status_List[i].equipID, 
				(CString)Equip_Status_List[i].attrType,
				(CString)Equip_Status_List[i].attrValue,
				CMappingBuffer::ConvertTimeToString(Equip_Status_List[i].dateTime/1000)
				);
		}
		
		
		if (pFrame->m_pEquipStatusHis != NULL)
		{
			pList->SetRedraw(TRUE);
			int nSize = pList->GetItemCount();
			CString str;
			str.Format("Records: %d", nSize);
			pThis->m_cCount.SetWindowText(str);
			
		
			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
			pList->SetRedraw(TRUE);
			pThis->UpdateData(FALSE);
			
		}
		
		//_endthread();
		
	}
	catch(...){
		log.InsertExceptionError(_T("GetEqtStatusThread"), _T(""));
		
	//	_endthread();
	}	

	return 1;
}
