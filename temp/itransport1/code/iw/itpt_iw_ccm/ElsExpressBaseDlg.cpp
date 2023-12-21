// ElsExpressBaseDlg.cpp : implementation file
//
/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:14
filename: 	C:\IW\ElsExpressBaseDlg.cpp
file path:	C:\IW
file base:	ElsExpressBaseDlg
file ext:	cpp
author:		Yinghe, Yangh xiaobo
purpose:	This program demonstrates a base class that for Expressway IR
**********************************************************************/

#include "stdafx.h"
#include "iw.h"
#include "ElsExpressBaseDlg.h"
#include "SvrConnectedSock.h"
#include "MainFrm.h"
#include "ChosePlanDialog.h"
#include "ElsListView.h"
#include "IRHandling.h"
#include "StringUtil.h"
#include "ElsAllView.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const static int FULL_LANE = 7; //2 lanes added by Zhenbiao 

/////////////////////////////////////////////////////////////////////////////
// CElsExpressBaseDlg dialog

static int Lane_Bmp_Table[] = {
	IDB_BM_LANE_NORMAL,
	IDB_BM_LANE_EVENT,
	IDB_BM_LANE_CLOSE_LTA,
	IDB_BM_LANE_CLOSE_EVENT,
	IDB_BM_LANE_BLANK,
	IDB_BM_LANE_SHOULDER,
};

CElsExpressBaseDlg::CElsExpressBaseDlg(CWnd* pParent /*=NULL*/)
: CControllableDialog(CElsExpressBaseDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CElsExpressBaseDlg)
	m_strIRID = _T("");
	m_sRelatedELS = _T("");
	m_sSourceOther = _T("");
	m_sCAM_ID = _T("");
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

	stIrRec.DN_NODE_DESC =_T("");
	stIrRec.UP_NODE_DESC =_T("");

	stIrRec.sTunnelX = "0";
	stIrRec.sTunnelY = "0";
	stIrRec.sOrigTunX = "0";
	stIrRec.sOrigTunY = "0";
	stIrRec.TUNNEL_X_COOR = 0.0;
	stIrRec.TUNNEL_Y_COOR = 0.0;

	stIrRec.UP_NODE_ID = 0;
	stIrRec.DN_NODE_ID = 0;
	stIrRec.UP_NODE_SITE_ID = 0;
	stIrRec.DN_NODE_SITE_ID = 0;

	stIrRec.ir_start_time = 0;
	stIrRec.ir_end_time = 0;

	stIrRec.DISPATCH_VRS_TIME = 0;
    stIrRec.DISPATCH_LTM_TIME = 0;

	nActualLane = 6;

	m_expanded = FALSE;
}

void CElsExpressBaseDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CElsExpressBaseDlg)
	DDX_Control(pDX, IDC_IMPORTANT, m_importantChk);
	DDX_Control(pDX, IDC_EXPAND, m_cExpand);
	DDX_Control(pDX, IDC_SIMULATED, m_cSimulation);
	DDX_Control(pDX, IDC_LOCATION_DETAIL, m_LocationSub);
	DDX_Control(pDX, IDC_LOCATION_CODE, m_LocationCode);
	DDX_Control(pDX, IDC_STAGE, m_cVeriState);
	DDX_Control(pDX, IDC_STATIC_ARROW, m_static_arrow);
	DDX_Control(pDX, IDC_SOURCE_OTHERS, m_source_others);
	DDX_Control(pDX, IDC_CBO_SOURCE, m_cbo_source);
	DDX_Control(pDX, IDC_START_TIME, m_start_time);
	DDX_Control(pDX, IDC_END_TIME, m_end_time);
	DDX_Control(pDX, IDC_ROAD_NAME, m_RoadName);
	DDX_Control(pDX, IDC_DIRECTION, m_Direction);
	DDX_Control(pDX, IDC_ST_LANE2, m_Lane2Title);
	DDX_Control(pDX, IDC_ST_LANE_BLOCKAGE, m_LaneBlockage);
	DDX_Control(pDX, IDC_ST_SHOULDER, m_ShouldTitle);
	DDX_Control(pDX, IDC_ST_LANE7, m_Lane7Title);
	DDX_Control(pDX, IDC_ST_LANE6, m_Lane6Title);
	DDX_Control(pDX, IDC_ST_LANE5, m_Lane5Title);
	DDX_Control(pDX, IDC_ST_LANE4, m_Lane4Title);
	DDX_Control(pDX, IDC_ST_LANE3, m_Lane3Title);
	DDX_Control(pDX, IDC_ST_LANE1, m_Lane1Title);
	DDX_Control(pDX, IDC_START_POINT, m_StartPoint);
	DDX_Control(pDX, IDC_END_POINT, m_EndPoint);
	DDX_Control(pDX, IDC_BT_START_TIME, m_StartTimeBn);
	DDX_Control(pDX, IDC_BT_END_TIME, m_EndTimeBn);
	DDX_Control(pDX, IDC_BM_SHOULDER, m_Shoulder);
	DDX_Control(pDX, IDC_BM_LANE7, m_Lane7);
	DDX_Control(pDX, IDC_BM_LANE6, m_Lane6);
	DDX_Control(pDX, IDC_BM_LANE5, m_Lane5);
	DDX_Control(pDX, IDC_BM_LANE4, m_Lane4);
	DDX_Control(pDX, IDC_BM_LANE3, m_Lane3);
	DDX_Control(pDX, IDC_BM_LANE2, m_Lane2);
	DDX_Control(pDX, IDC_BM_LANE1, m_Lane1);
	DDX_Control(pDX, IDC_EXPRESS_TAB, m_TabCtl);
	DDX_Text(pDX, IDC_ELS_ID, m_strIRID);
	DDX_Text(pDX, IDC_RELATED_ELS, m_sRelatedELS);
	DDV_MaxChars(pDX, m_sRelatedELS, 9);
	DDX_Text(pDX, IDC_SOURCE_OTHERS, m_sSourceOther);
	DDV_MaxChars(pDX, m_sSourceOther, 20);
	DDX_Text(pDX, IDC_IMAGE, m_sCAM_ID);
	DDV_MaxChars(pDX, m_sCAM_ID, 20);
	DDX_Control(pDX, IDC_CHECK_VRS, m_cDispatchVRS);
	DDX_Control(pDX, IDC_CHECK_LTM, m_cDispatchLTM);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CElsExpressBaseDlg, CDialog)
	//{{AFX_MSG_MAP(CElsExpressBaseDlg)
	ON_NOTIFY(TCN_SELCHANGE, IDC_EXPRESS_TAB, OnSelchangeExpressTab)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_BM_SHOULDER, OnBmShoulder)
	ON_BN_CLICKED(IDC_BM_LANE7, OnBmLane7)
	ON_BN_CLICKED(IDC_BM_LANE6, OnBmLane6)
	ON_BN_CLICKED(IDC_BM_LANE5, OnBmLane5)
	ON_BN_CLICKED(IDC_BM_LANE4, OnBmLane4)
	ON_BN_CLICKED(IDC_BM_LANE3, OnBmLane3)
	ON_BN_CLICKED(IDC_BM_LANE2, OnBmLane2)
	ON_BN_CLICKED(IDC_BM_LANE1, OnBmLane1)
	ON_WM_PAINT()
	ON_BN_CLICKED(IDC_END_TIME, OnEndTime)
	ON_BN_CLICKED(IDC_START_TIME, OnStartTime)
	ON_BN_CLICKED(IDC_BT_START_TIME, OnBtStartTime)
	ON_BN_CLICKED(IDC_BT_END_TIME, OnBtEndTime)
	ON_CBN_SELCHANGE(IDC_CBO_SOURCE, OnSelchangeCboSource)
	ON_BN_CLICKED(IDC_VIEW_ELS, OnViewEls)
	ON_BN_CLICKED(IDC_EXPAND, OnExpandToggle)
	ON_BN_CLICKED(IDC_SIMULATED, OnSimulated)
	ON_BN_CLICKED(IDC_IMPORTANT, OnImportant)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CElsExpressBaseDlg message handlers

