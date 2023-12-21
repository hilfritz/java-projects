/////////////////////////////////////////////////////////////////////////////////
// Author: Soo Yuen
// Modified: Yinghe
// Company: CET Technologies Pte Ltd,
// Modified Date: 08/09/2003
////////////////////////////////////////////////////////////////////////////////
// TechAlarmHis.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TechAlarmHis.h"
#include "MainFrm.h"
#include "TechAlarmCfgDlg.h"
#include "SvrConnectedSock.h"
#include "TechAlarmView.h"
//#include "TechAlarmDetailDlg.h"
#include <PROCESS.H>
#include "UMHCallInDlg.h"
#include "ZoneManager.h"
#include "EquipIdParser.h"
#include "IWErrorLog.h"
#include "TechnicalAlarmHandling.h"

const long TIME_RANGE_THRESHOLD = 30*24*3600; // 30 days limit

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTechAlarmHis dialog

//int nRow=-1;
enum FilterType
{
	ALL,
	EMAS,
	EA,
	GLIDE,
	RIMS,
	CI,
	NOSOURCE
};

long	CTechAlarmHis::nDuration;

enum LIST_POS
{
	START_TIME_POS = 0,
	END_TIME_POS,
	ALARM_ID_POS,
	DESCRIPTION_POS,
	SOURCE_POS,
	ZONE_POS,
	STATUS_POS,
	FLAG_POS
};

IMPLEMENT_DYNCREATE(CTechAlarmHis, CResizableFormView)

CTechAlarmHis::CTechAlarmHis()
: CResizableFormView(CTechAlarmHis::IDD)
{
	//{{AFX_DATA_INIT(CTechAlarmHis)
	//}}AFX_DATA_INIT
	pApp = (CIWApp*) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CTechAlarmHis::~CTechAlarmHis()
{
	AlarmHisData.RemoveAll();
}

void CTechAlarmHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTechAlarmHis)
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	DDX_Control(pDX, IDC_VIEW_GIS, m_ViewGIS);
	DDX_Control(pDX, IDC_BTN_ETIME, m_EndTimeBtn);
	DDX_Control(pDX, IDC_BTN_STIME, m_StartTimeBtn);
	DDX_Control(pDX, IDC_HIS_LIST, m_TechAlarmHisView);
	DDX_Control(pDX, IDC_EN_TME, m_HisViewEndTime);
	DDX_Control(pDX, IDC_SRT_TIME, m_HisViewStartTime);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTechAlarmHis, CResizableFormView)
	//{{AFX_MSG_MAP(CTechAlarmHis)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_BN_CLICKED(IDC_BTN_STIME, OnBtnStartTime)
	ON_BN_CLICKED(IDC_SRT_TIME, OnClickSrtTime)
	ON_BN_CLICKED(IDC_EN_TME, OnClickEndTme)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_BN_CLICKED(IDC_BTN_ETIME, OnBtnEtime)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_NOTIFY(NM_CLICK, IDC_HIS_LIST, OnClickHisList)
	ON_NOTIFY(NM_DBLCLK, IDC_HIS_LIST, OnDblclkHisList)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

	/////////////////////////////////////////////////////////////////////////////
	// CTechAlarmHis message handlers

void CTechAlarmHis::OnInitialUpdate()
{
	/////////////////////////////////////////////////////
	AddResizedControl(IDC_HIS_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_STATIC_FROM, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_STATIC_TO, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SRT_TIME, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_EN_TME, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_BTN_STIME, TOP_LEFT, TOP_LEFT);
	AddResizedControl(IDC_BTN_ETIME, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH, TOP_LEFT, TOP_LEFT);

	AddResizedControl(IDC_SEARCH_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_FILTER, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_VIEW_GIS, BOTTOM_RIGHT, BOTTOM_RIGHT);
	AddResizedControl(IDC_CLOSE, BOTTOM_RIGHT, BOTTOM_RIGHT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

	ResizeParentToFit();
	AnchorControls();
	/////////////////////////////////////////////////////////////////////////
	RECT rc;

	rc.top=0;
	rc.bottom=665;
	rc.left=0;
	rc.right=1090;  	// *1.53226

	pFrame->m_pTechAlarmHis=pParentFrame;
	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Technical Alarm History List");

	if (!m_StartTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			||!m_EndTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	CReportCtrl *pListView=&m_TechAlarmHisView;
	pListView->SetGridLines(TRUE);
	pListView->SetHeadings(("Start Time,120;   End Time,120;   Alarm ID,150;   Description,425; Source,100; Zone,100"));

	m_ViewGIS.EnableWindow(FALSE);

	/*
	   Everytime the technical alarm window is opened, re-initialize the
	   filter buffer,
	   */

	Start_Time_In_Secs = 0;  // yinghe 2004/08/27 15:25
	End_Time_In_Secs = 0; // yinghe 2004/08/27 15:25
	m_Filter.Initialize();
}

int CTechAlarmHis::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CTechAlarmHis::OnDestroy()
{
	CResizableFormView::OnDestroy();
	pFrame->m_pTechAlarmHis=NULL;
}

void CTechAlarmHis::OnSearch()
{
	UpdateData(TRUE);

	m_TechAlarmHisView.SetRedraw(FALSE);

	m_TechAlarmHisView.DeleteAllItems();
	if (Start_Time_In_Secs <= 0 || End_Time_In_Secs <=0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "Start time error or end time error, please choose the start time again!";
		Dlg.DoModal();

		m_TechAlarmHisView.SetRedraw(TRUE);
		UpdateData(FALSE);
		return;
	}

	// Get Criteria here
	long lTimeFrame = End_Time_In_Secs - Start_Time_In_Secs;

	if (lTimeFrame > TIME_RANGE_THRESHOLD) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Technical Alarm";
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();

		m_TechAlarmHisView.SetRedraw(TRUE);
		UpdateData(FALSE);

		return;
	}

	if (lTimeFrame < 0 ) {
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Technical Alarm";
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time!";
		ErrorDlg.DoModal();

		m_TechAlarmHisView.SetRedraw(TRUE);
		UpdateData(FALSE);

		return;
	}

	//_beginthread(GetTechAlarmThread, 0, this);
	CWinThread* pWinThread  = AfxBeginThread(GetTechAlarmThread, this);
}

void CTechAlarmHis::OnClose()
{
	pParentFrame=(CMDIChildWnd *)GetParentFrame();
	pParentFrame->PostMessage(WM_CLOSE,0,0);

	TechAlarmHisDataBuffer.RemoveAll();
}

void CTechAlarmHis::OnBtnStartTime()
{
	Start_Time_In_Secs=0;
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_HisViewStartTime.SetWindowText(strDate);
	UpdateData(TRUE);
	//	store date
	Start_Time_In_Secs=	myTime.GetTime(); // time in second
}

void CTechAlarmHis::OnClickSrtTime()
{
	CTime myTime = Start_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK)
	{
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_HisViewStartTime.SetWindowText(strDate);
		Start_Time_In_Secs=	myTime.GetTime(); // time in second
		//store date
		//Start_Time_Exp = myTime.GetTime(); // time in second
	}
}

