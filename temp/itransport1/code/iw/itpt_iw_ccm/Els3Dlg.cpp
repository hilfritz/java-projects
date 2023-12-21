// Els3Dlg.cpp : implementation file
//

#include "stdafx.h"
#include "IW.h"
#include "Els3Dlg.h"
#include "MainFrm.h"
#include "IRHandling.h"
#include "ElsAllView.h"
#include "FaxTemplateForm.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEls3Dlg dialog

CEls3Dlg::CEls3Dlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEls3Dlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEls3Dlg)
	m_sFaxComments = _T("");
	m_static_km_name = _T("");
	//}}AFX_DATA_INIT
	pApp = (CIWApp *) AfxGetApp();
	pFrame = (CMainFrame*) (pApp->m_pMainWnd);
	pElsView = (CElsAllView*) GetParent();
}

void CEls3Dlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEls3Dlg)
	DDX_Control(pDX, IDC_FAXREMARK_EDIT, m_FaxComments);
	DDX_Control(pDX, IDC_FAXREMARK_CHECK, m_CheckAutoFax);
	DDX_Control(pDX, IDC_TIME_REMOVED_TO_SHOULDER_LABEL, m_MoveToShoulderLabel);
	DDX_Control(pDX, IDC_STATIC_KM2, m_static_km2);
	DDX_Control(pDX, IDC_STATIC_KM1, m_static_km1);
	DDX_Control(pDX, IDC_TIME_REMOVED_TO_SHOULDER, m_time_removed_to_shoulder);
	DDX_Control(pDX, IDC_TIME_REMOVED_TO_SHOULDER_SET, m_time_removed_to_shoulder_set);
	DDX_Control(pDX, IDC_CONGESTION_E_KM_LABEL, m_congestion_e_km_label);
	DDX_Control(pDX, IDC_CONGESTION_S_KM_LABEL, m_congestion_s_km_label);
	DDX_Control(pDX, IDC_CONGESTION_E_TIME_LABEL, m_congestion_s_time_label);
	DDX_Control(pDX, IDC_CONGESTION_S_TIME_LABEL, m_congestion_e_time_label);
	DDX_Control(pDX, IDC_CONGESTION_ST_SET, m_congestion_st_set);
	DDX_Control(pDX, IDC_CONGESTION_ET_SET, m_congestion_et_set);
	DDX_Control(pDX, IDC_CONGESTION_S_TIME, m_congestion_s_time);
	DDX_Control(pDX, IDC_CONGESTION_E_TIME, m_congestion_e_time);
	DDX_Control(pDX, IDC_CONGESTION_S_KM, m_congestion_s_km);
	DDX_Control(pDX, IDC_CONGESTION_E_KM, m_congestion_e_km);
	DDX_Control(pDX, IDC_CHECK_CONGESTION, m_check_congestion);
	DDX_Text(pDX, IDC_FAXREMARK_EDIT, m_sFaxComments);
	DDV_MaxChars(pDX, m_sFaxComments, 1000);
	DDX_Text(pDX, IDC_STATIC_KM2, m_static_km_name);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEls3Dlg, CDialog)
	//{{AFX_MSG_MAP(CEls3Dlg)
	ON_BN_CLICKED(IDC_CHECK_CONGESTION, OnCheckCongestion)
	ON_BN_CLICKED(IDC_TIME_REMOVED_TO_SHOULDER_SET, OnTimeRemovedToShoulderSet)
	ON_BN_CLICKED(IDC_CONGESTION_ST_SET, OnCongestionStSet)
	ON_BN_CLICKED(IDC_CONGESTION_ET_SET, OnCongestionEtSet)
	ON_BN_CLICKED(IDC_TIME_REMOVED_TO_SHOULDER, OnTimeRemovedToShoulder)
	ON_BN_CLICKED(IDC_CONGESTION_S_TIME, OnCongestionSTime)
	ON_BN_CLICKED(IDC_CONGESTION_E_TIME, OnCongestionETime)
	ON_BN_CLICKED(IDC_FAXREMARK_CHECK, OnFaxremarkCheck)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEls3Dlg message handlers

