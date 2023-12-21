/********************************************************************
	created:	2004/01/10
	created:	10:1:2004   14:29
	filename: 	C:\IW\ReadingView.cpp
	file path:	C:\IW
	file base:	ReadingView
	file ext:	cpp
	Company:    CET Technologies Pte Ltd
	author:		ZhouLiang
	modified:   Yang xiaobo
	purpose:	This modifiation fixed the beacon flashing bugs.
	------------------------------------------------------------
	Modified:	WangDa
	Date:		1 Sep 2011
	Purpose:	Add in functions for WVT version.
*********************************************************************/
// ReadingView.cpp : implementation file
//

#include "stdafx.h"
#include "afxtempl.h"
#include "IW.h"
#include "ReadingView.h"
#include "ReadingAlarmHandling.h"
#include "EnvironMeasureListDlg.h"
#include "SvrConnectedSock.h"
#include "FaxTemplateForm.h"
#include "MessagingSvcDlg.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#ifndef ENABLE_LOG
#define ENABLE_LOG
#endif

/////////////////////////////////////////////////////////////////////////////
// CReadingView
#define T_COLUMN_END_TIME          1
#define T_COLUMN_ID				   2
#define T_COLUMN_STATUS			   4

enum LIST_POS
{
	START_TIME_POS = 0,
	END_TIME_POS,
	ALARM_ID_POS,
	DESCRIPTION_POS,
//	SOURCE_POS,
	STATUS_POS,
	ZONE_POS,
	FLAG_POS,
	DUP_POS
};

IMPLEMENT_DYNCREATE(CReadingView, CResizableFormView)

CReadingView::CReadingView()
	: CResizableFormView(CReadingView::IDD)
{
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame *) (pApp->m_pMainWnd);
}

CReadingView::~CReadingView()
{
	pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.RemoveAll();
	pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.RemoveAll();

	pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.RemoveAll();

	//CEnvironMeasureListDlg::EmasEqtC.RemoveAll();  // yxb20/08/2005
}

void CReadingView::DoDataExchange(CDataExchange* pDX)
{
	CResizableFormView::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CReadingView)
	DDX_Control(pDX, IDC_ClRLIST, m_ReadingListClearBtn);
	DDX_Control(pDX, IDC_VIEWGIS, m_ViewGIS);
	DDX_Control(pDX, IDC_ACK, m_ReadingListAckBtn);
	DDX_Control(pDX, IDC_READING_LIST, m_ReadingList);
	DDX_Text(pDX, IDC_COUNT, m_sCount);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CReadingView, CResizableFormView)
	//{{AFX_MSG_MAP(CReadingView)
	ON_WM_CREATE()
	ON_WM_DESTROY()
	ON_BN_CLICKED(IDC_ACK, OnReadingAlarmAck)
	ON_NOTIFY(NM_CLICK, IDC_READING_LIST, OnClickReadingList)
	ON_BN_CLICKED(IDC_ClRLIST, OnClrReadingList)
	ON_BN_CLICKED(IDC_READFILTER, OnEnvironMListFilter)
	ON_BN_CLICKED(IDC_VIEWGIS, OnViewgis)
	ON_NOTIFY(NM_RCLICK, IDC_READING_LIST, OnRclickReadingList)
	ON_COMMAND(ID_FILE_PRINT_REPORT, OnFilePrintReport)
	ON_COMMAND(ID_HELP, OnHelp)
	ON_COMMAND(ID_READINGALARM_FAX, OnReadingalarmFax)
	ON_COMMAND(ID_READINGALARM_PAGE, OnReadingalarmPage)
	ON_COMMAND(ID_READINGALARM_SENDTO_UMH, OnReadingalarmSendtoUmh)
	ON_UPDATE_COMMAND_UI(ID_READINGALARM_SENDTO_UMH, OnUpdateReadingalarmSendtoUmh)
	ON_NOTIFY(NM_DBLCLK, IDC_READING_LIST, OnDblclkReadingList)
	ON_BN_CLICKED(IDC_REMOVE_SENDING, OnRemoveSending)

	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CReadingView diagnostics

#ifdef _DEBUG
void CReadingView::AssertValid() const
{
#if FALSE
	CResizableFormView::AssertValid();
#endif
}

void CReadingView::Dump(CDumpContext& dc) const
{
	CResizableFormView::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CReadingView message handlers

int CReadingView::OnCreate(LPCREATESTRUCT lpCreateStruct)
{
	if (CResizableFormView::OnCreate(lpCreateStruct) == -1)
		return -1;

	// TODO: Add your specialized creation code here
	pParentFrame=(CMDIChildWnd *)GetParentFrame();

	return 0;
}

void CReadingView::OnInitialUpdate()
{
	CResizableFormView::OnInitialUpdate();

    AddResizedControl(IDC_READING_LIST, TOP_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_GROUP_BOX, BOTTOM_LEFT, BOTTOM_RIGHT);

	AddResizedControl(IDC_VIEWGIS, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_STATIC_TEXT, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_COUNT, BOTTOM_LEFT, BOTTOM_LEFT);

	AddResizedControl(IDC_ClRLIST, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_ACK, BOTTOM_LEFT, BOTTOM_LEFT);
	AddResizedControl(IDC_REMOVE_SENDING, BOTTOM_LEFT, BOTTOM_LEFT);

    AddResizedControl(IDC_READFILTER, BOTTOM_LEFT, BOTTOM_LEFT);

	CResizableFormView::OnInitialUpdate();
	GetParentFrame()->RecalcLayout();

    ResizeParentToFit();
	AnchorControls();

	pParentFrame->SetWindowPos(NULL,LeftBottom.left,LeftBottom.top,LeftBottom.right,LeftBottom.bottom,SWP_SHOWWINDOW);
	pParentFrame->SetWindowText("Environmental Monitoring List");

	pFrame->m_pReadingView=pParentFrame;

	InitList();

	m_ReadingList.SetRedraw(FALSE);

	pApp->pReadingAlarmHandling->GetCurrentReadingAlarm();

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	m_ReadingList.SetRedraw(TRUE);
	UpdateData(FALSE);
}

void CReadingView::InitList()
{
	CReportCtrl *pList = &m_ReadingList;

	pList->SetGridLines(TRUE);

    pList->SetHeadings(_T("Start Time,110;    End Time,110;    Alarm ID,120;    Description,160; Status,60; Zone, 70; Flag, 30;Dup,10"));
	GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);

	m_ReadingListClearBtn.EnableWindow(FALSE);
	m_ReadingListAckBtn.EnableWindow(FALSE);
	m_ViewGIS.EnableWindow(FALSE);

	CEnvironMeasureListDlg::InitArray(); /* Initialize the array*/
}

