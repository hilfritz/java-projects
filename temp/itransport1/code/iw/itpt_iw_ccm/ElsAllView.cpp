// ElsAllView.cpp : implementatElsAllView.cpp
//
/********************************************************************
created:	2003/10/28
created:	28:10:2003   18:13
filename: 	C:\IW\ElsAllView.cpp
file path:	C:\IW
file base:	ElsAllView
file ext:	cpp
author:		Zhou Liang

purpose:
 *********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "ElsAllView.h"
#include "ElsListView.h"
#include "SvrConnectedSock.h"
#include "MainFrm.h"
#include "IRDataAccident.h"
#include "FaxTemplateForm.h"
#include "IWErrorLog.h"
#include "PrntScreen.h"
#include "ConfigFile.h"
#include "FunctionControl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#define XSTART		150
#define XEND		1850
#define XHEADER1COL	XSTART+300
#define XHEADER2COL XHEADER1COL + 950
#define XHEADER3COL XHEADER2COL + 180
#define XEVENTCOL	XSTART + 900
#define XEVENT1COL	XSTART + 600
#define YSTART		-120
#define YEND		-2400
#define NEXTLINE	45

const int LEN = 8;
const int TYPE_Accident = 0;
const int TYPE_RoadWork = 1;
// TYPE_Demonstration = 2; //removed
const int TYPE_VehicleBreakdown = 3;
const int TYPE_Weather = 4;
const int TYPE_Obstacle = 5;
//public static final int TYPE_StrayAnimal = 6; //removed
const int TYPE_RoadBlock = 7;
const int TYPE_SlowTraffic = 8;
const int TYPE_Miscellaneous = 9;
//public static final int TYPE_Undefined = 10; //removed
const int TYPE_Diversion = 11;
//public static final int TYPE_Deviation = 12; //removed
//public static final int TYPE_Convoy = 13; //removed
const int TYPE_UnattendedVehicle = 14;

///////////for KPE IR by yxb 01/10/2005
const int TYPE_Fire = 15;
const int TYPE_PlantFailure = 16;
const int TYPE_ReverseFlow = 17;
/////////////////////////////////////////////////////////////////////////////

CRITICAL_SECTION CElsAllView::CriticalSection;


/////////////////////////////////////////////////////////////////////////////
// CElsAllView

IMPLEMENT_DYNCREATE(CElsAllView, CFormView)

	CElsAllView::CElsAllView()
: CFormView(CElsAllView::IDD)
{
	//{{AFX_DATA_INIT(CElsAllView)
	//}}AFX_DATA_INIT
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	int i=0;
	sElsTypeTitle.push_back(_T("IR-- Expressway     Accident") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Road Works") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Unattended Vehicle") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Vehicle Breakdown") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Obstacles") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Road Block") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Diversion") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Miscellaneous") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Slow Traffic") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     Weather") );

	sElsTypeTitle.push_back(_T("IR-- Expressway     Fire") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     PlantFailure") );
	sElsTypeTitle.push_back(_T("IR-- Expressway     ReverseFlow") );

	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Accident") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road     Road Works") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Unattended Vehicle") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Vehicle Breakdown") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Obstacles") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Road Block") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Diversion") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Miscellaneous") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Slow Traffic") );
	sElsTypeTitle.push_back(_T("IR-- Arterial Road    Weather") );

	sElsTypeTitle.push_back(_T("IR-- Tunnel    Accident") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Road Works") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Unattended Vehicle") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Vehicle Breakdown") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Obstacles") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Road Block") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Diversion") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Miscellaneous") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Slow Traffic") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel    Weather") );

	sElsTypeTitle.push_back(_T("IR-- Tunnel     Fire") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel     PlantFailure") );
	sElsTypeTitle.push_back(_T("IR-- Tunnel     ReverseFlow") );

	sElsTypeTitle.push_back(_T("IR-- EA    Accident") );
	sElsTypeTitle.push_back(_T("IR-- EA    Road Works") );
	sElsTypeTitle.push_back(_T("IR-- EA    Unattended Vehicle") );
	sElsTypeTitle.push_back(_T("IR-- EA    Vehicle Breakdown") );
	sElsTypeTitle.push_back(_T("IR-- EA    Obstacles") );
	sElsTypeTitle.push_back(_T("IR-- EA    Road Block") );
	sElsTypeTitle.push_back(_T("IR-- EA    Diversion") );
	sElsTypeTitle.push_back(_T("IR-- EA    Miscellaneous") );
	sElsTypeTitle.push_back(_T("IR-- EA    Slow Traffic") );
	sElsTypeTitle.push_back(_T("IR-- EA    Weather") );

	sElsTypeTitle.push_back(_T("IR-- EA Junction   Accident") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Road Works") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Unattended Vehicle") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Vehicle Breakdown") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Obstacles") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Road Block") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Diversion") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Miscellaneous") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Slow Traffic") );
	sElsTypeTitle.push_back(_T("IR-- EA Junction   Weather") );

	bInit=FALSE;

	sCurrentIRType = "Current";

	// initial congestion status is false;
	SetCurCongestionStatus(false);

	bEditEnable = true;  // 01/11/2005 default IR can be modified.

	// version 6.25.1
	bAutoFaxStatus =false;
}

CElsAllView::~CElsAllView()
{
	int nSize = pApp->pIRHandling->active_ir_array.GetSize();

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pIRHandling->active_ir_array.ElementAt(i) == this)
		{
			pApp->pIRHandling->active_ir_array.RemoveAt(i);
			break;
		}
	}

	CString strIR_ID;

	strIR_ID.Format("%d", GetIRID());
	Log.InsertLog(_T("IR"),_T("operator closed IR window, IR ID:"),strIR_ID);
}

void CElsAllView::DoDataExchange(CDataExchange* pDX)
{
	CFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CElsAllView)
	DDX_Control(pDX, IDC_REMOVEIRFROMWEB, m_bRemoveIR);
	DDX_Control(pDX, IDC_TAB_CTL, m_TabCtl);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CElsAllView, CFormView)
	//{{AFX_MSG_MAP(CElsAllView)
	ON_WM_CREATE()
	ON_BN_CLICKED(ID_SAVE, OnSave)
	ON_BN_CLICKED(IDC_CLOSE, OnCloseDialog)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_BN_CLICKED(IDC_IR_PRINT_PREVIEW, OnIrPrintPreview)
ON_BN_CLICKED(IDC_IR_PRINT, OnIrPrint)
	ON_WM_CLOSE()
	ON_MESSAGE(WM_DISABLE_PRE_IP,DisablePreIP)
	ON_MESSAGE(WM_SET_ACTIVE_IP_ID,SetActiveIPID)
	ON_MESSAGE(WM_SET_ACTIVE_AP_ID1,SetActiveAPID1)
	ON_MESSAGE(WM_SET_ACTIVE_AP_ID2,SetActiveAPID2)
	ON_MESSAGE(WM_FILL_IN_IP_CONTENT,Fill_IP_CONTENT)
	ON_MESSAGE(WM_SET_MANUAL_BUTTON, SetManualControlButtonStatus)
	ON_MESSAGE(WM_FILL_IN_AP_CONTENT,Fill_AP_CONTENT)
	ON_BN_CLICKED(IDC_REMOVEIRFROMWEB, OnRemoveirfromweb)
	//}}AFX_MSG_MAP

	//	ON_COMMAND(ID_FILE_PRINT, OnPrint)
	ON_COMMAND(ID_FILE_PRINT,CFormView::OnFilePrint)
	ON_COMMAND(ID_FILE_PRINT_DIRECT, CFormView::OnFilePrint)
ON_COMMAND(ID_FILE_PRINT_PREVIEW, CFormView::OnFilePrintPreview)

END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CElsAllView diagnostics

#ifdef _DEBUG
	void CElsAllView::AssertValid() const
{
	CFormView::AssertValid();
}

void CElsAllView::Dump(CDumpContext& dc) const
{
	CFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CElsAllView message handlers

int CElsAllView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	bInitFinished=FALSE;

	eElsType=pFrame->eElsType;
	pParentFrame=(CMDIChildWnd *)GetParentFrame();
	focusControl=NULL;

	return 0;
}

void CElsAllView::InitDialog()
{
	if(bInitFinished)
		return;
	else
		bInitFinished=TRUE;

	int nPageID = 0;

	RECT rc, rc2;
	m_TabCtl.GetWindowRect(&rc);
	this->GetWindowRect(&rc2);
	CPoint point;
	point.x = rc.left - rc2.left;
	point.y = rc.top - rc2.top;
	point.y= point.y + 28;
	m_TabCtl.SetTopLeftCorner(point);

	//zhenbiao added for "Remove from Web" button//
	CFunctionControl fnctl;
	BOOL bModifyIR(false);
    bModifyIR = fnctl.IsFunctionValid("REMOVE_WEB_IR");
    if (!bModifyIR) 	
		m_bRemoveIR.ShowWindow(SW_HIDE);
	///////////////////////////////////////////////

	if(IsArterialIR())
	{
		m_ElsArterialBaseDlg.eElsType=eElsType;

		m_ElsExpressBaseDlg.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrAsp.sRoadName;

		m_ElsArterialBaseDlg.pParentView=this;
		m_ElsArterialBaseDlg.Create (IDD_DLG_ELS_EVENT_ART_BASE,this);
		m_TabCtl.AddTab (&m_ElsArterialBaseDlg,_T("         Event       "), nPageID++);
	}

	else if (IsExpresswayIR() || IsTunnelIR())
	{
		m_ElsExpressBaseDlg.eElsType=eElsType;

		m_ElsExpressBaseDlg.stIrRec.DIR = atoi(pFrame->m_Globe.stGisIrTsp.sDirection);
		m_ElsExpressBaseDlg.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrTsp.sRoadName;
		m_ElsExpressBaseDlg.stIrRec.DN_POINT  = atof(pFrame->m_Globe.stGisIrTsp.sStartKM);

		m_ElsExpressBaseDlg.pParentView=this;
		m_ElsExpressBaseDlg.Create (IDD_DLG_ELS_EVENT_EXPRESS_BASE,this);
		m_TabCtl.AddTab (&m_ElsExpressBaseDlg,_T("         Event       "), nPageID++);
	}
	// EMAS Arterial IR
	else if (IsEAIR())
	{
		m_ElsExpressBaseDlg.eElsType=eElsType;

		m_ElsExpressBaseDlg.stIrRec.DIR       = atoi(pFrame->m_Globe.stGisIrCsp.sDirection);
		m_ElsExpressBaseDlg.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrCsp.sRoadName;
		m_ElsExpressBaseDlg.stIrRec.DN_POINT  = atof(pFrame->m_Globe.stGisIrCsp.sStartKM);

		m_ElsExpressBaseDlg.pParentView=this;
		m_ElsExpressBaseDlg.Create (IDD_DLG_ELS_EVENT_EXPRESS_BASE,this);
		m_TabCtl.AddTab (&m_ElsExpressBaseDlg,_T("         Event       "), nPageID++);
	}
	else if (IsJunctionIR()) {
		m_ElsExpressBaseDlg.eElsType=eElsType;

		m_ElsExpressBaseDlg.stIrRec.DIR       = atoi(pFrame->m_Globe.stGisIrJcr.sDirection1);
		m_ElsExpressBaseDlg.stIrRec.ROAD_NAME = pFrame->m_Globe.stGisIrJcr.sRoadName1;
		m_ElsExpressBaseDlg.stIrRec.DN_POINT  = atof(pFrame->m_Globe.stGisIrJcr.sStartKM1);

		m_ElsExpressBaseDlg.pParentView=this;
		m_ElsExpressBaseDlg.Create (IDD_DLG_ELS_EVENT_EXPRESS_BASE,this);
		m_TabCtl.AddTab (&m_ElsExpressBaseDlg,_T("         Event       "), nPageID++);
	}
	else
		AfxMessageBox("ElsAllView: Unidentified IR type");

	// set time remove to shoulder flag
	SetTimeRemoveToShoulderFlag();

	// set the tow flag to determine whether to allow
	// add tow info for the IR
	SetTowFlag();

	m_pElsDlg2.Create (IDD_DLG_ELS_RESP_ACCIDENT, this);
	m_TabCtl.AddTab ( &m_pElsDlg2,_T("       Response      "), nPageID++);

	if (!IsJunctionIR()) {
		m_pElsDlg3.Create (IDD_DLG_ELS_MONITORING, this);
		m_TabCtl.AddTab (&m_pElsDlg3, _T("      Monitor         "), nPageID++);
	}
	else {
		m_pElsJunctionDlg3.Create (IDD_DLG_ELS_MONITORING_JUNCTION, this);
		m_TabCtl.AddTab (&m_pElsJunctionDlg3, _T("      Monitor         "), nPageID++);
	}

	m_pElsDlg4.Create (IDD_DLG_ELS_HANDLING, this);
	m_TabCtl.AddTab ( &m_pElsDlg4, _T("     Event Handling    "), nPageID++);

	// From propertie file, if find that IP shall be disabled, then
	// disable all the buttons
	if (IsIPCtlEnabled() == false)
	{
		m_pElsDlg4.LockButton(true);
	}

	m_TabCtl.SetSelectedColor(RGB(0, 0, 255));
	m_TabCtl.SetMouseOverColor(RGB(255,80, 80));

	bInit=TRUE;
}

void CElsAllView::OnInitialUpdate()
{
	CFormView::OnInitialUpdate();

	InitPosition();

	pApp->pIRHandling->AddIrWindow(this);

	InitDialog();
}

void CElsAllView::InitialMenu()
{
	HMENU m_DefaultMenu =
		::LoadMenu(AfxGetResourceHandle(), MAKEINTRESOURCE(IDR_IWTYPE));
	if (m_DefaultMenu == NULL)
		return;

	// Get the parent window of this view window. The parent window is
	// a CMDIChildWnd-derived class. We can then obtain the MDI parent
	// frame window using the CMDIChildWnd*. Then, replace the current
	// menu bar with the new loaded menu resource.

	CMDIFrameWnd* frame = ((CMDIChildWnd *) GetParent())->GetMDIFrame();
	frame->MDISetMenu(CMenu::FromHandle(m_DefaultMenu), NULL);
	frame->DrawMenuBar();
}

void CElsAllView::InitPosition()
{
	RECT rc;

	rc.left=0;
	rc.top=0;
	rc.right=863;
	rc.bottom=860;

	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
}

void CElsAllView::OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView)
{
	if(bActivate==TRUE) {
		if(bInit) {
			m_pElsDlg4.Invalidate(TRUE);
		}
	}
	else {
		focusControl = GetFocus();
	}

	CFormView::OnActivateView(bActivate, pActivateView, pDeactiveView);
}

void CElsAllView::OnSave()
{
	Log.Trace("CElsAllView::OnSave()", "starts");
	CFunctionControl m_FunctionControl;

	if (m_FunctionControl.IsFunctionValid("MANAGE_IR") != TRUE) {
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "You do not have the authority to manage IR !";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}

	char sTemp[80];

	int nIR_ID;
	int nResult(-1);

	bool bOverStatus(false);

	// if Save button is pressed, the Manual Control button is enabled
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			break;
		case FALLBACK_MODE:
			break;
	}

	switch(eElsType)
	{
		case ELS_Art_Accident:
			cIrDataAccident.TYPE = TYPE_Accident;
			nResult = SaveArterialIR(&cIrDataAccident);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Accident.RetrieveDlgData(&cIrDataAccident);
				nIR_ID = SendIR(&cIrDataAccident, bOverStatus);

				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1Accident.DisableEditFields(FALSE);
				}
			}

			break;

		case ELS_Art_Roadworks:
			cIrDataRoadWork.TYPE = TYPE_RoadWork;
			nResult = SaveArterialIR(&cIrDataRoadWork);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Roadworks.RetrieveDlgData(&cIrDataRoadWork);
				nIR_ID = SendIR(&cIrDataRoadWork, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1Roadworks.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_UnattendedVeh:
			cIrDataUnattendedVehicle.TYPE = TYPE_UnattendedVehicle;
			nResult = SaveArterialIR(&cIrDataUnattendedVehicle);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1UnattendVeh.RetrieveDlgData(&cIrDataUnattendedVehicle);
				nIR_ID = SendIR(&cIrDataUnattendedVehicle, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1UnattendVeh.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_VehBreakdown:
			cIrDataVehicleBreakdown.TYPE = TYPE_VehicleBreakdown;
			nResult = SaveArterialIR(&cIrDataVehicleBreakdown);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1VehBreakdown.RetrieveDlgData(&cIrDataVehicleBreakdown);
				nIR_ID = SendIR(&cIrDataVehicleBreakdown, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1VehBreakdown.DisableEditFields(FALSE);
				}
			}

			break;

		case ELS_Art_Obstacles:
			cIrDataObstacle.TYPE = TYPE_Obstacle;
			nResult = SaveArterialIR(&cIrDataObstacle);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Obstacle.RetrieveDlgData(&cIrDataObstacle);
				nIR_ID = SendIR(&cIrDataObstacle, bOverStatus);

				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1Obstacle.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_RoadBlock:
			cIrDataRoadBlock.TYPE = TYPE_RoadBlock;
			nResult = SaveArterialIR(&cIrDataRoadBlock);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Roadblock.RetrieveDlgData(&cIrDataRoadBlock);
				nIR_ID = SendIR(&cIrDataRoadBlock, bOverStatus);

				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
				}
			}

			break;
		case ELS_Art_Diversion:
			cIrDataDiversion.TYPE = TYPE_Diversion;
			nResult = SaveArterialIR(&cIrDataDiversion);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Diversion.RetrieveDlgData(&cIrDataDiversion);
				nIR_ID = SendIR(&cIrDataDiversion, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_Miscellaneous:
			cIrDataMiscellaneous.TYPE = TYPE_Miscellaneous;
			nResult = SaveArterialIR(&cIrDataMiscellaneous);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Miscellance.RetrieveDlgData(&cIrDataMiscellaneous);
				nIR_ID = SendIR(&cIrDataMiscellaneous, bOverStatus);

				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_SlowTraffic:
			cIrDataSlowTraffic.TYPE = TYPE_SlowTraffic;
			nResult = SaveArterialIR(&cIrDataSlowTraffic);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1SlowTraffic.RetrieveDlgData(&cIrDataSlowTraffic);
				nIR_ID = SendIR(&cIrDataSlowTraffic, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1SlowTraffic.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Art_Weather:
			cIrDataWeather.TYPE = TYPE_Weather;
			nResult = SaveArterialIR(&cIrDataWeather);
			if (nResult > 0)
			{
				m_ElsArterialBaseDlg.m_pElsDlg1Weather.RetrieveDlgData(&cIrDataWeather);
				nIR_ID = SendIR(&cIrDataWeather, bOverStatus);
				if (bOverStatus == true)
				{
					m_ElsArterialBaseDlg.DisableEditFields(FALSE);
					m_ElsArterialBaseDlg.m_pElsDlg1Weather.DisableEditFields(FALSE);
				}
			}
			break;

		case ELS_Accident:
		case ELS_Tunnel_Accident:
		case ELS_EA_Accident:
			cIrDataAccident.TYPE = TYPE_Accident;
			nResult = SaveExpressIR(&cIrDataAccident);
			if (nResult <0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Accident.RetrieveDlgData(&cIrDataAccident);
			nIR_ID = SendIR(&cIrDataAccident, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1Accident.DisableEditFields(FALSE);
			}

			break;

		case ELS_Roadworks:
		case ELS_Tunnel_Roadworks:
		case ELS_EA_Roadworks:
			cIrDataRoadWork.TYPE = TYPE_RoadWork;
			nResult = SaveExpressIR(&cIrDataRoadWork);
			if (nResult <0)
			{
				return;
			}

			m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.RetrieveDlgData(&cIrDataRoadWork);
			nIR_ID = SendIR(&cIrDataRoadWork, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.DisableEditFields(FALSE);
			}

			break;

		case ELS_UnattendedVeh:
		case ELS_Tunnel_UnattendedVeh:
		case ELS_EA_UnattendedVeh:
			cIrDataUnattendedVehicle.TYPE = TYPE_UnattendedVehicle;
			nResult = SaveExpressIR(&cIrDataUnattendedVehicle);
			if (nResult < 0)
			{
				return;
			}

			m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.RetrieveDlgData(&cIrDataUnattendedVehicle);
			nIR_ID = SendIR(&cIrDataUnattendedVehicle, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.DisableEditFields(FALSE);
			}

			break;

		case ELS_VehBreakdown:
		case ELS_Tunnel_VehBreakdown:
		case ELS_EA_VehBreakdown:
			cIrDataVehicleBreakdown.TYPE = TYPE_VehicleBreakdown;
			nResult = SaveExpressIR(&cIrDataVehicleBreakdown);
			if (nResult < 0)
			{
				return;
			}

			m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.RetrieveDlgData(&cIrDataVehicleBreakdown);
			nIR_ID = SendIR(&cIrDataVehicleBreakdown, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.DisableEditFields(FALSE);
			}

			break;

		case ELS_Obstacles:
		case ELS_Tunnel_Obstacles:
		case ELS_EA_Obstacles:
			cIrDataObstacle.TYPE = TYPE_Obstacle;
			nResult = SaveExpressIR(&cIrDataObstacle);
			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.RetrieveDlgData(&cIrDataObstacle);
			nIR_ID = SendIR(&cIrDataObstacle, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.DisableEditFields(FALSE);
			}

			break;

		case ELS_RoadBlock:
		case ELS_Tunnel_RoadBlock:
		case ELS_EA_RoadBlock:
			cIrDataRoadBlock.TYPE = TYPE_RoadBlock;
			nResult = SaveExpressIR(&cIrDataRoadBlock);
			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Roadblock.RetrieveDlgData(&cIrDataRoadBlock);
			nIR_ID = SendIR(&cIrDataRoadBlock, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;

		case ELS_Diversion:
		case ELS_Tunnel_Diversion:
		case ELS_EA_Diversion:
			cIrDataDiversion.TYPE = TYPE_Diversion;
			nResult = SaveExpressIR(&cIrDataDiversion);

			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Diversion.RetrieveDlgData(&cIrDataDiversion);
			nIR_ID = SendIR(&cIrDataDiversion, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;

		case  ELS_Miscellaneous:
		case  ELS_Tunnel_Miscellaneous:
		case  ELS_EA_Miscellaneous:
			cIrDataMiscellaneous.TYPE = TYPE_Miscellaneous;
			nResult = SaveExpressIR(&cIrDataMiscellaneous);

			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Miscellance.RetrieveDlgData(&cIrDataMiscellaneous);
			nIR_ID = SendIR(&cIrDataMiscellaneous, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;

		case ELS_SlowTraffic:
		case ELS_Tunnel_SlowTraffic:
		case ELS_EA_SlowTraffic:
			cIrDataSlowTraffic.TYPE = TYPE_SlowTraffic;
			nResult = SaveExpressIR(&cIrDataSlowTraffic);
			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1SlowTraffic.RetrieveDlgData(&cIrDataSlowTraffic);

			m_ElsExpressBaseDlg.m_StartPoint.GetWindowText(sStartPoint);
			m_ElsExpressBaseDlg.m_EndPoint.GetWindowText(sEndPoint);
			fStartPoint = atof(sStartPoint) * 1000.0;
			fEndPoint = atof(sEndPoint) * 1000.0;
			cIrDataSlowTraffic.CUMU_CONGT = abs(fEndPoint - fStartPoint);

			nIR_ID = SendIR(&cIrDataSlowTraffic, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1SlowTraffic.DisableEditFields(FALSE);
			}

			break;

		case ELS_Weather:
		case ELS_Tunnel_Weather:
		case ELS_EA_Weather:
			cIrDataWeather.TYPE = TYPE_Weather;
			nResult = SaveExpressIR(&cIrDataWeather);
			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Weather.RetrieveDlgData(&cIrDataWeather);
			nIR_ID = SendIR(&cIrDataWeather, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
				m_ElsExpressBaseDlg.m_pElsDlg1Weather.DisableEditFields(FALSE);
			}

			break;

			////////////////////////KPE IR  01/10/2005 ///////////////////////////////
		case ELS_Fire:
		case ELS_Tunnel_Fire:
			cIrDataFire.TYPE = TYPE_Fire;
			nResult = SaveExpressIR(&cIrDataFire);

			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1Fire.RetrieveDlgData(&cIrDataFire);
			nIR_ID = SendIR(&cIrDataFire, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;

		case ELS_ReverseFlow:
		case ELS_Tunnel_ReverseFlow:
			cIrDataReverseFlow.TYPE = TYPE_ReverseFlow;
			nResult = SaveExpressIR(&cIrDataReverseFlow);

			if (nResult < 0)
			{
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1ReverseFlow.RetrieveDlgData(&cIrDataReverseFlow);
			nIR_ID = SendIR(&cIrDataReverseFlow, bOverStatus);
			if (bOverStatus == true)
			{
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;

		case ELS_PlantFailure:
		case ELS_Tunnel_PlantFailure:
			cIrDataPlantFailure.TYPE = TYPE_PlantFailure;
			nResult = SaveExpressIR(&cIrDataPlantFailure);
			if (nResult < 0) {
				return;
			}
			m_ElsExpressBaseDlg.m_pElsDlg1PlantFailure.RetrieveDlgData(&cIrDataPlantFailure);
			nIR_ID = SendIR(&cIrDataPlantFailure, bOverStatus);
			if (bOverStatus == true) {
				m_ElsExpressBaseDlg.DisableEditFields(FALSE);
			}

			break;
	}

	EnterCriticalSection(&CriticalSection);
	pFrame->ready2UpdateIrId = false;
	//Junction IR
	if (pApp->pIRHandling->IsIrJunction(eElsType)) {
		CIRDataBase* pIr = GetIrFromType(eElsType);
		SetIrType(eElsType, pIr);
		JunctionType junctionType = m_pElsJunctionDlg3.GetJunctionType();

		//Prepare the data
		nResult = SaveJunctionIR(junctionType, pIr, &cIrDataJunction2, &cIrDataJunction3, &cIrDataJunction4);

		if (nResult < 0)
			return;
		switch (eElsType) {
			case ELS_Junction_Accident:
				m_ElsExpressBaseDlg.m_pElsDlg1Accident.RetrieveDlgData(&cIrDataAccident);
				break;
			case ELS_Junction_Roadworks:
				m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.RetrieveDlgData(&cIrDataRoadWork);
				break;
			case ELS_Junction_UnattendedVeh:
				m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.RetrieveDlgData(&cIrDataUnattendedVehicle);
				break;
			case ELS_Junction_VehBreakdown:
				m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.RetrieveDlgData(&cIrDataVehicleBreakdown);
				break;
			case ELS_Junction_Obstacles:
				m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.RetrieveDlgData(&cIrDataObstacle);
				break;
			case ELS_Junction_RoadBlock:
				m_ElsExpressBaseDlg.m_pElsDlg1Roadblock.RetrieveDlgData(&cIrDataRoadBlock);
				break;
			case ELS_Junction_Diversion:
				m_ElsExpressBaseDlg.m_pElsDlg1Miscellance.RetrieveDlgData(&cIrDataMiscellaneous);
				break;
			case ELS_Junction_Weather:
				m_ElsExpressBaseDlg.m_pElsDlg1Weather.RetrieveDlgData(&cIrDataWeather);
				break;
		}
		//AfxMessageBox("Before sending junction ir");
		nIR_ID = SendJunctionIR(junctionType, pIr, &cIrDataJunction2, &cIrDataJunction3, &cIrDataJunction4, bOverStatus);
		Log.Trace("OnSave", "IR ID = " + StringUtil::toString(nIR_ID));

		if (bOverStatus == true) {
			m_ElsExpressBaseDlg.DisableEditFields(FALSE);
		}
	}

	GisProtocol::SendGisIrSave stSendGisIrSave;
	// Create A new IR, IR ID is returned---------previous one
	// If create IR with simulation flag; minus IR ID is returned by OIE
	// If returned value is -1, means function fail
	// If returned value is 0,  means function update ok.
	if (nIR_ID != -1 && nIR_ID != 0)
	{
		CFaxTemplateForm::m_nIRID = nIR_ID;
		SetIRID(nIR_ID);

		CString strID;
		strID.Format("%d", nIR_ID);
		switch(nResult)
		{
			case 1:
				m_ElsArterialBaseDlg.m_strIRID = strID;
				m_ElsArterialBaseDlg.m_cSimulation.EnableWindow(FALSE);

				if(m_ElsArterialBaseDlg.m_cDispatchVRS.GetCheck() == 1)
					m_ElsArterialBaseDlg.m_cDispatchVRS.EnableWindow(FALSE);

				if(m_ElsArterialBaseDlg.m_cDispatchLTM.GetCheck() == 1)
					m_ElsArterialBaseDlg.m_cDispatchLTM.EnableWindow(FALSE);

				//* If the ELS ID is greater than 0, enable View GIS Button*/
				m_ElsArterialBaseDlg.GetDlgItem(IDC_VIEW_GIS)->EnableWindow(TRUE);

				m_pElsDlg3.DisableCongestionCheckBox();
				m_ElsArterialBaseDlg.UpdateData(FALSE);
				break;
			case 2:
				m_ElsExpressBaseDlg.m_strIRID = strID;
				m_ElsExpressBaseDlg.m_cSimulation.EnableWindow(FALSE);

				if(m_ElsExpressBaseDlg.m_cDispatchVRS.GetCheck() == 1)
					m_ElsExpressBaseDlg.m_cDispatchVRS.EnableWindow(FALSE);

				if(m_ElsExpressBaseDlg.m_cDispatchLTM.GetCheck() == 1)
					m_ElsExpressBaseDlg.m_cDispatchLTM.EnableWindow(FALSE);

				//* If the ELS ID is greater than 0, enable View GIS Button*/
				m_ElsExpressBaseDlg.GetDlgItem(IDC_VIEW_GIS)->EnableWindow(TRUE);

				m_pElsDlg3.DisableCongestionCheckBox();
				m_ElsExpressBaseDlg.UpdateData(FALSE);
				break;
			default:
				break;
		}

		//Prepare ir save struct to send to GIS
		stSendGisIrSave.sIrID = strID;
		stSendGisIrSave.iTotalItems = SEND_IR_SAV_ITEMS;

		if (IsExpresswayIR()) {
			stSendGisIrSave.sIrCategory="EW";
			itoa(eElsType,sTemp,10);
			stSendGisIrSave.sIrType= sTemp;
			stSendGisIrSave.sStartX=m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";
		}

		else if (IsArterialIR()) {
			stSendGisIrSave.sIrCategory="AR";
			itoa((eElsType - ELS_Art_Accident),sTemp,10);
			stSendGisIrSave.sIrType= sTemp;
			stSendGisIrSave.sStartX=m_ElsArterialBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsArterialBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsArterialBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsArterialBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsArterialBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsArterialBaseDlg.stIrRec.sEndPointY;
			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";
		}

		else if (IsTunnelIR())
		{
			stSendGisIrSave.sIrCategory = "TN";
			itoa((eElsType-ELS_Tunnel_Accident),sTemp,10);
			stSendGisIrSave.sIrType= sTemp;

			stSendGisIrSave.sStartX=m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrSave.sTunnelX = m_ElsExpressBaseDlg.stIrRec.sTunnelX;
			stSendGisIrSave.sTunnelY = m_ElsExpressBaseDlg.stIrRec.sTunnelY;
			stSendGisIrSave.sOrigTunX = m_ElsExpressBaseDlg.stIrRec.sOrigTunX;
			stSendGisIrSave.sOrigTunY = m_ElsExpressBaseDlg.stIrRec.sOrigTunY;

			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;
		}
		else if (IsEAIR())
		{
			stSendGisIrSave.sIrCategory="EA";
			itoa(eElsType,sTemp,10);
			stSendGisIrSave.sIrType= sTemp;
			stSendGisIrSave.sStartX=m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";
		}
	} // end of if (IR_ID>0), Create a new IR
	pFrame->ready2UpdateIrId = true;
	LeaveCriticalSection(&CriticalSection);

	if (nIR_ID == 0) // Update or Closure successfully
	{
		m_pElsDlg3.DisableCongestionCheckBox();

		stSendGisIrSave.iTotalItems=SEND_IR_SAV_ITEMS;

		if (IsExpresswayIR()) {
			stSendGisIrSave.sIrID= m_ElsExpressBaseDlg.m_strIRID;
			stSendGisIrSave.sIrCategory="EW";
			itoa(eElsType,sTemp,10);
			stSendGisIrSave.sIrType= sTemp;
			stSendGisIrSave.sStartX=m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsExpressBaseDlg.stIrRec.sEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";

			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;
		}

		else if (IsArterialIR()) {
			stSendGisIrSave.sIrID= m_ElsArterialBaseDlg.m_strIRID;
			stSendGisIrSave.sIrCategory="AR";
			itoa((eElsType - ELS_Art_Accident),sTemp,10);
			stSendGisIrSave.sIrType= sTemp;
			stSendGisIrSave.sStartX=m_ElsArterialBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsArterialBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsArterialBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsArterialBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsArterialBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsArterialBaseDlg.stIrRec.sEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";

			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;
		}

		else if (IsTunnelIR()) {
			stSendGisIrSave.sIrID= m_ElsExpressBaseDlg.m_strIRID;
			stSendGisIrSave.sIrCategory = "TN";
			itoa((eElsType-ELS_Tunnel_Accident),sTemp,10);
			stSendGisIrSave.sIrType= sTemp;

			stSendGisIrSave.sStartX=m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY=m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX=m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY=m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrSave.sTunnelX = m_ElsExpressBaseDlg.stIrRec.sTunnelX;
			stSendGisIrSave.sTunnelY = m_ElsExpressBaseDlg.stIrRec.sTunnelY;
			stSendGisIrSave.sOrigTunX = m_ElsExpressBaseDlg.stIrRec.sOrigTunX;
			stSendGisIrSave.sOrigTunY = m_ElsExpressBaseDlg.stIrRec.sOrigTunY;

			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;
		}

		else if (IsEAIR())
		{
			stSendGisIrSave.sIrID= m_ElsExpressBaseDlg.m_strIRID;
			stSendGisIrSave.sIrCategory="EA";
			itoa(eElsType-ELS_EA_Accident,sTemp,10);
			stSendGisIrSave.sIrType = sTemp;
			stSendGisIrSave.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrSave.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;

			stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
			stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

			stSendGisIrSave.sEndX = m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrSave.sEndY = m_ElsExpressBaseDlg.stIrRec.sEndPointY;

			stSendGisIrSave.sTunnelX = "0";
			stSendGisIrSave.sTunnelY = "0";
			stSendGisIrSave.sOrigTunX = "0";
			stSendGisIrSave.sOrigTunY = "0";

			stSendGisIrSave.sCongestionX=m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsDlg3.stIrRec.sConEndPointY;
		}
	}

	if (nIR_ID != -1) {
		if (GetAutoFaxStatus()) {
			CFaxTemplateForm::m_FaxType="IR";
			CFaxTemplateForm::m_nIRID = GetIRID();

			CFaxTemplateForm::m_bDirectSend =true;

			CString sRecipient = GetAutoFaxRecipient();

			if (!sRecipient.IsEmpty()) {
				if (sCurrentIRType.CompareNoCase("Current") == 0)
					CFaxTemplateForm::sParentType = "Current";
				if (sCurrentIRType.CompareNoCase("History") == 0 )
					CFaxTemplateForm::sParentType = "History";

				pApp->LaunchView("FaxTemplate");

				CFaxTemplateForm* view =
					(CFaxTemplateForm*)((pFrame->m_pFaxTemplateForm)->GetActiveView());

				view->SendIRFax(sRecipient,m_pElsDlg3.m_sFaxComments);
			}

			SetAutoFaxStatus(false);
		}

		switch(nResult)
		{
			case 1:

				if(m_ElsArterialBaseDlg.m_cDispatchVRS.GetCheck() == 1)
					m_ElsArterialBaseDlg.m_cDispatchVRS.EnableWindow(FALSE);

				if(m_ElsArterialBaseDlg.m_cDispatchLTM.GetCheck() == 1)
					m_ElsArterialBaseDlg.m_cDispatchLTM.EnableWindow(FALSE);

				m_ElsArterialBaseDlg.UpdateData(FALSE);
				break;
			case 2:
				if(m_ElsExpressBaseDlg.m_cDispatchVRS.GetCheck() == 1)
					m_ElsExpressBaseDlg.m_cDispatchVRS.EnableWindow(FALSE);

				if(m_ElsExpressBaseDlg.m_cDispatchLTM.GetCheck() == 1)
					m_ElsExpressBaseDlg.m_cDispatchLTM.EnableWindow(FALSE);
				m_ElsExpressBaseDlg.UpdateData(FALSE);
				break;
			default:
				break;
		}
	}

	if( pFrame->m_pConnectedSock!=NULL )
	{
		if (!IsJunctionIR())
		{
			pFrame->m_pConnectedSock->SendIrSave(stSendGisIrSave);
		}
		else
		{
			stSendGisIrSave.sIrCategory="EA";
			stSendGisIrSave.sIrType = StringUtil::toString(eElsType-ELS_Junction_Accident);
			SetGisIrSave(stSendGisIrSave);
			stSendGisIrSave.iTotalItems=SEND_IR_SAV_ITEMS;

			stSendGisIrSave.sCongestionX=m_pElsJunctionDlg3.stIrRec1.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsJunctionDlg3.stIrRec1.sConEndPointY;

			pFrame->m_pConnectedSock->SendIrSave(stSendGisIrSave);

			stSendGisIrSave.sCongestionX=m_pElsJunctionDlg3.stIrRec2.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsJunctionDlg3.stIrRec2.sConEndPointY;
			pFrame->m_pConnectedSock->SendIrSave(stSendGisIrSave);
			
			stSendGisIrSave.sCongestionX=m_pElsJunctionDlg3.stIrRec3.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsJunctionDlg3.stIrRec3.sConEndPointY;
			pFrame->m_pConnectedSock->SendIrSave(stSendGisIrSave);

			stSendGisIrSave.sCongestionX=m_pElsJunctionDlg3.stIrRec4.sConEndPointX;
			stSendGisIrSave.sCongestionY=m_pElsJunctionDlg3.stIrRec4.sConEndPointY;
			pFrame->m_pConnectedSock->SendIrSave(stSendGisIrSave);
		}
	}
	
	Log.Trace("CElsAllView::OnSave()", "ends");
}

