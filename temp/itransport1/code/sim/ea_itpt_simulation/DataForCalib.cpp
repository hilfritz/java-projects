// DataForCalib.cpp : implementation file
//

#include "stdafx.h"
#include "Simulation.h"
#include "DataForCalib.h"
#include <time.h>
#include "Logger.h"
#include "DirDialog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDataForCalib dialog


CDataForCalib::CDataForCalib(CWnd* pParent /*=NULL*/)
	: CDialog(CDataForCalib::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDataForCalib)
	m_ODFile = _T("");
	m_StartTime = _T("");
	m_EndTime = _T("");
	m_RepID = 0;
	m_Detector_Int = 0;
	m_Path_Int = 0;
	m_Section_Int = 0;
	m_BackupRepID = 0;
	//}}AFX_DATA_INIT


}


void CDataForCalib::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDataForCalib)
	DDX_Text(pDX, IDC_OD_FILE, m_ODFile);
	DDX_Text(pDX, IDC_START_TIME, m_StartTime);
	DDX_Text(pDX, IDC_END_TIME, m_EndTime);
	DDX_Text(pDX, IDC_REPID, m_RepID);
	DDX_Text(pDX, IDC_DETECTOR_INT, m_Detector_Int);
	DDX_Text(pDX, IDC_PATH_INT, m_Path_Int);
	DDX_Text(pDX, IDC_SECTION_INT, m_Section_Int);
	DDX_Text(pDX, IDC_BACKUPRID, m_BackupRepID);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDataForCalib, CDialog)
	//{{AFX_MSG_MAP(CDataForCalib)
	ON_BN_CLICKED(IDC_OD_FILE_BROWSER, OnOdFileBrowser)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDataForCalib message handlers

void CDataForCalib::OnOdFileBrowser() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_ODFile = ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LinkMapFile,MB_OK);
	};
}

BOOL CDataForCalib::OnInitDialog() 
{
	CDialog::OnInitDialog();
	//Set Default Values to Help User
	char tempVar[128],tempDateTime[128];	
	_strdate(tempVar); //Current Sys Date
	strcpy(tempDateTime, tempVar);
	strcat(tempDateTime," "); //Add a space between
    _strtime(tempVar); //Current Sys Time
	strcat( tempDateTime, tempVar);
	m_StartTime = _T(tempDateTime);
	m_EndTime = _T(tempDateTime);
	
	if(isForCalib_==true){
		SetWindowText(" Data For Calibration"); 
		m_ODFile=_T(".\\Calibration\\StationMapLinkID.csv");
		m_RepID=301;
		m_Section_Int=900;
		m_Detector_Int=900;
		m_Path_Int=900;
		m_BackupRepID=2108;  //get from TM data (if any)
	}
	else{//for od adjust
		SetWindowText(" Data For OD Adjustment"); 
		m_ODFile=_T(".\\TrafficDemand\\StationMapLinkID.csv");
		m_RepID=2108;
		m_Section_Int=900;
		m_Detector_Int=900;
		m_Path_Int=900;
		m_BackupRepID=CSimPty::NA_RID;  //Do not need a backup rep
	}

	UpdateData(false); //Refresh & display values in fields
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CDataForCalib::OnOK() 
{
	CString msg;
	UpdateData(true);
	
	//[1] IMPORTANT- For clarity load real world data 1 day by 1 day (i.e. 1 replication at a time)
	//StartTime format: mm/dd/yyyy hh24:mi:ss. Must decode
	int day,mth,year,hour,min,sec;
	char cyear[5]="20";
	mth=atoi(LPCSTR(m_StartTime.Mid(0,2)));
	day=atoi(LPCSTR(m_StartTime.Mid(3,2)));
	strcat(cyear,LPCSTR(m_StartTime.Mid(6,2))); //Add "20" as prefix
	year=atoi(cyear);	
	hour=atoi(LPCSTR(m_StartTime.Mid(9,2)));
	min=atoi(LPCSTR(m_StartTime.Mid(12,2)));
	sec=atoi(LPCSTR(m_StartTime.Mid(15,2)));
	CTime ct_StartTime(year,mth,day,hour,min,sec); 
	//End Time
	int day2,mth2,year2,hour2,min2,sec2;
	char cyear2[5]="20";
	mth2=atoi(LPCSTR(m_EndTime.Mid(0,2)));
	day2=atoi(LPCSTR(m_EndTime.Mid(3,2)));
	strcat(cyear2,LPCSTR(m_EndTime.Mid(6,2)));
	year2=atoi(cyear2);	
	hour2=atoi(LPCSTR(m_EndTime.Mid(9,2)));
	min2=atoi(LPCSTR(m_EndTime.Mid(12,2)));
	sec2=atoi(LPCSTR(m_EndTime.Mid(15,2)));
	CTime ct_EndTime(year2,mth2,day2,hour2,min2,sec2);

	//[2] Print for Testing
	//Defines the most popular 30 OD pairs(EMME2 ID and AIMSUN ID)
/*	msg.Format("ODFile=%s",m_ODFile);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("DataStartTime=%s",ct_StartTime.Format("%d/%m/%Y %I:%M:%S"));
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("DataEndTime=%s",ct_EndTime.Format("%d/%m/%Y %I:%M:%S"));
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("RepID=%d",m_RepID);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	//sectDataInt In seconds. Data freq stored in SECTSTA. Should be 5 min
	//detDataInt In seconds. Data freq stored in DETECTMEA. Should be 0 in this case
	//pathDataInt In seconds. This is the data freq stored in PATHSTA. Synch with route choice cycle
	msg.Format("SectDataInt=%d",m_Section_Int);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("PathDataInt=%d",m_Path_Int);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("DetDataInt=%d",m_Detector_Int);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);*/

	//[3] Call Main App

	//Method 1 Use OD path for Calibration. Can compute Scale Factor at the same time
	//((CSimulationApp*)AfxGetApp())->getRealLinkDataForCalibPathBased(m_ODFile,ct_StartTime,ct_EndTime,m_RepID,m_Section_Int,m_Detector_Int,m_Path_Int);

	
	//Method 2 Use TM Station Links for Calibration
	((CSimulationApp*)AfxGetApp())->getRealLinkDataFromDB(m_ODFile,ct_StartTime,ct_EndTime,m_RepID,m_Section_Int,m_Detector_Int,m_Path_Int,m_BackupRepID);
//OnOK();
}

//Public method called by Parent Dialog
void CDataForCalib::setGUIEnv(bool isForCalib){
	CString msg;
	isForCalib_=isForCalib;
	if(isForCalib_==true){
		msg.Format("Dialog called for DataForCalib");
	}
	else{ //new obj
		msg.Format("Dialog called for DataForOD");
	}
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","setGUIEnv",msg);
}//setGUIEnv