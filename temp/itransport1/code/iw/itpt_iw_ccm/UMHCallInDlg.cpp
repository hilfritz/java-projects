// UMHCallInDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "UMHCallInDlg.h"
#include "CorbaIwClient.h"
#include "SetTimeDlg.h"
#include "MainFrm.h"
#include "GlideHandling.h"
#include "EquipIdParser.h"
#include "StringUtil.h"
#include "ZoneManager.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

static convertAlarmStatus(CString status)
{
	if (status == "ACK")
		return 0;
	else if (status == "OPEN")
		return 1;
	else if (status == "CLOSED")
		return 2;
	else
		return 3;
}

/////////////////////////////////////////////////////////////////////////////
// UMHCallInDlg dialog

UMHCallInDlg::UMHCallInDlg(CWnd* pParent /*=NULL*/)
	: CDialog(UMHCallInDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(UMHCallInDlg)
	m_sAlarmID = _T("");
	m_sContactNo = _T("");
	m_sCallerName = _T("");
	m_sCSOName = _T("");
	m_sEQTID = _T("");
	m_sProbCodeDesc = _T("");
	m_sRemarks = _T("");
	m_sZone = _T("");
	m_scmbReportBy = _T("");
	m_sControlBoxID = _T("");
	//}}AFX_DATA_INIT

	pApp = (CIWApp *) AfxGetApp();
	m_pParentView=pParent;
}

// UMHCallInDlg::UMHCallInDlg(CFormView* pParentView)  // yxb 20/08/2005 modeless constructor
// 
// {
// 	//{{AFX_DATA_INIT(UMHCallInDlg)
// 	m_sAlarmID = _T("");
// 	m_sContactNo = _T("");
// 	m_sCallerName = _T("");
// 	m_sCSOName = _T("");
// 	m_sEQTID = _T("");
// 	m_sProbCodeDesc = _T("");
// 	m_sRemarks = _T("");
// 	m_sZone = _T("");
// 	m_scmbReportBy = _T("");
// 	m_sControlBoxID = _T("");
// 	//}}AFX_DATA_INIT
// 
// 	pApp = (CIWApp *) AfxGetApp();
// 	m_pParentView=pParentView;
// }

void UMHCallInDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(UMHCallInDlg)
	DDX_Control(pDX, IDC_EDIT_ALARM_DETAILS_PROBCODEDESC, m_cProbCodeDesc);
	DDX_Control(pDX, IDC_COMBO_ALARM_DETAILS_RPTPROBCODE, m_cmbProblemCode);
	DDX_Control(pDX, IDC_CALL_IN_TIME, m_cCallInTime);
	DDX_Control(pDX, IDC_BTN_CALLIN_TIME, m_BtnCallTime);
	DDX_Control(pDX, IDC_START_TIME, m_IrStartTime);
	DDX_Control(pDX, IDC_BTN_STIME, m_BtnSt);
	DDX_Control(pDX, IDC_COMBO_ALARM_DETAILS_RPTFAILCLASS, m_cmbFailureClass);
	DDX_Control(pDX, IDC_COMBO_ALARM_DETAILS_WOPRIORITY, m_cmbPriority);
	DDX_Control(pDX, IDC_COMBO_ALARM_DETAILS_RPTBY, m_cmbReportBy);
	DDX_Control(pDX, IDC_COMBO_ALARM_DETAILS_ORIGIN, m_cOrigin);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_ALARMID, m_sAlarmID);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO, m_sContactNo);
	DDV_MaxChars(pDX, m_sContactNo, 20);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CALLERNAME, m_sCallerName);
	DDV_MaxChars(pDX, m_sCallerName, 50);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_CSONAME, m_sCSOName);
	DDV_MaxChars(pDX, m_sCSOName, 50);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_EQPTID, m_sEQTID);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_PROBCODEDESC, m_sProbCodeDesc);
	DDV_MaxChars(pDX, m_sProbCodeDesc, 250);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_REMARKS, m_sRemarks);
	DDV_MaxChars(pDX, m_sRemarks, 500);
	DDX_Text(pDX, IDC_EDIT_ALARM_DETAILS_ZONE, m_sZone);
	DDX_CBString(pDX, IDC_COMBO_ALARM_DETAILS_RPTBY, m_scmbReportBy);
	DDX_Text(pDX, IDC_CONTROLBOX_ID, m_sControlBoxID);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(UMHCallInDlg, CDialog)
	//{{AFX_MSG_MAP(UMHCallInDlg)
	ON_BN_CLICKED(IDC_BUTTON_ALARM_DETAILS_SEND, OnButtonAlarmDetailsSend)
	ON_BN_CLICKED(IDC_BUTTON_ALARM_DETAILS_SAVE, OnButtonAlarmDetailsSave)
	ON_BN_CLICKED(IDC_BTN_STIME, OnBtnStime)
	ON_BN_CLICKED(IDC_START_TIME, OnStartTime)
	ON_BN_CLICKED(IDC_CALL_IN_TIME, OnCallInTime)
	ON_BN_CLICKED(IDC_BTN_CALLIN_TIME, OnBtnCallinTime)
	ON_CBN_SELCHANGE(IDC_COMBO_ALARM_DETAILS_RPTPROBCODE, OnSelchangeComboAlarmDetailsRptprobcode)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// UMHCallInDlg message handlers