void CElsAllView::SetGisIrSave(GisProtocol::SendGisIrSave& stSendGisIrSave)
{
	stSendGisIrSave.sIrID= m_ElsExpressBaseDlg.m_strIRID;
	stSendGisIrSave.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
	stSendGisIrSave.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;

	stSendGisIrSave.sOrigX = m_ElsExpressBaseDlg.stIrRec.sOrigX;
	stSendGisIrSave.sOrigY = m_ElsExpressBaseDlg.stIrRec.sOrigY;

	stSendGisIrSave.sEndX = m_ElsExpressBaseDlg.stIrRec.sEndPointX;
	stSendGisIrSave.sEndY = m_ElsExpressBaseDlg.stIrRec.sEndPointY;

	stSendGisIrSave.sTunnelX = "0";
	stSendGisIrSave.sTunnelY = "0";
	stSendGisIrSave.sOrigTunX = "0";
	stSendGisIrSave.sOrigTunY = "0";
}

void CElsAllView::OnCloseDialog()
{
	pParentFrame->PostMessage(WM_CLOSE, 0, 0);
}

int CElsAllView::SaveArterialIR(CIRDataBase *pIrIncident)
{
	bool bArtRet(false), bMonitor(false);
	bArtRet = m_ElsArterialBaseDlg.RetrieveData(pIrIncident);
	//Validation here
	if (bArtRet == true)
	{
		m_pElsDlg2.RetrieveData(pIrIncident);
		bMonitor = m_pElsDlg3.RetrieveData(pIrIncident);
		if (bMonitor == false)
		{
			return -1;
		}
		// Write Log file
		CIRHandling::WriteToLogFile(pIrIncident);

		return 1; // arterial rd, return value 1;
	}

	else
	{
		return -1;
	}
}

