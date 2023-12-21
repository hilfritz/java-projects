// ActionPlanScheduleDetailDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "ActionPlanScheduleDetailDlg.h"
#include "MainFrm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDetailDlg dialog


CActionPlanScheduleDetailDlg::CActionPlanScheduleDetailDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CActionPlanScheduleDetailDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CActionPlanScheduleDetailDlg)
	m_nMinute = 0;
	m_nHour = 0;
	m_nDay = 0;
	m_strDesc = _T("");
	//}}AFX_DATA_INIT
}


void CActionPlanScheduleDetailDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CActionPlanScheduleDetailDlg)
	DDX_Control(pDX, IDC_STARTTIME, m_StartTime);
	DDX_Text(pDX, IDC_EDIT_MINUTE, m_nMinute);
	DDV_MinMaxInt(pDX, m_nMinute, 0, 99999);
	DDX_Text(pDX, IDC_EDIT_HOUR, m_nHour);
	DDV_MinMaxInt(pDX, m_nHour, 0, 99999);
	DDX_Text(pDX, IDC_EDIT_DAY, m_nDay);
	DDV_MinMaxInt(pDX, m_nDay, 0, 99999);
	DDX_Text(pDX, IDC_EDIT_DESC, m_strDesc);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CActionPlanScheduleDetailDlg, CDialog)
	//{{AFX_MSG_MAP(CActionPlanScheduleDetailDlg)
	ON_EN_CHANGE(IDC_STARTTIME, OnChangeStarttime)
	ON_BN_CLICKED(IDC_STARTTIME, OnStarttime)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_ONETIME, OnPPScheduleFreqOneTime)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_MINUTE, OnPPScheduleFreqMinute)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_HOUR, OnPPScheduleFreqHour)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_DAY, OnPPScheduleFreqDay)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_SAT, OnPPScheduleFreqSat)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_SUNDAY, OnPPScheduleFreqSunday)
	ON_BN_CLICKED(IDC_PP_SCHEDULE_FREQ_WEEKDAYS, OnPPScheduleFreqWeekdays)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CActionPlanScheduleDetailDlg message handlers

// ------------------------------------------------------------------------- //
//       Initialization Functions for Schedule Detail Dialog
// ------------------------------------------------------------------------- //
BOOL CActionPlanScheduleDetailDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();

	if (m_iTypeSelect == 0) {
		OnPPScheduleFreqMinute();
		m_nMinute = m_iFrequency;
	}
	else if (m_iTypeSelect == 1) {
		OnPPScheduleFreqHour();
		m_nHour = m_iFrequency;
	}
	else if (m_iTypeSelect == 2) {
		OnPPScheduleFreqDay();
		m_nDay = m_iFrequency;
	}
	else if (m_iTypeSelect == 3){ 
		OnPPScheduleFreqOneTime();
	}

	/*ver 6.36*/
	else if (m_iTypeSelect == 4){ 
		OnPPScheduleFreqWeekdays();
	}
	else if (m_iTypeSelect == 5){ 
		OnPPScheduleFreqSat();
	}
	else { 
		OnPPScheduleFreqSunday();
	}
	/////////////////////////////

	m_StartTime.SetWindowText(m_strSelectedDate);
	UpdateData(FALSE);

	if (m_bImplementView == TRUE) {
		GetDlgItem(IDC_EDIT_DESC)->EnableWindow(FALSE);
		GetDlgItem(IDC_STARTTIME)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_ONETIME)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_MINUTE)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_HOUR)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_DAY)->EnableWindow(FALSE);
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_SAT)->EnableWindow(FALSE); /*ver 6.36*/
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_SUNDAY)->EnableWindow(FALSE); /*ver 6.36*/
		GetDlgItem(IDC_PP_SCHEDULE_FREQ_WEEKDAYS)->EnableWindow(FALSE); /*ver 6.36*/
		GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
		GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
		GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
		GetDlgItem(IDOK)->EnableWindow(FALSE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

// ------------------------------------------------------------------------- //
//       Functions for Time Edit
// ------------------------------------------------------------------------- //
void CActionPlanScheduleDetailDlg::OnStarttime() 
{
	CTime		myTime = m_tmStartTime;
	CSetTimeDlg	setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	if (setTimeDlg.DoModal() == IDOK) {

		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		
		if (myTime == 0) {
			m_strSelectedDate.Format("");
		}
		else {
			m_strSelectedDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());;
		}
		m_StartTime.SetWindowText(m_strSelectedDate);
		m_tmStartTime = myTime.GetTime();
	}
}

void CActionPlanScheduleDetailDlg::OnChangeStarttime() 
{
	// TODO: If this is a RICHEDIT control, the control will not
	// send this notification unless you override the CDialog::OnInitDialog()
	// function and call CRichEditCtrl().SetEventMask()
	// with the ENM_CHANGE flag ORed into the mask.
	// TODO: Add your control notification handler code here
	
}

