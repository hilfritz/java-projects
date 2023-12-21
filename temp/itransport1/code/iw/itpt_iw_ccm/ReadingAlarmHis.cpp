// ReadingAlarmHis.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "MainFrm.h"
#include "ReadingAlarmHandling.h"
#include "ReadingAlarmHis.h"
#include "SvrConnectedSock.h"
#include "EnvironMeasureListDlg.h"
#include <PROCESS.H>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const long TIME_RANGE_THRESHOLD = 30*24*3600;
#define T_COLUMN_ID				   2

#define T_COLUMN_ZONE				   5

/////////////////////////////////////////////////////////////////////////////
// CReadingAlarmHis

IMPLEMENT_DYNCREATE(CReadingAlarmHis, CResizableFormView)

CReadingAlarmHis::CReadingAlarmHis()
	: CResizableFormView(CReadingAlarmHis::IDD)
{
	//{{AFX_DATA_INIT(CReadingAlarmHis)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
	CEnvironMeasureListDlg::InitArray(); /* Initialize the array*/ /// yxb20/08/2005
}


CReadingAlarmHis::~CReadingAlarmHis()
{

}


void CReadingAlarmHis::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CReadingAlarmHis)
	DDX_Control(pDX, IDC_SEARCH_COUNT, m_cCount);
	DDX_Control(pDX, IDC_EN_TME, m_IrEndTime);
	DDX_Control(pDX, IDC_SRT_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_BTN_STIME, m_BtnEt);
	DDX_Control(pDX, IDC_BTN_ETIME, m_BtnSt);
	DDX_Control(pDX, IDC_HIS_LIST, m_List);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CReadingAlarmHis, CResizableFormView)
	//{{AFX_MSG_MAP(CReadingAlarmHis)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_SRT_TIME, OnSrtTime)
	ON_BN_CLICKED(IDC_EN_TME, OnEnTme)
	ON_BN_CLICKED(IDC_BTN_STIME, OnBtnStime)
	ON_BN_CLICKED(IDC_BTN_ETIME, OnBtnEtime)
	ON_BN_CLICKED(IDC_SEARCH, OnSearch)
	ON_BN_CLICKED(IDC_VIEW_GIS, OnViewGis)
	ON_BN_CLICKED(IDC_FILTER, OnFilter)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_BN_CLICKED(IDC_CLOSE, OnClose)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_HELP_FINDER, OnHelpFinder)
	ON_NOTIFY(NM_DBLCLK, IDC_HIS_LIST, OnDblclkHisList)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CReadingAlarmHis diagnostics

#ifdef _DEBUG
void CReadingAlarmHis::AssertValid() const
{
	CResizableFormView::AssertValid();
}

void CReadingAlarmHis::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CReadingAlarmHis message handlers

int CReadingAlarmHis::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	// TODO: Add your specialized creation code here
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	
	return 0;
}


void CReadingAlarmHis::OnDestroy() 
{
	CResizableFormView::OnDestroy();
	
	// TODO: Add your message handler code here
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pReadingAlarmHis = NULL;	
}


void CReadingAlarmHis::OnClose() 
{
	pParentFrame = (CMDIChildWnd *)GetParentFrame();	
	pParentFrame->PostMessage(WM_CLOSE,0,0);
}


void CReadingAlarmHis::OnInitialUpdate() 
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


	pParentFrame->SetWindowPos(NULL,rc.left,rc.top,rc.right,rc.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Reading Alarm History List");

	// Define heading for command log list
	m_List.SetGridLines(TRUE);
    //m_List.SetHeadings(_T("Start Time,120; End Time,120; Alarm ID,200; Description,290; Status,80"));
	//m_List.SetHeadings(("Start Time,120;   End Time,120;   Alarm ID,150;   Description,425; Status,100 ;Zone, 100"));
	m_List.SetHeadings(("Start Time,120;   End Time,120;   Alarm ID,150;   Description,425; Status,100 ;Zone, 100"));
	

	if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_BtnEt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pFrame->m_pReadingAlarmHis = pParentFrame;

	InitializeDlg();	
}