int CElsAllView::SaveJunctionIR(
		JunctionType junctionType,
		CIRDataBase *pIrIncident1,
		CIRDataBase *pIrIncident2,
	   	CIRDataBase *pIrIncident3,
	   	CIRDataBase *pIrIncident4)
{
	Log.Trace("CElsAllView::SaveJunctionIR() starts", "Ir type = " + StringUtil::toString(pIrIncident1->TYPE));
	bool bRes1(false);

	bRes1 = m_ElsExpressBaseDlg.RetrieveDlgData(pIrIncident1);

	if (bRes1 == false)
	{
		return -1;
	}

	m_pElsDlg2.RetrieveData(pIrIncident1);
	//Log.Trace("CElsAllView::SaveJunctionIR()", "After retrieve data from tab 1 and 2");
	//CIRHandling::WriteToLogFile(pIrIncident1);

	bool bMonitor1, bMonitor2, bMonitor3, bMonitor4;
	switch(junctionType)
	{
		case CROSS_JUNCTION:
			bMonitor4 = m_pElsJunctionDlg3.RetrieveData4(pIrIncident4);
			if (bMonitor4 == false)
			{
				CIRHandling::WriteToLogFile(pIrIncident4);
				Log.Error("CElsAllView::SaveJunctionIR() ends", "Failed to retrieve data from IR dialog");
				return -1;
			}
		case T_JUNCTION:
			bMonitor3 = m_pElsJunctionDlg3.RetrieveData3(pIrIncident3);
			if (bMonitor3 == false)
			{
				CIRHandling::WriteToLogFile(pIrIncident3);
				Log.Error("CElsAllView::SaveJunctionIR() ends", "Failed to retrieve data from IR dialog");
				return -1;
			}
		case T_JUNCTION_SPECIAL:
			bMonitor2 = m_pElsJunctionDlg3.RetrieveData2(pIrIncident2);
			if (bMonitor2 == false)
			{
				CIRHandling::WriteToLogFile(pIrIncident2);
				Log.Error("CElsAllView::SaveJunctionIR() ends", "Failed to retrieve data from IR dialog");
				return -1;
			}
		default:
			bMonitor1 = m_pElsJunctionDlg3.RetrieveData1(pIrIncident1);
			if (bMonitor1 == false)
			{
				CIRHandling::WriteToLogFile(pIrIncident1);
				Log.Error("CElsAllView::SaveJunctionIR() ends", "Failed to retrieve data from IR dialog");
				return -1;
			}
	}

	switch (junctionType)
	{
		case CROSS_JUNCTION:
			pIrIncident4->TYPE = ELS_SlowTraffic;
			pIrIncident4->VERI_STATE = pIrIncident1->VERI_STATE;
			pIrIncident4->SOURCE = pIrIncident1->SOURCE;
			pIrIncident4->SOURCE_OTH = pIrIncident1->SOURCE_OTH;
			CIRHandling::WriteToLogFile(pIrIncident4);
		case T_JUNCTION:
			pIrIncident3->TYPE = ELS_SlowTraffic;
			pIrIncident3->VERI_STATE = pIrIncident1->VERI_STATE;
			pIrIncident3->SOURCE = pIrIncident1->SOURCE;
			pIrIncident3->SOURCE_OTH = pIrIncident1->SOURCE_OTH;
			CIRHandling::WriteToLogFile(pIrIncident3);
		case T_JUNCTION_SPECIAL:
			pIrIncident2->TYPE = ELS_SlowTraffic;
			pIrIncident2->VERI_STATE = pIrIncident1->VERI_STATE;
			pIrIncident2->SOURCE = pIrIncident1->SOURCE;
			pIrIncident2->SOURCE_OTH = pIrIncident1->SOURCE_OTH;
			CIRHandling::WriteToLogFile(pIrIncident2);
		default:
			pIrIncident1->LOC_CODE = 3; //EA Junction
			CIRHandling::WriteToLogFile(pIrIncident1);
	}

	// set the waiting els flag to true
	// disable the save button immediately
	// to avoid the function called multiple times
	pIrIncident1->waiting_els = true;
	if (sCurrentIRType.CompareNoCase(_T("Current")) == 0)
	{
		// if the simulated flag is checked,
		// do not disable the save button
		if (pIrIncident1->simulated == false)
		{
			EnableSaveButton(FALSE);
		}
	}

	Log.Trace("CElsAllView::SaveJunctionIR() ends", "");
	return 2; //Express/EA/junction
}