BOOL CElsExpressBaseDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	// Set the main ir type for Els4Tab,
	CElsAllView * pElsView=(CElsAllView * )pParentView;

	LoadBitmapBtns();

	InitTab();

	Start_Time_Exp = 0;
	End_Time_Exp = 0;

	OnBtStartTime();

	//pre-load the bmp logo for menu1/menu2
	for (int i = 0; i < BMP_LOGO_NUMBER; i++) {
		BmpMenuLib1[i].LoadBitmap(Lane_Bmp_Table[i]);
	}

	iLaneID = 0; // Shoulder
	iLaneStatus[iLaneID] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);//GetMenuItemIndex(IDB_BM_LANE_SHOULDER);
	RedrawBmpBox(&m_Shoulder, iLaneStatus[iLaneID]);
	ShowLaneBlockage(FULL_LANE); //Show All Lanes
	// Load the Verification Status.

	if(pApp->pIRHandling->IsKPEIR(pApp->pIRHandling->sRoadName))
		LoadVerificationStatus_KPE();
	else
		LoadVerificationStatus(); /* Fill in verification status combo box accordingly, */

	LoadSource(); /* Fill in the source combo box */

	//  View GIS Button
	GetDlgItem(IDC_VIEW_GIS)->EnableWindow(FALSE);
	//	LoadLocationCode(); /* this function shall be removed for the control type has changed to the cstatic, */

	// If This is triggered from GIS, and is Expressway IR
	if( pFrame->m_Globe.stGisIrEcr.bReceived == TRUE ) {
		if (pFrame->m_Globe.stGisIrEcr.bExpressway == TRUE) {
			FillDirection();

			int iSel = atoi(pFrame->m_Globe.stGisIrEcr.sLocType);
			ShowLocationType(iSel, pFrame->m_Globe.stGisIrEcr.sLocDetail);

			FillStartPointKM();
			EX_WriteToLocalBufferFromSocket();
			ShowLaneBlockage( atoi(pFrame->m_Globe.stGisIrEcr.sTotalLanes) ) ;
			pFrame->m_Globe.stGisIrEcr.bReceived=FALSE;
		}
	}
	// If triggered from GIS, and is Tunnel IR
	if( pFrame->m_Globe.stGisIrTcr.bReceived == TRUE ) {
		FillTunnelDirection();
		int iSel = atoi(pFrame->m_Globe.stGisIrTcr.sLocType);
		ShowLocationType(iSel, pFrame->m_Globe.stGisIrTcr.sLocDetail);

		FillTunnelStartPointKM();

		FillTunnelRoadName();

		TUN_WriteToLocalBufferFromSocket();

		if(pFrame->m_Globe.stGisIrTcr.sRoadName.CompareNoCase("FCT") == 0){
			ShowLaneBlockage_NoShoulder( atoi(pFrame->m_Globe.stGisIrTcr.sTotalLanes) ) ;
		}
		else {
			ShowLaneBlockage( atoi(pFrame->m_Globe.stGisIrTcr.sTotalLanes) ) ;
		}

		pFrame->m_Globe.stGisIrTcr.bReceived = FALSE;
	}

	// If triggered from GIS, and is EA IR
	if( pFrame->m_Globe.stGisIrCcr.bReceived == TRUE ) {
		FillEADirection();
		int locCode = atoi(pFrame->m_Globe.stGisIrCcr.sLocCode);
		CString locDetail = pFrame->m_Globe.stGisIrCcr.sLocDetail;
		ShowEALocationType(locCode, locDetail);
		FillEAStartPointKM();
		EA_WriteToLocalBufferFromSocket();
		ShowLaneBlockage(atoi(pFrame->m_Globe.stGisIrCcr.sTotalLanes));
		pFrame->m_Globe.stGisIrCcr.bReceived = FALSE;
	}

	// If triggered from GIS, and is Junction IR
	if( pFrame->m_Globe.stGisIrJcr.bReceived == TRUE ) {
		FillJunctionDirection();
		int locCode = atoi(pFrame->m_Globe.stGisIrJcr.sLocCode1);
		CString locDetail = pFrame->m_Globe.stGisIrJcr.sLocDetail1;
		ShowJunctionLocationType(locCode, locDetail);
		FillJunctionRoadName();
		FillJunctionStartPointKM();
		JUNC_WriteToLocalBufferFromSocket();
		ShowLaneBlockage(atoi(pFrame->m_Globe.stGisIrJcr.sTotalLanes1));
		pFrame->m_Globe.stGisIrJcr.bReceived = FALSE;
	}

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			GetDlgItem(IDC_ELS_ID)->ShowWindow(SW_SHOW);
			GetDlgItem(IDC_IR_ID_LABEL)->ShowWindow(SW_SHOW);

			GetDlgItem(IDC_NOTIFICATION)->ShowWindow(SW_SHOW);
			GetDlgItem(IDC_CHECK_VRS)->ShowWindow(SW_SHOW);
			GetDlgItem(IDC_CHECK_LTM)->ShowWindow(SW_SHOW);
			break;
		case FALLBACK_MODE:
			GetDlgItem(IDC_ELS_ID)->ShowWindow(SW_HIDE);
			GetDlgItem(IDC_IR_ID_LABEL)->ShowWindow(SW_HIDE);

			break;
	}

	// For the MainIR, expressway and tunnel shall be the same.
	pElsView->m_pElsDlg4.SetMainIRType(EXPRESSWAY);

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CElsExpressBaseDlg::LoadBitmapBtns()
{
	if (!m_StartTimeBn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN, IDB_BT_TIMEFOCUS)
			||!m_EndTimeBn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN, IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}
}