BOOL UMHCallInDlg::OnInitDialog()
{
	CDialog::OnInitDialog();

   if (!m_BtnSt.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN, IDB_BT_TIMEFOCUS)
		||
		!m_BtnCallTime.LoadBitmaps(IDB_BT_TIMEUP,
			IDB_BT_TIMEDOWN, IDB_BT_TIMEFOCUS)
		)
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	lStart_Time_In_Secs = 0;
	lCallIn_Time_In_Secs = 0;
	OnBtnStime();

	RECT rc;
	GetWindowRect(&rc);
	SetWindowPos(NULL, (FRAME_DEFAULT_X-rc.right+rc.left)/2, (FRAME_DEFAULT_Y-rc.bottom+rc.top)/2, rc.right-rc.left, rc.bottom-rc.top, SWP_SHOWWINDOW);

	LoadReportBy();
	LoadWOPriority();

	switch(m_Type)
	{
		////////////////////////////////////////////////////////////////////
		// Show Details
		///////////////////////////////////////////////////////////////////
		case TTD_THRESHOLD:
			SetWindowText("TTD threshold details");
			DisableSomeItems();
			Show_TTDThreshlod_Details();
			break;
		case UMH_EMAS: // Show EMAS Alarm Details
			SetWindowText("EMAS Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_EMAS_Alarm_Details();
			break;
		case UMH_EA: // Show EA Alarm Details
			SetWindowText("EA Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_EA_Alarm_Details();
			break;
		case UMH_GLIDE: // Show GLIDE Alarm Details
			SetWindowText("GLIDE Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_GLIDE_Alarm_Details();
			break;
		case UMH_CALLIN_EMAS: // Show Saved EMAS Call in Alarm details, CI_
			SetWindowText("EMAS Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_EMAS_Alarm_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			//////////////////////////////////////////////////

			break;
		case UMH_CALLIN_EA:
			SetWindowText("EA Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_EA_Alarm_Details();
			Show_Caller_Origin(m_Type);
			break;
		case UMH_CALLIN_ITPT:
			SetWindowText("i-transport Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_Itpt_Alarm_Details();
			Show_Caller_Origin(m_Type);
			break;
		case UMH_CALLIN_GLIDE: // Show Saved GLIDE Call in Alarm details, CI_
			SetWindowText("GLIDE Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_GLIDE_Alarm_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			////////////////////////////////////////////////////
			break;

		case UMH_JEYE: // Show JEYE Alarm Details
			SetWindowText("J-EYE Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_JEYE_Alarm_Details();
			break;
		case UMH_CALLIN_JEYE: // Show Saved JEYE Call in Alarm details, CI_
			SetWindowText("J-EYE Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_JEYE_Alarm_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			break;

		case UMH_ST: // Show ST Alarm Details
			SetWindowText("ST Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ST_Alarm_Details();
			break;

		case UMH_CALLIN_ST: // Show Saved  Call in Alarm details, CI_
			SetWindowText("ST Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ST_Alarm_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			/////////////////////////////////////////////////
			break;

			/* ver ERS */
		case UMH_ERS: // Show ERS details
			SetWindowText("ERS Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ERS_Alarm_Details();
			break;

		case UMH_CALLIN_TTD_THRESHOLD: // Show Saved TTD_Threshold Call in Alarm details, CI_
			SetWindowText("TTD threshold Call-in Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_TTDThreshlod_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			//////////////////////////////////////////////////

			break;

		case UMH_READINGALARM_FIRE:
			SetWindowText("Fire Reading Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmFire_Details();
			break;
		case UMH_CALLIN_READINGALARM_FIRE:
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmFire_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			/////////////////////////////////////////////////
			break;

		case UMH_READINGALARM_PMCS:
			SetWindowText("PMCS Reading Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmPMCS_Details();
			break;

		case UMH_CALLIN_READINGALARM_PMCS:
			SetWindowText("PMCS Call-in Reading Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmPMCS_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);

			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			//////////////////////////////////////////////////
			break;

		case UMH_READINGALARM_ST:
			SetWindowText("ST Reading Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmST_Details();
			break;
		case UMH_CALLIN_READINGALARM_ST:
			SetWindowText("ST Call-in Reading Alarm Details");
			DisableSomeItems();
			bButtonStatus = FALSE;
			Show_ReadingAlarmST_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			/////////////////////////////////////////////////
			break;

			////////////////////////////////////////////////////////////////////
			// Send to UMH
			///////////////////////////////////////////////////////////////////
		case SEND_EMAS_UMH: // EMAS Alarm, Start with EM_
			SetWindowText("Send EMAS Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_EMAS_Alarm_Details();
			break;
		case SEND_EA_UMH: // EA Alarm, Start with EA_
			SetWindowText("Send EA Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_EA_Alarm_Details();
			break;
		case SEND_GLIDE_UMH:// GLIDE Alarm, Start with GL_
			SetWindowText("Send GLIDE Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_GLIDE_Alarm_Details();
			break;
		case UMH_OPE: // OPE Status Alarm,
			SetWindowText("OPE Status Alarm Details");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			ShowOPE();
			break;
		case CREATE_EMAS_ALARM: // Create the EMAS Call In Alarm
			SetWindowText("EMAS Call-in Alarm Details");
			ShowNewEMAS();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;
		case CREATE_EA_ALARM: // Create the EMAS Call In Alarm
			SetWindowText("EA Call-in Alarm Details");
			ShowNewEA();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;
		case CREATE_ITPT_ALARM: // Create the EMAS Call In Alarm
			SetWindowText("I-transport Call-in Alarm Details");
			ShowNewItpt();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;
		case CREATE_GLIDE_ALARM: // Create the GLIDE Call In Alarm
			SetWindowText("GLIDE Call-in Alarm Details");
			ShowNewGLIDE();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;

		case SEND_EMAS_CI_UMH: // Send the saved EMAS Call in Alarm
			SetWindowText("Send EMAS Call-in Alarm to UMH");
			Show_EMAS_Alarm_Details();

			Show_Caller_Origin(m_Type);

			m_cOrigin.EnableWindow(false);
			break;
		case SEND_EA_CI_UMH: // Send the saved EA Call in Alarm
			SetWindowText("Send EA Call-in Alarm to UMH");
			Show_EA_Alarm_Details();
			Show_Caller_Origin(m_Type);
			m_cOrigin.EnableWindow(false);
			break;
		case SEND_ITPT_CI_UMH: // Send the saved EA Call in Alarm
			SetWindowText("Send i-transport Call-in Alarm to UMH");
			Show_Itpt_Alarm_Details();
			Show_Caller_Origin(m_Type);
			m_cOrigin.EnableWindow(false);
			break;
		case SEND_GLIDE_CI_UMH:// Send the saved GLIDE Call in Alarm
			SetWindowText("Send GLIDE Call-in Alarm to UMH");
			Show_GLIDE_Alarm_Details();

			Show_Caller_Origin(m_Type);
			m_cOrigin.EnableWindow(false);
			break;

		case SEND_JEYE_UMH:// JEYE Alarm, Start with JE_
			SetWindowText("Send J-EYE Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_JEYE_Alarm_Details();
			break;
		case CREATE_JEYE_ALARM: // Create the JEYE Call In Alarm
			SetWindowText("J-EYE Call-in Alarm Details");
			ShowNewJEYE();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;
		case SEND_JEYE_CI_UMH: // Send the saved JEYE Call in Alarm
			SetWindowText("Send J-EYE Call-in Alarm to UMH");
			Show_JEYE_Alarm_Details();
			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			m_cOrigin.EnableWindow(false);
			break;

		case SEND_ST_UMH:// ST Alarm
			SetWindowText("Send ST Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_ST_Alarm_Details();
			break;
		case CREATE_ST_ALARM: // Create the ST Call In Alarm
			SetWindowText("ST Call-in Alarm Details");
			ShowNewST();
			bButtonStatus = TRUE;
			LoadFailureClass();
			LoadProblemCode();
			break;

		case SEND_ST_CI_UMH: // Send the saved Call in Alarm
			SetWindowText("Send ST Call-in Alarm to UMH");
			Show_ST_Alarm_Details();
			m_cOrigin.ResetContent();
			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);

			m_cOrigin.EnableWindow(false);
			break;

		case SEND_READINGALARM_FIRE_UMH:
			SetWindowText("Send Fire Reading Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_ReadingAlarmFire_Details();
			break;

		case SEND_READINGALARM_FIRE_CI_UMH:
			SetWindowText("Send Call-in Fire Reading Alarm to UMH");
			Show_ReadingAlarmFire_Details();
			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			/////////////////////////////////////////////////
			m_cOrigin.EnableWindow(false);
			break;

		case SEND_READINGALARM_PMCS_UMH:
			SetWindowText("Send PMCS Reading Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_ReadingAlarmPMCS_Details();
			break;

		case SEND_READINGALARM_PMCS_CI_UMH:
			SetWindowText("Send Call-in PMCS Reading Alarm to UMH");
			Show_ReadingAlarmPMCS_Details();
			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			/////////////////////////////////////////
			m_cOrigin.EnableWindow(false);
			break;

		case SEND_READINGALARM_ST_UMH:
			SetWindowText("Send ST Reading Alarm to UMH");
			bButtonStatus = FALSE;
			m_cProbCodeDesc.SetReadOnly(TRUE);
			Show_ReadingAlarmST_Details();
			break;

		case SEND_READINGALARM_ST_CI_UMH:
			SetWindowText("Send Call-in ST Reading Alarm to UMH");
			Show_ReadingAlarmST_Details();

			/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
			Show_Caller_Origin(m_Type);
			//m_cOrigin.ResetContent();
			//m_cOrigin.AddString(_T("PUBLIC"));
			//m_cOrigin.SetCurSel(0);
			m_cOrigin.EnableWindow(false);
			break;
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void UMHCallInDlg::SetType(UMH_ALARM_TYPE type)
{
	m_Type = type;
}

void UMHCallInDlg::DisableSomeItems()
{
	m_cmbPriority.EnableWindow(FALSE);
	m_cmbReportBy.EnableWindow(FALSE);
	GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SEND)->EnableWindow(FALSE);
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_REMARKS))->SetReadOnly(TRUE);
	m_cProbCodeDesc.SetReadOnly(TRUE);
}

void UMHCallInDlg::Show_GLIDE_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

	if (IsRegionAlarm(tech_alarm_glide.source_id))
	{
		/*ver 6.36 - display correct glide region alarm name*/
		//m_sEQTID.Format("RC%d", tech_alarm_glide.source_id/1000 -100 +1);
		CString _alarmID = tech_alarm_glide.alarm_id;
		CStringArray array;
		GetSplitStrArray(array, _alarmID, "_");
		if(array.GetSize() > 1)
		{
			CString _regionName = array.GetAt(1);
			m_sEQTID.Format("%s", _regionName);
		}
		else
			m_sEQTID.Format("RC%d", tech_alarm_glide.source_id/1000 -100 +1);

		///////////////////////////////////////////////////////////
	}

	else
		m_sEQTID.Format("%ld", tech_alarm_glide.source_id); // site id

	m_sControlBoxID = pApp->pGlideHandling->GetControlBoxNo(m_sEQTID);  // control box ID

	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sProbCodeDesc = tech_alarm_glide.desc;
	m_sAlarmID = tech_alarm_glide.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_glide.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_glide.detectDate));
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_glide.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("GLIDE"));
	m_cOrigin.SetCurSel(0);

	if ( tech_alarm_glide.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = tech_alarm_glide.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_glide.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_glide.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(GetGLIDEAlarmCode(tech_alarm_glide.alarm_type));
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_glide.UMH_remarks;

	m_sCSOName = tech_alarm_glide.cso_name;
	m_sContactNo = tech_alarm_glide.caller_contact_no;
	m_sCallerName = tech_alarm_glide.caller_name;
	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_glide.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_glide.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::ShowPUBLIC()
{
	m_cOrigin.EnableWindow(FALSE);
	GetDlgItem(IDC_EDIT_ALARM_DETAILS_ALARMID)->EnableWindow(FALSE);

	GetDlgItem(IDC_EDIT_ALARM_DETAILS_ZONE)->EnableWindow(FALSE);
}

void UMHCallInDlg::OnButtonAlarmDetailsSend()
{
	bool res(false);

	if (CheckReportByField() == false)
		return;

	if (CheckProblemCodeField() == false)
		return;

	switch(m_Type)
	{
	case UMH_OPE:
		SendOpeAlarm();
		res = true;
		break;
	case SEND_EMAS_UMH:// EMAS Alarm, Start with EM_
		SendEMASAlarm();
		res = true;
		break;
	case SEND_EA_UMH:
		SendEAAlarm();
		res = true;
		break;
	case SEND_GLIDE_UMH:// GLIDE Alarm, Start with GL_
		if ( CheckID()== false) return;
		SendGlideAlarm();
		res = true;
		break;
	case CREATE_EMAS_ALARM:
	case SEND_EMAS_CI_UMH:
		res = SendNewEMAS();
		break;
	case CREATE_EA_ALARM:
	case SEND_EA_CI_UMH:
		res = SendNewEA();
		break;
	case CREATE_ITPT_ALARM:
	case SEND_ITPT_CI_UMH:
		res = SendNewItpt();
		break;
	case CREATE_GLIDE_ALARM:
	case SEND_GLIDE_CI_UMH:
		if ( CheckID()== false) return;
		res = SendNewGLIDE();
		break;

	case SEND_JEYE_UMH:// JEYE Alarm, Start with JE_
		SendJEYEAlarm();
		res = true;
		break;
    case CREATE_JEYE_ALARM:
	case SEND_JEYE_CI_UMH:
		res = SendNewJEYE();
		break;

	case SEND_ST_UMH:// ST Alarm
		SendSTAlarm();
		res = true;
		break;
    case CREATE_ST_ALARM:
	case SEND_ST_CI_UMH:
		res = SendNewST();
		break;

    case SEND_READINGALARM_ST_UMH:
		SendSTReadingAlarm() ;
		res = true;
		break;

    case SEND_READINGALARM_ST_CI_UMH:
		SendCallInReadingAlarmST() ;
		res = true;
		break;

   //////////////////// Send Reading Alarm ///////////////
    case SEND_READINGALARM_FIRE_UMH:
		SendFireReadingAlarm() ;
		res = true;
		break;
    case SEND_READINGALARM_PMCS_UMH:
		SendPMCSReadingAlarm() ;
		res = true;
		break;

    case SEND_READINGALARM_FIRE_CI_UMH:
		SendCallInReadingAlarmFire() ;
		res = true;
		break;
    case SEND_READINGALARM_PMCS_CI_UMH:
		SendCallInReadingAlarmPMCS() ;
		res = true;
		break;
    case SEND_TTD_THRESHOLD:
        SendTTDThresholdAlarm() ;
		res = true;
		break;
	}

    if (res == true){
         	//-----------------yxb 20/08/2005 memory leak
		if (m_pParentView != NULL) {
		// modeless case -- do not call base class OnOK
		UpdateData(TRUE);
		DestroyWindow();
	}
	else {
		CDialog::OnOK(); // modal case
	}
	}
}

void UMHCallInDlg::OnCancel()  // not really a message handler  yxb 20/08/2005 memory leak
{
	 if (m_pParentView != NULL) {
		// modeless case -- do not call base class OnOK
		UpdateData(TRUE);
		DestroyWindow();
	}
	else {
		CDialog::OnOK(); // modal case
	}
}

void UMHCallInDlg::PostNcDestroy()
{
	CDialog::PostNcDestroy();
	
	delete this;
}

void UMHCallInDlg::SendOpeAlarm()
{
	UpdateData(TRUE);

	itransport::ITPT_UMH_ITSAlarmOpen_var _val = new itransport::ITPT_UMH_ITSAlarmOpen;

	_val->Alarm_ID = m_sAlarmID;

	_val->Remarks = m_sRemarks;
	_val->Reported_Problem_Code = m_sProbCodeDesc;

	_val->Work_Order_Priority = m_cmbPriority.GetCurSel();;

	_val->Reported_By = m_scmbReportBy;
    _val->Origin = 1 ; //EMAS /GLIDE

    _val->Alarm_Start_Time = lStart_Time_In_Secs;
	_val->Alarm_Start_Time = _val->Alarm_Start_Time *1000;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
    _val->Reported_Failure_Class = sFailureClass;

   	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_val->Reported_Problem_Code = sProblemCode;
	_val->WO_Desc = m_sProbCodeDesc;

//	_val->Report_time = 0;
	_val->Report_time = CTime::GetCurrentTime().GetTime();
	_val->Report_time = _val->Report_time *1000;
	_val->Caller_Time = 0;

	CString sTemp = m_sAlarmID;
	int pos = sTemp.Find("_");
	sTemp = sTemp.Right(sTemp.GetLength() - pos -1);
	pos = sTemp.ReverseFind('_');
	sTemp = sTemp.Left(pos);
	_val->Asset_Code = sTemp;

	WriteToLog(_T("SendOpeAlarm"), _val);
	pApp->pUMHandling->UMH_SendOPEAlarm(pApp->sUserID, _val);
}

void UMHCallInDlg::SendGlideAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
//	m_cmbReportBy.GetLBText(m_cmbReportBy.GetCurSel(), _alarm.Reported_By);
	_alarm.Reported_By = m_scmbReportBy;

	CString sTemp;
	m_cmbFailureClass.GetWindowText(sTemp);
	_alarm.Reported_Failure_Class = sTemp;
	m_cmbProblemCode.GetWindowText(sTemp);
	_alarm.Reported_Problem_Code = sTemp;
//	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), _alarm.Reported_Failure_Class);
//	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), _alarm.Reported_Problem_Code);
	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1; // EMAS/GLIDE.
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
//	_alarm.unique_id = ; //generate by OIE
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------
// alarm type conversion.
	itransport::Tech_Alarm_GLIDE_var glide_alarm = new itransport::Tech_Alarm_GLIDE;
	glide_alarm->ackDate = tech_alarm_glide.ackDate;
	glide_alarm->ackDate = 1000*glide_alarm->ackDate;

	glide_alarm->alarm_id = tech_alarm_glide.alarm_id;
	glide_alarm->alarm_type = tech_alarm_glide.alarm_type;

	glide_alarm->clearDate = tech_alarm_glide.clearDate;
	glide_alarm->clearDate = 1000*glide_alarm->clearDate;

	glide_alarm->desc = tech_alarm_glide.desc;

	glide_alarm->detectDate = tech_alarm_glide.detectDate;
	glide_alarm->detectDate = 1000*glide_alarm->detectDate;

	glide_alarm->source_id = tech_alarm_glide.source_id;
	glide_alarm->status = tech_alarm_glide.status;

	glide_alarm->report_time = _alarm.Report_time;
	glide_alarm->work_order_priority = _alarm.Work_Order_Priority;
	glide_alarm->cso_name = _alarm.CSO_Name;

	// version 6.20, bug: do not initialize glide_alarm->caller_time
	glide_alarm->caller_time = _alarm.Caller_Time;

	glide_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	glide_alarm->caller_name = _alarm.Caller_Name;

	glide_alarm->userId = pApp->sUserID;
	glide_alarm->UMH_remarks = m_sRemarks;
	glide_alarm->UMH_send_flag = tech_alarm_glide.UMH_send_flag;
	glide_alarm->reported_by = _alarm.Reported_By;
	glide_alarm->reported_failure_class = _alarm.Reported_Failure_Class;

	glide_alarm->zoneId = tech_alarm_glide.zoneId;

	if (tech_alarm_glide.sDup.CompareNoCase("D") == 0)
		glide_alarm->dup = true;
	else
		glide_alarm->dup = false;

	WriteToLog(_T("SendGlideAlarm"), glide_alarm);
	pClient->UMH_SendGLIDEAlarm(pApp->sUserID, glide_alarm);
}

bool UMHCallInDlg::SendNewEMAS()
{
	return CallInEMAS_Alarm(true);
}

bool UMHCallInDlg::SendNewEA()
{
	return CallInEA_Alarm(true);
}

bool UMHCallInDlg::SendNewItpt()
{
	return CallInItpt_Alarm(true);
}

// jeye3 01/12/2005
bool UMHCallInDlg::SendNewJEYE()
{
	bool bSend(true); // just send
	bool bres = CallInJEYE_Alarm(bSend);

	return bres;
}

bool UMHCallInDlg::SendCallInReadingAlarmPMCS()
{
	bool bSend(true); // just send
	bool bres = CallInReadingAlarmPMCS(bSend);

	return bres;
}

bool UMHCallInDlg::SendCallInReadingAlarmFire()
{
	bool bSend(true); // just send
	bool bres = CallInReadingAlarmFire(bSend);

	return bres;
}

bool UMHCallInDlg::SendCallInTTDThresholdAlarm()
{
	bool bSend(true); // just send
	bool bres = CallInTTDThresholdAlarm(bSend);

	return bres;
}

bool UMHCallInDlg::SendNewGLIDE()
{
	bool bSend(true); // just send
	bool bres = CallInGLIDE_Alarm(bSend);

	return bres;
}

void UMHCallInDlg::ShowNewEMAS()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;

	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_sEQTID = sNewEMASEqtID;
	m_cOrigin.ResetContent();

	ShowCallerOrigin();

	m_cmbPriority.SetCurSel(0);
	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

void UMHCallInDlg::ShowNewEA()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;

	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_sEQTID = sNewEAEqtID;
	m_cOrigin.ResetContent();

	ShowCallerOrigin();

	m_cmbPriority.SetCurSel(0);
	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

void UMHCallInDlg::ShowNewItpt()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;

	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_sEQTID = sNewItptEqtID;
	m_cOrigin.ResetContent();

	ShowCallerOrigin();

	m_cmbPriority.SetCurSel(0);
	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

void UMHCallInDlg::ShowNewJEYE()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;

	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_sEQTID = sNewJEYEEqtID;

	m_cOrigin.ResetContent();

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	ShowCallerOrigin();
	//m_cOrigin.AddString(_T("PUBLIC"));
	//m_cOrigin.EnableWindow(FALSE);
	//m_cOrigin.SetCurSel(0);
	/////////////////////////////////////////////////

	m_cOrigin.SetCurSel(0);

	m_cmbPriority.SetCurSel(0);
	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

void UMHCallInDlg::ShowNewGLIDE()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;
	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+ sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_cOrigin.ResetContent();

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	//m_cOrigin.AddString(_T("PUBLIC"));
	//m_cOrigin.EnableWindow(FALSE);
	ShowCallerOrigin();
	//m_cOrigin.SetCurSel(0);
	//////////////////////////////////////////////////

	m_cmbPriority.SetCurSel(0);
	m_sEQTID = sNewSiteID;
	m_sControlBoxID = sNewControlBoxID;

	m_scmbReportBy = _T("FC");

	UpdateData(FALSE);
}

void UMHCallInDlg::OnButtonAlarmDetailsSave()
{
	bool bRes(false);

	if (CheckProblemCodeField() == false)
		return;

	CString sFailureClass, sProblemCode;
	m_cmbFailureClass.GetWindowText(sFailureClass);
	m_cmbProblemCode.GetWindowText(sProblemCode);
	if (m_Type == CREATE_EMAS_ALARM &&  sFailureClass.CompareNoCase("TTD")==0 && sProblemCode.CompareNoCase("TH")==0 )
		SetType(UMH_CALLIN_TTD_THRESHOLD);

	switch(m_Type)
	{
		case CREATE_EMAS_ALARM:
		case SEND_EMAS_CI_UMH:
			bRes = SaveNewEMAS();
			break;

		case CREATE_EA_ALARM:
		case SEND_EA_CI_UMH:
			bRes = SaveNewEA();
			break;

		case CREATE_ITPT_ALARM:
		case SEND_ITPT_CI_UMH:
			bRes = SaveNewItpt();
			break;

		case CREATE_GLIDE_ALARM:
		case SEND_GLIDE_CI_UMH:
			bRes = SaveNewGLIDE();
			break;

		case CREATE_JEYE_ALARM:
		case SEND_JEYE_CI_UMH:
			bRes = SaveNewJEYE();

		case CREATE_ST_ALARM:
		case SEND_ST_CI_UMH:
			bRes = SaveNewST();
			break;

		case SEND_READINGALARM_ST_CI_UMH:
			bRes = SaveNewReadingAlarmST();
			break;

		case SEND_READINGALARM_FIRE_CI_UMH:
			bRes = SaveNewReadingAlarmFire();
			break;

		case SEND_READINGALARM_PMCS_CI_UMH:
			bRes = SaveNewReadingAlarmPMCS();
			break;

		case UMH_CALLIN_TTD_THRESHOLD:
			bRes = SaveNewTTD_THRESHOLD();
			break;
	}

	if (bRes == true){
		if (m_pParentView != NULL) {
			// modeless case -- do not call base class OnOK
			UpdateData(TRUE);
			DestroyWindow();
		}
		else {
			CDialog::OnOK(); // modal case
		}
	}
}

// save the new UMH EMAS alarm
bool UMHCallInDlg::SaveNewEMAS()
{
	bool bSend(false); // not send, just save
	bool bres = false;

	bres = CallInEMAS_Alarm(bSend);
	return bres;
}

bool UMHCallInDlg::SaveNewEA()
{
	bool bSend(false); // not send, just save
	bool bres = CallInEA_Alarm(bSend);

	return bres;
}

bool UMHCallInDlg::SaveNewItpt()
{
	return CallInItpt_Alarm(false);
}

// save the new UMH JEYE alarm 01/12/2005
bool UMHCallInDlg::SaveNewJEYE()
{
	bool bSend(false); // not send, just save
	bool bres = CallInJEYE_Alarm(bSend);

	return bres;
}

// save the new UMH GLIDE alarm
bool UMHCallInDlg::SaveNewGLIDE()
{
	bool bSend(false); // not send, just save
	bool bres = CallInGLIDE_Alarm(bSend);

	return bres;
}

// save the reading alarm Fire
bool UMHCallInDlg::SaveNewReadingAlarmFire()
{
	bool bSend(false); // not send, just save
	bool bres = CallInReadingAlarmFire(bSend);

	return bres;
}

// save the reading alarm PMCS
bool UMHCallInDlg::SaveNewReadingAlarmPMCS()
{
	bool bSend(false); // not send, just save
	bool bres = CallInReadingAlarmPMCS(bSend);

	return bres;
}

bool UMHCallInDlg::SaveNewTTD_THRESHOLD()
{
	bool bSend(false); // not send, just save
	bool bres = CallInTTDThresholdAlarm(bSend);

	return bres;
}

void UMHCallInDlg::LoadReportBy()
{
	POSITION pos = pApp->pUMHandling->laborcode_map.GetStartPosition();
	CString   sKey;

	itransport::UMH_LaborCode_var _val = new itransport::UMH_LaborCode;
	m_cmbReportBy.ResetContent();

	while (pos != NULL)
   {
	   pApp->pUMHandling->laborcode_map.GetNextAssoc(pos, sKey, _val);

	   m_cmbReportBy.AddString(_val->Labor_Code); // load site it
   }

	m_cmbReportBy.SelectString(0, _T("FC"));
}

void UMHCallInDlg::LoadWOPriority()
{
	POSITION pos = pApp->pUMHandling->wo_priority_map.GetStartPosition();
	long   sKey;

	itransport::UMH_WO_Priority_var _val= new itransport::UMH_WO_Priority;
	m_cmbPriority.ResetContent();

	while (pos != NULL)
   {
	   pApp->pUMHandling->wo_priority_map.GetNextAssoc(pos, sKey, _val);

	   m_cmbPriority.AddString(_val->desc);
   }
}

void UMHCallInDlg::LoadFailureClass()
{
	POSITION pos = pApp->pUMHandling->failure_class_map.GetStartPosition();
	CString   sKey;
	itransport::UMH_FailureClass_var _val= new itransport::UMH_FailureClass;
	CString sTemp = sNewEMASEqtID;
	int sPos(-1);
	CIWErrorLog log;
	m_cmbFailureClass.ResetContent();

	switch(m_Type)
	{
    case CREATE_EMAS_ALARM:
		sTemp = m_sEQTID.Mid(2, 3);
		while (pos != NULL)
		{
		   pApp->pUMHandling->failure_class_map.GetNextAssoc(pos, sKey, _val);
		   if (sTemp.CompareNoCase(_val->FailureClass) == 0)
		   {
			   m_cmbFailureClass.AddString(_val->FailureClass);
			   SetFailureClass(sTemp);
		   }
		}
		m_cmbFailureClass.SetCurSel(0);
		break;
	case CREATE_EA_ALARM:
		sTemp = EquipIdParser::GetEaEquipType(sNewEAEqtID);
		while (pos != NULL)
		{
		   pApp->pUMHandling->failure_class_map.GetNextAssoc(pos, sKey, _val);
		   if (sTemp.CompareNoCase(_val->FailureClass) == 0)
		   {
			   m_cmbFailureClass.AddString(_val->FailureClass);
			   SetFailureClass(sTemp);
		   }
		}
		m_cmbFailureClass.SetCurSel(0);
		break;

	case CREATE_ITPT_ALARM:
		sTemp = EquipIdParser::GetItptEquipType(sNewItptEqtID);
		while (pos != NULL)
		{
		   pApp->pUMHandling->failure_class_map.GetNextAssoc(pos, sKey, _val);
		   if (sTemp.CompareNoCase(_val->FailureClass) == 0)
		   {
			   m_cmbFailureClass.AddString(_val->FailureClass);
			   SetFailureClass(sTemp);
		   }
		}
		m_cmbFailureClass.SetCurSel(0);
		m_sZone = StringUtil::toString(CONTROL_ROOM);
		break;
	case CREATE_JEYE_ALARM:
		sTemp = sNewJEYEEqtType;

		while (pos != NULL)
		{
		   pApp->pUMHandling->failure_class_map.GetNextAssoc(pos, sKey, _val);
		   if (sTemp.CompareNoCase(_val->FailureClass) == 0)
		   {
			   m_cmbFailureClass.AddString(_val->FailureClass);
			   SetFailureClass(sTemp);
		   }
		}
		m_cmbFailureClass.SetCurSel(0);
		break;

	case CREATE_ST_ALARM:				//WangDa fixed bug for WVT version
		sTemp = EquipIdParser::GetStEquipType(sNewSTEqtID);
		while (pos != NULL)
		{
			pApp->pUMHandling->failure_class_map.GetNextAssoc(pos, sKey, _val);
			if (sTemp.CompareNoCase(_val->FailureClass) == 0)
			{
				m_cmbFailureClass.AddString(_val->FailureClass);
				SetFailureClass(sTemp);
			}
		}
		m_cmbFailureClass.SetCurSel(0);
		break;
	case CREATE_GLIDE_ALARM:
	case SEND_GLIDE_UMH: // send existing glide alarm
	case SEND_EMAS_UMH: // send existing emas alarm
	case SEND_EA_UMH: // send existing ea alarm
    case SEND_JEYE_UMH: //send existing jeye alarm
	case SEND_ST_UMH:
		m_cmbFailureClass.AddString(GetFailureClass());
		m_cmbFailureClass.SetCurSel(0);
		break;
	}
}

void UMHCallInDlg::OnBtnStime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_IrStartTime.SetWindowText(strDate);
	//store date
	lStart_Time_In_Secs = myTime.GetTime(); // time in second
}

void UMHCallInDlg::OnStartTime()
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

void UMHCallInDlg::OnCallInTime()
{
	CTime myTime = lCallIn_Time_In_Secs;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK)
	{
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30
		m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(myTime.GetTime()));
		//store date
		lCallIn_Time_In_Secs = myTime.GetTime(); // time in second
	}
}

void UMHCallInDlg::OnBtnCallinTime()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_cCallInTime.SetWindowText(strDate);
	//store date
	lCallIn_Time_In_Secs = myTime.GetTime(); // time in second
}

void UMHCallInDlg::PrepareCallinAlarm(itransport::ITPT_UMH_ITSAlarmOpen& _alarm)
{
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0; // Call in EMAS/GLIDE.
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;
}

void UMHCallInDlg::PrepareAlarm(itransport::ITPT_UMH_ITSAlarmOpen& _alarm)
{
	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1; // EMAS/GLIDE.
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;
}

bool UMHCallInDlg::CallInEMAS_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareCallinAlarm(_alarm);

	itransport::Tech_Alarm_EMAS_var emas_alarm = new itransport::Tech_Alarm_EMAS;
	CString sWritToLog, sTemp;

	emas_alarm->detectDate = _alarm.Alarm_Start_Time;

	emas_alarm->clearDate = 0;

	emas_alarm->userId = pApp->sUserID;
	emas_alarm->desc = m_sProbCodeDesc;
	emas_alarm->freeText = m_sProbCodeDesc;
	emas_alarm->alarm_id = m_sAlarmID;
	emas_alarm->equipmentId = _alarm.Asset_Code;

	emas_alarm->report_time = _alarm.Report_time;
	emas_alarm->work_order_priority = _alarm.Work_Order_Priority;
	emas_alarm->cso_name = _alarm.CSO_Name;
	emas_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	emas_alarm->caller_name = _alarm.Caller_Name;
	emas_alarm->reported_by = _alarm.Reported_By;
	emas_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	emas_alarm->caller_time = _alarm.Caller_Time;
	emas_alarm->remarks = m_sRemarks;
	emas_alarm->alarmCode = _alarm.Reported_Problem_Code;

	//if create new alarm, default value set to "ACK",
	if (tech_alarm_emas.status.CompareNoCase("") == 0)
	{
		emas_alarm->status = (const char*)"ACK";
		emas_alarm->ackDate = CTime::GetCurrentTime().GetTime();
		emas_alarm->ackDate = emas_alarm->ackDate*1000;
	}
	else
		emas_alarm->status = tech_alarm_emas.status;

	emas_alarm->dup = false;

	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	emas_alarm->caller_Origin = origin_id;

	WriteToLog(_T("CallInEMAS_Alarm"), emas_alarm);
	pClient->UMH_CallinAlarm_New_EMAS(pApp->sUserID, emas_alarm, bSend);

	return true;
}

bool UMHCallInDlg::CallInEA_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareCallinAlarm(_alarm);

// type conversion from the previous alarm to ea alarm
	itransport::Tech_Alarm_EA_var ea_alarm = new itransport::Tech_Alarm_EA;
	CString sWritToLog, sTemp;

	ea_alarm->detTime = _alarm.Alarm_Start_Time;

	ea_alarm->clearDate = 0;

	ea_alarm->userId = pApp->sUserID;
	ea_alarm->desc = m_sProbCodeDesc;
	ea_alarm->alarmID = m_sAlarmID;
	ea_alarm->equipID = _alarm.Asset_Code;

	ea_alarm->report_time = _alarm.Report_time;
	ea_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ea_alarm->cso_name = _alarm.CSO_Name;
	ea_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ea_alarm->caller_name = _alarm.Caller_Name;
	ea_alarm->reported_by = _alarm.Reported_By;
	ea_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	ea_alarm->caller_time = _alarm.Caller_Time;
	ea_alarm->remarks = m_sRemarks;
	ea_alarm->alarmCode = 0;
	ea_alarm->problem_code = _alarm.Reported_Problem_Code;

	ea_alarm->remarks = m_sRemarks;

	// if create new alarm, default value set to "ACK",
	if (tech_alarm_ea.status.CompareNoCase("") == 0)
	{
		ea_alarm->status = 0;
	    ea_alarm->ackDate = CTime::GetCurrentTime().GetTime();
	    ea_alarm->ackDate = ea_alarm->ackDate*1000;
	}
	else
	{
		ea_alarm->status = convertAlarmStatus(tech_alarm_ea.status);
	}

	ea_alarm->dup = false;

	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	ea_alarm->caller_Origin = origin_id;

	WriteToLog(_T("CallInEA_Alarm"), ea_alarm);
	pClient->UMH_CallinAlarm_New_EA(pApp->sUserID, ea_alarm, bSend);
	return true;
}

bool UMHCallInDlg::CallInItpt_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareCallinAlarm(_alarm);

// type conversion from the previous alarm to itpt alarm
	itransport::Tech_Alarm_Itpt_var itpt_alarm = new itransport::Tech_Alarm_Itpt;
	CString sWritToLog, sTemp;

	itpt_alarm->detTime = _alarm.Alarm_Start_Time;

	itpt_alarm->clearDate = 0;

	itpt_alarm->userId = pApp->sUserID;
	itpt_alarm->desc = m_sProbCodeDesc;
	itpt_alarm->alarmID = m_sAlarmID;
	itpt_alarm->equipID = _alarm.Asset_Code;
	itpt_alarm->zoneId = CONTROL_ROOM;

	itpt_alarm->report_time = _alarm.Report_time;
	itpt_alarm->work_order_priority = _alarm.Work_Order_Priority;
	itpt_alarm->cso_name = _alarm.CSO_Name;
	itpt_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	itpt_alarm->caller_name = _alarm.Caller_Name;
	itpt_alarm->reported_by = _alarm.Reported_By;
	itpt_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	itpt_alarm->caller_time = _alarm.Caller_Time;
	itpt_alarm->remarks = m_sRemarks;
	itpt_alarm->alarmCode = (const char*)"0";
	itpt_alarm->problem_code = _alarm.Reported_Problem_Code;

	itpt_alarm->remarks = m_sRemarks;

	// if create new alarm, default value set to "ACK",
	if (tech_alarm_itpt.status.CompareNoCase("") == 0)
	{
		itpt_alarm->status = (const char*)"ACK";
	    itpt_alarm->ackDate = CTime::GetCurrentTime().GetTime();
	    itpt_alarm->ackDate = itpt_alarm->ackDate*1000;
	}
	else
	{
		itpt_alarm->status = tech_alarm_itpt.status;
	}

	itpt_alarm->dup = false;

	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	itpt_alarm->caller_Origin = origin_id;

	WriteToLog(_T("CallInitpt_alarm"), itpt_alarm);
	pClient->UMH_CallinAlarm_New_Itpt(pApp->sUserID, itpt_alarm, bSend);
	return true;
}

bool UMHCallInDlg::CallInJEYE_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0; // Call in
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------------
// Jeye type conversion
	itransport::Tech_Alarm_JEYE_var jeye_alarm = new itransport::Tech_Alarm_JEYE;
	CString sWritToLog, sTemp;

	jeye_alarm->detectDate = _alarm.Alarm_Start_Time;

	jeye_alarm->clearDate = 0;

	jeye_alarm->userId = pApp->sUserID;
	jeye_alarm->desc = m_sProbCodeDesc;

	jeye_alarm->alarm_id = m_sAlarmID;
	jeye_alarm->equipment_code = _alarm.Asset_Code;

	jeye_alarm->report_time = _alarm.Report_time;
	jeye_alarm->work_order_priority = _alarm.Work_Order_Priority;
	jeye_alarm->cso_name = _alarm.CSO_Name;
	jeye_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	jeye_alarm->caller_name = _alarm.Caller_Name;
	jeye_alarm->reported_by = _alarm.Reported_By;
	jeye_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
    jeye_alarm->failure_class = _alarm.Reported_Failure_Class;

	jeye_alarm->caller_time = _alarm.Caller_Time;
	jeye_alarm->remarks = m_sRemarks;
	jeye_alarm->problem_code= _alarm.Reported_Problem_Code;

	jeye_alarm->remarks = m_sRemarks;
	// if create new alarm, default value set to "ACK",
	if (tech_alarm_jeye.status.CompareNoCase("") == 0)
	{
		jeye_alarm->status = (const char *)"ACK";
		jeye_alarm->ackDate = CTime::GetCurrentTime().GetTime();
	    jeye_alarm->ackDate = jeye_alarm->ackDate*1000;
	}
	else
		jeye_alarm->status = tech_alarm_jeye.status;

	jeye_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	jeye_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

	WriteToLog(_T("CallInJEYE_Alarm"), jeye_alarm);

	pClient->UMH_CallinAlarm_New_JEYE(pApp->sUserID, jeye_alarm, bSend);

	return true;
}

bool UMHCallInDlg::CallInGLIDE_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	CString str = CMappingBuffer::ConvertTimeToString(_alarm.Report_time);
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0; // Call in EMAS/GLIDE.
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	//-------------------------------------------------------------------------------
	//	GLIDE alarm conversion
	itransport::Tech_Alarm_GLIDE_var glide_alarm = new itransport::Tech_Alarm_GLIDE;

	glide_alarm->userId = pApp->sUserID;
	glide_alarm->desc = m_sProbCodeDesc; //?
	glide_alarm->desc = m_sProbCodeDesc;
	glide_alarm->alarm_id = _alarm.Alarm_ID;

	glide_alarm->clearDate = 0;

	glide_alarm->detectDate = _alarm.Alarm_Start_Time;
	glide_alarm->caller_time = _alarm.Caller_Time;
	glide_alarm->report_time = _alarm.Report_time;
	glide_alarm->work_order_priority = _alarm.Work_Order_Priority;
	glide_alarm->cso_name = _alarm.CSO_Name;
	glide_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	glide_alarm->caller_name = _alarm.Caller_Name;
	glide_alarm->reported_by = _alarm.Reported_By;
	glide_alarm->reported_failure_class = _alarm.Reported_Failure_Class;

	glide_alarm->UMH_remarks = m_sRemarks;

	glide_alarm->source_id = GetSourceID(m_sEQTID);
	CString sPrbCode = _alarm.Reported_Problem_Code;
	glide_alarm->alarm_type = GetGLIDEAlarmType(sPrbCode);

	// if create new alarm, default value set to "ACK",
	if (tech_alarm_glide.status.CompareNoCase("") == 0)
	{
		glide_alarm->status = (const char *)"ACK";
		glide_alarm->ackDate = CTime::GetCurrentTime().GetTime();
	    glide_alarm->ackDate = glide_alarm->ackDate*1000;
	}
	else
		glide_alarm->status = tech_alarm_glide.status;

	WriteToLog(_T("CallInGLIDE_Alarm"), glide_alarm);

	glide_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	glide_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

	pClient->UMH_CallinAlarm_New_GLIDE(pApp->sUserID, glide_alarm, bSend);

	return true;
}

bool UMHCallInDlg::CallInReadingAlarmFire(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000*_alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------------
// type conversion from the previous alarm to emas alarm
	itransport::Reading_Alarm_Fire_var fire_alarm = new itransport::Reading_Alarm_Fire;
	CString sWritToLog, sTemp;

	fire_alarm->detectDate = _alarm.Alarm_Start_Time;

	fire_alarm->clearTime = 0;

	fire_alarm->userId = pApp->sUserID;
	fire_alarm->alarm_description = m_sProbCodeDesc; //?
	fire_alarm->freeText = m_sProbCodeDesc;
	fire_alarm->alarm_id = m_sAlarmID;
	fire_alarm->equipmentId = _alarm.Asset_Code;

	fire_alarm->report_time = _alarm.Report_time;
	fire_alarm->work_order_priority = _alarm.Work_Order_Priority;
	fire_alarm->cso_name = _alarm.CSO_Name;
	fire_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	fire_alarm->caller_name = _alarm.Caller_Name;
	fire_alarm->reported_by = _alarm.Reported_By;
	fire_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	fire_alarm->caller_time = _alarm.Caller_Time;
	fire_alarm->remarks = m_sRemarks;
	fire_alarm->alarmCode = _alarm.Reported_Problem_Code;

	fire_alarm->remarks = m_sRemarks;
	// if create new alarm, default value set to "ACK",
	if (reading_alarm_fire.status.CompareNoCase("") == 0)
	{
		fire_alarm->status = (const char *)"ACK";
	    fire_alarm->ackTime = CTime::GetCurrentTime().GetTime();
	    fire_alarm->ackTime = fire_alarm->ackTime*1000;
	}
	else
		fire_alarm->status = reading_alarm_fire.status;

	fire_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	fire_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

//	WriteToLog(_T("CallInReadingAlarmFire"), fire_alarm);
	pClient->UMH_CallinAlarm_Update_Fire(pApp->sUserID, fire_alarm, bSend);

	return true;
}

bool UMHCallInDlg::CallInReadingAlarmPMCS(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------------
// type conversion from the previous alarm to emas alarm
	itransport::Reading_Alarm_PMCS_var pmcs_alarm = new itransport::Reading_Alarm_PMCS;
	CString sWritToLog, sTemp;

	pmcs_alarm->detectDate = _alarm.Alarm_Start_Time;

	pmcs_alarm->clearTime = 0;

	pmcs_alarm->userId = pApp->sUserID;
	pmcs_alarm->alarm_description = m_sProbCodeDesc; //?
	pmcs_alarm->freeText = m_sProbCodeDesc;
	pmcs_alarm->alarm_id = m_sAlarmID;
	pmcs_alarm->equipmentId = _alarm.Asset_Code;

	pmcs_alarm->report_time = _alarm.Report_time;
	pmcs_alarm->work_order_priority = _alarm.Work_Order_Priority;
	pmcs_alarm->cso_name = _alarm.CSO_Name;
	pmcs_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	pmcs_alarm->caller_name = _alarm.Caller_Name;
	pmcs_alarm->reported_by = _alarm.Reported_By;
	pmcs_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	pmcs_alarm->caller_time = _alarm.Caller_Time;
	pmcs_alarm->remarks = m_sRemarks;
	pmcs_alarm->alarmCode = _alarm.Reported_Problem_Code;

	pmcs_alarm->remarks = m_sRemarks;
	// if create new alarm, default value set to "ACK",
	if (reading_alarm_pmcs.status.CompareNoCase("") == 0)
	{
		pmcs_alarm->status = (const char *)"ACK";
		pmcs_alarm->ackTime = CTime::GetCurrentTime().GetTime();
	    pmcs_alarm->ackTime = pmcs_alarm->ackTime*1000;
	}
	else
		pmcs_alarm->status = reading_alarm_pmcs.status;

	pmcs_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	pmcs_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

//	WriteToLog(_T("CallInReadingAlarmPMCS"), pmcs_alarm);
	pClient->UMH_CallinAlarm_Update_PMCS(pApp->sUserID, pmcs_alarm, bSend);

	return true;
}

bool UMHCallInDlg::CallInTTDThresholdAlarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------------
// type conversion from the previous alarm to emas alarm
	itransport::Tech_Alarm_TTDThreshold_var ttd_alarm = new itransport::Tech_Alarm_TTDThreshold;
	CString sWritToLog, sTemp;

	ttd_alarm->detectDate = _alarm.Alarm_Start_Time;

	ttd_alarm->clearDate = 0;

	ttd_alarm->userId = pApp->sUserID;
//	ttd_alarm->desc = m_sProbCodeDesc; //?
//	ttd_alarm->freeText = m_sProbCodeDesc;
	ttd_alarm->alarm_id = m_sAlarmID;
	ttd_alarm->equipmentId = _alarm.Asset_Code;

	ttd_alarm->report_time = _alarm.Report_time;
	ttd_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ttd_alarm->cso_name = _alarm.CSO_Name;
	ttd_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ttd_alarm->caller_name = _alarm.Caller_Name;
	ttd_alarm->reported_by = _alarm.Reported_By;
	ttd_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	ttd_alarm->caller_time = _alarm.Caller_Time;
	ttd_alarm->remarks = m_sRemarks;
//	ttd_alarm->alarmCode = _alarm.Reported_Problem_Code;

	ttd_alarm->remarks = m_sRemarks;
	// if create new alarm, default value set to "ACK",
	if (tech_alarm_ttdthreshold.status.CompareNoCase("") == 0)
	{
		ttd_alarm->status = (const char *)"ACK";
	    ttd_alarm->ackTime = CTime::GetCurrentTime().GetTime();
	    ttd_alarm->ackTime = ttd_alarm->ackTime*1000;
	}
	else
		ttd_alarm->status = tech_alarm_ttdthreshold.status;

	ttd_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	ttd_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

//	WriteToLog(_T("CallInTTD_THRESHOLD_Alarm"), ttd_alarm);
	pClient->UMH_CallinAlarm_Update_TTD_THRESHOLD(pApp->sUserID, ttd_alarm, bSend);

	return true;
}

void UMHCallInDlg::ShowOPE()
{
	CIWApp *pApp = (CIWApp *) AfxGetApp();
	CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);

	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

	m_cOrigin.EnableWindow(FALSE);

	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
	m_IrStartTime.EnableWindow(FALSE);
	m_BtnSt.EnableWindow(FALSE);
	m_cCallInTime.EnableWindow(FALSE);
	m_BtnCallTime.EnableWindow(FALSE);

	//fill in the contents
	CString sAlarmID = "EM_"+ ope_status->equipID;
	sAlarmID = sAlarmID + "_";
	sAlarmID = sAlarmID + "ope";
	sAlarmID = sAlarmID + ope_status->opeValue;
	m_sAlarmID = sAlarmID;

	lStart_Time_In_Secs = ope_status->detectTime/1000;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(ope_status->detectTime/1000));

	m_sEQTID = ope_status->equipID;

	int nVal = atoi(ope_status->opeValue);
	if (nVal >= 0 && nVal <= 3)
	{
		m_sProbCodeDesc = pFrame->m_Globe.OPE_STATE[nVal]; // ope description
	}

	m_sZone = CMappingBuffer::GetZoneDesc(ope_status->zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);
	m_cOrigin.EnableWindow(FALSE);

	CString sFC = ope_status->equipID;
	sFC.TrimLeft();
	sFC.TrimRight();

	sFC = sFC.Mid(2, 3);
	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(sFC);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	CString sPC = "ope"+ ope_status->opeValue;
	m_cmbProblemCode.AddString(sPC);
	m_cmbProblemCode.SetCurSel(0);

	m_cmbPriority.SetCurSel(0);

	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

void UMHCallInDlg::SendEMASAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareAlarm(_alarm);

	itransport::Tech_Alarm_EMAS_var emas_alarm = new itransport::Tech_Alarm_EMAS;

	emas_alarm->detectDate = tech_alarm_emas.detectDate;
	emas_alarm->detectDate = 1000*emas_alarm->detectDate;
	emas_alarm->ackDate = tech_alarm_emas.ackDate;
	emas_alarm->ackDate = 1000*emas_alarm->ackDate;
	emas_alarm->clearDate = tech_alarm_emas.clearDate;
	emas_alarm->clearDate  = 1000*emas_alarm->clearDate;

	emas_alarm->alarm_id = tech_alarm_emas.alarm_id;
	emas_alarm->alarmCode = tech_alarm_emas.alarmCode;
	emas_alarm->desc = tech_alarm_emas.desc;
	emas_alarm->equipmentId = tech_alarm_emas.equipmentId;
	emas_alarm->freeText = tech_alarm_emas.freeText;
	emas_alarm->status = tech_alarm_emas.status;
	emas_alarm->caller_time = _alarm.Caller_Time;
	emas_alarm->report_time = _alarm.Report_time;

	emas_alarm->work_order_priority = _alarm.Work_Order_Priority;
	emas_alarm->cso_name = _alarm.CSO_Name;
	emas_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	emas_alarm->caller_name = _alarm.Caller_Name;
	emas_alarm->reported_by = _alarm.Reported_By;
	emas_alarm->reported_failure_class = tech_alarm_emas.reported_failure_class;

	emas_alarm->userId = pApp->sUserID;
	emas_alarm->remarks = m_sRemarks;
	emas_alarm->UMH_send_flag = tech_alarm_emas.UMH_send_flag;

	emas_alarm->zoneId = tech_alarm_emas.zoneId;

	if (tech_alarm_emas.sDup.CompareNoCase("D") == 0)
		emas_alarm->dup = true;
	else
		emas_alarm->dup = false;

	WriteToLog(_T("SendEMASAlarm"), emas_alarm);
	// send the UMH EMAS Alarm
	pClient->UMH_SendEMASAlarm(pApp->sUserID, emas_alarm);
}

void UMHCallInDlg::SendEAAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareAlarm(_alarm);

	itransport::Tech_Alarm_EA_var ea_alarm = new itransport::Tech_Alarm_EA;

	ea_alarm->detTime = tech_alarm_ea.detectDate;
	ea_alarm->detTime = 1000*ea_alarm->detTime;
	ea_alarm->ackDate = tech_alarm_ea.ackDate;
	ea_alarm->ackDate = 1000*ea_alarm->ackDate;
	ea_alarm->clearDate = tech_alarm_ea.clearDate;
	ea_alarm->clearDate  = 1000*ea_alarm->clearDate;

	ea_alarm->alarmID = tech_alarm_ea.alarm_id;
	ea_alarm->alarmCode = atol(tech_alarm_ea.alarmCode);
	ea_alarm->desc = tech_alarm_ea.desc;
	ea_alarm->equipID = tech_alarm_ea.equipmentId;
	ea_alarm->status = convertAlarmStatus(tech_alarm_ea.status);
	ea_alarm->caller_time = _alarm.Caller_Time;
	ea_alarm->report_time = _alarm.Report_time;

	ea_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ea_alarm->cso_name = _alarm.CSO_Name;
	ea_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ea_alarm->caller_name = _alarm.Caller_Name;
	ea_alarm->reported_by = _alarm.Reported_By;
	ea_alarm->reported_failure_class = tech_alarm_ea.reported_failure_class;

	ea_alarm->userId = pApp->sUserID;
	ea_alarm->remarks = m_sRemarks;
	ea_alarm->UMH_send_flag = tech_alarm_ea.UMH_send_flag;
	ea_alarm->problem_code = tech_alarm_ea.problem_code;

	ea_alarm->zoneId = tech_alarm_ea.zoneId;

	if (tech_alarm_ea.sDup.CompareNoCase("D") == 0)
		ea_alarm->dup = true;
	else
		ea_alarm->dup = false;

	WriteToLog(_T("SendEAAlarm"), ea_alarm);
	// send the UMH EMAS Alarm
	pClient->UMH_SendEAAlarm(pApp->sUserID, ea_alarm);
}

//jeye3 01/12/2005
void UMHCallInDlg::SendJEYEAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1; // EMAS/GLIDE/JEYE
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Tech_Alarm_JEYE_var jeye_alarm = new itransport::Tech_Alarm_JEYE;

	jeye_alarm->detectDate = tech_alarm_jeye.detectDate;
	jeye_alarm->detectDate = 1000*jeye_alarm->detectDate;
	jeye_alarm->ackDate = tech_alarm_jeye.ackDate;
	jeye_alarm->ackDate = 1000*jeye_alarm->ackDate;
	jeye_alarm->clearDate = tech_alarm_jeye.clearDate;
	jeye_alarm->clearDate  = 1000*jeye_alarm->clearDate;

	jeye_alarm->alarm_id = tech_alarm_jeye.alarm_id;
//	jeye_alarm->alarmCode = tech_alarm_jeye.alarmCode;
    jeye_alarm->problem_code = tech_alarm_jeye.problem_code;

	jeye_alarm->desc = tech_alarm_jeye.desc;
	jeye_alarm->equipment_code = tech_alarm_jeye.equipmentId;
	//jeye_alarm->freeText = tech_alarm_jeye.freeText;
	jeye_alarm->status = tech_alarm_jeye.status;
	jeye_alarm->caller_time = _alarm.Caller_Time;
	jeye_alarm->report_time = _alarm.Report_time;

	jeye_alarm->work_order_priority = _alarm.Work_Order_Priority;
	jeye_alarm->cso_name = _alarm.CSO_Name;
	jeye_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	jeye_alarm->caller_name = _alarm.Caller_Name;
	jeye_alarm->reported_by = _alarm.Reported_By;
	jeye_alarm->reported_failure_class = tech_alarm_jeye.reported_failure_class;
    jeye_alarm->failure_class = tech_alarm_jeye.reported_failure_class;

	jeye_alarm->userId = pApp->sUserID;
	jeye_alarm->remarks = m_sRemarks;
	jeye_alarm->UMH_send_flag = tech_alarm_jeye.UMH_send_flag;

	jeye_alarm->zoneId = tech_alarm_jeye.zoneId;

	if (tech_alarm_jeye.sDup.CompareNoCase("D") == 0)
		jeye_alarm->dup = true;
	else
		jeye_alarm->dup = false;

	WriteToLog(_T("SendJEYEAlarm"), jeye_alarm);

	//send the UMH JEYE Alarm

	 pClient->UMH_SendJEYEAlarm(pApp->sUserID, jeye_alarm);
}

void UMHCallInDlg::Show_EMAS_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

    m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_emas.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_emas.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_emas.detectDate));

	m_sEQTID = tech_alarm_emas.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_emas.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_emas.desc;

	if (
		tech_alarm_emas.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}
	else
	{
		m_scmbReportBy = tech_alarm_emas.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_emas.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_emas.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_emas.alarmCode);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_emas.remarks;

	m_sCSOName = tech_alarm_emas.cso_name;
	m_sContactNo = tech_alarm_emas.caller_contact_no;
	m_sCallerName = tech_alarm_emas.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_emas.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_emas.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::Show_EA_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

    m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_ea.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_ea.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ea.detectDate));

	m_sEQTID = tech_alarm_ea.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ea.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EA"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_ea.desc;

	if (
		tech_alarm_ea.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}
	else
	{
		m_scmbReportBy = tech_alarm_ea.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_ea.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_ea.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_ea.problem_code);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_ea.remarks;

	m_sCSOName = tech_alarm_ea.cso_name;
	m_sContactNo = tech_alarm_ea.caller_contact_no;
	m_sCallerName = tech_alarm_ea.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ea.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_ea.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::Show_Itpt_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

    m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_itpt.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_itpt.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.detectDate));

	m_sEQTID = tech_alarm_itpt.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_itpt.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("ITPT"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_itpt.desc;

	if (
		tech_alarm_itpt.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}
	else
	{
		m_scmbReportBy = tech_alarm_itpt.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_itpt.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_itpt.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_itpt.problem_code);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_itpt.remarks;

	m_sCSOName = tech_alarm_itpt.cso_name;
	m_sContactNo = tech_alarm_itpt.caller_contact_no;
	m_sCallerName = tech_alarm_itpt.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_itpt.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_itpt.caller_time;
	UpdateData(FALSE);
}