int CElsAllView::SaveExpressIR(CIRDataBase *pIrIncident)
{
	bool bRes1(false), bMonitor(false);

	bRes1 = m_ElsExpressBaseDlg.RetrieveDlgData(pIrIncident);

	if (bRes1 == false)
		return -1;

	m_pElsDlg2.RetrieveData(pIrIncident);
	bMonitor = m_pElsDlg3.RetrieveData(pIrIncident);

	// Write Log file
	CIRHandling::WriteToLogFile(pIrIncident);
	if (bMonitor == false)
		return -1;

	// set the waiting els flag to true
	// disable the save button immediately
	// to avoid the function called multiple times
	pIrIncident->waiting_els = true;
	if (sCurrentIRType.CompareNoCase(_T("Current")) == 0)
	{
		// if the simulated flag is checked,
		// do not disable the save button
		if (pIrIncident->simulated == false)
		{
			EnableSaveButton(FALSE);
		}
	}

	return 2; 
}

int CElsAllView::SendIR(CIRDataBase *pIrIncident, bool &bOverStatus)
{
	CString sVeriDesc;
	int nIR_ID;

	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();
	bool bCloseIR(false);

	for (int i=0; i<pApp->pIRHandling->IrVeriStateBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_ID == pIrIncident->VERI_STATE)
		{
			sVeriDesc = pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC ;
			break;
		}
	}

	if (sVeriDesc.CompareNoCase("Over") == 0)
	{
		bCloseIR = true;
		bOverStatus = true;
	}
	else
	{
		bOverStatus = false;
	}

	if (sCurrentIRType.CompareNoCase("Current") == 0)
	{
		nIR_ID = pApp->pIRHandling->SendIR(pFrame->m_Globe.sCurrentUserID,
				pIrIncident, bCloseIR);
		if (nIR_ID > 0)
		{
			pIrIncident->IR_ID = nIR_ID;
			pIrIncident->bCreateIR = false;
		}
	}

	if (sCurrentIRType.CompareNoCase("History") == 0)
	{
		BOOL bRes = pApp->pIRHandling->UpdateHistIR(
				pFrame->m_Globe.sCurrentUserID, pIrIncident);
		if (bRes == TRUE)
			nIR_ID = pIrIncident->IR_ID;
	}

	return nIR_ID;
}

int CElsAllView::SendJunctionIR(
		JunctionType junctionType,
		CIRDataBase *pIrIncident1,
		CIRDataBase *pIrIncident2,
		CIRDataBase *pIrIncident3,
	   	CIRDataBase *pIrIncident4,
		bool &bOverStatus)
{
	CString sVeriDesc;
	int nIR_ID;

	CCorbaIwClient *pIwClient = pApp->pCorbaIW->GetIwCorbaClient();
	bool bCloseIR(false);

	for (int i=0; i<pApp->pIRHandling->IrVeriStateBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_ID == pIrIncident1->VERI_STATE)
		{
			sVeriDesc = pApp->pIRHandling->IrVeriStateBuffer[i].VERI_STATE_DESC ;
			break;
		}
	}

	if (sVeriDesc.CompareNoCase("Over") == 0) {
		bCloseIR = true;
		bOverStatus = true;
	}
	else {
		bOverStatus = false;
	}

	if (sCurrentIRType.CompareNoCase("Current") == 0)
	{
		nIR_ID = pApp->pIRHandling->SendJunctionIR(junctionType, pFrame->m_Globe.sCurrentUserID, pIrIncident1, pIrIncident2, pIrIncident3, pIrIncident4,
				bCloseIR);
		if (nIR_ID > 0)
		{
			// ITPT TODO: Potential bug here. Need to find a way to get back the list of IR for sub-IRs 
			pIrIncident1->IR_ID = nIR_ID;
			pIrIncident1->bCreateIR = false;
			pIrIncident1->DISPLAY_IR_ID = -1;
			switch (junctionType) 
			{
				case CROSS_JUNCTION:
					pIrIncident4->IR_ID = nIR_ID+3;
					pIrIncident4->DISPLAY_IR_ID = nIR_ID;
					pIrIncident4->CAUSE = nIR_ID;
					m_pElsJunctionDlg3.SetIrSubIncident3(pIrIncident4);
				case T_JUNCTION:
					pIrIncident3->IR_ID = nIR_ID+2;
					pIrIncident3->DISPLAY_IR_ID = nIR_ID;
					pIrIncident3->CAUSE = nIR_ID;
					m_pElsJunctionDlg3.SetIrSubIncident2(pIrIncident3);
				case T_JUNCTION_SPECIAL:
					pIrIncident2->IR_ID = nIR_ID+1;
					pIrIncident2->DISPLAY_IR_ID = nIR_ID;
					pIrIncident2->CAUSE = nIR_ID;
					m_pElsJunctionDlg3.SetIrSubIncident1(pIrIncident2);
			}

			Log.Trace("CElsAllView::SendJunctionIR()", "This should only be activated once for each junction IR");
			CIRHandling::WriteToLogFile(pIrIncident1);
			CIRHandling::WriteToLogFile(pIrIncident2);
			CIRHandling::WriteToLogFile(pIrIncident3);
			CIRHandling::WriteToLogFile(pIrIncident4);
		}
	}

	if (sCurrentIRType.CompareNoCase("History") == 0)
	{
		BOOL bRes =
			pApp->pIRHandling->UpdateHistJunctionIR(junctionType, pFrame->m_Globe.sCurrentUserID,
					pIrIncident1, pIrIncident2, pIrIncident3, pIrIncident4);
		if (bRes == TRUE)
			nIR_ID = pIrIncident1->IR_ID;
	}

	return nIR_ID;
}

void CElsAllView::UpdateELS_ID1(long IR_ID, long ELS_ID1)
{
	try{
		CString sIR_ID, sEls_ID1;
		sIR_ID.Format("%d", IR_ID);
		if (ELS_ID1 > 0)
			sEls_ID1.Format("%d", ELS_ID1);
		else
			sEls_ID1 = _T("");

		if (m_ElsExpressBaseDlg.m_strIRID.CompareNoCase(sIR_ID) == 0) // Find the window
		{
			EnableSaveButton(TRUE);
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID1)->SetWindowText(sEls_ID1);
			m_ElsExpressBaseDlg.stIrRec.ELS_ID1 = ELS_ID1;
		}
	}
	catch(...)
	{
		CString str;
		str.Format("IR ID: %d, ELS_ID1: %d", IR_ID, ELS_ID1);
		Log.InsertExceptionError(_T("CElsAllView::UpdateELS_ID1"), str);

		return;
	}
}

void CElsAllView::UpdateElS_ID2(long ELS_ID1, long ELS_ID2)
{
	try{
		CString sIR_ID, sEls_ID2;

		if (ELS_ID2 > 0)
			sEls_ID2.Format("%d", ELS_ID2);
		else
			sEls_ID2 = _T("");

		if (m_ElsExpressBaseDlg.stIrRec.ELS_ID1 == ELS_ID1)
		{
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID2)->SetWindowText(sEls_ID2);
		}
	}
	catch(...)
	{
		CString str;
		str.Format("ELS_ID1: %d, ELS_ID2: %d", ELS_ID1, ELS_ID2);
		Log.InsertExceptionError(_T("CElsAllView::UpdateElS_ID2"), str);

		return;
	}
}

CString CElsAllView::GetIR_ID()
{
	CString tempIR_ID;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR())
	{
		tempIR_ID = m_ElsExpressBaseDlg.GetCurrentIR_ID();
	}
	else if (IsArterialIR())
	{
		tempIR_ID = m_ElsArterialBaseDlg.GetCurrentIR_ID();
	}

	return tempIR_ID;
}

CString CElsAllView::GetELS_ID1()
{
	CString tempELS_ID;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR())
	{
		tempELS_ID = m_ElsExpressBaseDlg.GetCurrentELS_ID();
	}
	else if (IsArterialIR())
	{
		tempELS_ID = m_ElsArterialBaseDlg.GetCurrentELS_ID();
	}

	return tempELS_ID;
}

CString CElsAllView::GetELS_ID2()
{
	CString tempELS_ID;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR()) {
		tempELS_ID = m_ElsExpressBaseDlg.GetELS_ID2();
	}
	else
	{
		tempELS_ID = _T("");
	}

	return tempELS_ID;
}

CString CElsAllView::GetCurrentIRStatus()
{
	CString status;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR()) {
		status = m_ElsExpressBaseDlg.GetCurrentIRStatus();
	}
	else if (IsArterialIR()) {
		status = m_ElsArterialBaseDlg.GetCurrentIRStatus();
	}

	return status;
}