void CReadingView::OnDestroy()
{
	CResizableFormView::OnDestroy();

	// TODO: Add your message handler code here
	pFrame->m_pReadingView=NULL;

	pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.RemoveAll();
	pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.RemoveAll();

	pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.RemoveAll();
}

void CReadingView::OnReadingAlarmAck()
{
	// TODO: Add your control notification handler code here
	CReportCtrl *pList=&m_ReadingList;
	CString m_ptMeasuresAlarmArray="";
	char *pAlarmID;  // = new char[50];   yxb 20/08/2005 memory leak

	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel <0)
	{
		return;
	}

	m_ptMeasuresAlarmArray=pList->GetItemText(nSel,T_COLUMN_ID);
	pAlarmID = strdup((LPCSTR)m_ptMeasuresAlarmArray);

	long nRes = pApp->pReadingAlarmHandling->SendAckReadingAlarm(pAlarmID);

	if (nRes == 1 ) // if successfully Ack
		pList->SetItemColor(nSel,RGB(0,0,0));

	//delete [] pAlarmID;
	free(pAlarmID);
}

void CReadingView::OnClickReadingList(NMHDR* pNMHDR, LRESULT* pResult)
{
	// TODO: Add your control notification handler code here
	CReportCtrl *pList=&m_ReadingList;
	CString tAlarmID;

	m_ReadingListAckBtn.EnableWindow(FALSE);
	m_ReadingListClearBtn.EnableWindow(FALSE);

	m_ViewGIS.EnableWindow(FALSE);

 	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	/* Non-Selection, */

	if (nSel <0 )
	{
		GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);
		return;
	}

    tAlarmID = pList->GetItemText(nSel, T_COLUMN_ID);
	CString m_Status = pList->GetItemText(nSel,T_COLUMN_STATUS);
	m_Status.MakeUpper();

	CString sITS;
	int iPos;
	iPos = tAlarmID.Find("_");
	sITS = tAlarmID.Left(iPos);

		SetRemoveSendingButtonStatus();
	m_ViewGIS.EnableWindow(TRUE);

	if (!IsZoneOperatorValid()) {
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
	
	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("MANAGE_READING_ALARM") == FALSE) {
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
	
	/* ITS Link down, don't allow ITS control */

	if(sITS.CompareNoCase("EM")== 0) {
		if (pFrame->bCurrentEmas_Status == false) return;
	    EMASBtnStatus(m_Status);
	}
	if(sITS.CompareNoCase("FCT")== 0 || sITS.CompareNoCase("WVT")== 0 || sITS.CompareNoCase("SGT")== 0) {    //WangDa modified for WVT version
		if (pFrame->bCurrentST_Status == false)  return;													    //Zhenbiao modified for SGT version
	    STBtnStatus(m_Status);
    }


	/* ver 6.34 - to allow user clear reading alarms*/
	if(sITS.CompareNoCase("CI")== 0)
	{
		CString status_flag = pList->GetItemText(nSel, STATUS_POS);

		if (status_flag.CompareNoCase("CLOSED") == 0)
			m_ReadingListClearBtn.EnableWindow(FALSE);
		else
			m_ReadingListClearBtn.EnableWindow(TRUE);
	}
	*pResult = 0;
}

void CReadingView::OnClrReadingList()
{
	// TODO: Add your control notification handler code here

	IWErrorMsgDlg ErrorDlg;
	ErrorDlg.m_sMsg = "Are you sure to clear this reading alarm? ";
	ErrorDlg.m_sTitle = "IW Confirm";
	ErrorDlg.nType = 2;

	ErrorDlg.DoModal();

	if (ErrorDlg.m_iReturn == IDYES)
	{
		CReportCtrl *pList=&m_ReadingList;
		CString m_ClrTechAlarmRec="";
		int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
		m_ClrTechAlarmRec=pList->GetItemText(nSel,T_COLUMN_ID);

		pApp->pReadingAlarmHandling->ClearReadingAlarm(m_ClrTechAlarmRec);
	}

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CReadingView::InsertRecord(Reading_Alarm_PMCS reading_alarm_pmcs)
{
	CReportCtrl *pList=&m_ReadingList;
	int nSel = 0;
	// Search current tech alarm list,
	int index(-1);

	COLORREF bCurColor;
	bool bRes = SearchReadingAlarmViewList(reading_alarm_pmcs.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if ( (reading_alarm_pmcs.status == "OPEN") && (reading_alarm_pmcs.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);
	}
	else
	{
		bCurColor = RGB(0,0,0);
	}
	
	CIWErrorLog Log;
	CString msg;
	msg.Format("AlarmId=%d, Description=%s, Status=%s",
		reading_alarm_pmcs.alarm_id,
		reading_alarm_pmcs.alarm_description,
		reading_alarm_pmcs.status);
	Log.Trace("CReadingView::InsertRecord", msg);
	if(isFloodAlarm(reading_alarm_pmcs.alarm_id) && reading_alarm_pmcs.status.CompareNoCase("OPEN") == 0){
		pFrame->SetFlood(true);
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_pmcs.zoneId);

   pList->InsertItem(nSel, bCurColor,
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.detectDate),
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.clearTime),
		reading_alarm_pmcs.alarm_id,
		reading_alarm_pmcs.alarm_description,
		reading_alarm_pmcs.status,
		m_sZone,
		reading_alarm_pmcs.UMH_send_flag,
		reading_alarm_pmcs.sDup);

/*   	pList->InsertItem(nSel, bCurColor,
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.detectDate),
		CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.clearTime),
		reading_alarm_pmcs.alarm_id,
		reading_alarm_pmcs.alarm_description,
		reading_alarm_pmcs.status,
		reading_alarm_pmcs.UMH_send_flag,
		reading_alarm_pmcs.sDup);

*/
	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CReadingView::InsertRecord(Reading_Alarm_Fire reading_alarm_fire)
{
	CReportCtrl *pList=&m_ReadingList;
	int nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();
	nArrayCount = nArrayCount -1;
	int nSel = 0;

	COLORREF bCurColor;
	// Search current tech alarm list,
	int index(-1);
	bool bRes = SearchReadingAlarmViewList(reading_alarm_fire.alarm_id, index);
	// if found, replace current tech alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if ( (reading_alarm_fire.status == "OPEN") && (reading_alarm_fire.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);

		pFrame->SetFire(true);
		pFrame->SetFireMsg(true, "CTE");
	}

	else
	{
		bCurColor = RGB(0,0,0);
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_fire.zoneId);

   		pList->InsertItem(nSel, bCurColor,
			CMappingBuffer::ConvertTimeToString(reading_alarm_fire.detectDate),
			CMappingBuffer::ConvertTimeToString(reading_alarm_fire.clearTime),
			reading_alarm_fire.alarm_id,
			reading_alarm_fire.alarm_description,
			reading_alarm_fire.status,
			m_sZone,
			reading_alarm_fire.UMH_send_flag,
			reading_alarm_fire.sDup);
/*
		pList->InsertItem(nSel, bCurColor,
			CMappingBuffer::ConvertTimeToString(reading_alarm_fire.detectDate),
			CMappingBuffer::ConvertTimeToString(reading_alarm_fire.clearTime),
			reading_alarm_fire.alarm_id,
			reading_alarm_fire.alarm_description,
			reading_alarm_fire.status,
			reading_alarm_fire.UMH_send_flag,
			reading_alarm_fire.sDup);
*/

	pList->MoveToTop(nSel);

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}
void CReadingView::OnEnvironMListFilter()
{
	CReportCtrl *pList=&m_ReadingList;
	CEnvironMeasureListDlg EnvironFilterDlg;

	if (EnvironFilterDlg.DoModal()==IDOK)
	{
		pList->DeleteAllItems();
		SetEMASEqtFlag();
		DisplayFilterResult();
	}

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}