void CReadingAlarmHis::OnSrtTime() 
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
		m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lStart_Time_In_Secs = myTime.GetTime(); // time in second
	}		
}


void CReadingAlarmHis::OnEnTme() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = lEnd_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;
	
	int nResponse = setTimeDlg.DoModal();	
	if (nResponse == IDOK) {
		//display new date 
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_IrEndTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lEnd_Time_In_Secs = myTime.GetTime(); // time in second
	}	
}


void CReadingAlarmHis::OnBtnStime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second			
}


void CReadingAlarmHis::OnBtnEtime() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_IrEndTime.SetWindowText(strDate);
	//store date
	lEnd_Time_In_Secs = myTime.GetTime(); // time in second		
}





void CReadingAlarmHis::OnSearch() 
{
	UpdateData(TRUE);
	
	if (lStart_Time_In_Secs <= 0 || lEnd_Time_In_Secs <= 0)
	{
		IWErrorMsgDlg Dlg;
		Dlg.nType = 1;
		Dlg.m_sMsg = "Start time error or end time error, please choose the start time again!";
		Dlg.DoModal();
		return;
	}
	
	// Get Criteria here
	long lTimeFrame = lEnd_Time_In_Secs - lStart_Time_In_Secs;
	
	if (lTimeFrame > TIME_RANGE_THRESHOLD) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Reading Alarm";
		ErrorDlg.m_sMsg = "Date range selected exceed 30 days, searching cannot proceed, please select the date again! ";
		ErrorDlg.DoModal();		
		return;
	}
	
	if (lTimeFrame <0 ) {	
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Historical Reading Alarm";
		ErrorDlg.m_sMsg = "End Time shall be greater than Start Time! ";
		ErrorDlg.DoModal();		
		
		return;
	}

	//_beginthread(GetReadingAlarmThread,0, this);
   	
	CWinThread* pWinThread  = AfxBeginThread(GetReadingAlarmThread, this);

}


void CReadingAlarmHis::OnViewGis() 
{
	
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CMainFrame *pFrame = (CMainFrame *) (pApp->m_pMainWnd);
	
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		
		CString sEqtID;
		
		CReportCtrl *pList = &m_List;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		int i(-1);
		int nSel = pList->GetFirstSelectedItem();
		if (nSel < 0)
		{
			return;
		}
		
		CString sAlarm_ID = pList->GetItemText(nSel, T_COLUMN_ID);
		CString sSource = sAlarm_ID.Left(2);
		CString sAlarmType;
		
		sSource.MakeUpper();
		
		sAlarmType = sAlarm_ID.Left(8);
		sAlarmType = sAlarmType.Right(3); // Determine if this is PMCS or Fire Alarm 
		sAlarmType.MakeUpper();
		
		
		if (sSource.Compare("EM") == 0)
		{
			
			if (sAlarmType.CompareNoCase("FIR") == 0)
			{
				for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize(); i++)
				{
					if (pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].equipmentId;
						break;
					}
				}
				
			}
			else
			{
				for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize(); i++)
				{
					if (pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
					{
						
						sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].equipmentId;
						break;
					}
				}
			}
			
		}		
		if (sSource.Compare("FC") == 0){
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sSource.Compare("WV") == 0)				//WangDa added for WVT version
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}

		if (sSource.Compare("SG") == 0)				//Zhenbiao added for SGT version
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		/* ver 6.34 - enble view Call-in alarm on GIS map */
		if(sSource.Compare("CI") == 0)
		{
			//search fire buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].equipmentId;
					break;
				}
			}
			
			//search PMCS buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].equipmentId;
					break;
				}
			}
			
			//search FCT reading buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
			
		}
		///////////////////////////////////////////////////////////////////////////////////////
		
		//	ASSERT(sEqtID == ""); /* Verify if the Tech Alarm ID is found in the local buffer */
		
		
		stSendGisTAPos.sEqtID = sEqtID;	
		
		if (sSource.Compare("EM") == 0) 
		{
			
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS" , stSendGisTAPos);
			
		}
		else if (sSource.Compare("WV") == 0)					//WangDa added for WVT version
		{
			if ( pFrame->m_pConnectedSock != NULL)						
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("WVT" , stSendGisTAPos);
		}
		else if (sSource.Compare("SG") == 0)					//Zhenbiao added for SGT version
		{
			if ( pFrame->m_pConnectedSock != NULL)						
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("SGT" , stSendGisTAPos);
		}
		else 
		{
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("FCT", stSendGisTAPos);
		}	
		}
		else
			AfxMessageBox("GIS is not ready!");		
}