bool CElsAllView::CloseIRWindow()
{
	CString sIRType,sIR_ID;

	CString m_sMsg("Do you want to close IR window? ");

	if (AfxMessageBox(m_sMsg, MB_YESNO|MB_ICONQUESTION) == IDYES)
	{
		Log.InsertLog(_T("IR"),_T("CElsAllView::CloseIRWindow"), _T("start"));
		m_pElsDlg4.ClearWindow();
		m_pElsDlg2.TablePartnerData.RemoveAll();
		m_pElsDlg2.TableTowData.RemoveAll();

		GisProtocol::SendGisIrCancel stSendGisIrCancel;

		if (IsExpresswayIR())
		{
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);

			stSendGisIrCancel.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrCancel.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;
			stSendGisIrCancel.sEndX =   m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrCancel.sEndY =   m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrCancel.sCongestionX = m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrCancel.sCongestionY = m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrCancel.sIrCategory = "EW";
			sIRType.Format("%d", eElsType);
			stSendGisIrCancel.sIrType = sIRType;
			stSendGisIrCancel.iTotalItems = 8;
		}

		else if (IsArterialIR()) {
			m_ElsArterialBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);

			stSendGisIrCancel.sStartX = m_ElsArterialBaseDlg.stIrRec.sStartPointX;
			stSendGisIrCancel.sStartY = m_ElsArterialBaseDlg.stIrRec.sStartPointY;
			stSendGisIrCancel.sEndX =   m_ElsArterialBaseDlg.stIrRec.sEndPointX;
			stSendGisIrCancel.sEndY =   m_ElsArterialBaseDlg.stIrRec.sEndPointY;
			stSendGisIrCancel.sCongestionX = m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrCancel.sCongestionY = m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrCancel.sIrCategory = "AR";
			sIRType.Format("%d", eElsType-ELS_Art_Accident);
			stSendGisIrCancel.sIrType = sIRType;
			stSendGisIrCancel.iTotalItems = 8;
		}
		if (IsTunnelIR()) {
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);

			stSendGisIrCancel.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrCancel.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;
			stSendGisIrCancel.sEndX =   m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrCancel.sEndY =   m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrCancel.sCongestionX = m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrCancel.sCongestionY = m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrCancel.sIrCategory = "TN";
			sIRType.Format("%d", eElsType-ELS_Tunnel_Accident);
			stSendGisIrCancel.sIrType = sIRType;
			stSendGisIrCancel.iTotalItems = 8;
		}
		if (IsEAIR()) {
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);

			stSendGisIrCancel.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
			stSendGisIrCancel.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;
			stSendGisIrCancel.sEndX =   m_ElsExpressBaseDlg.stIrRec.sEndPointX;
			stSendGisIrCancel.sEndY =   m_ElsExpressBaseDlg.stIrRec.sEndPointY;
			stSendGisIrCancel.sCongestionX = m_pElsDlg3.stIrRec.sConEndPointX;
			stSendGisIrCancel.sCongestionY = m_pElsDlg3.stIrRec.sConEndPointY;

			stSendGisIrCancel.sIrCategory = "EA";
			sIRType.Format("%d", eElsType-ELS_Tunnel_Accident);
			stSendGisIrCancel.sIrType = sIRType;
			stSendGisIrCancel.iTotalItems = 8;
		}

		if (IsJunctionIR()) {
			m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
		}

		/* Notify the OIE to release the IR, make the save button enabled again. */
		if (sIR_ID != "")
		{
			if (sCurrentIRType.CompareNoCase("History") != 0)
				Log.InsertLog(_T("CElsAllView::CloseIRWindow"),_T("Release IR"), _T("start"));
			pApp->pIRHandling->ReleaseIR(pFrame->m_Globe.sCurrentUserID, atol(sIR_ID));
			Log.InsertLog(_T("CElsAllView::CloseIRWindow"),_T("Release IR"), _T("end"));
			//	return true;
		}

		if (pFrame->m_pConnectedSock !=NULL)
		{
			Log.InsertLog(_T("CElsAllView::CloseIRWindow"),_T("m_pConnectedSock->SendIrCancel"), _T("start"));
			if (!IsJunctionIR())
				pFrame->m_pConnectedSock->SendIrCancel(stSendGisIrCancel);
			else
			{
				m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
				stSendGisIrCancel.sIrCategory = "EA";
				sIRType.Format("%d", eElsType-ELS_Junction_Accident);
				stSendGisIrCancel.sIrType = sIRType;
				stSendGisIrCancel.iTotalItems = 8;

				stSendGisIrCancel.sStartX = m_ElsExpressBaseDlg.stIrRec.sStartPointX;
				stSendGisIrCancel.sStartY = m_ElsExpressBaseDlg.stIrRec.sStartPointY;
				stSendGisIrCancel.sEndX =   m_ElsExpressBaseDlg.stIrRec.sEndPointX;
				stSendGisIrCancel.sEndY =   m_ElsExpressBaseDlg.stIrRec.sEndPointY;

				stSendGisIrCancel.sCongestionX = m_pElsJunctionDlg3.stIrRec1.sConEndPointX;
				stSendGisIrCancel.sCongestionY = m_pElsJunctionDlg3.stIrRec1.sConEndPointY;
				pFrame->m_pConnectedSock->SendIrCancel(stSendGisIrCancel);

				stSendGisIrCancel.sCongestionX = m_pElsJunctionDlg3.stIrRec2.sConEndPointX;
				stSendGisIrCancel.sCongestionY = m_pElsJunctionDlg3.stIrRec2.sConEndPointY;
				pFrame->m_pConnectedSock->SendIrCancel(stSendGisIrCancel);
				
				stSendGisIrCancel.sCongestionX = m_pElsJunctionDlg3.stIrRec3.sConEndPointX;
				stSendGisIrCancel.sCongestionY = m_pElsJunctionDlg3.stIrRec3.sConEndPointY;
				pFrame->m_pConnectedSock->SendIrCancel(stSendGisIrCancel);

				stSendGisIrCancel.sCongestionX = m_pElsJunctionDlg3.stIrRec4.sConEndPointX;
				stSendGisIrCancel.sCongestionY = m_pElsJunctionDlg3.stIrRec4.sConEndPointY;
				pFrame->m_pConnectedSock->SendIrCancel(stSendGisIrCancel);
			}

			Log.InsertLog(_T("CElsAllView::CloseIRWindow"),_T("m_pConnectedSock->SendIrCancel"), _T("end"));
		}

		Log.InsertLog(_T("IR"),_T("CElsAllView::CloseIRWindow"), _T("end"));

		return true;
	}

	else
	{
		return false;
	}
}

void CElsAllView::m_HandleImplementReply(CString strReply)
{
	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			IPCommandReply(strReply);
			break;
		case FALLBACK_MODE:
			APCommandReply(strReply);
			break;
	}
}

void CElsAllView::IPCommandReply(CString strReply)
{
	CString sOrig, sTemp[5];
	int nPos(-1);
	int length(-1);
	int index = 0;

	long _irID, _ipID, _cmdID,_ReplyCode;
	char* _execID;

	sOrig = strReply;

	length = sOrig.GetLength();

	while(length > 0)
	{
		nPos = sOrig.Find("|");
		sTemp[index] = sOrig.Left(nPos);
		sOrig = sOrig.Right(length-nPos-1);
		length = sOrig.GetLength();
		index++;
	}

	_irID = atol(sTemp[0]);
	_ipID = atol(sTemp[1]);
	_execID = strdup((LPCSTR)sTemp[2]);
	_cmdID = atol(sTemp[3]);
	_ReplyCode = atol(sTemp[4]);

	Log.InsertIPLog(_T("CElsAllView::IPCommandReply"), strReply);

	if (atol(sTemp[0]) == GetIRID() )
		m_pElsDlg4.UpdateIPResult(_cmdID,_ReplyCode);

	free(_execID);
	return;
}

void CElsAllView::APCommandReply(CString strReply)
{
	CString sOrig, sTemp[5];
	int nPos(-1);
	int length(-1);
	int index = 0;

	long _els_id, _ap_id, _cmdID,_ReplyCode;
	char* _execID;

	sOrig = strReply;

	length = sOrig.GetLength();

	while(length > 0)
	{
		nPos = sOrig.Find("|");
		sTemp[index] = sOrig.Left(nPos);
		sOrig = sOrig.Right(length-nPos-1);
		length = sOrig.GetLength();
		index++;
	}

	_els_id = atol(sTemp[0]);
	_ap_id = atol(sTemp[1]);
	_execID = strdup((LPCSTR)sTemp[2]);
	_cmdID = atol(sTemp[3]);
	_ReplyCode = atol(sTemp[4]);

	if (sTemp[0] == GetELS_ID1() || sTemp[0] == GetELS_ID2())
		m_pElsDlg4.UpdateAPResult(_cmdID,_ReplyCode);

	free(_execID);
	return;
}

void CElsAllView::SetIRID(long ir_id)
{
	cur_ir_id = ir_id;
}

long CElsAllView::GetIRID()
{
	return cur_ir_id;
}

// When IP contains the GLIDE control, enable the manual control button.
LRESULT CElsAllView::SetManualControlButtonStatus(WPARAM wParam, LPARAM lParam)
{
	try
	{
		if (wParam == 1 || wParam == 3) // if contains a glide control command
			m_pElsDlg4.SetManualState(TRUE);
		else
			m_pElsDlg4.SetManualState(FALSE);
	}

	catch(...)
	{
		Log.InsertExceptionError(_T("CElsAllView::SetManualControlButtonStatus"), _T("m_pElsDlg4.SetManualState"));
	}
	return 1L;
}

LRESULT CElsAllView::DisablePreIP(WPARAM wParam, LPARAM lParam)
{
	try
	{
		m_pElsDlg4.DisablePreIP();
	}

	catch(...)
	{
		Log.InsertExceptionError(_T("CElsAllView::DisablePreIP"), _T("m_pElsDlg4.DisablePreIP()"));
	}

	return 1L;
}

LRESULT CElsAllView::SetActiveIPID(WPARAM wParam, LPARAM lParam)
{
	long ip_id;
	try
	{
		ip_id = wParam;
		m_pElsDlg4.SetActiveIPID(ip_id);
	}
	catch(...)
	{
		Log.InsertExceptionError(_T("CElsAllView::SetActiveIPID"), _T("m_pElsDlg4.SetActiveIPID"));
	}

	return 1L;
}

LRESULT CElsAllView::SetActiveAPID1(WPARAM wParam, LPARAM lParam)
{
	long ap_id;
	ap_id = wParam;

	try
	{
		m_pElsDlg4.SetAPID1(ap_id);
	}
	catch(...)
	{
		Log.InsertExceptionError(_T("CElsAllView::SetActiveAPID1"), _T("m_pElsDlg4.SetAPID1"));
	}

	return 1L;
}

LRESULT CElsAllView::SetActiveAPID2(WPARAM wParam, LPARAM lParam)
{
	long ap_id;
	ap_id = wParam;

	try
	{
		m_pElsDlg4.SetAPID2(ap_id);
	}
	catch(...)
	{
		Log.InsertExceptionError(_T("CElsAllView::SetActiveAPID2"), _T("m_pElsDlg4.SetAPID2"));
	}
	return 1L;
}

LRESULT CElsAllView::Fill_IP_CONTENT(WPARAM wParam, LPARAM lParam)
{
	long ip_id;
	ip_id = wParam;

	CCM_IP_CONTENT* ptr = reinterpret_cast<CCM_IP_CONTENT*>(lParam) ;

	itransport::IPCmdList _cmd_list;
	_cmd_list = ptr->_cmd_list;

	int nSize = _cmd_list.length();

	CIRHandling::CCM_structIPCmd ip_cmd;

	Log.InsertIPLog(_T(" CElsAllView::Fill_IP_CONTENT"), _T("start"));

	try
	{
		// enable group of buttons,
		// implement, refresh.
		m_pElsDlg4.SetCtlBtnStatus(TRUE);

		for (CORBA::ULong i=0; i<nSize; i++)
		{
			ip_cmd.eqt_ctrl_type = _cmd_list[i].eqt_ctrl_type;
			ip_cmd.cmd_id = _cmd_list[i].cmd_id;
			ip_cmd.sys_id = _cmd_list[i].sys_id;
			ip_cmd.eqt_site_id = _cmd_list[i].eqt_site_id;
			ip_cmd.cmd_parameter_list = _cmd_list[i].cmd_parameter_list;
			ip_cmd.eqt_ope_status = _cmd_list[i].eqt_ope_status;
			ip_cmd.eqt_tagging_status = _cmd_list[i].eqt_tagging_status;
			ip_cmd.eqt_ctrl_type = _cmd_list[i].eqt_ctrl_type;
			ip_cmd.cmd_status = _cmd_list[i].cmd_status;
			ip_cmd.ack   = _cmd_list[i].ack;

			m_pElsDlg4.FillIPContents(ip_id, ip_cmd);
		}

		Log.InsertIPLog(_T(" CElsAllView::Fill_IP_CONTENT"), _T("end"));
	}

	catch(...)
	{
		delete ptr;
		Log.InsertExceptionError(_T("CElsAllView::Fill_IP_CONTENT"), _T("Exception occurred"));
		return 0L;
	}

	delete ptr;
	return 1L;
}

// Fill the AP CONTENT in the IR View
// Version 6.15
// September 2006
// yang xiaobo

LRESULT CElsAllView::Fill_AP_CONTENT(WPARAM wParam, LPARAM lParam)
{
	long ap_id, nAP;
	ap_id = wParam;

	CCM_AP_CONTENT* ptr = reinterpret_cast<CCM_AP_CONTENT*>(lParam) ;

	itransport::APCmdList _cmd_list;

	_cmd_list = ptr->_cmd_list;
	nAP = ptr->nAP ;

	int nSize = _cmd_list.length();

	CIRHandling::CCM_structAPCmd ap_cmd;

	Log.InsertIPLog(_T(" CElsAllView::Fill_AP_CONTENT"), _T("start"));

	try
	{
		// enable group of buttons,
		// implement, refresh.
		Log.InsertIPLog(_T("m_pElsDlg4.SetCtlBtnStatus(TRUE)"), _T("start"));
		m_pElsDlg4.SetCtlBtnStatus(TRUE);
		Log.InsertIPLog(_T("m_pElsDlg4.SetCtlBtnStatus(TRUE)"), _T("end"));

		for (CORBA::ULong i=0; i<nSize; i++)
		{
			ap_cmd.cmd_id = _cmd_list[i].cmd_id;
			ap_cmd.req_id = _cmd_list[i].req_id;

			ap_cmd.nAP    = nAP;

			ap_cmd.sys_id = _cmd_list[i].sys_id;
			ap_cmd.eqt_ctrl_type = _cmd_list[i].eqt_ctrl_type;
			ap_cmd.eqt_site_id = _cmd_list[i].eqt_site_id;
			ap_cmd.cmd_parameter_list = _cmd_list[i].cmd_parameter_list;
			ap_cmd.eqt_ope_status = _cmd_list[i].eqt_ope_status;
			ap_cmd.eqt_tagging_status = _cmd_list[i].eqt_tagging_status;
			ap_cmd.cmd_status = _cmd_list[i].cmd_status;

			m_pElsDlg4.FillAPContents(ap_id, ap_cmd);
		}

		Log.InsertIPLog(_T(" CElsAllView::Fill_AP_CONTENT"), _T("end"));
	}

	catch(...)
	{
		delete ptr;
		Log.InsertExceptionError(_T("CElsAllView::Fill_AP_CONTENT"), _T("Exception occurred"));
		return 0L;
	}

	delete ptr;
	return 1L;
}

// return the current congestion status, whether there is a congestion.
bool CElsAllView::GetCurCongestionStatus()
{
	return bCurCongestionStatus;
}

// a pair set of the set current congestion status.
void CElsAllView::SetCurCongestionStatus(bool bStatus)
{
	bCurCongestionStatus = bStatus;
}

// return the auto fax status
bool CElsAllView::GetAutoFaxStatus()
{
	return bAutoFaxStatus;
}

// a pair set of the set auto fax status.
void CElsAllView::SetAutoFaxStatus(bool bStatus)
{
	bAutoFaxStatus = bStatus;
	m_pElsDlg3.m_CheckAutoFax.SetCheck(bStatus);
	m_pElsDlg3.m_FaxComments.EnableWindow(bStatus);
}

bool CElsAllView::IsIPCtlEnabled()
{
	_bstr_t sIsIPAllowed;
	CConfigFile m_ConfigFile;
	CString m_ParamFile;

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			m_ParamFile.Format(CGlobeVar::CCM_PATH + "Setting.cfg");
			break;
		case FALLBACK_MODE:
			m_ParamFile.Format(CGlobeVar::CCM_PATH + "SettingFB.cfg");
			break;
	}

	if (!m_ConfigFile.SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Config File to " + m_ParamFile;
		Dlg.DoModal();
		return false;
	}

	if (!m_ConfigFile.GetTagValue("[Allow IP]", sIsIPAllowed))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [Allow IP] field, please check the " + m_ParamFile + " file.";
		Dlg.DoModal();
		return false;
	}

	CString sIPAllow = (char*) sIsIPAllowed;
	if (sIPAllow.CompareNoCase("Yes") == 0 )
		return true;
	else
		return false;
}

