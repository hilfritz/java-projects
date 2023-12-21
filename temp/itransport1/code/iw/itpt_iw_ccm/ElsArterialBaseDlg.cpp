// ElsArterialBaseDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:14
	filename: 	C:\IW\ElsArterialBaseDlg.cpp
	file path:	C:\IW
	file base:	ElsArterialBaseDlg
	file ext:	cpp
	author:		Yinghe,Yang xiaobo
	purpose:	This program demonstrates a base class that for Arterial road IR
*********************************************************************/

#include "stdafx.h"

#include "iw.h"

#include "ElsArterialBaseDlg.h"
#include "SetTimeDlg.h"
#include "MappingBuffer.h"
#include "IWErrorMsgDlg.h"

#include "MainFrm.h"
#include "ChosePlanDialog.h"
#include "SvrConnectedSock.h"
#include "ElsListView.h"
#include "GlobeVar.h"
#include "ElsAllView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static const int FULL_LANE=10;
/////////////////////////////////////////////////////////////////////////////
// CElsArterialBaseDlg dialog
// *YL* ------------------------------------------------
static int Lane_Bmp_Table[] = {
 	IDB_BM_LANE_NORMAL,
	IDB_BM_LANE_EVENT,
	IDB_BM_LANE_CLOSE_LTA,
	IDB_BM_LANE_CLOSE_EVENT,
	IDB_BM_LANE_BLANK,
	IDB_BM_LANE_SHOULDER,
};

//const int LANE_STATUS_NUMBER = sizeof(Lane_Bmp_Table)/sizeof(Lane_Bmp_Table[0]);
// *YL* ------------------------------------------------

CElsArterialBaseDlg::CElsArterialBaseDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CElsArterialBaseDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CElsArterialBaseDlg)
	m_strIRID = _T("");
	m_sRleatedELS = _T("");
	m_sCAM_ID = _T("");
	m_sSourceOther = _T("");
	//}}AFX_DATA_INIT

	stIrRec.sStartPointX="0";
	stIrRec.sStartPointY="0";

	stIrRec.sOrigX = "0";
	stIrRec.sOrigY = "0";
	stIrRec.sEndPointX="0";
	stIrRec.sEndPointY="0";
	stIrRec.Q_END_X_COOR = 0.0;
	stIrRec.Q_END_Y_COOR = 0.0;
	stIrRec.Q_END_POINT = -99.0;
	stIrRec.END_X_COOR = 0.0;
	stIrRec.END_Y_COOR = 0.0;
	stIrRec.UP_POINT = -99.0;
	stIrRec.DN_POINT = -99.0;
	stIrRec.START_X_COOR = 0.0;
	stIrRec.START_Y_COOR = 0.0;

	stIrRec.TUNNEL_X_COOR = 0.0;
	stIrRec.TUNNEL_Y_COOR = 0.0;

	stIrRec.UP_NODE_ID = 0;
	stIrRec.DN_NODE_ID = 0;
	stIrRec.UP_NODE_SITE_ID = 0;
	stIrRec.DN_NODE_SITE_ID = 0;

	stIrRec.sConPointX = "0";
	stIrRec.sConPointY = "0";

	stIrRec.ir_start_time = 0;
	stIrRec.ir_end_time = 0;

	stIrRec.DISPATCH_VRS_TIME = 0;
    stIrRec.DISPATCH_LTM_TIME = 0;

	m_expanded = FALSE;
}

void CElsArterialBaseDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CElsArterialBaseDlg)
	DDX_Control(pDX, IDC_EXPAND, m_cExpand);
	DDX_Control(pDX, IDC_SIMULATED, m_cSimulation);
	DDX_Control(pDX, IDC_DOWN_NODE_DESC, m_DownNodeDescription);
	DDX_Control(pDX, IDC_UP_NODE_DESC, m_UpNodeDescription);
	DDX_Control(pDX, IDC_ROAD_NAME, m_RoadName);
	DDX_Control(pDX, IDC_LOCATION_CODE, m_LocationCode);
	DDX_Control(pDX, IDC_STAGE, m_cVeriState);
	DDX_Control(pDX, IDC_ST_LANE6, m_Lane6Title);
	DDX_Control(pDX, IDC_ST_LANE5, m_Lane5Title);
	DDX_Control(pDX, IDC_ST_LANE4, m_Lane4Title);
	DDX_Control(pDX, IDC_ST_LANE3, m_Lane3Title);
	DDX_Control(pDX, IDC_ST_LANE2, m_Lane2Title);
	DDX_Control(pDX, IDC_ST_LANE1, m_Lane1Title);
	DDX_Control(pDX, IDC_ST_LANE_RS2, m_LaneRS2Title);
	DDX_Control(pDX, IDC_ST_LANE_RS1, m_LaneRS1Title);
	DDX_Control(pDX, IDC_ST_LANE_LS2, m_LaneLS2Title);
	DDX_Control(pDX, IDC_ST_LANE_LS1, m_LaneLS1Title);
	DDX_Control(pDX, IDC_LANE6, m_Lane6);
	DDX_Control(pDX, IDC_LANE5, m_Lane5);
	DDX_Control(pDX, IDC_LANE4, m_Lane4);
	DDX_Control(pDX, IDC_LANE3, m_Lane3);
	DDX_Control(pDX, IDC_LANE2, m_Lane2);
	DDX_Control(pDX, IDC_LANE1, m_Lane1);
	DDX_Control(pDX, IDC_LANE_RS2, m_Lane_RS2);
	DDX_Control(pDX, IDC_LANE_RS1, m_Lane_RS1);
	DDX_Control(pDX, IDC_LANE_LS2, m_Lane_LS2);
	DDX_Control(pDX, IDC_LANE_LS1, m_Lane_LS1);
	DDX_Control(pDX, IDC_DOWN_SITE_ID, m_DownSiteID);
	DDX_Control(pDX, IDC_UP_SITE_ID, m_UpSiteID);
	DDX_Control(pDX, IDC_UP_NODE_DISTANCE, m_UpNodeDistance);
	DDX_Control(pDX, IDC_STATIC_ARROW, m_static_arrow);
	DDX_Control(pDX, IDC_SOURCE_OTHERS, m_source_others);
	DDX_Control(pDX, IDC_CBO_SOURCE, m_cbo_source);
	DDX_Control(pDX, IDC_END_TIME, m_end_time);
	DDX_Control(pDX, IDC_START_TIME, m_start_time);
	DDX_Control(pDX, IDC_BT_START_TIME, m_bt_start_time);
	DDX_Control(pDX, IDC_BT_END_TIME, m_bt_end_time);
	DDX_Control(pDX, IDC_ARTERIAL_TAB, m_TabCtl);
	DDX_Text(pDX, IDC_ELS_ID, m_strIRID);
	DDX_Text(pDX, IDC_RELATED_ELS, m_sRleatedELS);
	DDV_MaxChars(pDX, m_sRleatedELS, 9);
	DDX_Text(pDX, IDC_IMAGE, m_sCAM_ID);
	DDV_MaxChars(pDX, m_sCAM_ID, 20);
	DDX_Text(pDX, IDC_SOURCE_OTHERS, m_sSourceOther);
	DDV_MaxChars(pDX, m_sSourceOther, 20);
	DDX_Control(pDX, IDC_CHECK_VRS, m_cDispatchVRS);
	DDX_Control(pDX, IDC_CHECK_LTM, m_cDispatchLTM);
	DDX_Control(pDX, IDC_IMPORTANT, m_importantChk);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CElsArterialBaseDlg, CDialog)
	//{{AFX_MSG_MAP(CElsArterialBaseDlg)
	ON_WM_PAINT()
	ON_BN_CLICKED(IDC_LANE_LS2, OnLaneLS2)
	ON_BN_CLICKED(IDC_LANE_LS1, OnLaneLS1)
	ON_BN_CLICKED(IDC_LANE6, OnLane6)
	ON_BN_CLICKED(IDC_LANE1, OnLane1)
	ON_BN_CLICKED(IDC_LANE2, OnLane2)
	ON_BN_CLICKED(IDC_LANE3, OnLane3)
	ON_BN_CLICKED(IDC_LANE4, OnLane4)
	ON_BN_CLICKED(IDC_LANE5, OnLane5)
	ON_BN_CLICKED(IDC_LANE_RS2, OnLaneRS2)
	ON_BN_CLICKED(IDC_LANE_RS1, OnLaneRS1)
	ON_BN_CLICKED(IDC_START_TIME, OnStartTime)
	ON_BN_CLICKED(IDC_END_TIME, OnEndTime)
	ON_BN_CLICKED(IDC_BT_START_TIME, OnBtStartTime)
	ON_BN_CLICKED(IDC_BT_END_TIME, OnBtEndTime)
	ON_CBN_SELCHANGE(IDC_CBO_SOURCE, OnSelchangeCboSource)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_VIEW_ELS, OnViewEls)
	ON_BN_CLICKED(IDC_EXPAND, OnExpandToggle)
	//}}AFX_MSG_MAP
	ON_NOTIFY_EX_RANGE(TTN_NEEDTEXTW, 0, 0xFFFF, OnToolTipNotify)
	ON_NOTIFY_EX_RANGE(TTN_NEEDTEXTA, 0, 0xFFFF, OnToolTipNotify)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CElsArterialBaseDlg message handlers

