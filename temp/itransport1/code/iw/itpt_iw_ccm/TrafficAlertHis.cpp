// TrafficAlertHis.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TrafficAlertHis.h"
#include "TrafficAlertCfgDlg.h"
#include "MainFrm.h"
#include <PROCESS.H>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#include "TrafficAlertHandling.h"
#include "SvrConnectedSock.h"
#include "TrafficAlertView.h"

const long TIME_RANGE_THRESHOLD = 30*24*3600; // 30 days limit

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertHis dialog
IMPLEMENT_DYNCREATE(CTrafficAlertHis, CResizableFormView)

CTrafficAlertHis::CTrafficAlertHis()
	: CResizableFormView(CTrafficAlertHis::IDD)
{
	//{{AFX_DATA_INIT(CTrafficAlertHis)
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CTrafficAlertHis::~CTrafficAlertHis()
{
}
void CTrafficAlertHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTrafficAlertHis)
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	//DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGis); // ver 6.31
	DDX_Control(pDX, IDC_FILTERLIST, m_TrafficAlertList);
	DDX_Control(pDX, IDC_TRABTN_ST, m_StartTimeBn);
	DDX_Control(pDX, IDC_TRABTN_ET, m_EndTimeBn);
	DDX_Control(pDX, IDC_TRA_ENDTIME, m_HisTrafficViewET);
	DDX_Control(pDX, IDC_TRA_STARTTIME, m_HisTrafficViewST);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTrafficAlertHis, CResizableFormView)
	//{{AFX_MSG_MAP(CTrafficAlertHis)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_TRABTN_ST, OnTrabtnStartTime)
	ON_BN_CLICKED(IDC_TRABTN_ET, OnTrabtnEndTime)
	ON_BN_CLICKED(IDC_TRA_STARTTIME, OnTraStartTime)
	ON_BN_CLICKED(IDC_TRA_ENDTIME, OnTraEndTime)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_BN_CLICKED(IDC_SEARCH, OnFilterSearch)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_NOTIFY(NM_CLICK, IDC_FILTERLIST, OnClickFilterlist)
	//ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis) // ver 6.31
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertHis message handlers

int CTrafficAlertHis::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CTrafficAlertHis::OnDestroy()
{
	CResizableFormView::OnDestroy();

	pFrame->m_pTrafficAlertHis=NULL;
}

void CTrafficAlertHis::OnInitialUpdate()
{
	AddResizedControl(IDC_FILTERLIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_STATIC_FROM, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_TO, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_TRA_STARTTIME, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_TRA_ENDTIME, TOP_LEFT, TOP_LEFT);

    AddResizedControl(IDC_TRABTN_ST, TOP_LEFT, TOP_LEFT);
    AddResizedControl(IDC_TRABTN_ET, TOP_LEFT, TOP_LEFT);

    AddResizedControl(IDC_SEARCH, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

    ResizeParentToFit();
	AnchorControls();
	InitFilter();

	CReportCtrl *pList = &m_TrafficAlertList;
	pList->SetGridLines(TRUE);

	pList->SetHeadings(_T("Eqt_ID, 10; Link_ID, 10; Segment_ID, 10; Status, 80; Time, 130; Alert ID, 150; Road Name,125; From, 50; To, 50; Zone, 80; Description, 250; Source, 60"));
	pList->HideHeaderColumn("Eqt_ID", TRUE);
	pList->HideHeaderColumn("Link_ID", TRUE);
	pList->HideHeaderColumn("Segment_ID", TRUE);

	if (!m_StartTimeBn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_EndTimeBn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;

	// TODO: Add your specialized code here and/or call the base class
	RECT rc;

	rc.top=0;
	rc.bottom=665;
	rc.left=0;
	rc.right=1090;  	// *1.53226

	pParentFrame->SetWindowPos(NULL, rc.left, rc.top, rc.right, rc.bottom, SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Traffic Alert History List");

	pFrame->m_pTrafficAlertHis = pParentFrame;
}

void CTrafficAlertHis::OnTrabtnStartTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_HisTrafficViewST.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second
}

void CTrafficAlertHis::OnTrabtnEndTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_HisTrafficViewET.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second
}

void CTrafficAlertHis::OnTraStartTime()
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
		m_HisTrafficViewST.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CTrafficAlertHis::OnTraEndTime()
{
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_HisTrafficViewET.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CTrafficAlertHis::OnClose()
{
	pParentFrame = (CMDIChildWnd *)GetParentFrame();
	pParentFrame->PostMessage(WM_CLOSE,0,0);
}

void CTrafficAlertHis::OnFilterSearch()
{
	if ((lStart_Time_In_Secs == 0) || (lEnd_Time_In_Secs == 0)) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Traffic Alert History";
		ErrorDlg.m_sMsg = "Please choose a date range ! ";
		ErrorDlg.DoModal();
		return;
	}

	long lTimeFrame = lEnd_Time_In_Secs - lStart_Time_In_Secs;

	if (lTimeFrame > TIME_RANGE_THRESHOLD) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Traffic Alert";
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();
		return;
	}

	if (lTimeFrame < 0 ) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Traffic Alert";
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time!";
		ErrorDlg.DoModal();
		return;
	}

	m_TrafficAlertList.SetRedraw(FALSE);
	m_TrafficAlertList.DeleteAllItems();
	m_TrafficAlertList.SetRedraw(TRUE);

	CWinThread* pWinThread  = AfxBeginThread(GetTrafficAlertHisThread, this);
}