void CTechAlarmHis::OnClickEndTme()
{
	CTime myTime = End_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_HisViewEndTime.SetWindowText(strDate);
		//store date
		End_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CTechAlarmHis::InsertRecord(TechAlarmHisData techAlarmInputStruct)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nSel = 0;

	TechAlarmHisDataBuffer.Add(techAlarmInputStruct);

	pList->InsertItem(nSel, RGB(0,0,0), ctime(&techAlarmInputStruct.StartTime),
			ctime(&techAlarmInputStruct.EndTime), techAlarmInputStruct.AlarmID,
			techAlarmInputStruct.Descriptions, techAlarmInputStruct.Source,
			techAlarmInputStruct.Zone, techAlarmInputStruct.Status);
}

void CTechAlarmHis::OnFilter()
{
	CTechAlarmCfgDlg techAlarmCfgDlg;
	CString sHeader, sEqType;
	CReportCtrl *pList=&m_TechAlarmHisView;

	//	techAlarmCfgDlg.m_Filter = m_Filter;
	techAlarmCfgDlg.SetFilter(m_Filter);
	techAlarmCfgDlg.SetParent(this);

	if (techAlarmCfgDlg.DoModal()==IDOK)
	{
		m_Filter = techAlarmCfgDlg.GetFilter();
		pList->SetRedraw(FALSE);
		nDuration = techAlarmCfgDlg.m_nDuration;
		OnFilterTechAlarm();
		pList->SetRedraw(TRUE);
	}
}

void CTechAlarmHis::OnBtnEtime()
{
	End_Time_In_Secs=0;
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_HisViewEndTime.SetWindowText(strDate);
	UpdateData(TRUE);
	//	store date
	End_Time_In_Secs=	myTime.GetTime(); // time in second
}

void CTechAlarmHis::OnViewGis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		bool bFound(false);
		CReportCtrl *pList=&m_TechAlarmHisView;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		int i(-1);
		int nSel = pList->GetFirstSelectedItem();
		if (nSel < 0)
		{
			return;
		}
		
		CString sAlarm_ID = pList->GetItemText(nSel, 2);
		
		CString sSource = sAlarm_ID.Left(2);
		CString sEqtID, its_id;
		
		sSource.MakeUpper();
		
		CString sAlarmCode = " "; /*ver 6.35 - new FELS type, dsm" */
		
		//////////////////////////////////////// //////////////////////////
		//                       ver 6.34 -   call in alarm              //
		///////////////////////////////////////////////////////////////////
		CString sAlarm_Source = pList->GetItemText(nSel, SOURCE_POS);
		sSource = sAlarm_Source.Left(2);
		///////////////////////////////////////////////////////////////////
		
		// EMAS TA
		if (sSource.Compare("EM") == 0 )
		{
			its_id = "EMAS";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer[i].equipmentId;
					sAlarmCode = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer[i].alarmCode; /*ver 6.35 - new FELS type, dsm" */
					break;
				}
			}
		}
		
		if (sSource.Compare("EA") == 0 )
		{
			its_id = "EA";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer[i].equipmentId;
					sAlarmCode = pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer[i].alarmCode;
					break;
				}
			}
		}
		
		if (sSource.Compare("GL") == 0)
		{
			its_id = "GLIDE";
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID.Format("%d",
						pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer[i].source_id);
					break;
				}
			}
		}
		
		//  fot  TTD Threshold  Alarm  by yxb 11/09/2005
		if ( sSource.Compare("TH") == 0 )
		{
			its_id = "EMAS";
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sSource.Compare("JE") == 0)
		{
			its_id = "JEYE";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		////////////////////////////////////////////////////////////////////////////////////
		//             ver 6.31 - change sTechAlarmSTBuffer to sHisTechAlarmSTBuffer      //
		////////////////////////////////////////////////////////////////////////////////////
		if (sSource.Compare("FC") == 0)
		{
			its_id = "FCT";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sSource.Compare("WV") == 0)
		{
			its_id = "WVT";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sSource.Compare("SG") == 0)
		{
			its_id = "SGT";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		/////////////////////////////////ver ERS //////////////////////////////
		if (sSource.Compare("ER") == 0)
		{
			its_id = "ERS";
			
			for (i=0; i<pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer.GetSize(); i++)
			{
				if (pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer[i].equipmentId;
					break;
				}
			}
		}
		//////////////////////////////////////////////////////////////////////////
		
		if (sEqtID.GetLength() > 0)
		{
			stSendGisTAPos.sEqtID = sEqtID;
			
			/*ver 6.35 - new FELS type dsm*/
			if(sAlarmCode.CompareNoCase("dsm")==0)
			{
				its_id = its_id = "EMAS_N";
			}
			///////////////////////////////////////////////
			
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos(its_id, stSendGisTAPos);
		}
		}
		else
			AfxMessageBox("GIS is not ready!");
}

void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_EMAS tech_alarm_emas)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_emas.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_emas.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_emas.clearDate),
			tech_alarm_emas.alarm_id,
			tech_alarm_emas.desc,
			tech_alarm_emas.source,
			m_sZone,
			tech_alarm_emas.status);
}

void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_EA tech_alarm_ea)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ea.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ea.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ea.clearDate),
			tech_alarm_ea.alarm_id,
			tech_alarm_ea.desc,
			tech_alarm_ea.source,
			m_sZone,
			tech_alarm_ea.status);
}

void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_Itpt tech_alarm_itpt)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmItptBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_itpt.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.clearDate),
			tech_alarm_itpt.alarm_id,
			tech_alarm_itpt.desc,
			tech_alarm_itpt.source,
			m_sZone,
			tech_alarm_itpt.status);
}
void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_GLIDE tech_alarm_glide)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	CString m_sZone;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;

	CString sSource = "GLIDE";
	// Search current tech alarm list,
	int index(-1);
	//	bool bRes = SearchTechAlarmViewList(tech_alarm_glide.alarm_id, index);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_glide.zoneId);
	// if found, replace current tech alarm
	//	if (bRes == true)
	//	{
	//		pList->DeleteItem(index);
	//	}

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_glide.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_glide.clearDate),
			tech_alarm_glide.alarm_id,
			tech_alarm_glide.desc,
			sSource,
			m_sZone,
			tech_alarm_glide.status);
}