//jeye3 01/12/2005
void UMHCallInDlg::Show_JEYE_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

  	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_jeye.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_jeye.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.detectDate));

	m_sEQTID = tech_alarm_jeye.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_jeye.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("JEYE"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_jeye.desc;

//	m_cmbReportBy.ResetContent();

	if (
		tech_alarm_jeye.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = tech_alarm_jeye.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_jeye.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_jeye.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_jeye.problem_code);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_jeye.remarks;

	m_sCSOName = tech_alarm_jeye.cso_name;
	m_sContactNo = tech_alarm_jeye.caller_contact_no;
	m_sCallerName = tech_alarm_jeye.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_jeye.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_jeye.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::LoadProblemCode()
{
	POSITION pos = pApp->pUMHandling->problem_code_map.GetStartPosition();

	CORBA::ULong nKey;
	itransport::UMH_ProblemCode_var _val= new itransport::UMH_ProblemCode;
	m_cmbProblemCode.ResetContent();

	CString sTemp;
	while (pos != NULL)
	{
		pApp->pUMHandling->problem_code_map.GetNextAssoc(pos, nKey, _val);
		{
			sTemp = _val->FailureClass;

			if (GetFailureClass().CompareNoCase(sTemp) == 0 ) {
				m_cmbProblemCode.AddString(_val->Problem_Code);
			}
		}
	}

	m_cmbProblemCode.SetCurSel(0);
	m_cmbProblemCode.AddString(_T(""));
	OnSelchangeComboAlarmDetailsRptprobcode();
}

void UMHCallInDlg::SetFailureClass(CString strFC)
{
	sCurFailureClass = strFC;
}

CString UMHCallInDlg::GetFailureClass()
{
	return sCurFailureClass;
}

void UMHCallInDlg::OnSelchangeComboAlarmDetailsRptprobcode()
{
	CString sDesc, sFailClass;
	int nSel = m_cmbProblemCode.GetCurSel();
	m_cmbProblemCode.GetLBText(nSel, sDesc);

	if (sDesc.CompareNoCase("") == 0)
	{
		m_sProbCodeDesc = _T("");
		m_cProbCodeDesc.SetWindowText(m_sProbCodeDesc);

		return;
	}

	m_cmbFailureClass.GetWindowText(sFailClass);

	m_cProbCodeDesc.SetWindowText(CUMHandling::GetProblemDesc(sDesc, sFailClass));
}

CString UMHCallInDlg::GetWorkOrderPriority(long nKey)
{
	POSITION pos = pApp->pUMHandling->wo_priority_map.GetStartPosition();

	itransport::UMH_WO_Priority_var _val= new itransport::UMH_WO_Priority;

	pApp->pUMHandling->wo_priority_map.Lookup(nKey, _val);

	return _val->desc;
}

long UMHCallInDlg::GetGLIDEAlarmType(CString sAlarmCode)
{
	POSITION pos = pApp->pUMHandling->wo_priority_map.GetStartPosition();

	long nKey;
	itransport::GLIDE_Tech_Alarm_Desc_var _val = new itransport::GLIDE_Tech_Alarm_Desc;

	bool bFound(false);
	while (pos != NULL)
   {
	   pApp->pUMHandling->glide_tech_alarm_desc_map.GetNextAssoc(pos, nKey, _val);
	   if (_val->alarm_memonic == sAlarmCode)
	   {
		   bFound = true;
		   break;
	   }
   }

	if (bFound)
		return _val->alarm_code;
	else
		return -1;
}

CString UMHCallInDlg::GetGLIDEAlarmCode(long nType)
{
	itransport::GLIDE_Tech_Alarm_Desc_var _val = new itransport::GLIDE_Tech_Alarm_Desc;
	pApp->pUMHandling->glide_tech_alarm_desc_map.Lookup(nType, _val);

	CString sMem = _val->alarm_memonic;

	return sMem;
}

void UMHCallInDlg::SetSaveButton(BOOL status)
{
	bButtonStatus = status;
}

bool UMHCallInDlg::CheckReportByField()
{
	// check report by field is not null.
	UpdateData(TRUE);

	m_scmbReportBy.TrimLeft();
	m_scmbReportBy.TrimRight();
	if (m_scmbReportBy.CompareNoCase("") == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "The Reporty By field cannot be null, Please select or fill in the field.";
		dlg.DoModal();
		m_cmbReportBy.SetFocus();
		return false;
	}
	else if (m_scmbReportBy.GetLength() > 50)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please enter no more than 50 characters for the 'Reported by' field.";
		dlg.DoModal();
		m_cmbReportBy.SetFocus();
		return false;
	}
	else
		return true;
}