void CTrafficAlertHis::OnFilter()
{
	CTrafficAlertCfgDlg trafficAlertCfgDlg;
	trafficAlertCfgDlg.sCaller = "His";
	if (trafficAlertCfgDlg.DoModal() == IDOK)
	{
		m_TrafficAlertList.SetRedraw(FALSE);
		OnFilterTrafficAlert();
		int nCount(0);
		nCount = m_TrafficAlertList.GetItemCount();
		CString str;
		str.Format("Records: %d", nCount);
		m_cCount.SetWindowText(str);
		m_TrafficAlertList.SetRedraw(TRUE);
		UpdateData(FALSE);
	}
}

void CTrafficAlertHis::InitFilter()
{
	CFunctionControl func_ctl;
	int iZoneID;
	unsigned int iFilter;
	
	// for zone-based user
	// initiate only selected zones for filtering
	if (func_ctl.IsZoneBased() != TRUE)
	{
		pFrame->m_Globe.trafficAlertFilterCode_Cur = ALERT_VIEW_FILTER_ALL;
	}
	else
	{
		iFilter = ALERT_VIEW_FILTER_NONE;
		
		for (int i = 0; i < pFrame->m_Globe.stInitZone.iTotalItems; i++) 
		{
			iZoneID = atoi(pFrame->m_Globe.stInitZone.sZoneID[i]);
			
			switch (iZoneID)
			{
			case TUNNEL_ZONE:
				iFilter ^= ALERT_VIEW_FILTER_TUNNEL;
				break;
			case 1:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_1;
				break;
			case 2:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_2;
				break;
			case 3:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_3;
				break;
			case 4:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_4;
				break;
			case 5:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_5;
				break;
			case 6:
				iFilter ^= ALERT_VIEW_FILTER_ZONE_6;
				break;
			case FCT_ZONE:
				iFilter ^= ALERT_VIEW_FILTER_FCT;
				break;
			case WVT_ZONE:
				iFilter ^= ALERT_VIEW_FILTER_WVT;
				break;
			case SGT_ZONE:
				iFilter ^= ALERT_VIEW_FILTER_SGT;
				break;
			case EAC_50:
				iFilter ^= ALERT_VIEW_FILTER_EAC_50;
				break;
			case EAC_51:
				iFilter ^= ALERT_VIEW_FILTER_EAC_51;
				break;
			case EAC_52:
				iFilter ^= ALERT_VIEW_FILTER_EAC_52;
				break;
			case EAC_53:
				iFilter ^= ALERT_VIEW_FILTER_EAC_53;
				break;
			case EAC_54:
				iFilter ^= ALERT_VIEW_FILTER_EAC_54;
				break;
			case EAC_55:
				iFilter ^= ALERT_VIEW_FILTER_EAC_55;
				break;
			case EAC_56:
				iFilter ^= ALERT_VIEW_FILTER_EAC_56;
				break;
			case EAC_57:
				iFilter ^= ALERT_VIEW_FILTER_EAC_57;
				break;
			case EAC_58:
				iFilter ^= ALERT_VIEW_FILTER_EAC_58;
				break;
			case EAC_59:
				iFilter ^= ALERT_VIEW_FILTER_EAC_59;
				break;
			default:
				break;
			}
		}
		
		pFrame->m_Globe.trafficAlertFilterCode_His = iFilter;
	}
}