void CElsExpressBaseDlg::InitTab()
{
	CPoint point;
	RECT rc;
	int nPageID = 0;

	m_TabCtl.GetWindowRect(&rc);
	point.x=rc.left-35;
	point.y=rc.top-133;
	m_TabCtl.SetTopLeftCorner(point);

	CElsAllView * pElsView=(CElsAllView * )pParentView;
	pElsView->pParentFrame->SetWindowText(pElsView->sElsTypeTitle[eElsType]);

	if(CIRHandling::IsIrAccident(eElsType))
	{
		m_pElsDlg1Accident.Create (IDD_DLG_ELS_EVENT_ACCIDENT, this);
		m_TabCtl.AddTab (&m_pElsDlg1Accident, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrRoadworks(eElsType))
	{
		m_pElsDlg1Roadworks.Create (IDD_DLG_ELS_EVENT_ROADWORKS, this);
		m_TabCtl.AddTab (&m_pElsDlg1Roadworks, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrUnattendedVeh(eElsType))
	{
		m_pElsDlg1UnattendVeh.Create (IDD_DLG_ELS_EVENT_UNATTENDED_VEH, this);
		m_TabCtl.AddTab (&m_pElsDlg1UnattendVeh, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrVehBreakdown(eElsType))
	{
		m_pElsDlg1VehBreakdown.Create (IDD_DLG_ELS_EVENT_VEH_BREAKDOWN, this);
		m_TabCtl.AddTab (&m_pElsDlg1VehBreakdown, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrObstacles(eElsType))
	{
		m_pElsDlg1Obstacle.Create (IDD_DLG_ELS_EVENT_OBSTACLE, this);
		m_TabCtl.AddTab (&m_pElsDlg1Obstacle, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrDiversion(eElsType))
	{
		m_pElsDlg1Diversion.Create (IDD_DLG_ELS_EVENT_DIVERSION, this);
		m_TabCtl.AddTab (&m_pElsDlg1Diversion, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrMiscellaneous(eElsType))
	{
		m_pElsDlg1Miscellance.Create (IDD_DLG_ELS_EVENT_MISCELLANEOUS, this);
		m_TabCtl.AddTab (&m_pElsDlg1Miscellance, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrSlowTraffic(eElsType))
	{
		m_pElsDlg1SlowTraffic.Create (IDD_DLG_ELS_EVENT_SLOW_TRAFFIC, this);
		m_TabCtl.AddTab (&m_pElsDlg1SlowTraffic, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrWeather(eElsType))
	{
		m_pElsDlg1Weather.Create (IDD_DLG_ELS_EVENT_WEATHER, this);
		m_TabCtl.AddTab (&m_pElsDlg1Weather, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrRoadBlock(eElsType))
	{
		m_pElsDlg1Roadblock.Create (IDD_DLG_ELS_EVENT_ROAD_BLOACK, this);
		m_TabCtl.AddTab (&m_pElsDlg1Roadblock, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrFire(eElsType))
	{
		m_pElsDlg1Fire.Create (IDD_DLG_ELS_EVENT_FIRE, this);
		m_TabCtl.AddTab (&m_pElsDlg1Fire, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrPlantFailure(eElsType))
	{
		m_pElsDlg1PlantFailure.Create (IDD_DLG_ELS_EVENT_PLANTFAILURE, this);
		m_TabCtl.AddTab (&m_pElsDlg1PlantFailure, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	if(CIRHandling::IsIrReverseFlow(eElsType))
	{
		m_pElsDlg1ReverseFlow.Create (IDD_DLG_ELS_EVENT_REVERSEFLOW, this);
		m_TabCtl.AddTab (&m_pElsDlg1ReverseFlow, pElsView->sElsTypeTitle[eElsType], nPageID++);
	}

	m_TabCtl.SetSelectedColor(RGB(0, 0, 255));
	m_TabCtl.SetMouseOverColor(RGB(255, 80, 80));
}

void CElsExpressBaseDlg::OnSelchangeExpressTab(NMHDR* pNMHDR, LRESULT* pResult)
{
	*pResult = 0;
}

void CElsExpressBaseDlg::OnViewGis()
{
	CIWApp *pApp = (CIWApp*) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	if (pFrame->bSocketConnected)//if GIS is ready
	{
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

BOOL CElsExpressBaseDlg::OnCommand(WPARAM wParam, LPARAM lParam)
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

void CElsExpressBaseDlg::OnStaticBmpBox()
{
	CMenu m_m1;
	RECT boxRect;

	if (m_m1.CreatePopupMenu()) {
		// load bmp
		//for (int i = 0; i < BMP_MENU_NUMBER1; i++) {
		for (int i = 0; i < 5; i++) {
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

void CElsExpressBaseDlg::OnBmShoulder()
{
	CString sLocation;
	m_LocationCode.GetWindowText(sLocation);
	iLaneID = 0;
	bmpCurrentBox = &m_Shoulder;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane7() 
{
	iLaneID = 4;
	bmpCurrentBox = &m_Lane7;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane6() 
{
	iLaneID = 5;
	bmpCurrentBox = &m_Lane6;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane5()
{
	iLaneID = 6;
	bmpCurrentBox = &m_Lane5;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane4()
{
	iLaneID = 7;
	bmpCurrentBox = &m_Lane4;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane3()
{
	iLaneID = 8;
	bmpCurrentBox = &m_Lane3;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane2()
{
	iLaneID = 9;
	bmpCurrentBox = &m_Lane2;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::OnBmLane1()
{
	iLaneID = 10;
	bmpCurrentBox = &m_Lane1;
	OnStaticBmpBox();
}

void CElsExpressBaseDlg::RedrawBmpBox(CStatic *bmpBox, int idBmp)
{
	bmpBox->SetBitmap(BmpMenuLib1[idBmp].operator HBITMAP());
	bmpBox->ShowWindow(SW_SHOW);
}

int CElsExpressBaseDlg::GetMenuItemIndex(int iCmdID)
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

void CElsExpressBaseDlg::OnPaint()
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
		CDialog::OnPaint();
	}
}

void CElsExpressBaseDlg::ShowLaneBlockage(int iNumber)
{
	nActualLane = iNumber;

	iLaneStatus[0] = 0;

	for (int i = 1; i <= 10; ++i)
	{
		iLaneStatus[i] = -1;
	}

	m_Lane1.ShowWindow(SW_HIDE);
	m_Lane2.ShowWindow(SW_HIDE);
	m_Lane3.ShowWindow(SW_HIDE);
	m_Lane4.ShowWindow(SW_HIDE);
	m_Lane5.ShowWindow(SW_HIDE);
	m_Lane6.ShowWindow(SW_HIDE);
	m_Lane7.ShowWindow(SW_HIDE);


	m_Lane1Title.ShowWindow(SW_HIDE);
	m_Lane2Title.ShowWindow(SW_HIDE);
	m_Lane3Title.ShowWindow(SW_HIDE);
	m_Lane4Title.ShowWindow(SW_HIDE);
	m_Lane5Title.ShowWindow(SW_HIDE);
	m_Lane6Title.ShowWindow(SW_HIDE);
	m_Lane7Title.ShowWindow(SW_HIDE);

	//m_Shoulder.ShowWindow(SW_HIDE);
	m_Shoulder.ShowWindow(SW_SHOW);
	m_ShouldTitle.ShowWindow(SW_SHOW);
	iLaneStatus[0] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	RedrawBmpBox(&m_Shoulder, iLaneStatus[0]);

	if ((CIRHandling::IsIrEA(eElsType) || CIRHandling::IsIrJunction(eElsType)) && (!CIRHandling::IsRoadShoulderEnabled(stIrRec.ROAD_NAME)))
	{
		iLaneStatus[0] = 9;
		RedrawBmpBox(&m_Shoulder, iLaneStatus[0]);
		m_Shoulder.ShowWindow(SW_HIDE);
		m_ShouldTitle.ShowWindow(SW_HIDE);
	}

	if (iNumber >= 1)
	{
		m_Lane1.ShowWindow(SW_SHOWNORMAL);
		m_Lane1Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[10] = 0;
		iLaneStatus[10] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane1, iLaneStatus[10]);
	}
	if (iNumber >= 2)
	{
		m_Lane2.ShowWindow(SW_SHOWNORMAL);
		m_Lane2Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[9] = 0;
		iLaneStatus[9] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane2, iLaneStatus[9]);
	}
	if (iNumber >= 3)
	{
		m_Lane3.ShowWindow(SW_SHOWNORMAL);
		m_Lane3Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[8] = 0;
		iLaneStatus[8] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane3, iLaneStatus[8]);
	}
	if (iNumber >= 4)
	{
		m_Lane4.ShowWindow(SW_SHOWNORMAL);
		m_Lane4Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[7] = 0;
		iLaneStatus[7] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane4, iLaneStatus[7]);
	}
	if (iNumber >= 5)
	{
		m_Lane5.ShowWindow(SW_SHOWNORMAL);
		m_Lane5Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[6] = 0;
		iLaneStatus[6] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane5, iLaneStatus[6]);
	}
	if (iNumber >= 6)
	{
		m_Lane6.ShowWindow(SW_SHOWNORMAL);
		m_Lane6Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[5] = 0;
		iLaneStatus[5] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane6, iLaneStatus[5]);
	}
	if (iNumber >= 7)
	{
		m_Lane7.ShowWindow(SW_SHOWNORMAL);
		m_Lane7Title.ShowWindow(SW_SHOWNORMAL);
		//	iLaneStatus[4] = 0;
		iLaneStatus[4] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane7, iLaneStatus[4]);
	}
}

void CElsExpressBaseDlg::ShowLaneBlockage_NoShoulder(int iNumber)
{
	nActualLane = iNumber;

	iLaneStatus[10] = -1;
	iLaneStatus[6] = -1;
	iLaneStatus[7] = -1;
	iLaneStatus[8] =-1;
	iLaneStatus[9] = -1;
	iLaneStatus[0] = 0;
	iLaneStatus[1] = -1;
	iLaneStatus[2] = -1;
	iLaneStatus[3] = -1;
	iLaneStatus[4] = -1;
	iLaneStatus[5] = -1;

	m_Lane1.ShowWindow(SW_HIDE);
	m_Lane2.ShowWindow(SW_HIDE);
	m_Lane3.ShowWindow(SW_HIDE);
	m_Lane4.ShowWindow(SW_HIDE);
	m_Lane5.ShowWindow(SW_HIDE);
	m_Lane6.ShowWindow(SW_HIDE);
	m_Lane7.ShowWindow(SW_HIDE);

	m_Lane1Title.ShowWindow(SW_HIDE);
	m_Lane2Title.ShowWindow(SW_HIDE);
	m_Lane3Title.ShowWindow(SW_HIDE);
	m_Lane4Title.ShowWindow(SW_HIDE);
	m_Lane5Title.ShowWindow(SW_HIDE);
	m_Lane6Title.ShowWindow(SW_HIDE);
	m_Lane7Title.ShowWindow(SW_HIDE);

	m_ShouldTitle.ShowWindow(SW_HIDE);
	m_Shoulder.ShowWindow(SW_HIDE);
	iLaneStatus[0] = GetMenuItemIndex(IDB_BM_LANE_BLANK);
	//iLaneStatus[0] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
	//RedrawBmpBox(&m_Shoulder, iLaneStatus[0]);

	if (iNumber >= 1)
	{
		m_Lane1.ShowWindow(SW_SHOWNORMAL);
		m_Lane1Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[10] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane1, iLaneStatus[10]);
	}
	if (iNumber >= 2)
	{
		m_Lane2.ShowWindow(SW_SHOWNORMAL);
		m_Lane2Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[9] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane2, iLaneStatus[9]);
	}
	if (iNumber >= 3)
	{
		m_Lane3.ShowWindow(SW_SHOWNORMAL);
		m_Lane3Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[8] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane3, iLaneStatus[8]);
	}
	if (iNumber >= 4)
	{
		m_Lane4.ShowWindow(SW_SHOWNORMAL);
		m_Lane4Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[7] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane4, iLaneStatus[7]);
	}
	if (iNumber >= 5)
	{
		m_Lane5.ShowWindow(SW_SHOWNORMAL);
		m_Lane5Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[6] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane5, iLaneStatus[6]);
	}
	if (iNumber >= 6)
	{
		m_Lane6.ShowWindow(SW_SHOWNORMAL);
		m_Lane6Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[5] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane6, iLaneStatus[5]);
	}
	if (iNumber >= 7)
	{
		m_Lane7.ShowWindow(SW_SHOWNORMAL);
		m_Lane7Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[4] = GetMenuItemIndex(IDB_BM_LANE_NORMAL);
		RedrawBmpBox(&m_Lane7, iLaneStatus[4]);
	}
}

void CElsExpressBaseDlg::OnStartTime()
{
	//	CTime myTime = stIrRec.ir_start_time;

	// modified to cater for click twice, 01/09/2004
	CTime myTime =  Start_Time_Exp;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0) // if previously already filled in
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		m_start_time.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		Start_Time_Exp = myTime.GetTime(); // time in second
	}

	if (nResponse == IDNO)
	{
		m_start_time.SetWindowText(_T(""));
		Start_Time_Exp = 0;
	}
}

void CElsExpressBaseDlg::OnEndTime()
{
	CTime myTime = End_Time_Exp;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0) // if previously already filled in
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		//display new date
		m_end_time.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		End_Time_Exp = myTime.GetTime(); // time in second
	}

	if (nResponse == IDNO)
	{
		m_end_time.SetWindowText(_T(""));
		End_Time_Exp = 0;
	}
}

void CElsExpressBaseDlg::OnBtStartTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_start_time.SetWindowText(strDate);
	//store date
	Start_Time_Exp = myTime.GetTime(); // time in second
}

void CElsExpressBaseDlg::OnBtEndTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_end_time.SetWindowText(strDate);
	//store date
	End_Time_Exp = myTime.GetTime(); // time in second
}

void CElsExpressBaseDlg::OnSelchangeCboSource()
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

bool CElsExpressBaseDlg::RetrieveDlgData(CIRDataBase *pIrIncident)
{
	CString sTemp;
	int nTemp(-1);
	bool bCreateIR(false);
	CString strComText;
	char *sText;

	UpdateData(TRUE);
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	CElsAllView *pParent = (CElsAllView*)GetParent();

	int nBufSize(-1);

	// One Lane must be selected

	int laneBlockageStatus = IsLaneBlockageValid(); 
	if (laneBlockageStatus == 0)
		pIrIncident->LANE_BLOCKAGE = GetLaneBlockage();
	else if (laneBlockageStatus == -1)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please select a lane before saving.";
		Dlg.DoModal();
		return false;
	}
	else if (laneBlockageStatus == -2)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "There is a blank lane among non-blank lanes. Please modify your lane selection.\n Note: If the blank lane button is not available. Please click on [<<] button to expand selection";
		Dlg.DoModal();
		return false;
	}

	bool bVerify = VerifyDataValid(pIrIncident, strComText);
	if (bVerify == false)
		return false;

	sText = strdup((LPCSTR) strComText);
	GetLocationType(pIrIncident);
	GetDlgItem(IDC_ELS_ID)->GetWindowText(sTemp);
	if (sTemp.Compare("")==0)
	{
		// no ID, need to create
		pIrIncident->bCreateIR = true;
		// request IP
		pIrIncident->TEM_AP_STATUS = 1;
		//	NewIR(pIrIncident);
	}
	else
	{// already has IR ID
		pIrIncident->bCreateIR = false;
		pIrIncident->IR_ID = atoi(sTemp);
		CheckPPorIP(sText, pIrIncident->TEM_AP_STATUS);
	}

	Get_ELS_ID();

	//Retrieve from local buffer
	RetrieveFromLocalBuffer(pIrIncident);

	// Get Simulated Flag
	nTemp = m_cSimulation.GetCheck();
	if (nTemp == 0)
	{
		pIrIncident->simulated = false;
	}
	if (nTemp == 1)
	{
		pIrIncident->simulated = true;
	}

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

	pIrIncident->START_TIME = Start_Time_Exp;
	pIrIncident->END_TIME = End_Time_Exp;

	// Get Road Name
	GetDlgItem(IDC_ROAD_NAME)->GetWindowText(sTemp);
	if (sTemp.CompareNoCase("CTE Tunnel") == 0)
	{
		pIrIncident->ROAD_NAME = "TUN";
	}
	else
	{
		pIrIncident->ROAD_NAME = sTemp;

		//for KPE IR change Name to "KPE"
		// get KPE IR ture Road Name.
		GetDlgItem(IDC_UP_NODE_DESC_KPE)->GetWindowText(sTemp);
		if ((sTemp) != ""){
			pIrIncident->ROAD_NAME = "KPE";
			pIrIncident->UP_NODE_DESC =sTemp;
		}

		if (CIRHandling::IsIrJunction(eElsType))
			pIrIncident->ROAD_NAME = stIrRec.ROAD_NAME;
	}

	// Get Image
	GetDlgItem(IDC_IMAGE)->GetWindowText(sTemp);
	pIrIncident->CAM_ID = sTemp;

	// Get Source
	nTemp = m_cbo_source.GetCurSel();
	m_cbo_source.GetLBText(nTemp, sTemp);
	pIrIncident->SOURCE = pApp->pIRHandling->GetSourceID(sTemp);

	// Source others
	m_source_others.GetWindowText(pIrIncident->SOURCE_OTH);

	// Get Related IR ID,
	long lCause_IR = atol(m_sRelatedELS);
	if (lCause_IR > 0)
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

	return true;
}

void CElsExpressBaseDlg::SetTextField(CIRDataBase *pIrIncident)
{
	CString strIR_ID, sTemp, sDir, sDirDesc, sStartKM, sEndKM;
	CString sState;
	int nTemp(-1);
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CElsAllView * pElsView=(CElsAllView * )pParentView;

	if (pElsView == NULL)
		return;
	// Enable or Disable Save button

	CIWErrorLog LOG;
	CString sMsg;
	sMsg.Format("ir id: %d, els_id1: %d, els_id2: %d, waiting_els: %d",
			pIrIncident->IR_ID,
			pIrIncident->ELS_ID1,
			pIrIncident->ELS_ID2,
			pIrIncident->waiting_els);

	if (pElsView->sCurrentIRType.CompareNoCase("Current") == 0)
	{
		if (pIrIncident->waiting_els == true || pIrIncident->bIrSaveButton == false)
		{
			pElsView->EnableSaveButton(FALSE);
			pElsView->m_pElsDlg4.LockButton(true);
		}

		else
		{
			pElsView->EnableSaveButton(FALSE);
		}
	}

	if (pElsView->sCurrentIRType.CompareNoCase("History") == 0)
	{
		if (pIrIncident->bIrSaveButton == false)
		{
			pElsView->EnableSaveButton(FALSE);
			pElsView->m_pElsDlg4.SetCtlBtnStatus(FALSE);
		}
		else
		{
			pElsView->EnableSaveButton(TRUE);
		}
	}

	strIR_ID.Format("%d", pIrIncident->IR_ID);
	GetDlgItem(IDC_ELS_ID)->SetWindowText(strIR_ID);

	//* If the ELS ID is greater than 0, enable View GIS Button*/
	GetDlgItem(IDC_VIEW_GIS)->EnableWindow(TRUE);

	// Set ELS_ID1
	if (pIrIncident->ELS_ID1 > 0)
	{
		strIR_ID.Format("%d", pIrIncident->ELS_ID1);
		GetDlgItem(IDC_ELS_ID1)->SetWindowText(strIR_ID);
		stIrRec.ELS_ID1  = pIrIncident->ELS_ID1;
	}

	// Set ELS_ID2
	if (pIrIncident->ELS_ID2 > 0)
	{
		strIR_ID.Format("%d", pIrIncident->ELS_ID2);
		GetDlgItem(IDC_ELS_ID2)->SetWindowText(strIR_ID);
		stIrRec.ELS_ID2  = pIrIncident->ELS_ID2;
	}

	CString sTitle, sNewTitle, sIrId, sElsId, sRoadName;
	pElsView->pParentFrame->GetWindowText(sTitle);
	sRoadName = pIrIncident->ROAD_NAME;

	CString sUserid, sIWId; // ver 6.30 COR

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			// for KPE IR should have different title by yxb 01/10/2005
			pApp->pIRHandling->GetCurrentIRUser(pFrame->m_Globe.sCurrentUserID, pIrIncident->IR_ID, (void *)(&sUserid), (void *)(&sIWId));
			if (pApp->pIRHandling->IsKPEIR(sRoadName))
			{
				if(sUserid.CompareNoCase("NoRight2ManageIR") == 0)
					sNewTitle.Format("%s, IR ID: %d, KPE/MCE ID: %d", sTitle, pIrIncident->IR_ID, pIrIncident->ELS_ID1);	//WangDa modified for MCE version
				else
					sNewTitle.Format("%s, IR ID: %d, KPE/MCE ID: %d, Locked by [%s:%s]", sTitle, pIrIncident->IR_ID, pIrIncident->ELS_ID1, sUserid, sIWId);
			}
			else
			{
				if(sUserid.CompareNoCase("NoRight2ManageIR") == 0)
					sNewTitle.Format("%s, IR ID: %d, ITS IR ID 1: %d", sTitle, pIrIncident->IR_ID, pIrIncident->ELS_ID1);
				else
					sNewTitle.Format("%s, IR ID: %d, ITS IR ID 1: %d, Locked by [%s:%s]", sTitle, pIrIncident->IR_ID, pIrIncident->ELS_ID1, sUserid, sIWId);
			}
			///////////////////////////////////end ver 6.30////////////////////////////////
			break;

		case FALLBACK_MODE:
			sNewTitle.Format("%s, ITS IR ID 1: %d", sTitle, pIrIncident->ELS_ID1);
			break;
	}

	pElsView->pParentFrame->SetWindowText(sNewTitle);

	/////////////////////////////////////////////////////////////
	// Once saved, not allowed changing the flag
	m_cSimulation.EnableWindow(FALSE);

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

	///////////////////////////////////////////////////////

	if (pIrIncident->ROAD_NAME.CompareNoCase("TUN") == 0)
	{
		m_RoadName.SetWindowText("CTE Tunnel");
	}
	else
	{
		m_RoadName.SetWindowText(pIrIncident->ROAD_NAME);

		if (pApp->pIRHandling->IsKPEIR(sRoadName))				//WangDa modified for MCE version
			if ((pIrIncident->UP_NODE_DESC) != "") {
				if (sRoadName.CompareNoCase("KPE") == 0)
				{
					sRoadName  = pIrIncident->UP_NODE_DESC;
					m_RoadName.SetWindowText(sRoadName + "(KPE)");
				}
				else{
					sRoadName  = pIrIncident->UP_NODE_DESC;
					m_RoadName.SetWindowText(sRoadName + "(MCE)");
				}
				

				GetDlgItem(IDC_UP_NODE_DESC_KPE )->SetWindowText(sRoadName);
			}
	}

	// Get Location Type
	if (pIrIncident->LOC_TYPE == 3) //EMAS Arterial
	{
		ShowEALocationType(pIrIncident->LOC_CODE, pIrIncident->LOC_DETAIL);
	}
	else if (pIrIncident->LOC_TYPE == 0) //EMAS expressway
	{
		m_LocationCode.SetWindowText(pApp->pIRHandling->GetExpresswayLocationCode(pIrIncident->LOC_CODE));

		if (pIrIncident->LOC_CODE == 0)  // Main Carriageway
		{
			m_LocationSub.SetWindowText(_T(""));
		}
		if (pIrIncident->LOC_CODE == 1)	// if exit
		{
			m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(pIrIncident->LOC_DETAIL));
		}

		if (pIrIncident->LOC_CODE == 2 ) // if entrance
		{
			m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(pIrIncident->LOC_DETAIL));
		}
	}
	else if (pIrIncident->LOC_TYPE == 1)  //Tunnel
	{
		m_LocationCode.SetWindowText(pApp->pIRHandling->GetExpresswayLocationCode(pIrIncident->LOC_CODE));
		
		if ((pIrIncident->LOC_CODE == 0) &&  (pIrIncident->LOC_DETAIL.CompareNoCase(_T(""))!=0) )  // ST TUN
		{
			m_LocationSub.SetWindowText(pIrIncident->LOC_DETAIL);
		}
		else if (pIrIncident->LOC_CODE == 0)  // CTE TUN Main Carriageway
		{
			m_LocationSub.SetWindowText(_T(""));
		}
		else if (pIrIncident->LOC_CODE == 1)	// if exit
		{
			m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(pIrIncident->LOC_DETAIL));
		}
		
		else if (pIrIncident->LOC_CODE == 2 ) // if entrance
		{
			m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(pIrIncident->LOC_DETAIL));
		}
	}

	// Direction
	sDir.Format("%d", pIrIncident->DIR);
	sDirDesc = pApp->pIRHandling->GetDirDesc(sDir, sRoadName);
	m_Direction.SetWindowText(sDirDesc);

	// Start Time And End Time
	Start_Time_Exp = pIrIncident->START_TIME;
	End_Time_Exp = pIrIncident->END_TIME;

	CTime ctST(pIrIncident->START_TIME);
	CTime ctET(pIrIncident->END_TIME);

	m_start_time.SetWindowText(CMappingBuffer::ConvertTimeToString(ctST.GetTime()));
	m_end_time.SetWindowText(CMappingBuffer::ConvertTimeToString(ctET.GetTime()));

	// Start Point / End Point Kilometer mark
	sStartKM.Format("%3.2f", pIrIncident->DN_POINT);
	sEndKM.Format("%3.2f", pIrIncident->UP_POINT);
	m_StartPoint.SetWindowText(sStartKM);
	m_EndPoint.SetWindowText(sEndKM);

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
		sCAUSE.Format("%ld", pIrIncident->CAUSE);
		GetDlgItem(IDC_RELATED_ELS)->SetWindowText(sCAUSE);
	}
	// Source
	CString sSourcDesc = pApp->pIRHandling->GetSourceDesc(pIrIncident->SOURCE);
	m_cbo_source.SelectString(0, sSourcDesc);

	sState = pApp->pIRHandling->GetVeriDesc(pIrIncident->VERI_STATE);
	m_cVeriState.SelectString(0, sState);

	char *pState = strdup((LPCSTR)sState);
	VeriStatusQue.push(pState);  // push in the current state into queue

	if (sState.CompareNoCase("Over") == 0) // if Current Status is already over, disable all editable fields;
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

	StoreToLocalBuffer(pIrIncident);
	SetLaneBlockage(pIrIncident->LANE_BLOCKAGE);
}