bool UMHCallInDlg::CheckID()
{
	// check data by field is not null.
	UpdateData(TRUE);

	m_sEQTID.TrimLeft();
	m_sEQTID.TrimRight();

   	if (m_sEQTID.CompareNoCase("") == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "The Control Equipment ID cannot be null, Action stopped ";
		dlg.DoModal();
    	return false;
	}

	// Region Alarm no Control Box checking
	if (m_sEQTID.Left(2).CompareNoCase("RC") == 0) // region alarm
	    return true;

	m_sControlBoxID.TrimLeft();
	m_sControlBoxID.TrimRight();

	if (m_sControlBoxID.CompareNoCase("") == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "The Control Box No cannot be null, Action stopped ";
		dlg.DoModal();
		return false;
	}

	return true;
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_EMAS_var emas_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(emas_alarm->detectDate/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(emas_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(emas_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", emas_alarm->alarm_id);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", emas_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarmCode: %s\n", emas_alarm->alarmCode);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", emas_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", emas_alarm->equipmentId );
	sWritToLog = sWritToLog + sTemp;
	sTemp.Format("freeText: %s\n", emas_alarm->freeText );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", emas_alarm->status );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_time: %s\n", CMappingBuffer::ConvertTimeToString(emas_alarm->caller_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("report_time: %s\n", CMappingBuffer::ConvertTimeToString(emas_alarm->report_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("work_order_priority: %d\n", emas_alarm->work_order_priority);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("cso_name: %s\n", emas_alarm->cso_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_contact_no: %s\n", emas_alarm->caller_contact_no);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_name: %s\n", emas_alarm->caller_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_by : %s\n", emas_alarm->reported_by);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_failure_class: %s\n", emas_alarm->reported_failure_class);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("userId : %s\n", emas_alarm->userId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("remarks  : %s\n", emas_alarm->remarks);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("UMH_send_flag   : %s\n", emas_alarm->UMH_send_flag);
	sWritToLog = sWritToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_EA_var ea_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(ea_alarm->detTime/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(ea_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(ea_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", ea_alarm->alarmID);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", ea_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarmCode: %ld\n", ea_alarm->alarmCode);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", ea_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", ea_alarm->equipID);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", ea_alarm->status );
	sWritToLog = sWritToLog + sTemp;


	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_Itpt_var itpt_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(itpt_alarm->detTime/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(itpt_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(itpt_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", itpt_alarm->alarmID);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", itpt_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarmCode: %ld\n", itpt_alarm->alarmCode);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", itpt_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", itpt_alarm->equipID);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", itpt_alarm->status );
	sWritToLog = sWritToLog + sTemp;


	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_JEYE_var jeye_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(jeye_alarm->detectDate/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(jeye_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(jeye_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", jeye_alarm->alarm_id);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", jeye_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", jeye_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", jeye_alarm->equipment_code );
	sWritToLog = sWritToLog + sTemp;
//	sTemp.Format("freeText: %s\n", jeye_alarm->freeText );
//	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", jeye_alarm->status );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_time: %s\n", CMappingBuffer::ConvertTimeToString(jeye_alarm->caller_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("report_time: %s\n", CMappingBuffer::ConvertTimeToString(jeye_alarm->report_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("work_order_priority: %d\n", jeye_alarm->work_order_priority);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("cso_name: %s\n", jeye_alarm->cso_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_contact_no: %s\n", jeye_alarm->caller_contact_no);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_name: %s\n", jeye_alarm->caller_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_by : %s\n", jeye_alarm->reported_by);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_failure_class: %s\n", jeye_alarm->reported_failure_class);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("userId : %s\n", jeye_alarm->userId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("remarks  : %s\n", jeye_alarm->remarks);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("UMH_send_flag   : %s\n", jeye_alarm->UMH_send_flag);
	sWritToLog = sWritToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_GLIDE_var glide_alarm)
{
	CString sWriteToLog, sTemp;
	CIWErrorLog log;

	sTemp.Format("%\nackDate: %s\n", CMappingBuffer::ConvertTimeToString(glide_alarm->ackDate/1000));
	sWriteToLog = sTemp;

	sTemp.Format("alarm_id: %s\n", glide_alarm->alarm_id);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("zone id: %d\n", glide_alarm->zoneId);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("alarm_type : %d\n", glide_alarm->alarm_type);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("clearDate : %s\n", CMappingBuffer::ConvertTimeToString(glide_alarm->clearDate/1000));
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("detectDate: %s\n", CMappingBuffer::ConvertTimeToString(glide_alarm->detectDate/1000));
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("desc: %s\n", glide_alarm->desc);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("source_id: %d\n", glide_alarm->source_id );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("status: %s\n", glide_alarm->status );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("report_time: %s\n", CMappingBuffer::ConvertTimeToString(glide_alarm->report_time/1000));
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("work_order_priority: %d\n", glide_alarm->work_order_priority);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("cso_name: %s\n", glide_alarm->cso_name );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("caller_contact_no: %s\n", glide_alarm->caller_contact_no );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("caller_name: %s\n", glide_alarm->caller_name );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("userId: %s\n", glide_alarm->userId );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("UMH_remarks: %s\n", glide_alarm->UMH_remarks );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("UMH_send_flag: %s\n", glide_alarm->UMH_send_flag );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("reported_by: %s\n", glide_alarm->reported_by );
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("reported_failure_class: %s\n", glide_alarm->reported_failure_class );
	sWriteToLog = sWriteToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWriteToLog);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::ITPT_UMH_ITSAlarmOpen_var _val)
{
	CString sWriteToLog, sTemp;
	CIWErrorLog log;

	sWriteToLog.Format("\nAlarm Start Time: %s\n", CMappingBuffer::ConvertTimeToString(_val->Alarm_Start_Time/1000));
	sTemp.Format("Alarm ID: %s\n", _val->Alarm_ID);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Problem Code: %s\n", _val->Reported_Problem_Code);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Remarks: %s\n", _val->Remarks);
	sWriteToLog = sWriteToLog + sTemp;

    sTemp.Format("work order priority: %d\n", _val->Work_Order_Priority);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Report by: %s\n", _val->Reported_By);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Origin: %d\n", _val->Origin);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Failure Class: %s\n", _val->Reported_Failure_Class);
	sWriteToLog = sWriteToLog + sTemp;

	sTemp.Format("Problem Code: %s\n", _val->Reported_Problem_Code);
	sWriteToLog = sWriteToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWriteToLog);
}

bool UMHCallInDlg::CheckProblemCodeField()
{
	UpdateData(TRUE);
	CString sCode;
	m_cmbProblemCode.GetWindowText(sCode);
	sCode.TrimLeft();
	sCode.TrimRight();

/*
	if (sCode.CompareNoCase("") == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "The Report Problem Code cannot be null, Please select the field.";
		dlg.DoModal();
		m_cmbProblemCode.SetFocus();
		return false;
	}
	else

  */
		return true;
}

bool UMHCallInDlg::IsRegionAlarm(int source_id)
{
	if (source_id >= 100000 && source_id <= 164000)
		return true;
	else
		return false;
}

long UMHCallInDlg::GetSourceID(CString sID)
{
	if (sID.Left(2).CompareNoCase("RC") == 0) // region alarm
	{
		const char *val = sID.Right(sID.GetLength() - 2);
		long temp = atol(val);
		temp = 1000 * (temp +100 - 1);
		return temp;
	}
	else
		return atol(sID);
}

void UMHCallInDlg::Show_TTDThreshlod_Details()
{
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
	((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

	m_cOrigin.EnableWindow(FALSE);

	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
	m_IrStartTime.EnableWindow(FALSE);
	m_BtnSt.EnableWindow(FALSE);
	m_cCallInTime.EnableWindow(FALSE);
	m_BtnCallTime.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_ttdthreshold.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_ttdthreshold.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(lStart_Time_In_Secs));

	m_sEQTID = tech_alarm_ttdthreshold.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ttdthreshold.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);

    m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_ttdthreshold.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString("TH");
	m_cmbProblemCode.SetCurSel(0);

	m_sProbCodeDesc =CMappingBuffer::TTD_Desc(tech_alarm_ttdthreshold);

/////////////////////////////

	if (
		tech_alarm_ttdthreshold.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = tech_alarm_ttdthreshold.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_ttdthreshold.work_order_priority));

	m_sRemarks = tech_alarm_ttdthreshold.remarks;

	m_sCSOName = tech_alarm_ttdthreshold.cso_name;
	m_sContactNo = tech_alarm_ttdthreshold.caller_contact_no;
	m_sCallerName = tech_alarm_ttdthreshold.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ttdthreshold.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_ttdthreshold.caller_time;

	UpdateData(FALSE);
}

void UMHCallInDlg::SendFireReadingAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Reading_Alarm_Fire_var  fire_alarm = new itransport::Reading_Alarm_Fire;

	fire_alarm->detectDate = reading_alarm_fire.detectDate;
	fire_alarm->detectDate = 1000*fire_alarm->detectDate;
	fire_alarm->ackTime = reading_alarm_fire.ackTime;
	fire_alarm->ackTime = 1000*fire_alarm->ackTime;
	fire_alarm->clearTime = 1000*reading_alarm_fire.clearTime;
//	fire_alarm->clearDate  = 1000*fire_alarm->clearDate;

	fire_alarm->alarm_id = reading_alarm_fire.alarm_id;
	fire_alarm->alarmCode = reading_alarm_fire.alarmCode;
 //   fire_alarm->problem_code = reading_alarm_fire.problem_code;

	fire_alarm->alarm_description = reading_alarm_fire.alarm_description;
	fire_alarm->equipmentId = reading_alarm_fire.equipmentId;
	fire_alarm->freeText = reading_alarm_fire.freeText;
	fire_alarm->status = reading_alarm_fire.status;

	fire_alarm->caller_time = _alarm.Caller_Time;
	fire_alarm->report_time = _alarm.Report_time;

	fire_alarm->work_order_priority = _alarm.Work_Order_Priority;
	fire_alarm->cso_name = _alarm.CSO_Name;
	fire_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	fire_alarm->caller_name = _alarm.Caller_Name;
	fire_alarm->reported_by = _alarm.Reported_By;
	fire_alarm->reported_failure_class = reading_alarm_fire.reported_failure_class;

	fire_alarm->userId = pApp->sUserID;
	fire_alarm->remarks = m_sRemarks;
	fire_alarm->UMH_send_flag = reading_alarm_fire.UMH_send_flag;

	fire_alarm->zoneId = reading_alarm_fire.zoneId;

	if (reading_alarm_fire.sDup.CompareNoCase("D") == 0)
		fire_alarm->dup = true;
	else
		fire_alarm->dup = false;

//	WriteToLog(_T("SendJEYEAlarm"), fire_alarm);

	//send the UMH fire reading Alarm

	 pClient->UMH_SendFireReadingAlarm(pApp->sUserID, fire_alarm);
}

void UMHCallInDlg::SendPMCSReadingAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Reading_Alarm_PMCS_var  pmcs_alarm = new itransport::Reading_Alarm_PMCS;

	pmcs_alarm->detectDate = reading_alarm_pmcs.detectDate;
	pmcs_alarm->detectDate = 1000*pmcs_alarm->detectDate;
	pmcs_alarm->ackTime = reading_alarm_pmcs.ackTime;
	pmcs_alarm->ackTime = 1000*pmcs_alarm->ackTime;
	pmcs_alarm->clearTime = 1000*reading_alarm_pmcs.clearTime;
//	fire_alarm->clearDate  = 1000*fire_alarm->clearDate;

	pmcs_alarm->alarm_id = reading_alarm_pmcs.alarm_id;
	pmcs_alarm->alarmCode = reading_alarm_pmcs.alarmCode;
 //   fire_alarm->problem_code = reading_alarm_fire.problem_code;

	pmcs_alarm->alarm_description = reading_alarm_pmcs.alarm_description;
	pmcs_alarm->equipmentId = reading_alarm_pmcs.equipmentId;
	pmcs_alarm->freeText = reading_alarm_pmcs.freeText;
	pmcs_alarm->status = reading_alarm_pmcs.status;

	pmcs_alarm->caller_time = _alarm.Caller_Time;
	pmcs_alarm->report_time = _alarm.Report_time;

	pmcs_alarm->work_order_priority = _alarm.Work_Order_Priority;
	pmcs_alarm->cso_name = _alarm.CSO_Name;
	pmcs_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	pmcs_alarm->caller_name = _alarm.Caller_Name;
	pmcs_alarm->reported_by = _alarm.Reported_By;
	pmcs_alarm->reported_failure_class = reading_alarm_pmcs.reported_failure_class;

	pmcs_alarm->userId = pApp->sUserID;
	pmcs_alarm->remarks = m_sRemarks;
	pmcs_alarm->UMH_send_flag = reading_alarm_pmcs.UMH_send_flag;

	if (reading_alarm_pmcs.sDup.CompareNoCase("D") == 0)
		pmcs_alarm->dup = true;
	else
		pmcs_alarm->dup = false;

//	WriteToLog(_T("SendJEYEAlarm"), fire_alarm);

	//send the UMH fire reading Alarm

	 pClient->UMH_SendPMCSReadingAlarm(pApp->sUserID, pmcs_alarm);
}

void UMHCallInDlg::SendTTDThresholdAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Tech_Alarm_TTDThreshold_var  ttd_alarm = new itransport::Tech_Alarm_TTDThreshold;

	ttd_alarm->detectDate = tech_alarm_ttdthreshold.detectDate;
	ttd_alarm->detectDate = 1000*ttd_alarm->detectDate;
	ttd_alarm->ackTime = tech_alarm_ttdthreshold.ackTime;
	ttd_alarm->ackTime = 1000*ttd_alarm->ackTime;
	ttd_alarm->clearDate = 1000*tech_alarm_ttdthreshold.clearDate;
//	fire_alarm->clearDate  = 1000*fire_alarm->clearDate;

	ttd_alarm->alarm_id = tech_alarm_ttdthreshold.alarm_id;
//	ttd_alarm->alarmCode = tech_alarm_ttdthreshold.alarmCode;
 //   fire_alarm->problem_code = reading_alarm_fire.problem_code;

//	ttd_alarm->alarm_description = tech_alarm_ttdthreshold.alarm_description;
	ttd_alarm->equipmentId = tech_alarm_ttdthreshold.equipmentId;
//	ttd_alarm->freeText = tech_alarm_ttdthreshold.freeText;
	ttd_alarm->status = tech_alarm_ttdthreshold.status;

	ttd_alarm->caller_time = _alarm.Caller_Time;
	ttd_alarm->report_time = _alarm.Report_time;

	ttd_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ttd_alarm->cso_name = _alarm.CSO_Name;
	ttd_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ttd_alarm->caller_name = _alarm.Caller_Name;
	ttd_alarm->reported_by = _alarm.Reported_By;
	ttd_alarm->reported_failure_class = tech_alarm_ttdthreshold.reported_failure_class;

	ttd_alarm->userId = pApp->sUserID;
	ttd_alarm->remarks = m_sRemarks;
	ttd_alarm->UMH_send_flag = tech_alarm_ttdthreshold.UMH_send_flag;

	if (tech_alarm_ttdthreshold.sDup.CompareNoCase("D") == 0)
		ttd_alarm->dup = true;
	else
		ttd_alarm->dup = false;

//	WriteToLog(_T("SendJEYEAlarm"), fire_alarm);

	 pClient->UMH_SendTTDThresholdAlarm(pApp->sUserID, ttd_alarm);
}

void UMHCallInDlg::Show_ReadingAlarmFire_Details()
{
		if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

   	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = reading_alarm_fire.alarm_id;

	lStart_Time_In_Secs = 	reading_alarm_fire.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_fire.detectDate));

	m_sEQTID = reading_alarm_fire.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_fire.zoneId);			//WangDa modified for TT172

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = reading_alarm_fire.alarm_description;

//	m_cmbReportBy.ResetContent();

	if (
		reading_alarm_fire.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = reading_alarm_fire.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(reading_alarm_fire.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(reading_alarm_fire.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(reading_alarm_fire.alarmCode);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = reading_alarm_fire.remarks;

	m_sCSOName = reading_alarm_fire.cso_name;
	m_sContactNo = reading_alarm_fire.caller_contact_no;
	m_sCallerName = reading_alarm_fire.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_fire.caller_time));

	lCallIn_Time_In_Secs = reading_alarm_fire.caller_time;

	UpdateData(FALSE);
}

void UMHCallInDlg::Show_ReadingAlarmPMCS_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = reading_alarm_pmcs.alarm_id;

	lStart_Time_In_Secs = 	reading_alarm_pmcs.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.detectDate));

	m_sEQTID = reading_alarm_pmcs.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(reading_alarm_pmcs.zoneId);				//WangDa modified for TT172

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("EMAS"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = reading_alarm_pmcs.alarm_description;

//	m_cmbReportBy.ResetContent();

	if (
		reading_alarm_pmcs.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = reading_alarm_pmcs.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(reading_alarm_pmcs.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(reading_alarm_pmcs.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(reading_alarm_pmcs.alarmCode);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = reading_alarm_pmcs.remarks;

	m_sCSOName = reading_alarm_pmcs.cso_name;
	m_sContactNo = reading_alarm_pmcs.caller_contact_no;
	m_sCallerName = reading_alarm_pmcs.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_pmcs.caller_time));

	lCallIn_Time_In_Secs = reading_alarm_pmcs.caller_time;

	UpdateData(FALSE);
}

/////////////////////// Short Tunnel Function start /////////////////
// save the reading alarm ST
bool UMHCallInDlg::SaveNewReadingAlarmST()
{
	bool bSend(false); // not send, just save
	bool bres = CallInReadingAlarmST(bSend);

	return bres;
}

bool UMHCallInDlg::SendNewST()
{
	bool bSend(true); // just send
	bool bres = CallInST_Alarm(bSend);
	return bres;
}

void UMHCallInDlg::SendSTAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Tech_Alarm_ST_var ST_alarm = new itransport::Tech_Alarm_ST;
	
	ST_alarm->detectDate = tech_alarm_ST.detectDate;
	ST_alarm->detectDate = 1000*ST_alarm->detectDate;
	ST_alarm->ackDate = tech_alarm_ST.ackDate;
	ST_alarm->ackDate = 1000*ST_alarm->ackDate;
	ST_alarm->clearDate = tech_alarm_ST.clearDate;
	ST_alarm->clearDate  = 1000*ST_alarm->clearDate;

	ST_alarm->alarm_id = tech_alarm_ST.alarm_id;
	ST_alarm->alarmCode = tech_alarm_ST.alarmCode;
    ST_alarm->problem_code = tech_alarm_ST.problem_code;

	ST_alarm->desc = tech_alarm_ST.desc;
	ST_alarm->equipmentId = tech_alarm_ST.equipmentId;
	//ST_alarm->freeText = tech_alarm_ST.freeText;
	ST_alarm->status = tech_alarm_ST.status;
	ST_alarm->caller_time = _alarm.Caller_Time;
	ST_alarm->report_time = _alarm.Report_time;

	ST_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ST_alarm->cso_name = _alarm.CSO_Name;
	ST_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ST_alarm->caller_name = _alarm.Caller_Name;
	ST_alarm->reported_by = _alarm.Reported_By;
	ST_alarm->reported_failure_class = tech_alarm_ST.reported_failure_class;

	ST_alarm->userId = pApp->sUserID;
	ST_alarm->remarks = m_sRemarks;
	ST_alarm->UMH_send_flag = tech_alarm_ST.UMH_send_flag;
/*-----------------WangDa added for WVT version-------------------*/
	ST_alarm->tunnelID = StringUtil::toString(tech_alarm_ST.zoneId - 81);
	if (tech_alarm_ST.zoneId == 81)
	{
		ST_alarm->tunnelName = "FCT";
		ST_alarm->zoneId = 81;
	}
	if (tech_alarm_ST.zoneId == 82)
	{
		ST_alarm->tunnelName = "WVT";
		ST_alarm->zoneId = 82;
	}
	if (tech_alarm_ST.zoneId == 83)
	{
		ST_alarm->tunnelName = "SGT";
		ST_alarm->zoneId = 83;
	}

	if (tech_alarm_ST.sDup.CompareNoCase("D") == 0)
		ST_alarm->dup = true;
	else
		ST_alarm->dup = false;

	WriteToLog(_T("SendSTAlarm"), ST_alarm);

	//send the UMH ST Alarm

	 pClient->UMH_SendSTAlarm(pApp->sUserID, ST_alarm);
}

void UMHCallInDlg::ShowNewST()
{
	long nTime = CTime::GetCurrentTime().GetTime();
	CString sTime, sWkID;
	sTime.Format("%ld", nTime);
	sWkID = pApp->wKStnId;

	sWkID.MakeUpper();
	m_sAlarmID = "CI_"+sWkID;
	m_sAlarmID = m_sAlarmID+"_";
	m_sAlarmID = m_sAlarmID+sTime;

	m_sEQTID = sNewSTEqtID;
	m_cOrigin.ResetContent();
	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	//m_cOrigin.AddString(_T("PUBLIC"));
	//m_cOrigin.EnableWindow(FALSE);
	ShowCallerOrigin();
	//m_cOrigin.SetCurSel(0);
	////////////////////////////////////////////////

	m_cmbPriority.SetCurSel(0);
	m_scmbReportBy = _T("FC");
	UpdateData(FALSE);
}

bool UMHCallInDlg::SaveNewST()
{
	bool bSend(false); // not send, just save
	bool bres = CallInST_Alarm(bSend);

	return bres;
}

bool UMHCallInDlg::CallInST_Alarm(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	PrepareCallinAlarm(_alarm);

	// fill in the contents
/*	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0; // Call in
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;*/

//-------------------------------------------------------------------------------------------
// ST type conversion
	itransport::Tech_Alarm_ST_var ST_alarm = new itransport::Tech_Alarm_ST;
	CString sWritToLog, sTemp;

	ST_alarm->detectDate = _alarm.Alarm_Start_Time;

	ST_alarm->clearDate = 0;

	ST_alarm->userId = pApp->sUserID;
	ST_alarm->desc = m_sProbCodeDesc;
//	ST_alarm->freeText = m_sProbCodeDesc;

	ST_alarm->alarm_id = m_sAlarmID;
	ST_alarm->equipmentId = _alarm.Asset_Code;

	ST_alarm->report_time = _alarm.Report_time;
	ST_alarm->work_order_priority = _alarm.Work_Order_Priority;
	ST_alarm->cso_name = _alarm.CSO_Name;
	ST_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	ST_alarm->caller_name = _alarm.Caller_Name;
	ST_alarm->reported_by = _alarm.Reported_By;
	ST_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
    ST_alarm->failure_class = _alarm.Reported_Failure_Class;

	ST_alarm->caller_time = _alarm.Caller_Time;
	ST_alarm->remarks = m_sRemarks;
	ST_alarm->problem_code= _alarm.Reported_Problem_Code;

	ST_alarm->remarks = m_sRemarks;
	/*-----------------WangDa added for WVT version-------------------*/
	ST_alarm->tunnelID = StringUtil::toString(tech_alarm_ST.zoneId - 81);
	if (tech_alarm_ST.zoneId == 81)
	{
		ST_alarm->tunnelName = "FCT";
		ST_alarm->zoneId = 81;
	}
	if (tech_alarm_ST.zoneId == 82)
	{
		ST_alarm->tunnelName = "WVT";
		ST_alarm->zoneId = 82;
	}
	if (tech_alarm_ST.zoneId == 83)
	{
		ST_alarm->tunnelName = "SGT";
		ST_alarm->zoneId = 83;
	}

	// if create new alarm, default value set to "ACK",
	if (tech_alarm_jeye.status.CompareNoCase("") == 0)
	{
		ST_alarm->status = "ACK";
		ST_alarm->ackDate = CTime::GetCurrentTime().GetTime();
	    ST_alarm->ackDate = ST_alarm->ackDate*1000;
	}
	else
		ST_alarm->status = tech_alarm_ST.status;

	ST_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	ST_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

	WriteToLog(_T("CallInST_Alarm"), ST_alarm);

	pClient->UMH_CallinAlarm_New_ST(pApp->sUserID, ST_alarm, bSend);

	return true;
}

void UMHCallInDlg::Show_ST_Alarm_Details()
{
	CIWErrorLog log;
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

    m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_ST.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_ST.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ST.detectDate));

	m_sEQTID = tech_alarm_ST.equipmentId;
	
	if(tech_alarm_ST.zoneId != 0)				//WangDa modified for WVT version
		m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ST.zoneId);
	else
		m_sZone = "ST";

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("ST"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_ST.desc;

//	m_cmbReportBy.ResetContent();

	if (
		tech_alarm_ST.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = tech_alarm_ST.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_ST.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_ST.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_ST.problem_code);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_ST.remarks;

	m_sCSOName = tech_alarm_ST.cso_name;
	m_sContactNo = tech_alarm_ST.caller_contact_no;
	m_sCallerName = tech_alarm_ST.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ST.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_ST.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_ST_var ST_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(ST_alarm->detectDate/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(ST_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(ST_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", ST_alarm->alarm_id);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", ST_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", ST_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", ST_alarm->equipmentId );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", ST_alarm->status );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_time: %s\n", CMappingBuffer::ConvertTimeToString(ST_alarm->caller_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("report_time: %s\n", CMappingBuffer::ConvertTimeToString(ST_alarm->report_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("work_order_priority: %d\n", ST_alarm->work_order_priority);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("cso_name: %s\n", ST_alarm->cso_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_contact_no: %s\n", ST_alarm->caller_contact_no);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_name: %s\n", ST_alarm->caller_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_by : %s\n", ST_alarm->reported_by);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_failure_class: %s\n", ST_alarm->reported_failure_class);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("userId : %s\n", ST_alarm->userId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("remarks  : %s\n", ST_alarm->remarks);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("UMH_send_flag   : %s\n", ST_alarm->UMH_send_flag);
	sWritToLog = sWritToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::Show_ReadingAlarmST_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

	m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = reading_alarm_st.alarm_id;

	lStart_Time_In_Secs = 	reading_alarm_st.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_st.detectDate));

	m_sEQTID = reading_alarm_st.equipmentId;

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("ST"));   
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = reading_alarm_st.alarm_description;

	if (
		reading_alarm_st.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = reading_alarm_st.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(reading_alarm_st.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(reading_alarm_st.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(reading_alarm_st.alarmCode);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = reading_alarm_st.remarks;

	m_sCSOName = reading_alarm_st.cso_name;
	m_sContactNo = reading_alarm_st.caller_contact_no;
	m_sCallerName = reading_alarm_st.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(reading_alarm_st.caller_time));

	lCallIn_Time_In_Secs = reading_alarm_st.caller_time;

	UpdateData(FALSE);
}

void UMHCallInDlg::SendSTReadingAlarm()
{
	UpdateData(TRUE);

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;
	_alarm.Reported_By = m_scmbReportBy;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 1;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

	itransport::Reading_Alarm_ST_var  st_alarm = new itransport::Reading_Alarm_ST;

	st_alarm->detectDate = reading_alarm_st.detectDate;
	st_alarm->detectDate = 1000*st_alarm->detectDate;
	st_alarm->ackTime = reading_alarm_st.ackTime;
	st_alarm->ackTime = 1000*st_alarm->ackTime;
	st_alarm->clearTime = 1000*reading_alarm_st.clearTime;
//	st_alarm->clearDate  = 1000*st_alarm->clearDate;

	st_alarm->alarm_id = reading_alarm_st.alarm_id;
	st_alarm->alarmCode = reading_alarm_st.alarmCode;
 //   st_alarm->problem_code = reading_alarm_st.problem_code;

	st_alarm->alarm_description = reading_alarm_st.alarm_description;
	st_alarm->equipmentId = reading_alarm_st.equipmentId;
	st_alarm->freeText = reading_alarm_st.freeText;
	st_alarm->status = reading_alarm_st.status;

	st_alarm->caller_time = _alarm.Caller_Time;
	st_alarm->report_time = _alarm.Report_time;

	st_alarm->work_order_priority = _alarm.Work_Order_Priority;
	st_alarm->cso_name = _alarm.CSO_Name;
	st_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	st_alarm->caller_name = _alarm.Caller_Name;
	st_alarm->reported_by = _alarm.Reported_By;
	st_alarm->reported_failure_class = reading_alarm_st.reported_failure_class;

	st_alarm->userId = pApp->sUserID;
	st_alarm->remarks = m_sRemarks;
	st_alarm->UMH_send_flag = reading_alarm_st.UMH_send_flag;
	/*-----------------WangDa added for WVT version-------------------*/
	st_alarm->tunnelID = StringUtil::toString(tech_alarm_ST.zoneId - 81);
	if (tech_alarm_ST.zoneId == 81)
	{
		st_alarm->tunnelName = "FCT";
	}
	if (tech_alarm_ST.zoneId == 82)
	{
		st_alarm->tunnelName = "WVT";
	}
	if (tech_alarm_ST.zoneId == 83)
	{
		st_alarm->tunnelName = "SGT";
	}

	if (reading_alarm_st.sDup.CompareNoCase("D") == 0)
		st_alarm->dup = true;
	else
		st_alarm->dup = false;

	//send the UMH st reading Alarm

	 pClient->UMH_SendSTReadingAlarm(pApp->sUserID, st_alarm);
}

bool UMHCallInDlg::SendCallInReadingAlarmST()
{
	bool bSend(true); // just send
	bool bres = CallInReadingAlarmST(bSend);

	return bres;
}

bool UMHCallInDlg::CallInReadingAlarmST(bool bSend)
{
	UpdateData(TRUE);

	// do some verification here
	if (lStart_Time_In_Secs == 0)
	{
		IWErrorMsgDlg dlg;
		dlg.m_sMsg = "Please fill in the alarm start time.";
		dlg.DoModal();

		return false;
	}

	if (CheckReportByField() == false)
		return false;

	CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();

	itransport::ITPT_UMH_ITSAlarmOpen _alarm;

	// fill in the contents
	_alarm.Caller_Time= lCallIn_Time_In_Secs;
	_alarm.Caller_Time = 1000*_alarm.Caller_Time;

	_alarm.Report_time = CTime::GetCurrentTime().GetTime();
	_alarm.Report_time = 1000* _alarm.Report_time;

	_alarm.Alarm_Start_Time = lStart_Time_In_Secs;
	_alarm.Alarm_Start_Time = 1000* _alarm.Alarm_Start_Time;

	_alarm.Work_Order_Priority = m_cmbPriority.GetCurSel();
	_alarm.CSO_Name = m_sCSOName;
	_alarm.Caller_Contact_No = m_sContactNo;
	_alarm.Caller_Name = m_sCallerName;

	_alarm.Reported_By = m_scmbReportBy;

	CString sFailureClass;
	m_cmbFailureClass.GetLBText(m_cmbFailureClass.GetCurSel(), sFailureClass);
	_alarm.Reported_Failure_Class = sFailureClass;

	CString sProblemCode;
	m_cmbProblemCode.GetLBText(m_cmbProblemCode.GetCurSel(), sProblemCode);
	_alarm.Reported_Problem_Code = sProblemCode;

	_alarm.WO_Desc = m_sProbCodeDesc;
	_alarm.Alarm_ID = m_sAlarmID;
	_alarm.Remarks = m_sRemarks;
	_alarm.Origin = 0;
	_alarm.Confirm_Flag = false; // duplicate alarm, still send, then set to true
	_alarm.Asset_Code = m_sEQTID;

//-------------------------------------------------------------------------------------------
// type conversion from the previous alarm to emas alarm
	itransport::Reading_Alarm_ST_var st_alarm = new itransport::Reading_Alarm_ST;
	CString sWritToLog, sTemp;

	st_alarm->detectDate = _alarm.Alarm_Start_Time;

	st_alarm->clearTime = 0;

	st_alarm->userId = pApp->sUserID;
	st_alarm->alarm_description = m_sProbCodeDesc; //?
	st_alarm->freeText = m_sProbCodeDesc;
	st_alarm->alarm_id = m_sAlarmID;
	st_alarm->equipmentId = _alarm.Asset_Code;

	st_alarm->report_time = _alarm.Report_time;
	st_alarm->work_order_priority = _alarm.Work_Order_Priority;
	st_alarm->cso_name = _alarm.CSO_Name;
	st_alarm->caller_contact_no = _alarm.Caller_Contact_No;
	st_alarm->caller_name = _alarm.Caller_Name;
	st_alarm->reported_by = _alarm.Reported_By;
	st_alarm->reported_failure_class = _alarm.Reported_Failure_Class;
	st_alarm->caller_time = _alarm.Caller_Time;
	st_alarm->remarks = m_sRemarks;
	st_alarm->alarmCode = _alarm.Reported_Problem_Code;

	st_alarm->remarks = m_sRemarks;
	/*-----------------WangDa added for WVT version-------------------*/
	st_alarm->tunnelID = StringUtil::toString(tech_alarm_ST.zoneId - 81);
	if (tech_alarm_ST.zoneId == 81)
	{
		st_alarm->tunnelName = "FCT";
	}
	if (tech_alarm_ST.zoneId == 82)
	{
		st_alarm->tunnelName = "WVT";
	}
	if (tech_alarm_ST.zoneId == 83)
	{
		st_alarm->tunnelName = "SGT";
	}
	// if create new alarm, default value set to "ACK",
	if (reading_alarm_st.status.CompareNoCase("") == 0)
	{
		st_alarm->status = "ACK";
		st_alarm->ackTime = CTime::GetCurrentTime().GetTime();
	    st_alarm->ackTime = st_alarm->ackTime*1000;
	}
	else
		st_alarm->status = reading_alarm_st.status;

	st_alarm->dup = false;

	/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
	CString _cr = "";
	this->GetDlgItem(IDC_COMBO_ALARM_DETAILS_ORIGIN)->GetWindowText(_cr);
	CStringArray array;
	GetSplitStrArray(array, _cr, "-");
	int origin_id = atoi(array.GetAt(0));
	st_alarm->caller_Origin = origin_id;
	/////////////////////////////////////////////////////////////////////////

//	WriteToLog(_T("CallInReadingAlarmst"), st_alarm);
	pClient->UMH_CallinAlarm_Update_ST(pApp->sUserID, st_alarm, bSend);

	return true;
}

/////////////////////// Short Tunnel Function end /////////////////

////////////////////////////////////////////////////////////////////////////////////
//                         ERS Alarm functin                                      //
////////////////////////////////////////////////////////////////////////////////////

void UMHCallInDlg::Show_ERS_Alarm_Details()
{
	if (bButtonStatus == FALSE)
	{
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERNAME))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CALLERCONTACTNO))->SetReadOnly(TRUE);
		((CEdit*)GetDlgItem(IDC_EDIT_ALARM_DETAILS_CSONAME))->SetReadOnly(TRUE);

		m_cOrigin.EnableWindow(FALSE);

		m_cmbFailureClass.EnableWindow(FALSE);
		m_cmbProblemCode.EnableWindow(FALSE);

		GetDlgItem(IDC_BUTTON_ALARM_DETAILS_SAVE)->EnableWindow(FALSE);
		m_IrStartTime.EnableWindow(FALSE);
		m_BtnSt.EnableWindow(FALSE);
		m_cCallInTime.EnableWindow(FALSE);
		m_BtnCallTime.EnableWindow(FALSE);
	}

    m_cmbFailureClass.EnableWindow(FALSE);
	m_cmbProblemCode.EnableWindow(FALSE);

	m_sAlarmID = tech_alarm_ERS.alarm_id;

	lStart_Time_In_Secs = 	tech_alarm_ERS.detectDate;
	m_IrStartTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ERS.detectDate));

	m_sEQTID = tech_alarm_ERS.equipmentId;
	m_sZone = CMappingBuffer::GetZoneDesc(tech_alarm_ERS.zoneId);

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T("ERS"));
	m_cOrigin.SetCurSel(0);

	m_sProbCodeDesc = tech_alarm_ERS.desc;