void CReadingView::StatusToWithoutAck(const char *alarm_id, long clear_date,const char * status)
{
	CReportCtrl *pList=&m_ReadingList;

	int nListCount=pList->GetItemCount();

	if (nListCount <= 0)
	{
		return;
	}

	int nCount=0;
	for (int nItem=0;nItem<nListCount;nItem++)
	{
		if (pList->GetItemText(nItem, T_COLUMN_ID) == alarm_id)
		{
			pList->SetItemColor(nItem,RGB(0,0,0));
			pList->SetItemText(nItem, T_COLUMN_END_TIME, CMappingBuffer::ConvertTimeToString(clear_date));
			pList->SetItemText(nItem,T_COLUMN_STATUS,status);
			break;
		}
	}
}

void CReadingView::StatusToAck(const char *alarm_id, long ack_date, const char * status)
{
	CReportCtrl *pList=&m_ReadingList;

	int nListCount= pList->GetItemCount();

	if (nListCount <= 0)
	{
		return;
	}

	for (int nItem=0;nItem<nListCount;nItem++)
	{
		if (pList->GetItemText(nItem, T_COLUMN_ID) == alarm_id)
		{
			pList->SetItemColor(nItem, RGB(0,0,0));
			pList->SetItemText(nItem,T_COLUMN_STATUS,status);
			break;
		}
	}
}

void CReadingView::StatusToClose(const char *alarm_id, long clear_time, const char * status)
{
	CReportCtrl *pList=&m_ReadingList;

	int nArrayCount=pList->GetItemCount();

	if (nArrayCount <= 0)
	{
		return;
	}
	int nCount=0;
	for (int nItem=0;nItem<nArrayCount;nItem++)
	{
		if (pList->GetItemText(nItem, T_COLUMN_ID) == alarm_id)
		{
			pList->SetItemText(nItem,T_COLUMN_STATUS, status);
			pList->SetItemText(nItem,T_COLUMN_END_TIME, CMappingBuffer::ConvertTimeToString(clear_time));
			if (clear_time > 0)
				pList->SetItemColor(nItem, RGB(0,0,0));
			break;
		}
	}
}

void CReadingView::OnViewgis()
{
	if (pFrame->bSocketConnected)//if GIS is ready
	{
		bool bFound(false);
		CReportCtrl *pList=&m_ReadingList;
		GisProtocol::SendGisTAlarmPos stSendGisTAPos;
		int i(-1);
		int nSel = pList->GetFirstSelectedItem();
		if (nSel < 0)
		{
			return;
		}
		
		CString sAlarm_ID = pList->GetItemText(nSel, T_COLUMN_ID);
		
		CString sSource = sAlarm_ID.Left(2);
		
		CString sEqtID, sAlarmType;
		
		sSource.MakeUpper();
		
		sAlarmType = sAlarm_ID.Left(8);
		sAlarmType = sAlarmType.Right(3); // Determine if this is PMCS or Fire Alarm
		sAlarmType.MakeUpper();
		
		if (sSource.Compare("EM") == 0)
		{
			if (sAlarmType.CompareNoCase("FIR") == 0)
			{
				for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize(); i++)
				{
					if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].equipmentId;
						break;
					}
				}
			}
			else
			{
				for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize(); i++)
				{
					if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
					{
						sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].equipmentId;
						break;
					}
				}
			}
		}//end if == EM
		
		if (sSource.Compare("FC") == 0)
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}//end if = FC
		
		if (sSource.Compare("WV") == 0)						//WangDa added for WVT version
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		
		if (sSource.Compare("SG") == 0)						//Zhenbiao added for SGT version
		{
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		/* ver 6.34 - enble view Call-in alarm on GIS map */
		if(sSource.Compare("CI") == 0)
		{
			//search fire buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].equipmentId;
					break;
				}
			}
			
			//search PMCS buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].equipmentId;
					break;
				}
			}
			
			//search FCT reading buffer
			for (i=0; i<pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize(); i++)
			{
				if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == sAlarm_ID)
				{
					sEqtID = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].equipmentId;
					break;
				}
			}
		}
		///////////////////////////////////////////////////////////////////////////////////////
		
		//	ASSERT(sEqtID == ""); /* Verify if the Tech Alarm ID is found in the local buffer */
		
		stSendGisTAPos.sEqtID = sEqtID;
		
		if (sSource.Compare("EM") == 0) {
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("EMAS" , stSendGisTAPos);
		}
		else if (sSource.Compare("WV") == 0)					//WangDa added for WVT version
		{
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("WVT",stSendGisTAPos);
		}
		else if (sSource.Compare("SG") == 0)					//Zhenbiao added for SGT version
		{
			if ( pFrame->m_pConnectedSock != NULL)
				pFrame->m_pConnectedSock->SendTechnicalAlarmPos("SGT",stSendGisTAPos);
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

void CReadingView::DeleteClosedReadingAlarms()
{
	CReportCtrl *pList = &m_ReadingList;

   CIWErrorLog log;
   CString sInfo,sMsg;
   CString sStatus, alarm_id, sHeader,sFlag;
   int nItem;
   int nArrayCount;
try
{
	nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

	for (nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		sFlag = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].UMH_send_flag;
        if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].status == "CLOSED"
			&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0) ) {
			time_t tm;
			time(&tm);
			// one hour later
			// delete immediately
		//	if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].clearTime + 60*60 < tm) {
		//	if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].clearTime <= tm)
			{
#ifdef ENABLE_LOG
				//remove the alarm record in local buffer

				sInfo = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].alarm_id;
				long clrDate = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].clearTime;
				sMsg.Format("Reading alarm: %s, Clear Time: %s",sInfo,CMappingBuffer::ConvertTimeToString(clrDate));
				log.InsertLog(_T("PMCS alarm"), sMsg, _T("\n"));