BOOL CElsArterialBaseDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	if (!m_bt_start_time.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_bt_end_time.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}
	// TODO: Add extra initialization here
	InitTab();

	LoadVerificationStatus();
	LoadSource();

	//* If the ELS ID is greater than 0, enable View GIS Button*/
	GetDlgItem(IDC_VIEW_GIS)->EnableWindow(FALSE);

	Start_Time_Art = 0;
	End_Time_Art = 0;

	OnBtStartTime();

	LoadIcons(); /* Load the Lane blockage icons */

	if( pFrame->m_Globe.stGisIrAcr.bReceived == TRUE )
	{
		m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrAcr.sRoadName);
		m_UpNodeDistance.SetWindowText(pFrame->m_Globe.stGisIrAcr.sDistanceToUpNode);
		int nSel = atoi(pFrame->m_Globe.stGisIrAcr.sLocType);
		ShowLocationType(nSel);

		m_DownNodeDescription.SetWindowText(pFrame->m_Globe.stGisIrAcr.sDownNodeDesc);
		m_UpNodeDescription.SetWindowText(pFrame->m_Globe.stGisIrAcr.sUpNodeDesc);
		if (pFrame->m_Globe.stGisIrAcr.sUpNodeSiteID != "-1")
		{
			m_UpSiteID.SetWindowText(pFrame->m_Globe.stGisIrAcr.sUpNodeSiteID);
		}
		if (pFrame->m_Globe.stGisIrAcr.sDownNodeSiteID !="-1")
		{
			m_DownSiteID.SetWindowText(pFrame->m_Globe.stGisIrAcr.sDownNodeSiteID);
		}

		AR_WriteToLocalBufferFromSocket();

		ShowLaneBlockage( atoi(pFrame->m_Globe.stGisIrAcr.sTotalLanes) ) ;

		pFrame->m_Globe.stGisIrAcr.bReceived=FALSE;
	}

	EnableToolTips(TRUE);   // enable tool tips for view

	// Set the main ir type for Els4Tab,
	CElsAllView * pElsView=(CElsAllView * )pParentView;
	pElsView->m_pElsDlg4.SetMainIRType(ARTERIAL);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}