//	m_cmbReportBy.ResetContent();

	if (
		tech_alarm_ERS.reported_by == _T("")
		&&
		m_cmbReportBy.IsWindowEnabled()
		)
	{
		m_scmbReportBy = _T("FC");
	}

	else
	{
		m_scmbReportBy = tech_alarm_ERS.reported_by;

		int res = m_cmbReportBy.FindStringExact(0, m_scmbReportBy);
		if (res == CB_ERR) // string not found in the list
		{
			m_cmbReportBy.AddString(m_scmbReportBy);
			m_cmbReportBy.SelectString(0, m_scmbReportBy);
		}
	}

	// priority
	m_cmbPriority.SelectString(0, GetWorkOrderPriority(tech_alarm_ERS.work_order_priority));

	m_cmbFailureClass.ResetContent();
	m_cmbFailureClass.AddString(tech_alarm_ERS.reported_failure_class);
	m_cmbFailureClass.SetCurSel(0);

	m_cmbProblemCode.ResetContent();
	m_cmbProblemCode.AddString(tech_alarm_ERS.problem_code);
	m_cmbProblemCode.SetCurSel(0);

	m_sRemarks = tech_alarm_ERS.remarks;

	m_sCSOName = tech_alarm_ERS.cso_name;
	m_sContactNo = tech_alarm_ERS.caller_contact_no;
	m_sCallerName = tech_alarm_ERS.caller_name;

	m_cCallInTime.SetWindowText(CMappingBuffer::ConvertTimeToString(tech_alarm_ERS.caller_time));

	lCallIn_Time_In_Secs = tech_alarm_ERS.caller_time;
	UpdateData(FALSE);
}