#endif

				//remove the alarm record in local buffer
				CString alarm_id = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[nItem].alarm_id;
				pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.RemoveAt(nItem);

				//remove the alert record in report list
				int cnt = pList->GetItemCount();
				for (int i = 0; i < cnt; i++) {
					if (alarm_id == pList->GetItemText(i, T_COLUMN_ID)) {
						pList->DeleteItem(i);
						int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
						break;
					}
				}
			}
		}
	}
}
catch(...)
 {
	 log.InsertExceptionError(_T("CReadingView::DeleteClosedReadingAlarms()"), _T("Exception occur in Block 1"));
	  log.InsertLog(_T("Exception"), sMsg, _T("\n"));
}
	//////////////////////////////////////////////////////////////////////////
	//					Fire Alarm
	//////////////////////////////////////////////////////////////////////////
try
{
	nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();

	for (nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		sFlag = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].UMH_send_flag;
        if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].status == "CLOSED"
			&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0) ) {
			time_t tm;
			time(&tm);
			// one hour later
			if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].ackTime <= tm) {
				//remove the alarm record in local buffer
#ifdef ENABLE_LOG
				//remove the alarm record in local buffer

				sInfo = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].alarm_id;
				long clrDate = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].clearTime;
				sMsg.Format("Reading alarm: %s, Clear Time: %s",sInfo,CMappingBuffer::ConvertTimeToString(clrDate));
				log.InsertLog(_T("fires alarm"), sMsg, _T("\n"));
#endif

				CString alarm_id = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[nItem].alarm_id;
				pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.RemoveAt(nItem);

				//remove the alert record in report list
				int cnt = pList->GetItemCount();
				for (int i = 0; i < cnt; i++) {
					if (alarm_id == pList->GetItemText(i, T_COLUMN_ID)) {
						pList->DeleteItem(i);
						int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
						break;
					}
				}
			}
		}
	}

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}
catch(...)
 {
	  	log.InsertExceptionError(_T("CReadingView::DeleteClosedReadingAlarms()"), _T("Exception occur in Block 2"));
      	  log.InsertLog(_T("Exception"), sMsg, _T("\n"));
}

	//////////////////////////////////////////////////////////////////////////
	//					ST Alarm
	//////////////////////////////////////////////////////////////////////////
try
{
	nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();

	for (nItem = nArrayCount - 1; nItem >= 0; nItem--)
	{
		sFlag = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].UMH_send_flag;
        if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].status == "CLOSED"
			&& (sFlag.CompareNoCase("N") == 0 || sFlag.CompareNoCase("S") == 0) ) {
			time_t tm;
			time(&tm);
			// one hour later
			if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].ackTime <= tm) {
				//remove the alarm record in local buffer
#ifdef ENABLE_LOG
				//remove the alarm record in local buffer

				sInfo = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].alarm_id;
				long clrDate = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].clearTime;
				sMsg.Format("Reading alarm: %s, Clear Time: %s",sInfo,CMappingBuffer::ConvertTimeToString(clrDate));
				log.InsertLog(_T("fire alarm"), sMsg, _T("\n"));
#endif

				CString alarm_id = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[nItem].alarm_id;
				pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.RemoveAt(nItem);

				//remove the alert record in report list
				int cnt = pList->GetItemCount();
				for (int i = 0; i < cnt; i++) {
					if (alarm_id == pList->GetItemText(i, T_COLUMN_ID)) {
						pList->DeleteItem(i);
						int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
						break;
					}
				}
			}
		}
	}

	int nRec = m_ReadingList.GetItemCount();
	m_sCount.Format("%d", nRec);
	UpdateData(FALSE);
}
catch(...)
 {
	  	log.InsertExceptionError(_T("CReadingView::DeleteClosedReadingAlarms()"), _T("Exception occur in Block 2"));
      	  log.InsertLog(_T("Exception"), sMsg, _T("\n"));
}
}

bool CReadingView::SearchReadingAlarmViewList(CString sID, int &index)
{
	CReportCtrl *pList=&m_ReadingList;
	CString tAlarmID;
	int nRec = pList->GetItemCount();
	if (nRec <=0)
	{
		return false;
	}

	for (int i=0;i<nRec; i++)
	{
		tAlarmID = pList->GetItemText(i, T_COLUMN_ID);
		if (tAlarmID == sID)
		{
			index = i;
			return true;
		}
	}

	return false;
}

void CReadingView::SetEMASEqtFlag()
{
	// Equipment
	CString sEqType, sTest;
	int nBufSize = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();
	for (int i=0; i<nBufSize;i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id.GetLength() > 10)
		{
			sEqType = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id;

			if (sEqType.Mid(0,2) == "CI") {
				sEqType = "cipmcs";
			}
			else {
             //////////////////////////////////// Not Call in Alarm
		     	sEqType = sEqType.Mid(5,3);
            }

			for (int k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].bEquip = false;
					}
				}
				else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].bEquip = false;
					}
			}
           ///////////////////////////
		}
	}

////////////////////// Fire ///////////////////////////////////////////////

	nBufSize = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();
	for ( i=0; i<nBufSize;i++)
	{
			sEqType = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].alarm_id;

			if (sEqType.Mid(0,2) == "CI") {
				sEqType = "cifire";
			}
			else {
             //////////////////////////////////// Not Call in Alarm
		     	sEqType = sEqType.Mid(5,3);
            }

			for (int k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].bEquip = false;
					}
				}
				else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].bEquip = false;
					}
			}
	}
           ///////////////////////////