void CElsExpressBaseDlg::ShowLocationType(int iSel, CString loc_detail)
{
	m_LocationCode.SetWindowText(pApp->pIRHandling->GetExpresswayLocationCode(iSel));

	if (iSel == 0) // Main Carriage way,
	{
		m_LocationSub.SetWindowText(_T(""));
	}
	if (iSel == 1) // if exit
	{
		//		m_LocationSub.SetWindowText(CIRHandling::GetExitDesc(loc_detail));
		m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(loc_detail));
	}

	if (iSel == 2 ) // if entrance
	{
		//		m_LocationSub.SetWindowText(CIRHandling::GetEntranceDesc(loc_detail));
		m_LocationSub.SetWindowText(CIRHandling::GetEntranceExitDesc(loc_detail));
	}
}

void CElsExpressBaseDlg::ShowEALocationType(int iSel, CString loc_detail)
{
	m_LocationCode.SetWindowText(pApp->pIRHandling->GetEALocationCode(iSel));
	m_LocationSub.SetWindowText(loc_detail);
}

void CElsExpressBaseDlg::ShowJunctionLocationType(int iSel, CString loc_detail)
{
	m_LocationCode.SetWindowText(pApp->pIRHandling->GetJunctionLocationCode(iSel));
	m_LocationSub.SetWindowText(loc_detail);
}