void CTrafficAlertHis::OnFilterTrafficAlert()
{
	if ((pFrame->m_Globe.trafficAlertFilterCode_His & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_NONE)
		pFrame->m_Globe.trafficAlertFilterCode_His ^= ALERT_VIEW_FILTER_SOURCE_ALL;
	if ((pFrame->m_Globe.trafficAlertFilterCode_His & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_NONE)
		pFrame->m_Globe.trafficAlertFilterCode_His ^= ALERT_VIEW_FILTER_ZONE_ALL;

	CReportCtrl *pList = &m_TrafficAlertList;
	pList->DeleteAllItems();

	int nArrayCount = trafficAlertData.GetSize();

	unsigned int iFilter = pFrame->m_Globe.trafficAlertFilterCode_His;
	unsigned int codeFilter = ALERT_VIEW_FILTER_NONE;

	for (int nItem = 0; nItem < nArrayCount; nItem++)
	{
		codeFilter = ALERT_VIEW_FILTER_NONE;	//reset

		//	Assign bit values for comparision
		if (trafficAlertData[nItem].sSource == "AID") 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_AID;
		if ((trafficAlertData[nItem].sSource == "DET") || (trafficAlertData[nItem].sSource == "DTT"))
			codeFilter = ALERT_VIEW_FILTER_SOURCE_DET;
		if (trafficAlertData[nItem].sSource == "WCS") 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_CLA;
		if (trafficAlertData[nItem].sSource == "FCTDET") 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_FCT;   
		if (trafficAlertData[nItem].sSource == "SOS") 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_SOS;
		if (trafficAlertData[nItem].sSource == "UCD") 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_UCD;
		if (trafficAlertData[nItem].sSource == "EADET") 
			codeFilter ^= ALERT_VIEW_FILTER_SOURCE_EA;
		if ((iFilter & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_SOURCE_ALL) 
			codeFilter = ALERT_VIEW_FILTER_SOURCE_ALL;

		if (trafficAlertData[nItem].sZone == "CTE Tunnel") 
			codeFilter ^= ALERT_VIEW_FILTER_TUNNEL;
		if (trafficAlertData[nItem].sZone == "Zone 1") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_1;
		if (trafficAlertData[nItem].sZone == "Zone 2") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_2;
		if (trafficAlertData[nItem].sZone == "Zone 3") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_3;
		if (trafficAlertData[nItem].sZone == "Zone 4") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_4;
		if (trafficAlertData[nItem].sZone == "Zone 5") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_5;
		if (trafficAlertData[nItem].sZone == "Zone 6") 
			codeFilter ^= ALERT_VIEW_FILTER_ZONE_6;
      	if (trafficAlertData[nItem].sZone == "FCT") 
			codeFilter ^= ALERT_VIEW_FILTER_FCT;    
		if (trafficAlertData[nItem].sZone == "WVT") 
			codeFilter ^= ALERT_VIEW_FILTER_WVT;
		if (trafficAlertData[nItem].sZone == "SGT") 
			codeFilter ^= ALERT_VIEW_FILTER_SGT;

		if (trafficAlertData[nItem].sZone == "EAC 50") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_50;
		if (trafficAlertData[nItem].sZone == "EAC 51") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_51;
		if (trafficAlertData[nItem].sZone == "EAC 52") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_52;
		if (trafficAlertData[nItem].sZone == "EAC 53") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_53;
		if (trafficAlertData[nItem].sZone == "EAC 54") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_54;
		if (trafficAlertData[nItem].sZone == "EAC 55") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_55;
		if (trafficAlertData[nItem].sZone == "EAC 56") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_56;
		if (trafficAlertData[nItem].sZone == "EAC 57") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_57;
		if (trafficAlertData[nItem].sZone == "EAC 58") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_58;
		if (trafficAlertData[nItem].sZone == "EAC 59") 
			codeFilter ^= ALERT_VIEW_FILTER_EAC_59;

		if ((iFilter & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_ZONE_ALL) 
			codeFilter |= ALERT_VIEW_FILTER_ZONE_ALL;

		if ((codeFilter & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_NONE) 
			continue;
		if ((codeFilter & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_NONE) 
			continue;

		//	Write to report view
		if ((iFilter & codeFilter) == codeFilter) 
			UpdateViewData(nItem);
	}
}

void CTrafficAlertHis::UpdateViewData(int nItem)
{
	CReportCtrl *pList = &m_TrafficAlertList;

	pList->InsertItem(nItem, RGB(0,0,0),
							trafficAlertData[nItem].sEqtID,
							trafficAlertData[nItem].sLinkID,
							trafficAlertData[nItem].sSegmentID,
							trafficAlertData[nItem].sStatus,
							trafficAlertData[nItem].sDateTime,
							trafficAlertData[nItem].sAlertID,
							trafficAlertData[nItem].sRoadname,
							trafficAlertData[nItem].sFrom,
							trafficAlertData[nItem].sTo,
							trafficAlertData[nItem].sZone,
							trafficAlertData[nItem].sDescription,
							trafficAlertData[nItem].sSource);
}

void CTrafficAlertHis::InsertRecord(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct)
{
	CReportCtrl *pList = &m_TrafficAlertList;

	trafficAlertData.Add(trafficAlertInputStruct);

	pList->InsertItem(0, RGB(0,0,0),
								trafficAlertInputStruct.sEqtID,
								trafficAlertInputStruct.sLinkID,
								trafficAlertInputStruct.sSegmentID,
								trafficAlertInputStruct.sStatus,
								trafficAlertInputStruct.sDateTime,
								trafficAlertInputStruct.sAlertID,
								trafficAlertInputStruct.sRoadname,
								trafficAlertInputStruct.sFrom,
								trafficAlertInputStruct.sTo,
								trafficAlertInputStruct.sZone,
								trafficAlertInputStruct.sDescription,
								trafficAlertInputStruct.sSource);
}

void CTrafficAlertHis::OnClickFilterlist(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_TrafficAlertList;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) //m_ViewGis.EnableWindow(TRUE); //ver 6.31

	*pResult = 0;
}

void CTrafficAlertHis::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		CReportCtrl *pList = &m_TrafficAlertList;
		CString sEqtID, sSource;
		
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		if (nSel >= 0) {
			sSource = pList->GetItemText(nSel, T_ALERT_COLUMN_SOURCE);
			sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_EQT_ID); //DET,WCS,SOS
			if (sSource == "UCD") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_LINK_ID);
			if (sSource == "AID") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_SEGMENT_ID);
			
			GisProtocol::SendGisTAlertPos stSendGisTAlertPos;
			stSendGisTAlertPos.iTotalItems = 2;
			stSendGisTAlertPos.sEqtID = sEqtID;
			stSendGisTAlertPos.sEqtType = sSource;
			
			BOOL bViewGIS = FALSE;
			if(pFrame->m_pConnectedSock != NULL) {
				bViewGIS = pFrame->m_pConnectedSock->SendTechnicalAlertPos(stSendGisTAlertPos);
			}
		}
	}
	else
		AfxMessageBox("GIS is not ready!");
}

