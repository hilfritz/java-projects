// PartnerDlg.cpp : implementation file
//
/********************************************************************
	created:	2003/10/28
	created:	28:10:2003   18:16
	filename: 	C:\IW\PartnerDlg.cpp
	file path:	C:\IW
	file base:	PartnerDlg
	file ext:	cpp
	author:		Zhouliang
	modified:   Yinghe
	purpose:
*********************************************************************/

#include "stdafx.h"
#include "IW.h"
#include "PartnerDlg.h"
#include "MainFrm.h" // *YL
#include "Els2Dlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CPartnerDlg dialog

CPartnerDlg::CPartnerDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CPartnerDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CPartnerDlg)
	m_sPersonInCharge = _T("");
	m_sVehicleNo = _T("");
	//}}AFX_DATA_INIT

	Partner_Notification_Time = 0; // time in second
	Partner_Arrival_Time = 0; // time in second
	Partner_Departure_Time = 0; // time in second

	bCurFlag = true;
}

void CPartnerDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CPartnerDlg)
	DDX_Control(pDX, IDSAVE, m_save);
	DDX_Control(pDX, IDC_VEH_NO, m_veh_no);
	DDX_Control(pDX, IDC_PERSON_IN_CHARGE, m_person_in_charge);
	DDX_Control(pDX, IDC_CBO_PARTNER_TYPE, m_cbo_partner_type);
	DDX_Control(pDX, IDC_PARTNER_ARRIVAL_TIME_BTN, m_partner_arrival_time_btn);
	DDX_Control(pDX, IDC_PARTNER_NOTIFICATION_TIME_BTN, m_partner_notification_time_btn);
	DDX_Control(pDX, IDC_PARTNER_DEPARTURE_TIME_BTN, m_partner_departure_time_btn);
	DDX_Control(pDX, IDC_PARTNER_ARRIVAL_TIME, m_partner_arrival_time);
	DDX_Control(pDX, IDC_PARTNER_DEPARTURE_TIME, m_partner_departure_time);
	DDX_Control(pDX, IDC_PARTNER_NOTIFICATION_TIME, m_partner_notification_time);
	DDX_Text(pDX, IDC_PERSON_IN_CHARGE, m_sPersonInCharge);
	DDV_MaxChars(pDX, m_sPersonInCharge, 50);
	DDX_Text(pDX, IDC_VEH_NO, m_sVehicleNo);
	DDV_MaxChars(pDX, m_sVehicleNo, 10);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CPartnerDlg, CDialog)
	//{{AFX_MSG_MAP(CPartnerDlg)
	ON_BN_CLICKED(IDC_PARTNER_ARRIVAL_TIME, OnPartnerArrivalTime)
	ON_BN_CLICKED(IDC_PARTNER_NOTIFICATION_TIME, OnPartnerNotificationTime)
	ON_BN_CLICKED(IDC_PARTNER_DEPARTURE_TIME, OnPartnerDepartureTime)
	ON_BN_CLICKED(IDC_PARTNER_NOTIFICATION_TIME_BTN, OnPartnerNotificationTimeBtn)
	ON_BN_CLICKED(IDC_PARTNER_ARRIVAL_TIME_BTN, OnPartnerArrivalTimeBtn)
	ON_BN_CLICKED(IDC_PARTNER_DEPARTURE_TIME_BTN, OnPartnerDepartureTimeBtn)
	ON_BN_CLICKED(IDSAVE, OnSave)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CPartnerDlg message handlers