void CElsArterialBaseDlg::InitTab()
{
//Artrial Road ELS
	CPoint point;
	RECT rc;
	int nPageID = 0;

	m_TabCtl.GetWindowRect(&rc);
	point.x=rc.left-35;
	point.y=rc.top-133;
	m_TabCtl.SetTopLeftCorner(point);

	CElsAllView * pElsView=(CElsAllView * )pParentView;
	pElsView->pParentFrame->SetWindowText(pElsView->sElsTypeTitle[eElsType]);

	if(eElsType==ELS_Art_Accident)
	{
		m_pElsDlg1Accident.Create (IDD_DLG_ELS_EVENT_ACCIDENT,this);
		m_TabCtl.AddTab (&m_pElsDlg1Accident,pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_Roadworks)
	{
		m_pElsDlg1Roadworks.Create (IDD_DLG_ELS_EVENT_ROADWORKS, this);
		m_TabCtl.AddTab (&m_pElsDlg1Roadworks, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_UnattendedVeh)
	{
		m_pElsDlg1UnattendVeh.Create (IDD_DLG_ELS_EVENT_UNATTENDED_VEH, this);
		m_TabCtl.AddTab (&m_pElsDlg1UnattendVeh, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_VehBreakdown)
	{
		m_pElsDlg1VehBreakdown.Create (IDD_DLG_ELS_EVENT_VEH_BREAKDOWN, this);
		m_TabCtl.AddTab (&m_pElsDlg1VehBreakdown, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_Obstacles)
	{
		m_pElsDlg1Obstacle.Create (IDD_DLG_ELS_EVENT_OBSTACLE, this);
		m_TabCtl.AddTab (&m_pElsDlg1Obstacle, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_RoadBlock)
	{
		m_pElsDlg1Roadblock.Create (IDD_DLG_ELS_EVENT_ROAD_BLOACK, this);
		m_TabCtl.AddTab (&m_pElsDlg1Roadblock, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_Diversion)
	{
		m_pElsDlg1Diversion.Create (IDD_DLG_ELS_EVENT_DIVERSION, this);
		m_TabCtl.AddTab (&m_pElsDlg1Diversion, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_Miscellaneous)
	{
		m_pElsDlg1Miscellance.Create (IDD_DLG_ELS_EVENT_MISCELLANEOUS, this);
		m_TabCtl.AddTab (&m_pElsDlg1Miscellance, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_SlowTraffic)
	{
		m_pElsDlg1SlowTraffic.Create (IDD_DLG_ELS_EVENT_SLOW_TRAFFIC, this);
		m_TabCtl.AddTab (&m_pElsDlg1SlowTraffic, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(eElsType==ELS_Art_Weather)
	{
		m_pElsDlg1Weather.Create (IDD_DLG_ELS_EVENT_WEATHER, this);
		m_TabCtl.AddTab (&m_pElsDlg1Weather, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}
}

BOOL CElsArterialBaseDlg::OnCommand(WPARAM wParam, LPARAM lParam)
{
	if (GetMenuItemIndex(wParam) == -1) {
		if ((wParam != IDOK) && (wParam != IDCANCEL)) {
			return CDialog::OnCommand(wParam, lParam);
		}
	}
	else {
		iLaneStatus[iLaneID] = GetMenuItemIndex(wParam); // record Lane status, send to database later
		RedrawBmpBox(bmpCurrentBox, iLaneStatus[iLaneID]);
	}
	return TRUE;
}

void CElsArterialBaseDlg::OnStaticBmpBox()
{
	CMenu m_m1;
	RECT boxRect;

	if (m_m1.CreatePopupMenu()) {
		// load bmp
		for (int i = 0; i < BMP_MENU_NUMBER2; i++) {
			m_m1.AppendMenu(MF_ENABLED | MF_BITMAP, Lane_Bmp_Table[i], &BmpMenuLib1[i]);
		}
		//draw menu
		bmpCurrentBox->GetWindowRect(&boxRect);
		m_m1.TrackPopupMenu(
				TPM_CENTERALIGN,
				boxRect.right - (boxRect.right - boxRect.left) / 2, boxRect.bottom,
				this,
				NULL);
		m_m1.DestroyMenu();
	}
}

void CElsArterialBaseDlg::OnLaneLS2()
{
	iLaneID = 0;
	bmpCurrentBox = &m_Lane_LS2;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLaneLS1()
{
	iLaneID = 1;
	bmpCurrentBox = &m_Lane_LS1;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLaneRS2()
{
	iLaneID = 2;
	bmpCurrentBox = &m_Lane_RS2;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLaneRS1()
{
	iLaneID = 3;
	bmpCurrentBox = &m_Lane_RS1;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane6()
{
	iLaneID = 4;
	bmpCurrentBox = &m_Lane6;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane5()
{
	iLaneID = 5;
	bmpCurrentBox = &m_Lane5;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane4()
{
	iLaneID = 6;
	bmpCurrentBox = &m_Lane4;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane3()
{
	iLaneID = 7;
	bmpCurrentBox = &m_Lane3;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane2()
{
	iLaneID = 8;
	bmpCurrentBox = &m_Lane2;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::OnLane1()
{
	iLaneID = 9;
	bmpCurrentBox = &m_Lane1;
	OnStaticBmpBox();
}

void CElsArterialBaseDlg::RedrawBmpBox(CStatic *bmpBox, int idBmp)
{
	bmpBox->SetBitmap(BmpMenuLib1[idBmp].operator HBITMAP());
	bmpBox->ShowWindow(SW_SHOW);
}

int CElsArterialBaseDlg::GetMenuItemIndex(int iCmdID)
{
	int iRet = -1; // if nothing could be found, return -1
	for (int i = 0; i < BMP_LOGO_NUMBER; i++) {
		if (iCmdID == Lane_Bmp_Table[i]) {
			iRet = i;
			break;
		}
	}
	return iRet;
}

void CElsArterialBaseDlg::OnPaint()
{
	if (IsIconic())
	{
		CPaintDC dc(this); // device context for painting

		SendMessage(WM_ICONERASEBKGND, (WPARAM) dc.GetSafeHdc(), 0);
		// Center icon in client rectangle
		int cxIcon = GetSystemMetrics(SM_CXICON);
		int cyIcon = GetSystemMetrics(SM_CYICON);
		CRect rect;
		GetClientRect(&rect);
		int x = (rect.Width() - cxIcon + 1) / 2;
		int y = (rect.Height() - cyIcon + 1) / 2;
		// Draw the icon
		dc.DrawIcon(x, y, m_hIcon);
	}
	else
	{
/*		RedrawBmpBox(&m_Lane_LS2, Lane_Bmp_Table[iLaneStatus[0]]);
		RedrawBmpBox(&m_Lane_LS1, Lane_Bmp_Table[iLaneStatus[1]]);
		RedrawBmpBox(&m_Lane_RS2, Lane_Bmp_Table[iLaneStatus[2]]);
		RedrawBmpBox(&m_Lane_RS1, Lane_Bmp_Table[iLaneStatus[3]]);
		RedrawBmpBox(&m_Lane6, Lane_Bmp_Table[iLaneStatus[4]]);
		RedrawBmpBox(&m_Lane5, Lane_Bmp_Table[iLaneStatus[5]]);
		RedrawBmpBox(&m_Lane4, Lane_Bmp_Table[iLaneStatus[6]]);
		RedrawBmpBox(&m_Lane3, Lane_Bmp_Table[iLaneStatus[7]]);
		RedrawBmpBox(&m_Lane2, Lane_Bmp_Table[iLaneStatus[8]]);
		RedrawBmpBox(&m_Lane1, Lane_Bmp_Table[iLaneStatus[9]]);
*/
		CDialog::OnPaint();
	}
}

void CElsArterialBaseDlg::OnStartTime()
{
	// TODO: Add your control notification handler code here
	CTime myTime = Start_Time_Art;

	CSetTimeDlg setTimeDlg;

	if (myTime > 0) // if previously already filled in
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_start_time.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		Start_Time_Art = myTime.GetTime(); // time in second
	}

	if (nResponse == IDNO)
	{
		//display new date
		m_start_time.SetWindowText(_T(""));
		//store date
		Start_Time_Art = 0; // time in second
	}
}

void CElsArterialBaseDlg::OnEndTime()
{
	// TODO: Add your control notification handler code here
	CTime myTime = End_Time_Art;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0) // if previously already filled in
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_end_time.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		End_Time_Art = myTime.GetTime(); // time in second
	}

	if (nResponse == IDNO)
	{
		//display new date
		m_end_time.SetWindowText(_T(""));
		//store date
		End_Time_Art = 0; // time in second
	}
}

void CElsArterialBaseDlg::OnBtStartTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_start_time.SetWindowText(strDate);
	//store date
	Start_Time_Art = myTime.GetTime(); // time in second
}

void CElsArterialBaseDlg::OnBtEndTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_end_time.SetWindowText(strDate);
	//store date
	End_Time_Art = myTime.GetTime(); // time in second
}

void CElsArterialBaseDlg::OnSelchangeCboSource()
{
	CString str;
	m_cbo_source.GetWindowText(str);
	if (str.CompareNoCase("Others") == 0) {
		m_static_arrow.ShowWindow(SW_SHOWNORMAL);
		m_source_others.EnableWindow(TRUE);
		m_source_others.SetWindowText("");
		m_source_others.SetFocus();
	}
	else {
		m_source_others.SetWindowText("");
		m_source_others.EnableWindow(FALSE);
		m_static_arrow.ShowWindow(SW_HIDE);
	}
}

bool CElsArterialBaseDlg::RetrieveData(CIRDataBase *pIrIncident)
{
	CString sTemp, sRoadName;
	int nTemp(-1);
	bool bCreateIR(false);

	CString strComText;
	char *sText;

	int nBufSize(-1);
	UpdateData(TRUE);

	CElsAllView *pParent = (CElsAllView*)GetParent();

	if (GetLaneBlockage().GetLength() > 0)
		pIrIncident->LANE_BLOCKAGE = GetLaneBlockage();
	else
	    return false;

	// Verification Status must be selected here
	bool bVerify = VerifyDataValid(pIrIncident, strComText);
	if (bVerify == false)
		return false;

	sText = strdup((LPCSTR) strComText);
	pIrIncident->VERI_STATE = pApp->pIRHandling->GetVeriID(strComText);
	pIrIncident->START_TIME = Start_Time_Art;
	pIrIncident->END_TIME = End_Time_Art;

	GetLocationType(pIrIncident);
	//////////////////////////////////////////////////////////////////////////
	// Determine if the IR ID is null, if null, new IR, else existing IR
	//////////////////////////////////////////////////////////////////////////

	GetDlgItem(IDC_ELS_ID)->GetWindowText(sTemp);
	if (sTemp.Compare("")==0)
	{
		// no ID, need to create
	//	NewIR(pIrIncident);
		pIrIncident->bCreateIR = true;
		pIrIncident->TEM_AP_STATUS = 1; // request IP
	}
	else
	{
		// already has IR ID
		pIrIncident->bCreateIR = false;
		pIrIncident->IR_ID = atoi(sTemp);
		CheckPPorIP(sText,pIrIncident->TEM_AP_STATUS);
	}

	RetrieveFromLocalBuffer(pIrIncident);

	nTemp = m_cSimulation.GetCheck();
	if (nTemp == 0)
		pIrIncident->simulated = false;
	if (nTemp == 1)
		pIrIncident->simulated = true;

	//Get Important flag
	//Get Important flag
	nTemp = m_importantChk.GetCheck();
	if (nTemp == 0)
	{
		pIrIncident->important = false;
	}
	if (nTemp == 1)
	{
		pIrIncident->important = true;
	}

	m_UpSiteID.GetWindowText(sTemp);
		pIrIncident->UP_NODE_SITE_ID = atoi(sTemp);

	m_DownSiteID.GetWindowText(sTemp);
		pIrIncident->DN_NODE_SITE_ID = atoi(sTemp);

	GetDlgItem(IDC_IMAGE)->GetWindowText(sTemp);
		pIrIncident->CAM_ID = sTemp;

	// Get Source
	nTemp = m_cbo_source.GetCurSel();
	m_cbo_source.GetLBText(nTemp, sTemp);
	pIrIncident->SOURCE = pApp->pIRHandling->GetSourceID(sTemp);

	m_source_others.GetWindowText(pIrIncident->SOURCE_OTH);

	// Get Related IR ID
	long lCause_IR = atol(m_sRleatedELS);
	if (lCause_IR >0)
	{
		// Search throught the current IR list, if not found,
		// prompt the operator
		bool bRes = SearchCurIRList(lCause_IR);

		if (bRes == false)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "The specified cause ID is not found in the current IR List! Do you still want to save it? ";
			Dlg.nType = 2;
			if (Dlg.DoModal() == IDNO){
				return false;}
		}

		pIrIncident->CAUSE = lCause_IR;
	}
	else
	{
		pIrIncident->CAUSE = -1;
	}

 // Get Dispatch Flag //////////////////////////
	nTemp = m_cDispatchVRS.GetCheck();
	if (nTemp == 0)
	{
		pIrIncident->DISPATCHED_VRS = false;
		pIrIncident->DISPATCH_VRS_TIME = 0;
	}
	if (nTemp == 1)
	{
		pIrIncident->DISPATCHED_VRS = true;
		pIrIncident->DISPATCH_VRS_TIME = pParent->m_pElsDlg2.PartnerAddVRS();
	}

	nTemp = m_cDispatchLTM.GetCheck();
	if (nTemp == 0)
	{
		pIrIncident->DISPATCHED_LTM = false;
		pIrIncident->DISPATCH_LTM_TIME = 0;
	}
	if (nTemp == 1)
	{
		pIrIncident->DISPATCHED_LTM = true;
		pIrIncident->DISPATCH_LTM_TIME = pParent->m_pElsDlg2.PartnerAddLTM();
	}

	///////////////////////////////////////////////////////

	return true;
}

void CElsArterialBaseDlg::SetTextField(CIRDataBase *pIrIncident)
{
	CString strIR_ID, sTemp;
	int nTemp(-1);

	CString sState;
	bool bOver(false);

	StoreToLocalBuffer(pIrIncident);

	CElsAllView * pElsView=(CElsAllView * )pParentView;

	if (pIrIncident->bIrSaveButton == false)
	{
		pElsView->EnableSaveButton(FALSE);
		pElsView->m_pElsDlg4.LockButton(true);
	}
	else
	{
		pElsView->EnableSaveButton(TRUE);
	}

	strIR_ID.Format("%d", pIrIncident->IR_ID);
	GetDlgItem(IDC_ELS_ID)->SetWindowText(strIR_ID);
	//////////////////////////////////////////////////////////////////////////

	CString sTitle, sNewTitle, sIrId, sElsId;

	CString sUserid, sIWId;	// ver 6.30 COR//
	pElsView->pParentFrame->GetWindowText(sTitle);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:

		/////////////////ver 6.30 COR //////////////////////
		//sNewTitle.Format("%s, IR ID: %d", sTitle,pIrIncident->IR_ID);
		pApp->pIRHandling->GetCurrentIRUser(pFrame->m_Globe.sCurrentUserID, pIrIncident->IR_ID,(void *)(&sUserid),(void *)(&sIWId));
		if(sUserid.CompareNoCase("NoRight2ManageIR") == 0)
			sNewTitle.Format("%s, IR ID: %d", sTitle,pIrIncident->IR_ID);
		else
			sNewTitle.Format("%s, IR ID: %d, Locked by [%s:%s]", sTitle,pIrIncident->IR_ID, sUserid, sIWId);
		break;
	case FALLBACK_MODE:
		sNewTitle = sTitle;
		break;
		/////////////////////end ver 6.30//////////////////////////////
	}

	pElsView->pParentFrame->SetWindowText(sNewTitle);

	//* If the ELS ID is greater than 0, enable View GIS Button*/
	GetDlgItem(IDC_VIEW_GIS)->EnableWindow(TRUE);

	/////////////////////////////////////////////////////////////
	// Once saved, not allowed to change the flag.
	((CButton*)GetDlgItem(IDC_SIMULATED))->EnableWindow(FALSE);

	if (pIrIncident->simulated == true)
	{
		m_cSimulation.SetCheck(1);
	}

	if (pIrIncident->important == true)
	{
		m_importantChk.SetCheck(1);
	}

	if (pIrIncident->DISPATCHED_VRS == true)
	{
		m_cDispatchVRS.EnableWindow(FALSE);
		m_cDispatchVRS.SetCheck(1);
	}

	if (pIrIncident->DISPATCHED_LTM == true)
	{
		m_cDispatchLTM.EnableWindow(FALSE);
		m_cDispatchLTM.SetCheck(1);
	}

	////////////////////////////////////////////////////////////

	Start_Time_Art = pIrIncident->START_TIME;
	End_Time_Art   = pIrIncident->END_TIME  ;

	//---------------------------------------------
	sState = pApp->pIRHandling->GetVeriDesc(pIrIncident->VERI_STATE);
	//---------------------------------------------

	m_RoadName.SetWindowText(pIrIncident->ROAD_NAME);
	m_LocationCode.SetWindowText(pApp->pIRHandling->GetLocationCode(pIrIncident->LOC_CODE));

	// Start Time And End Time
	CTime ctST(pIrIncident->START_TIME);
	CTime ctET(pIrIncident->END_TIME);

	m_start_time.SetWindowText(CMappingBuffer::ConvertTimeToString(ctST.GetTime()));
	m_end_time.SetWindowText(CMappingBuffer::ConvertTimeToString(ctET.GetTime()));

	// Up Node Distance
	sTemp.Format("%d", pIrIncident->DIST_TO_UPNODE);
	m_UpNodeDistance.SetWindowText(sTemp);

	// Up Site ID
	if (pIrIncident->UP_NODE_SITE_ID >0)
	{
		sTemp.Format("%d",pIrIncident->UP_NODE_SITE_ID);
		m_UpSiteID.SetWindowText(sTemp);
	}

	// Dn Site ID
	if (pIrIncident->DN_NODE_SITE_ID >0)
	{
		sTemp.Format("%d",pIrIncident->DN_NODE_SITE_ID);
		m_DownSiteID.SetWindowText(sTemp);
	}

	// Up/down node desc
	m_UpNodeDescription.SetWindowText(stIrRec.UP_NODE_DESC);
	m_DownNodeDescription.SetWindowText(stIrRec.DN_NODE_DESC);

	// source / source other
	CString sSourceDesc = pApp->pIRHandling->GetSourceDesc(pIrIncident->SOURCE);
	m_cbo_source.SelectString(0,sSourceDesc);

	if (pIrIncident->SOURCE_OTH !="")
	{
		m_source_others.SetWindowText(pIrIncident->SOURCE_OTH);
		if (bOver == false) // if status still not over
		{
			m_source_others.EnableWindow(TRUE);
		}
		else
		{
			m_source_others.EnableWindow(FALSE);
		}
	}

	// Set the Image Text
	bool bCAM_ID = pApp->pIRHandling->IsDigit(pIrIncident->CAM_ID);
	if (bCAM_ID == true)
	{
		long nCAM_ID = atol(pIrIncident->CAM_ID);
		if (nCAM_ID > 0 )
			GetDlgItem(IDC_IMAGE)->SetWindowText(pIrIncident->CAM_ID);
	}

	else
	{
		GetDlgItem(IDC_IMAGE)->SetWindowText(pIrIncident->CAM_ID);
	}

	if (pIrIncident->CAUSE >0)
	{
		CString sCAUSE;
		sCAUSE.Format("%d", pIrIncident->CAUSE);
		GetDlgItem(IDC_RELATED_ELS)->SetWindowText(sCAUSE);
	}

	m_cVeriState.SelectString(0,sState);
	char *pState = strdup((LPCSTR)sState);
	VeriStatusQue.push(pState);  // push in the current state into queue

	if (sState.CompareNoCase("Over") == 0) // if State is over, disable editable fields
	{
		DisableEditFields(FALSE);
	}

	else
	{
			// Source other
		if (pIrIncident->SOURCE_OTH !="")
		{
		m_source_others.SetWindowText(pIrIncident->SOURCE_OTH);
		m_source_others.EnableWindow(TRUE);
		}
	}

	////////////////////// yxb 20/08/2005 History IR can be modified by valid person.
    CElsAllView *pParent = (CElsAllView*) GetParent();
	CFunctionControl fnctl;
    BOOL bModifyIR(false);

    bModifyIR = fnctl.IsFunctionValid("MODIFY_HIST_IR");
    if ((pParent->sCurrentIRType == "History") && bModifyIR)
	{
		DisableEditFields(TRUE);
	}
    ///////////////////////

	SetLaneBlockage(pIrIncident);
}

void CElsArterialBaseDlg::ShowLaneBlockage(int iNumber)
{
	m_Lane1.ShowWindow(SW_HIDE);
	m_Lane1Title.ShowWindow(SW_HIDE);

	m_Lane2.ShowWindow(SW_HIDE);
	m_Lane2Title.ShowWindow(SW_HIDE);

	m_Lane3.ShowWindow(SW_HIDE);
	m_Lane3Title.ShowWindow(SW_HIDE);

	m_Lane4.ShowWindow(SW_HIDE);
	m_Lane4Title.ShowWindow(SW_HIDE);

	m_Lane5.ShowWindow(SW_HIDE);
	m_Lane5Title.ShowWindow(SW_HIDE);

	m_Lane6.ShowWindow(SW_HIDE);
	m_Lane6Title.ShowWindow(SW_HIDE);

	m_Lane_LS1.ShowWindow(SW_HIDE);
	m_LaneLS1Title.ShowWindow(SW_HIDE);

	m_Lane_LS2.ShowWindow(SW_HIDE);
	m_LaneLS2Title.ShowWindow(SW_HIDE);

	m_Lane_RS1.ShowWindow(SW_HIDE);
	m_LaneRS1Title.ShowWindow(SW_HIDE);

	m_Lane_RS2.ShowWindow(SW_HIDE);
	m_LaneRS2Title.ShowWindow(SW_HIDE);

	if (iNumber >= 1)
	{
		m_Lane1.ShowWindow(SW_SHOWNORMAL);
		m_Lane1Title.ShowWindow(SW_SHOWNORMAL);
	}
	if (iNumber >= 2)
	{
		m_Lane2.ShowWindow(SW_SHOWNORMAL);
		m_Lane2Title.ShowWindow(SW_SHOWNORMAL);
	}
	if (iNumber >= 3)
	{
		m_Lane3.ShowWindow(SW_SHOWNORMAL);
		m_Lane3Title.ShowWindow(SW_SHOWNORMAL);
	}
	if (iNumber >= 4)
	{
		m_Lane4.ShowWindow(SW_SHOWNORMAL);
		m_Lane4Title.ShowWindow(SW_SHOWNORMAL);
	}
	if (iNumber >= 5)
	{
		m_Lane5.ShowWindow(SW_SHOWNORMAL);
		m_Lane5Title.ShowWindow(SW_SHOWNORMAL);
	}

	if (iNumber >= 6)
	{
		m_Lane6.ShowWindow(SW_SHOWNORMAL);
		m_Lane6Title.ShowWindow(SW_SHOWNORMAL);
	}

	if (iNumber >= 7)
	{
		m_Lane_LS1.ShowWindow(SW_SHOWNORMAL);
		m_LaneLS1Title.ShowWindow(SW_SHOWNORMAL);
	}

	if (iNumber >= 8)
	{
		m_Lane_LS2.ShowWindow(SW_SHOWNORMAL);
		m_LaneLS2Title.ShowWindow(SW_SHOWNORMAL);
	}

	if (iNumber >= 9)
	{
		m_Lane_RS1.ShowWindow(SW_SHOWNORMAL);
		m_LaneRS1Title.ShowWindow(SW_SHOWNORMAL);
	}

	if (iNumber >= 10)
	{
		m_Lane_RS2.ShowWindow(SW_SHOWNORMAL);
		m_LaneRS2Title.ShowWindow(SW_SHOWNORMAL);
	}
}

void CElsArterialBaseDlg::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		// TODO: Add your control notification handler code here
		UpdateData(TRUE);
		GisProtocol::SendGisIrPos stSendGisIrPos;
		CString sIR_ID;
		GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
		
		stSendGisIrPos.iTotalItems=SEND_IR_POS_ITEMS;
		if (sIR_ID != "")
		{
			stSendGisIrPos.sIrID=sIR_ID;
			
			if( pFrame->m_pConnectedSock!=NULL )
				pFrame->m_pConnectedSock->SendIrPos(stSendGisIrPos);
		}		
	}
	else
		AfxMessageBox("GIS is not ready!");
}

void CElsArterialBaseDlg::ShowLocationType(int nSel)
{
	m_LocationCode.SetWindowText(pApp->pIRHandling->GetLocationCode(nSel));
}

void CElsArterialBaseDlg::OnViewEls()
{
	CString strIR_ID;

	char *sUserID;
	long nIR_ID(-1);
	BOOL bRes(FALSE);
	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();

	GetDlgItem(IDC_RELATED_ELS)->GetWindowText(strIR_ID);

	strIR_ID.TrimRight();

	if (strIR_ID.GetLength() == 0)
	{
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Please key in the proper IR ID and press 'View' button. ";
			Dlg.DoModal();
			GetDlgItem(IDC_RELATED_ELS)->SetFocus();
			return;
	}

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		nIR_ID = atoi(strIR_ID);
		break;
	case FALLBACK_MODE:
		sUserID = strdup((LPCSTR)pApp->sUserID);
		nIR_ID = pIwClient->GetIRIDbyElsID(sUserID, atol(strIR_ID));

		break;
	}

	if (nIR_ID > 0)
		bRes = pApp->pIRHandling->CO_Get_IR(nIR_ID);
		if (bRes == FALSE)
		{
			IWErrorMsgDlg Dlg;
			Dlg.nType = 1;
			Dlg.m_sMsg = "Failed in retrieving the specified IR, please key in the proper IR ID and retry. ";
			Dlg.DoModal();
			GetDlgItem(IDC_RELATED_ELS)->SetWindowText(_T(""));
			GetDlgItem(IDC_RELATED_ELS)->SetFocus();

			return;
		}
}

CString CElsArterialBaseDlg::GetLaneBlockage()
{
	CString sTemp;
	// Lane Blockage
	for (int i=0;i<LANE_NUMBER_ART;i++)
	{
	  if (iLaneStatus[i] ==0)
		  iActualLaneStatus[i] = 1;
	  else if (iLaneStatus[i] == 1)
		  iActualLaneStatus[i] = 2;
	  else if (iLaneStatus[i] == 2)
		  iActualLaneStatus[i] = 3;
	  else if (iLaneStatus[i] == 3)
		  iActualLaneStatus[i] = 4;
	  else if (iLaneStatus[i] == 4)
		  iActualLaneStatus[i] = 9;
	  else
		  iActualLaneStatus[i] = 9;
	}

	bool bNoSelLaneBlk(false), bNoSelLane(false);
	for (i=1; i<= LANE_NUMBER_ART; i++)
	{
		if ((iActualLaneStatus[10-i] != 1) && (iActualLaneStatus[10-i] != 9))
		{
			bNoSelLaneBlk = true;
			break;
		}
	}

	if (eElsType == ELS_Art_SlowTraffic || eElsType == ELS_Art_Weather|| eElsType == ELS_Art_Diversion)

		// if weather or Slow traffic, no check on the lane blockage
	{
	}

	else // Other types
	{
		if (bNoSelLaneBlk == false)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please Select At Least One Lane to indicate the Incident.";
			Dlg.DoModal();
			return _T("");
		}
	}
	sTemp.Format("%d%d%d%d%d%d%d%d%d%d",
				iActualLaneStatus[0],iActualLaneStatus[1],iActualLaneStatus[2],
				iActualLaneStatus[3],iActualLaneStatus[4],iActualLaneStatus[5],
				iActualLaneStatus[6],iActualLaneStatus[7],iActualLaneStatus[8],
				iActualLaneStatus[9]);

	sTemp = "9"+sTemp; // Shoulder not in use

	return sTemp;
}

void CElsArterialBaseDlg::DisableEditFields(BOOL flag)
{
	((CButton*)GetDlgItem(IDC_SIMULATED))->EnableWindow(flag);
	((CButton*)GetDlgItem(IDC_CHECK_VRS))->EnableWindow(flag);
	((CButton*)GetDlgItem(IDC_CHECK_LTM))->EnableWindow(flag);
	m_cVeriState.EnableWindow(flag);
	m_start_time.EnableWindow(flag);
	m_bt_start_time.EnableWindow(flag);
	m_end_time.EnableWindow(flag);
	m_bt_end_time.EnableWindow(flag);
	GetDlgItem(IDC_IMAGE)->EnableWindow(flag);
	m_cbo_source.EnableWindow(flag);
	m_source_others.EnableWindow(flag);
	GetDlgItem(IDC_RELATED_ELS)->EnableWindow(flag);

	CString sReELS;
	GetDlgItem(IDC_RELATED_ELS)->GetWindowText(sReELS);
	sReELS.TrimRight();

	CElsAllView *pParent = (CElsAllView*) GetParent();
	if (pParent->sCurrentIRType == "Current")
	{
		if (sReELS.GetLength() == 0) /* No Related IR ID*/
			GetDlgItem(IDC_VIEW_ELS)->EnableWindow(flag);
	}

	if (pParent->sCurrentIRType == "History")
	{
		GetDlgItem(IDC_VIEW_ELS)->EnableWindow(FALSE);
		GetDlgItem(IDC_VIEW_GIS)->EnableWindow(FALSE);
	}

	m_Lane1.EnableWindow(flag);
	m_Lane2.EnableWindow(flag);
	m_Lane3.EnableWindow(flag);
	m_Lane4.EnableWindow(flag);
	m_Lane5.EnableWindow(flag);
	m_Lane6.EnableWindow(flag);

	m_Lane_LS1.EnableWindow(flag);
	m_Lane_LS2.EnableWindow(flag);

	m_Lane_RS1.EnableWindow(flag);
	m_Lane_RS2.EnableWindow(flag);

	m_LocationCode.EnableWindow(flag);
	m_UpNodeDistance.EnableWindow(flag);
	m_RoadName.EnableWindow(flag);
	m_UpSiteID.EnableWindow(flag);
	m_DownSiteID.EnableWindow(flag);
	m_UpNodeDescription.EnableWindow(flag);
	m_DownNodeDescription.EnableWindow(flag);

	switch(eElsType)
	{
	case ELS_Art_Accident:
		m_pElsDlg1Accident.DisableEditFields(flag);
		m_pElsDlg1Accident.bOver = true;

		break;

	case ELS_Art_Roadworks:
		m_pElsDlg1Roadworks.DisableEditFields(flag);
		m_pElsDlg1Roadworks.bOver = true;

		break;

	case ELS_Art_UnattendedVeh:
		m_pElsDlg1UnattendVeh.DisableEditFields(flag);
		m_pElsDlg1UnattendVeh.bOver = true;

		break;

	case ELS_Art_VehBreakdown:
		m_pElsDlg1VehBreakdown.DisableEditFields(flag);
		m_pElsDlg1VehBreakdown.bOver = true;

		break;

	case ELS_Art_Obstacles:
		m_pElsDlg1Obstacle.DisableEditFields(flag);
		m_pElsDlg1Obstacle.bOver = true;

		break;
	case ELS_Art_SlowTraffic:
		m_pElsDlg1SlowTraffic.DisableEditFields(flag);

		break;

	case ELS_Art_Weather:
		m_pElsDlg1Weather.DisableEditFields(flag);

		break;
	}

//	Do not disable the Edit fields for the response tab.
//	pParent->m_pElsDlg2.DisableEditFields(flag);

	pParent->m_pElsDlg3.DisableEditFields(flag);
}

CString CElsArterialBaseDlg::GetCurrentIR_ID()
{
	CString sCurID;
	GetDlgItem(IDC_ELS_ID)->GetWindowText(sCurID);
	return sCurID;
}

void CElsArterialBaseDlg::CheckPPorIP(char *sStatus, BYTE & TEM_AP_STATUS)
{
	// define the queue which size is 2
//	int TEM_AP_STATUS (1); // default value is Request IP

	VeriStatusQue.push(sStatus);
	int nQueSize = VeriStatusQue.size();

	if (nQueSize ==2)

	{
		CString test1 = VeriStatusQue.front();
		CString test2 = VeriStatusQue.back();
		if ((test1.Compare("Anticipated")== 0 )&& (test2.Compare("Confirmed") == 0))
		{
			//Dialog To Prompt User to select IP or PP
			CChosePlanDialog Dlg;
			int nSel(-1);
			if (Dlg.DoModal()==IDOK)
			{
				nSel = Dlg.m_nType;
				if (nSel == 0)
				{
					TEM_AP_STATUS = 0;
				}

				else
				{
					TEM_AP_STATUS = 1;
				}

	//			return TEM_AP_STATUS;
			}
		}
	}

	if (nQueSize > 2)
	{
		VeriStatusQue.pop();
	}

//	return TEM_AP_STATUS;
}

void CElsArterialBaseDlg::StoreToLocalBuffer(CIRDataBase *pIrIncident)
{
	// store the time info
	stIrRec.ir_start_time = pIrIncident->START_TIME;
	stIrRec.ir_end_time = pIrIncident->END_TIME;

	// Start Point / End Point Kilometer mark
	stIrRec.ZONE_ID  = pIrIncident->ZONE_ID;
	stIrRec.DN_LINK_ID = pIrIncident->DN_LINK_ID;
	stIrRec.DN_NODE_ID = pIrIncident->DN_NODE_ID;
	stIrRec.DIST_TO_UPNODE = pIrIncident->DIST_TO_UPNODE;
	stIrRec.DIST_TO_UP_LINK = pIrIncident->DIST_TO_LINK_UPNODE;
	stIrRec.START_X_COOR = pIrIncident->START_X_COOR;
	stIrRec.START_Y_COOR = pIrIncident->START_Y_COOR;
	stIrRec.END_X_COOR = pIrIncident->END_X_COOR;
	stIrRec.END_Y_COOR = pIrIncident->END_Y_COOR;
	stIrRec.UP_LINK_ID = pIrIncident->UP_LINK_ID;
	stIrRec.UP_NODE_ID = pIrIncident->UP_NODE_ID;
	stIrRec.DN_POINT = pIrIncident->DN_POINT;
	stIrRec.UP_POINT = pIrIncident->UP_POINT;
	stIrRec.DIR      = pIrIncident->DIR;
	stIrRec.LCC		 = pIrIncident->LOC_CODE;
	stIrRec.Q_END_X_COOR = pIrIncident->Q_END_X_COOR;
	stIrRec.Q_END_Y_COOR = pIrIncident->Q_END_Y_COOR;
	stIrRec.ROAD_NAME    = pIrIncident->ROAD_NAME;
	stIrRec.UP_NODE_DESC = pIrIncident->UP_NODE_DESC;
	stIrRec.DN_NODE_DESC = pIrIncident->DN_NODE_DESC;

	stIrRec.TUNNEL_X_COOR = pIrIncident->TUNNEL_X_COOR;
	stIrRec.TUNNEL_Y_COOR = pIrIncident->TUNNEL_Y_COOR;
	stIrRec.sOrigX.Format("%f", pIrIncident->START_X_COOR);
	stIrRec.sOrigY.Format("%f", pIrIncident->START_Y_COOR);

    stIrRec.FAX_COMMENTS = pIrIncident->FAX_COMMENTS ;

	stIrRec.DISPATCHED_VRS = pIrIncident->DISPATCHED_VRS;
	stIrRec.DISPATCHED_LTM = pIrIncident->DISPATCHED_LTM;
	stIrRec.DISPATCH_VRS_TIME = pIrIncident->DISPATCH_VRS_TIME;
	stIrRec.DISPATCH_LTM_TIME = pIrIncident->DISPATCH_LTM_TIME;
}

void CElsArterialBaseDlg::SetLaneBlockage(CIRDataBase *pIrIncident)
{
	// Set Lane blockage
	CString sLaneBlock = pIrIncident->LANE_BLOCKAGE;

	////------------------------------------------------------------------------
	sLaneBlock = sLaneBlock.Right(sLaneBlock.GetLength()-1);

     ///////////////// why load BmpMenuLib1[] twice ? It cause GDI resource leak!
	 //////////////// marked  by yxb 11/09/2005
  /*	for (int i= 0; i<BMP_LOGO_NUMBER; i++)
	{
		BmpMenuLib1[i].Detach();
	}

	for (i = 0; i < BMP_LOGO_NUMBER; i++) {
		BmpMenuLib1[i].LoadBitmap(Lane_Bmp_Table[i]);
	}
    */
	/////////////////////////////////////////

	iLaneID = 0; // Lane LS2
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Left(1));// nLaneBlock/nDiv;
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane_LS2, iLaneStatus[iLaneID]);
	iLaneID = 1; // Lane LS1
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));//sBlock[2]);
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane_LS1, iLaneStatus[iLaneID]);

	iLaneID = 2; // Lane RS2
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane_RS2, iLaneStatus[iLaneID]);

	iLaneID = 3; // Lane RS1
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane_RS1, iLaneStatus[iLaneID]);

	iLaneID = 4; // Lane 6
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane6, iLaneStatus[iLaneID]);

	iLaneID = 5; // Lane 5
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane5, iLaneStatus[iLaneID]);

	iLaneID = 6; // Lane 4
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane4, iLaneStatus[iLaneID]);

	iLaneID = 7; // Lane 3
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane3, iLaneStatus[iLaneID]);

	iLaneID = 8; // Lane 2
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane2, iLaneStatus[iLaneID]);

	iLaneID = 9; // Lane 1
	iLaneStatus[iLaneID] = atoi(sLaneBlock.Mid(iLaneID, 1));
	iLaneStatus[iLaneID] = iLaneStatus[iLaneID] -1;
	RedrawBmpBox(&m_Lane1, iLaneStatus[iLaneID]);
	//---------------------------------------------------------------------------
}