void CElsExpressBaseDlg::OnViewEls()
{
	CString strIR_ID;
	char *sUserID;
	long nIR_ID(-1);
	BOOL bRes(FALSE);
	CIWApp *pApp = (CIWApp *) AfxGetApp();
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

int CElsExpressBaseDlg::IsLaneBlockageValid()
{
	int LaneStatus[LANE_NUMBER_EXP];
	for (int i=0;i<LANE_NUMBER_EXP;i++)
	{
		if (iLaneStatus[i] ==0)
			LaneStatus[i] = 1;
		else  if (iLaneStatus[i] == 1)
			LaneStatus[i] = 2;
		else  if (iLaneStatus[i] == 2)
			LaneStatus[i] = 3;
		else if (iLaneStatus[i] == 3)
			LaneStatus[i] = 4;
		else
			LaneStatus[i] = 9;
	}

	bool bNoSelLaneBlk(false);
	for (i=0; i<nActualLane; i++)
	{
		if((LaneStatus[10-i] != 1) && (LaneStatus[10-i] != 9) )
		{
			bNoSelLaneBlk = true;
			break;
		}
	}

	if (!CIRHandling::IsIrWeather(eElsType) && !CIRHandling::IsIrSlowTraffic(eElsType))
	{
		if (bNoSelLaneBlk == false)
		{
			if ((LaneStatus[0] == 9) ||(LaneStatus[0] == 1))
			{
				return -1;
			}
		}
	}

	//Check if we got blank lane among none-black lanes
	//e.g. 19999921912
	bool gotNoneBlankLane = false;
	for (i=nActualLane - 1; i>=0; i--)
	{
		if (LaneStatus[10-i] != 9)
		{
			gotNoneBlankLane = true;
			continue;
		}
		if((LaneStatus[10-i] == 9) && gotNoneBlankLane)
			return -2;
	}

	return 0;
}

CString CElsExpressBaseDlg::GetLaneBlockage()
{
	CString sTemp;
	// Lane Blockage
	for (int i=0;i<LANE_NUMBER_EXP;i++)
	{
		if (iLaneStatus[i] ==0)
			iActualLaneStatus[i] = 1;
		else  if (iLaneStatus[i] == 1)
			iActualLaneStatus[i] = 2;
		else  if (iLaneStatus[i] == 2)
			iActualLaneStatus[i] = 3;
		else if (iLaneStatus[i] == 3)
			iActualLaneStatus[i] = 4;
		else
			iActualLaneStatus[i] = 9;
	}

	sTemp.Format("%d%d%d%d%d%d%d%d%d%d%d",
			iActualLaneStatus[0], iActualLaneStatus[1], iActualLaneStatus[2],
			iActualLaneStatus[3], iActualLaneStatus[4], iActualLaneStatus[5],
			iActualLaneStatus[6], iActualLaneStatus[7], iActualLaneStatus[8],
			iActualLaneStatus[9], iActualLaneStatus[10]);

	return sTemp;
}

void CElsExpressBaseDlg::DisableEditFields(BOOL flag)
{
	// Disable Main Expressway Fields
	((CButton*)GetDlgItem(IDC_SIMULATED))->EnableWindow(flag);
	((CButton*)GetDlgItem(IDC_CHECK_VRS))->EnableWindow(flag);
	((CButton*)GetDlgItem(IDC_CHECK_LTM))->EnableWindow(flag);
	m_importantChk.EnableWindow(flag);
	m_cVeriState.EnableWindow(flag);
	m_start_time.EnableWindow(flag);
	m_StartTimeBn.EnableWindow(flag);
	m_end_time.EnableWindow(flag);
	m_EndTimeBn.EnableWindow(flag);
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

	GetDlgItem(IDC_IMAGE)->EnableWindow(flag);
	m_cbo_source.EnableWindow(flag);
	m_source_others.EnableWindow(flag);

	m_Lane1.EnableWindow(flag);
	m_Lane2.EnableWindow(flag);
	m_Lane3.EnableWindow(flag);
	m_Lane4.EnableWindow(flag);
	m_Lane5.EnableWindow(flag);
	m_Shoulder.EnableWindow(flag);

	m_StartPoint.EnableWindow(flag);
	m_EndPoint.EnableWindow(flag);

	m_RoadName.EnableWindow(flag);
	m_LocationCode.EnableWindow(flag);
	m_LocationSub.EnableWindow(flag);
	m_Direction.EnableWindow(flag);

	if (CIRHandling::IsIrAccident(eElsType))
		m_pElsDlg1Accident.DisableEditFields(flag);

	else if (CIRHandling::IsIrRoadworks(eElsType))
		m_pElsDlg1Roadworks.DisableEditFields(flag);

	else if (CIRHandling::IsIrUnattendedVeh(eElsType))
		m_pElsDlg1UnattendVeh.DisableEditFields(flag);

	else if (CIRHandling::IsIrVehBreakdown(eElsType))
		m_pElsDlg1VehBreakdown.DisableEditFields(flag);

	else if (CIRHandling::IsIrObstacles(eElsType))
		m_pElsDlg1Obstacle.DisableEditFields(flag);

	else if (CIRHandling::IsIrSlowTraffic(eElsType))
		m_pElsDlg1SlowTraffic.DisableEditFields(flag);

	else if (CIRHandling::IsIrWeather(eElsType))
		m_pElsDlg1Weather.DisableEditFields(flag);

	else if (CIRHandling::IsIrPlantFailure(eElsType))
		m_pElsDlg1PlantFailure.DisableEditFields(flag);

	//	Do not disable the Edit fields for the response tab.
	//	pParent->m_pElsDlg2.DisableEditFields(flag);
	if (!CIRHandling::IsIrJunction(eElsType))
		pParent->m_pElsDlg3.DisableEditFields(flag);
	else
		pParent->m_pElsJunctionDlg3.DisableEditFields(flag);
}

void CElsExpressBaseDlg::DisableEditFieldsForKPEIR(BOOL flag)
{
	if (CIRHandling::IsIrAccident(eElsType))
		m_pElsDlg1Accident.DisableComments(flag);
	else if (CIRHandling::IsIrRoadworks(eElsType))
		m_pElsDlg1Roadworks.DisableComments(flag);
	else if (CIRHandling::IsIrUnattendedVeh(eElsType))
		m_pElsDlg1UnattendVeh.DisableComments(flag);
	else if (CIRHandling::IsIrVehBreakdown(eElsType))
		m_pElsDlg1VehBreakdown.DisableComments(flag);
	else if (CIRHandling::IsIrObstacles(eElsType))
		m_pElsDlg1Obstacle.DisableComments(flag);
	else if (CIRHandling::IsIrSlowTraffic(eElsType))
		m_pElsDlg1SlowTraffic.DisableComments(flag);
	else if (CIRHandling::IsIrWeather(eElsType))
		m_pElsDlg1Weather.DisableComments(flag);
	else if (CIRHandling::IsIrRoadBlock(eElsType))
		m_pElsDlg1Roadblock.DisableComments(flag);
	else if (CIRHandling::IsIrDiversion(eElsType))
		m_pElsDlg1Diversion.DisableComments(flag);
	else if (CIRHandling::IsIrMiscellaneous(eElsType))
		m_pElsDlg1Miscellance.DisableComments(flag);
	else if (CIRHandling::IsIrPlantFailure(eElsType))
		m_pElsDlg1PlantFailure.DisableComments(flag);
	else if (CIRHandling::IsIrFire(eElsType))
		m_pElsDlg1Fire.DisableComments(flag);
	else if (CIRHandling::IsIrReverseFlow(eElsType))
		m_pElsDlg1ReverseFlow.DisableComments(flag);
}

CString CElsExpressBaseDlg::GetCurrentIR_ID()
{
	CString sCurID;
	GetDlgItem(IDC_ELS_ID)->GetWindowText(sCurID);
	return sCurID;
}

void CElsExpressBaseDlg::CheckPPorIP( char *sStatus, BYTE & TEM_AP_STATUS)
{
	// define the queue which size is 2
	//	int TEM_AP_STATUS (1); // default Value is TRUE, request IP

	// if no IR ID, then no change,
	// else return the original value
	//	TranslateIFM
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
			}
		}
	}

	if (nQueSize > 2)
	{
		VeriStatusQue.pop();
	}

	//	return TEM_AP_STATUS;
}