BOOL CPartnerDlg::OnInitDialog()
{
	CControllableDialog::OnInitDialog();

	CIWApp *pApp = ((CIWApp*)AfxGetApp());
	if (!m_partner_notification_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_partner_arrival_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_partner_departure_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS))
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	m_cbo_partner_type.ResetContent();

	for (int i= 0; i<pApp->pIRHandling->IrPartnerTypeBuffer.GetSize();i++)
	{
		if (pApp->pIRHandling->IrPartnerTypeBuffer[i].DISP_SEQ != -1)
			m_cbo_partner_type.AddString(pApp->pIRHandling->IrPartnerTypeBuffer[i].PARTNER_TYPE_DESC);
	}

	if (strStatus == "edit") {
		CString strNT, strAT, strDT;

		SelectPartnerCombo(stPartnerData.strPartnerType);
		m_veh_no.SetWindowText(stPartnerData.strVehNo);
		m_person_in_charge.SetWindowText(stPartnerData.strPersonInCharge);

		Partner_Notification_Time = stPartnerData.Partner_Notification_Time;
		Partner_Arrival_Time = stPartnerData.Partner_Arrival_Time;
		Partner_Departure_Time = stPartnerData.Partner_Departure_Time;

		CTime ctNT(Partner_Notification_Time);
		CTime ctAT(Partner_Arrival_Time);
		CTime ctDT(Partner_Departure_Time);
		if (ctNT >0)
			strNT = CMappingBuffer::ConvertTimeToString(ctNT.GetTime());
		if (ctAT > 0)
			strAT = CMappingBuffer::ConvertTimeToString(ctAT.GetTime());
		if (ctDT >0)
			strDT = CMappingBuffer::ConvertTimeToString(ctDT.GetTime());

		m_partner_notification_time.SetWindowText(strNT);
		m_partner_arrival_time.SetWindowText(strAT);
		m_partner_departure_time.SetWindowText(strDT);
	}

	if (GetFlag() == false)
		DisableAllEditableControls();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CPartnerDlg::SelectPartnerCombo(CString partner)
{
	CString temp = "";
	int iStart = 0;
	while (partner.CompareNoCase(temp) != 0)
	{
		iStart = m_cbo_partner_type.FindString(iStart, partner);
		if (iStart == CB_ERR)
			break;
		else
			m_cbo_partner_type.GetLBText(iStart, temp);
	}
	if (iStart >= 0)
		m_cbo_partner_type.SetCurSel(iStart);
}

void CPartnerDlg::OnPartnerNotificationTime()
{
	CIWErrorLog log;

	if ((!CEls2Dlg.isItemModificable) && (strStatus.CompareNoCase("edit") == 0))
	{
		log.Trace("CPartnerDlg::OnPartnerNotificationTime","not moficicable");
		return;
	}
	else
	{
		log.Trace("CPartnerDlg::OnPartnerNotificationTime","moficicable");
	}

	CTime myTime = Partner_Notification_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
    setTimeDlg.m_TimerFormatNoSecond =true;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_partner_notification_time.SetWindowText(strDate);
		//store date
		Partner_Notification_Time = myTime.GetTime(); // time in second
	}
}

void CPartnerDlg::OnPartnerArrivalTime()
{
	// TODO: Add your control notification handler code here
	CTime myTime = Partner_Arrival_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
    setTimeDlg.m_TimerFormatNoSecond =true;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_partner_arrival_time.SetWindowText(strDate);
		//store date
		Partner_Arrival_Time = myTime.GetTime(); // time in second
	}
}

void CPartnerDlg::OnPartnerDepartureTime()
{
	// TODO: Add your control notification handler code here
	CTime myTime = Partner_Departure_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
    setTimeDlg.m_TimerFormatNoSecond =true;
	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		CString strDate ;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_partner_departure_time.SetWindowText(strDate);
		//store date
		Partner_Departure_Time = myTime.GetTime(); // time in second
	}
}

void CPartnerDlg::OnPartnerNotificationTimeBtn()
{
	CIWErrorLog log;

	if ((!CEls2Dlg.isItemModificable) && (strStatus.CompareNoCase("edit") == 0))
	{
		log.Trace("CPartnerDlg::OnPartnerNotificationTimeBtn","not moficicable");
		return;
	}
	else
	{
		log.Trace("CPartnerDlg::OnPartnerNotificationTimeBtn","moficicable");
	}


	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_partner_notification_time.SetWindowText(strDate);
	//store date
    // Modified by Yang xiaobo 20/01/2006 add Timer no second format
	Partner_Notification_Time = myTime.GetTime() - myTime.GetSecond();
}