void CElsArterialBaseDlg::RetrieveFromLocalBuffer(CIRDataBase *pIrIncident)
{
	// Fill in the buffer, cater for both New IR and Existing IR.
	pIrIncident->DIST_TO_UPNODE = stIrRec.DIST_TO_UPNODE;
	pIrIncident->DIST_TO_LINK_UPNODE = stIrRec.DIST_TO_UP_LINK;
	pIrIncident->ZONE_ID  = stIrRec.ZONE_ID;
	pIrIncident->LOC_CODE = stIrRec.LCC;
	pIrIncident->DN_LINK_ID = stIrRec.DN_LINK_ID;
	pIrIncident->DN_NODE_ID = stIrRec.DN_NODE_ID;
	pIrIncident->DIST_TO_UPNODE = stIrRec.DIST_TO_UPNODE ;
	pIrIncident->START_X_COOR = stIrRec.START_X_COOR;
	pIrIncident->START_Y_COOR = stIrRec.START_Y_COOR;
	pIrIncident->END_X_COOR = stIrRec.END_X_COOR;
	pIrIncident->END_Y_COOR = stIrRec.END_Y_COOR;
	pIrIncident->UP_LINK_ID = stIrRec.UP_LINK_ID;
	pIrIncident->UP_NODE_ID = stIrRec.UP_NODE_ID;
	pIrIncident->UP_NODE_DESC = stIrRec.UP_NODE_DESC;
	pIrIncident->DN_NODE_DESC = stIrRec.DN_NODE_DESC;

	pIrIncident->TUNNEL_X_COOR = stIrRec.TUNNEL_X_COOR;
	pIrIncident->TUNNEL_Y_COOR = stIrRec.TUNNEL_Y_COOR;
	/*------------WangDa added to fix bug-----------*/
	pIrIncident->DN_POINT = stIrRec.DN_POINT;
	pIrIncident->UP_POINT = stIrRec.UP_POINT;

    /////////////yxb 10/10/2005 ///// data initialized only for Arterial Road.
        pIrIncident->ELS_ID1 = -1;
    	pIrIncident->ELS_ID2 = -1;
    ///////////////////////////////////////

	pIrIncident->FAX_COMMENTS  = stIrRec.FAX_COMMENTS;

	pIrIncident->DISPATCHED_VRS  = stIrRec.DISPATCHED_VRS;
	pIrIncident->DISPATCHED_LTM  = stIrRec.DISPATCHED_LTM;
	pIrIncident->DISPATCH_VRS_TIME  = stIrRec.DISPATCH_VRS_TIME;
	pIrIncident->DISPATCH_LTM_TIME  = stIrRec.DISPATCH_LTM_TIME;
}

