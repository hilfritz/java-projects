// SetTimeDlg.cpp : implementation file
//

#include "stdafx.h"
#include "SetTimeDlg.h"
#include "IW.h"
#include "MainFrm.h"	//*YL*

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSetTimeDlg dialog

CSetTimeDlg::CSetTimeDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CSetTimeDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CSetTimeDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT

	curTime = 0;
	pTime = NULL;
	m_TimerFormatNoSecond=false ;
}

void CSetTimeDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CSetTimeDlg)
	DDX_Control(pDX, IDC_DATETIMEPICKER2, m_time_picker2);
	DDX_Control(pDX, IDC_DATETIMEPICKER1, m_time_picker1);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CSetTimeDlg, CDialog)
	//{{AFX_MSG_MAP(CSetTimeDlg)
	ON_BN_CLICKED(IDNO, OnNo)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSetTimeDlg message handlers

//*YL*---------------------------------------------
void CSetTimeDlg::OnOK()
{
	//combine 2 date pickers' value into 1, and put it into *pTime

	BOOL flg_Input = FALSE;
	CTime date, time;

	//
	// The CTime class can be used till 2038/1/18.
	// Pls try to update this software before 2038... :)
	//

	//date range control
	COleDateTime dtMin;
	COleDateTime dtMax;
	dtMin = COleDateTime(1980, 1, 1, 0, 0, 0);
	dtMax = COleDateTime(2038, 1, 1, 0, 0, 0);
	m_time_picker1.SetRange(&dtMin, &dtMax);
	m_time_picker2.SetRange(&dtMin, &dtMax);

	DWORD flg_date = m_time_picker1.GetTime(date);
	DWORD flg_time = m_time_picker2.GetTime(time);

	if ((flg_date == GDT_VALID) && (flg_time == GDT_VALID)) {
		int yy = date.GetYear();
		int mm = date.GetMonth();
		int dd = date.GetDay();
		int h = time.GetHour();
		int m = time.GetMinute();
		int s = time.GetSecond();

	    if (m_TimerFormatNoSecond) s=0;

		if ((yy > 1980) && (yy < 2038)) {
		    CTime new_time(yy, mm, dd, h, m, s, -1);

			pTime = &new_time;
			*pTime = new_time;
			curTime = new_time;
			flg_Input = TRUE;
		}
	}

	if (flg_Input != TRUE) {
		// bad input
		CString strErr;
		strErr.Format("The entered date is not correct !");
		IWErrorMsgDlg ErrorDlg;
		ErrorDlg.m_sTitle = "Date Setting";
		ErrorDlg.m_sMsg = strErr;
		ErrorDlg.DoModal();
	}
	else {
		// good input
		CDialog::OnOK();
	}
}

BOOL CSetTimeDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();		//*YL*

	CPoint ptCursor;
	RECT rectMainFrame, rectMe;
	long x0, y0, scrn_x2, scrn_y2, width, height;
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	GetCursorPos(&ptCursor);
	x0 = ptCursor.x;
	y0 = ptCursor.y;

	pFrame->GetWindowRect(&rectMainFrame);
	scrn_x2 = rectMainFrame.right;
	scrn_y2 = rectMainFrame.bottom;

	GetWindowRect(&rectMe);
	width = rectMe.right - rectMe.left;
	height = rectMe.bottom - rectMe.top;

	if ((x0 + width) > scrn_x2) x0 -= x0 + width - scrn_x2;
	if ((y0 + height) > scrn_y2) y0 -= y0 + height - scrn_y2;

	MoveWindow(x0, y0, width, height);

//	m_time_picker1.SetFormat("dd/MM/yyyy");
	m_time_picker1.SetFormat("yyyy/MM/dd");

	if (pTime != NULL)
		m_time_picker1.SetTime(pTime);

	 // Modified by Yang xiaobo 20/01/2006 add Timer no second format
	if (m_TimerFormatNoSecond)
        m_time_picker2.SetFormat("HH:mm");
    else
	    m_time_picker2.SetFormat("HH:mm:ss"); // Modified by Yinghe, Convert to 24 Hour Time

	if (pTime != NULL)
		m_time_picker2.SetTime(pTime);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CSetTimeDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CSetTimeDlg::OnNo()
{
	CTime new_time(0);

	pTime = &new_time;
	*pTime = new_time;

	CDialog::OnOK();
}

void CSetTimeDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*
}
