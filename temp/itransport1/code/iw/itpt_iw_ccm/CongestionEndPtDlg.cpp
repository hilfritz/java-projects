// CongestionEndPtDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CongestionEndPtDlg.h"
#include "SetTimeDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCongestionEndPtDlg dialog


CCongestionEndPtDlg::CCongestionEndPtDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CCongestionEndPtDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCongestionEndPtDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CCongestionEndPtDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCongestionEndPtDlg)
	DDX_Control(pDX, IDC_ROADNAME, m_roadName);
	DDX_Control(pDX, IDC_ENDTIME_BTN, m_endTimeBtn);
	DDX_Control(pDX, IDC_STARTTIME_BTN, m_startTimeBtn);
	DDX_Control(pDX, IDC_STARTTIME, m_startTime);
	DDX_Control(pDX, IDC_ENDTIME, m_endTime);
	DDX_Control(pDX, IDC_ENDPOINT, m_endPt);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCongestionEndPtDlg, CDialog)
	//{{AFX_MSG_MAP(CCongestionEndPtDlg)
	ON_BN_CLICKED(IDC_STARTTIME_BTN, OnStartTimeBtn)
	ON_BN_CLICKED(IDC_ENDTIME_BTN, OnEndTimeBtn)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCongestionEndPtDlg message handlers

BOOL CCongestionEndPtDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	m_startTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS);
	m_endTimeBtn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS);
	m_roadName.SetWindowText("AYE");
	m_endPt.SetWindowText("12.5");
	
	// TODO: Add extra initialization here
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CCongestionEndPtDlg::OnStartTimeBtn() 
{
	CTime myTime;
	CSetTimeDlg setTimeDlg;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		myTime = setTimeDlg.curTime;

		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_startTime.SetWindowText(strDate);
	}
}

void CCongestionEndPtDlg::OnEndTimeBtn() 
{
	CTime myTime;
	CSetTimeDlg setTimeDlg;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		myTime = setTimeDlg.curTime;

		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_endTime.SetWindowText(strDate);
	}
}

void CCongestionEndPtDlg::OnOK() 
{
	// TODO: Add extra validation here
	AfxMessageBox("Testing");
	CIWErrorLog log;
	log.InsertLog("CCongestionEndPointDlg","OnOK","Success");
	CDialog::OnOK();
}
