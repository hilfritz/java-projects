// TowInfoDlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "TowInfoDlg.h"
#include "MainFrm.h" // *YL


#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif
//added by XS
#define XSTART		150
#define XEVENT1COL	XSTART + 600
#define NEXTLINE	45

/////////////////////////////////////////////////////////////////////////////
// CTowInfoDlg dialog


CTowInfoDlg::CTowInfoDlg(CWnd* pParent /*=NULL*/)
	: CControllableDialog(CTowInfoDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTowInfoDlg)
	m_sTowVehNo = _T("");
	m_sIncidentVehNo = _T("");
	m_sCompanyName = _T("");
	m_sPersonInCharge = _T("");
	m_sTCReportNo = _T("");
	m_sCarParkArea = _T("");
	m_sCarParkBlock = _T("");
	m_sCarParkLot = _T("");
	//}}AFX_DATA_INIT

	Tow_Notification_Time = 0; // time in second, should be *1000 before sending out
	Tow_Arrival_Time = 0; // time in second, should be *1000 before sending out
	Tow_Departure_Time = 0; // time in second, should be *1000 before sending out
	bCurFlag = true;

}


void CTowInfoDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTowInfoDlg)
	DDX_Control(pDX, IDOK, m_save);
	DDX_Control(pDX, IDC_COMPANY_NAME, m_CompanyName);
	DDX_Control(pDX, IDC_TOW_VEH_TC_REPORT_NO, m_tow_veh_tc_report_no);
	DDX_Control(pDX, IDC_TOW_VEH_PIC_ID, m_tow_veh_pic_id);
	DDX_Control(pDX, IDC_TOW_VEH_NO, m_tow_veh_no);
	DDX_Control(pDX, IDC_CARPARK_LOT, m_carpark_lot);
	DDX_Control(pDX, IDC_CARPARK_BLOCK, m_carpark_block);
	DDX_Control(pDX, IDC_CARPARK_AREA, m_carpark_area);
	DDX_Control(pDX, IDC_CBO_TOW_VEH_TYPE, m_cbo_tow_veh_type);
	DDX_Control(pDX, IDC_CBO_INCIDENT_VEH_TYPE, m_cbo_incident_veh_type);
	DDX_Control(pDX, IDC_INCIDENT_VEH_NO, m_incident_veh_no);
	DDX_Control(pDX, IDC_CBO_STATUS, m_cbo_status);
	DDX_Control(pDX, IDC_TOW_VEH_ARRIVAL_TIME, m_tow_veh_arrival_time);
	DDX_Control(pDX, IDC_TOW_VEH_NOTIFICATION_TIME, m_tow_veh_notification_time);
	DDX_Control(pDX, IDC_TOW_VEH_DEPARTURE_TIME, m_tow_veh_departure_time);
	DDX_Control(pDX, IDC_TOW_VEH_DEPARTURE_TIME_BTN, m_tow_veh_departure_time_btn);
	DDX_Control(pDX, IDC_TOW_VEH_NOTIFICATION_TIME_BTN, m_tow_veh_notification_time_btn);
	DDX_Control(pDX, IDC_TOW_VEH_ARRIVAL_TIME_BTN, m_tow_veh_arrival_time_btn);
	DDX_Text(pDX, IDC_TOW_VEH_NO, m_sTowVehNo);
	DDV_MaxChars(pDX, m_sTowVehNo, 10);
	DDX_Text(pDX, IDC_INCIDENT_VEH_NO, m_sIncidentVehNo);
	DDV_MaxChars(pDX, m_sIncidentVehNo, 10);
	DDX_Text(pDX, IDC_COMPANY_NAME, m_sCompanyName);
	DDV_MaxChars(pDX, m_sCompanyName, 20);
	DDX_Text(pDX, IDC_TOW_VEH_PIC_ID, m_sPersonInCharge);
	DDV_MaxChars(pDX, m_sPersonInCharge, 50);
	DDX_Text(pDX, IDC_TOW_VEH_TC_REPORT_NO, m_sTCReportNo);
	DDV_MaxChars(pDX, m_sTCReportNo, 10);
	DDX_Text(pDX, IDC_CARPARK_AREA, m_sCarParkArea);
	DDV_MaxChars(pDX, m_sCarParkArea, 60);
	DDX_Text(pDX, IDC_CARPARK_BLOCK, m_sCarParkBlock);
	DDV_MaxChars(pDX, m_sCarParkBlock, 19);
	DDX_Text(pDX, IDC_CARPARK_LOT, m_sCarParkLot);
	DDV_MaxChars(pDX, m_sCarParkLot, 19);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CTowInfoDlg, CDialog)
	//{{AFX_MSG_MAP(CTowInfoDlg)
	ON_BN_CLICKED(IDC_TOW_VEH_NOTIFICATION_TIME, OnTowVehNotificationTime)
	ON_BN_CLICKED(IDC_TOW_VEH_ARRIVAL_TIME, OnTowVehArrivalTime)
	ON_BN_CLICKED(IDC_TOW_VEH_DEPARTURE_TIME, OnTowVehDepartureTime)
	ON_BN_CLICKED(IDC_TOW_VEH_NOTIFICATION_TIME_BTN, OnTowVehNotificationTimeBtn)
	ON_BN_CLICKED(IDC_TOW_VEH_ARRIVAL_TIME_BTN, OnTowVehArrivalTimeBtn)
	ON_BN_CLICKED(IDC_TOW_VEH_DEPARTURE_TIME_BTN, OnTowVehDepartureTimeBtn)
	ON_BN_CLICKED(IDOK, OnSave)
	ON_WM_SYSCOMMAND()
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CTowInfoDlg message handlers