///////////////////// ST Reading Alarm ///////////////////////////////////////////////
    int iPos;
	CString sEquipmentId, sAlarmCode;
	nBufSize = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();
	for ( i=0; i<nBufSize;i++)
	{
			sEqType = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id;

			if (sEqType.Mid(0,2) == "CI") {
				sEqType = "cist";
			}
			else {
             //////////////////////////////////// Not Call in Alarm

				sEquipmentId = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].equipmentId;
				sAlarmCode = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarmCode;
				if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].zoneId == FCT_ZONE)
				{
					if (pApp->pReadingAlarmHandling->isFCTESSFireAlarm(sEquipmentId,sAlarmCode) || pApp->pReadingAlarmHandling->isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode))
					{
						sEqType = "FCT_Fire";
					}
					else {
						sEqType = "FCT_Reading";
					}
				}
				else if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].zoneId == WVT_ZONE) //Zhenbiao updated
				{					//WangDa added for WVT version
					if (pApp->pReadingAlarmHandling->isWVTESSFireAlarm(sEquipmentId,sAlarmCode) || pApp->pReadingAlarmHandling->isWVTTunnelFireAlarm(sEquipmentId,sAlarmCode))
					{
						sEqType = "WVT_Fire";
					}
					else {
						sEqType = "WVT_Reading";
					}
				}
				else				//Zhenbiao added for SGT version
				{
					if (pApp->pReadingAlarmHandling->isSGTESSFireAlarm(sEquipmentId,sAlarmCode) || pApp->pReadingAlarmHandling->isSGTTunnelFireAlarm(sEquipmentId,sAlarmCode))
					{
						sEqType = "SGT_Fire";
					}
					else {
						sEqType = "SGT_Reading";
					}
				}

            }

			for (int k=0; k<CEnvironMeasureListDlg::EmasEqtC.GetSize(); k++)
			{
				if (CEnvironMeasureListDlg::EmasEqtC[k].nStatus == 1)
				{
					sTest = CEnvironMeasureListDlg::EmasEqtC[k].sAbbrev;
					if (sTest.Compare(sEqType) == 0)
					{
						pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].bEquip = true;
						break;
					}
					else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].bEquip = false;
					}
				}
				else
					{
						pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].bEquip = false;
					}
			}
	}
           ///////////////////////////
}

void CReadingView::DisplayFilterResult()
{
	int nPMCS_Size(-1);
	nPMCS_Size = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

	for (int i=0; i<nPMCS_Size; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.ElementAt(i).bEquip == true)
		{
			InsertRecord(pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.ElementAt(i));
		}
	}

	int nFire_Size(-1);
	nFire_Size = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();

	for (i=0; i<nFire_Size; i++)
	{
	   	if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.ElementAt(i).bEquip == true)
		{
	     InsertRecord(pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.ElementAt(i));
		}
	}

	int nST_Size(-1);
	nST_Size = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();

	for (i=0; i<nST_Size; i++)
	{
	   	if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).bEquip == true)
		{
	     InsertRecord(pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i));
		}
	}

//	pFrame->SetAlarm(SearchOpenPMCSAlarmBuffer());
}

bool CReadingView::IsZoneOperatorValid()
{
	CFunctionControl	func_ctrl;
	bool	bRes = false, bRes0 = false, bRes1 = false;

	/* judge Zone based first */
	if (func_ctrl.IsZoneBased() == FALSE)
	// Not Zone based
	{
		return true;
	}

	else // if zone based
	{
		bRes0 = func_ctrl.IsZoneMatched(TUNNEL_ZONE);
		bRes1 = func_ctrl.IsZoneMatched(1);
		bRes  = (bRes0 || bRes1);
	}

	return bRes;
}

void CReadingView::EMASBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") ==0)
	{
		m_ReadingListAckBtn.EnableWindow(TRUE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(TRUE);
		return;
	}

	/*
		if current status already CLOSED, don't allow clear again
	*/

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
}

void CReadingView::STBtnStatus(CString sStatus)
{
	if (sStatus.CompareNoCase("OPEN") ==0)
	{
		m_ReadingListAckBtn.EnableWindow(TRUE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
	if (sStatus.CompareNoCase("ACK") == 0)
	{
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(TRUE);
		return;
	}

	/*
		if current status already CLOSED, don't allow clear again
	*/

	if (sStatus.CompareNoCase("CLOSED") == 0)
	{
		m_ReadingListAckBtn.EnableWindow(FALSE);
		m_ReadingListClearBtn.EnableWindow(FALSE);
		return;
	}
}

/* Search the Fire Alarm buffer to know if the beacon still needs to blink */
bool CReadingView::SearchOpenFireAlarmBuffer()
{
	bool bSearchRes(false);
	int nSize = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();
	CString sEquipmentId, sAlarmCode;
	int i;
//	if (nSize <=0) /* if buffer is empty */
//	{
//		return false;
//	}

	for (i=0; i<nSize; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.ElementAt(i).status.CompareNoCase("OPEN") == 0)
		{
			bSearchRes = true;
			return bSearchRes;
		}
	}

	int nSizeST = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();		//WVT is not included
    for (i=0; i<nSizeST; i++)														//WVT and SGT is added - Zhenbiao
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).status.CompareNoCase("OPEN") == 0)
		{
			sAlarmCode = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).alarmCode;
			sEquipmentId = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).equipmentId;
			if (pApp->pReadingAlarmHandling->isFCTESSFireAlarm(sEquipmentId,sAlarmCode) 
				|| pApp->pReadingAlarmHandling->isFCTTunnelFireAlarm(sEquipmentId,sAlarmCode)
				|| pApp->pReadingAlarmHandling->isWVTESSFireAlarm(sEquipmentId,sAlarmCode)
				|| pApp->pReadingAlarmHandling->isWVTTunnelFireAlarm(sEquipmentId,sAlarmCode)
				|| pApp->pReadingAlarmHandling->isSGTESSFireAlarm(sEquipmentId,sAlarmCode)
				|| pApp->pReadingAlarmHandling->isSGTTunnelFireAlarm(sEquipmentId,sAlarmCode)) {
			    bSearchRes = true;
			    break;
			}
		}
	}

	return bSearchRes;
}

/* Search the PMCS Alarm buffer to know if the beacon still needs to blink */
/* Currently this function is not enabled */
bool CReadingView::SearchOpenPMCSAlarmBuffer()
{
	bool bSearchRes(false);
	int nSize = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

	if (nSize <=0) /* if buffer is empty */
	{
		return false;
	}

	for (int i=0; i<nSize; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.ElementAt(i).status.CompareNoCase("OPEN") == 0)
		{
			bSearchRes = true;
			break;
		}
	}

	return bSearchRes;
}

void CReadingView::ReloadReadingAlarm()
{
	CReportCtrl *pList=&m_ReadingList;

	pList->SetRedraw(FALSE);
	pList->DeleteAllItems();

	pApp->pReadingAlarmHandling->GetCurrentReadingAlarm();

	pList->SetRedraw(TRUE);
}