void CElsExpressBaseDlg::StoreToLocalBuffer(CIRDataBase *pIrIncident)
{
	// store the time info
	stIrRec.ir_start_time = pIrIncident->START_TIME;
	stIrRec.ir_end_time = pIrIncident->END_TIME;

	stIrRec.important = pIrIncident->important;
	stIrRec.simulated = pIrIncident->simulated;

	stIrRec.DN_POINT = pIrIncident->DN_POINT;
	stIrRec.UP_POINT = pIrIncident->UP_POINT;
	stIrRec.DIR      = pIrIncident->DIR;
	stIrRec.ZONE_ID  = pIrIncident->ZONE_ID;
	stIrRec.LCC		 = pIrIncident->LOC_CODE;
	stIrRec.Loc_Detail= pIrIncident->LOC_DETAIL;
	stIrRec.Q_END_X_COOR = pIrIncident->Q_END_X_COOR;
	stIrRec.Q_END_Y_COOR = pIrIncident->Q_END_Y_COOR;
	stIrRec.Q_END_POINT  = pIrIncident->Q_END_POINT;
	stIrRec.DN_LINK_ID  =  pIrIncident->DN_LINK_ID;
	stIrRec.UP_LINK_ID  =  pIrIncident->UP_LINK_ID;
	stIrRec.START_X_COOR = pIrIncident->START_X_COOR;
	stIrRec.START_Y_COOR = pIrIncident->START_Y_COOR;
	stIrRec.END_X_COOR   = pIrIncident->END_X_COOR;
	stIrRec.END_Y_COOR   = pIrIncident->END_Y_COOR;

	stIrRec.sOrigX.Format("%f", pIrIncident->START_X_COOR);
	stIrRec.sOrigY.Format("%f", pIrIncident->START_Y_COOR);

	stIrRec.DIST_TO_UP_LINK = pIrIncident->DIST_TO_LINK_UPNODE;
	stIrRec.ROAD_NAME    = pIrIncident->ROAD_NAME;

	stIrRec.TUNNEL_X_COOR = pIrIncident->TUNNEL_X_COOR;
	stIrRec.TUNNEL_Y_COOR = pIrIncident->TUNNEL_Y_COOR;

	stIrRec.sOrigTunX = "0";
	stIrRec.sOrigTunY = "0";

	stIrRec.sTunnelX.Format("%f", stIrRec.TUNNEL_X_COOR);
	stIrRec.sTunnelY.Format("%f", stIrRec.TUNNEL_Y_COOR);

	stIrRec.FAX_COMMENTS = pIrIncident->FAX_COMMENTS ;

	stIrRec.DISPATCHED_VRS = pIrIncident->DISPATCHED_VRS;
	stIrRec.DISPATCHED_LTM = pIrIncident->DISPATCHED_LTM;
	stIrRec.DISPATCH_VRS_TIME = pIrIncident->DISPATCH_VRS_TIME;
	stIrRec.DISPATCH_LTM_TIME = pIrIncident->DISPATCH_LTM_TIME;
}

void CElsExpressBaseDlg::SetLaneBlockage(CString sLaneBlock)
{
	int nTempVar;

	if (sLaneBlock.GetLength() == 11)
	{
		iLaneID = 0; // Shoulder
		nTempVar = atoi(sLaneBlock.Left(1));

		if ((nTempVar == 9 || CIRHandling::IsIrEA(eElsType) || CIRHandling::IsIrJunction(eElsType)) && (!CIRHandling::IsRoadShoulderEnabled(stIrRec.ROAD_NAME)))
		{
			m_Shoulder.ShowWindow(SW_HIDE);
			m_ShouldTitle.ShowWindow(SW_HIDE);
			iLaneStatus[iLaneID] = 9;
		}
		else {
			m_Shoulder.ShowWindow(SW_SHOWNORMAL);
			m_ShouldTitle.ShowWindow(SW_SHOW);

			iLaneStatus[iLaneID] = (atoi(sLaneBlock.Left(1))-1);// nLaneBlock/nDiv;
			RedrawBmpBox(&m_Shoulder, iLaneStatus[iLaneID]);
		}

		iLaneID = 4; // Lane 7
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane7Title.ShowWindow(SW_HIDE);
		else
			m_Lane7Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane7, iLaneStatus[iLaneID]);

		iLaneID = 5; // Lane 6
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane6Title.ShowWindow(SW_HIDE);
		else
			m_Lane6Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane6, iLaneStatus[iLaneID]);

		iLaneID = 6; // Lane 5
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane5Title.ShowWindow(SW_HIDE);
		else
			m_Lane5Title.ShowWindow(SW_SHOWNORMAL);

		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane5, iLaneStatus[iLaneID]);

		iLaneID = 7; // Lane 4
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane4Title.ShowWindow(SW_HIDE);
		else
			m_Lane4Title.ShowWindow(SW_SHOWNORMAL);

		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane4, iLaneStatus[iLaneID]);

		iLaneID = 8; // Lane 3

		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane3Title.ShowWindow(SW_HIDE);
		else
			m_Lane3Title.ShowWindow(SW_SHOWNORMAL);

		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane3, iLaneStatus[iLaneID]);

		iLaneID = 9; // Lane 2
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane2Title.ShowWindow(SW_HIDE);
		else
			m_Lane2Title.ShowWindow(SW_SHOWNORMAL);

		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane2, iLaneStatus[iLaneID]);

		iLaneID = 10; // Lane 1
		nTempVar = atoi(sLaneBlock.Mid(iLaneID, 1));
		if (nTempVar == 9) // not exist
			m_Lane1Title.ShowWindow(SW_HIDE);
		else
			m_Lane1Title.ShowWindow(SW_SHOWNORMAL);
		iLaneStatus[iLaneID] = (atoi(sLaneBlock.Mid(iLaneID, 1))-1);
		RedrawBmpBox(&m_Lane1, iLaneStatus[iLaneID]);
	}
	else
		AfxMessageBox("Invalid lane blockage info: " + sLaneBlock);
}

void CElsExpressBaseDlg::RetrieveFromLocalBuffer(CIRDataBase *pIrIncident)
{
	pIrIncident->ELS_ID1 = stIrRec.ELS_ID1;
	pIrIncident->ELS_ID2 = stIrRec.ELS_ID2;
	pIrIncident->DIR = stIrRec.DIR;
	pIrIncident->LOC_CODE = stIrRec.LCC;
	pIrIncident->LOC_DETAIL = stIrRec.Loc_Detail;
	pIrIncident->ZONE_ID  = stIrRec.ZONE_ID;
	pIrIncident->DN_LINK_ID = stIrRec.DN_LINK_ID;
	pIrIncident->DIST_TO_LINK_UPNODE = stIrRec.DIST_TO_UP_LINK;
	pIrIncident->DN_POINT  = stIrRec.DN_POINT;
	pIrIncident->START_X_COOR = stIrRec.START_X_COOR;
	pIrIncident->START_Y_COOR = stIrRec.START_Y_COOR;
	pIrIncident->UP_POINT  = stIrRec.UP_POINT;	
	pIrIncident->END_X_COOR = stIrRec.END_X_COOR;
	pIrIncident->END_Y_COOR = stIrRec.END_Y_COOR;
	pIrIncident->UP_LINK_ID = stIrRec.UP_LINK_ID;
	pIrIncident->Q_END_X_COOR = stIrRec.Q_END_X_COOR;
	pIrIncident->Q_END_Y_COOR = stIrRec.Q_END_Y_COOR;
	pIrIncident->Q_END_POINT  = stIrRec.Q_END_POINT;
	pIrIncident->TUNNEL_X_COOR = stIrRec.TUNNEL_X_COOR;
	pIrIncident->TUNNEL_Y_COOR = stIrRec.TUNNEL_Y_COOR;

	pIrIncident->FAX_COMMENTS  = stIrRec.FAX_COMMENTS;

	pIrIncident->DISPATCHED_VRS  = stIrRec.DISPATCHED_VRS;
	pIrIncident->DISPATCHED_LTM  = stIrRec.DISPATCHED_LTM;
	pIrIncident->DISPATCH_VRS_TIME  = stIrRec.DISPATCH_VRS_TIME;
	pIrIncident->DISPATCH_LTM_TIME  = stIrRec.DISPATCH_LTM_TIME;

	if (CIRHandling::IsIrEA(eElsType) || CIRHandling::IsIrJunction(eElsType)) {
		pIrIncident->UP_NODE_ID = stIrRec.UP_NODE_ID;
		pIrIncident->DN_NODE_ID = stIrRec.DN_NODE_ID;
		pIrIncident->UP_NODE_DESC = stIrRec.UP_NODE_DESC;
		pIrIncident->DN_NODE_DESC = stIrRec.DN_NODE_DESC;
		pIrIncident->UP_NODE_SITE_ID = stIrRec.UP_NODE_SITE_ID;
		pIrIncident->DN_NODE_SITE_ID = stIrRec.DN_NODE_SITE_ID;
		pIrIncident->DIST_TO_UPNODE = stIrRec.DIST_TO_UPNODE;
	}
}

void CElsExpressBaseDlg::GetLocationType(CIRDataBase *pIrIncident)
{
	CIWApp *pIWApp = (CIWApp*) AfxGetApp();
	for (int j=0;j<pIWApp->pIRHandling->IrLocTypeBuffer.GetSize(); j++)
	{
		if (((CIRHandling::IsIrExpressway(eElsType))
					&&(pIWApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_DESC.Compare("Expressway") == 0)) ||
			((CIRHandling::IsIrTunnel(eElsType))
					&&(pIWApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_DESC.Compare("Tunnel") == 0)) ||
			((CIRHandling::IsIrEA(eElsType))
					&& (pIWApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_DESC.Compare("Emas Arterial") == 0)) ||
			(CIRHandling::IsIrJunction(eElsType))
					&& (pIWApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_DESC.Compare("Emas Arterial") == 0))
		{
				pIrIncident->LOC_TYPE = pIWApp->pIRHandling->IrLocTypeBuffer[j].LOC_TYPE_ID;
				break;
		}
	}
}

