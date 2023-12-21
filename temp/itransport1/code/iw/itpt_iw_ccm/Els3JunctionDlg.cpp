// Els3JunctionDlg.cpp : implementation file //

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "Els3JunctionDlg.h"
#include "SetTimeDlg.h"
#include "ElsAllView.h"
#include "IWErrorLog.h"
#include "FunctionControl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
enum { CONG_END_NOT_FILLED, CONG_END_WRONG_TIME, CONG_END_WRONG_DIR, CONG_END_WRONG_KM, NOT_JUNCTION_IR };
/////////////////////////////////////////////////////////////////////////////
// CEls3JunctionDlg dialog

CEls3JunctionDlg::CEls3JunctionDlg(CWnd* pParent /*=NULL*/)
: CDialog(CEls3JunctionDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls3JunctionDlg)
	//}}AFX_DATA_INIT

	stIrRec1.id = 1;
	stIrRec2.id = 2;
	stIrRec3.id = 3;
	stIrRec4.id = 4;
	InitIrRec(stIrRec1);
	InitIrRec(stIrRec2);
	InitIrRec(stIrRec3);
	InitIrRec(stIrRec4);
	m_junctionType = CROSS_JUNCTION;
	newJunctionIr = true;
}

CString CEls3JunctionDlg::GetCurrTime(time_t& time)
{
	CTime myTime = CTime::GetCurrentTime();
	time = myTime.GetTime();
	return CMappingBuffer::ConvertTimeToString(time);
}

CString CEls3JunctionDlg::GetCurrTimeDlg(time_t& time)
{
	CTime myTime = time;
	CSetTimeDlg setTimeDlg;

	if (time > 0)
		setTimeDlg.pTime = &myTime;

	if (setTimeDlg.DoModal() == IDOK) {
		myTime = setTimeDlg.curTime;
		time = myTime.GetTime();
		if (time > 0)
			return CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			return _T("");
	}
	return "cancel";
}

void CEls3JunctionDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls3JunctionDlg)
	DDX_Control(pDX, IDC_INFO4, m_info4);
	DDX_Control(pDX, IDC_INFO3, m_info3);
	DDX_Control(pDX, IDC_INFO2, m_info2);
	DDX_Control(pDX, IDC_INFO1, m_info1);
	DDX_Control(pDX, IDC_JUNCTION_TYPE, m_junctionTypeBtn);
	DDX_Control(pDX, IDC_TIME_REMOVED_TO_SHOULDER, m_timeMovedToShoulder);
	DDX_Control(pDX, IDC_FAXREMARK_EDIT, m_FaxComments);
	DDX_Control(pDX, IDC_TIME_REMOVED_TO_SHOULDER_SET, m_timeMovedToShoulderBtn);
	DDX_Control(pDX, IDC_ROADNAMED, m_roadNameD);
	DDX_Control(pDX, IDC_ROADNAMEC, m_roadNameC);
	DDX_Control(pDX, IDC_ROADNAMEB, m_roadNameB);
	DDX_Control(pDX, IDC_ROADNAMEA, m_roadNameA);
	DDX_Control(pDX, IDC_FAXREMARK_CHECK, m_CheckAutoFax);
	DDX_Control(pDX, IDC_STARTTIMED, m_startTimeD);
	DDX_Control(pDX, IDC_STARTTIMEC, m_startTimeC);
	DDX_Control(pDX, IDC_STARTTIMEB, m_startTimeB);
	DDX_Control(pDX, IDC_ENDTIME_LBL_D, m_endTimeLblD);
	DDX_Control(pDX, IDC_ENDTIME_LBL_C, m_endTimeLblC);
	DDX_Control(pDX, IDC_ENDTIME_LBL_B, m_endTimeLblB);
	DDX_Control(pDX, IDC_ENDTIME_LBL_A, m_endTimeLblA);
	DDX_Control(pDX, IDC_ENDPOINTC, m_endPointC);
	DDX_Control(pDX, IDC_STARTTIMEA, m_startTimeA);
	DDX_Control(pDX, IDC_STARTTIME_LBL_D, m_startTimeLblD);
	DDX_Control(pDX, IDC_STARTTIME_LBL_C, m_startTimeLblC);
	DDX_Control(pDX, IDC_STARTTIME_LBL_B, m_startTimeLblB);
	DDX_Control(pDX, IDC_STARTTIME_LBL_A, m_startTimeLblA);
	DDX_Control(pDX, IDC_STARTTIME_BTN_D, m_startTimeBtnD);
	DDX_Control(pDX, IDC_STARTTIME_BTN_C, m_startTimeBtnC);
	DDX_Control(pDX, IDC_STARTTIME_BTN_B, m_startTimeBtnB);
	DDX_Control(pDX, IDC_STARTTIME_BTN_A, m_startTimeBtnA);
	DDX_Control(pDX, IDC_ROADNAME_LBL_D, m_roadNameLblD);
	DDX_Control(pDX, IDC_ROADNAME_LBL_C, m_roadNameLblC);
	DDX_Control(pDX, IDC_ROADNAME_LBL_B, m_roadNameLblB);
	DDX_Control(pDX, IDC_ROADNAME_LBL_A, m_roadNameLblA);
	DDX_Control(pDX, IDC_ENDTIMED, m_endTimeD);
	DDX_Control(pDX, IDC_ENDTIMEB, m_endTimeB);
	DDX_Control(pDX, IDC_ENDTIMEC, m_endTimeC);
	DDX_Control(pDX, IDC_ENDTIMEA, m_endTimeA);
	DDX_Control(pDX, IDC_ENDTIME_BTN_D, m_endTimeBtnD);
	DDX_Control(pDX, IDC_ENDTIME_BTN_C, m_endTimeBtnC);
	DDX_Control(pDX, IDC_ENDTIME_BTN_B, m_endTimeBtnB);
	DDX_Control(pDX, IDC_ENDTIME_BTN_A, m_endTimeBtnA);
	DDX_Control(pDX, IDC_ENDPOINTD, m_endPointD);
	DDX_Control(pDX, IDC_ENDPOINTB, m_endPointB);
	DDX_Control(pDX, IDC_ENDPOINTA, m_endPointA);
	DDX_Control(pDX, IDC_ENDPOINT_LBL_D, m_endPointLblD);
	DDX_Control(pDX, IDC_ENDPOINT_LBL_C, m_endPointLblC);
	DDX_Control(pDX, IDC_ENDPOINT_LBL_B, m_endPointLblB);
	DDX_Control(pDX, IDC_ENDPOINT_LBL_A, m_endPointLblA);
	DDX_Control(pDX, IDC_CONGEST_D, m_congestChkBoxD);
	DDX_Control(pDX, IDC_CONGEST_C, m_congestChkBoxC);
	DDX_Control(pDX, IDC_CONGEST_B, m_congestChkBoxB);
	DDX_Control(pDX, IDC_CONGEST_A, m_congestChkBoxA);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEls3JunctionDlg, CDialog)
	//{{AFX_MSG_MAP(CEls3JunctionDlg)
	ON_BN_CLICKED(IDC_TIME_REMOVED_TO_SHOULDER_SET, OnTimeRemovedToShoulderSet)
	ON_BN_CLICKED(IDC_STARTTIME_BTN_A, OnStarttimeBtnA)
	ON_BN_CLICKED(IDC_ENDTIME_BTN_A, OnEndtimeBtnA)
	ON_BN_CLICKED(IDC_STARTTIME_BTN_B, OnStarttimeBtnB)
	ON_BN_CLICKED(IDC_ENDTIME_BTN_B, OnEndtimeBtnB)
	ON_BN_CLICKED(IDC_STARTTIME_BTN_C, OnStarttimeBtnC)
	ON_BN_CLICKED(IDC_ENDTIME_BTN_C, OnEndtimeBtnC)
	ON_BN_CLICKED(IDC_STARTTIME_BTN_D, OnStarttimeBtnD)
	ON_BN_CLICKED(IDC_ENDTIME_BTN_D, OnEndtimeBtnD)
	ON_BN_CLICKED(IDC_ENDTIMEA, OnEndtimeA)
	ON_BN_CLICKED(IDC_ENDTIMEB, OnEndtimeB)
	ON_BN_CLICKED(IDC_ENDTIMEC, OnEndtimeC)
	ON_BN_CLICKED(IDC_ENDTIMED, OnEndtimeD)
	ON_BN_CLICKED(IDC_STARTTIMEA, OnStarttimeA)
	ON_BN_CLICKED(IDC_STARTTIMEB, OnStarttimeB)
	ON_BN_CLICKED(IDC_STARTTIMEC, OnStarttimeC)
	ON_BN_CLICKED(IDC_STARTTIMED, OnStarttimeD)
	ON_BN_CLICKED(IDC_CONGEST_A, OnCongestAChk)
	ON_BN_CLICKED(IDC_CONGEST_B, OnCongestBChk)
	ON_BN_CLICKED(IDC_CONGEST_C, OnCongestCChk)