void CReadingView::OnRclickReadingList(NMHDR* pNMHDR, LRESULT* pResult)
{
	CReportCtrl *pList=&m_ReadingList;

	CPoint ptCursor;
	GetCursorPos(&ptCursor);
	CMenu oPupUpMenu;
	bool bCondition(false), bPublicCondition(false);

	oPupUpMenu.LoadMenu(IDR_READING_ALARM_LIST_POPUP);
	oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_GRAYED);
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
		return;

	// check whether disable or enable UMH menu
	bCondition = CheckSentToUMHMenu(nSel);

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		if (bCondition)
		{
			oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_DISABLED);					//WangDa modified for WVT version
			oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_GRAYED);
		}
		break;
	case FALLBACK_MODE:
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_DISABLED);
		// fallback mode,  this function has been grayed out
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_GRAYED);
		break;
	}

	int nCount = 0;
	nCount = pList->GetSelectedCount();
	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

	// if operator is not zone valid, or multiple select equipments
	if ( (!IsZoneOperatorValid()) ||(nCount > 1) )
	{
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_FAX, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_PAGE, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_SENDTO_UMH, MF_GRAYED);
	}

	//check whether disable or enable the FAX, SMS menu
	CFunctionControl mFunctionControl;
	BOOL bTA = mFunctionControl.IsFunctionValid("SEND_TA_FAX_PAGING");
	if (!bTA) {
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_FAX, MF_GRAYED);
		oPupUpMenu.EnableMenuItem(ID_READINGALARM_PAGE, MF_GRAYED);
	}

	CMenu * pmnuContext = oPupUpMenu.GetSubMenu(0);
	if(pmnuContext)
		pmnuContext->TrackPopupMenu(
			TPM_LEFTALIGN|TPM_RIGHTBUTTON,
			ptCursor.x,ptCursor.y,
			this,
			NULL);

	*pResult = 0;
}

BOOL CReadingView::OnCommand(WPARAM wParam, LPARAM lParam)
{
	int i=0;

	if ((wParam != IDS_MENU_ITEM_FAX) && (wParam != IDS_MENU_ITEM_PAGER))
	{
		return CResizableFormView::OnCommand(wParam, lParam);
	}

	else
	{
		if (wParam == IDS_MENU_ITEM_FAX)
		{
			// TODO: Add your command handler code here
			// Get the technical alarm ID
			i = m_ReadingList.GetFirstSelectedItem();
			CString sAlarmID = m_ReadingList.GetItemText(i, T_COLUMN_ID);
			CFaxTemplateForm::m_nTAID = sAlarmID;
			CString sHeader = sAlarmID.Left(5);
			sHeader = sHeader.Right(3);

			if (sHeader.CompareNoCase("FIR") == 0)
				CFaxTemplateForm::m_FaxType="RF"; // Fire alarm
			else
				CFaxTemplateForm::m_FaxType="RA";

			CFaxTemplateForm::m_bDirectSend = false;

			if(pFrame->m_pFaxTemplateForm==NULL)
			{
				pApp->LaunchView("FaxTemplate");
			}
			else
			{
				pFrame->MDIActivate(pFrame->m_pFaxTemplateForm);
				pFrame->m_pFaxTemplateForm->ShowWindow(SW_RESTORE);
			}
		}

		if (wParam == IDS_MENU_ITEM_PAGER)
		{
			CMessagingSvcDlg dlg;
			// Get the technical alarm ID
			i = m_ReadingList.GetFirstSelectedItem();
			CMessagingSvcDlg::m_nTAID = m_ReadingList.GetItemText(i, T_COLUMN_ID);
			CMessagingSvcDlg::m_MsgType = "TA";
			dlg.DoModal();
		}
	}
	return TRUE;
}

void CReadingView::OnFilePrintReport()
{
	m_PrntReport.bSetListColumn = FALSE;
	m_PrntReport.SetPrintOrientation(LANDSCAPE);

	//CResizableFormView::OnFilePrintPreview();
	CResizableFormView::OnFilePrint();
}

BOOL CReadingView::OnPreparePrinting(CPrintInfo* pInfo)
{
	return CResizableFormView::DoPreparePrinting(pInfo);
}

void CReadingView::OnPrint(CDC* pDC, CPrintInfo* pInfo)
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
		stColumn.iTab = 110;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "End Time";
		stColumn.iTab = 110;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Alarm ID";
		stColumn.iTab = 120;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Description";
		stColumn.iTab = 200;
		aColumnList.Add(stColumn);
		stColumn.sColumn = "Status";
		stColumn.iTab = 60;
		aColumnList.Add(stColumn);

		m_PrntReport.SetListColumn(pDC, pInfo, &aColumnList);
	}

	//data
	if (m_PrntReport.bSetListColumn == TRUE) {
		m_PrntReport.PrintListColumn(pDC, pInfo);

		CReportCtrl *pList = &m_ReadingList;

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

void CReadingView::OnBeginPrinting(CDC* pDC, CPrintInfo* pInfo)
{
	CReportCtrl *pList = &m_ReadingList;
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

void CReadingView::OnHelp()
{
	HWND hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH,
				HH_DISPLAY_TOPIC,
				NULL);
	hwnd =
		HtmlHelp(::GetDesktopWindow(),
				CGlobeVar::CCM_HELP_FILE_PATH + "::IW Help/environment.htm",
				HH_DISPLAY_TOPIC,
				NULL) ;
		// TODO: Add your command handler code here
}

bool CReadingView::CheckSentToUMHMenu(int nSel)
{
	CReportCtrl *pList = &m_ReadingList;
	CString alarm_state = pList->GetItemText(nSel, STATUS_POS);
	CString alarm_flag = pList->GetItemText(nSel, FLAG_POS);
	bool res(false);

	//check profile
	CFunctionControl m_FunctionControl;

	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		if (m_FunctionControl.IsFunctionValid("MANAGE_READING_ALARM") == FALSE)
		return false;
		break;
	case FALLBACK_MODE:
		return false;
		break;
	}

	// check the combined status and flag.
	if(
		(alarm_state.CompareNoCase("ACK") == 0 && alarm_flag.CompareNoCase("N") == 0 )
		||
		(alarm_state.CompareNoCase("CLOSED") == 0 && alarm_flag.CompareNoCase("N") == 0 )
	  )
		{
			res = true;
		}

	return res;
}

void CReadingView::SetUMHFlag(CString sCur, CString sNew)
{
// update the buffer first
   CIWErrorLog log;
   log.InsertLog(_T("UMH"), _T("CReadingView::SetUMHFlag"), _T("start"));
   int nSize;
   CString sTemp;
   sTemp.Format("current status: %s, new status: %s", sCur, sNew);
   log.InsertLog(_T("UMH"), _T("CReadingView::SetUMHFlag"), sTemp);

   nSize = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

   // update the PMCS Buffer
   for (int i=0; i<nSize; i++)
   {
	   if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
	   {
		   pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.ElementAt(i).UMH_send_flag = sNew;
	   }
   }

   // update the Fire Buffer
   nSize = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();

   for (i=0; i<nSize; i++)
   {
	   if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
	   {
		   pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.ElementAt(i).UMH_send_flag = sNew;
	   }
   }

     // update the Fire Buffer
   nSize = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();

   for (i=0; i<nSize; i++)
   {
	   if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).UMH_send_flag.CompareNoCase(sCur) == 0)
	   {
		   pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.ElementAt(i).UMH_send_flag = sNew;
	   }
   }

	// update the List
	nSize = m_ReadingList.GetItemCount();
	CString sFlag;
	for (i = 0; i<nSize; i++)
	{
		sFlag = m_ReadingList.GetItemText(i, FLAG_POS);

		if (sFlag.CompareNoCase(sCur) == 0)
		{
			m_ReadingList.SetItemText(i, FLAG_POS, sNew);
		}
	}

	log.InsertLog(_T("UMH"), _T("CReadingView::SetUMHFlag"), _T("end"));
}