BOOL CEls3Dlg::OnInitDialog()
{
	CDialog::OnInitDialog();

	if (!m_time_removed_to_shoulder_set.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_congestion_st_set.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS)
		||!m_congestion_et_set.LoadBitmaps(IDB_BT_TIMEUP, IDB_BT_TIMEDOWN,IDB_BT_TIMEFOCUS))
	{
		TRACE0("Failed to load bitmaps for buttons\n");
		AfxThrowResourceException();
	}

	//example init, should be from database, remove this part b4 official release !!
	Removed_To_Shoulder_Time = 0;
	Congestion_Start_Time = 0;
	Congestion_End_Time = 0;
	Congestion_Start_Point = 0;
	Congestion_End_Point = 0;
	Congestion_Status = FALSE;
	// *YL*----------------------------------------------------------------

	// Yinghe, Four Incident type has time_to_removal field, others don't have.
	if (bTimeRemoval == true)
	{
		m_time_removed_to_shoulder.ShowWindow(SW_SHOW);
		m_time_removed_to_shoulder_set.ShowWindow(SW_SHOW);
		GetDlgItem(IDC_TIME_REMOVED_TO_SHOULDER_LABEL)->ShowWindow(SW_SHOW);
	}
	else
	{
		m_time_removed_to_shoulder.ShowWindow(SW_HIDE);
		m_time_removed_to_shoulder_set.ShowWindow(SW_HIDE);
		GetDlgItem(IDC_TIME_REMOVED_TO_SHOULDER_LABEL)->ShowWindow(SW_HIDE);
	}

	CElsAllView *pParent = (CElsAllView*)GetParent();
	int elsType = pParent->eElsType;

	if(CIRHandling::IsIrSlowTraffic(elsType))
	{
		m_check_congestion.EnableWindow(FALSE);
	}

	if (CIRHandling::IsIrExpressway(elsType) ||
				CIRHandling::IsIrTunnel(elsType) ||
				CIRHandling::IsIrEA(elsType))
	{
		// Show the KM
		GetDlgItem(IDC_STATIC_KM1)->ShowWindow(SW_SHOW);
		GetDlgItem(IDC_STATIC_KM2)->ShowWindow(SW_SHOW);
	}

	if (CIRHandling::IsIrArterial(elsType))// For Arterial Road
	{
		/* Hide the remove to shoulder */
		m_MoveToShoulderLabel.ShowWindow(SW_HIDE);
		m_time_removed_to_shoulder.ShowWindow(SW_HIDE);
		m_time_removed_to_shoulder_set.ShowWindow(SW_HIDE);

		/// Hide the KM
		GetDlgItem(IDC_STATIC_KM1)->ShowWindow(SW_HIDE);
		GetDlgItem(IDC_STATIC_KM2)->ShowWindow(SW_HIDE);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEls3Dlg::OnCancel()
{
//	CDialog::OnCancel();
}

void CEls3Dlg::OnCheckCongestion()
{
	CElsAllView *pParent = (CElsAllView *) GetParent();

	int iStatus = m_check_congestion.GetCheck();
	if (m_check_congestion.IsWindowEnabled() == 0) // If the window is disabled,
	{
		return;
	}

	if (iStatus == 1) {
		pParent->SetCurCongestionStatus(true);
		// If operator tick the checkbox, Congestion Status becomes true
		Congestion_Status = TRUE;

		// enable items
		m_congestion_s_time.EnableWindow(TRUE);
		m_congestion_e_time.EnableWindow(TRUE);
		m_congestion_s_time_label.EnableWindow(TRUE);
		m_congestion_e_time_label.EnableWindow(TRUE);
		m_congestion_st_set.EnableWindow(TRUE);
		m_congestion_et_set.EnableWindow(TRUE);
		m_congestion_s_km.EnableWindow(TRUE);
		m_congestion_e_km.EnableWindow(TRUE);
		m_congestion_s_km_label.EnableWindow(TRUE);
		m_congestion_e_km_label.EnableWindow(TRUE);
		m_static_km1.EnableWindow(TRUE);
		m_static_km2.EnableWindow(TRUE);
		// update data

		// Fill in the Congestion Start Time
		OnCongestionStSet();
		SetCongestionStartPoint();
	}
	if (iStatus == 0) {
		pParent->SetCurCongestionStatus(false);

		// disable items
		m_congestion_s_time.EnableWindow(FALSE);
		m_congestion_e_time.EnableWindow(FALSE);
		m_congestion_s_time_label.EnableWindow(FALSE);
		m_congestion_e_time_label.EnableWindow(FALSE);
		m_congestion_st_set.EnableWindow(FALSE);
		m_congestion_et_set.EnableWindow(FALSE);
		m_congestion_s_km.EnableWindow(FALSE);
		m_congestion_e_km.EnableWindow(FALSE);
		m_congestion_s_km_label.EnableWindow(FALSE);
		m_congestion_e_km_label.EnableWindow(FALSE);
		m_static_km1.EnableWindow(FALSE);
		m_static_km2.EnableWindow(FALSE);
		// clear data fields
		m_congestion_s_time.SetWindowText("");
		m_congestion_e_time.SetWindowText("");
		m_congestion_s_km.SetWindowText("");
		m_congestion_e_km.SetWindowText("");

		// update data
		Congestion_Start_Time = 0;
		Congestion_End_Time = 0;
		Congestion_Start_Point = 0;
		Congestion_End_Point = 0;
		Congestion_Status = FALSE;
	}
}

void CEls3Dlg::OnTimeRemovedToShoulderSet()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_time_removed_to_shoulder.SetWindowText(strDate);
	//store date
	Removed_To_Shoulder_Time = myTime.GetTime(); // time in second
}