bool CElsExpressBaseDlg::VerifyDataValid(CIRDataBase *pIrIncident, CString & strComText)
{
	CElsAllView *pParent = (CElsAllView*)GetParent();
	CString sRoadName;

	int nSel = m_cVeriState.GetCurSel();

	//  verification state shall not be null
	if (nSel <0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please Select Verification State.";
		Dlg.DoModal();
		return false;
	}

	m_RoadName.GetWindowText(sRoadName);

	// road name field is not empty
	if (sRoadName.GetLength() == 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Expressway road name is empty, please fill in the road name from GIS.";
		Dlg.DoModal();
		return false;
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

	m_cVeriState.GetLBText( nSel, strComText);
	pIrIncident->VERI_STATE = pApp->pIRHandling->GetVeriID(strComText);

	// if operator choose the close ir command
	if (strComText.CompareNoCase("Over") == 0) // if status is over, Incident end time, congestion end time shall be filled
	{
		if (End_Time_Exp <=0)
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

			if (pParent->m_pElsDlg3.Congestion_Start_Time < Start_Time_Exp )
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion Start Time shall be greater than incident start time.";
				Dlg.DoModal();

				return false;
			}
		}

		if ((pParent->m_pElsJunctionDlg3.GetCongestionStatus1() && pParent->m_pElsJunctionDlg3.GetCongestionEndTime1() <= 0) ||
				(pParent->m_pElsJunctionDlg3.GetCongestionStatus2() && pParent->m_pElsJunctionDlg3.GetCongestionEndTime2() <= 0) ||
				(pParent->m_pElsJunctionDlg3.GetCongestionStatus3() && pParent->m_pElsJunctionDlg3.GetCongestionEndTime3() <= 0) ||
				(pParent->m_pElsJunctionDlg3.GetCongestionStatus4() && pParent->m_pElsJunctionDlg3.GetCongestionEndTime4() <= 0))
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Some of congestion end time text box are not set. Please set congestion end time for all approaches.";
			Dlg.DoModal();

			return false;
		}
	}

	if (End_Time_Exp >0 && pParent->m_pElsDlg3.Congestion_End_Time >0 )
	{
		if (strComText.CompareNoCase("Over") != 0)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Congestion and Incident End time is set. Please set Verification State to 'Over'.";
			Dlg.DoModal();
			return false;
		}
	}

	CElsAllView * pElsView=(CElsAllView * )pParentView;

	if (End_Time_Exp > 0)
	{
		if (
				(strComText.CompareNoCase("Over")!= 0 )
				&&
				(strComText.CompareNoCase("Anticipated")!= 0)
				&&
				(pElsView->m_pElsDlg3.GetCongestionStatus() == false)
		   )
			// if end time is selected, status not over or Anticipated.
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Verification States shall be 'Over' or 'Anticipated' ";
			Dlg.DoModal();
			return false;
		}
	}
	// Get Start Time, End Time -----------------
	if (End_Time_Exp > 0) // if end time is selected, status shall be "Over"
	{
		if (End_Time_Exp < Start_Time_Exp) // End Time shall be greater than start time
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Please Re-Select the IR End Time, End Time shall be greater than Start Time";
			Dlg.DoModal();
			return false;
		}
	}

	return true;
}

void CElsExpressBaseDlg::Get_ELS_ID()
{
	CString sTemp;
	GetDlgItem(IDC_ELS_ID1)->GetWindowText(sTemp);
	sTemp.TrimRight();
	if (sTemp.CompareNoCase("") == 0)
	{
		stIrRec.ELS_ID1 = 0;
	}

	else
	{
		stIrRec.ELS_ID1 = atoi(sTemp);
	}

	GetDlgItem(IDC_ELS_ID2)->GetWindowText(sTemp);
	sTemp.TrimRight();
	if (sTemp.CompareNoCase("") == 0)
	{
		stIrRec.ELS_ID2 = 0;
	}

	else
	{
		stIrRec.ELS_ID2 = atoi(sTemp);
	}
}

void CElsExpressBaseDlg::LoadVerificationStatus()
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	int nBufSize = pIWApp->pIRHandling->IrVeriStateBuffer.GetSize();
	m_cVeriState.ResetContent();

	if  (CIRHandling::IsIrRoadworks(eElsType) ||
			CIRHandling::IsIrRoadBlock(eElsType) ||
		   	CIRHandling::IsIrDiversion(eElsType) ||
		   	CIRHandling::IsIrMiscellaneous(eElsType))
	{
		for (int i = 0; i<pIWApp->pIRHandling->IrVeriStateBuffer.GetSize();i++)
		{
			m_cVeriState.AddString(pIWApp->pIRHandling->IrVeriStateBuffer.ElementAt(i).VERI_STATE_DESC);
		}
	}

	else
	{
		for (int i = 0; i<pIWApp->pIRHandling->IrVeriStateBuffer.GetSize();i++)
		{
			if (pIWApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC.CompareNoCase("Anticipated") != 0  )
			{
				m_cVeriState.AddString(pIWApp->pIRHandling->IrVeriStateBuffer.ElementAt(i).VERI_STATE_DESC);
			}
		}
	}
}

void CElsExpressBaseDlg::LoadVerificationStatus_KPE()
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	int nBufSize = pIWApp->pIRHandling->IrVeriStateBuffer.GetSize();
	m_cVeriState.ResetContent();

	for (int i = 0; i<pIWApp->pIRHandling->IrVeriStateBuffer.GetSize();i++)
	{
		m_cVeriState.AddString(pIWApp->pIRHandling->IrVeriStateBuffer.ElementAt(i).VERI_STATE_DESC);
	}
}

void CElsExpressBaseDlg::LoadSource()
{
	// Set Source to First Selection
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	for (int i=0; i<pIWApp->pIRHandling->IrSourceBuffer.GetSize(); i++)
	{
		if (pIWApp->pIRHandling->IrSourceBuffer.ElementAt(i).DISP_SEQ != -1)
		{
			m_cbo_source.AddString(pIWApp->pIRHandling->IrSourceBuffer.ElementAt(i).SOURCE_DESC);
		}
	}

	m_cbo_source.SetCurSel(0);
}

void CElsExpressBaseDlg::LoadLocationCode()
{
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	// Add all the possible Location Code to the Combo Box
	CComboBox * pCombo = (CComboBox*)GetDlgItem(IDC_LOCATION_CODE);
	for (int i = 0; i<pIWApp->pIRHandling->IrLocCodeBuffer.GetSize();i++)
	{
		// Tunnel or Expressway
		if (pIWApp->pIRHandling->IrLocCodeBuffer.ElementAt(i).LOC_TYPE_ID == 0)
		{
			pCombo->AddString(pIWApp->pIRHandling->IrLocCodeBuffer.ElementAt(i).LOC_CODE_DESC);
		}
	}
}

void CElsExpressBaseDlg::EX_WriteToLocalBufferFromSocket()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	stIrRec.LCC = atoi(pFrame->m_Globe.stGisIrEcr.sLocType);
	stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrEcr.sLocDetail;
	stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrEcr.sDirection);
	stIrRec.ZONE_ID  = atoi(pFrame->m_Globe.stGisIrEcr.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrEcr.sLinkID);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrEcr.sDistUpNode);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrEcr.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrEcr.sStartY);
	stIrRec.TUNNEL_X_COOR = 0.0;
	stIrRec.TUNNEL_Y_COOR = 0.0;

	stIrRec.ROAD_NAME  = pFrame->m_Globe.stGisIrEcr.sRoadName;
	stIrRec.sStartPointX=pFrame->m_Globe.stGisIrEcr.sStartX;
	stIrRec.sStartPointY=pFrame->m_Globe.stGisIrEcr.sStartY;
	stIrRec.DN_POINT   = atof(pFrame->m_Globe.stGisIrEcr.sStartKM);

	stIrRec.UP_LINK_ID = stIrRec.DN_LINK_ID;
	stIrRec.END_X_COOR = stIrRec.START_X_COOR;
	stIrRec.END_Y_COOR = stIrRec.START_Y_COOR;
	stIrRec.sEndPointX = stIrRec.sStartPointX;
	stIrRec.sEndPointY = stIrRec.sStartPointY;
	stIrRec.UP_POINT  = stIrRec.DN_POINT;

	CElsAllView * pParent=(CElsAllView *)GetParent();
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrEep.sEndKM;
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME  = stIrRec.ROAD_NAME;
	pParent->m_pElsDlg3.stIrRec.DIR        = stIrRec.DIR;
}

void CElsExpressBaseDlg::EA_WriteToLocalBufferFromSocket()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	stIrRec.LCC = atoi(pFrame->m_Globe.stGisIrCcr.sLocCode);
	stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrCcr.sLocDetail;
	stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrCcr.sDirection);
	stIrRec.ZONE_ID  = atoi(pFrame->m_Globe.stGisIrCcr.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrCcr.sLinkID);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrCcr.sDistLinkUpNode);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrCcr.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrCcr.sStartY);
	stIrRec.TUNNEL_X_COOR = 0.0;
	stIrRec.TUNNEL_Y_COOR = 0.0;

	stIrRec.UP_NODE_ID = atol(pFrame->m_Globe.stGisIrCcr.sUpNodeId);
	stIrRec.DN_NODE_ID = atol(pFrame->m_Globe.stGisIrCcr.sDownNodeId);
	stIrRec.UP_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrCcr.sUpSiteId);
	stIrRec.DN_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrCcr.sDownSiteId);
	stIrRec.UP_NODE_DESC = pFrame->m_Globe.stGisIrCcr.sUpNodeDesc;
	stIrRec.DN_NODE_DESC = pFrame->m_Globe.stGisIrCcr.sDownNodeDesc;
	stIrRec.DIST_TO_UPNODE = atol(pFrame->m_Globe.stGisIrCcr.sDistUpNode);
	log.Message("CElsExpressBaseDlg::EA_WriteToLocalBufferFromSocket()", "Dist up node = " + StringUtil::toString(stIrRec.DIST_TO_UPNODE));

	stIrRec.ROAD_NAME  = pFrame->m_Globe.stGisIrCcr.sRoadName;
	stIrRec.sStartPointX=pFrame->m_Globe.stGisIrCcr.sStartX;
	stIrRec.sStartPointY=pFrame->m_Globe.stGisIrCcr.sStartY;
	stIrRec.DN_POINT   = atof(pFrame->m_Globe.stGisIrCcr.sStartKM);

	stIrRec.UP_LINK_ID = stIrRec.DN_LINK_ID;
	stIrRec.END_X_COOR = stIrRec.START_X_COOR;
	stIrRec.END_Y_COOR = stIrRec.START_Y_COOR;
	stIrRec.sEndPointX = stIrRec.sStartPointX;
	stIrRec.sEndPointY = stIrRec.sStartPointY;
	stIrRec.UP_POINT  = atof(pFrame->m_Globe.stGisIrCcr.sStartKM);

	CElsAllView * pParent=(CElsAllView *)GetParent();
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrCep.sEndKM;
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME  = stIrRec.ROAD_NAME;
	pParent->m_pElsDlg3.stIrRec.DIR        = stIrRec.DIR;
}