void CReadingAlarmHis::InitializeDlg()
{
	lStart_Time_In_Secs = 0;
	lEnd_Time_In_Secs = 0;
	m_List.DeleteAllItems();
}


void CReadingAlarmHis::OnFilter() 
{
	CReportCtrl *pList = &m_List;
	CEnvironMeasureListDlg EnvironFilterDlg;
	
	if (EnvironFilterDlg.DoModal()==IDOK)	
	{
		pList->SetRedraw(FALSE);
		pList->DeleteAllItems();
		SetEMASEqtFlag();
		DisplayFilterResult();

	  CString str;
	  str.Format("Records: %ld", pList->GetItemCount());
	  m_cCount.SetWindowText(str);

		pList->SetRedraw(TRUE);
	}	
}


void CReadingAlarmHis::SetEMASEqtFlag()
{
	// Equipment
	CIWApp *pApp = ((CIWApp*)AfxGetApp());
	CString sEqType, sTest;
	pReadingAlarmHandling = pApp->pReadingAlarmHandling;
    int k;
	if (pReadingAlarmHandling == NULL)
		return;

	int nBufSize = pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize();
	for (int i=0; i<nBufSize;i++)
	{

		if (pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id.GetLength() > 10)
		{
			sEqType = pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id;
		
			if (sEqType.Mid(0,2) == "CI")
				sEqType="cipmcs";
			else
			    sEqType = sEqType.Mid(5,3);

			for ( k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].bEquip = false;
					}
				}
				else
					{
						pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].bEquip = false;
					}
			}
		}
	}

////////////////////////////////////Fire///////////////////////////////////

 	nBufSize = pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize();
	for ( i=0; i<nBufSize;i++)
	{

		sEqType = pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].alarm_id;
		
			if (sEqType.Mid(0,2) == "CI")
				sEqType="cifire";
			else
			    sEqType = sEqType.Mid(5,3);

			for ( k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].bEquip = false;
					}
				}
				else
					{
						pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].bEquip = false;
					}
			}
		
	}


	///////////////FCT ...//////////////
	CString sEquipmentId, sAlarmCode;
		nBufSize = pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize();
	for ( i=0; i<nBufSize;i++)
	{

		sEqType = pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id;
	
			if (sEqType.Mid(0,2) == "CI")
				sEqType="cist";
			else{
				  //////////////////////////////////// Not Call in Alarm  
		  
               sEquipmentId = pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].equipmentId;
			   sAlarmCode = pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarmCode;

// 				if (pApp->pReadingAlarmHandling->isFCTESSFireAlarm(sEquipmentId,sAlarmCode) || pApp->pReadingAlarmHandling->isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode))
// 				{
// 					sEqType = "FCT_Fire";
// 				}
// 				else {
// 					sEqType = "FCT_Reading";
//              }

			   if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].zoneId == FCT_ZONE)
			   {
				   if (pApp->pReadingAlarmHandling->isFCTESSFireAlarm(sEquipmentId,sAlarmCode) 
					   || pApp->pReadingAlarmHandling->isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode))
				   {
					   sEqType = "FCT_Fire";
				   }
				   else {
					   sEqType = "FCT_Reading";
				   }
			   }
			   else if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].zoneId == WVT_ZONE) //Zhenbiao updated
			   {					//WangDa added for WVT version
				   if (pApp->pReadingAlarmHandling->isWVTESSFireAlarm(sEquipmentId,sAlarmCode) 
					   || pApp->pReadingAlarmHandling->isWVTTunnelFireAlarm(sEquipmentId,sAlarmCode))
				   {
					   sEqType = "WVT_Fire";
				   }
				   else {
					   sEqType = "WVT_Reading";
				   }
			   }
			   else				//Zhenbiao added for SGT version
			   {
				   if (pApp->pReadingAlarmHandling->isSGTESSFireAlarm(sEquipmentId,sAlarmCode) 
					   || pApp->pReadingAlarmHandling->isSGTTunnelFireAlarm(sEquipmentId,sAlarmCode))
				   {
					   sEqType = "SGT_Fire";
				   }
				   else {
					   sEqType = "SGT_Reading";
				   }
				}
            }
			    

			for ( k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].bEquip = false;
					}
				}
				else
					{
						pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].bEquip = false;
					}
			}
		
	}

}