ON_BN_CLICKED(IDC_CONGEST_D, OnCongestDChk)
	ON_BN_CLICKED(IDC_TIME_REMOVED_TO_SHOULDER, OnTimeRemovedToShoulder)
	ON_BN_CLICKED(IDC_FAXREMARK_CHECK, OnFaxremarkCheck)
	ON_BN_CLICKED(IDC_JUNCTION_TYPE, OnJunctionType)
	ON_BN_CLICKED(IDC_INFO1, OnInfo1)
	ON_BN_CLICKED(IDC_INFO2, OnInfo2)
	ON_BN_CLICKED(IDC_INFO3, OnInfo3)
	ON_BN_CLICKED(IDC_INFO4, OnInfo4)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CEls3JunctionDlg message handlers

BOOL CEls3JunctionDlg::OnInitDialog()
{
	CDialog::OnInitDialog();
	m_junctionTypeBtn.ShowWindow(FALSE);
	m_info1.ShowWindow(FALSE);
	m_info2.ShowWindow(FALSE);
	m_info3.ShowWindow(FALSE);
	m_info4.ShowWindow(FALSE);

	CFunctionControl funcCtrl;
	if (funcCtrl.IsFunctionValid("DEV_DEBUG"))
	{
		m_junctionTypeBtn.ShowWindow(TRUE);
		m_info1.ShowWindow(TRUE);
		m_info2.ShowWindow(TRUE);
		m_info3.ShowWindow(TRUE);
		m_info4.ShowWindow(TRUE);
	}

	//Init time
	if ( !m_startTimeBtnA.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_startTimeBtnB.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_startTimeBtnC.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_startTimeBtnD.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_endTimeBtnA.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_endTimeBtnB.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_endTimeBtnC.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_endTimeBtnD.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			|| !m_timeMovedToShoulderBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	if (newJunctionIr)
	{
		CIWApp *pApp;
		CMainFrame *pFrame;
		pApp = (CIWApp *) AfxGetApp();
		pFrame = (CMainFrame *) (pApp->m_pMainWnd);

		CIWErrorLog log;
		log.Trace("Els3JunctionDlg::InitDialog()", "No of approaches = " +
				StringUtil::toString(pFrame->m_Globe.stGisIrJcr.iNoOfApproaches));

		SetIrRecHeader1(pFrame->m_Globe.stGisIrJcr);
		SetIrRecHeader2(pFrame->m_Globe.stGisIrJcr);
		if (pFrame->m_Globe.stGisIrJcr.iNoOfApproaches == 2)
		{
			SetJunctionType(T_JUNCTION_SPECIAL);
		}
		if (pFrame->m_Globe.stGisIrJcr.iNoOfApproaches == 3)
		{
			SetIrRecHeader3(pFrame->m_Globe.stGisIrJcr);
			SetJunctionType(T_JUNCTION);
		}
		if (pFrame->m_Globe.stGisIrJcr.iNoOfApproaches == 4)
		{
			SetIrRecHeader3(pFrame->m_Globe.stGisIrJcr);
			SetIrRecHeader4(pFrame->m_Globe.stGisIrJcr);
			SetJunctionType(CROSS_JUNCTION);
		}
	}

	Removed_To_Shoulder_Time = 0;
	m_tStartTimeA = 0;
	m_tStartTimeB = 0;
	m_tStartTimeC = 0;
	m_tStartTimeD = 0;
	m_tEndTimeA = 0;
	m_tEndTimeB = 0;
	m_tEndTimeC = 0;
	m_tEndTimeD = 0;

	FillRoadNames();
	CIWErrorLog log;
	log.Trace("Els3JunctionDlg::OnInitDialog()", "junction type = " + StringUtil::toString(m_junctionType));
	if (m_junctionType == T_JUNCTION_SPECIAL) {
		m_congestChkBoxC.EnableWindow(FALSE);
		m_congestChkBoxD.EnableWindow(FALSE);
		EnableGroupC(FALSE);
		EnableGroupD(FALSE);
	}
	if (m_junctionType == T_JUNCTION)
	{
		m_congestChkBoxD.EnableWindow(FALSE);
		EnableGroupD(FALSE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CEls3JunctionDlg::FillRoadNames()
{
	m_roadNameA.SetWindowText(stIrRec1.ROAD_NAME);
	if (m_junctionType == T_JUNCTION_SPECIAL)
		m_roadNameB.SetWindowText(stIrRec2.ROAD_NAME);
	if (m_junctionType == T_JUNCTION)
	{
		m_roadNameB.SetWindowText(stIrRec2.ROAD_NAME);
		m_roadNameC.SetWindowText(stIrRec3.ROAD_NAME);
	}
	if (m_junctionType == CROSS_JUNCTION)
	{
		m_roadNameB.SetWindowText(stIrRec2.ROAD_NAME);
		m_roadNameC.SetWindowText(stIrRec3.ROAD_NAME);
		m_roadNameD.SetWindowText(stIrRec4.ROAD_NAME);
	}
}

void CEls3JunctionDlg::OnTimeRemovedToShoulderSet()
{
	CTime myTime = CTime::GetCurrentTime();
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_timeMovedToShoulder.SetWindowText(strDate);
	Removed_To_Shoulder_Time = myTime.GetTime(); // time in second
}

void CEls3JunctionDlg::OnStarttimeBtnA()
{
	m_startTimeA.SetWindowText(GetCurrTime(m_tStartTimeA));
	stIrRec1.START_TIME = m_tStartTimeA;
}

void CEls3JunctionDlg::OnEndtimeBtnA()
{
	m_endTimeA.SetWindowText(GetCurrTime(m_tEndTimeA));
	stIrRec1.END_TIME = m_tEndTimeA;
}

void CEls3JunctionDlg::OnStarttimeBtnB()
{
	m_startTimeB.SetWindowText(GetCurrTime(m_tStartTimeB));
	stIrRec2.START_TIME = m_tStartTimeB;
}

void CEls3JunctionDlg::OnEndtimeBtnB()
{
	m_endTimeB.SetWindowText(GetCurrTime(m_tEndTimeB));
	stIrRec2.END_TIME = m_tEndTimeB;
}

void CEls3JunctionDlg::OnStarttimeBtnC()
{
	m_startTimeC.SetWindowText(GetCurrTime(m_tStartTimeC));
	stIrRec3.START_TIME = m_tStartTimeC;
}

void CEls3JunctionDlg::OnEndtimeBtnC()
{
	m_endTimeC.SetWindowText(GetCurrTime(m_tEndTimeC));
	stIrRec3.END_TIME = m_tEndTimeC;
}

void CEls3JunctionDlg::OnStarttimeBtnD()
{
	m_startTimeD.SetWindowText(GetCurrTime(m_tStartTimeD));
	stIrRec4.START_TIME = m_tStartTimeD;
}

void CEls3JunctionDlg::OnEndtimeBtnD()
{
	m_endTimeD.SetWindowText(GetCurrTime(m_tEndTimeD));
	stIrRec4.END_TIME = m_tEndTimeD;
}

void CEls3JunctionDlg::OnEndtimeA()
{
	CString curTime = GetCurrTimeDlg(m_tEndTimeA);
	if (curTime != "cancel")
		m_endTimeA.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnEndtimeB()
{
	CString curTime = GetCurrTimeDlg(m_tEndTimeA);
	if (curTime != "cancel")
		m_endTimeB.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnEndtimeC()
{
	CString curTime = GetCurrTimeDlg(m_tEndTimeA);
	if (curTime != "cancel")
		m_endTimeC.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnEndtimeD()
{
	CString curTime = GetCurrTimeDlg(m_tEndTimeA);
	if (curTime != "cancel")
		m_endTimeD.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnStarttimeA()
{
	CString curTime = GetCurrTimeDlg(m_tStartTimeA);
	if (curTime != "cancel")
		m_startTimeA.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnStarttimeB()
{
	CString curTime = GetCurrTimeDlg(m_tStartTimeB);
	if (curTime != "cancel")
		m_startTimeB.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnStarttimeC()
{
	CString curTime = GetCurrTimeDlg(m_tStartTimeC);
	if (curTime != "cancel")
		m_startTimeC.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnStarttimeD()
{
	CString curTime = GetCurrTimeDlg(m_tStartTimeD);
	if (curTime != "cancel")
		m_startTimeD.SetWindowText(curTime);
}

void CEls3JunctionDlg::OnCongestAChk()
{
	int iStatus = m_congestChkBoxA.GetCheck();
	if (iStatus == 1) {
		EnableGroupA(TRUE);
		OnStarttimeBtnA();
		stIrRec1.CONGT_STATUS = true;
	}
	else {
		EnableGroupA(FALSE);
		stIrRec1.START_TIME = m_tStartTimeA = 0;
		stIrRec1.END_TIME = m_tEndTimeA = 0;
		stIrRec1.Q_END_POINT = 0;
		m_endPointA.SetWindowText("");
		m_startTimeA.SetWindowText("");
		m_endTimeA.SetWindowText("");
		stIrRec1.CONGT_STATUS = false;
	}
	SetCurCongestionStatus();
}

void CEls3JunctionDlg::OnCongestBChk()
{
	int iStatus = m_congestChkBoxB.GetCheck();
	if (iStatus == 1) {
		EnableGroupB(TRUE);
		OnStarttimeBtnB();
		stIrRec2.CONGT_STATUS = true;
	}
	else {
		EnableGroupB(FALSE);
		stIrRec2.START_TIME = m_tStartTimeB = 0;
		stIrRec2.END_TIME = m_tEndTimeB = 0;
		stIrRec2.Q_END_POINT = 0;
		m_endPointB.SetWindowText("");
		m_startTimeB.SetWindowText("");
		m_endTimeB.SetWindowText("");
		stIrRec2.CONGT_STATUS = false;
	}
	SetCurCongestionStatus();
}

void CEls3JunctionDlg::OnCongestCChk()
{
	int iStatus = m_congestChkBoxC.GetCheck();
	if (iStatus == 1) {
		EnableGroupC(TRUE);
		OnStarttimeBtnC();
		stIrRec3.CONGT_STATUS = true;
	}
	else {
		EnableGroupC(FALSE);
		stIrRec3.START_TIME = m_tStartTimeC = 0;
		stIrRec3.END_TIME = m_tEndTimeC = 0;
		stIrRec3.Q_END_POINT = 0;
		m_endPointC.SetWindowText("");
		m_startTimeC.SetWindowText("");
		m_endTimeC.SetWindowText("");
		stIrRec3.CONGT_STATUS = false;
	}
	SetCurCongestionStatus();
}

void CEls3JunctionDlg::OnCongestDChk()
{
	int iStatus = m_congestChkBoxD.GetCheck();
	if (iStatus == 1) {
		EnableGroupD(TRUE);
		OnStarttimeBtnD();
		stIrRec4.CONGT_STATUS = true;
	}
	else {
		EnableGroupD(FALSE);
		stIrRec4.START_TIME = m_tStartTimeD = 0;
		stIrRec4.END_TIME = m_tEndTimeD = 0;
		stIrRec4.Q_END_POINT = 0;
		m_endPointD.SetWindowText("");
		m_startTimeD.SetWindowText("");
		m_endTimeD.SetWindowText("");
		stIrRec4.CONGT_STATUS = false;
	}
	SetCurCongestionStatus();
}

void CEls3JunctionDlg::SetCurCongestionStatus()
{
	int iStatus1 = m_congestChkBoxA.GetCheck();
	int iStatus2 = m_congestChkBoxB.GetCheck();
	int iStatus3 = m_congestChkBoxC.GetCheck();
	int iStatus4 = m_congestChkBoxD.GetCheck();

	CElsAllView *pParent = (CElsAllView*)GetParent();
	if ((iStatus1 == 0) && (iStatus2 == 0) && (iStatus3 == 0) && (iStatus4 == 0)) {
		pParent->SetCurCongestionStatus(false);
	}
	else {
		pParent->SetCurCongestionStatus(true);
	}
}

void CEls3JunctionDlg::EnableGroupA(BOOL enable)
{
	m_roadNameLblA.EnableWindow(enable);
	m_endPointLblA.EnableWindow(enable);
	m_startTimeLblA.EnableWindow(enable);
	m_endTimeLblA.EnableWindow(enable);
	m_startTimeA.EnableWindow(enable);
	m_endTimeA.EnableWindow(enable);
	m_endPointA.EnableWindow(enable);
	m_startTimeBtnA.EnableWindow(enable);
	m_endTimeBtnA.EnableWindow(enable);
}

void CEls3JunctionDlg::EnableGroupB(BOOL enable)
{
	m_roadNameLblB.EnableWindow(enable);
	m_endPointLblB.EnableWindow(enable);
	m_startTimeLblB.EnableWindow(enable);
	m_endTimeLblB.EnableWindow(enable);
	m_startTimeB.EnableWindow(enable);
	m_endTimeB.EnableWindow(enable);
	m_endPointB.EnableWindow(enable);
	m_startTimeBtnB.EnableWindow(enable);
	m_endTimeBtnB.EnableWindow(enable);
	m_endTimeBtnB.EnableWindow(enable);
}

void CEls3JunctionDlg::EnableGroupC(BOOL enable)
{
	m_roadNameLblC.EnableWindow(enable);
	m_endPointLblC.EnableWindow(enable);
	m_startTimeLblC.EnableWindow(enable);
	m_endTimeLblC.EnableWindow(enable);
	m_startTimeC.EnableWindow(enable);
	m_endTimeC.EnableWindow(enable);
	m_endPointC.EnableWindow(enable);
	m_endTimeBtnC.EnableWindow(enable);
	m_endTimeBtnC.EnableWindow(enable);
}

void CEls3JunctionDlg::EnableGroupD(BOOL enable)
{
	m_roadNameLblD.EnableWindow(enable);
	m_endPointLblD.EnableWindow(enable);
	m_startTimeLblD.EnableWindow(enable);
	m_endTimeLblD.EnableWindow(enable);
	m_startTimeD.EnableWindow(enable);
	m_endTimeD.EnableWindow(enable);
	m_endPointD.EnableWindow(enable);
	m_endTimeBtnD.EnableWindow(enable);
	m_endTimeBtnD.EnableWindow(enable);
}

void CEls3JunctionDlg::InitIrRec(IrRec& irRec)
{
	irRec.sConEndPointX="0";
	irRec.sConEndPointY="0";

	irRec.Q_END_POINT = -99.0;
	irRec.Q_END_X_COOR = 0.0;
	irRec.Q_END_Y_COOR = 0.0;

	irRec.START_TIME = 0;
	irRec.END_TIME = 0;
	irRec.TIME_OF_REMOVAL = 0;
	irRec.CONGT_STATUS = false;

	irRec.Loc_Detail = EMAS_ARTERIAL;
	irRec.simulated = false;
	irRec.ZONE_ID = 0;
}

void CEls3JunctionDlg::SetIrRecEndPoint(IrRec& stIrRec, GisProtocol::RecGisIrJce&  stGisIrJce)
{
	stIrRec.LCC = atoi(stGisIrJce.sLocCode);
	stIrRec.Loc_Detail = stGisIrJce.sLocDetail;
	stIrRec.ZONE_ID = atoi(stGisIrJce.sZoneID);
	stIrRec.LINK_ID = atol(stGisIrJce.sLinkID);
	stIrRec.upNodeId = atol(stGisIrJce.sUpNodeId);
	stIrRec.sUpNodeDesc = stGisIrJce.sUpNodeDesc;
	stIrRec.upNodeSiteId = atol(stGisIrJce.sUpSiteId);
	stIrRec.downNodeId = atol(stGisIrJce.sDownNodeId);
	stIrRec.sDownNodeDesc = stGisIrJce.sDownNodeDesc;
	stIrRec.downNodeSiteId = atol(stGisIrJce.sDownSiteId);
	stIrRec.DIST_TO_UPNODE = atol(stGisIrJce.sDistUpNode);
	stIrRec.DIST_TO_UP_LINK = atof(stGisIrJce.sDistLinkUpNode);
	stIrRec.noOfLanes = atoi(stGisIrJce.sTotalLanes);

	stIrRec.sConEndPointX = stGisIrJce.sConEndX;
	stIrRec.sConEndPointY = stGisIrJce.sConEndY;

	stIrRec.Q_END_X_COOR = atof(stGisIrJce.sConEndX);
	stIrRec.Q_END_Y_COOR = atof(stGisIrJce.sConEndY);
	stIrRec.Q_END_POINT  = atof(stGisIrJce.sConEndKM);
	stIrRec.DIR = atoi(stGisIrJce.sDirection);

	double EndKM = stIrRec.Q_END_POINT;
	CString tempEndKM;
	tempEndKM.Format("%3.2f", EndKM);
	switch (stIrRec.id) {
		case 1:
			m_endPointA.SetWindowText(tempEndKM);
			break;
		case 2:
			m_endPointB.SetWindowText(tempEndKM);
			break;
		case 3:
			m_endPointC.SetWindowText(tempEndKM);
			break;
		case 4:
			m_endPointD.SetWindowText(tempEndKM);
			break;
	}
}

void CEls3JunctionDlg::SetIrRecHeader1(GisProtocol::RecGisIrJcr& stGisIrJcr)
{
	stIrRec1.DIR = atoi(stGisIrJcr.sDirection1);
	stIrRec1.ROAD_NAME = stGisIrJcr.sRoadName1;
	stIrRec1.sConStartPointKm = stGisIrJcr.sStartKM1;
	stIrRec1.LCC = atoi(stGisIrJcr.sLocCode1);
	stIrRec1.Loc_Detail = stGisIrJcr.sLocDetail1;
	stIrRec1.ZONE_ID = atoi(stGisIrJcr.sZoneID);
}

void CEls3JunctionDlg::SetIrRecHeader2(GisProtocol::RecGisIrJcr& stGisIrJcr)
{
	stIrRec2.DIR = atoi(stGisIrJcr.sDirection2);
	stIrRec2.ROAD_NAME = stGisIrJcr.sRoadName2;
	stIrRec2.sConStartPointKm = stGisIrJcr.sStartKM2;
	stIrRec2.LCC = atoi(stGisIrJcr.sLocCode2);
	stIrRec2.Loc_Detail = stGisIrJcr.sLocDetail2;
	stIrRec2.ZONE_ID = atoi(stGisIrJcr.sZoneID);
	stIrRec2.sConStartPointKm = stGisIrJcr.sStartKM2;
	stIrRec2.LINK_ID = atol(stGisIrJcr.sLinkID2);
	stIrRec2.upNodeId = atol(stGisIrJcr.sUpNodeId2);
	stIrRec2.sUpNodeDesc = stGisIrJcr.sUpNodeDesc2;
	stIrRec2.upNodeSiteId = atol(stGisIrJcr.sUpSiteId2);
	stIrRec2.downNodeId = atol(stGisIrJcr.sDownNodeId2);
	stIrRec2.sDownNodeDesc = stGisIrJcr.sDownNodeDesc2;
	stIrRec2.downNodeSiteId = atol(stGisIrJcr.sDownSiteId2);
	stIrRec2.DIST_TO_UPNODE = atol(stGisIrJcr.sDistUpNode2);
	stIrRec2.DIST_TO_UP_LINK = atof(stGisIrJcr.sDistLinkUpNode2);
	stIrRec2.noOfLanes = atoi(stGisIrJcr.sTotalLanes2);
	CIWErrorLog log;
	log.Trace("CEls3JunctionDlg::SetIrRecHeader2()", "DIST_TO_UP_LINK = " + stGisIrJcr.sDistLinkUpNode2);
}

void CEls3JunctionDlg::SetIrRecHeader3(GisProtocol::RecGisIrJcr& stGisIrJcr)
{
	stIrRec3.DIR = atoi(stGisIrJcr.sDirection3);
	stIrRec3.ROAD_NAME = stGisIrJcr.sRoadName3;
	stIrRec3.sConStartPointKm = stGisIrJcr.sStartKM3;
	stIrRec3.LCC = atoi(stGisIrJcr.sLocCode3);
	stIrRec3.Loc_Detail = stGisIrJcr.sLocDetail3;
	stIrRec3.ZONE_ID = atoi(stGisIrJcr.sZoneID);
	stIrRec3.sConStartPointKm = stGisIrJcr.sStartKM3;
	stIrRec3.LINK_ID = atol(stGisIrJcr.sLinkID3);
	stIrRec3.upNodeId = atol(stGisIrJcr.sUpNodeId3);
	stIrRec3.sUpNodeDesc = stGisIrJcr.sUpNodeDesc3;
	stIrRec3.upNodeSiteId = atol(stGisIrJcr.sUpSiteId3);
	stIrRec3.downNodeId = atol(stGisIrJcr.sDownNodeId3);
	stIrRec3.sDownNodeDesc = stGisIrJcr.sDownNodeDesc3;
	stIrRec3.downNodeSiteId = atol(stGisIrJcr.sDownSiteId3);
	stIrRec3.DIST_TO_UPNODE = atol(stGisIrJcr.sDistUpNode3);
	stIrRec3.DIST_TO_UP_LINK = atof(stGisIrJcr.sDistLinkUpNode3);
	stIrRec3.noOfLanes = atoi(stGisIrJcr.sTotalLanes3);
}

void CEls3JunctionDlg::SetIrRecHeader4(GisProtocol::RecGisIrJcr& stGisIrJcr)
{
	stIrRec4.DIR = atoi(stGisIrJcr.sDirection4);
	stIrRec4.ROAD_NAME = stGisIrJcr.sRoadName4;
	stIrRec4.sConStartPointKm = stGisIrJcr.sStartKM4;
	stIrRec4.LCC = atoi(stGisIrJcr.sLocCode4);
	stIrRec4.Loc_Detail = stGisIrJcr.sLocDetail4;
	stIrRec4.ZONE_ID = atoi(stGisIrJcr.sZoneID);
	stIrRec4.sConStartPointKm = stGisIrJcr.sStartKM4;
	stIrRec4.LINK_ID = atol(stGisIrJcr.sLinkID4);
	stIrRec4.upNodeId = atol(stGisIrJcr.sUpNodeId4);
	stIrRec4.sUpNodeDesc = stGisIrJcr.sUpNodeDesc4;
	stIrRec4.upNodeSiteId = atol(stGisIrJcr.sUpSiteId4);
	stIrRec4.downNodeId = atol(stGisIrJcr.sDownNodeId4);
	stIrRec4.sDownNodeDesc = stGisIrJcr.sDownNodeDesc4;
	stIrRec4.downNodeSiteId = atol(stGisIrJcr.sDownSiteId4);
	stIrRec4.DIST_TO_UPNODE = atol(stGisIrJcr.sDistUpNode4);
	stIrRec4.DIST_TO_UP_LINK = atof(stGisIrJcr.sDistLinkUpNode4);
	stIrRec4.noOfLanes = atoi(stGisIrJcr.sTotalLanes4);
}

void CEls3JunctionDlg::SetIrRecEndPoint1(GisProtocol::RecGisIrJce& stGisIrJce)
{
	SetIrRecEndPoint(stIrRec1, stGisIrJce);
}

void CEls3JunctionDlg::SetIrRecEndPoint2(GisProtocol::RecGisIrJce& stGisIrJce)
{
	SetIrRecEndPoint(stIrRec2, stGisIrJce);;
}

void CEls3JunctionDlg::SetIrRecEndPoint3(GisProtocol::RecGisIrJce& stGisIrJce)
{
	SetIrRecEndPoint(stIrRec3, stGisIrJce);
}

void CEls3JunctionDlg::SetIrRecEndPoint4(GisProtocol::RecGisIrJce& stGisIrJce)
{
	SetIrRecEndPoint(stIrRec4, stGisIrJce);
}

CString CEls3JunctionDlg::GetConEndPoint1X()
{
	return stIrRec1.sConEndPointX;
}

CString CEls3JunctionDlg::GetConEndPoint1Y()
{
	return stIrRec1.sConEndPointY;
}

CString CEls3JunctionDlg::GetConEndPoint2X()
{
	return stIrRec2.sConEndPointX;
}

CString CEls3JunctionDlg::GetConEndPoint2Y()
{
	return stIrRec2.sConEndPointY;
}

CString CEls3JunctionDlg::GetConEndPoint3X()
{
	return stIrRec3.sConEndPointX;
}

CString CEls3JunctionDlg::GetConEndPoint3Y()
{
	return stIrRec3.sConEndPointY;
}

CString CEls3JunctionDlg::GetConEndPoint4X()
{
	return stIrRec4.sConEndPointX;
}

CString CEls3JunctionDlg::GetConEndPoint4Y()
{
	return stIrRec4.sConEndPointY;
}

int CEls3JunctionDlg::GetDir1()
{
	return stIrRec1.DIR;
}

int CEls3JunctionDlg::GetDir2()
{
	return stIrRec2.DIR;
}

int CEls3JunctionDlg::GetDir3()
{
	return stIrRec3.DIR;
}

int CEls3JunctionDlg::GetDir4()
{
	return stIrRec4.DIR;
}

CString CEls3JunctionDlg::GetConStartPointKm1()
{
	return stIrRec1.sConStartPointKm;
}

CString CEls3JunctionDlg::GetConStartPointKm2()
{
	return stIrRec2.sConStartPointKm;
}

CString CEls3JunctionDlg::GetConStartPointKm3()
{
	return stIrRec3.sConStartPointKm;
}

CString CEls3JunctionDlg::GetConStartPointKm4()
{
	return stIrRec4.sConStartPointKm;
}

CString CEls3JunctionDlg::GetRoadName1()
{
	return stIrRec1.ROAD_NAME;
}

CString CEls3JunctionDlg::GetRoadName2()
{
	return stIrRec2.ROAD_NAME;
}

CString CEls3JunctionDlg::GetRoadName3()
{
	return stIrRec3.ROAD_NAME;
}

CString CEls3JunctionDlg::GetRoadName4()
{
	return stIrRec4.ROAD_NAME;
}

BOOL CEls3JunctionDlg::OnCommand(WPARAM wParam, LPARAM lParam)
{
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
}

void CEls3JunctionDlg::OnTimeRemovedToShoulder()
{
	CTime myTime = Removed_To_Shoulder_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime;

		CString strDate;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_timeMovedToShoulder.SetWindowText(strDate);
		Removed_To_Shoulder_Time = myTime.GetTime(); // time in second
	}
}

void CEls3JunctionDlg::OnFaxremarkCheck()
{
	CElsAllView *pParent = (CElsAllView *) GetParent();

	int iStatus = m_CheckAutoFax.GetCheck();
	if (m_CheckAutoFax.IsWindowEnabled() == 0) // If the window is disabled,
	{
		return;
	}

	if (iStatus == 1) {
		pParent->SetAutoFaxStatus(true);
		// If operator tick the checkbox, Auto Fax Status becomes true

		// enable items
		m_FaxComments.EnableWindow(TRUE);

		// update data
	}

	if (iStatus == 0) {
		pParent->SetAutoFaxStatus(false);

		// disable items
		m_FaxComments.EnableWindow(FALSE);

		// update data
	}
}

static getNoOfLane(CString laneBlockage)
{
	int i = LANE_NUMBER_EXP - 1;
	int count = 0;
	while(laneBlockage[i] != '9')
	{
		count++;
		i--;
		if (i == 0)
			break;
	}
	return count;
}

void CEls3JunctionDlg::SetTextField(CIRDataBase *pIrIncident, IrRec& irRec)
{
	CString sEndKM = "";
	CTime sTime = 0, eTime = 0;
	CString strDate = "";
	CIWErrorLog log;

	// store to local buffer

	irRec.DIR          = pIrIncident->DIR;
	irRec.ROAD_NAME    = pIrIncident->ROAD_NAME;
	irRec.LCC = pIrIncident->LOC_CODE;
	irRec.Loc_Detail = pIrIncident->LOC_DETAIL;
	irRec.ZONE_ID = pIrIncident->ZONE_ID;
	irRec.LINK_ID = pIrIncident->UP_LINK_ID;
	irRec.sConStartPointKm.Format("%3.2f",pIrIncident->UP_POINT);
	irRec.sConEndPointX.Format("%3.2f", pIrIncident->Q_END_X_COOR);
	irRec.sConEndPointY.Format("%3.2f", pIrIncident->Q_END_Y_COOR);
	irRec.Q_END_X_COOR = pIrIncident->Q_END_X_COOR;
	irRec.Q_END_Y_COOR = pIrIncident->Q_END_Y_COOR;
	irRec.Q_END_POINT  = pIrIncident->Q_END_POINT;
	log.Trace("CEls3JunctionDlg::SetTextField()", "IrId = " + StringUtil::toString(pIrIncident->IR_ID) + "; Q end pnt = " + StringUtil::toString(irRec.Q_END_POINT));

	irRec.upNodeId        = pIrIncident->UP_NODE_ID;
	irRec.sUpNodeDesc     = pIrIncident->UP_NODE_DESC;
	irRec.upNodeSiteId    = pIrIncident->UP_NODE_SITE_ID;

	irRec.downNodeId      = pIrIncident->DN_NODE_ID;
	irRec.sDownNodeDesc   = pIrIncident->DN_NODE_DESC;
	irRec.downNodeSiteId  = pIrIncident->UP_NODE_SITE_ID;

	irRec.DIST_TO_UPNODE  = pIrIncident->DIST_TO_UPNODE;
	irRec.DIST_TO_UP_LINK = pIrIncident->DIST_TO_LINK_UPNODE;

	irRec.START_TIME   = pIrIncident->CONGT_START_TIME;
	irRec.END_TIME     = pIrIncident->CONGT_END_TIME;
	irRec.START_TIME   = pIrIncident->CONGT_START_TIME;
	irRec.END_TIME     = pIrIncident->CONGT_END_TIME;
	irRec.CONGT_STATUS = pIrIncident->CONGT_STATUS;
	irRec.noOfLanes = getNoOfLane(pIrIncident->LANE_BLOCKAGE);

	int Congestion_Start_Time = pIrIncident->CONGT_START_TIME;
	int Congestion_End_Time   = pIrIncident->CONGT_END_TIME;

	if (irRec.Q_END_POINT >=0 )
	{
		sEndKM.Format("%3.2f", irRec.Q_END_POINT);
		log.Trace("", "irRec.id = " + StringUtil::toString(irRec.id) +
				"; endKm = " + sEndKM);
	}

	//Update GUI
	if (irRec.id == 1)
	{
		m_tStartTimeA = Congestion_Start_Time;
		m_tEndTimeA = Congestion_End_Time;
		m_roadNameA.SetWindowText(irRec.ROAD_NAME);
		m_congestChkBoxA.SetCheck(irRec.CONGT_STATUS);

		if (m_congestChkBoxA.GetCheck() == 1)
		{
			m_congestChkBoxA.EnableWindow(FALSE); /* Once congestion flag is checked, cannot uncheck any more */
			EnableGroupA(TRUE);
			stIrRec1.CONGT_STATUS = true;

			CTime congStartTime = m_tStartTimeA;
			if (congStartTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congStartTime.GetTime());
				m_startTimeA.SetWindowText(strDate);
			}

			CTime congEndTime = m_tEndTimeA;
			if (congEndTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congEndTime.GetTime());
				m_endTimeA.SetWindowText(strDate);
			}

			m_endPointA.SetWindowText(sEndKM);
		}
		else
			EnableGroupA(FALSE);
	}
	else if (irRec.id == 2)
	{
		m_tStartTimeB = Congestion_Start_Time;
		m_tEndTimeB = Congestion_End_Time;
		m_roadNameB.SetWindowText(irRec.ROAD_NAME);
		m_congestChkBoxB.SetCheck(irRec.CONGT_STATUS);

		if (m_congestChkBoxB.GetCheck() == 1)
		{
			m_congestChkBoxB.EnableWindow(FALSE); /* Once congestion flag is checked, cannot uncheck any more */
			EnableGroupB(TRUE);
			stIrRec2.CONGT_STATUS = true;

			CTime congStartTime = m_tStartTimeB;
			if (congStartTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congStartTime.GetTime());
				m_startTimeB.SetWindowText(strDate);
			}

			CTime congEndTime = m_tEndTimeB;
			if (congEndTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congEndTime.GetTime());
				m_endTimeB.SetWindowText(strDate);
			}

			m_endPointB.SetWindowText(sEndKM);
		}
		else
			EnableGroupB(FALSE);
	}
	else if (irRec.id == 3)
	{
		m_tStartTimeC = Congestion_Start_Time;
		m_tEndTimeC = Congestion_End_Time;
		m_roadNameC.SetWindowText(irRec.ROAD_NAME);
		m_congestChkBoxC.SetCheck(irRec.CONGT_STATUS);

		if (m_congestChkBoxC.GetCheck() == 1)
		{
			m_congestChkBoxC.EnableWindow(FALSE); /* Once congestion flag is checked, cannot uncheck any more */
			EnableGroupC(TRUE);
			stIrRec3.CONGT_STATUS = true;

			CTime congStartTime = m_tStartTimeC;
			if (congStartTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congStartTime.GetTime());
				m_startTimeC.SetWindowText(strDate);
			}

			CTime congEndTime = m_tEndTimeC;
			if (congEndTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congEndTime.GetTime());
				m_endTimeC.SetWindowText(strDate);
			}

			m_endPointC.SetWindowText(sEndKM);
		}
		else
			EnableGroupC(FALSE);
	}
	else if (irRec.id == 4)
	{
		m_tStartTimeD = Congestion_Start_Time;
		m_tEndTimeD = Congestion_End_Time;
		m_roadNameD.SetWindowText(irRec.ROAD_NAME);
		m_congestChkBoxD.SetCheck(irRec.CONGT_STATUS);

		if (m_congestChkBoxD.GetCheck() == 1)
		{
			m_congestChkBoxD.EnableWindow(FALSE); /* Once congestion flag is checked, cannot uncheck any more */
			EnableGroupD(TRUE);
			stIrRec4.CONGT_STATUS = true;

			CTime congStartTime = m_tStartTimeD;
			if (congStartTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congStartTime.GetTime());
				m_startTimeD.SetWindowText(strDate);
			}

			CTime congEndTime = m_tEndTimeD;
			if (congEndTime > 0)
			{
				strDate = CMappingBuffer::ConvertTimeToString(congEndTime.GetTime());
				m_endTimeD.SetWindowText(strDate);
			}

			m_endPointD.SetWindowText(sEndKM);
		}
		else
			EnableGroupD(FALSE);
	}

	m_FaxComments.SetWindowText(pIrIncident->FAX_COMMENTS);
}

void CEls3JunctionDlg::SetTextField1(CIRDataBase *pIrIncident)
{
	SetTextField(pIrIncident, stIrRec1);
}

void CEls3JunctionDlg::SetTextField2(CIRDataBase *pIrIncident)
{
	SetTextField(pIrIncident, stIrRec2);
}

void CEls3JunctionDlg::SetTextField3(CIRDataBase *pIrIncident)
{
	SetTextField(pIrIncident, stIrRec3);
}

void CEls3JunctionDlg::SetTextField4(CIRDataBase *pIrIncident)
{
	SetTextField(pIrIncident, stIrRec4);
}

void CEls3JunctionDlg::SetRemovalTime(CIRDataBase *pIrIncident)
{
	CIRDataAccident *pAccident;
	CIRDataObstacle *pObstacle;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;
	CTime removeTime;
	CString strDate ;

	if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
		stIrRec1.TIME_OF_REMOVAL = pAccident->TIME_OF_REMOVAL;

	if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
		stIrRec1.TIME_OF_REMOVAL = pObstacle->TIME_OF_REMOVAL;

	if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
		stIrRec1.TIME_OF_REMOVAL = pUnattended->TIME_OF_REMOVAL;

	if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
		stIrRec1.TIME_OF_REMOVAL = pBreakdown->TIME_OF_REMOVAL;

	Removed_To_Shoulder_Time  = stIrRec1.TIME_OF_REMOVAL;

	removeTime = stIrRec1.TIME_OF_REMOVAL;
	if (removeTime > 0)
	{
		strDate = CMappingBuffer::ConvertTimeToString(removeTime.GetTime());
		m_timeMovedToShoulder.SetWindowText(strDate);
	}
}

BOOL CEls3JunctionDlg::GetCongestionStatus1()
{
	if (m_congestChkBoxA.GetCheck() == 1)
		return TRUE;
	else
		return FALSE;
}

BOOL CEls3JunctionDlg::GetCongestionStatus2()
{
	if (m_congestChkBoxB.GetCheck() == 1)
		return TRUE;
	else
		return FALSE;
}

BOOL CEls3JunctionDlg::GetCongestionStatus3()
{
	if (m_congestChkBoxC.GetCheck() == 1)
		return TRUE;
	else
		return FALSE;
}

BOOL CEls3JunctionDlg::GetCongestionStatus4()
{
	if (m_congestChkBoxD.GetCheck() == 1)
		return TRUE;
	else
		return FALSE;
}

bool CEls3JunctionDlg::RetrieveData1(CIRDataBase *pIrIncident)
{
	return RetrieveData(pIrIncident, stIrRec1);
}

bool CEls3JunctionDlg::RetrieveData2(CIRDataBase *pIrIncident)
{
	return RetrieveData(pIrIncident, stIrRec2);
}

bool CEls3JunctionDlg::RetrieveData3(CIRDataBase *pIrIncident)
{
	if ((m_junctionType == CROSS_JUNCTION) || (m_junctionType == T_JUNCTION))
		return RetrieveData(pIrIncident, stIrRec3);
	else
		return false;
}

bool CEls3JunctionDlg::RetrieveData4(CIRDataBase *pIrIncident)
{
	if (m_junctionType == CROSS_JUNCTION)
		return RetrieveData(pIrIncident, stIrRec4);
	else
		return false;
}

bool CEls3JunctionDlg::RetrieveData(CIRDataBase *pIrIncident, IrRec& irRec)
{
	CIWErrorLog log;
	UpdateData(TRUE);

	if (irRec.id == 2) {
		*pIrIncident = irSubIncident1;
	}
	if (irRec.id == 3) {
		*pIrIncident = irSubIncident2;
	}
	if (irRec.id == 4) {
		*pIrIncident = irSubIncident3;
	}

	if (irRec.id != 1)
	{
		pIrIncident->DIR = irRec.DIR;
		pIrIncident->ROAD_NAME = irRec.ROAD_NAME;
		pIrIncident->LOC_TYPE = EMAS_ARTERIAL; //EA loc_type
		pIrIncident->LOC_CODE = irRec.LCC;
		pIrIncident->LOC_DETAIL = irRec.Loc_Detail;
		pIrIncident->ZONE_ID = irRec.ZONE_ID;
		pIrIncident->UP_LINK_ID = pIrIncident->DN_LINK_ID = irRec.LINK_ID;
		pIrIncident->UP_POINT = pIrIncident->DN_POINT = atof(irRec.sConStartPointKm);
		pIrIncident->UP_NODE_ID =  irRec.upNodeId;
		pIrIncident->UP_NODE_DESC = irRec.sUpNodeDesc;
		pIrIncident->UP_NODE_SITE_ID =  irRec.upNodeSiteId;

		pIrIncident->DN_NODE_ID = irRec.downNodeId;
		pIrIncident->DN_NODE_DESC = irRec.sDownNodeDesc;
		pIrIncident->DN_NODE_SITE_ID =  irRec.downNodeSiteId;

		pIrIncident->DIST_TO_UPNODE = irRec.DIST_TO_UPNODE;
		pIrIncident->DIST_TO_LINK_UPNODE = irRec.DIST_TO_UP_LINK;
		log.Trace("CEls3JunctionDlg::RetrieveData() - irRec.id = " + StringUtil::toString(irRec.id), 
				"DIST_TO_LINK_UPNODE = " + StringUtil::toString(irRec.DIST_TO_UP_LINK));
		pIrIncident->LANE_BLOCKAGE = "";

		CElsAllView *pParent = (CElsAllView* ) GetParent();
		pIrIncident->START_X_COOR = pParent->m_ElsExpressBaseDlg.stIrRec.START_X_COOR;
		pIrIncident->START_Y_COOR = pParent->m_ElsExpressBaseDlg.stIrRec.START_Y_COOR;
		pIrIncident->END_X_COOR = pParent->m_ElsExpressBaseDlg.stIrRec.END_X_COOR;
		pIrIncident->END_Y_COOR = pParent->m_ElsExpressBaseDlg.stIrRec.END_Y_COOR;
		pIrIncident->LANE_BLOCKAGE = GetLaneBlockage(irRec.noOfLanes);
		pIrIncident->START_TIME = pParent->m_ElsExpressBaseDlg.Start_Time_Exp;
		pIrIncident->END_TIME = pParent->m_ElsExpressBaseDlg.End_Time_Exp;
	}

	SyncSimulatedFlag();
	pIrIncident->simulated = irRec.simulated;

	if (irRec.id == 1)
	{
		CIRDataAccident *pAccident;
		CIRDataObstacle *pObstacle;
		CIRDataUnattendedVehicle *pUnattended;
		CIRDataVehicleBreakdown *pBreakdown;

		if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
			pAccident->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

		if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
			pObstacle->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

		if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
			pUnattended->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

		if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
			pBreakdown->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;
	}

	BOOL congestionStatus = FALSE;
	if (irRec.id == 1)
		congestionStatus = GetCongestionStatus1();
	else if (irRec.id == 2)
		congestionStatus = GetCongestionStatus2();
	else if (irRec.id == 3)
		congestionStatus = GetCongestionStatus3();
	else if (irRec.id == 4)
		congestionStatus = GetCongestionStatus4();

	pIrIncident->CONGT_STATUS = congestionStatus;

	if (congestionStatus)
	{
		// Congestion End point must be filled in
		if (irRec.Q_END_X_COOR <=0|| irRec.Q_END_Y_COOR <=0)
		{
			ShowError(CONG_END_NOT_FILLED);
			return false;
		}

		int Congestion_Start_Time = 0;
		if (irRec.id == 1)
			Congestion_Start_Time = m_tStartTimeA;
		else if (irRec.id == 2)
			Congestion_Start_Time = m_tStartTimeB;
		else if (irRec.id == 3)
			Congestion_Start_Time = m_tStartTimeC;
		else if (irRec.id == 4)
			Congestion_Start_Time = m_tStartTimeD;

		int Congestion_End_Time = 0;
		if (irRec.id == 1)
			Congestion_End_Time = m_tEndTimeA;
		else if (irRec.id == 2)
			Congestion_End_Time = m_tEndTimeB;
		else if (irRec.id == 3)
			Congestion_End_Time = m_tEndTimeC;
		else if (irRec.id == 4)
			Congestion_End_Time = m_tEndTimeD;

		if (Congestion_End_Time > 0) // if congestion end time is filled
		{
			if (Congestion_End_Time < Congestion_Start_Time)
			{
				ShowError(CONG_END_WRONG_TIME);
				return false;
			}
		}

		CElsAllView *pParent = (CElsAllView* ) GetParent();
		int elsType = pParent->eElsType;
		if (CIRHandling::IsIrJunction(elsType))
		{
			if (irRec.id == 1)
			{
				if (irRec.DIR != pParent->m_ElsExpressBaseDlg.stIrRec.DIR)
				{
					ShowError(CONG_END_WRONG_DIR);
					return false;
				}

				if( (irRec.DIR  == 1) &&(irRec.Q_END_POINT > pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT) )
				{
					ShowError(CONG_END_WRONG_KM);
					ShowDebugInfo(irRec.DIR, pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT, irRec.Q_END_POINT);
					return false;
				}

				if( (irRec.DIR  == 2) &&(irRec.Q_END_POINT < pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT) )
				{
					ShowError(CONG_END_WRONG_KM);
					ShowDebugInfo(irRec.DIR, pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT, irRec.Q_END_POINT);
					return false;
				}

				pIrIncident->CONGT_START_TIME = Congestion_Start_Time;
				pIrIncident->CONGT_END_TIME = Congestion_End_Time;
				pIrIncident->Q_END_POINT = irRec.Q_END_POINT;
				pIrIncident->Q_END_X_COOR = irRec.Q_END_X_COOR;
				pIrIncident->Q_END_Y_COOR = irRec.Q_END_Y_COOR;
			}
			else
			{
				pIrIncident->UP_POINT = irRec.Q_END_POINT;
				pIrIncident->END_X_COOR = irRec.Q_END_X_COOR;
				pIrIncident->END_Y_COOR = irRec.Q_END_Y_COOR;

				pIrIncident->CONGT_START_TIME = Congestion_Start_Time;
				pIrIncident->CONGT_END_TIME = Congestion_End_Time;
				pIrIncident->Q_END_POINT = irRec.Q_END_POINT;
				pIrIncident->Q_END_X_COOR = irRec.Q_END_X_COOR;
				pIrIncident->Q_END_Y_COOR = irRec.Q_END_Y_COOR;

				if (!VerifyDirection(pIrIncident))
				{
					CIWErrorLog log;
					log.Error("CEls3JunctionDlg::RetrieveData()", "Wrong direction for irRec:" + StringUtil::toString(irRec.id));
					CIRHandling::WriteToLogFile(pIrIncident);
					return false;
				}
			}
		}
		else
		{
			ShowError(NOT_JUNCTION_IR);
			return false;
		}
	}
	else
	{
		pIrIncident->CONGT_START_TIME = 0;
		pIrIncident->CONGT_END_TIME = 0;
		pIrIncident->Q_END_POINT = 0.0;
		pIrIncident->Q_END_X_COOR = 0.0;
		pIrIncident->Q_END_Y_COOR = 0.0;
	}

	m_FaxComments.GetWindowText(pIrIncident->FAX_COMMENTS);

	return true;
}

void CEls3JunctionDlg::ShowError(int error)
{
	IWErrorMsgDlg Dlg;
	switch (error) {
		case CONG_END_NOT_FILLED:
			Dlg.m_sMsg = "Congestion end point must be filled in before saving IR ";
			Dlg.DoModal();
			break;
		case CONG_END_WRONG_TIME:
			Dlg.m_sMsg = "Congestion End time shall be equal or greater than Congestion Start Time ";
			Dlg.DoModal();
			break;
		case CONG_END_WRONG_DIR:
			Dlg.m_sMsg = "Wrong direction. Congestion end point shall be at the upstream of the incident location!";
			Dlg.DoModal();
			break;
		case CONG_END_WRONG_KM:
			Dlg.m_sMsg = "Wrong KM mark. Congestion end point shall be at the upstream of the incident location!";
			Dlg.DoModal();
			break;
		case NOT_JUNCTION_IR:
			Dlg.m_sMsg = "This is not a junction IR!";
			Dlg.DoModal();
			break;
		default:
			break;
	}
}

bool CEls3JunctionDlg::VerifyDirection(IrRec& irRec)
{
	double startKm = atof(irRec.sConStartPointKm);
	if (startKm >= 0) {
		if ((irRec.DIR == 1) && (startKm < irRec.Q_END_POINT)) {
			ShowError(CONG_END_WRONG_KM);
			ShowDebugInfo(irRec.DIR, startKm, irRec.Q_END_POINT);
			return false;
		}
		else if ((irRec.DIR == 2) && (startKm > irRec.Q_END_POINT)) {
			ShowError(CONG_END_WRONG_KM);
			ShowDebugInfo(irRec.DIR, startKm, irRec.Q_END_POINT);
			return false;
		}
		else
			return true;
	}
	else
		return false;
}

bool CEls3JunctionDlg::VerifyDirection(CIRDataBase* pIrIncident)
{
	double startKm = pIrIncident->DN_POINT;
	BYTE dir = pIrIncident->DIR;
	double congEndPoint = pIrIncident->Q_END_POINT;

	if (startKm >= 0) {
		if ((dir == 1) && (startKm < congEndPoint)) {
			ShowError(CONG_END_WRONG_KM);
			ShowDebugInfo(dir, startKm, congEndPoint);
			return false;
		}
		else if ((dir == 2) && (startKm > congEndPoint)) {
			ShowError(CONG_END_WRONG_KM);
			ShowDebugInfo(dir, startKm, congEndPoint);
			return false;
		}
		else
			return true;
	}
	else
		return false;
}

int CEls3JunctionDlg::CreateContent(CDC *pDC, int YCoor)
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

	YCoor -= 4 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion" );

	//restore font
	//pDC->SelectObject(&TitleFont);
	pDC->SelectObject(&NormalFont);

	YCoor -= 2 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Time moved to Shoulder" );
	CString timeMoveToShoulder;
	m_timeMovedToShoulder.GetWindowText(timeMoveToShoulder);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  timeMoveToShoulder );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Road name 1:" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  stIrRec1.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Start time of Congestion 1:" );
	CString cong_start_time;
	m_startTimeA.GetWindowText(cong_start_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_start_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "End time of Congestion 1" );
	CString cong_endt_time;
	m_endTimeA.GetWindowText(cong_endt_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_endt_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion Start Point 1" );
	CString cog_start_point = GetConStartPointKm1();
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_start_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion End Point 1" );
	CString cog_end_point ;
	m_endPointA.GetWindowText(cog_end_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_end_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Road name 2:" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  stIrRec2.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Start time of Congestion 2:" );
	m_startTimeB.GetWindowText(cong_start_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_start_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "End time of Congestion 2" );
	m_endTimeB.GetWindowText(cong_endt_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_endt_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion Start Point 2" );
	cog_start_point = GetConStartPointKm2();
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_start_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion End Point 2" );
	m_endPointB.GetWindowText(cog_end_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_end_point );
	//pDC->SelectObject(&NormalFont);

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Road name 3:" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  stIrRec3.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Start time of Congestion 3:" );
	m_startTimeC.GetWindowText(cong_start_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_start_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "End time of Congestion 3" );
	m_endTimeC.GetWindowText(cong_endt_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_endt_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion Start Point 3" );
	cog_start_point = GetConStartPointKm3();
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_start_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion End Point 4" );
	m_endPointD.GetWindowText(cog_end_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_end_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Road name 4:" );
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  stIrRec3.ROAD_NAME);

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Start time of Congestion 4:" );
	m_startTimeD.GetWindowText(cong_start_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_start_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "End time of Congestion 4" );
	m_endTimeD.GetWindowText(cong_endt_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_endt_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion Start Point 4" );
	cog_start_point = GetConStartPointKm4();
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_start_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion End Point 4" );
	m_endPointD.GetWindowText(cog_end_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_end_point );

	pDC->SelectObject(&TitleFont);
	YCoor -= 4 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Fax Remarks" );

	pDC->SelectObject(&NormalFont);
	//pDC->SelectObject(&TitleFont);

	if (m_CheckAutoFax.GetCheck() == 1)
	{
		YCoor -= 2 * NEXTLINE;
		CString remarks ;
		m_FaxComments.GetWindowText(remarks);
		pDC->TextOut( XSTART, YCoor, remarks );
	}

	return YCoor;
}

void CEls3JunctionDlg::ShowDebugInfo(int direction, double startKm, double congEndKm)
{
	CString out;
	out.Format("Direction = %d, Start KM = %3.2f, Congestion End Point = %3.2f", direction, startKm, congEndKm);
	AfxMessageBox(out);
}

void CEls3JunctionDlg::SyncSimulatedFlag()
{
	CElsAllView *pParent = (CElsAllView* ) GetParent();
	int checked = pParent->m_ElsExpressBaseDlg.m_cSimulation.GetCheck();
	if (checked == 0)
	{
		stIrRec1.simulated = false;
		stIrRec2.simulated = false;
		stIrRec3.simulated = false;
		stIrRec4.simulated = false;
	}
	if (checked == 1)
	{
		stIrRec1.simulated = true;
		stIrRec2.simulated = true;
		stIrRec3.simulated = true;
		stIrRec4.simulated = true;
	}
}

CString CEls3JunctionDlg::GetLaneBlockage(int noOfLanes)
{
	CString result = "1";
	int i;
	for (i = 0; i < LANE_NUMBER_EXP - 1; ++i)
		result += "9";
	for (i = LANE_NUMBER_EXP - noOfLanes; i < LANE_NUMBER_EXP; ++i)
		result.SetAt(i, '1');
	return result;
}

void CEls3JunctionDlg::DisableEditFields(BOOL flag)
{
	m_timeMovedToShoulder.EnableWindow(flag);
	m_FaxComments.EnableWindow(flag);
	m_timeMovedToShoulderBtn.EnableWindow(flag);
	m_roadNameD.EnableWindow(flag);
	m_roadNameC.EnableWindow(flag);
	m_roadNameB.EnableWindow(flag);
	m_roadNameA.EnableWindow(flag);
	m_CheckAutoFax.EnableWindow(flag);
	m_startTimeD.EnableWindow(flag);
	m_startTimeC.EnableWindow(flag);
	m_startTimeB.EnableWindow(flag);
	m_endTimeLblD.EnableWindow(flag);
	m_endTimeLblC.EnableWindow(flag);
	m_endTimeLblB.EnableWindow(flag);
	m_endTimeLblA.EnableWindow(flag);
	m_endPointC.EnableWindow(flag);
	m_startTimeA.EnableWindow(flag);
	m_startTimeLblD.EnableWindow(flag);
	m_startTimeLblC.EnableWindow(flag);
	m_startTimeLblB.EnableWindow(flag);
	m_startTimeLblA.EnableWindow(flag);
	m_startTimeBtnD.EnableWindow(flag);
	m_startTimeBtnC.EnableWindow(flag);
	m_startTimeBtnB.EnableWindow(flag);
	m_startTimeBtnA.EnableWindow(flag);
	m_roadNameLblD.EnableWindow(flag);
	m_roadNameLblC.EnableWindow(flag);
	m_roadNameLblB.EnableWindow(flag);
	m_roadNameLblA.EnableWindow(flag);
	m_endTimeD.EnableWindow(flag);
	m_endTimeB.EnableWindow(flag);
	m_endTimeC.EnableWindow(flag);
	m_endTimeA.EnableWindow(flag);
	m_endTimeBtnD.EnableWindow(flag);
	m_endTimeBtnC.EnableWindow(flag);
	m_endTimeBtnB.EnableWindow(flag);
	m_endTimeBtnA.EnableWindow(flag);
	m_endPointD.EnableWindow(flag);
	m_endPointB.EnableWindow(flag);
	m_endPointA.EnableWindow(flag);
	m_endPointLblD.EnableWindow(flag);
	m_endPointLblC.EnableWindow(flag);
	m_endPointLblB.EnableWindow(flag);
	m_endPointLblA.EnableWindow(flag);
	m_congestChkBoxD.EnableWindow(flag);
	m_congestChkBoxC.EnableWindow(flag);
	m_congestChkBoxB.EnableWindow(flag);
	m_congestChkBoxA.EnableWindow(flag);
}

void CEls3JunctionDlg::SetJunctionType(JunctionType type)
{
	CIWErrorLog log;
	log.Trace("CEls3JunctionDlg::SetJunctionType()", "type = " +
			StringUtil::toString(type));
	m_junctionType = type;
	if (m_junctionType == T_JUNCTION_SPECIAL)
	{
		m_congestChkBoxA.EnableWindow(TRUE);
		m_congestChkBoxB.EnableWindow(TRUE);
		m_congestChkBoxC.EnableWindow(FALSE);
		m_congestChkBoxD.EnableWindow(FALSE);
		return;
	}
	if (m_junctionType == T_JUNCTION)
	{
		m_congestChkBoxA.EnableWindow(TRUE);
		m_congestChkBoxB.EnableWindow(TRUE);
		m_congestChkBoxC.EnableWindow(TRUE);
		m_congestChkBoxD.EnableWindow(FALSE);
		return;
	}

	m_congestChkBoxA.EnableWindow(TRUE);
	m_congestChkBoxB.EnableWindow(TRUE);
	m_congestChkBoxC.EnableWindow(TRUE);
	m_congestChkBoxD.EnableWindow(TRUE);
}

void CEls3JunctionDlg::OnJunctionType() 
{
	AfxMessageBox("Junction type = " + StringUtil::toString(GetJunctionType()));
}

void CEls3JunctionDlg::OnInfo1() 
{
	AfxMessageBox("Congestion start point km = " + stIrRec1.sConStartPointKm);
}

void CEls3JunctionDlg::OnInfo2() 
{
	AfxMessageBox("Congestion start point km = " + stIrRec2.sConStartPointKm);
}

void CEls3JunctionDlg::OnInfo3() 
{
	AfxMessageBox("Congestion start point km = " + stIrRec3.sConStartPointKm);
}

void CEls3JunctionDlg::OnInfo4() 
{
	AfxMessageBox("Congestion start point km = " + stIrRec4.sConStartPointKm);
}