void CElsAllView::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	switch(eElsType)
	{
		case ELS_Tunnel_Accident:
		case ELS_Accident:
		case ELS_EA_Accident:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/accident.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_Diversion:
		case ELS_Diversion:
		case ELS_EA_Diversion:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/diversion.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_Miscellaneous:
		case ELS_Miscellaneous:
		case ELS_EA_Miscellaneous:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Miscellaneous.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;
			break;

		case ELS_Tunnel_Obstacles:
		case ELS_Obstacles:
		case ELS_EA_Obstacles:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Obstacle.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_RoadBlock:
		case ELS_RoadBlock:
		case ELS_EA_RoadBlock:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Road block.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_Roadworks:
		case ELS_Roadworks:
		case ELS_EA_Roadworks:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/roadworks.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_SlowTraffic:
		case ELS_SlowTraffic:
		case ELS_EA_SlowTraffic:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Slow Traffic.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_UnattendedVeh:
		case ELS_UnattendedVeh:
		case ELS_EA_UnattendedVeh:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Unattended vehicle.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;
			break;

		case ELS_Tunnel_VehBreakdown:
		case ELS_VehBreakdown:
		case ELS_EA_VehBreakdown:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Vehicle breakdown.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Tunnel_Weather:
		case ELS_Weather:
		case ELS_EA_Weather:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Expressway/Weather.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_Accident:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/accident.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;
			break;

		case ELS_Art_Diversion:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/diversion.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_Miscellaneous:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Miscellaneous.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;
		case ELS_Art_Obstacles:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Obstacle.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_RoadBlock:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Road block.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_Roadworks:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/roadworks.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_SlowTraffic:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Slow Traffic.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_UnattendedVeh:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Unattended vehicle.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_VehBreakdown:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Vehicle breakdown.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;

		case ELS_Art_Weather:
			hwnd =
				HtmlHelp(::GetDesktopWindow(),
						CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/Events/IR/Arterial Rd/Weather.htm",
						HH_DISPLAY_TOPIC,
						NULL) ;

			break;
	}
}

void CElsAllView::OnHelpFinder()
{
	OnHelp();
}

void CElsAllView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	/* ver 6.33 - IR Printing */
	int partner_size = m_pElsDlg2.TablePartnerData.GetSize();
	int tow_size = m_pElsDlg2.TableTowData.GetSize();

	/******************ver 6.34 *************************/

	int nSize = m_pElsDlg4.m_ActionPlanList.GetItemCount();
	int n_pages;

	if(tow_size <= 1)
		n_pages =3;
	else if (tow_size ==2 && partner_size <=1)
		n_pages =3;
	else if (tow_size ==2 && partner_size > 1)
		n_pages =4;
	else if (tow_size ==3)
		n_pages =4;
	else
		n_pages =5;

	if(nSize>48 && nSize<96 )
		n_pages ++;
	else if(nSize >=96 && nSize<144)
		n_pages = n_pages + 2;
	else if(nSize >=144 && nSize<192)
		n_pages = n_pages + 3;
	/* ver 6.36 IR print*/
	else if (nSize >=192 && nSize<240)
		n_pages = n_pages + 4;
	else if(nSize >=240 && nSize<288)
		n_pages = n_pages + 5;
	else if(nSize >=288 && nSize<336)
		n_pages = n_pages + 6;
	else if(nSize >=336)
		n_pages = n_pages + 7;
	///////////////////////

	pInfo->SetMaxPage(n_pages);
	//pInfo->SetMaxPage(5);

	/******************end *************************/

	pInfo->SetMinPage(1);
	pInfo->m_bContinuePrinting = TRUE;
	/****************************/

	CFormView::OnBeginPrinting(pDC, pInfo);
}

void CElsAllView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
{
	int nCurPage = pInfo->m_nCurPage;

	if(nCurPage == 1){
		CreateContent(pDC);
	}

	int partner_size = m_pElsDlg2.TablePartnerData.GetSize();
	int tow_size = m_pElsDlg2.TableTowData.GetSize();

	if(tow_size <= 1)
	{
		if(nCurPage == 2)
		{
			CreateContent_Tow(pDC);
		}
		if(nCurPage == 3)
		{
			CreateContent_Event(pDC);
		}
		if(nCurPage == 4)
		{
			CreateContent_Event_Ext(pDC);
		}
		if(nCurPage == 5)
		{
			CreateContent_Event_Ext_2(pDC);
		}
		if(nCurPage == 6)
		{
			CreateContent_Event_Ext_3(pDC);
		}
		/* ver 6.36 IR Printing*/
		if(nCurPage == 7)
		{
			CreateContent_Event_Ext_4(pDC);
		}
		if(nCurPage == 8)
		{
			CreateContent_Event_Ext_5(pDC);
		}
		if(nCurPage == 9)
		{
			CreateContent_Event_Ext_6(pDC);
		}
		if(nCurPage == 10)
		{
			CreateContent_Event_Ext_7(pDC);
		}
	}
	else if (tow_size ==2 && partner_size <=1)
	{
		if(nCurPage == 2)
		{
			CreateContent_Tow(pDC);
		}
		if(nCurPage == 3)
		{
			CreateContent_Event(pDC);
		}
		if(nCurPage == 4)
		{
			CreateContent_Event_Ext(pDC);
		}
		if(nCurPage == 5)
		{
			CreateContent_Event_Ext_2(pDC);
		}
		if(nCurPage == 6)
		{
			CreateContent_Event_Ext_3(pDC);
		}

		if(nCurPage == 7)
		{
			CreateContent_Event_Ext_4(pDC);
		}
		if(nCurPage == 8)
		{
			CreateContent_Event_Ext_5(pDC);
		}
		if(nCurPage == 9)
		{
			CreateContent_Event_Ext_6(pDC);
		}
		if(nCurPage == 10)
		{
			CreateContent_Event_Ext_7(pDC);
		}
	}
	else if (tow_size ==2 && partner_size > 1)
	{
		if(nCurPage == 2)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreatePartnerContent(pDC, YCoor);
		}

		if(nCurPage == 3)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreateTowContent(pDC, YCoor);
		}

		if(nCurPage == 4)
		{
			CreateContent_Event(pDC);
		}
		if(nCurPage == 5)
		{
			CreateContent_Event_Ext(pDC);
		}
		if(nCurPage == 6)
		{
			CreateContent_Event_Ext_2(pDC);
		}
		if(nCurPage == 7)
		{
			CreateContent_Event_Ext_3(pDC);
		}

		if(nCurPage == 8)
		{
			CreateContent_Event_Ext_4(pDC);
		}
		if(nCurPage == 9)
		{
			CreateContent_Event_Ext_5(pDC);
		}
		if(nCurPage == 10)
		{
			CreateContent_Event_Ext_6(pDC);
		}
		if(nCurPage == 11)
		{
			CreateContent_Event_Ext_7(pDC);
		}
	}
	else if (tow_size ==3)
	{
		if(nCurPage == 2)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreatePartnerContent(pDC, YCoor);
		}

		if(nCurPage == 3)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreateTowContent(pDC, YCoor);
		}

		if(nCurPage == 4)
		{
			CreateContent_Event(pDC);
		}
		if(nCurPage == 5)
		{
			CreateContent_Event_Ext(pDC);
		}
		if(nCurPage == 6)
		{
			CreateContent_Event_Ext_2(pDC);
		}
		if(nCurPage == 7)
		{
			CreateContent_Event_Ext_3(pDC);
		}

		if(nCurPage == 8)
		{
			CreateContent_Event_Ext_4(pDC);
		}
		if(nCurPage == 9)
		{
			CreateContent_Event_Ext_5(pDC);
		}
		if(nCurPage == 10)
		{
			CreateContent_Event_Ext_6(pDC);
		}
		if(nCurPage == 11)
		{
			CreateContent_Event_Ext_7(pDC);
		}
	}
	else
	{
		if(nCurPage == 2)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreatePartnerContent(pDC, YCoor);
		}

		if(nCurPage == 3)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreateTowContent(pDC, YCoor);
		}

		if(nCurPage == 4)
		{
			int YCoor = CreateContentHeader(pDC);
			m_pElsDlg2.CreateTowContent_Ext(pDC, YCoor);
		}

		if(nCurPage == 5)
		{
			CreateContent_Event(pDC);
		}
		if(nCurPage == 6)
		{
			CreateContent_Event_Ext(pDC);
		}
		if(nCurPage == 7)
		{
			CreateContent_Event_Ext_2(pDC);
		}
		if(nCurPage == 8)
		{
			CreateContent_Event_Ext_3(pDC);
		}

		/* ver 6.36 IR Printing*/
		if(nCurPage == 9)
		{
			CreateContent_Event_Ext_4(pDC);
		}
		if(nCurPage == 10)
		{
			CreateContent_Event_Ext_5(pDC);
		}
		if(nCurPage == 11)
		{
			CreateContent_Event_Ext_6(pDC);
		}
		if(nCurPage == 12)
		{
			CreateContent_Event_Ext_7(pDC);
		}
	}

	UpdateData(TRUE);
	pDC->RestoreDC(-1) ;
}

BOOL CElsAllView::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CFormView::DoPreparePrinting(pInfo);
}

void CElsAllView::StartPrint()
{
	try
	{
		CFormView::OnFilePrint();
	}

	catch(...)
	{
		throw;
	}
}

void CElsAllView::StartPrintPreview()
{
	try
	{
		UpdateData(true);
		CFormView::OnFilePrintPreview();
	}

	catch(...)
	{
		throw;
	}
}

void CElsAllView::OnPrintActiveWindow()
{
	CWnd *hWnd = GetActiveWindow();
	CPrntScreen * ScrCap;
	ScrCap = new CPrntScreen("Impossible to print!", "Error!");
	ScrCap->DoPrntScreen(1, 1, true, hWnd);
	delete ScrCap;
	ScrCap = NULL;
}

void CElsAllView::PrintWindow()
{
	CPrntScreen * ScrCap;
	ScrCap = new CPrntScreen("Impossible to print!", "Error!");
	ScrCap->DoPrntScreen(0, 1, true, NULL);
	delete ScrCap;
	ScrCap = NULL;
}

CString CElsAllView::GetIRTitle(int elsType)
{
	CString title ;
	if (CIRHandling::IsIrEA(elsType))
		title = sElsTypeTitle[elsType];
	else
		title = _T("");
	return title;
}

int CElsAllView::ExpresswayPrintView(CDC *pDC, int YCoor)
{
	pDC->TextOut( XSTART, YCoor, "IR ID" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
			m_ElsExpressBaseDlg.GetCurrentIR_ID() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "ITS IR ID 1" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
			m_ElsExpressBaseDlg.GetCurrentELS_ID() );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "ITS IR ID 2");
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
			m_ElsExpressBaseDlg.GetELS_ID2() );

	YCoor -=NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Simulated");
	if(m_ElsExpressBaseDlg.stIrRec.simulated)
		pDC->TextOut( XEVENT1COL, YCoor, ": YES");
	else
		pDC->TextOut( XEVENT1COL, YCoor, ": NO");

	YCoor -=NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Important");
	if(m_ElsExpressBaseDlg.stIrRec.important)
		pDC->TextOut( XEVENT1COL, YCoor, ": YES");
	else
		pDC->TextOut( XEVENT1COL, YCoor, ": NO");

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "State" );
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			m_ElsExpressBaseDlg.GetCurrentIRStatus());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Start Time");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetStartTime());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "End Time");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetEndTime());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Road Name");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			m_ElsExpressBaseDlg.stIrRec.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Location Type");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetLocationType());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Direction");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetDirection());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Start Point (km)");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetStartPoint());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "End Point (km)");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetEndPoint());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Lane Blockage");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetLaneBlockage());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Image Captured");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetImageCaptured());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Source");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetSource());

	/*ver 6.36 IR Printing related IR*/
	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Related IR");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetIRLinkID());
	/////////////////////////////////////

	return YCoor;
}

int CElsAllView::ArteriaPrintView(CDC *pDC, int YCoor){
	pDC->TextOut( XSTART, YCoor, "IR ID" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +
			m_ElsArterialBaseDlg.GetCurrentIR_ID() );

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Simulated");
	if(m_ElsArterialBaseDlg.stIrRec.simulated)
		pDC->TextOut(XEVENT1COL, YCoor, ": YES" );
	else
		pDC->TextOut(XEVENT1COL, YCoor, ": NO" );

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "State");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			m_ElsArterialBaseDlg.GetCurrentIRStatus());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Start Time");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetStartTime());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "End Time");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetEndTime());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Location Type");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetLocationType() );

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Up Node Distance");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetUpNodeDistance());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Road Name");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			m_ElsArterialBaseDlg.stIrRec.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Up Site ID");
	pDC->TextOut(XEVENT1COL , YCoor, ": " +
			GetUpSiteID());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Down Site");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetDownSite());

	/*ver 6.34 - IR printing : arterial road down and up desc print preview properly*/
	CIWApp *pIWApp = (CIWApp *) AfxGetApp();

	CString sUpDesc = GetUpNode();
	CString sDnDesc = GetDownNode();

	CStringArray array_up;
	CStringArray array_dn;

	pIWApp->pIRHandling->GetSplitStrArray(array_up,sUpDesc,"/");
	pIWApp->pIRHandling->GetSplitStrArray(array_dn,sDnDesc,"/");

	if(array_up.GetSize() == 3)
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Up Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + array_up[0] + "/" + array_up[1] + "/");

		YCoor -= NEXTLINE;
		pDC->TextOut(XEVENT1COL, YCoor, "  "  + array_up[2]);
	}
	else if(array_up.GetSize() == 4)
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Up Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + array_up[0] + "/" + array_up[1] + "/");

		YCoor -= NEXTLINE;
		pDC->TextOut(XEVENT1COL, YCoor, "  "  + array_up[2] + "/" + array_up[3]);
	}
	else
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Up Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + sUpDesc);
	}

	/*
	   YCoor -= NEXTLINE;
	   pDC->TextOut(XSTART, YCoor, "Up Node");
	   pDC->TextOut(XEVENT1COL, YCoor, ": " +
	   GetUpNode());

*/

	if(array_dn.GetSize() == 3)
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Down Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + array_dn[0] + "/" + array_dn[1] + "/");

		YCoor -= NEXTLINE;
		pDC->TextOut(XEVENT1COL, YCoor, "  "  + array_dn[2]);
	}
	else if(array_dn.GetSize() == 4)
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Down Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + array_dn[0] + "/" + array_dn[1] + "/");

		YCoor -= NEXTLINE;
		pDC->TextOut(XEVENT1COL, YCoor, "  "  + array_dn[2] + "/" + array_dn[3]);
	}
	else
	{
		YCoor -= NEXTLINE;
		pDC->TextOut(XSTART, YCoor, "Down Node");
		pDC->TextOut(XEVENT1COL, YCoor, ": " + sDnDesc);
	}

	//YCoor -= NEXTLINE;
	//pDC->TextOut(XSTART, YCoor, "Down Node");
	//pDC->TextOut(XEVENT1COL, YCoor, ": " +
	//	         GetDownNode());

	/************************************************************/

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Lane Blockage");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetLaneBlockage());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Image Captured");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetImageCaptured());

	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Source");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetSource());

	/*ver 6.36 IR Printing related IR*/
	YCoor -= NEXTLINE;
	pDC->TextOut(XSTART, YCoor, "Related IR");
	pDC->TextOut(XEVENT1COL, YCoor, ": " +
			GetIRLinkID());
	/////////////////////////////////////

	return YCoor;
}