void CReadingAlarmHis::DisplayFilterResult()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	int nPMCS_Size(-1);
	nPMCS_Size = pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize();

	for (int i=0; i<nPMCS_Size; i++)
	{
		if (pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.ElementAt(i).bEquip == true)
		{
			InsertRecord(pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.ElementAt(i));
		}
	}


	int nFire_Size(-1);
   	nFire_Size = pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize();

	for ( i=0; i<nFire_Size; i++)
	{
	   	if (pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.ElementAt(i).bEquip == true)
		{
		InsertRecord(pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.ElementAt(i));
		}
	}

	int nST_Size(-1);
   	nST_Size = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize();

	for ( i=0; i<nST_Size; i++)
	{
	   	if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.ElementAt(i).bEquip == true)
		{
		InsertRecord(pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.ElementAt(i));
		}
	}


}


void CReadingAlarmHis::InsertRecord(Reading_Alarm_PMCS reading_alarm_pmcs)
{
	CReportCtrl *pList=&m_List;
	int nSel = 0;
	// Search current tech alarm list, 
	int index(-1);

	COLORREF bCurColor;
//	bool bRes = SearchReadingAlarmViewList(reading_alarm_pmcs.alarm_id, index);
	// if found, replace current tech alarm
//	if (bRes == true)
//	{
//		pList->DeleteItem(index);
//	}
	
	if ( (reading_alarm_pmcs.status == "OPEN") && (reading_alarm_pmcs.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);
	}
	
	else
	{
		
		bCurColor = RGB(0,0,0);		
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_pmcs.zoneId);

	pList->InsertItem(nSel, bCurColor, 
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.detectDate), 
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.clearTime),
		reading_alarm_pmcs.alarm_id,
		reading_alarm_pmcs.alarm_description,
		_T("EMAS"), // ver 6.31
		//reading_alarm_pmcs.status,
		m_sZone);
}


void CReadingAlarmHis::InsertRecord(Reading_Alarm_Fire reading_alarm_fire)
{
	CReportCtrl *pList=&m_List;
	int nSel = 0;

	int index(-1);

	COLORREF bCurColor;

	
	if ( (reading_alarm_fire.status == "OPEN") && (reading_alarm_fire.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);
	}
	
	else
	{
		
		bCurColor = RGB(0,0,0);		
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_fire.zoneId);
	
	/////////ver 6.31//////////////////////
	CString _source = "EMAS";
	if(m_sZone.CompareNoCase("FCT")==0){
		_source = "FCT";
	}
	///////////////////////////////////////

	pList->InsertItem(nSel, bCurColor, 
		CMappingBuffer::ConvertTimeToString(reading_alarm_fire.detectDate), 
		CMappingBuffer::ConvertTimeToString(reading_alarm_fire.clearTime),
		reading_alarm_fire.alarm_id,
		reading_alarm_fire.alarm_description,
		_source, // ver 6.31
		//reading_alarm_fire.status,
		m_sZone);
}