void CElsArterialBaseDlg::GetLocationType(CIRDataBase *pIrIncident)
{
	for (int j=0;j<pApp->pIRHandling->IrLocTypeBuffer.GetSize(); j++)
	{
		if (pApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_DESC.Compare("Arterial Road") == 0)
		{
			pIrIncident->LOC_TYPE = pApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_ID;
			break;
		}
	}
}

void CElsArterialBaseDlg::NewIR(CIRDataBase *pIrIncident)
{
	pIrIncident->bCreateIR = true;
	pIrIncident->IR_ID = 0;

	// These fields are not availabe from GUI
	stIrRec.DIST_TO_UPNODE = atof(pFrame->m_Globe.stGisIrAsp.sDistanceToUpNode);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrAsp.sDistanceToUpLink);
	stIrRec.ZONE_ID    = atoi(pFrame->m_Globe.stGisIrAsp.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrAsp.sLinkID);
	stIrRec.DN_NODE_ID = atol(pFrame->m_Globe.stGisIrAsp.sDownNodeID);
	stIrRec.DIST_TO_UPNODE = atol(pFrame->m_Globe.stGisIrAsp.sDistanceToUpNode);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrAsp.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrAsp.sStartY);
	stIrRec.END_X_COOR   = atof(pFrame->m_Globe.stGisIrAep.sEndX);
	stIrRec.END_Y_COOR   = atof(pFrame->m_Globe.stGisIrAep.sEndY);
	stIrRec.UP_LINK_ID   = atol(pFrame->m_Globe.stGisIrAep.sLinkID);
	stIrRec.UP_NODE_ID   = atol(pFrame->m_Globe.stGisIrAep.sUpNodeID);
	stIrRec.LCC          = atoi(pFrame->m_Globe.stGisIrAsp.sLCC);
	stIrRec.DN_NODE_DESC = pFrame->m_Globe.stGisIrAsp.sDownNodeDesc;
	stIrRec.UP_NODE_DESC = pFrame->m_Globe.stGisIrAsp.sUpNodeDesc;
}