void CPartnerDlg::OnPartnerArrivalTimeBtn()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate =CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_partner_arrival_time.SetWindowText(strDate);
	//store date
	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
	Partner_Arrival_Time = myTime.GetTime()  - myTime.GetSecond();
}

void CPartnerDlg::OnPartnerDepartureTimeBtn()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_partner_departure_time.SetWindowText(strDate);
	//store date
	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
	Partner_Departure_Time = myTime.GetTime() - myTime.GetSecond();
}

void CPartnerDlg::OnSave()
{
	UpdateData(TRUE);
	CString str = "";
	time_t time = 0;
	CString strErr;
	bool bCheckTime(true), bCheckPartner(true);
	// check time
	if ( Partner_Notification_Time <=0)
	{
		bCheckTime = false;
		stPartnerData.Partner_Notification_Time = 0;
	}

	else
	{
		stPartnerData.Partner_Notification_Time = Partner_Notification_Time;
	}

	if (Partner_Arrival_Time <=0)
	{
		stPartnerData.Partner_Arrival_Time = 0;
	}
	else
	{
		stPartnerData.Partner_Arrival_Time = Partner_Arrival_Time;
	}

	if (Partner_Departure_Time<=0)
	{
		stPartnerData.Partner_Departure_Time = 0;
	}
	else
	{
		stPartnerData.Partner_Departure_Time = Partner_Departure_Time;
	}

	// check text
	m_cbo_partner_type.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stPartnerData.strPartnerType = _T("");
	}
	else {
		stPartnerData.strPartnerType = str;
	}

	m_veh_no.GetWindowText(str);
	//str.TrimLeft();
	//str.TrimRight();
	int no_of_wp_Veh = str.Remove(' ');
	str.MakeUpper();

	if (str.GetLength() <= 0) {
		stPartnerData.strVehNo = _T("");
	}
	else {
		stPartnerData.strVehNo = str;
	}

	m_person_in_charge.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stPartnerData.strPersonInCharge = _T("");
	}
	else {
		stPartnerData.strPersonInCharge = str;
	}

	if ( bCheckTime == false )
	{
		strErr.Format("The Inform Time shall be filled in !");
		IWErrorMsgDlg dlg;
		dlg.nType = 1;
		dlg.m_sMsg = strErr;
		dlg.DoModal();
		return;
	}

	if (bCheckPartner == false)
	{
		strErr.Format("The Partner Info is not selected !");
		IWErrorMsgDlg dlg;
		dlg.nType = 1;
		dlg.m_sMsg = strErr;
		dlg.DoModal();

		return;
	}

		// good input
		CDialog::OnOK();
}

void CPartnerDlg::DisableAllEditableControls()
{
	m_veh_no.EnableWindow(FALSE);
	m_person_in_charge.EnableWindow(FALSE);
	m_cbo_partner_type.EnableWindow(FALSE);
	m_partner_arrival_time_btn.EnableWindow(FALSE);
	m_partner_notification_time_btn.EnableWindow(FALSE);
	m_partner_departure_time_btn.EnableWindow(FALSE);

	m_partner_arrival_time.EnableWindow(FALSE);
	m_partner_departure_time.EnableWindow(FALSE);
	m_partner_notification_time.EnableWindow(FALSE);

    m_save.EnableWindow(FALSE);
}

void CPartnerDlg::SetFlag(bool bFlag)
{
	bCurFlag = bFlag;
}

bool CPartnerDlg::GetFlag()
{
	return bCurFlag;
}

void CPartnerDlg::OnCancel()
{
	CDialog::OnCancel();
}

void CPartnerDlg::OnSysCommand(UINT nID, LPARAM lParam)
{
	CControllableDialog::OnSysCommand(nID, lParam);
}
