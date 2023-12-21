// TrafficAlertView.cpp : implementation file
//

#include "stdafx.h"
#include "afxtempl.h"
#include "IW.h"
#include "TrafficAlertView.h"
#include "TrafficAlertCfgDlg.h"
#include "MainFrm.h"
#include "FunctionControl.h"
#include "IWErrorLog.h"
#include "TrafficAlertSnapshot.h"

//WSJ
#include "TrafficAlertHandling.h"

#include "MonitorList.h"		//*YL*
#include "SvrConnectedSock.h"	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define		REQUEST_FAILED				-1
#define     CAM_NOT_FOUND               -10

static CIWErrorLog Log;

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertView

IMPLEMENT_DYNCREATE(CTrafficAlertView, CResizableFormView)

CTrafficAlertView::CTrafficAlertView()
: CResizableFormView(CTrafficAlertView::IDD), snapshotDlg(NULL)
{
	//{{AFX_DATA_INIT(CTrafficAlertView)
	m_sCount = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	m_bSnapshotDlgOpen = false;
}

CTrafficAlertView::~CTrafficAlertView()
{
}

void CTrafficAlertView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTrafficAlertView)
	DDX_Control(pDX, IDC_VIEW_GIS, m_BtnViewGis);
	DDX_Control(pDX, IDC_CAMERA, m_BtnCamera);
	DDX_Control(pDX, IDC_ACK_UNVERIFIED, m_AckUnverified);
	DDX_Control(pDX, IDC_ACK_TRUE, m_AckTrue);
	DDX_Control(pDX, IDC_ACK_FALSE, m_AckFalse);
	DDX_Control(pDX, IDC_TRAFFIC_ALERT_LIST, m_TrafficAlertList);
	DDX_Text(pDX, IDC_COUNT, m_sCount);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTrafficAlertView, CResizableFormView)
	//{{AFX_MSG_MAP(CTrafficAlertView)
	ON_WM_CREATE()
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_WM_DESTROY()
	ON_NOTIFY(NM_CLICK, IDC_TRAFFIC_ALERT_LIST, OnClickTrafficAlertList)
	ON_BN_CLICKED(IDC_ACK_FALSE, OnAckFalse)
	ON_BN_CLICKED(IDC_ACK_TRUE, OnAckTrue)
	ON_BN_CLICKED(IDC_ACK_UNVERIFIED, OnAckUnverified)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_CAMERA, OnCamera)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_MESSAGE(WM_SNAPSHOT_CLOSED, OnSnapshotDlgClosed)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTrafficAlertView diagnostics

#ifdef _DEBUG
	void CTrafficAlertView::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CTrafficAlertView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CTrafficAlertView message handlers