bool CElsArterialBaseDlg::VerifyDataValid(CIRDataBase *pIrIncident, CString &strComText)
{
	CString sRoadName;
	CElsAllView *pParent = (CElsAllView*)GetParent();
	int nSel = m_cVeriState.GetCurSel();
	if (nSel <0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please Select Verification State.";
		Dlg.DoModal();
		return false;
	}

	m_cVeriState.GetLBText( nSel, strComText);
	if (strComText.CompareNoCase("Over") == 0)
	{
		if (End_Time_Art<=0)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please Select the IR End Time.";
			Dlg.DoModal();
			return false;
		}

		if (pParent->m_pElsDlg3.Congestion_Status == TRUE) // if caused a congestion.
		{
			if (pParent->m_pElsDlg3.Congestion_End_Time <=0)
			{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Congestion End Time is not selected.";
			Dlg.DoModal();
			return false;
			}

			if (pParent->m_pElsDlg3.Congestion_Start_Time < Start_Time_Art )
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion Start Time shall be greater than incident start time.";
				Dlg.DoModal();

				return false;
			}
		}
	}

	// start time shall not be empty
	CString sTempStartTime;
	m_start_time.GetWindowText(sTempStartTime);
	sTempStartTime.TrimRight();
	if (sTempStartTime.CompareNoCase(_T("")) == 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Start Time is empty, please fill in the Start Time.";
		Dlg.DoModal();
		return false;
	}

	if (End_Time_Art >0 && pParent->m_pElsDlg3.Congestion_End_Time >0 )
	{
		if (strComText.CompareNoCase("Over") != 0)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Congestion and Incident End time is set. Please set Verification State to 'Over'.";
			Dlg.DoModal();
			return false;
		}
	}

	// Road Name cannot be null, must fill in from GIS,
	m_RoadName.GetWindowText(sRoadName);

	if (sRoadName.GetLength() == 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Arterial road name is empty, please fill in the road name from GIS.";
		Dlg.DoModal();
		return false;
	}
	else
	{
		pIrIncident->ROAD_NAME = sRoadName;
	}

	CElsAllView * pElsView=(CElsAllView * )pParentView;

	if (
		(End_Time_Art > 0)
		&&
		(pElsView->m_pElsDlg3.GetCongestionStatus() == false)
		)
		// if end time is selected, determine if congestion is selected
	{
		if (strComText.CompareNoCase("Over")!= 0) // if end time is selected, status not over
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Verification States shall be changed to 'Over' ";
			Dlg.DoModal();
			return false;
		}
	}

	if (End_Time_Art > 0) // if end time is selected, status shall be "Over"
	{
		if (End_Time_Art < Start_Time_Art) // End Time shall be greater than start time
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please Re-Select the IR End Time, End Time shall be greater than Start Time";
			Dlg.DoModal();
			return false;
		}
	}

	return true;
}