void CReadingAlarmHis::InsertRecord(Reading_Alarm_ST reading_alarm_st)
{
	CIWErrorLog log;
	CReportCtrl *pList=&m_List;
	int nSel = 0;
	// Search current tech alarm list, 
	int index(-1);

	COLORREF bCurColor;

	
	if ( (reading_alarm_st.status == "OPEN") && (reading_alarm_st.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);
	}
	
	else
	{	
		bCurColor = RGB(0,0,0);		
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_st.zoneId);

	//Temp implementation for SGT ISAT testing to filter SGT alarm for OCC
	//if (reading_alarm_st.zoneId != 83) {

	pList->InsertItem(nSel, bCurColor, 
		CMappingBuffer::ConvertTimeToString(reading_alarm_st.detectDate), 
		CMappingBuffer::ConvertTimeToString(reading_alarm_st.clearTime),
		reading_alarm_st.alarm_id,
		reading_alarm_st.alarm_description,
		//_T("FCT"), // ver 6.31
		m_sZone,
		//reading_alarm_st.status,
		m_sZone);
// 	} else {
// 		//log.Message("CReadingAlarmHis::InsertRecord-ignore", reading_alarm_st.alarm_id);
// 	}
}


void CReadingAlarmHis::OnFilePrintReport() 
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();	
}


BOOL CReadingAlarmHis::OnPreparePrinting(CPrintInfo* pInfo) 
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}


void CReadingAlarmHis::OnPrint(CDC* pDC, CPrintInfo* pInfo) 
{
	CSize sizePrn;
    sizePrn.cx = pDC->GetDeviceCaps(HORZRES);
    sizePrn.cy = pDC->GetDeviceCaps(VERTRES);

	//header
	m_PrntReport.PrintPageHeader(pDC, pInfo);
	//footer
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
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 280;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Status";
		stColumn.iTab = 80;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}


	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
			
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_List;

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


void CReadingAlarmHis::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo) 
{
	CReportCtrl *pList = &m_List;
	int iTotalDataLine = pList->GetItemCount();

	pInfo->SetMinPage(1);
	pInfo->SetMaxPage(m_PrntReport.GetTotalPage(pDC, pInfo, iTotalDataLine));
	pInfo->m_bContinuePrinting = TRUE;

	//header
	CString sSt, sEt, sCt, sHeader, sSpc = "                    ";
	
	m_IrStartTime.GetWindowText(sSt);
	m_IrEndTime.GetWindowText(sEt);
	m_cCount.GetWindowText(sCt);

	pParentFrame->GetWindowText(sHeader);
	sHeader += sSpc + "Data Range From <";
	sHeader += sSt + "> To <" + sEt + ">";
	sHeader += sSpc + sCt;

	m_PrntReport.sHeader = sHeader;
	
	CResizableFormView::OnBeginPrinting(pDC, pInfo);
}


void CReadingAlarmHis::OnHelp() 
{
	HWND hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd = 
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/History/Reading Alarm/Search Historical Reading Alarms.htm",		
				HH_DISPLAY_TOPIC,
				NULL) ;		
}

void CReadingAlarmHis::OnHelpFinder() 
{
	OnHelp();	
}