void CEls3Dlg::OnCongestionStSet()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_congestion_s_time.SetWindowText(strDate);
	//store date
	if (Congestion_Start_Time == 0)
		Congestion_Start_Time = myTime.GetTime(); // time in second
}

void CEls3Dlg::OnCongestionEtSet()
{
	CTime myTime = CTime::GetCurrentTime();
	//display current date
	CString strDate =CMappingBuffer::ConvertTimeToString(myTime.GetTime());
	m_congestion_e_time.SetWindowText(strDate);
	//store date

	Congestion_End_Time = myTime.GetTime(); // time in second
}

void CEls3Dlg::OnTimeRemovedToShoulder()
{
	CTime myTime = Removed_To_Shoulder_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime > 0)
		setTimeDlg.pTime = &myTime;

	int nResponse = setTimeDlg.DoModal();
	if (nResponse == IDOK) {
		//display new date
		myTime = setTimeDlg.curTime; //yinghe 2004/08/27 15:30

		CString strDate;
		if (myTime.GetTime() > 0)
			strDate = CMappingBuffer::ConvertTimeToString(myTime.GetTime());
		else
			strDate = _T("");

		m_time_removed_to_shoulder.SetWindowText(strDate);
		//store date
		Removed_To_Shoulder_Time = myTime.GetTime(); // time in second
	}
}

void CEls3Dlg::OnCongestionSTime()
{
	CTime myTime = Congestion_Start_Time;
	CSetTimeDlg setTimeDlg;

	if (myTime >0 )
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

		m_congestion_s_time.SetWindowText(strDate);
		//store date
		Congestion_Start_Time = myTime.GetTime(); // time in second
	}
}

void CEls3Dlg::OnCongestionETime()
{
	CTime myTime = Congestion_End_Time;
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

		m_congestion_e_time.SetWindowText(strDate);
		//store date
		Congestion_End_Time = myTime.GetTime(); // time in second
	}
}

//*YL*---------------------------------------

BOOL CEls3Dlg::OnCommand(WPARAM wParam, LPARAM lParam)
{
	//*YL*-----------------------------------------------
	if ((wParam != IDOK) && (wParam != IDCANCEL)) {
		return CDialog::OnCommand(wParam, lParam);
	}
	else {
		return TRUE;
	}
	//*YL*-----------------------------------------------
}