void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_JEYE tech_alarm_jeye)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_jeye.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.clearDate),
			tech_alarm_jeye.alarm_id,
			tech_alarm_jeye.desc,
			tech_alarm_jeye.source,
			m_sZone,
			tech_alarm_jeye.status);
}

bool CTechAlarmHis::SearchTechAlarmViewList(CString sID, int &index)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return false;
	}

	for (int i=0;i<nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, 2);
		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}

	return false;
}

void CTechAlarmHis::OnFilterTechAlarm()
{
	CTechAlarmCfgDlg techAlarmCfgDlg;
	CReportCtrl *pList = &m_TechAlarmHisView;
	pList->DeleteAllItems();

	//#ifdef _CCM_UMH
	//#else
	//	FilterTSMBuffer();
	//#endif
	FilterEMASBuffer();
	FilterEABuffer();
	FilterItptBuffer();
	FilterGLIDEBuffer();
	FilterJEYEBuffer();
	FilterSTBuffer();
	FilterERSBuffer();//ver ERS
	FilterTTDBuffer();

	CString str;
	str.Format("Records: %ld", pList->GetItemCount());
	m_cCount.SetWindowText(str);

	UpdateData(FALSE);
}

void CTechAlarmHis::FilterEMASBuffer()
{
	int nEMAS_Size(-1);

	nEMAS_Size = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer.GetSize();

	for (int i=0; i<nEMAS_Size; i++)
	{
		FilterEMASItem(pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterEABuffer()
{
	int nEA_Size(-1);

	nEA_Size = pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer.GetSize();

	for (int i=0; i<nEA_Size; i++)
	{
		FilterEAItem(pApp->pTechAlarmHandling->sHisTechAlarmEaBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterItptBuffer()
{
	int nItpt_Size(-1);

	nItpt_Size = pApp->pTechAlarmHandling->sHisTechAlarmItptBuffer.GetSize();

	for (int i=0; i<nItpt_Size; i++)
	{
		FilterItptItem(pApp->pTechAlarmHandling->sHisTechAlarmItptBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterJEYEBuffer()
{
	int nJEYE_Size(-1);

	nJEYE_Size = pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer.GetSize();

	for (int i=0; i<nJEYE_Size; i++)
	{
		FilterJEYEItem(pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterGLIDEBuffer()
{
	int nGLIDE_Size(-1);
	nGLIDE_Size = pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer.GetSize();

	for (int i=0; i<nGLIDE_Size; i++)
	{
		FilterGLIDEItem(pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer.ElementAt(i));
	}
}

/// 01/01/2006 streamline with Tech Alarm view list filter function
void CTechAlarmHis::FilterEMASItem(CCM_Tech_Alarm_EMAS &tech_alarm_emas)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_emas.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_emas.detectDate);
	if (!bTime)
		return;

	SetEMASDurationFilter(tech_alarm_emas);
	if (!tech_alarm_emas.bDuration) return;

	CString sID = tech_alarm_emas.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in emas alarm
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInEmasFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_emas);
	}
	else
	{
		/* Set Equip Flag */
		SetEMASEquipFilter(tech_alarm_emas);
		if (!tech_alarm_emas.bEquip)
			return;

		bSource = SetEMASSourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_emas);
	}
}

void CTechAlarmHis::FilterEAItem(CCM_Tech_Alarm_EA &tech_alarm_ea)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ea.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ea.detectDate);
	if (!bTime)
		return;

	SetEADurationFilter(tech_alarm_ea);
	if (!tech_alarm_ea.bDuration) return;

	CString sID = tech_alarm_ea.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in emas alarm
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInEaFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_ea);
	}
	else
	{
		/* Set Equip Flag */
		SetEAEquipFilter(tech_alarm_ea);
		if (!tech_alarm_ea.bEquip)
			return;

		bSource = SetEASourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_ea);
	}
}

void CTechAlarmHis::FilterItptItem(CCM_Tech_Alarm_Itpt &tech_alarm_itpt)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_itpt.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_itpt.detectDate);
	if (!bTime)
		return;

	SetItptDurationFilter(tech_alarm_itpt);
	if (!tech_alarm_itpt.bDuration) return;

	CString sID = tech_alarm_itpt.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI")
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInItptFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_itpt);
	}
}
void CTechAlarmHis::FilterGLIDEItem(CCM_Tech_Alarm_GLIDE& tech_alarm_glide)
{
	bool bFilter(false), bSource(false), bEquip(false);

	bool bTime(false);

	/* Set Zone Flag */
	bFilter = IsZoneMatched(tech_alarm_glide.zoneId);

	if (!bFilter)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_glide.detectDate);
	if (!bTime)
		return;

	SetGLIDEDurationFilter(tech_alarm_glide);
	if (!tech_alarm_glide.bDuration) return;

	CString sID = tech_alarm_glide.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in glide alarm
	{
		bEquip = GetCallInGlideFlag();

		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE

		   )
		{
			if (bEquip == true)
				bSource = true;
		}
	}

	else
	{
		/* Set Source Flag*/
		bSource = SetGLIDESourceFilter();
	}

	if (!bSource)
		return;

	InsertRecord(tech_alarm_glide);
}

void CTechAlarmHis::FilterJEYEItem(CCM_Tech_Alarm_JEYE &tech_alarm_jeye)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_jeye.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_jeye.detectDate);
	if (!bTime)
		return;

	SetJEYEDurationFilter(tech_alarm_jeye);
	if (!tech_alarm_jeye.bDuration) return;

	CString sID = tech_alarm_jeye.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in jeye alarm
	{
		if (  m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE)
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInJeyeFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_jeye);
	}
	else
	{
		bSource = SetJEYESourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_jeye);
	}
}

bool CTechAlarmHis::SetEMASSourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceEmas== TRUE)
	{
		bRes = true;
	}
	return bRes;
}

bool CTechAlarmHis::SetEASourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceEA== TRUE)
	{
		bRes = true;
	}
	return bRes;
}

bool CTechAlarmHis::SetJEYESourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if (sEqtName.CompareNoCase(_T("Junction Eyes")) == 0)
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceJeye== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}
			
			break;
		}
	}
	
	return bRes;
}