/********************************************************
 Get history reading alarm 

  Yang xiaobo 
  01/07/2006 modified

**********************************************************/
UINT CReadingAlarmHis::GetReadingAlarmThread(LPVOID pParam)
{
	CIWApp *pApp = (CIWApp*)AfxGetApp();
	CString str; 
	CReadingAlarmHis * pThis = (CReadingAlarmHis *)pParam;
	CReadingAlarmHandling* pReadingAlarmHandling = pApp->pReadingAlarmHandling;
	CMainFrame *pFrame = (CMainFrame *)(pApp->m_pMainWnd);
	CIWErrorLog log;
	

	try{
		
		pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(FALSE);
		
		str.Format("Searching in progress, please wait...");
	
		pThis->m_cCount.SetWindowText(str);
		
       	pThis->m_List.SetRedraw(FALSE);
		pThis->m_List.DeleteAllItems();

		 pReadingAlarmHandling->GetHistReadingAlarm(pThis->lStart_Time_In_Secs, pThis->lEnd_Time_In_Secs);
       
		

		if (pFrame->m_pReadingAlarmHis != NULL)
		{
		    /////01/03/2006
			pThis->SetEMASEqtFlag();
			pThis->DisplayFilterResult();
            ////////////////////////////

	        str.Format("Records: %ld", pThis->m_List.GetItemCount());
	        pThis->m_cCount.SetWindowText(str);

			pThis->m_List.SetRedraw(TRUE);
			pThis->GetDlgItem(IDC_SEARCH)->EnableWindow(TRUE);
		}
		
	//	_endthread();
		
	}
	catch(...){	
		log.InsertExceptionError(_T("GetReadingAlarmThread"), _T(""));
	//	_endthread();
	}

	return 1;
}

/* ver 6.34 - enable user to view hist reading*/
void CReadingAlarmHis::OnDblclkHisList(NMHDR* pNMHDR, LRESULT* pResult) 
{
	CIWApp *pApp = (CIWApp *) AfxGetApp(); 
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	UMHCallInDlg *pdlg = new UMHCallInDlg(this);  

	CReportCtrl *pList=&m_List;
	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
		return ;
	
	CString sAlarm_ID = pList->GetItemText(nSel, T_COLUMN_ID);
	CString sSource = sAlarm_ID.Left(2);
	CString sAlarmType = sAlarm_ID.Left(8);
	sAlarmType = sAlarmType.Right(3); // Determine if this is PMCS or Fire Alarm 
	sAlarmType.MakeUpper();

	int i;

	if (sSource.Compare("EM") == 0)
	{
		if (sAlarmType.CompareNoCase("FIR") == 0)
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
				{
					pdlg->SetType(UMH_READINGALARM_FIRE);
					pdlg->reading_alarm_fire = pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i];
					pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
					pdlg->ShowWindow(SW_SHOW);
					return ;
				}
			}
		}
		else
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
				{
					pdlg->SetType(UMH_READINGALARM_PMCS);
					pdlg->reading_alarm_pmcs = pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i];
					pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
					pdlg->ShowWindow(SW_SHOW);
					return ;
				}
			}
		}
	}//end if == EM



	else if (sSource.Compare("FC") == 0)
	{
		for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
		{
			if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
			{
				pdlg->SetType(UMH_READINGALARM_ST);
				pdlg->reading_alarm_st = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i];
				pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
				pdlg->ShowWindow(SW_SHOW);
				return ;
			}
		}
	}//end if = FC


	else if(sSource.Compare("CI") == 0)
	{
	
		for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer.GetSize(); i++)
		{
			if (pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
			{
				pdlg->SetType(UMH_CALLIN_READINGALARM_FIRE);
				pdlg->reading_alarm_fire = pApp->pReadingAlarmHandling->sHisReadingAlarmFireBuffer[i];
				pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
				pdlg->ShowWindow(SW_SHOW);
				return ;
			}
		}
		
	
		for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer.GetSize(); i++)
		{
			if (pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
			{
				pdlg->SetType(UMH_CALLIN_READINGALARM_PMCS);
				pdlg->reading_alarm_pmcs = pApp->pReadingAlarmHandling->sHisReadingAlarmPMCSBuffer[i];
				pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
				pdlg->ShowWindow(SW_SHOW);
				return ;
			}
		}
		

		for (i=0; i<pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer.GetSize(); i++)
		{
			if (pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
			{
				pdlg->SetType(UMH_CALLIN_READINGALARM_ST);
				pdlg->reading_alarm_st = pApp->pReadingAlarmHandling->sHisReadingAlarmSTBuffer[i];
				pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
				pdlg->ShowWindow(SW_SHOW);
				return ;
			}
		}

	}

	*pResult = 0;
}