bool CEls3Dlg::RetrieveData(CIRDataBase *pIrIncident)
{
	UpdateData(TRUE);

	CIRDataAccident *pAccident;
	CIRDataObstacle *pObstacle;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;

	if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
		pAccident->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

	if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
		pObstacle->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

	if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
		pUnattended->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

	if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
		pBreakdown->TIME_OF_REMOVAL = Removed_To_Shoulder_Time;

	if(GetCongestionStatus() == true)
	{
		Congestion_Status = TRUE;
	}
	else
	{
		Congestion_Status = FALSE;
	}

	pIrIncident->CONGT_STATUS = Congestion_Status;

	if (Congestion_Status == TRUE)
	{
		// Congestion End point must be filled in
		if (stIrRec.Q_END_X_COOR <=0|| stIrRec.Q_END_Y_COOR <=0)
		{
			IWErrorMsgDlg Dlg;
			Dlg.m_sMsg = "Congestion end point must be filled in before saving IR ";
			Dlg.DoModal();
			return false;
		}

		if (Congestion_End_Time > 0) // if congestion end time is filled
		{
			if (Congestion_End_Time < Congestion_Start_Time)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion End time shall be equal or greater than Congestion Start Time ";
				Dlg.DoModal();
				return false;
			}
		}

		// if this is expressway IR or tunnel IR,
		// congestion end point direction shall be same as congestion start point
		// direction, this means same as the IR end point direction.
		CElsAllView *pParent = (CElsAllView* ) GetParent();
		int elsType = pParent->eElsType;
		if ((CIRHandling::IsIrExpressway(elsType) ||
				CIRHandling::IsIrTunnel(elsType) ||
				CIRHandling::IsIrEA(elsType)) 
				&& pParent->m_ElsExpressBaseDlg.stIrRec.ROAD_NAME.CompareNoCase(_T("MCE")) != 0				//WangDa modified for MCE version
					&& pParent->m_ElsExpressBaseDlg.stIrRec.ROAD_NAME.CompareNoCase(_T("KPE")) != 0)
		{
			if (stIrRec.DIR != pParent->m_ElsExpressBaseDlg.stIrRec.DIR)
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion end point direction shall be same as congestion start point direction!";
				Dlg.DoModal();
				return false;
			}

			if( (stIrRec.DIR  == 1) &&(stIrRec.Q_END_POINT > pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT) )
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion end point shall be at the upstream of the incident location!";
				Dlg.DoModal();
				return false;
			}

			if( (stIrRec.DIR  == 2) &&(stIrRec.Q_END_POINT < pParent->m_ElsExpressBaseDlg.stIrRec.UP_POINT) )
			{
				IWErrorMsgDlg Dlg;
				Dlg.m_sMsg = "Congestion end point shall be at the upstream of the incident location!";
				Dlg.DoModal();
				return false;
			}
		}

		pIrIncident->CONGT_START_TIME = Congestion_Start_Time;
		pIrIncident->CONGT_END_TIME = Congestion_End_Time;
		pIrIncident->Q_END_POINT = stIrRec.Q_END_POINT;
		pIrIncident->Q_END_X_COOR = stIrRec.Q_END_X_COOR;
		pIrIncident->Q_END_Y_COOR = stIrRec.Q_END_Y_COOR;
	}
	else
	{
		pIrIncident->CONGT_START_TIME = 0;
		pIrIncident->CONGT_END_TIME = 0;
		pIrIncident->Q_END_POINT = 0.0;
		pIrIncident->Q_END_X_COOR = 0.0;
		pIrIncident->Q_END_Y_COOR = 0.0;
	}

	pIrIncident->FAX_COMMENTS  = m_sFaxComments;

	if (m_static_km_name.CompareNoCase(_T("km on MCE")) == 0){				//WangDa added for MCE version
		pIrIncident->CONG_END_LOCATION = _T("MCE");
	}

	else if (m_static_km_name.CompareNoCase(_T("km on KPE")) == 0){
		pIrIncident->CONG_END_LOCATION = _T("KPE");
	}

	return true;
}