// ------------------------------------------------------------------------- //
//       Functions for Button Control Selection
// ------------------------------------------------------------------------- //

/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqOneTime() 
{
	//CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_DAY, IDC_PP_SCHEDULE_FREQ_ONETIME);
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_ONETIME);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}

/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqMinute() 
{
	//CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_DAY, IDC_PP_SCHEDULE_FREQ_MINUTE);
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_MINUTE);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(TRUE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}

/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqHour() 
{
	//CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_DAY, IDC_PP_SCHEDULE_FREQ_HOUR);
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_HOUR);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(TRUE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}

/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqDay() 
{
	//CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_DAY, IDC_PP_SCHEDULE_FREQ_DAY);
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_DAY);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(TRUE);
}

void CActionPlanScheduleDetailDlg::OnOK() 
{
	UpdateData(TRUE);

	if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_ONETIME) == 1) {
		m_iTypeSelect = 3;
		m_iFrequency = 0;
	}
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_MINUTE) == 1) {
		m_iTypeSelect = 0;
		if (m_nMinute <= 0)
		{
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Time value is not valid!");
			ErrMsgDlg.DoModal();
			return;
		}
		m_iFrequency = m_nMinute;
	}
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_HOUR) == 1) {
		m_iTypeSelect = 1;

		if (m_nHour <= 0)
		{
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Time value is not valid!");
			ErrMsgDlg.DoModal();
			return;
		}

		m_iFrequency = m_nHour;
	}
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_DAY) == 1) {
		m_iTypeSelect = 2;

		if (m_nDay <= 0)
		{
			IWErrorMsgDlg	ErrMsgDlg;
			ErrMsgDlg.nType = 1;
			ErrMsgDlg.m_sTitle.Format("Error");
			ErrMsgDlg.m_sMsg.Format("Time value is not valid!");
			ErrMsgDlg.DoModal();
			return;
		}

		m_iFrequency = m_nDay;
	}
	
	/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_SUNDAY) == 1){
		m_iTypeSelect = 6;
		m_iFrequency = 0;
	}
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_WEEKDAYS) == 1){
		m_iTypeSelect = 4;
		m_iFrequency = 0;
	}
	else if (IsDlgButtonChecked(IDC_PP_SCHEDULE_FREQ_SAT) == 1){
		m_iTypeSelect = 5;
		m_iFrequency = 0; 
	}
	///////////////////////////////////////////////////////////////////

	if (m_strSelectedDate.Compare("") == 0) {
		IWErrorMsgDlg	ErrMsgDlg;
		ErrMsgDlg.nType = 1;
		ErrMsgDlg.m_sTitle.Format("Error");
		ErrMsgDlg.m_sMsg.Format("Please select a Start Time!");
		ErrMsgDlg.DoModal();
		return;
	}

	CDialog::OnOK();
}

void CActionPlanScheduleDetailDlg::OnCancel() 
{
	CDialog::OnCancel();
}

// ------------------------------------------------------------------------- //
//       Other Functions of the Action Plan Delay Dialog
// ------------------------------------------------------------------------- //
void CActionPlanScheduleDetailDlg::DoAction(CString sType, CString sCommand)
{
	// Load Type, Frequency and Date from sCommand
	int		i = 0, j = 0;
	char	szItem[20], szTemp[20];
	CTime	myTime;

	sprintf(szTemp, "%s", sCommand);
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_iTypeSelect = atoi(szItem);

	i++;	j = 0;
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_iFrequency = atoi(szItem);

	i++;	j = 0;
	while (szTemp[i] != '|')
		szItem[j++] = szTemp[i++];
	szItem[j] = '\0';
	m_tmStartTime = atol(szItem);

	myTime = m_tmStartTime;
	m_strSelectedDate.Format("%s", CMappingBuffer::ConvertTimeToString(myTime.GetTime()));

	if (sType.Compare("Close Window") == 0) {
	}
	else if (sType.Compare("PPAddEdit") == 0)
		m_bImplementView = FALSE;
	else if (sType.Compare("PPViewEdit") == 0)
		m_bImplementView = FALSE;
	else if (sType.Compare("ImplementView") == 0)
		m_bImplementView = TRUE;
}

/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqSat() 
{
	// TODO: Add your control notification handler code here
	
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_SAT);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}
/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqSunday() 
{
	// TODO: Add your control notification handler code here
	
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_SUNDAY);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}
/* ver 6.36 - 3 new types freq - weekdays, sat and sun*/
void CActionPlanScheduleDetailDlg::OnPPScheduleFreqWeekdays() 
{
	// TODO: Add your control notification handler code here
	
	CheckRadioButton(IDC_PP_SCHEDULE_FREQ_ONETIME, IDC_PP_SCHEDULE_FREQ_SUNDAY, IDC_PP_SCHEDULE_FREQ_WEEKDAYS);
	GetDlgItem(IDC_EDIT_MINUTE)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_HOUR)->EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_DAY)->EnableWindow(FALSE);
}