//*YL*------------------------------------------
BOOL CTowInfoDlg::OnInitDialog() 
{
	CControllableDialog::OnInitDialog();
	CIWApp *pApp = ((CIWApp*)AfxGetApp());
	// TODO: Add extra initialization here
	if (!m_tow_veh_notification_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_tow_veh_arrival_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_tow_veh_departure_time_btn.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS))
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}


	m_cbo_status.ResetContent();
	
	for (int i=0; i<pApp->pIRHandling->IrTowingTypeBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrTowingTypeBuffer[i].DISP_SEQ != -1)
			m_cbo_status.AddString(pApp->pIRHandling->IrTowingTypeBuffer[i].TOWING_TYPE_DESC);
	}
	m_cbo_status.SetCurSel(0);

	m_cbo_incident_veh_type.ResetContent();
	
	for (i= 0; i<pApp->pIRHandling->IrVehCatBuffer.GetSize(); i++)
	{
		if (pApp->pIRHandling->IrVehCatBuffer[i].DISP_SEQ != -1)
			m_cbo_incident_veh_type.AddString(pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC);
	}
	
	m_cbo_incident_veh_type.SetCurSel(0);

	m_cbo_tow_veh_type.ResetContent();
	
	CString sCat;
	for (i= 0; i<pApp->pIRHandling->IrVehCatBuffer.GetSize(); i++)
	{
		if( (pApp->pIRHandling->IrVehCatBuffer[i].TOW_FLAG == 3) &&(pApp->pIRHandling->IrVehCatBuffer[i].DISP_SEQ !=-1))
		{
		//	if (pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID != -1)
			pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC.TrimRight();
			if (pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC != _T(""))
			{
				sCat.Format("C%d",pApp->pIRHandling->IrVehCatBuffer[i].VEH_CATE_ID);
			}
			else
			{
				sCat = _T("");
			}
			m_cbo_tow_veh_type.AddString(sCat);
		//	m_cbo_tow_veh_type.AddString(((CIWApp*)AfxGetApp())->pIRHandling->IrVehCatBuffer[i].VEH_CATE_DESC);
		}
	}
	
	m_cbo_tow_veh_type.SetCurSel(0);
	

	//*YL*----------------------------------------------------
	if (strStatus == "edit") {
		CString strNT, strAT, strDT;	

		m_incident_veh_no.SetWindowText(stTowData.strIncidentVehNo);
		m_cbo_incident_veh_type.SelectString(0,stTowData.strIncidentVehType);
		m_cbo_status.SelectString(0,stTowData.strStatus);
		m_carpark_area.SetWindowText(stTowData.strCarParkArea);
		m_carpark_block.SetWindowText(stTowData.strCarParkBlock);
		m_carpark_lot.SetWindowText(stTowData.strCarParkLot);
		m_tow_veh_no.SetWindowText(stTowData.strTowVehNo);
		m_cbo_tow_veh_type.SelectString(0,stTowData.strTowVehType);
		m_CompanyName.SetWindowText(stTowData.strCompanyName);
		m_tow_veh_pic_id.SetWindowText(stTowData.strPersonInCharge);
		m_tow_veh_tc_report_no.SetWindowText(stTowData.strTCReportNo);
	
		Tow_Notification_Time = stTowData.Tow_Notification_Time;
		Tow_Arrival_Time = stTowData.Tow_Arrival_Time;
		Tow_Departure_Time = stTowData.Tow_Departure_Time;

		CTime ctNT(Tow_Notification_Time);
		CTime ctAT(Tow_Arrival_Time);
		CTime ctDT(Tow_Departure_Time);
		
		if (ctNT > 0)
			strNT = CMappingBuffer::ConvertTimeToString(ctNT.GetTime());
		if (ctAT > 0)
			strAT = CMappingBuffer::ConvertTimeToString(ctAT.GetTime());
		if (ctDT > 0)
			strDT = CMappingBuffer::ConvertTimeToString(ctDT.GetTime());
		
		m_tow_veh_notification_time.SetWindowText(strNT);
		m_tow_veh_arrival_time.SetWindowText(strAT);
		m_tow_veh_departure_time.SetWindowText(strDT); 
	}
	//*YL*----------------------------------------------------


	if (GetFlag() == false)
		DisableAllEditableControls();

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}