void CEls3Dlg::SetTextField(CIRDataBase *pIrIncident)
{
	CString sEndKM, sStartKM;
	CTime sTime, eTime;
	CString strDate;

	// store to local buffer

	stIrRec.Q_END_POINT   = pIrIncident->Q_END_POINT;
	stIrRec.Q_END_X_COOR  = pIrIncident->Q_END_X_COOR;
	stIrRec.Q_END_Y_COOR  = pIrIncident->Q_END_Y_COOR;
	stIrRec.START_TIME    = pIrIncident->CONGT_START_TIME;
	stIrRec.END_TIME      = pIrIncident->CONGT_END_TIME;
	stIrRec.CONGT_STATUS  = (pIrIncident->CONGT_STATUS == 1);
	stIrRec.START_TIME    = pIrIncident->CONGT_START_TIME;
	stIrRec.END_TIME      = pIrIncident->CONGT_END_TIME;
	Congestion_Start_Time = pIrIncident->CONGT_START_TIME;
	Congestion_End_Time   = pIrIncident->CONGT_END_TIME;
	CongEndLocation = pIrIncident->CONG_END_LOCATION;

	m_sFaxComments   = pIrIncident->FAX_COMMENTS;

	if (stIrRec.Q_END_POINT >=0 )
	{
		sEndKM.Format("%3.2f", stIrRec.Q_END_POINT);
	}

	sStartKM.Format("%3.2f", pIrIncident->UP_POINT);

	stIrRec.sConStartPointX.Format("%3.2f", pIrIncident->END_X_COOR);
	stIrRec.sConStartPointY.Format("%3.2f", pIrIncident->END_Y_COOR);

	stIrRec.sConEndPointX.Format("%3.2f", pIrIncident->Q_END_X_COOR);
	stIrRec.sConEndPointY.Format("%3.2f", pIrIncident->Q_END_Y_COOR);

	sTime = stIrRec.START_TIME;
	eTime = stIrRec.END_TIME;

	stIrRec.sConStartPointKm.Format("%3.2f",pIrIncident->UP_POINT);
	stIrRec.ROAD_NAME  = pIrIncident->ROAD_NAME;
	stIrRec.DIR        = pIrIncident->DIR;

	m_check_congestion.SetCheck(stIrRec.CONGT_STATUS);

	OnCheckCongestion();
	if (m_check_congestion.GetCheck() == 1)
	{
		m_check_congestion.EnableWindow(FALSE); /* Once congestion flag is checked, cannot uncheck any more */

		sTime = stIrRec.START_TIME;
		if (sTime > 0)
		{
			strDate = CMappingBuffer::ConvertTimeToString(sTime.GetTime());
			m_congestion_s_time.SetWindowText(strDate);
		}

		eTime = stIrRec.END_TIME;
		if (eTime > 0)
		{
			strDate = CMappingBuffer::ConvertTimeToString(eTime.GetTime());
			m_congestion_e_time.SetWindowText(strDate);
		}

		//////////////////////////////////////////////////////////////////////////
		// Expressway or Tunnel
		CElsAllView *pParent = (CElsAllView*)GetParent();
		int elsType = pParent->eElsType;
		if (CIRHandling::IsIrExpressway(elsType) ||
				CIRHandling::IsIrTunnel(elsType) ||
				CIRHandling::IsIrEA(elsType))
		{
			m_congestion_e_km.SetWindowText(sEndKM);
			m_congestion_s_km.SetWindowText(sStartKM);
		}

		// For Arterial Road, display the coordinator

		if (CIRHandling::IsIrArterial(elsType))// For Arterial Road
		{
			// Start Point X, Y
			sStartKM = "("+stIrRec.sConStartPointX;
			sStartKM = sStartKM+",";
			sStartKM = sStartKM + stIrRec.sConStartPointY;
			sStartKM = sStartKM + ")";
			m_congestion_s_km.SetWindowText(sStartKM);

			// End Point X, Y
			sEndKM = "("+stIrRec.sConEndPointX;
			sEndKM = sEndKM +",";
			sEndKM = sEndKM + stIrRec.sConEndPointY;
			sEndKM = sEndKM + ")";
			m_congestion_e_km.SetWindowText(sEndKM);
		}

		if (pIrIncident->ROAD_NAME.CompareNoCase("KPE") == 0 || pIrIncident->ROAD_NAME.CompareNoCase("MCE") == 0)	//WangDa added for MCE version
		{
			CString txt = "km on " +pIrIncident->CONG_END_LOCATION; 
			m_static_km_name = txt;
		}
	}

	UpdateData(FALSE);
}