void CTechAlarmHis::SetEMASZoneFilter(CCM_Tech_Alarm_EMAS &stTechAlarm)
{
	stTechAlarm.bZone = ApplyZoneFilter(stTechAlarm);
}

void CTechAlarmHis::SetEMASEquipFilter(CCM_Tech_Alarm_EMAS &stTechAlarm)
{
	CString sEqType, sTest;

	if (stTechAlarm.alarm_id.GetLength() > 10)
	{
		sEqType = stTechAlarm.alarm_id;
		sEqType = sEqType.Mid(5,3);

		for (int k = 0; k <m_Filter.aAllEquipType.GetSize(); k++) {
			if (m_Filter.aAllEquipType[k].sSrc.CompareNoCase("EMAS") !=0)
				continue;

			if (m_Filter.aAllEquipType[k].nStatus == 1)
			{
				sTest = m_Filter.aAllEquipType[k].sAbbrev;
				if (sTest.CompareNoCase(sEqType) == 0) {
					stTechAlarm.bEquip = true;
					break;
				}
				else {
					stTechAlarm.bEquip = false;
				}
			}

			else
			{
				stTechAlarm.bEquip = false;
			}
		}
	}
}

void CTechAlarmHis::SetEAEquipFilter(CCM_Tech_Alarm_EA &stTechAlarm)
{
	CString sEqType, sTest;
	bool isRCS(false);

	CIWErrorLog log;

	if (stTechAlarm.alarm_id.GetLength() > 10)
	{
		CString sTemp = stTechAlarm.alarm_id;

		//Extract alarm_id's system
		int nPos = sTemp.Find("_");
		if (nPos == -1)
		{
			log.Error("CTechAlarmView::SetEAEquipFilter()", "Invalid alarm_id: " + stTechAlarm.alarm_id);
			return;
		}
		if ((sTemp.Left(nPos) != "EA") && (sTemp.Left(nPos) != "PGS") && (sTemp.Left(nPos) != "RCS"))
		{
			log.Error("CTechAlarmView::SetEAEquipFilter()", "Not EA alarm_id: " + stTechAlarm.alarm_id);
			return;
		}
		if (sTemp.Left(nPos) == "RCS"){
// 			stTechAlarm.bEquip =true;
// 			return;

			isRCS = true; 
		}

		sTemp = sTemp.Right(sTemp.GetLength()-nPos-1);

		//Extract alarm_id's equipment id
		nPos = sTemp.Find("_");
		if (nPos == -1)
		{
			log.Error("CTechAlarmView::SetEAEquipFilter()", "Invalid alarm_id: " + stTechAlarm.alarm_id);
			return;
		}
		sEqType = sTemp.Left(nPos);

		if (isRCS){
			sEqType = "REIF";
		}

		log.Message("CTechAlarmView::SetEAEquipFilter()", "Eqt type = " + sEqType);

		for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
		{
			if (m_Filter.aAllEquipType[k].sSrc.CompareNoCase("EA") != 0)
				continue;

			if (m_Filter.aAllEquipType[k].nStatus == 1)
			{
				sTest = m_Filter.aAllEquipType[k].sAbbrev;
				if (sTest.CompareNoCase(sEqType) == 0) {
					stTechAlarm.bEquip = true;
					break;
				}
				else {
					stTechAlarm.bEquip = false;
				}
			}
			else
			{
				stTechAlarm.bEquip = false;
			}
		}
	}
}

bool CTechAlarmHis::SetGLIDESourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if ((sEqtName.CompareNoCase(_T("Junction Controller")) == 0)||(sEqtName.CompareNoCase(_T("Green Man Plus")) == 0))
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceGlide== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}

			break;
		}
	}

	return bRes;
}

void CTechAlarmHis::SetGLIDEZoneFilter(CCM_Tech_Alarm_GLIDE &tech_alarm_glide)
{
	tech_alarm_glide.bZone = ApplyZoneFilter(tech_alarm_glide);
}

void CTechAlarmHis::SetJEYEZoneFilter(CCM_Tech_Alarm_JEYE &stTechAlarm)
{
	stTechAlarm.bZone = ApplyZoneFilter(stTechAlarm);
}

void CTechAlarmHis::SetEMASDurationFilter(CCM_Tech_Alarm_EMAS &tech_alarm_emas)
{
	if (tech_alarm_emas.clearDate ==0) {
		tech_alarm_emas.bDuration = true;
		return;
	}

	long nDur = tech_alarm_emas.clearDate - tech_alarm_emas.detectDate;

	if ( nDur >= nDuration*60)
	{
		tech_alarm_emas.bDuration = true;
	}

	else
	{
		tech_alarm_emas.bDuration = false;
	}
}

void CTechAlarmHis::SetEADurationFilter(CCM_Tech_Alarm_EA &tech_alarm_ea)
{
	if (tech_alarm_ea.clearDate ==0) {
		tech_alarm_ea.bDuration = true;
		return;
	}

	long nDur = tech_alarm_ea.clearDate - tech_alarm_ea.detectDate;

	if ( nDur >= nDuration*60)
	{
		tech_alarm_ea.bDuration = true;
	}

	else
	{
		tech_alarm_ea.bDuration = false;
	}
}

void CTechAlarmHis::SetItptDurationFilter(CCM_Tech_Alarm_Itpt &tech_alarm_itpt)
{
	if (tech_alarm_itpt.clearDate ==0) {
		tech_alarm_itpt.bDuration = true;
		return;
	}

	long nDur = tech_alarm_itpt.clearDate - tech_alarm_itpt.detectDate;

	if ( nDur >= nDuration*60)
	{
		tech_alarm_itpt.bDuration = true;
	}

	else
	{
		tech_alarm_itpt.bDuration = false;
	}
}

void CTechAlarmHis::SetGLIDEDurationFilter(CCM_Tech_Alarm_GLIDE &tech_alarm_glide)
{
	if (tech_alarm_glide.clearDate ==0){
		tech_alarm_glide.bDuration = true;
		return;
	}

	long nDur = tech_alarm_glide.clearDate - tech_alarm_glide.detectDate;

	if ( nDur >= nDuration*60)
	{
		tech_alarm_glide.bDuration = true;
	}

	else
	{
		tech_alarm_glide.bDuration = false;
	}
}

void CTechAlarmHis::SetJEYEDurationFilter(CCM_Tech_Alarm_JEYE &tech_alarm_jeye)
{
	if ( tech_alarm_jeye.clearDate == 0) {
		tech_alarm_jeye.bDuration = true;
		return;
	}

	long nDur = tech_alarm_jeye.clearDate - tech_alarm_jeye.detectDate;

	if ( nDur >= nDuration*60 )
	{
		tech_alarm_jeye.bDuration = true;
	}

	else
	{
		tech_alarm_jeye.bDuration = false;
	}
}