void CTrafficAlertHis::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	CResizableFormView::OnFilePrint();
}

BOOL CTrafficAlertHis::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CTrafficAlertHis::OnPrint(CDC* pDC, CPrintInfo* pInfo)
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	m_PrntReport.PrintPageHeader(pDC, pInfo);
	m_PrntReport.PrintPageFooter(pDC, pInfo);

	//column
	if (m_PrntReport.bSetListColumn == FALSE) {
		CPrntReport::ST_COLUMN stColumn;
		CArray <CPrntReport::ST_COLUMN, CPrntReport::ST_COLUMN> aColumnList;

		stColumn.sColumn = "Status";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Time";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Alert ID";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Road Name";
		stColumn.iTab = 125;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "From";
		stColumn.iTab = 50;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "To";
		stColumn.iTab = 50;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Zone";
		stColumn.iTab = 50;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Source";
		stColumn.iTab = 50;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_TrafficAlertList;

		int i = 0;
		int iStart = m_PrntReport.iLineInPage * (pInfo->m_nCurPage - 1);
		int iEnd = iStart + m_PrntReport.iLineInPage;
		if (iEnd > pList->GetItemCount()) iEnd = pList->GetItemCount();

		CString str;
		CArray <CString, CString> aLine;
		for (i = iStart; i < iEnd; i++) {
			aLine.RemoveAll();

			str = pList->GetItemText(i, 3);
			aLine.Add(str);
			str = pList->GetItemText(i, 4);
			aLine.Add(str);
			str = pList->GetItemText(i, 5);
			aLine.Add(str);
			str = pList->GetItemText(i, 6);
			aLine.Add(str);
			str = pList->GetItemText(i, 7);
			aLine.Add(str);
			str = pList->GetItemText(i, 8);
			aLine.Add(str);
			str = pList->GetItemText(i, 9);
			aLine.Add(str);
			str = pList->GetItemText(i, 10);
			aLine.Add(str);
			str = pList->GetItemText(i, 11);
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

void CTrafficAlertHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_TrafficAlertList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";

	m_HisTrafficViewST.GetWindowText(sSt);
	m_HisTrafficViewET.GetWindowText(sEt);
	m_cCount.GetWindowText(sCt);

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "Data Range From <";
	sHeader += sSt + "> To <" + sEt + ">";
	sHeader += sSpc + sCt;

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}

void CTrafficAlertHis::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Traffic alert/Search Historical Traffic Alerts.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

void CTrafficAlertHis::OnHelpFinder()
{
	OnHelp();
}

/***********************************************************
  Get Traffic Alert Thread
  Yang xiaobo

  01/07/2006
***********************************************************/
UINT CTrafficAlertHis::GetTrafficAlertHisThread(LPVOID pParam)
{
	CTrafficAlertHis *pThis = (CTrafficAlertHis*) pParam;
	CString str;

	CString sAlertSource;
	BOOL bRet = TRUE;
	CIWErrorLog log;

	try{
	CReportCtrl *pList = &(pThis->m_TrafficAlertList);

	pThis->m_TrafficAlertList.SetRedraw(FALSE);
	pThis->trafficAlertData.RemoveAll();

	pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);

	str.Format("Searching in progress, please wait...");

	pThis->m_cCount.SetWindowText(str);

	sAlertSource = "EA";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet  = FALSE;

	sAlertSource = "AID";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet  = FALSE;

	sAlertSource = "DET";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet = FALSE;

	sAlertSource = "SOS";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet = FALSE;

	sAlertSource = "CLA";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet = FALSE;

	sAlertSource = "UCD";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				sAlertSource,
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet = FALSE;

	sAlertSource = "FCT";
	if (TrafficAlertHandling::GetHistTrafficAlerts(
				"ST",
				pThis->lStart_Time_In_Secs,
				pThis->lEnd_Time_In_Secs) == FALSE) bRet  = FALSE;


	pThis->OnFilterTrafficAlert();

	int nCount(0);
	nCount = pThis->m_TrafficAlertList.GetItemCount();

	str.Format("Records: %d", nCount);

	if (pThis->pFrame->m_pTrafficAlertHis != NULL)
	{
		pThis->m_TrafficAlertList.SetRedraw(TRUE);
		pThis->m_cCount.SetWindowText(str);
		pThis->UpdateData(FALSE);
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
	}

	// _endthread();
	}

	catch(...) {
		log.InsertExceptionError(_T("GetTrafficAlertHisThread"), _T(""));
	//	_endthread();
	}

  return 1;
}