void CEls3Dlg::SetRemovalTime(CIRDataBase *pIrIncident)
{
	CIRDataAccident *pAccident;
	CIRDataObstacle *pObstacle;
	CIRDataUnattendedVehicle *pUnattended;
	CIRDataVehicleBreakdown *pBreakdown;
	CTime removeTime;
	CString strDate ;

	if( pAccident = dynamic_cast<CIRDataAccident*>(pIrIncident))
		stIrRec.TIME_OF_REMOVAL = pAccident->TIME_OF_REMOVAL;

	if (pObstacle = dynamic_cast<CIRDataObstacle*>(pIrIncident))
		stIrRec.TIME_OF_REMOVAL = pObstacle->TIME_OF_REMOVAL;

	if( pUnattended = dynamic_cast<CIRDataUnattendedVehicle*>(pIrIncident))
		stIrRec.TIME_OF_REMOVAL = pUnattended->TIME_OF_REMOVAL;

	if (pBreakdown = dynamic_cast<CIRDataVehicleBreakdown*>(pIrIncident))
		stIrRec.TIME_OF_REMOVAL = pBreakdown->TIME_OF_REMOVAL;

	Removed_To_Shoulder_Time  = stIrRec.TIME_OF_REMOVAL;

	removeTime = stIrRec.TIME_OF_REMOVAL;
	if (removeTime > 0)
	{
		strDate = CMappingBuffer::ConvertTimeToString(removeTime.GetTime());
		m_time_removed_to_shoulder.SetWindowText(strDate);
	}
}

void CEls3Dlg::DisableEditFields(BOOL flag)
{
	GetDlgItem(IDC_TIME_REMOVED_TO_SHOULDER)->EnableWindow(flag);
	GetDlgItem(IDC_TIME_REMOVED_TO_SHOULDER_SET)->EnableWindow(flag);
	GetDlgItem(IDC_CHECK_CONGESTION)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_S_TIME)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_ST_SET)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_E_TIME)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_ET_SET)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_S_KM)->EnableWindow(flag);
	GetDlgItem(IDC_CONGESTION_E_KM)->EnableWindow(flag);
}

void CEls3Dlg::SetCongestionStartPoint()
{
	int iStatus = m_check_congestion.GetCheck();
	if( (m_check_congestion.IsWindowEnabled() == 0) // If the window is disabled,
		&& (iStatus == 0) // and the check box is not checked
	  )

	{
		return;
	}
	if (iStatus == 1) {
		CElsAllView *pParent = (CElsAllView*)GetParent();
		int elsType = pParent->eElsType;
		if (CIRHandling::IsIrExpressway(elsType) ||
				CIRHandling::IsIrTunnel(elsType) ||
				CIRHandling::IsIrEA(elsType))
		{
			CString sStartKM;
			double tempStartKM = atof(stIrRec.sConStartPointKm);
			sStartKM.Format("%3.2f", tempStartKM);
			m_congestion_s_km.SetWindowText(sStartKM);
		}

		if (CIRHandling::IsIrArterial(elsType))// For Arterial Road
		{
			CString sStartKM;
			sStartKM = "("+stIrRec.sConStartPointX;
			sStartKM = sStartKM+",";
			sStartKM = sStartKM + stIrRec.sConStartPointY;
			sStartKM = sStartKM + ")";
			m_congestion_s_km.SetWindowText(sStartKM);
		}
	}
}