void UMHCallInDlg::WriteToLog(CString sMethodName, itransport::Tech_Alarm_ERS_var ERS_alarm )
{
	CString sWritToLog, sTemp;
	CIWErrorLog log;

	sWritToLog.Format("\ndetect date: %s\n", CMappingBuffer::ConvertTimeToString(ERS_alarm->detectDate/1000));
	sTemp.Format("ackDate: %s\n", CMappingBuffer::ConvertTimeToString(ERS_alarm->ackDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("clearDate: %s\n", CMappingBuffer::ConvertTimeToString(ERS_alarm->clearDate/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("alarm id: %s\n", ERS_alarm->alarm_id);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("zone id: %d\n", ERS_alarm->zoneId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("desc: %s\n", ERS_alarm->desc);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("equipmentId: %s\n", ERS_alarm->equipmentId );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("status: %s\n", ERS_alarm->status );
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_time: %s\n", CMappingBuffer::ConvertTimeToString(ERS_alarm->caller_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("report_time: %s\n", CMappingBuffer::ConvertTimeToString(ERS_alarm->report_time/1000));
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("work_order_priority: %d\n", ERS_alarm->work_order_priority);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("cso_name: %s\n", ERS_alarm->cso_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_contact_no: %s\n", ERS_alarm->caller_contact_no);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("caller_name: %s\n", ERS_alarm->caller_name);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_by : %s\n", ERS_alarm->reported_by);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("reported_failure_class: %s\n", ERS_alarm->reported_failure_class);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("userId : %s\n", ERS_alarm->userId);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("remarks  : %s\n", ERS_alarm->remarks);
	sWritToLog = sWritToLog + sTemp;

	sTemp.Format("UMH_send_flag   : %s\n", ERS_alarm->UMH_send_flag);
	sWritToLog = sWritToLog + sTemp;

	log.InsertLog(_T("UMH"), sMethodName, sWritToLog);
}

void UMHCallInDlg::ShowCallerOrigin()
{
	itransport::StringSeq_var seqvar;
	BOOL bResult(FALSE);

	try{
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		CString sUserID = pFrame->m_Globe.sCurrentUserID;

		CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();
		bResult = pClient->Get_Caller_Origin(sUserID, seqvar);

		int nDefault = 0;

		if (bResult)
		{
		   CString str;
		   for (int i = 0; i < seqvar->length(); i++) {
			str = (*seqvar)[i];
			m_cOrigin.AddString(str);

			/*ver 6.35 - set default caller origin value*/
			CStringArray array;
			GetSplitStrArray(array, str, "-");
			CString sTemp = array[0];
			sTemp.TrimLeft();
			sTemp.TrimRight();
			if(sTemp.CompareNoCase("1004")==0)//default is 1004 operation
			{
				nDefault = i;
			}
		   }
		}

		/*ver 6.35 - set default caller origin value*/
		m_cOrigin.SetCurSel(nDefault);
		//m_cOrigin.SetCurSel(0);
	}
	catch(...){
		CIWErrorLog log;
		log.InsertExceptionError(_T(""), "Failed in get Alarm Caller Origin.");
		return;
	}
}

/* ver 6.34 - MJR94 - new "Caller_Origin" field*/
void UMHCallInDlg::GetSplitStrArray(CStringArray &array, CString sData, CString sSplitFlag)
{
	if (sData.Right(1) != sSplitFlag) sData +=sSplitFlag;

	CString sTemp;
	int pos =-1;
	while ((pos=sData.Find(sSplitFlag, 0)) != -1)
	{
		sTemp = sData.Left(pos);
		array.Add(sTemp);

		sData = sData.Right(sData.GetLength() - pos - 1);
	}
}

/* ver 6.34 - MJR94 - new "Caller_Origin" field, this function is to show selected caller origin*/
void UMHCallInDlg::Show_Caller_Origin(UMH_ALARM_TYPE type)
{
	int origin_id;
	switch(m_Type)
	{
		case UMH_CALLIN_EMAS:
			origin_id = tech_alarm_emas.caller_origin;
			break;

		case UMH_CALLIN_EA:
			origin_id = tech_alarm_ea.caller_origin;
			break;

		case UMH_CALLIN_READINGALARM_FIRE:
			origin_id = reading_alarm_fire.caller_origin;
			break;

		case UMH_CALLIN_READINGALARM_PMCS:
			origin_id = reading_alarm_pmcs.caller_origin;
			break;

		case UMH_CALLIN_TTD_THRESHOLD:
			origin_id = tech_alarm_emas.caller_origin;
			break;

		case UMH_CALLIN_GLIDE:
			origin_id = tech_alarm_glide.caller_origin;
			break;

		case UMH_CALLIN_JEYE:
			origin_id = tech_alarm_jeye.caller_origin;
			break;

		case UMH_CALLIN_ST:
			origin_id = tech_alarm_ST.caller_origin;
			break;

		case UMH_CALLIN_READINGALARM_ST:
			origin_id = reading_alarm_st.caller_origin;
			break;

		case SEND_EMAS_CI_UMH: // Send the saved EMAS Call in Alarm
			origin_id = tech_alarm_emas.caller_origin;
			break;

		case SEND_EA_CI_UMH:
			origin_id = tech_alarm_ea.caller_origin;
			break;

		case SEND_GLIDE_CI_UMH:
			origin_id = tech_alarm_glide.caller_origin;
			break;

		case SEND_JEYE_CI_UMH:
			origin_id = tech_alarm_jeye.caller_origin;
			break;

		case SEND_ST_CI_UMH:
			origin_id = tech_alarm_ST.caller_origin;
			break;

		case SEND_READINGALARM_FIRE_CI_UMH:
			origin_id = reading_alarm_fire.caller_origin;
			break;

		case SEND_READINGALARM_PMCS_CI_UMH:
			origin_id = reading_alarm_pmcs.caller_origin;
			break;

		case SEND_READINGALARM_ST_CI_UMH:
			origin_id = reading_alarm_st.caller_origin;
			break;
	}

	CString str;
	str.Format("%d", origin_id);

	itransport::StringSeq_var seqvar;
	BOOL bResult(FALSE);
	CString temp;
	int selected = 0;

	try {
		CIWApp *pApp = (CIWApp *) AfxGetApp();
		CMainFrame *pFrame = (CMainFrame*) (pApp->m_pMainWnd);
		CString sUserID = pFrame->m_Globe.sCurrentUserID;

		CCorbaIwClient *pClient = pApp->pCorbaIW->GetIwCorbaClient();
		bResult = pClient->Get_Caller_Origin(sUserID, seqvar);

		if (bResult)
		{
			for (int i = 0; i < seqvar->length(); i++)
			{
				temp = (*seqvar)[i];
				CStringArray array;
				GetSplitStrArray(array, temp, "-");
				CString tmp = array[0];
				tmp.TrimRight();
				tmp.TrimLeft();

				if(tmp == str)
				{
					selected = i;
					break;
				}
			}
		}
	} catch(...) {
		CIWErrorLog log;
		log.InsertExceptionError(_T(""), "Failed in get Alarm Caller Origin.");
		return;
	}

	m_cOrigin.ResetContent();
	m_cOrigin.AddString(_T(temp));
	m_cOrigin.SetCurSel(0);
}