bool CTechAlarmHis::IsTTDThresholdDurationMatched(CCM_Tech_Alarm_TTDThreshold _alarm)
{
	if (_alarm.clearDate == 0 ) return true;

	long nDur = _alarm.clearDate - _alarm.detectDate;

	if ( nDur >= nDuration*60)
	{
		return true;
	}

	else
	{
		return false;
	}
}

void CTechAlarmHis::OnClickHisList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList = &m_TechAlarmHisView;

	int nSel = pList->GetFirstSelectedItem();
	if (nSel <0)
	{
		m_ViewGIS.EnableWindow(FALSE);
		return;
	}

	m_ViewGIS.EnableWindow(TRUE);

	*pResult = 0;
}

void CTechAlarmHis::OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);
	CString sSource = pList->GetItemText(nSel, SOURCE_POS);

	//  CString sTHFlog = pList->GetItemText(nSel, TH_POS);

	CString sLeft2Chars = tAlarmID.Left(2);

	// emas technical alarm
	if (sSource.CompareNoCase("EMAS") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("EM")) == 0)
		{
			ShowEMASAlarmDetail(UMH_EMAS, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			//	if (sTHFlag.CompareNoCase(_T("Y") ==0)
			//	    ShowTTDThresholdDetail(TTD_THRESHOLD, tAlarmID); // Call in TTD ThresHold
			//	else
			ShowEMASAlarmDetail(UMH_CALLIN_EMAS, tAlarmID);

			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("TH")) == 0)
		{
			ShowTTDThresholdDetail(TTD_THRESHOLD, tAlarmID);
			return;
		}
	}

	// glide technical alarm
	if (sSource.CompareNoCase("GLIDE") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("GL")) == 0)
		{
			ShowGLIDEAlarmDetail(UMH_GLIDE, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowGLIDEAlarmDetail(UMH_CALLIN_GLIDE, tAlarmID);
			return;
		}
	}

	if (sSource.CompareNoCase("JEYE") == 0)
	{
		if (sLeft2Chars.CompareNoCase(_T("JE")) == 0)
		{
			ShowJEYEAlarmDetail(UMH_JEYE, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowJEYEAlarmDetail(UMH_CALLIN_JEYE, tAlarmID);
			return;
		}
	}

	/*ver 6.31 -> allow user to open FCT hist tech alarm window*/
	if (sSource.CompareNoCase("FCT") == 0 || sSource.CompareNoCase("WVT") || sSource.CompareNoCase("SGT"))     //WangDa modified for WVT version//Zhenbiao modified for SGT version
	{
		if (sLeft2Chars.CompareNoCase(_T("FC")) == 0)
		{
			ShowSTAlarmDetail(UMH_ST, tAlarmID);
			return;
		}

		if (sLeft2Chars.CompareNoCase(_T("CI")) == 0)
		{
			ShowSTAlarmDetail(UMH_CALLIN_ST, tAlarmID);
			return;
		}
	}

	/*ver ERS -> allow user to open ERS hist tech alarm window*/
	if (sSource.CompareNoCase("ERS") == 0)
	{
		ShowERSAlarmDetail(UMH_ERS, tAlarmID);
		return;
	}

	*pResult = 0;
}

//*YL*--------------------------------------------------------------
void CTechAlarmHis::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();
}

BOOL CTechAlarmHis::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CTechAlarmHis::OnPrint(CDC* pDC, CPrintInfo* pInfo)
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

		stColumn.sColumn = "Start Time";
		stColumn.iTab = 120;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "End Time";
		stColumn.iTab = 120;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Alarm ID";
		stColumn.iTab = 150;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 300;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Source";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Zone";
		stColumn.iTab = 100;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_TechAlarmHisView;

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
			str = pList->GetItemText(i, 4);
			aLine.Add(str);
			str = pList->GetItemText(i, 5);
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

void CTechAlarmHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_TechAlarmHisView;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";

	m_HisViewStartTime.GetWindowText(sSt);
	m_HisViewEndTime.GetWindowText(sEt);
	m_cCount.GetWindowText(sCt);

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "Data Range From <";
	sHeader += sSt + "> To <" + sEt + ">";
	sHeader += sSpc + sCt;

	m_PrntReport.sHeader = sHeader;

	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}
//*YL*--------------------------------------------------------------

void CTechAlarmHis::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Technical Alarm/Search Historical Technical Alarms.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
}

void CTechAlarmHis::OnHelpFinder()
{
	OnHelp();
}

bool CTechAlarmHis::IsZoneMatched(BYTE zoneID)
{
	bool bRes(false);
	if ((m_Filter.bZoneAll == TRUE) && (m_Filter.bEACAll == TRUE))
	{
		bRes = true;
	}
	else
	{
		if (m_Filter.bZone1 == TRUE)
		{
			if (zoneID == 1)
				bRes = true;
		}

		if (m_Filter.bZone2 == TRUE)
		{
			if (zoneID == 2)
				bRes = true;
		}

		if (m_Filter.bZone3 == TRUE)
		{
			if (zoneID == 3)
				bRes = true;
		}

		if (m_Filter.bZone4 == TRUE)
		{
			if (zoneID == 4)
				bRes = true;
		}

		if (m_Filter.bZone5 == TRUE)
		{
			if (zoneID == 5)
				bRes = true;
		}

		if (m_Filter.bZone6 == TRUE)
		{
			if (zoneID == 6)
				bRes = true;
		}

		if (m_Filter.bZoneTunnel == TRUE)
		{
			if (zoneID == TUNNEL_ZONE)
				bRes = true;
		}

		if (m_Filter.bZoneCtlRoom == TRUE)
		{
			if (zoneID == CONTROL_ROOM)
				bRes = true;
		}

		if (m_Filter.bZoneFCT == TRUE)
		{
			if (zoneID == FCT_ZONE)
				bRes = true;
		}

		if (m_Filter.bZoneWVT == TRUE)      //WangDa added for WVT version
		{
			if (zoneID == WVT_ZONE)
				bRes = true;
		}
		
		if (m_Filter.bZoneSGT == TRUE)      //Zhenbiao added for SGT version
		{
			if (zoneID == SGT_ZONE)
				bRes = true;
		}

		if (m_Filter.bEAC50 == TRUE){
			if (zoneID == EAC_50)
				bRes = true;
		}
		
		if (m_Filter.bEAC51 == TRUE){
			if (zoneID == EAC_51)
				bRes = true;
		}
		
		if (m_Filter.bEAC52 == TRUE){
			if (zoneID == EAC_52)
				bRes = true;
		}
		
		if (m_Filter.bEAC53 == TRUE){
			if (zoneID == EAC_53)
				bRes = true;
		}
		
		if (m_Filter.bEAC54 == TRUE){
			if (zoneID == EAC_54)
				bRes = true;
		}
		
		if (m_Filter.bEAC55 == TRUE){
			if (zoneID == EAC_55)
				bRes = true;
		}
		
		if (m_Filter.bEAC56 == TRUE){
			if (zoneID == EAC_56)
				bRes = true;
		}
		
		if (m_Filter.bEAC57 == TRUE){
			if (zoneID == EAC_57)
				bRes = true;
		}
		
		if (m_Filter.bEAC58 == TRUE){
			if (zoneID == EAC_58)
				bRes = true;
		}
		
		if (m_Filter.bEAC59 == TRUE){
			if (zoneID == EAC_59)
				bRes = true;
		}
	}

	return bRes;
}