void CReadingView::OnReadingalarmFax()
{
	int i=0;
    CString sAlarmID;
	// TODO: Add your command handler code here
	i = m_ReadingList.GetFirstSelectedItem();
	sAlarmID = m_ReadingList.GetItemText(i, ALARM_ID_POS);
	CFaxTemplateForm::m_nTAID = sAlarmID ;

	CString sHeader = sAlarmID.Left(5);
	sHeader = sHeader.Right(3);
	if (sHeader.CompareNoCase("FIR") == 0)
	      CFaxTemplateForm::m_FaxType="RF"; // Fire alarm
	else
	      CFaxTemplateForm::m_FaxType="RA";

	CFaxTemplateForm::m_bDirectSend = false;

	if(pFrame->m_pFaxTemplateForm==NULL)
	{
		pApp->LaunchView("FaxTemplate");
	}
	else
	{
		pFrame->MDIActivate(pFrame->m_pFaxTemplateForm);
		pFrame->m_pFaxTemplateForm->ShowWindow(SW_RESTORE);
	}
}

void CReadingView::OnReadingalarmPage()
{
	// TODO: Add your command handler code here
	int i;
	CMessagingSvcDlg dlg;
	i = m_ReadingList.GetFirstSelectedItem();
	CMessagingSvcDlg::m_nTAID = m_ReadingList.GetItemText(i, T_COLUMN_ID);
	CMessagingSvcDlg::m_MsgType = "TA";
	dlg.DoModal();
}

void CReadingView::OnReadingalarmSendtoUmh()
{
	// TODO: Add your command handler code here
	int nArrayCount;

	 UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	 CReportCtrl *pList=&m_ReadingList;

	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

		nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();

		for (int i=0;i<nArrayCount; i++)
		{
			if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].alarm_id == tAlarmID)
			{
                if (tAlarmID.Left(2).CompareNoCase("CI")== 0){
                pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
				pdlg->SetType(SEND_READINGALARM_FIRE_CI_UMH);
				}
				else
			    pdlg->SetType(SEND_READINGALARM_FIRE_UMH);

				pdlg->reading_alarm_fire = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i];
				pdlg->SetFailureClass(pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].reported_failure_class);

				break;
			}
		}

        nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

		for ( i=0;i<nArrayCount; i++)
		{
			if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id == tAlarmID)
			{
				if (tAlarmID.Left(2).CompareNoCase("CI")== 0){
				   pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
		    	   pdlg->SetType(SEND_READINGALARM_PMCS_CI_UMH);
				}
				else
                 pdlg->SetType(SEND_READINGALARM_PMCS_UMH);

				pdlg->reading_alarm_pmcs = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i];
				pdlg->SetFailureClass(pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].reported_failure_class);
				break;
			}
		}

		nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();

		for ( i=0;i<nArrayCount; i++)
		{
			if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == tAlarmID)
			{
				if (tAlarmID.Left(2).CompareNoCase("CI")== 0){
				   pdlg->SetSaveButton(IsItemAllowSaveAgain(nSel));
		    	   pdlg->SetType(SEND_READINGALARM_ST_CI_UMH);
				}
				else
                 pdlg->SetType(SEND_READINGALARM_ST_UMH);

				pdlg->reading_alarm_st = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i];
				pdlg->SetFailureClass(pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].reported_failure_class);
				break;
			}
		}

		pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
		pdlg->ShowWindow(SW_SHOW);

		return;
}

BOOL CReadingView::IsItemAllowSaveAgain(int nSel)
{
	CReportCtrl *pList=&m_ReadingList;

	CString status = pList->GetItemText(nSel, STATUS_POS);
	CString flag = pList->GetItemText(nSel, FLAG_POS);

	if(
		(status.CompareNoCase("Ack") == 0)
		&&
		(flag.CompareNoCase("N") == 0)
		)
		return TRUE;
	else
		return FALSE;
}

void CReadingView::OnUpdateReadingalarmSendtoUmh(CCmdUI* pCmdUI)
{
	// TODO: Add your command update UI handler code here
		CFunctionControl m_FunctionControl;
	switch(pApp->nCurrentWorkMode)
	{
	case PLATFORM_MODE:
		pCmdUI->Enable(m_FunctionControl.IsFunctionValid("MANAGE_READING_ALARM"));
		break;
	case FALLBACK_MODE:
		pCmdUI->Enable(FALSE);
		break;
	}
}

void CReadingView::OnDblclkReadingList(NMHDR* pNMHDR, LRESULT* pResult)
{
	// TODO: Add your control notification handler code here
	CReportCtrl *pList=&m_ReadingList;
	int nSel= pList->GetNextItem(-1, LVNI_SELECTED);

	if (nSel < 0)
	{
		return ;
	}

	CString tAlarmID = pList->GetItemText(nSel, ALARM_ID_POS);

    ShowReadingAlarmDetail(tAlarmID);

	*pResult = 0;
}

void CReadingView::ShowReadingAlarmDetail(CString tAlarmID)
{
	int nArrayCount ;
	UMHCallInDlg *pdlg = new UMHCallInDlg(this);

	nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer.GetSize();

	for (int i=0;i<nArrayCount; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i].alarm_id == tAlarmID)
		{
			if (tAlarmID.Left(2).CompareNoCase("CI") == 0)
			pdlg->SetType(UMH_CALLIN_READINGALARM_FIRE);
			else
			pdlg->SetType(UMH_READINGALARM_FIRE);

			pdlg->reading_alarm_fire = pApp->pReadingAlarmHandling->sReadingAlarmFireBuffer[i];
			break;
		}
	}

     nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer.GetSize();

	for (i=0;i<nArrayCount; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i].alarm_id == tAlarmID)
		{
			if (tAlarmID.Left(2).CompareNoCase("CI") == 0)
              pdlg->SetType(UMH_CALLIN_READINGALARM_PMCS);
            else
			   pdlg->SetType(UMH_READINGALARM_PMCS);

			pdlg->reading_alarm_pmcs = pApp->pReadingAlarmHandling->sReadingAlarmPMCSBuffer[i];
			break;
		}
	}

	 nArrayCount = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer.GetSize();

	for (i=0;i<nArrayCount; i++)
	{
		if (pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i].alarm_id == tAlarmID)
		{
			if (tAlarmID.Left(2).CompareNoCase("CI") == 0)
              pdlg->SetType(UMH_CALLIN_READINGALARM_ST);
            else
			   pdlg->SetType(UMH_READINGALARM_ST);

			pdlg->reading_alarm_st = pApp->pReadingAlarmHandling->sReadingAlarmSTBuffer[i];
			break;
		}
	}

	pdlg->Create(IDD_DLG_UMH_CALL_IN, this);
	pdlg->ShowWindow(SW_SHOW);
}