CString CElsAllView::GetStartTime()
{
	CString startTime;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_START_TIME)->GetWindowText(startTime);
	}
	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_START_TIME)->GetWindowText(startTime);
	}

	return startTime;
}

CString CElsAllView::GetEndTime()
{
	CString endTime;
	if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_END_TIME)->GetWindowText(endTime);
	}
	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_END_TIME)->GetWindowText(endTime);
	}

	return endTime;
}

CString CElsAllView::GetLocationType(){
	CString locationType;
	CString locationDetail;

	if (IsExpresswayIR() || IsTunnelIR()|| IsEAIR() || IsJunctionIR())
	{
		m_ElsExpressBaseDlg.GetDlgItem(IDC_LOCATION_CODE)->GetWindowText(locationType);
		m_ElsExpressBaseDlg.GetDlgItem(IDC_LOCATION_DETAIL)->GetWindowText(locationDetail);
		locationType = locationType + " " + locationDetail;
	}
	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_LOCATION_CODE)->GetWindowText(locationType);
	}

	return locationType;
}

CString CElsAllView::GetUpNodeDistance(){
	CString upNodeDistance;

	m_ElsArterialBaseDlg.GetDlgItem(IDC_UP_NODE_DISTANCE)->GetWindowText(upNodeDistance);

	return upNodeDistance;
}

CString CElsAllView::GetUpSiteID(){
	CString upSiteID;
	m_ElsArterialBaseDlg.GetDlgItem(IDC_UP_SITE_ID)->GetWindowText(upSiteID);

	return upSiteID;
}

CString CElsAllView::GetDownSite(){
	CString downSite;
	m_ElsArterialBaseDlg.GetDlgItem(IDC_DOWN_SITE_ID)->GetWindowText(downSite);
	return downSite;
}

CString CElsAllView::GetUpNode(){
	CString upNode;
	m_ElsArterialBaseDlg.GetDlgItem(IDC_UP_NODE_DESC)->GetWindowText(upNode);
	return upNode;
}

CString CElsAllView::GetDownNode(){
	CString downNode;
	m_ElsArterialBaseDlg.GetDlgItem(IDC_DOWN_NODE_DESC)->GetWindowText(downNode);
	return downNode;
}

CString CElsAllView::GetDirection(){
	CString direction;
	m_ElsExpressBaseDlg.GetDlgItem(IDC_DIRECTION)->GetWindowText(direction);
	return direction;
}

CString CElsAllView::GetStartPoint(){
	CString startPoint;
	m_ElsExpressBaseDlg.GetDlgItem(IDC_START_POINT)->GetWindowText(startPoint);
	return startPoint;
}

CString CElsAllView::GetEndPoint(){
	CString endPoint;
	m_ElsExpressBaseDlg.GetDlgItem(IDC_END_POINT)->GetWindowText(endPoint);
	return endPoint;
}

CString CElsAllView::GetLaneBlockage(){
	CString blockage, temp;
	blockage = "";
	CString LaneBlk[] = { "SH", "LS1", "LS2", "RS1", "RS2", "6", "5", "4", "3", "2", "1" };
	if (IsExpresswayIR() || IsEAIR() || IsJunctionIR())
		//temp.Format(_T("%s"), m_ElsExpressBaseDlg.stIrRec.LaneBlockage);
		temp.Format(_T("%s"), m_ElsExpressBaseDlg.GetLaneBlockage()); /*ver 6.31 -> to append lane blockage*/
	else if (IsArterialIR())
		//temp.Format(_T("%s"), m_ElsArterialBaseDlg.stIrRec.LaneBlockage);
		temp.Format(_T("%s"), m_ElsArterialBaseDlg.GetLaneBlockage()); /*ver 6.31 -> to append lane blockage*/

	if(temp!="")
	{
		char cLane;
		for(int i=0; i<11; i++)
		{
			cLane = temp.GetAt(i);
			if(cLane == '2' ||cLane =='3' || cLane=='4')
				blockage +=LaneBlk[i]+ ",";
		}
		temp=blockage.Left(blockage.GetLength()-1);
	}

	return temp;
}

CString CElsAllView::GetImageCaptured(){
	CString imageCaptured;
	if (IsExpresswayIR()|| IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_IMAGE)->GetWindowText(imageCaptured);
	}

	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_IMAGE)->GetWindowText(imageCaptured);
	}

	return imageCaptured;
}

CString CElsAllView::GetSource(){
	CString source;
	if (IsExpresswayIR()|| IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_CBO_SOURCE)->GetWindowText(source);
	}

	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_CBO_SOURCE)->GetWindowText(source);
	}

	if(source == "Others"){
		if (IsExpresswayIR() || IsTunnelIR()|| IsEAIR() || IsJunctionIR()) {
			m_ElsExpressBaseDlg.GetDlgItem(IDC_SOURCE_OTHERS)->GetWindowText(source);
		}

		else if (IsArterialIR()) {
			m_ElsArterialBaseDlg.GetDlgItem(IDC_SOURCE_OTHERS)->GetWindowText(source);
		}
	}

	return source;
}

/*ver 6.36 - IR printing IR link ID*/
CString CElsAllView::GetIRLinkID(){
	CString linkID;
	if (IsExpresswayIR()|| IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_RELATED_ELS)->GetWindowText(linkID);
	}

	else if (IsArterialIR()) {
		m_ElsArterialBaseDlg.GetDlgItem(IDC_RELATED_ELS)->GetWindowText(linkID);
	}

	return linkID;
}