void CTowInfoDlg::OnTowVehNotificationTime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime =Tow_Notification_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime >0)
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

		m_tow_veh_notification_time.SetWindowText(strDate);
		//store date
		Tow_Notification_Time = myTime.GetTime(); // time in second
	}	



}


void CTowInfoDlg::OnTowVehArrivalTime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = Tow_Arrival_Time;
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

		m_tow_veh_arrival_time.SetWindowText(strDate);
		//store date
		Tow_Arrival_Time = myTime.GetTime(); // time in second
	}	



}


void CTowInfoDlg::OnTowVehDepartureTime() 
{
	// TODO: Add your control notification handler code here
	CTime myTime = Tow_Departure_Time;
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

		m_tow_veh_departure_time.SetWindowText(strDate);
		//store date
		Tow_Departure_Time = myTime.GetTime(); // time in second
	}	



}


void CTowInfoDlg::OnTowVehNotificationTimeBtn() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_tow_veh_notification_time.SetWindowText(strDate);
	//store date
	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
	Tow_Notification_Time = myTime.GetTime() - myTime.GetSecond(); // time in second	
}


void CTowInfoDlg::OnTowVehArrivalTimeBtn() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_tow_veh_arrival_time.SetWindowText(strDate);
	//store date
	// Modified by Yang xiaobo 20/01/2006 add Timer no second format
	Tow_Arrival_Time = myTime.GetTime() - myTime.GetSecond()  ; 

}

void CTowInfoDlg::OnTowVehDepartureTimeBtn() 
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date 
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_tow_veh_departure_time.SetWindowText(strDate);
	//store date
	// Modified by Yang xiaobo 20/01/2006 add Timer no second format 
	Tow_Departure_Time = myTime.GetTime() - myTime.GetSecond() ; 	
}