void CEls3Dlg::DisableCongestionCheckBox()
{
	if (m_check_congestion.GetCheck() == 1)
		m_check_congestion.EnableWindow(FALSE);
}

bool CEls3Dlg::GetCongestionStatus()
{
	if (m_check_congestion.GetCheck() == 1)
		return true;
	else
		return false;
}

void CEls3Dlg::OnFaxremarkCheck()
{
	CElsAllView *pParent = (CElsAllView *) GetParent();

	int iStatus = m_CheckAutoFax.GetCheck();
	if (m_CheckAutoFax.IsWindowEnabled() == 0) // If the window is disabled,
	{
		return;
	}

	if (iStatus == 1) {
		pParent->SetAutoFaxStatus(true);
		// If operator tick the checkbox, Auto Fax Status becomes true

		// enable items
		m_FaxComments.EnableWindow(TRUE);

		// update data
	}

	if (iStatus == 0) {
		pParent->SetAutoFaxStatus(false);

		// disable items
		m_FaxComments.EnableWindow(FALSE);

		// update data
	}
}

int CEls3Dlg::CreateContent(CDC *pDC, int YCoor)
{
	// Normal Font
	CFont NormalFont;
	LOGFONT lf2;
	memset(&lf2, 0, sizeof(LOGFONT));
	lf2.lfHeight = 40;
	strcpy(lf2.lfFaceName, "Arial");
	VERIFY(NormalFont.CreateFontIndirect(&lf2));

	// Title Font
	CFont TitleFont;
	LOGFONT lf8;
	memset(&lf8, 0, sizeof(LOGFONT));
	lf8.lfHeight = 40;
	lf8.lfWeight = FW_BOLD;
	strcpy(lf8.lfFaceName, "Arial");
	VERIFY(TitleFont.CreateFontIndirect(&lf8));

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);

	YCoor -= 4 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion" );

	//restore font
	//pDC->SelectObject(&TitleFont);
	pDC->SelectObject(&NormalFont);

	YCoor -= 2 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Time moved to Shoulder" );
	CString timeMoveToShoulder;
	this->GetDlgItem(IDC_TIME_REMOVED_TO_SHOULDER)->GetWindowText(timeMoveToShoulder);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  timeMoveToShoulder );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Start time of Congestion" );
	CString cong_start_time;
	this->GetDlgItem(IDC_CONGESTION_S_TIME)->GetWindowText(cong_start_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_start_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "End time of Congestion" );
	CString cong_endt_time;
	this->GetDlgItem(IDC_CONGESTION_E_TIME)->GetWindowText(cong_endt_time);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cong_endt_time );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion Start Point" );
	CString cog_start_point ;
	this->GetDlgItem(IDC_CONGESTION_S_KM)->GetWindowText(cog_start_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_start_point );

	YCoor -= NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Congestion End Point" );
	CString cog_end_point ;
	this->GetDlgItem(IDC_CONGESTION_E_KM)->GetWindowText(cog_end_point);
	pDC->TextOut( XEVENT1COL, YCoor, ": " +  cog_end_point );

	//pDC->SelectObject(&NormalFont);
	pDC->SelectObject(&TitleFont);
	YCoor -= 4 * NEXTLINE;
	pDC->TextOut( XSTART, YCoor, "Fax Remarks" );

	pDC->SelectObject(&NormalFont);
	//pDC->SelectObject(&TitleFont);

	if (m_CheckAutoFax.GetCheck() == 1)
	{
		YCoor -= 2 * NEXTLINE;
		CString remarks ;
		this->GetDlgItem(IDC_FAXREMARK_EDIT)->GetWindowText(remarks);
		pDC->TextOut( XSTART, YCoor, remarks );
	}

	return YCoor;
}

bool CEls3Dlg::IsCongestionEndPtBoxFocused()
{
	CWnd *pCurrentControl = pElsView->focusControl;
	if(pCurrentControl == NULL) {
		return false;
	}

	HWND handle1 = pCurrentControl->m_hWnd;
	HWND handle2 = m_congestion_e_km.m_hWnd;

	return (handle1 == handle2);
}