BOOL CElsAllView::CreateContent(CDC *pDC)
{
	/* ver 6.33 - IR Printing */
	try
	{
		int YCoor = CreateContentHeader(pDC);

		if(IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR())
			YCoor = ExpresswayPrintView(pDC, YCoor);
		else if (IsArterialIR())
			YCoor = ArteriaPrintView(pDC, YCoor);

		YCoor = CreateSubContent(pDC, YCoor);
		//create content based on the second tab response
		if(IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsArterialIR())
			m_pElsDlg3.CreateContent(pDC, YCoor);
		if (IsJunctionIR())
			m_pElsJunctionDlg3.CreateContent(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.33 - IR Printing */
BOOL CElsAllView::CreateContent_Tow(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC); // ver 6.33 - IR Print
		//create content based on the second tab response

		m_pElsDlg2.CreateContent(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.33 - IR Printing */
BOOL CElsAllView::CreateContent_Event(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC); // ver 6.33 - IR Print
		//create content based on the tab response
		m_pElsDlg4.CreateContent(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.33 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC); // ver 6.33 - IR Print
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.34 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_2(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC); // ver 6.33 - IR Print
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_2(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.34 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_3(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC); // ver 6.33 - IR Print
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_3(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.36 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_4(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC);
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_4(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.36 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_5(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC);
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_5(pDC, YCoor);
	}

	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.36 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_6(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC);
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_6(pDC, YCoor);
	}
	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.36 - IR Printing */
BOOL CElsAllView::CreateContent_Event_Ext_7(CDC *pDC)
{
	try
	{
		int YCoor = CreateContentHeader(pDC);
		//create content based on the tab response
		m_pElsDlg4.CreateContent_Ext_7(pDC, YCoor);
	}
	catch(...)
	{
		throw;
	}

	return TRUE;
}

/* ver 6.33 - IR Printing */
int CElsAllView::CreateContentHeader(CDC *pDC)
{
	try {
		// Row position indication
		int YCoor = 0;
		CString str;

		//m_ElsArterialBaseDlg.stIrRec.DN_SITE_ID

		// Parameter for displaying bitmap
		CString LTALogo = "LTALogo.bmp";
		CBitmap bmpLTALogoFile;
		BITMAP  bi;
		int sizeX = 500;
		int sizeY = 100;

		// For restricting the message display
		//RECT rc;

		// Create new pens
		CPen* IRPen = new CPen(PS_SOLID, 5, RGB(0, 0, 0));

		// IR Information Font
		CFont IRFont;
		LOGFONT lf;
		memset(&lf, 0, sizeof(LOGFONT));
		lf.lfHeight = 60;
		lf.lfWeight = FW_BOLD;
		strcpy(lf.lfFaceName, "Arial");
		VERIFY(IRFont.CreateFontIndirect(&lf));

		// ITSC Address Font
		CFont ITSCAddrFont;
		LOGFONT lf0;
		memset(&lf0, 0, sizeof(LOGFONT));
		lf0.lfHeight = 35;
		strcpy(lf0.lfFaceName, "Arial");
		VERIFY(ITSCAddrFont.CreateFontIndirect(&lf0));

		// Label Font
		CFont LabelFont;
		LOGFONT lf1;
		memset(&lf1, 0, sizeof(LOGFONT));
		lf1.lfHeight = 40;
		lf1.lfWeight = FW_BOLD;
		strcpy(lf1.lfFaceName, "Arial");
		VERIFY(LabelFont.CreateFontIndirect(&lf1));

		// Normal Font
		CFont NormalFont;
		LOGFONT lf2;
		memset(&lf2, 0, sizeof(LOGFONT));
		lf2.lfHeight = 40;
		strcpy(lf2.lfFaceName, "Arial");
		VERIFY(NormalFont.CreateFontIndirect(&lf2));

		// Backup DC variables
		CPen* OldPen;
		CFont* OldFont;
		CBitmap *pOldbmp;

		// Set device Mapping mode
		pDC->SetMapMode(MM_LOMETRIC);
		pDC->SetViewportOrg(0,0);

		/*---------------------------------------------------------------------------------*/
		/* IR Information																	   */
		/*---------------------------------------------------------------------------------*/
		// Backup old object and Select header Pen
		OldPen  = pDC->SelectObject(IRPen);
		OldFont = pDC->SelectObject(&IRFont);

		pDC->TextOut( XSTART, YSTART, GetIRTitle(eElsType));

		/*---------------------------------------------------------------------------------*/
		/* Load Bitmap																	   */
		/*---------------------------------------------------------------------------------*/
		HBITMAP hBmp = (HBITMAP)::LoadImage(NULL,LTALogo, IMAGE_BITMAP,0,0,
				LR_LOADFROMFILE|LR_CREATEDIBSECTION);

		if (hBmp != NULL) // if load the Logo File successfully.
		{
			bmpLTALogoFile.Attach(hBmp);

			CDC bmDC;
			bmDC.CreateCompatibleDC(pDC);

			// Restore back old bitmap object
			pOldbmp = bmDC.SelectObject(&bmpLTALogoFile);

			// Get bitmap information
			bmpLTALogoFile.GetBitmap(&bi);

			pDC->StretchBlt((XEND-sizeX),YSTART+50, sizeX, -sizeY, &bmDC,
					0, 0, (bi.bmWidth), (bi.bmHeight), SRCCOPY);

			// Restore back old bitmap object
			bmDC.SelectObject(pOldbmp);
		}

		/*---------------------------------------------------------------------------------*/
		/* ITSC Address																	   */
		/*---------------------------------------------------------------------------------*/
		// Line Separator
		pDC->MoveTo(XSTART, YSTART-NEXTLINE-8);
		pDC->LineTo(XEND, YSTART-NEXTLINE-8);

		// Restore Original Pen
		pDC->SelectObject(OldPen);

		// Select new font
		pDC->SelectObject(&ITSCAddrFont);
		/*ver 6.36 - new LTA contact num*/
		pDC->TextOut( XSTART, YSTART-NEXTLINE-10, "181 River Valley Road, ITS Centre, #02-00, Singapore 179034. Tel:(65) 6332 6945");

		// Restore Normal font
		pDC->SelectObject(&NormalFont);

		YCoor = YSTART-(3*NEXTLINE);;
		return YCoor;
	}
	catch(...)
	{
		throw;
	}
}

int CElsAllView::CreateSubContent(CDC *pDC, int YCoor){
	switch(eElsType){
		case ELS_Accident:
		case ELS_EA_Accident:
		case ELS_Tunnel_Accident:
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Accident.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Accident:
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Accident.CreateContent(pDC, YCoor);
			break;

		case ELS_Roadworks:
		case ELS_EA_Roadworks:
		case ELS_Tunnel_Roadworks :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Roadworks.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Roadworks :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Roadworks.CreateContent(pDC, YCoor);
			break;

		case ELS_UnattendedVeh:
		case ELS_EA_UnattendedVeh:
		case ELS_Tunnel_UnattendedVeh :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1UnattendVeh.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_UnattendedVeh :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1UnattendVeh.CreateContent(pDC, YCoor);
			break;

		case ELS_VehBreakdown:
		case ELS_EA_VehBreakdown:
		case ELS_Tunnel_VehBreakdown :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1VehBreakdown.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_VehBreakdown :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1VehBreakdown.CreateContent(pDC, YCoor);
			break;

		case ELS_Obstacles:
		case ELS_EA_Obstacles:
		case ELS_Tunnel_Obstacles :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Obstacle.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Obstacles :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Obstacle.CreateContent(pDC, YCoor);
			break;

		case ELS_RoadBlock:
		case ELS_EA_RoadBlock:
		case ELS_Tunnel_RoadBlock :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Roadblock.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_RoadBlock :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Roadblock.CreateContent(pDC, YCoor);
			break;

		case ELS_Diversion:
		case ELS_EA_Diversion:
		case ELS_Tunnel_Diversion :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Diversion.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Diversion :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Diversion.CreateContent(pDC, YCoor);
			break;

		case ELS_Miscellaneous:
		case ELS_EA_Miscellaneous:
		case ELS_Tunnel_Miscellaneous :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Miscellance.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Miscellaneous :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1Miscellance.CreateContent(pDC, YCoor);
			break;

		case ELS_SlowTraffic :
		case ELS_EA_SlowTraffic :
		case ELS_Tunnel_SlowTraffic :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1SlowTraffic.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_SlowTraffic :
			YCoor = m_ElsArterialBaseDlg.m_pElsDlg1SlowTraffic.CreateContent(pDC, YCoor);
			break;

		case ELS_Weather :
		case ELS_EA_Weather :
		case ELS_Tunnel_Weather :
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Weather.CreateContent(pDC, YCoor);
			break;

		case ELS_Art_Weather:
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Weather.CreateContent(pDC, YCoor);
			break;

			//////////////////////// ver 6.31 - KPE IR  content///////////////////////////////
		case ELS_Fire:
		case ELS_Tunnel_Fire:
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1Fire.CreateContent(pDC, YCoor);
			break;

		case ELS_ReverseFlow:
		case ELS_Tunnel_ReverseFlow:
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1ReverseFlow.CreateContent(pDC, YCoor);
			break;

		case ELS_PlantFailure:
		case ELS_Tunnel_PlantFailure:
			YCoor = m_ElsExpressBaseDlg.m_pElsDlg1PlantFailure.CreateContent(pDC, YCoor);
			break;

		default:
			break;
	}

	return YCoor;
}

void CElsAllView::OnPrepareDC(CDC* pDC, CPrintInfo* pInfo)
{
	CFormView::OnPrepareDC(pDC, pInfo);
}

void CElsAllView::SetTowFlag()
{
	if (CIRHandling::IsIrAccident(eElsType)
			|| CIRHandling::IsIrUnattendedVeh(eElsType)
			|| CIRHandling::IsIrVehBreakdown(eElsType)
			|| CIRHandling::IsIrObstacles(eElsType)
			|| CIRHandling::IsIrRoadworks(eElsType)
			|| CIRHandling::IsIrMiscellaneous(eElsType))
	{
		m_pElsDlg2.bTowAvailable = true;
	}

	else
	{
		m_pElsDlg2.bTowAvailable = false;
	}
}

void CElsAllView::SetTimeRemoveToShoulderFlag()
{
	if (CIRHandling::IsIrAccident(eElsType)
			|| CIRHandling::IsIrUnattendedVeh(eElsType)
			|| CIRHandling::IsIrVehBreakdown(eElsType)
			|| CIRHandling::IsIrObstacles(eElsType) )
	{
		m_pElsDlg3.bTimeRemoval  = true;
	}

	else
	{
		m_pElsDlg3.bTimeRemoval  = false;
	}
}

void CElsAllView::UpdateIPAction(){
	m_pElsDlg4.UpdateAction();
}

CString CElsAllView::GetAutoFaxRecipient()
{
	_bstr_t sRecipient;
	CConfigFile m_ConfigFile;
	CString m_ParamFile;
	CString sRet;

	sRecipient="";
	sRet ="";

	switch(pApp->nCurrentWorkMode)
	{
		case PLATFORM_MODE:
			m_ParamFile.Format(CGlobeVar::CCM_PATH + "Setting.cfg");
			break;
		case FALLBACK_MODE:
			m_ParamFile.Format(CGlobeVar::CCM_PATH + "SettingFB.cfg");//,sIWPath);
			break;
	}

	if (!m_ConfigFile.SetConfigFile(m_ParamFile))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Set Setting.cfg Config File";
		Dlg.DoModal();
		return sRet;
	}

	if (!m_ConfigFile.GetTagValue("[IR Auto Fax Recipient]", sRecipient))
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Cannot Get [IR Auto Fax Recipient] field,please check the Setting.cfg file.";
		Dlg.DoModal();
		return sRet;
	}

	sRet = (char*) sRecipient;
	return sRet;
}

/*ver 6.31 -> update GUI to allow user to print IR details from IR window*/
void CElsAllView::OnIrPrintPreview()
{
	CString sIR_ID;
	int nIR_ID;

	if(IsArterialIR()){
		m_ElsArterialBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}
	else if (IsExpresswayIR() || IsTunnelIR() || IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}

	nIR_ID = atoi(sIR_ID);
	if(nIR_ID > 0){
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

		CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
		CView *currentView = mdiChildWnd->GetActiveView();
		((CElsAllView *)currentView)->StartPrintPreview();
	}
	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please fill in IR information!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
}

/*ver 6.31 -> update GUI to allow user to print IR details from IR window*/
void CElsAllView::OnIrPrint()
{
	CString sIR_ID;
	int nIR_ID;

	if(IsArterialIR()){
		m_ElsArterialBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}
	else if (IsExpresswayIR() || IsTunnelIR()|| IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}

	nIR_ID = atoi(sIR_ID);
	if(nIR_ID > 0){
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

		CMDIChildWnd *mdiChildWnd = pFrame->MDIGetActive(NULL);
		CView *currentView = mdiChildWnd->GetActiveView();
		((CElsAllView *)currentView)->StartPrint();
	}
	else
	{
		IWErrorMsgDlg Dlg;
		Dlg.m_sMsg = "Please fill in IR information!";
		Dlg.nType = 1;
		Dlg.DoModal();
		return;
	}
}

BOOL CElsAllView::IsExpresswayIR()
{
	return CIRHandling::IsIrExpressway(eElsType);
}

BOOL CElsAllView::IsArterialIR()
{
	return CIRHandling::IsIrArterial(eElsType);
}

BOOL CElsAllView::IsEAIR()
{
	return CIRHandling::IsIrEA(eElsType);
}

BOOL CElsAllView::IsTunnelIR()
{
	return CIRHandling::IsIrTunnel(eElsType);
}

BOOL CElsAllView::IsJunctionIR()
{
	return CIRHandling::IsIrJunction(eElsType);
}

void CElsAllView::SetIrType(int elsType, CIRDataBase* ir)
{
	switch (elsType) {
		case ELS_Accident:
		case ELS_Art_Accident:
		case ELS_Tunnel_Accident:
		case ELS_EA_Accident:
		case ELS_Junction_Accident:
			ir->TYPE = TYPE_Accident;
			break;
		case ELS_Roadworks:
		case ELS_Art_Roadworks:
		case ELS_Tunnel_Roadworks:
		case ELS_EA_Roadworks:
		case ELS_Junction_Roadworks:
			ir->TYPE = TYPE_RoadWork;
			break;
		case ELS_UnattendedVeh:
		case ELS_Art_UnattendedVeh:
		case ELS_Tunnel_UnattendedVeh:
		case ELS_EA_UnattendedVeh:
		case ELS_Junction_UnattendedVeh:
			ir->TYPE = TYPE_UnattendedVehicle;
			break;
		case ELS_VehBreakdown:
		case ELS_Art_VehBreakdown:
		case ELS_Tunnel_VehBreakdown:
		case ELS_EA_VehBreakdown:
		case ELS_Junction_VehBreakdown:
			ir->TYPE = TYPE_VehicleBreakdown;
			break;
		case ELS_Obstacles:
		case ELS_Art_Obstacles:
		case ELS_Tunnel_Obstacles:
		case ELS_EA_Obstacles:
		case ELS_Junction_Obstacles:
			ir->TYPE = TYPE_Obstacle;
			break;
		case ELS_RoadBlock:
		case ELS_Art_RoadBlock:
		case ELS_Tunnel_RoadBlock:
		case ELS_EA_RoadBlock:
		case ELS_Junction_RoadBlock:
			ir->TYPE = TYPE_RoadBlock;
			break;
		case ELS_Diversion:
		case ELS_Art_Diversion:
		case ELS_Tunnel_Diversion:
		case ELS_EA_Diversion:
		case ELS_Junction_Diversion:
			ir->TYPE = TYPE_Diversion;
			break;
		case ELS_Miscellaneous:
		case ELS_Art_Miscellaneous:
		case ELS_Tunnel_Miscellaneous:
		case ELS_EA_Miscellaneous:
		case ELS_Junction_Miscellaneous:
			ir->TYPE = TYPE_Miscellaneous;
			break;
		case ELS_SlowTraffic:
		case ELS_Art_SlowTraffic:
		case ELS_Tunnel_SlowTraffic:
		case ELS_EA_SlowTraffic:
		case ELS_Junction_SlowTraffic:
			ir->TYPE = TYPE_SlowTraffic;
			break;
		case ELS_Weather:
		case ELS_Art_Weather:
		case ELS_Tunnel_Weather:
		case ELS_EA_Weather:
		case ELS_Junction_Weather:
			ir->TYPE = TYPE_Weather;
			break;

		case ELS_Fire:
		case ELS_Tunnel_Fire:
			ir->TYPE = TYPE_Fire;
			break;
		case ELS_PlantFailure:
		case ELS_Tunnel_PlantFailure:
			ir->TYPE = TYPE_PlantFailure;
			break;
		case ELS_ReverseFlow:
		case ELS_Tunnel_ReverseFlow:
			ir->TYPE = TYPE_ReverseFlow;
			break;
		default:
			break;
	}
}

CIRDataBase* CElsAllView::GetIrFromType(int elsType)
{
	switch (elsType) {
		case ELS_Accident:
		case ELS_Art_Accident:
		case ELS_Tunnel_Accident:
		case ELS_EA_Accident:
		case ELS_Junction_Accident:
			return &cIrDataAccident;
			break;
		case ELS_Roadworks:
		case ELS_Art_Roadworks:
		case ELS_Tunnel_Roadworks:
		case ELS_EA_Roadworks:
		case ELS_Junction_Roadworks:
			return &cIrDataRoadWork;
			break;
		case ELS_UnattendedVeh:
		case ELS_Art_UnattendedVeh:
		case ELS_Tunnel_UnattendedVeh:
		case ELS_EA_UnattendedVeh:
		case ELS_Junction_UnattendedVeh:
			return &cIrDataUnattendedVehicle;
			break;
		case ELS_VehBreakdown:
		case ELS_Art_VehBreakdown:
		case ELS_Tunnel_VehBreakdown:
		case ELS_EA_VehBreakdown:
		case ELS_Junction_VehBreakdown:
			return &cIrDataVehicleBreakdown;
			break;
		case ELS_Obstacles:
		case ELS_Art_Obstacles:
		case ELS_Tunnel_Obstacles:
		case ELS_EA_Obstacles:
		case ELS_Junction_Obstacles:
			return &cIrDataObstacle;
			break;
		case ELS_RoadBlock:
		case ELS_Art_RoadBlock:
		case ELS_Tunnel_RoadBlock:
		case ELS_EA_RoadBlock:
		case ELS_Junction_RoadBlock:
			return &cIrDataRoadBlock;
			break;
		case ELS_Diversion:
		case ELS_Art_Diversion:
		case ELS_Tunnel_Diversion:
		case ELS_EA_Diversion:
		case ELS_Junction_Diversion:
			return &cIrDataDiversion;
			break;
		case ELS_Miscellaneous:
		case ELS_Art_Miscellaneous:
		case ELS_Tunnel_Miscellaneous:
		case ELS_EA_Miscellaneous:
		case ELS_Junction_Miscellaneous:
			return &cIrDataMiscellaneous;
			break;
		case ELS_SlowTraffic:
		case ELS_Art_SlowTraffic:
		case ELS_Tunnel_SlowTraffic:
		case ELS_EA_SlowTraffic:
		case ELS_Junction_SlowTraffic:
			return &cIrDataSlowTraffic;
			break;
		case ELS_Weather:
		case ELS_Art_Weather:
		case ELS_Tunnel_Weather:
		case ELS_EA_Weather:
		case ELS_Junction_Weather:
			return &cIrDataWeather;
			break;

		case ELS_Fire:
		case ELS_Tunnel_Fire:
			return &cIrDataFire;
			break;
		case ELS_PlantFailure:
		case ELS_Tunnel_PlantFailure:
			return &cIrDataPlantFailure;
			break;
		case ELS_ReverseFlow:
		case ELS_Tunnel_ReverseFlow:
			return &cIrDataReverseFlow;
			break;
		default:
			return NULL;
			break;
	}
}

void CElsAllView::InitlizeCCMCriticalSection()
{
	InitializeCriticalSection(&CriticalSection);
}

void CElsAllView::EnableSaveButton(BOOL bEnable)
{
	GetDlgItem(ID_SAVE)->EnableWindow(bEnable);
}

void CElsAllView::OnRemoveirfromweb() 
{
	CString sIR_ID;
	
	if(IsArterialIR()){
		m_ElsArterialBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}
	else if (IsExpresswayIR() || IsTunnelIR()|| IsEAIR() || IsJunctionIR()) {
		m_ElsExpressBaseDlg.GetDlgItem(IDC_ELS_ID)->GetWindowText(sIR_ID);
	}
	
	try
	{
		pApp->pIRHandling->IR_RemoveFromWeb(atol((LPSTR)(LPCTSTR)sIR_ID));
	}
	catch(...)
	{
		log.InsertExceptionError(_T("Remove IR from Web"), sIR_ID);
	}
}