void CTowInfoDlg::OnSave() 
{
	CString str = "";
	time_t time = 0;
	// check time

	if (Tow_Notification_Time <=0)
	{
		stTowData.Tow_Notification_Time = 0;
	}

	else
	{
		stTowData.Tow_Notification_Time = Tow_Notification_Time;
	}

	if (Tow_Arrival_Time<=0)
	{
		stTowData.Tow_Arrival_Time = 0;
	}
	else
	{
		stTowData.Tow_Arrival_Time = Tow_Arrival_Time;
	}

	if (Tow_Departure_Time <=0)
	{
		stTowData.Tow_Departure_Time = 0;
	}
	else
	{
		stTowData.Tow_Departure_Time = Tow_Departure_Time;
	}

	// check text
	m_incident_veh_no.GetWindowText(str);
	//str.TrimLeft();
	//str.TrimRight();
	int no_of_wp_incidentVeh = str.Remove(' ');
	str.MakeUpper();

	if (str.GetLength() <= 0) {
		stTowData.strIncidentVehNo  = _T("");
	}
	else {
		stTowData.strIncidentVehNo = str;
	}

	m_cbo_incident_veh_type.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strIncidentVehType = _T("");
	}
	else {
		stTowData.strIncidentVehType = str;
	}
	
	m_cbo_status.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strStatus = _T("");
	}
	else {
		stTowData.strStatus = str;
	}

	m_carpark_area.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strCarParkArea = _T("");
	}
	else {
		stTowData.strCarParkArea = str;
	}

	m_carpark_block.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strCarParkBlock = _T("");
	}
	else {
		stTowData.strCarParkBlock = str;
	}

	m_carpark_lot.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strCarParkLot = _T("");
	}
	else {
		stTowData.strCarParkLot = str;
	}

	m_tow_veh_no.GetWindowText(str);
	//str.TrimLeft();
	//str.TrimRight();
	int no_of_wp_towVeh = str.Remove(' ');
	str.MakeUpper();

	if (str.GetLength() <= 0) {
		stTowData.strTowVehNo = _T("");
	}
	else {
		stTowData.strTowVehNo = str;
	}

	m_cbo_tow_veh_type.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strTowVehType = _T("");
	}
	else {
		stTowData.strTowVehType = str;
	}

	m_CompanyName.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strCompanyName = _T(""); 
	}
	else {
		stTowData.strCompanyName = str;
	}

	m_tow_veh_pic_id.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strPersonInCharge = _T("");
	}
	else {
		stTowData.strPersonInCharge = str;
	}

	m_tow_veh_tc_report_no.GetWindowText(str);
	str.TrimLeft();
	str.TrimRight();
	if (str.GetLength() <= 0) {
		stTowData.strTCReportNo = _T("");
	}
	else {
		stTowData.strTCReportNo = str;
	}

	// return
	// good input
		CDialog::OnOK(); 
	
}


//*YL*------------------------------------------



void CTowInfoDlg::DisableAllEditableControls()
{
	m_CompanyName.EnableWindow(FALSE);
	m_tow_veh_tc_report_no.EnableWindow(FALSE);
	m_tow_veh_pic_id.EnableWindow(FALSE);
	m_tow_veh_no.EnableWindow(FALSE);
	m_carpark_lot.EnableWindow(FALSE);
	m_carpark_block.EnableWindow(FALSE);
	m_carpark_area.EnableWindow(FALSE);
	m_cbo_tow_veh_type.EnableWindow(FALSE);
	m_cbo_tow_veh_company_name.EnableWindow(FALSE);
	m_cbo_incident_veh_type.EnableWindow(FALSE);
	m_incident_veh_no.EnableWindow(FALSE);
	m_cbo_status.EnableWindow(FALSE);
	m_tow_veh_departure_time_btn.EnableWindow(FALSE);
	m_tow_veh_notification_time_btn.EnableWindow(FALSE);
	m_tow_veh_arrival_time_btn.EnableWindow(FALSE);

	m_tow_veh_arrival_time.EnableWindow(FALSE);
	m_tow_veh_notification_time.EnableWindow(FALSE);
	m_tow_veh_departure_time.EnableWindow(FALSE);

	m_save.EnableWindow(FALSE);

}

void CTowInfoDlg::SetFlag(bool bFlag)
{

	bCurFlag = bFlag;

}

bool CTowInfoDlg::GetFlag()
{

	return bCurFlag;
}


void CTowInfoDlg::OnCancel() 
{	
	CDialog::OnCancel();		//*YL*
}


void CTowInfoDlg::OnSysCommand(UINT nID, LPARAM lParam) 
{	
	CControllableDialog::OnSysCommand(nID, lParam);		//*YL*	
}