// update the Reading Alarm List from UMH,
// State can be "N" not sent, "W" wating for ack, "S" Sent , "E" exception

void CReadingView::UpdateReadingAlarmListFromUMH(CString alarm_id, CString sState)
{
		int nSize = m_ReadingList.GetItemCount();
		CString list_alarm_id;
		for (int i=0; i<nSize; i++)
		{
			list_alarm_id = m_ReadingList.GetItemText(i, ALARM_ID_POS);

			if (list_alarm_id.CompareNoCase(alarm_id) == 0)
			{
				m_ReadingList.SetItemText(i, FLAG_POS, sState);
				break;
			}
		}
}

void CReadingView::OnRemoveSending()
{
	// TODO: Add your control notification handler code here
	CReportCtrl *pList=&m_ReadingList;
	int nSel = pList->GetNextItem(-1, LVNI_SELECTED);
	if (nSel < 0)
		return;

	int nCount = pList->GetSelectedCount();
	if (nCount > pApp->GetMaximumTechAlarmSel())
	{
		CString sMsg;
		sMsg.Format("Maximum number of alarms allowed for one time is: %d, please select less alarms!", pApp->GetMaximumTechAlarmSel());

		IWErrorMsgDlg dlg;
		dlg.m_sMsg = sMsg;
		dlg.DoModal();

		return;
	}

	SendMultitiRemoveSending();
}

void CReadingView::SendMultitiRemoveSending()
{
	CString m_ClrReadinglarmRec="";
	CReportCtrl *pList=&m_ReadingList;
	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();
    CIWErrorLog log;

	POSITION pos = pList->GetFirstSelectedItemPosition();

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);

		// TODO: Add your control notification handler code here

		CString temp = pList->GetItemText(nSel, ALARM_ID_POS);

		try{
			pClient->UMH_CancelSending(pApp->sUserID,temp);
		}

		catch(...)
		{
			CString sMsg;
			sMsg.Format("alarm id: %s",temp);
			log.InsertExceptionError(_T("CReaingView::SendMultitiRemoveSending"), sMsg);
		}
	}

	/* After clear is pressed, disable the clear button */
    	m_ReadingListClearBtn.EnableWindow(FALSE);
}

void CReadingView::SetRemoveSendingButtonStatus()
{
	CReportCtrl *pList=&m_ReadingList;

	CFunctionControl mFunctionControl;
	if (mFunctionControl.IsFunctionValid("REMOVE_UMH_SEND") == FALSE)
	{
		GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);
		return;
	}

	CString alarm_flag;
	POSITION pos = pList->GetFirstSelectedItemPosition();

	GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(TRUE);

	while (pos)
	{
		int nSel = pList->GetNextSelectedItem(pos);
		alarm_flag = pList->GetItemText(nSel, FLAG_POS);

		if (alarm_flag.CompareNoCase("E") != 0)
		{
			GetDlgItem(IDC_REMOVE_SENDING)->EnableWindow(FALSE);
			break;
		}
	}
}

bool CReadingView::isFloodAlarm(CString sAlarmId){
	sAlarmId.MakeUpper();
	return (sAlarmId.Find("AXTMS") >= 0 && sAlarmId.Find("DSB") >=0);
}

void CReadingView::InsertRecord(Reading_Alarm_ST reading_alarm_st)
{
	CReportCtrl *pList=&m_ReadingList;
	int nSel = 0;
	// Search current alarm list,
	int index(-1);

	COLORREF bCurColor;
	bool bRes = SearchReadingAlarmViewList(reading_alarm_st.alarm_id, index);
	// if found, replace current  alarm
	if (bRes == true)
	{
		pList->DeleteItem(index);
	}

	if ( (reading_alarm_st.status == "OPEN") && (reading_alarm_st.clearTime == 0) )
	{
		bCurColor = RGB(255,0,0);

		if(pApp->pReadingAlarmHandling->isFCTESSFireAlarm(reading_alarm_st.equipmentId , reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "FCT Plant");			//WangDa modified for WVT version
		}
		
		if(pApp->pReadingAlarmHandling->isWVTESSFireAlarm(reading_alarm_st.equipmentId , reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "WVT Plant");			//WangDa added for WVT version
		}
		if(pApp->pReadingAlarmHandling->isSGTESSFireAlarm(reading_alarm_st.equipmentId , reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "SGT Plant");			//Zhenbiao added for SGT version
		}
		if(pApp->pReadingAlarmHandling->isFCTTunnelFireAlarm(reading_alarm_st.equipmentId, reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "FCT Tunnel");			//WangDa modified for WVT version
		}
		if(pApp->pReadingAlarmHandling->isWVTTunnelFireAlarm(reading_alarm_st.equipmentId, reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "WVT Tunnel");			//WangDa added for WVT version
		}
		if(pApp->pReadingAlarmHandling->isSGTTunnelFireAlarm(reading_alarm_st.equipmentId, reading_alarm_st.alarmCode)){
			pFrame->SetFire(true);
			pFrame->SetFireMsg(true, "SGT Tunnel");			//Zhenbiao added for SGT version
		}
	}

	else
	{
		bCurColor = RGB(0,0,0);
	}

	CString m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_st.zoneId);
	CIWErrorLog log;

	//Temp implementation for SGT ISAT testing to filter SGT alarm for OCC
	//if (reading_alarm_st.zoneId != 83) {

		pList->InsertItem(nSel, bCurColor,
				CMappingBuffer::ConvertTimeToString(reading_alarm_st.detectDate),
				CMappingBuffer::ConvertTimeToString(reading_alarm_st.clearTime),
				reading_alarm_st.alarm_id,
				reading_alarm_st.alarm_description,
				reading_alarm_st.status,
				m_sZone,
				reading_alarm_st.UMH_send_flag,
				reading_alarm_st.sDup);

		int nRec = m_ReadingList.GetItemCount();
		m_sCount.Format("%d", nRec);
		UpdateData(FALSE);
// 	} else {
// 		//log.Message("CReadingView::InsertRecord-ignore", reading_alarm_st.alarm_id);
// 	}
}