void CElsExpressBaseDlg::JUNC_WriteToLocalBufferFromSocket()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	stIrRec.LCC = atoi(pFrame->m_Globe.stGisIrJcr.sLocCode1);
	stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrJcr.sLocDetail1;
	stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrJcr.sDirection1);
	stIrRec.ZONE_ID  = atoi(pFrame->m_Globe.stGisIrJcr.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrJcr.sLinkID1);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrJcr.sDistLinkUpNode1);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrJcr.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrJcr.sStartY);
	stIrRec.TUNNEL_X_COOR = 0.0;
	stIrRec.TUNNEL_Y_COOR = 0.0;

	stIrRec.UP_NODE_ID = atol(pFrame->m_Globe.stGisIrJcr.sUpNodeId1);
	stIrRec.DN_NODE_ID = atol(pFrame->m_Globe.stGisIrJcr.sDownNodeId1);
	stIrRec.UP_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrJcr.sUpSiteId1);
	stIrRec.DN_NODE_SITE_ID = atol(pFrame->m_Globe.stGisIrJcr.sDownSiteId1);
	stIrRec.UP_NODE_DESC = pFrame->m_Globe.stGisIrJcr.sUpNodeDesc1;
	stIrRec.DN_NODE_DESC = pFrame->m_Globe.stGisIrJcr.sDownNodeDesc1;
	stIrRec.DIST_TO_UPNODE = atol(pFrame->m_Globe.stGisIrJcr.sDistUpNode1);

	stIrRec.ROAD_NAME  = pFrame->m_Globe.stGisIrJcr.sRoadName1;
	stIrRec.sStartPointX=pFrame->m_Globe.stGisIrJcr.sStartX;
	stIrRec.sStartPointY=pFrame->m_Globe.stGisIrJcr.sStartY;
	stIrRec.DN_POINT   = atof(pFrame->m_Globe.stGisIrJcr.sStartKM1);

	stIrRec.UP_LINK_ID = stIrRec.DN_LINK_ID;
	stIrRec.END_X_COOR = stIrRec.START_X_COOR;
	stIrRec.END_Y_COOR = stIrRec.START_Y_COOR;
	stIrRec.sEndPointX = stIrRec.sStartPointX;
	stIrRec.sEndPointY = stIrRec.sStartPointY;
	stIrRec.UP_POINT  = stIrRec.DN_POINT;
}

void CElsExpressBaseDlg::TUN_WriteToLocalBufferFromSocket()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	stIrRec.LCC = atoi(pFrame->m_Globe.stGisIrTcr.sLocType);
	stIrRec.Loc_Detail = pFrame->m_Globe.stGisIrTcr.sLocDetail;
	stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrTcr.sDirection);
	stIrRec.ZONE_ID  = atoi(pFrame->m_Globe.stGisIrTcr.sZoneID);
	stIrRec.DN_LINK_ID = atol(pFrame->m_Globe.stGisIrTcr.sLinkID);
	stIrRec.DIST_TO_UP_LINK = atof(pFrame->m_Globe.stGisIrTcr.sDistUpNode);
	stIrRec.START_X_COOR = atof(pFrame->m_Globe.stGisIrTcr.sStartX);
	stIrRec.START_Y_COOR = atof(pFrame->m_Globe.stGisIrTcr.sStartY);
	stIrRec.TUNNEL_X_COOR = atof(pFrame->m_Globe.stGisIrTcr.sTunnelX);
	stIrRec.TUNNEL_Y_COOR = atof(pFrame->m_Globe.stGisIrTcr.sTunnelY);
	stIrRec.sTunnelX = pFrame->m_Globe.stGisIrTcr.sTunnelX;
	stIrRec.sTunnelY = pFrame->m_Globe.stGisIrTcr.sTunnelY;
	stIrRec.sOrigTunX = "0";
	stIrRec.sOrigTunY = "0";

	stIrRec.ROAD_NAME   = pFrame->m_Globe.stGisIrTcr.sRoadName;
	stIrRec.sStartPointX=pFrame->m_Globe.stGisIrTcr.sStartX;
	stIrRec.sStartPointY=pFrame->m_Globe.stGisIrTcr.sStartY;
	stIrRec.DN_POINT = atof(pFrame->m_Globe.stGisIrTcr.sStartKM);

	stIrRec.sEndPointX = stIrRec.sStartPointX;
	stIrRec.sEndPointY = stIrRec.sStartPointY;
	stIrRec.UP_POINT  = stIrRec.DN_POINT;

	stIrRec.UP_LINK_ID = stIrRec.DN_LINK_ID;
	stIrRec.END_X_COOR = stIrRec.START_X_COOR;
	stIrRec.END_Y_COOR = stIrRec.START_Y_COOR;
	stIrRec.sEndPointX = stIrRec.sStartPointX;
	stIrRec.sEndPointY = stIrRec.sStartPointY;
	stIrRec.UP_POINT  = stIrRec.DN_POINT;

	CElsAllView * pParent=(CElsAllView *)GetParent();
	pParent->m_pElsDlg3.stIrRec.sConStartPointKm=pFrame->m_Globe.stGisIrTep.sEndKM;
	pParent->m_pElsDlg3.stIrRec.ROAD_NAME  = stIrRec.ROAD_NAME;
	pParent->m_pElsDlg3.stIrRec.DIR        = stIrRec.DIR;
}

/* This function is used to return the current IR status,
   if status is over, then block the GIS to send any start point
   or end point,
   */
CString CElsExpressBaseDlg::GetCurrentIRStatus()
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

void CElsExpressBaseDlg::FillStartPointKM()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
   	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	double StartKM = atof(pFrame->m_Globe.stGisIrEcr.sStartKM);
	CString sStartKM;
	sStartKM.Format("%3.2f", StartKM);
	m_StartPoint.SetWindowText(sStartKM);
	m_EndPoint.SetWindowText(sStartKM);
	m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrEcr.sRoadName);
}

void CElsExpressBaseDlg::FillEAStartPointKM()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	double StartKM = atof(pFrame->m_Globe.stGisIrCcr.sStartKM);
	CString sStartKM;
	sStartKM.Format("%3.2f", StartKM);
	m_StartPoint.SetWindowText(sStartKM);
	m_EndPoint.SetWindowText(sStartKM);
	m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrCcr.sRoadName);
}

void CElsExpressBaseDlg::FillJunctionRoadName()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CStringArray roadNameList;
	roadNameList.Add(pFrame->m_Globe.stGisIrJcr.sRoadName1);
	roadNameList.Add(pFrame->m_Globe.stGisIrJcr.sRoadName2);
	roadNameList.Add(pFrame->m_Globe.stGisIrJcr.sRoadName3);
	roadNameList.Add(pFrame->m_Globe.stGisIrJcr.sRoadName4);
	CString combinedRoadName;
	StringUtil::Join(combinedRoadName, '/', roadNameList);
	m_RoadName.SetWindowText(combinedRoadName);
}

void CElsExpressBaseDlg::FillJunctionStartPointKM()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	double StartKM = atof(pFrame->m_Globe.stGisIrJcr.sStartKM1);
	CString sStartKM;
	sStartKM.Format("%3.2f", StartKM);
	m_StartPoint.SetWindowText(sStartKM);
	m_EndPoint.SetWindowText(sStartKM);
}

void CElsExpressBaseDlg::FillTunnelStartPointKM()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	double StartKM = atof(pFrame->m_Globe.stGisIrTcr.sStartKM);
	CString sStartKM;
	sStartKM.Format("%3.2f", StartKM);
	m_StartPoint.SetWindowText(sStartKM);
	m_EndPoint.SetWindowText(sStartKM);
}

void CElsExpressBaseDlg::FillTunnelRoadName()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	if (pFrame->m_Globe.stGisIrTcr.sRoadName.CompareNoCase("TUN") == 0) {
		m_RoadName.SetWindowText("CTE Tunnel");
	}

	else {
		m_RoadName.SetWindowText(pFrame->m_Globe.stGisIrTcr.sRoadName);
	}
}

void CElsExpressBaseDlg::FillTunnelDirection()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
   	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	CString tDirDesc;
	tDirDesc = pApp->pIRHandling->GetDirDesc(pFrame->m_Globe.stGisIrTcr.sDirection, pFrame->m_Globe.stGisIrTcr.sRoadName);
	m_Direction.SetWindowText(tDirDesc);
}

void CElsExpressBaseDlg::FillDirection()
{
	CString tDirDesc = pApp->pIRHandling->GetDirDesc(pFrame->m_Globe.stGisIrEcr.sDirection, pFrame->m_Globe.stGisIrEcr.sRoadName);
	m_Direction.SetWindowText(tDirDesc);
}

void CElsExpressBaseDlg::FillEADirection()
{
	CString tDirDesc = pApp->pIRHandling->GetDirDesc(pFrame->m_Globe.stGisIrCcr.sDirection, pFrame->m_Globe.stGisIrCcr.sRoadName);
	m_Direction.SetWindowText(tDirDesc);
}

void CElsExpressBaseDlg::FillJunctionDirection()
{
	//No direction shown for Junction IR
	//m_Direction.SetWindowText(pFrame->m_Globe.stGisIrJcr.sDirection1);
}

CString CElsExpressBaseDlg::GetCurrentELS_ID()
{
	CString sCurID;
	GetDlgItem(IDC_ELS_ID1)->GetWindowText(sCurID);

	return sCurID;
}

CString CElsExpressBaseDlg::GetELS_ID2()
{
	CString sCurID;
	GetDlgItem(IDC_ELS_ID2)->GetWindowText(sCurID);

	return sCurID;
}

bool CElsExpressBaseDlg::SearchCurIRList(long cause)
{
	// Platform and Fallaback mode
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	if (pFrame->m_pIRListView == NULL)
		return false;

	CElsListView *pView = (CElsListView*) 
		(pFrame->m_pIRListView->GetActiveView());
	int nIndex(-1);
	CString sCause;
	sCause.Format("%d", cause);
	bool bRes = pView->Search_IR_ELS_ID(sCause, nIndex);

	return bRes;
}

void CElsExpressBaseDlg::OnExpandToggle()
{
	if(m_expanded == FALSE) {
		prevLaneBlock = GetLaneBlockage();
		ShowLaneBlockage(FULL_LANE);

		m_cExpand.SetWindowText(">>");
		m_expanded = TRUE;
	}
	else {
		SetLaneBlockage(prevLaneBlock);
		m_cExpand.SetWindowText("<<");
		m_expanded = FALSE;
	}
}

void CElsExpressBaseDlg::OnSimulated()
{
	if (m_cSimulation.GetCheck() == 0)
		stIrRec.simulated = FALSE;
	else
		stIrRec.simulated = TRUE;
}

void CElsExpressBaseDlg::OnImportant()
{
	if (m_importantChk.GetCheck() == 0)
		stIrRec.important = FALSE;
	else
		stIrRec.important = TRUE;
}