void CTrafficAlertView::OnInitialUpdate()
{
	AddResizedControl(IDC_TRAFFIC_ALERT_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_VIEW_GIS, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_CAMERA, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_ACK_TRUE, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_ACK_FALSE, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_ACK_UNVERIFIED, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_FILTER, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

	ResizeParentToFit();
	AnchorControls();

	pParentFrame->SetWindowPos(NULL,RightBottom.left,RightBottom.top,RightBottom.right,RightBottom.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Traffic Alert List");

	pFrame->m_pTrafficAlertView=pParentFrame;
	InitList();
	trafficAlertData.RemoveAll();

	bInitDlg = TRUE;
	bSingleAlert = FALSE;
	m_TrafficAlertList.SetRedraw(FALSE);
	if (TrafficAlertHandling::GetCurrentTrafficAlerts() != TRUE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Traffic Alert";
		ErrorDlg.m_sMsg = "Current traffic alerts load failed ! ";
		ErrorDlg.DoModal();
	}
	m_TrafficAlertList.SetRedraw(TRUE);
	bSingleAlert = TRUE;
	InitFilter();
	OnFilterTrafficAlert();
	rUpdateAlert = 0;
	bInitDlg = FALSE;

	int nRec = m_TrafficAlertList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

int CTrafficAlertView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CTrafficAlertView::OnFilter()
{
	CTrafficAlertCfgDlg trafficAlertCfgDlg;
	trafficAlertCfgDlg.sCaller = "Cur";
	if (trafficAlertCfgDlg.DoModal()==IDOK)
		OnFilterTrafficAlert();

	int nRec = m_TrafficAlertList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTrafficAlertView::InitList()
{
	CReportCtrl *pList = &m_TrafficAlertList;
	pList->SetGridLines(TRUE);

	pList->SetHeadings(_T("Eqt_ID, 10; Link_ID, 10; Segment_ID, 10; Status, 50; Time, 80; Alert ID, 80; Road Name,90; From, 50; To, 50; Zone, 70; Description, 90; Source, 60"));
	pList->HideHeaderColumn("Eqt_ID", TRUE);
	pList->HideHeaderColumn("Link_ID", TRUE);
	pList->HideHeaderColumn("Segment_ID", TRUE);

	m_AckFalse.EnableWindow(FALSE);
	m_AckTrue.EnableWindow(FALSE);
	m_AckUnverified.EnableWindow(FALSE);
	m_BtnViewGis.EnableWindow(FALSE);
	m_BtnCamera.EnableWindow(FALSE);
}

void CTrafficAlertView::UponReceiptOfAck(const char* alert_id, long ack_date, char qualif)
{
	CReportCtrl *pList=&m_TrafficAlertList;

	CString sAlertId(alert_id);
	CString sStatus = "ACK";
	int i, iCt;

	if (qualif == 'T') sStatus = "TRUE";
	if (qualif == 'F') sStatus = "FALSE";
	if (qualif == 'U') sStatus = "UNVERIFIED";

	iCt = pList->GetItemCount();
	for (i = 0; i < iCt; i++) {
		if (sAlertId == pList->GetItemText(i, T_ALERT_COLUMN_TRAFFIC_ALERT_ID)) {
			pList->SetItemColor(i, RGB(0,0,0));
			pList->SetItemText(i, T_ALERT_COLUMN_STATUS, sStatus);
			break;
		}
	}

	iCt = trafficAlertData.GetSize();
	for (i = 0; i < iCt; i++) {
		if (trafficAlertData[i].sAlertID == sAlertId) {
			trafficAlertData[i].sStatus = sStatus;
			trafficAlertData[i].lAckDate = ack_date;
			trafficAlertData[i].cQualif = qualif;
			break;
		}
	}

	//control Beacon display
	pFrame->SetAlert(false); //off Beacon
	for (i = 0; i < iCt; i++) {
		if (trafficAlertData[i].sStatus.CompareNoCase("Open") == 0) {
			pFrame->SetAlert(true); //on Beacon
			break;
		}
	}
}

void CTrafficAlertView::UpdateViewData(int nItem)
{
	COLORREF bCurColor;
	CString source;			//WangDa added for WVT version
	CReportCtrl *pList = &m_TrafficAlertList;

	if (pList == NULL)
		return;

	if (trafficAlertData[nItem].sStatus.CompareNoCase("Open") == 0)
		bCurColor = RGB(255,0,0);
	else
		bCurColor = RGB(0,0,0);
	
	if (trafficAlertData[nItem].sSource == "FCTDET" || trafficAlertData[nItem].sSource == "WVTDET" || trafficAlertData[nItem].sSource == "SGTDET")	//WangDa added for WVT version//Zhenbiao modified for SGT version
	{
		source = "STDET";	
	} else {
		source = trafficAlertData[nItem].sSource;
	}

	pList->InsertItem(0, bCurColor,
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
			source);					//WangDa modified for WVT version

	int nRec = m_TrafficAlertList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

BOOL CTrafficAlertView::IsTrafficAlertShown(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct)
{
	try
	{
		if ((pFrame->m_Globe.trafficAlertFilterCode_Cur & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_NONE)
			pFrame->m_Globe.trafficAlertFilterCode_Cur ^= ALERT_VIEW_FILTER_SOURCE_ALL;
		if ((pFrame->m_Globe.trafficAlertFilterCode_Cur & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_NONE)
			pFrame->m_Globe.trafficAlertFilterCode_Cur ^= ALERT_VIEW_FILTER_ZONE_ALL;
		
		unsigned int iFilter = pFrame->m_Globe.trafficAlertFilterCode_Cur;
		unsigned int codeFilter = ALERT_VIEW_FILTER_NONE;

		if (trafficAlertInputStruct.sSource == "AID") codeFilter = ALERT_VIEW_FILTER_SOURCE_AID;
		if (trafficAlertInputStruct.sSource == "DET") codeFilter = ALERT_VIEW_FILTER_SOURCE_DET;
		if (trafficAlertInputStruct.sSource == "WCS") codeFilter = ALERT_VIEW_FILTER_SOURCE_CLA;

		if (trafficAlertInputStruct.sSource == "FCTDET") codeFilter = ALERT_VIEW_FILTER_SOURCE_FCT;
		if (trafficAlertInputStruct.sSource == "SOS") codeFilter = ALERT_VIEW_FILTER_SOURCE_SOS; 
		if (trafficAlertInputStruct.sSource == "UCD") codeFilter = ALERT_VIEW_FILTER_SOURCE_UCD;
		if (trafficAlertInputStruct.sSource == "EADET") codeFilter ^= ALERT_VIEW_FILTER_SOURCE_EA;
		if ((iFilter & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_SOURCE_ALL) codeFilter = ALERT_VIEW_FILTER_SOURCE_ALL;
		if (trafficAlertInputStruct.sZone == "CTE Tunnel") codeFilter ^= ALERT_VIEW_FILTER_TUNNEL;

		if (trafficAlertInputStruct.sZone == "FCT") codeFilter ^= ALERT_VIEW_FILTER_FCT;          
		if (trafficAlertInputStruct.sZone == "WVT") codeFilter ^= ALERT_VIEW_FILTER_WVT;
		if (trafficAlertInputStruct.sZone == "SGT") codeFilter ^= ALERT_VIEW_FILTER_SGT;
		if (trafficAlertInputStruct.sZone == "Zone 1") codeFilter ^= ALERT_VIEW_FILTER_ZONE_1;
		if (trafficAlertInputStruct.sZone == "Zone 2") codeFilter ^= ALERT_VIEW_FILTER_ZONE_2;
		if (trafficAlertInputStruct.sZone == "Zone 3") codeFilter ^= ALERT_VIEW_FILTER_ZONE_3;
		if (trafficAlertInputStruct.sZone == "Zone 4") codeFilter ^= ALERT_VIEW_FILTER_ZONE_4;
		if (trafficAlertInputStruct.sZone == "Zone 5") codeFilter ^= ALERT_VIEW_FILTER_ZONE_5;
		if (trafficAlertInputStruct.sZone == "Zone 6") codeFilter ^= ALERT_VIEW_FILTER_ZONE_6;

		if (trafficAlertInputStruct.sZone == "EAC 50") codeFilter ^= ALERT_VIEW_FILTER_EAC_50;
		if (trafficAlertInputStruct.sZone == "EAC 51") codeFilter ^= ALERT_VIEW_FILTER_EAC_51;
		if (trafficAlertInputStruct.sZone == "EAC 52") codeFilter ^= ALERT_VIEW_FILTER_EAC_52;
		if (trafficAlertInputStruct.sZone == "EAC 53") codeFilter ^= ALERT_VIEW_FILTER_EAC_53;
		if (trafficAlertInputStruct.sZone == "EAC 54") codeFilter ^= ALERT_VIEW_FILTER_EAC_54;
		if (trafficAlertInputStruct.sZone == "EAC 55") codeFilter ^= ALERT_VIEW_FILTER_EAC_55;
		if (trafficAlertInputStruct.sZone == "EAC 56") codeFilter ^= ALERT_VIEW_FILTER_EAC_56;
		if (trafficAlertInputStruct.sZone == "EAC 57") codeFilter ^= ALERT_VIEW_FILTER_EAC_57;
		if (trafficAlertInputStruct.sZone == "EAC 58") codeFilter ^= ALERT_VIEW_FILTER_EAC_58;
		if (trafficAlertInputStruct.sZone == "EAC 59") codeFilter ^= ALERT_VIEW_FILTER_EAC_59;

		if ((iFilter & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_ZONE_ALL) codeFilter |= ALERT_VIEW_FILTER_ZONE_ALL;

		if ((codeFilter & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_NONE)
		{
			return FALSE;
		}
		
		if ((codeFilter & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_NONE)
		{
			return FALSE;
		}
		

		if ((iFilter & codeFilter) == codeFilter)
		{
			return TRUE;
		}

		return FALSE;
	}
	catch(...)
	{
		CIWErrorLog LOG;
		LOG.InsertExceptionError(_T("CTrafficAlertView::IsTrafficAlertShown()"), _T(""));
		return FALSE;
	}
}

void CTrafficAlertView::InitFilter()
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

		pFrame->m_Globe.trafficAlertFilterCode_Cur = iFilter;
	}
}

void CTrafficAlertView::OnFilterTrafficAlert()
{
	try
	{
		if ((pFrame->m_Globe.trafficAlertFilterCode_Cur & ALERT_VIEW_FILTER_SOURCE_ALL) == ALERT_VIEW_FILTER_NONE)
			pFrame->m_Globe.trafficAlertFilterCode_Cur ^= ALERT_VIEW_FILTER_SOURCE_ALL;
		if ((pFrame->m_Globe.trafficAlertFilterCode_Cur & ALERT_VIEW_FILTER_ZONE_ALL) == ALERT_VIEW_FILTER_NONE)
			pFrame->m_Globe.trafficAlertFilterCode_Cur ^= ALERT_VIEW_FILTER_ZONE_ALL;

		CReportCtrl *pList = &m_TrafficAlertList;
		pList->DeleteAllItems();
		int nArrayCount = trafficAlertData.GetSize();

		unsigned int iFilter = pFrame->m_Globe.trafficAlertFilterCode_Cur;
		unsigned int codeFilter = ALERT_VIEW_FILTER_NONE;

		for (int nItem = 0; nItem < nArrayCount; nItem++)
		{
			codeFilter = ALERT_VIEW_FILTER_NONE;	//reset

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

			if (trafficAlertData[nItem].sZone == "FCT") 
				codeFilter ^= ALERT_VIEW_FILTER_FCT;          
			if (trafficAlertData[nItem].sZone == "WVT") 
				codeFilter ^= ALERT_VIEW_FILTER_WVT;		  //WangDa added for WVT version
			if (trafficAlertData[nItem].sZone == "SGT") 
				codeFilter ^= ALERT_VIEW_FILTER_SGT;		  //Zhenbiao modified for SGT version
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
	catch(...)
	{
		CIWErrorLog LOG;
		LOG.InsertExceptionError(_T("TrafficAlertView::OnFilterTrafficAlert()"), _T(""));
	}

	int nRec = m_TrafficAlertList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CTrafficAlertView::OnDestroy()
{
	CResizableFormView::OnDestroy();
	pFrame->m_pTrafficAlertView=NULL;
	pFrame->SetAlert(false);
}

void CTrafficAlertView::OnClickTrafficAlertList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_TrafficAlertList;

	m_AckFalse.EnableWindow(FALSE);
	m_AckTrue.EnableWindow(FALSE);
	m_AckUnverified.EnableWindow(FALSE);
	m_BtnViewGis.EnableWindow(FALSE);
	m_BtnCamera.EnableWindow(FALSE);

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {

		m_BtnViewGis.EnableWindow(TRUE);

		CString sAlertId = pList->GetItemText(nSel, T_ALERT_COLUMN_TRAFFIC_ALERT_ID);
		CString sAlertStatus = pList->GetItemText(nSel, T_ALERT_COLUMN_STATUS);
		CString sAlertSource = pList->GetItemText(nSel, T_ALERT_COLUMN_SOURCE);
		CString sAlertZoneID = pList->GetItemText(nSel, T_ALERT_COLUMN_ZONE);
		Log.TraceFormat("CTrafficAlertView::OnClickTrafficAlertList",
			"AlertId - [%s], Status - [%s], Source - [%s], ZoneId - [%s]",
			sAlertId, sAlertStatus, sAlertSource, sAlertZoneID);

		if (GetImageFileName(sAlertId).CompareNoCase("") != 0)
		{
			m_BtnCamera.EnableWindow(TRUE);
		}

		if (sAlertStatus.CompareNoCase("Open") == 0) {
			//management right control
			BOOL bOP = FALSE;
			CFunctionControl m_FunctionControl;

			if (m_FunctionControl.IsFunctionValid("MANAGE_TRAFFIC_ALERT") == TRUE) {
				int rZoneID = -1;
				rZoneID = ZoneManager::GetZoneId(sAlertZoneID);

				bOP = m_FunctionControl.IsZoneMatched(rZoneID);

				if (sAlertSource.CompareNoCase("UCD") == 0) {
					if ((bOP == TRUE) && (pFrame->bCurrentGlide_Status == TRUE)) {
						m_AckFalse.EnableWindow(TRUE);
						m_AckTrue.EnableWindow(TRUE);
						m_AckUnverified.EnableWindow(TRUE);
					}
				}
				else if (sAlertSource.CompareNoCase("AID") == 0) {
					m_AckFalse.EnableWindow(TRUE);
					m_AckTrue.EnableWindow(TRUE);
					m_AckUnverified.EnableWindow(TRUE);
				}
				else if ((bOP == TRUE)) {
					if (sAlertSource.CompareNoCase("FCTDET") == 0) {    
						if (pFrame->bCurrentST_Status == TRUE) {
							m_AckFalse.EnableWindow(TRUE);
							m_AckTrue.EnableWindow(TRUE);
							m_AckUnverified.EnableWindow(TRUE);
						}
					}
					else if ((sAlertSource.CompareNoCase("EADET") == 0) ||
							(sAlertSource.CompareNoCase("EA") == 0))
					{
						if (pFrame->bCurrentEA_Status == TRUE) {
							m_AckFalse.EnableWindow(TRUE);
							m_AckTrue.EnableWindow(TRUE);
							m_AckUnverified.EnableWindow(TRUE);
							m_BtnCamera.EnableWindow(TRUE);
						}
					}
					else  {
						if (pFrame->bCurrentEmas_Status == TRUE) {
							m_AckFalse.EnableWindow(TRUE);
							m_AckTrue.EnableWindow(TRUE);
							m_AckUnverified.EnableWindow(TRUE);
						}
					}
				}
			}
		}
	}

	*pResult = 0;
}

void CTrafficAlertView::InsertRecord(CGlobeVar::ST_TrafficAlertData trafficAlertInputStruct)
{
	CReportCtrl *pList = &m_TrafficAlertList;
	trafficAlertData.Add(trafficAlertInputStruct);
	COLORREF bCurColor;

	if (rUpdateAlert != 1) {
		if (trafficAlertInputStruct.sStatus.CompareNoCase("Open") == 0)
		{
			bCurColor = RGB(255,0,0);
			pFrame->SetAlert(true);
		}
		else
		{
			bCurColor = RGB(0,0,0);
		}
		
		/*int count = pList->GetItemCount();												//WangDa added for change request
		for (int i=0;i<count;i++){
			if (trafficAlertInputStruct.sEqtID == pList->GetItemText(i, T_ALERT_COLUMN_EQT_ID)){
				
				//send ack
				if (TrafficAlertHandling::TrafficAlert_Ack((LPCTSTR)pList->GetItemText(i, T_ALERT_COLUMN_TRAFFIC_ALERT_ID), 'U') == FALSE) {
					IWErrorMsgDlg ErrorDlg;
					ErrorDlg.m_sTitle = "Traffic Alert";
					ErrorDlg.m_sMsg = "Traffic alert <ID: " + pList->GetItemText(i, T_ALERT_COLUMN_TRAFFIC_ALERT_ID) + "> acknowledge failed ! ";
					ErrorDlg.DoModal();
				}
				else {
					m_AckFalse.EnableWindow(FALSE);
					m_AckTrue.EnableWindow(FALSE);
					m_AckUnverified.EnableWindow(FALSE);
					
					RefreshGIS();
				}
			}
		}*/
		
		if (IsTrafficAlertShown(trafficAlertInputStruct))
		{
			pList->InsertItem(0, bCurColor,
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
		else
		{
			Log.TraceFormat(
				"CTrafficAlertView::InsertRecord",
				"Record filtered out: EqtId - [%s], Zone - [%s], Source - [%s]",
				trafficAlertInputStruct.sEqtID,
				trafficAlertInputStruct.sZone,
				trafficAlertInputStruct.sSource);
		}
	}

	pList->EnsureVisible(0, TRUE);
	pList->SetItemState(0, LVIS_SELECTED|LVIS_FOCUSED, LVIS_SELECTED|LVIS_FOCUSED);

	if (bInitDlg != TRUE) RefreshGIS(
		trafficAlertInputStruct.sSource,
		trafficAlertInputStruct.sEqtID,
		trafficAlertInputStruct.sLinkID,
		trafficAlertInputStruct.sSegmentID);
}

void CTrafficAlertView::DeleteClosedAlerts()
{
	CReportCtrl *pList = &m_TrafficAlertList;
	CIWErrorLog log;

	try{
		pFrame->SetAlert(false);	//off Beacon

		int nArrayCount = trafficAlertData.GetSize();
		for (int nItem = nArrayCount - 1; nItem >= 0; nItem--)
		{
			if (trafficAlertData[nItem].sStatus.CompareNoCase("OPEN") != 0) {
				time_t tm;
				time(&tm);
				{
					//remove the alert record in local buffer
					CString alert_id = trafficAlertData[nItem].sAlertID;
					trafficAlertData.RemoveAt(nItem);

					//remove the alert record in report list
					int cnt = pList->GetItemCount();
					for (int i = 0; i < cnt; i++) {
						if (alert_id == pList->GetItemText(i, T_ALERT_COLUMN_TRAFFIC_ALERT_ID)) {
							pList->DeleteItem(i);
							//disable the Ack buttons if no "Open" record is selected
							int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
							if ((nSel < 0) || (pList->GetItemText(nSel, T_ALERT_COLUMN_STATUS).CompareNoCase("Open") != 0)) {
								m_BtnViewGis.EnableWindow(FALSE);
								m_BtnCamera.EnableWindow(FALSE);
							}
							break;
						}
					}

				}
			}
			else {
				pFrame->SetAlert(true);	//on Beacon
			}
		}
		int nRec = m_TrafficAlertList.GetItemCount();
		m_sCount.Format("%d", nRec);
		UpdateData(FALSE);

	}
	catch(...)
	{
		log.InsertExceptionError(_T("CTrafficAlertView::DeleteClosedAlerts()"), _T("Exception occur"));
	}
}

void CTrafficAlertView::OnAckTrue()
{
	char cAckType = 'T';	//true
	AlertAcknowledge(cAckType);
}

void CTrafficAlertView::OnAckFalse()
{
	char cAckType = 'F';	//false
	AlertAcknowledge(cAckType);
}

void CTrafficAlertView::OnAckUnverified()
{
	char cAckType = 'U';	//unverified
	AlertAcknowledge(cAckType);
}

void CTrafficAlertView::AlertAcknowledge(char cAckType)
{
	CReportCtrl *pList=&m_TrafficAlertList;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0) return;

	CString alert_id = pList->GetItemText(nSel, T_ALERT_COLUMN_TRAFFIC_ALERT_ID);
	CString source = pList->GetItemText(nSel, T_ALERT_COLUMN_SOURCE);

	//check link status for EMAS
	if ((source == "DET") || (source == "SOS") || (source == "WCS")) {

		if (pFrame->bCurrentEmas_Status == false)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "EMAS system link error, cannot send the remote control command";
			Dlg.nType = 1;
			Dlg.DoModal();
			return;
		}
	}

	//check link status for Short Tunnel FCT/WVT
	if ((source == "FCTDET") || (source =="WVTDET") || (source =="SGTDET")) {                 //WangDa modified for WVT version
		
		if (pFrame->bCurrentST_Status == false)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "ST system link error, can not do it";
			Dlg.nType = 1;
			Dlg.DoModal();
			return;
		}
	}

	if (source == "EADET") {
		if (pFrame->bCurrentEA_Status == false)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "EA system link error, can not Ack";
			Dlg.nType = 1;
			Dlg.DoModal();
			return;
		}
	}

	//send ack
	if (TrafficAlertHandling::TrafficAlert_Ack((LPCTSTR)alert_id, cAckType) == FALSE) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Traffic Alert";
		ErrorDlg.m_sMsg = "Traffic alert <ID: " + alert_id + "> acknowledge failed ! ";
		ErrorDlg.DoModal();
	}
	else {
		m_AckFalse.EnableWindow(FALSE);
		m_AckTrue.EnableWindow(FALSE);
		m_AckUnverified.EnableWindow(FALSE);

		RefreshGIS();
	}
}

BOOL CTrafficAlertView::IsUpdateNeeded(CString sID)
{
	BOOL bRet = FALSE;
	CReportCtrl *pList = &m_TrafficAlertList;
	int i, j;
	int iSize = trafficAlertData.GetSize();
	rUpdateAlert = 0;

	for (i = 0; i < iSize; i++) {
		if (trafficAlertData[i].sAlertID.Compare(sID) == 0) {
			if (trafficAlertData[i].sStatus.CompareNoCase("Open") == 0) {

				trafficAlertData.RemoveAt(i);
				rUpdateAlert ++;			//update, here rUpdateAlert = 1

				int iCt = pList->GetItemCount();
				for (j = 0; j < iCt; j++) {
					if (pList->GetItemText(j, T_ALERT_COLUMN_TRAFFIC_ALERT_ID).Compare(sID) == 0) {
						pList->DeleteItem(j);
						rUpdateAlert ++;	//update & need to be displayed, here rUpdateAlert = 2
						break;
					}
				}

				bRet = TRUE;
			}
			break;
		}
	}

	return bRet;
}

CString CTrafficAlertView::GetImageFileName(CString sAlertId)
{
	CIWErrorLog log;
	log.TraceFormat("CTrafficAlertView::GetImageFileName", "Start. AlertId - [%s]", sAlertId);

	CString name = "";
	for (int i = 0; i < trafficAlertData.GetSize(); i++)
	{
		CGlobeVar::ST_TrafficAlertData data = trafficAlertData.GetAt(i);
		if (sAlertId.CompareNoCase(data.sAlertID) == 0)
		{
			name = data.sImageFileName;
		}
	}

	log.TraceFormat("CTrafficAlertView::GetImageFileName", "AlertId - [%s], Name - [%s]", sAlertId, name);
	return name;
}

void CTrafficAlertView::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		CReportCtrl *pList = &m_TrafficAlertList;
		CString sEqtID, sSource;
		
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		if (nSel >= 0) {
			
			sSource = pList->GetItemText(nSel, T_ALERT_COLUMN_SOURCE);
			sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_EQT_ID); //DET,CLA(WCS),SOS
			if (sSource == "UCD") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_LINK_ID);
			if (sSource == "AID") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_SEGMENT_ID);
			
			GisProtocol::SendGisTAlertPos stSendGisTAlertPos;
			stSendGisTAlertPos.iTotalItems = 2;
			stSendGisTAlertPos.sEqtID = sEqtID;
			
			if(sSource == "STDET"){
				sSource = "FCTDET";
			}
			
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

void CTrafficAlertView::RefreshGIS()
{
	CReportCtrl *pList = &m_TrafficAlertList;
	CString sEqtID, sSource;

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel >= 0) {

		sSource = pList->GetItemText(nSel, T_ALERT_COLUMN_SOURCE);
		sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_EQT_ID); //DET,CLA(WCS),SOS
		if (sSource == "UCD") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_LINK_ID);
		if (sSource == "AID") sEqtID = pList->GetItemText(nSel, T_ALERT_COLUMN_SEGMENT_ID);

		GisProtocol::SendGisTAlertPos stSendGisTAlertPos;
		stSendGisTAlertPos.iTotalItems = 2;
		stSendGisTAlertPos.sEqtID = sEqtID;
		stSendGisTAlertPos.sEqtType = sSource;

		BOOL bViewGIS = FALSE;
		if(pFrame->m_pConnectedSock != NULL) {
			bViewGIS = pFrame->m_pConnectedSock->RefreshTrafficAlertPos(stSendGisTAlertPos);
		}
	}
}

void CTrafficAlertView::RefreshGIS(CString sSource, CString sEqtId, CString sLinkId, CString sSegmentId)
{
	if (sSource == "UCD")
	{
		sEqtId = sLinkId;
	}
	else if (sSource == "AID")
	{
		sEqtId = sSegmentId;
	}

	GisProtocol::SendGisTAlertPos stSendGisTAlertPos;
	stSendGisTAlertPos.iTotalItems = 2;
	stSendGisTAlertPos.sEqtID = sEqtId;
	stSendGisTAlertPos.sEqtType = sSource;

	BOOL bViewGIS = FALSE;
	if(pFrame->m_pConnectedSock != NULL) {
		bViewGIS = pFrame->m_pConnectedSock->RefreshTrafficAlertPos(stSendGisTAlertPos);
	}
}

void CTrafficAlertView::OnCamera()
{
	CIWErrorLog log;
	log.Message("CTrafficAlertView::OnCamera()", "Starts");
	if ((m_bSnapshotDlgOpen) || (snapshotDlg != NULL))
	{
		AfxMessageBox("Please close the current Image snapshot dialog first");
		return;
	}
	int nSel = m_TrafficAlertList.GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0){
		return;
	}

	CString sAlertId = m_TrafficAlertList.GetItemText(nSel, T_ALERT_COLUMN_TRAFFIC_ALERT_ID);
	CString sAlertSource = m_TrafficAlertList.GetItemText(nSel, T_ALERT_COLUMN_SOURCE);

	snapshotDlg = new TrafficAlertSnapshot(this);
	if (snapshotDlg != NULL)
	{
		snapshotDlg->Create(TrafficAlertSnapshot::IDD);
		snapshotDlg->ShowWindow(SW_SHOW);
		m_BtnCamera.EnableWindow(FALSE);
		m_bSnapshotDlgOpen = true;

		if (sAlertSource.CompareNoCase("DTT") == 0)
		{
			::itransport::byteSeq fileBytes = TrafficAlertHandling::GetEmasSnapshot(sAlertId);
			TrafficAlertSnapshot::SaveSnapShot(fileBytes);
			pFrame->m_Globe.SetSnapshotStatus(true);
		}
		else
		{
			TrafficAlertHandling::GetSnapshot(sAlertId);
		}
	}
	log.Message("CTrafficAlertView::OnCamera()", "Ends");
}

void CTrafficAlertView::ReloadTrafficAlert()
{
	CIWErrorLog log;
	log.Message("CTrafficAlertView::ReloadTrafficAlert()", "Starts");
	CReportCtrl *pList=&m_TrafficAlertList;
	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();
	trafficAlertData.RemoveAll();
	bSingleAlert = FALSE;

	try{
		if (TrafficAlertHandling::GetCurrentTrafficAlerts() != TRUE) {
			IWErrorMsgDlg ErrorDlg;
			ErrorDlg.m_sTitle = "Traffic Alert";
			ErrorDlg.m_sMsg = "Current traffic alerts load failed ! ";
			ErrorDlg.DoModal();
		}
	}
	catch(...)
	{
		CIWErrorLog Log;
		Log.InsertExceptionError("Reload TrafficAlert",
			"Failed in reloading traffic alerts when received the OIE notify message.");
	}

	bSingleAlert = TRUE;
	OnFilterTrafficAlert();
	pList->SetRedraw(TRUE);

	int nRec = m_TrafficAlertList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
	log.Message("CTrafficAlertView::ReloadTrafficAlert()", "Ends");
}

void CTrafficAlertView::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	CResizableFormView::OnFilePrint();
}

BOOL CTrafficAlertView::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CTrafficAlertView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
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

		stColumn.sColumn = "Status";
		stColumn.iTab = 50;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Time";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Alert ID";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Road Name";
		stColumn.iTab = 90;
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
		stColumn.iTab = 90;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Source";
		stColumn.iTab = 60;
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

void CTrafficAlertView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_TrafficAlertList;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sHeader, sTime, sSpc = "                    ";
	CTime myTime = CTime::GetCurrentTime();
	sTime = CMappingBuffer::ConvertTimeToString(myTime.GetTime());

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "<" + sTime + ">";
	sHeader += sSpc + "Records: " + m_sCount;

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}

void CTrafficAlertView::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/traffic_alert.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

LRESULT CTrafficAlertView::OnSnapshotDlgClosed(WPARAM wParam, LPARAM lParam)
{
	CIWErrorLog log;
	log.Message("CTrafficAlertView::OnSnapshotDlgClosed()", "Starts");
	m_bSnapshotDlgOpen = false;
	snapshotDlg = NULL;
	log.Message("CTrafficAlertView::OnSnapshotDlgClosed()", "Ends");
	return (LRESULT)0;
}

