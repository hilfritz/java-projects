// MessageLogDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "MessageLogDlg.h"
#include "MessengerHandling.h"
#include "SetTimeDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CMessageLogDlg dialog

CMessageLogDlg::CMessageLogDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CMessageLogDlg::IDD, pParent), Start_Time_In_Secs(0), End_Time_In_Secs(0)
{
	//{{AFX_DATA_INIT(CMessageLogDlg)
	//}}AFX_DATA_INIT
}

void CMessageLogDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CMessageLogDlg)
	DDX_Control(pDX, IDC_STATUS, m_status);
	DDX_Control(pDX, IDC_LOG, m_log);
	DDX_Control(pDX, IDC_SRT_TIME, m_startTime);
	DDX_Control(pDX, IDC_EN_TME, m_endTime);
	DDX_Control(pDX, IDC_BTN_STIME, m_StartTimeBtn);
	DDX_Control(pDX, IDC_BTN_ETIME, m_EndTimeBtn);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CMessageLogDlg, CDialog)
	//{{AFX_MSG_MAP(CMessageLogDlg)
	ON_BN_CLICKED(IDC_SRT_TIME, OnStartTime)
	ON_BN_CLICKED(IDC_EN_TME, OnEndTime)
	ON_BN_CLICKED(IDC_BTN_STIME, OnBtnStartTime)
	ON_BN_CLICKED(IDC_BTN_ETIME, OnBtnEndTime)
	ON_BN_CLICKED(IDC_RETRIEVE, OnRetrieve)
	ON_WM_CTLCOLOR()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CMessageLogDlg message handlers

void CMessageLogDlg::OnStartTime()
{
	CTime myTime = Start_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK)
	{
		myTime = setTimeDlg.curTime;
		CString strDate;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_startTime.SetWindowText(strDate);
		Start_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CMessageLogDlg::OnEndTime()
{
	CTime myTime = End_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime;
		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_endTime.SetWindowText(strDate);
		//store date
		End_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void CMessageLogDlg::OnBtnStartTime()
{
	Start_Time_In_Secs = 0;
	CTime myTime = CTime::GetCurrentTime();
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_startTime.SetWindowText(strDate);
	UpdateData(TRUE);
	//	store date
	Start_Time_In_Secs = myTime.GetTime(); // time in second
}

void CMessageLogDlg::OnBtnEndTime()
{
	End_Time_In_Secs = 0;
	CTime myTime = CTime::GetCurrentTime();
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
	m_endTime.SetWindowText(strDate);
	UpdateData(TRUE);
	End_Time_In_Secs = myTime.GetTime(); // time in second
}

void CMessageLogDlg::OnRetrieve()
{
	m_status.SetWindowText("Status: Retrieving messages. Please wait...");
	CArray<MessageLog, MessageLog> logList;
	CMessengerHandling::GetLog(Start_Time_In_Secs, End_Time_In_Secs, logList);
	UpdateLog(logList);
	m_status.SetWindowText("Status: Ready");
}

HBRUSH CMessageLogDlg::OnCtlColor(CDC* pDC, CWnd* pWnd, UINT nCtlColor)
{
	HBRUSH hbr = CDialog::OnCtlColor(pDC, pWnd, nCtlColor);

	if ((pWnd->GetDlgCtrlID() == IDC_LOG ))
	{
		pDC->SetTextColor(RGB(0,0,0));
		pDC->SetBkColor(RGB(255,255,255));

		hbr = (HBRUSH)GetStockObject(WHITE_BRUSH);
	}
	return hbr;
}

BOOL CMessageLogDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	if (!m_StartTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
			||!m_EndTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS) )
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}
	m_status.SetWindowText("Status: Ready");

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CMessageLogDlg::UpdateLog(CArray<MessageLog, MessageLog>& logList)
{
	for (int i = 0; i < logList.GetSize(); ++i)
	{
		CString time = CMappingBuffer::ConvertTimeToString(logList[i].timeStamp);
		CString curMsg;
		m_log.GetWindowText(curMsg);
		CString appendedMsg = time + " - Message from " + logList[i].fromUser + " to " + logList[i].toUsers + " :\r\n" + logList[i].message; 
		if (curMsg == "")
			m_log.SetWindowText(appendedMsg);
		else
			m_log.SetWindowText(curMsg + "\r\n\r\n" + appendedMsg);
	}
}
