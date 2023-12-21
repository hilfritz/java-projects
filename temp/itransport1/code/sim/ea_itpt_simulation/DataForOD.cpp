// DataForOD.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DataForOD.h"
#include "Logger.h"
#include "DirDialog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDataForOD dialog


CDataForOD::CDataForOD(CWnd* pParent /*=NULL*/)
	: CDialog(CDataForOD::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDataForOD)
	m_LinkMapFile = _T("");
	m_TMDataFolder = _T("");
	m_StartTime = _T("");
	m_EndTime = _T("");
	m_RepID = 0;
	m_DetDataInt = 0;
	m_SectDataInt = 0;
	m_PathDataInt = 0;
	//}}AFX_DATA_INIT
}


void CDataForOD::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDataForOD)
	DDX_Text(pDX, IDC_LINK_MAP_FILE, m_LinkMapFile);
	DDX_Text(pDX, IDC_TM_DATA_FOLDER, m_TMDataFolder);
	DDX_Text(pDX, IDC_START_TIME, m_StartTime);
	DDX_Text(pDX, IDC_END_TIME, m_EndTime);
	DDX_Text(pDX, IDC_REP_ID, m_RepID);
	DDX_Text(pDX, IDC_DETECTOR_INT, m_DetDataInt);
	DDX_Text(pDX, IDC_SECTION_INT, m_SectDataInt);
	DDX_Text(pDX, IDC_PATH_INT, m_PathDataInt);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDataForOD, CDialog)
	//{{AFX_MSG_MAP(CDataForOD)
	ON_BN_CLICKED(IDC_LM_BROWSER, OnLmBrowser)
	ON_BN_CLICKED(IDC_TM_DATA_BROWSER, OnTmDataBrowser)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDataForOD message handlers

void CDataForOD::OnLmBrowser() 
{

	// TODO: Add your control notification handler code here


	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_LinkMapFile=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LinkMapFile,MB_OK);
	};

	
}

void CDataForOD::OnTmDataBrowser() 
{
	// TODO: Add your control notification handler code here
	
	if (!UpdateData(TRUE))      
        return;

	CDirDialog dlg(m_TMDataFolder,"All Files (*.*)|*.*||",this);
    dlg.m_ofn.lpstrTitle = "Select TM Folder";

	if (dlg.DoModal() == IDOK)
    {
         m_TMDataFolder = dlg.GetPath();      // Store selected directory name back into the control
         UpdateData(FALSE);
    }

}

BOOL CDataForOD::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	//Set Default Values to help user
	char tempTime[128];
	_strtime(tempTime); //Get current sys time	
	m_StartTime = _T(tempTime);
	m_EndTime = _T(tempTime);

//	m_LinkMapFile=_T("E:\\A Simulation\\2 TrafficDemand\\2 CollectedScreenlineData\\StationMapLinkID.csv");
//	m_TMDataFolder=_T("E:\\A Simulation\\2 TrafficDemand\\2 CollectedScreenlineData\\");
	m_LinkMapFile=_T(".\\TrafficDemand\\StationMapLinkID.csv");
	m_TMDataFolder=_T(".\\TrafficDemand\\");
	//200 = wkday, 201=Sat, 202=Sun
	m_RepID=205;
	m_SectDataInt=900;
	m_PathDataInt=900;
	m_DetDataInt=900;

	UpdateData(false); //Means no need to track changes in data till onOk

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CDataForOD::OnOK() 
{
	CString msg;
	UpdateData(true);

	//StartTime format: hh24:mi:ss
	int hour1,min1,sec1,hour2,min2,sec2;	
	hour1=atoi(LPCSTR(m_StartTime.Mid(0,2)));
	min1=atoi(LPCSTR(m_StartTime.Mid(3,2)));
	sec1=atoi(LPCSTR(m_StartTime.Mid(6,2)));	
	hour2=atoi(LPCSTR(m_EndTime.Mid(0,2)));
	min2=atoi(LPCSTR(m_EndTime.Mid(3,2)));
	sec2=atoi(LPCSTR(m_EndTime.Mid(6,2)));

	//Date doesn't matter, we only want the time.  To be error free, must start from 2nd of Jan
	CTime ct_StartTime(1970,1,2,hour1,min1,sec1); 
	CTime ct_EndTime(1970,1,2,hour2,min2,sec2); 

	//[2] Print for Testing
	//Defines the most popular 30 OD pairs(EMME2 ID and AIMSUN ID)
	msg.Format("m_LinkMapFile=%s",m_LinkMapFile);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	msg.Format("m_TMDataFolder=%s",m_TMDataFolder);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	msg.Format("DataStartTime=%s",ct_StartTime.Format("%d/%m/%Y %H:%M:%S"));
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	msg.Format("DataEndTime=%s",ct_EndTime.Format("%d/%m/%Y %H:%M:%S"));
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	msg.Format("RepID=%d",m_RepID);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	//In seconds.  IMPORTANT - TM files stored in 15 min interval.
	msg.Format("SectDataInt=%d",m_SectDataInt);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	msg.Format("DetDataInt=%d",m_DetDataInt);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);
	//In seconds. This is the data freq stored in PATHSTA. Synch with route choice cycle
	msg.Format("PathDataInt=%d",m_PathDataInt);
	CLogger::writeLog(CLogger::DBG,"CDataForOD","OnOK",msg);

	((CSimulationApp*)AfxGetApp())->getRealLinkDataFromTMFiles(m_LinkMapFile,m_TMDataFolder,ct_StartTime,ct_EndTime,m_RepID,m_SectDataInt,m_DetDataInt,m_PathDataInt);
}//OnOK