void CElsArterialBaseDlg::LoadSource()
{
	for (int i = 0; i<pApp->pIRHandling->IrSourceBuffer.GetSize();i++)
	{
		if (pApp->pIRHandling->IrSourceBuffer.ElementAt(i).DISP_SEQ != -1)
		m_cbo_source.AddString(pApp->pIRHandling->IrSourceBuffer.ElementAt(i).SOURCE_DESC);
	}

	m_cbo_source.SetCurSel(0);
}

void CElsArterialBaseDlg::LoadVerificationStatus()
{
	int i(-1);

	if (eElsType == ELS_Art_Roadworks || eElsType == ELS_Art_RoadBlock || eElsType == ELS_Art_Diversion || eElsType == ELS_Art_Miscellaneous)
	{
		for (i = 0; i<pApp->pIRHandling->IrVeriStateBuffer.GetSize();i++)
		{
			m_cVeriState.AddString(pApp->pIRHandling->IrVeriStateBuffer.ElementAt(i).VERI_STATE_DESC);
		}
	}

	else
	{
		for (i = 0; i<pApp->pIRHandling->IrVeriStateBuffer.GetSize();i++)
		{
			if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC.CompareNoCase("Anticipated") != 0)
			{
				m_cVeriState.AddString(pApp->pIRHandling->IrVeriStateBuffer.ElementAt(i).VERI_STATE_DESC);
			}
		}
	}
}