/*********************************************
  Get Thechnical Alarm tread function
  Yang xiaobo
  01/07/2006
 ***********************************************/
UINT CTechAlarmHis::GetTechAlarmThread(LPVOID pParam)
{
	CTechAlarmHis *pThis = (CTechAlarmHis *) pParam;
	CString str;
	CIWErrorLog log;

	//Clear the Buffer First
	try{
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);

		str.Format("Searching in progress, please wait...");

		pThis->m_cCount.SetWindowText(str);

		pThis->pApp->pTechAlarmHandling->ClearHisBuffer();

		long nEMAS(0), nGLIDE(0), nCI(0), nRM(0),nTTDThreshold(0),nJEYE(0),nST(0),nCJ(0),nCF(0), nERS(0), nEA(0);

		// Source
		nEMAS =
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("EM", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nEA =
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("EA", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nGLIDE =
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("GL",\
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nTTDThreshold =
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("TH",\
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nJEYE =
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("JE", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nST=
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("ST", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nERS=
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("ERS", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nCJ=
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("CJ", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		nCF=
			pThis->pApp->pTechAlarmHandling->GetHistTechAlarms("CF", \
					pThis->Start_Time_In_Secs, pThis->End_Time_In_Secs);

		long nSize = nEMAS+nGLIDE+nCI+nRM+nTTDThreshold+nJEYE + nST +nERS + nCJ + nCF + nEA;

		if (pThis->pFrame->m_pTechAlarmHis!= NULL)
		{
			pThis->m_cCount.SetWindowText(str);
			pThis->UpdateData(FALSE);

			((CTechAlarmHis*)((pThis->pFrame->m_pTechAlarmHis)->GetActiveView()))
				->OnFilterTechAlarm();

			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
			pThis->m_TechAlarmHisView.SetRedraw(TRUE);
		}
		str.Format("Records: %ld", nSize);

		//		_endthread();
	}
	catch(...){
		log.InsertExceptionError(_T("GetTechAlarmThread"), _T(""));
		//		_endthread();
	}

	return 1;
}

bool CTechAlarmHis::GetCallInEmasFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(EMAS)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmHis::GetCallInEaFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(EA)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmHis::GetCallInItptFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(ITPT)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmHis::GetCallInJeyeFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(JEYE)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

bool CTechAlarmHis::GetCallInGlideFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(GLIDE)") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

void CTechAlarmHis::FilterTTDBuffer()
{
	int nSize(-1);
	nSize = pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer.GetSize();

	for (int i=0; i<nSize; i++)
	{
		FilterTTDThresholdItem(pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterTTDThresholdItem(CCM_Tech_Alarm_TTDThreshold _alarm)
{
	bool bZone(false), bSource(false), bTime(false), bEquip(false),bDuration(false);

	bSource = IsSourceMatched();
	if (!bSource)
		return;

	bZone = IsZoneMatched(_alarm.zoneId);
	if (!bZone)
		return;

	bTime = IsAlarmStartTimeMatch(_alarm.detectDate);
	if (!bTime)
		return;

	bEquip = IsTTDThresholdEquipMatched();
	if (!bEquip)
		return;

	bDuration=IsTTDThresholdDurationMatched( _alarm);
	if (!bDuration)
		return;

	InsertRecord(_alarm);
}

bool CTechAlarmHis::IsSourceMatched()
{
	if (m_Filter.bSourceAll == TRUE)
		return true;

	if (m_Filter.bSourceEmas == TRUE)
	{
		return true;
	}

	return false;
}

bool CTechAlarmHis::IsAlarmStartTimeMatch(long nStartTime)
{
	// from time --> to time both empty.
	if (
			(m_Filter.start_time == 0)
			&&
			(m_Filter.end_time == 0)
	   )

	{
		return true;
	}

	else {
		if(
				(nStartTime >= m_Filter.start_time)
				&&
				(nStartTime <= m_Filter.end_time)
		  )
			return true;
		else
			return false;
	}
}

bool CTechAlarmHis::IsTTDThresholdEquipMatched()
{
	CString sName;
	int res;

	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("TTD Threshold") == 0)
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_TTDThreshold ttd_alarm)
{
	CReportCtrl *pList=&m_TechAlarmHisView;

	int nSel = 0;
	CString m_sZone;
	CString source = "EMAS";
	CString desc = CMappingBuffer::TTD_Desc(ttd_alarm);

	// Search current tech alarm list,
	int index(-1);
	//	bool bRes = SearchTechAlarmViewList(ttd_alarm.alarm_id, index);

	m_sZone = CMappingBuffer::GetZoneDesc(ttd_alarm.zoneId);

	// if found, replace current tech alarm
	//	if (bRes == true)
	//	{
	//		pList->DeleteItem(index);
	//	}

	/*	if ((ttd_alarm.status == "OPEN") && (ttd_alarm.clearDate == 0) )
		{
		pList->InsertItem(nSel,
		RGB(255,0,0),
		CMappingBuffer::ConvertTimeToString(ttd_alarm.detectDate),
		CMappingBuffer::ConvertTimeToString(ttd_alarm.clearDate),
		ttd_alarm.alarm_id,
		desc,
		source,
		m_sZone,
		ttd_alarm.status,
		_T(""), // ttd threshold does not have umh related field
		_T(""));
		}

		else
		{
		*/
	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(ttd_alarm.detectDate),
			CMappingBuffer::ConvertTimeToString(ttd_alarm.clearDate),
			ttd_alarm.alarm_id,
			desc,
			source,
			m_sZone,
			ttd_alarm.status,
			_T(""),
			_T(""));

	//	}

	UpdateData(FALSE);
}

void CTechAlarmHis::ShowEMASAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);
	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_emas = pApp->pTechAlarmHandling->sHisTechAlarmEmasBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmHis::ShowGLIDEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);
	pdlg->SetType(type);

	for (int i=0; i<(pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer.GetSize());i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_glide = pApp->pTechAlarmHandling->sHisTechAlarmGlideBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmHis::ShowTTDThresholdDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);
	pdlg->SetType(type);

	for (int i=0; i<(pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer.GetSize());i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ttdthreshold = pApp->pTechAlarmHandling->sHisTechAlarmTTDThresholdBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

// Jeye3 01/12/2005
void CTechAlarmHis::ShowJEYEAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_jeye = pApp->pTechAlarmHandling->sHisTechAlarmJeyeBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

////////////////////////// Short Tunnel function start//////////////////////////
void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_ST tech_alarm_ST)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ST.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ST.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ST.clearDate),
			tech_alarm_ST.alarm_id,
			tech_alarm_ST.desc,
			tech_alarm_ST.source,
			m_sZone,
			tech_alarm_ST.status);
}

bool CTechAlarmHis::SetSTSourceFilter()
{
	bool bRes(false);
	if (  m_Filter.bSourceAll == TRUE || m_Filter.bSourceST == TRUE)
	{
		bRes = true;
	}

	return bRes;
}

//Zhenbiao updated for SGT
void CTechAlarmHis::SetSTEquipFilter(CCM_Tech_Alarm_ST& stTechAlarm)
{
	CString sEqType, sEqtSrc, sAbbrev, sSource;
	bool isFCTSource(false), isWVTSource(false), isSGTSource(false);
	
	if (stTechAlarm.alarm_id.GetLength() > 10)
	{
		sEqType = stTechAlarm.alarm_id;
		
		//Extract alarm_id's equipment id
		int nPos = stTechAlarm.alarm_id.Find("_");
		sEqtSrc = stTechAlarm.alarm_id.Left(nPos);
		
		if (sEqtSrc.CompareNoCase("ST") == 0)
		{
			stTechAlarm.bEquip = true;
			return;
		}
		
		
		CString withoutSrc = sEqType.Right(stTechAlarm.alarm_id.GetLength() - nPos -1);
		nPos = withoutSrc.Find("_");
		sEqType = withoutSrc.Left(nPos);
		
		for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
		{
			isFCTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("FCT") == 0;
			isWVTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("WVT") == 0;
			isSGTSource = m_Filter.aAllEquipType[k].sSrc.CompareNoCase("SGT") == 0;
			
			if (!(isFCTSource || isWVTSource || isSGTSource))
				continue;
			
			if (m_Filter.aAllEquipType[k].nStatus == 1)
			{
				if(m_Filter.aAllEquipType[k].sAbbrev.GetLength()>4)
					sAbbrev = m_Filter.aAllEquipType[k].sAbbrev.Left(4);
				else
					sAbbrev = m_Filter.aAllEquipType[k].sAbbrev;
				
				sSource = m_Filter.aAllEquipType[k].sSrc;
				
				if (sEqType.Right(1) =="_" ) //in case of "TS_"
				{
					sEqType = sEqType.Left(3);
				}
				if (sEqType.Mid(2,1) == "_") //in case of "JFN_"
				{
					CString aa = sEqType;
					sEqType = sEqType.Left(2);
				}
				if ((sAbbrev.Compare(sEqType) == 0) && (sSource.CompareNoCase(sEqtSrc) == 0)) {
					stTechAlarm.bEquip = true;
					break;
				}
				else {
					stTechAlarm.bEquip = false;
				}
			}
			else
			{
				stTechAlarm.bEquip = false;
			}
		}
	}
}

void CTechAlarmHis::FilterSTBuffer()
{
	int nST_Size(-1);

	nST_Size = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize();

	for (int i=0; i<nST_Size; i++)
	{
		FilterSTItem(pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterSTItem(CCM_Tech_Alarm_ST &tech_alarm_ST)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false), bEquip(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ST.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ST.detectDate);
	if (!bTime)
		return;

	SetSTDurationFilter(tech_alarm_ST);
	if (!tech_alarm_ST.bDuration) return;

	CString sID = tech_alarm_ST.alarm_id;
	sID = sID.Left(2);
	if (sID == "CI") //  call in ST alarm
	{
		if (
				m_Filter.bSourceAll == TRUE
				||
				m_Filter.bSourcePublic== TRUE
		   )
		{
			bSource = true;
		}

		if (!bSource)
			return;

		bEquip = GetCallInSTFlag();
		if (!bEquip)
			return;

		InsertRecord(tech_alarm_ST);
	}
	else
	{
		SetSTEquipFilter(tech_alarm_ST);
		if (!tech_alarm_ST.bEquip)						//WangDa added for WVT
			return;

		bSource = SetSTSourceFilter();
		if (!bSource)
			return;

		InsertRecord(tech_alarm_ST);
	}
}

bool CTechAlarmHis::GetCallInSTFlag()
{
	long res(0);
	CString sName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sName = m_Filter.aAllEquipType[k].sName;
		if (sName.CompareNoCase("CALL IN(FCT)") == 0 ||sName.CompareNoCase("CALL IN(WVT)") == 0 ||sName.CompareNoCase("CALL IN(SGT)") == 0) //WangDa modified for WVT version//Zhenbiao modified for SGT version
		{
			res = m_Filter.aAllEquipType[k].nStatus;
			break;
		}
	}

	if (res == 0)
	{
		return false;
	}
	else
	{
		return true;
	}
}

/*ver 6.31 - change sTechAlarmSTBuffer -> sHisTechAlarmSTBuffer*/
void CTechAlarmHis::ShowSTAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ST = pApp->pTechAlarmHandling->sHisTechAlarmSTBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

void CTechAlarmHis::SetSTZoneFilter(CCM_Tech_Alarm_ST &stTechAlarm)
{
	stTechAlarm.bZone = ApplyZoneFilter(stTechAlarm);
}

void CTechAlarmHis::SetSTDurationFilter(CCM_Tech_Alarm_ST &tech_alarm_ST)
{
	if ( tech_alarm_ST.clearDate == 0) {
		tech_alarm_ST.bDuration = true;
		return;
	}

	long nDur = tech_alarm_ST.clearDate - tech_alarm_ST.detectDate;

	if ( nDur >= nDuration*60 )
	{
		tech_alarm_ST.bDuration = true;
	}

	else
	{
		tech_alarm_ST.bDuration = false;
	}
}
////////////////////////////Short Tunnel function end ////////////////////////////

//////////////////////////////////////////////////////////////////////////////////////
//                                ver ERS - ERS Function                            //
//////////////////////////////////////////////////////////////////////////////////////
void CTechAlarmHis::InsertRecord(CCM_Tech_Alarm_ERS tech_alarm_ers)
{
	CReportCtrl *pList=&m_TechAlarmHisView;
	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;
	CString m_sZone;

	// Search current tech alarm list,
	int index(-1);

	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ers.zoneId);

	pList->InsertItem(nSel,
			RGB(0,0,0),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ers.detectDate),
			CMappingBuffer::ConvertTimeToString(tech_alarm_ers.clearDate),
			tech_alarm_ers.alarm_id,
			tech_alarm_ers.desc,
			tech_alarm_ers.source,
			m_sZone,
			tech_alarm_ers.status);
}

void CTechAlarmHis::FilterERSBuffer()
{
	int nST_Size(-1);

	nST_Size = pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer.GetSize();

	for (int i=0; i<nST_Size; i++)
	{
		FilterERSItem(pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer.ElementAt(i));
	}
}

void CTechAlarmHis::FilterERSItem(CCM_Tech_Alarm_ERS &tech_alarm_ERS)
{
	/* Set Source Flag*/
	bool bZone(false), bSource(false);
	bool bTime(false);

	/* Set Zone Flag */
	bZone = IsZoneMatched(tech_alarm_ERS.zoneId);
	if (!bZone)
		return;

	/* Check whether tech alarm start time fall in the range.*/
	bTime = IsAlarmStartTimeMatch(tech_alarm_ERS.detectDate);
	if (!bTime)
		return;

	SetERSDurationFilter(tech_alarm_ERS);

	if (!tech_alarm_ERS.bDuration)
		return;

	bSource = SetERSSourceFilter();
	if (!bSource)
		return;

	InsertRecord(tech_alarm_ERS);
}

void CTechAlarmHis::SetERSDurationFilter(CCM_Tech_Alarm_ERS &tech_alarm_ERS)
{
	if ( tech_alarm_ERS.clearDate == 0) {
		tech_alarm_ERS.bDuration = true;
		return;
	}

	long nDur = tech_alarm_ERS.clearDate - tech_alarm_ERS.detectDate;

	if ( nDur >= nDuration*60 )
	{
		tech_alarm_ERS.bDuration = true;
	}

	else
	{
		tech_alarm_ERS.bDuration = false;
	}
}

bool CTechAlarmHis::SetERSSourceFilter()
{
	bool bRes(false);
	CString sEqtName;
	for (int k = 0; k < m_Filter.aAllEquipType.GetSize(); k++)
	{
		sEqtName = m_Filter.aAllEquipType.ElementAt(k).sName;
		if (sEqtName.CompareNoCase(_T("ERS Equipments")) == 0)
		{
			if ( m_Filter.bSourceAll == TRUE || m_Filter.bSourceERS== TRUE)
			{
				if (m_Filter.aAllEquipType.ElementAt(k).nStatus == 1) // if this option is selected
					bRes = true;
				else
					bRes = false;
			}
			
			break;
		}
	}
	
	return bRes;
}

void CTechAlarmHis::ShowERSAlarmDetail(UMH_ALARM_TYPE type, CString tAlarmID)
{
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	pdlg->SetType(type);

	int nArrayCount = pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer[i].alarm_id == tAlarmID)
		{
			pdlg->tech_alarm_ERS = pApp->pTechAlarmHandling->sHisTechAlarmERSBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

bool CTechAlarmHis::ApplyZoneFilter(CTechAlarmData& data)
{
	bool result(false);

	if ((m_Filter.bZoneAll == TRUE) && (m_Filter.bEACAll == TRUE))
	{
		result = true;
	} else {
		if ((m_Filter.bZone1 == TRUE) && (data.zoneId == 1))
		{
			result = true;
		}

		if ((m_Filter.bZone2 == TRUE) && (data.zoneId == 2))
		{
			result = true;
		}

		if ((m_Filter.bZone3 == TRUE) && (data.zoneId == 3))
		{
			result = true;
		}

		if ((m_Filter.bZone4 == TRUE) && (data.zoneId == 4))
		{
			result = true;
		}

		if ((m_Filter.bZone5 == TRUE) && (data.zoneId == 5))
		{
			result = true;
		}

		if ((m_Filter.bZone6 == TRUE) && (data.zoneId == 6))
		{
			result = true;
		}

		if ((m_Filter.bZoneTunnel == TRUE)  && (data.zoneId == TUNNEL_ZONE))
		{
			result = true;
		}

		if ((m_Filter.bZoneCtlRoom == TRUE)  && (data.zoneId == CONTROL_ROOM))
		{
			result = true;
		}

		if ((m_Filter.bZoneFCT == TRUE) && (data.zoneId == FCT_ZONE))
		{
			result = true;
		}

		if ((m_Filter.bZoneWVT == TRUE) && (data.zoneId == WVT_ZONE))
		{
			result = true;
		}

		if ((m_Filter.bZoneSGT == TRUE) && (data.zoneId == SGT_ZONE))
		{
			result = true;
		}

		if ((m_Filter.bEAC50 == TRUE) && (data.zoneId == EAC_50))
		{
			result = true;
		}

		if ((m_Filter.bEAC51 == TRUE) && (data.zoneId == EAC_51))
		{
			result = true;
		}

		if ((m_Filter.bEAC52 == TRUE) && (data.zoneId == EAC_52))
		{
			result = true;
		}

		if ((m_Filter.bEAC53 == TRUE) && (data.zoneId == EAC_53))
		{
			result = true;
		}

		if ((m_Filter.bEAC54 == TRUE) && (data.zoneId == EAC_54))
		{
			result = true;
		}

		if ((m_Filter.bEAC55 == TRUE) && (data.zoneId == EAC_55))
		{
			result = true;
		}

		if ((m_Filter.bEAC56 == TRUE) && (data.zoneId == EAC_56))
		{
			result = true;
		}

		if ((m_Filter.bEAC57 == TRUE) && (data.zoneId == EAC_57))
		{
			result = true;
		}

		if ((m_Filter.bEAC58 == TRUE) && (data.zoneId == EAC_58))
		{
			result = true;
		}

		if ((m_Filter.bEAC59 == TRUE) && (data.zoneId == EAC_59))
		{
			result = true;
		}
	}

	return result;
}