void CElsArterialBaseDlg::AR_WriteToLocalBufferFromSocket()
{
	stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrAcr.sRoadName;

	stIrRec.DIST_TO_UPNODE = atof(pFrame->m_Globe.stGisIrAcr.sDistanceToUpNode);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrAcr.sDistanceToUpLink);
	stIrRec.ZONE_ID    = atoi(pFrame->m_Globe.stGisIrAcr.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrAcr.sLinkID);
	stIrRec.DN_NODE_ID = atol(pFrame->m_Globe.stGisIrAcr.sDownNodeID);
	stIrRec.DN_SITE_ID = atol(pFrame->m_Globe.stGisIrAcr.sDownNodeSiteID);
	stIrRec.DIST_TO_UPNODE = atol(pFrame->m_Globe.stGisIrAcr.sDistanceToUpNode);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrAcr.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrAcr.sStartY);
	stIrRec.DN_NODE_DESC = pFrame->m_Globe.stGisIrAcr.sDownNodeDesc;
	stIrRec.UP_NODE_DESC = pFrame->m_Globe.stGisIrAcr.sUpNodeDesc;
	stIrRec.UP_NODE_ID   = atol(pFrame->m_Globe.stGisIrAcr.sUpNodeID);
	stIrRec.UP_SITE_ID = atol(pFrame->m_Globe.stGisIrAcr.sUpNodeSiteID);

	stIrRec.DIR = 0;
	stIrRec.sStartPointX=pFrame->m_Globe.stGisIrAcr.sStartX;
	stIrRec.sStartPointY=pFrame->m_Globe.stGisIrAcr.sStartY;

	stIrRec.END_X_COOR   = stIrRec.START_X_COOR;
	stIrRec.END_Y_COOR   = stIrRec.START_Y_COOR;
	stIrRec.UP_LINK_ID   = stIrRec.DN_LINK_ID;
	//	stIrRec.UP_NODE_ID   = stIrRec.DN_NODE_ID;

	stIrRec.LCC          = atoi(pFrame->m_Globe.stGisIrAsp.sLCC);

	/* if location code is yellow box */
	if (stIrRec.LCC == 1)
	{
		if (stIrRec.DIST_TO_UPNODE <= 20.0)
		{
			stIrRec.DN_NODE_ID = stIrRec.UP_NODE_ID;
			stIrRec.DN_NODE_DESC = stIrRec.UP_NODE_DESC;
			stIrRec.DN_SITE_ID = stIrRec.UP_SITE_ID;
		}

		else
		{
			stIrRec.UP_NODE_ID = stIrRec.DN_NODE_ID;
			stIrRec.UP_NODE_DESC = stIrRec.DN_NODE_DESC;
			stIrRec.UP_SITE_ID = stIrRec.DN_SITE_ID;
		}
	}

	CElsAllView * pParent=(CElsAllView *)GetParent();
	pParent->m_pElsDlg3.stIrRec.sConStartPointX = pFrame->m_Globe.stGisIrAcr.sStartX;
	pParent->m_pElsDlg3.stIrRec.sConStartPointY = pFrame->m_Globe.stGisIrAcr.sStartY;
}

/* This function is used to return the current IR status,
   if status is over, then block the GIS to send any start point
   or end point,
*/
CString CElsArterialBaseDlg::GetCurrentIRStatus()
{
		int nSel = m_cVeriState.GetCurSel();
		/*ver 6.36 fix state print*/
		if(m_cVeriState.GetCount() <= 4)
		{
			if(nSel >= 2)
				nSel++;
		}
		CString status = pApp->pIRHandling->GetVeriDesc(nSel);

		return status;
}

void CElsArterialBaseDlg::LoadIcons()
{
//pre-load the bmp logo for menu1/menu2
	for (int i = 0; i < BMP_LOGO_NUMBER; i++) {
		BmpMenuLib1[i].LoadBitmap(Lane_Bmp_Table[i]);
	}

	iLaneID = 0; // Lane LS2
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane_LS2, iLaneStatus[iLaneID]);
	iLaneID = 1; // Lane LS1
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane_LS1, iLaneStatus[iLaneID]);

	iLaneID = 2; // Lane RS2
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane_RS2, iLaneStatus[iLaneID]);

	iLaneID = 3; // Lane RS1
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane_RS1, iLaneStatus[iLaneID]);

	iLaneID = 4; // Lane 6
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane6, iLaneStatus[iLaneID]);

	iLaneID = 5; // Lane 5
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane5, iLaneStatus[iLaneID]);

	iLaneID = 6; // Lane 4
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane4, iLaneStatus[iLaneID]);

	iLaneID = 7; // Lane 3
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane3, iLaneStatus[iLaneID]);

	iLaneID = 8; // Lane 2
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane2, iLaneStatus[iLaneID]);

	iLaneID = 9; // Lane 1
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Lane1, iLaneStatus[iLaneID]);
}

BOOL CElsArterialBaseDlg::OnToolTipNotify(UINT id, NMHDR *pNMHDR, LRESULT *pResult)
{
 // need to handle both ANSI and UNICODE versions of the message
   TOOLTIPTEXTA* pTTTA = (TOOLTIPTEXTA*)pNMHDR;
   TOOLTIPTEXTW* pTTTW = (TOOLTIPTEXTW*)pNMHDR;
   CString strTipText;
   UINT nID = pNMHDR->idFrom;
   if (pNMHDR->code == TTN_NEEDTEXTA && (pTTTA->uFlags & TTF_IDISHWND) ||
      pNMHDR->code == TTN_NEEDTEXTW && (pTTTW->uFlags & TTF_IDISHWND))
   {
      // idFrom is actually the HWND of the tool
      nID = ::GetDlgCtrlID((HWND)nID);
   }

   CString sTemp1, sTemp2,sTemp3;
   sTemp1 = _T("");
   sTemp2 = sTemp1;
   sTemp3 = sTemp1;

   GetDlgItemText(IDC_UP_NODE_DESC,sTemp1);
   GetDlgItemText(IDC_DOWN_NODE_DESC,sTemp2);
   GetDlgItemText(IDC_ROAD_NAME, sTemp3);

   sTemp1.TrimLeft();
   sTemp2.TrimLeft();
   sTemp3.TrimLeft();

   if (nID == IDC_UP_NODE_DESC && sTemp1!= "") // will be zero on a separator
   {
	    strTipText = sTemp1;
   }

   if (nID == IDC_DOWN_NODE_DESC && sTemp2 != "")
   {
	   strTipText = sTemp2;
   }

   if (nID == IDC_ROAD_NAME && sTemp3 != "")
   {
	   strTipText = sTemp3;
   }

   if (pNMHDR->code == TTN_NEEDTEXTA)
      lstrcpyn(pTTTA->szText, strTipText, sizeof(pTTTA->szText));
   else
      _mbstowcsz(pTTTW->szText, strTipText, sizeof(pTTTW->szText));
   *pResult = 0;

   return TRUE;    // message was handled
}

CString CElsArterialBaseDlg::GetCurrentELS_ID()
{
	return _T("");
}

bool CElsArterialBaseDlg::SearchCurIRList(long cause)
{
	// Platform and Fallaback mode
	if (pFrame->m_pIRListView == NULL)
		return false;

	CElsListView *pView = (CElsListView*) (pFrame->m_pIRListView->GetActiveView());
	int nIndex(-1);
	CString sCause;
	sCause.Format("%d", cause);
	bool bRes = pView->Search_IR_ELS_ID(sCause, nIndex);

	return bRes;
}

void CElsArterialBaseDlg::OnExpandToggle()
{
	if(m_expanded == FALSE) {
		ShowLaneBlockage(FULL_LANE);
		m_cExpand.SetWindowText(">>");
		m_expanded = TRUE;
	}
	else {
		ShowLaneBlockage( atoi(pFrame->m_Globe.stGisIrAcr.sTotalLanes) ) ;
		m_cExpand.SetWindowText("<<");
		m_expanded = FALSE;
	}
}
