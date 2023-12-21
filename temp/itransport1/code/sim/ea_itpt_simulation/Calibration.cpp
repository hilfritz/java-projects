// Calibration.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "Calibration.h"
#include "Logger.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CCalibration dialog


CCalibration::CCalibration(CWnd* pParent /*=NULL*/)
	: CDialog(CCalibration::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCalibration)
	m_ODFile = _T("");
	m_StartDateTime = _T("");
	m_RealRepID = _T("");
	m_SimRepID = _T("");
	m_Duration = 0;
	m_PathDataInt = 0;
	m_RealResultID = 0;
	m_SimResultID = 0;
	m_DetDataInt = 0;
	m_SectDataInt = 0;
	m_ExptZ1 = _T("");
	m_ExptZ2 = _T("");
	m_ExptZ3 = _T("");
	m_ExptZ4 = _T("");
	m_ExptZ5 = _T("");
	m_ODCarZ1 = _T("");
	m_ODCarZ2 = _T("");
	m_ODCarZ3 = _T("");
	m_ODCarZ4 = _T("");
	m_ODCarZ5 = _T("");
	m_ODHgvZ1 = _T("");
	m_ODHgvZ2 = _T("");
	m_ODHgvZ3 = _T("");
	m_ODHgvZ4 = _T("");
	m_ODHgvZ5 = _T("");
	m_ODLgvZ1 = _T("");
	m_ODLgvZ2 = _T("");
	m_ODLgvZ3 = _T("");
	m_ODLgvZ4 = _T("");
	m_ODLgvZ5 = _T("");
	m_ExptIsland = _T("");
	m_ODCarIsland = _T("");
	m_ODHgvIsland = _T("");
	m_ODLgvIsland = _T("");
	//}}AFX_DATA_INIT
}


void CCalibration::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCalibration)
	DDX_Text(pDX, IDC_OD_FILE, m_ODFile);
	DDX_Text(pDX, IDC_START_DATE_TIME, m_StartDateTime);
	DDX_Text(pDX, IDC_REAL_REP_ID, m_RealRepID);
	DDX_Text(pDX, IDC_SIM_REP_ID, m_SimRepID);
	DDX_Text(pDX, IDC_DURATION, m_Duration);
	DDX_Text(pDX, IDC_PATH_DATA_INT, m_PathDataInt);
	DDX_Text(pDX, IDC_REAL_RESID, m_RealResultID);
	DDX_Text(pDX, IDC_SIM_RESID, m_SimResultID);
	DDX_Text(pDX, IDC_DET_DATA_INT, m_DetDataInt);
	DDX_Text(pDX, IDC_SECT_DATA_INT, m_SectDataInt);
	DDX_Text(pDX, IDC_EXP_ID_Z1, m_ExptZ1);
	DDX_Text(pDX, IDC_EXP_ID_Z2, m_ExptZ2);
	DDX_Text(pDX, IDC_EXP_ID_Z3, m_ExptZ3);
	DDX_Text(pDX, IDC_EXP_ID_Z4, m_ExptZ4);
	DDX_Text(pDX, IDC_EXP_ID_Z5, m_ExptZ5);
	DDX_Text(pDX, IDC_OD_CAR_Z1, m_ODCarZ1);
	DDX_Text(pDX, IDC_OD_CAR_Z2, m_ODCarZ2);
	DDX_Text(pDX, IDC_OD_CAR_Z3, m_ODCarZ3);
	DDX_Text(pDX, IDC_OD_CAR_Z4, m_ODCarZ4);
	DDX_Text(pDX, IDC_OD_CAR_Z5, m_ODCarZ5);
	DDX_Text(pDX, IDC_OD_HGV_Z1, m_ODHgvZ1);
	DDX_Text(pDX, IDC_OD_HGV_Z2, m_ODHgvZ2);
	DDX_Text(pDX, IDC_OD_HGV_Z3, m_ODHgvZ3);
	DDX_Text(pDX, IDC_OD_HGV_Z4, m_ODHgvZ4);
	DDX_Text(pDX, IDC_OD_HGV_Z5, m_ODHgvZ5);
	DDX_Text(pDX, IDC_OD_LGV_Z1, m_ODLgvZ1);
	DDX_Text(pDX, IDC_OD_LGV_Z2, m_ODLgvZ2);
	DDX_Text(pDX, IDC_OD_LGV_Z3, m_ODLgvZ3);
	DDX_Text(pDX, IDC_OD_LGV_Z4, m_ODLgvZ4);
	DDX_Text(pDX, IDC_OD_LGV_Z5, m_ODLgvZ5);
	DDX_Text(pDX, IDC_EXP_ID_Island, m_ExptIsland);
	DDX_Text(pDX, IDC_OD_CAR_Island, m_ODCarIsland);
	DDX_Text(pDX, IDC_OD_HGV_Island, m_ODHgvIsland);
	DDX_Text(pDX, IDC_OD_LGV_Island, m_ODLgvIsland);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CCalibration, CDialog)
	//{{AFX_MSG_MAP(CCalibration)
	ON_BN_CLICKED(IDC_OD_FILE_BROWSER, OnOdFileBrowser)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CCalibration message handlers

//DEL void CCalibration::OnRuncalib() 
//DEL {
//DEL 	// TODO: Add your command handler code here
//DEL 	CCalibration calibDlg;
//DEL 	calibDlg.DoModal();
//DEL }

void CCalibration::OnOdFileBrowser() 
{
	// TODO: Add your control notification handler code here
	
	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_ODFile=ofd.GetPathName();
		UpdateData(false);
	};

}

BOOL CCalibration::OnInitDialog() 
{
	CDialog::OnInitDialog();
	//Set Default Values to Help User
	char tempVar[128],tempDateTime[128];
	_strdate(tempVar); //Cur Sys date
	strcpy(tempDateTime, tempVar);
	strcat(tempDateTime," ");
    _strtime(tempVar); //Cur Sys Time
	strcat( tempDateTime, tempVar);   	
	m_StartDateTime = _T(tempDateTime);

	//Method 1: Use Path Based
//	m_ODFile=_T("E:\\A Simulation\\3 Calibration\\ScaleFactor\\PopularOD.csv");
//	m_PathDataInt=900; 

	//Method 2: Link Based
//	m_ODFile=_T("C:\\A Simulation\\3 Calibration\\StationMapLinkID.csv");
	m_ODFile=_T(".\\Calibration\\StationMapLinkID.csv");
	m_PathDataInt=300;

	m_RealResultID=3702;
	m_SimResultID=3704;
	//Experiment ID , 1 for each zone
//	m_ExpID=_T(""); 
	m_ExptIsland=_T(""); 
	m_ExptZ1=_T(""); 
	m_ExptZ1=_T(""); 
	m_ExptZ2=_T("");  
	m_ExptZ3=_T("");  
	m_ExptZ4=_T("1469335");  //Assign a new expt ID for each new Run, this is also the request ID
	m_ExptZ5=_T(""); 
	m_Duration=60; //In min
	int m_Range2=10;  //unused parameter
	//In seconds. This is the data freq stored in PATHSTA. Synch with route choice cycle
	m_RealRepID=_T("301,302,303,304,305");
//IMPORTANT - No need to set Sim Rep ID bcos computation of result handled by Python already
//	m_SimRepID=_T("1014,1024,1034,1044");
	m_SimRepID=_T("");
	m_SectDataInt=0;
	m_DetDataInt=300;
//	m_OdID=_T("-1,-1,-1|-1,-1,-1|-1,-1,-1|1505377,-1,-1|-1,-1,-1");   //list of OD
	m_ODCarIsland=_T(""); 
	m_ODLgvIsland=_T(""); 
	m_ODHgvIsland=_T(""); 
	m_ODCarZ1=_T(""); 
	m_ODLgvZ1=_T(""); 
	m_ODHgvZ1=_T(""); 
	m_ODCarZ2=_T(""); 
	m_ODLgvZ2=_T(""); 
	m_ODHgvZ2=_T(""); 
	m_ODCarZ3=_T(""); 
	m_ODLgvZ3=_T(""); 
	m_ODHgvZ3=_T(""); 
	m_ODCarZ4=_T("1506377"); 
	m_ODLgvZ4=_T(""); 
	m_ODHgvZ4=_T(""); 
	m_ODCarZ5=_T(""); 
	m_ODLgvZ5=_T(""); 
	m_ODHgvZ5=_T(""); 

	UpdateData(false);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CCalibration::OnOK() 
{
	CString msg;
	// TODO: Add extra validation here
	UpdateData(true);
	int m_Range2=10; //unused parameter

	CString exptIDList="";
	CString OdList="";
	CString zoneList="";
	CString tmpZone="";
	CString tmpExpt="";
	CString tmpCarOD="";
	CString tmpLgvOD="";
	CString tmpHgvOD="";

	//[1] StartTime format: mm/dd/yyyy hh24:mi:ss
	int day,mom,year,hour,min,sec;
	char cyear[5]="20";
	mom=atoi(LPCSTR(m_StartDateTime.Mid(0,2)));
	day=atoi(LPCSTR(m_StartDateTime.Mid(3,2)));
	strcat(cyear,LPCSTR(m_StartDateTime.Mid(6,2)));
	year=atoi(cyear);	
	hour=atoi(LPCSTR(m_StartDateTime.Mid(9,2)));
	min=atoi(LPCSTR(m_StartDateTime.Mid(12,2)));
	sec=atoi(LPCSTR(m_StartDateTime.Mid(15,2)));
	CTime ct_StartTime(year,mom,day,hour,min,sec); 
	
	for(int z=0;z<=5;z++){
		if(z==0){
			m_ExptIsland.TrimRight();
			m_ODCarIsland.TrimRight();
			m_ODLgvIsland.TrimRight();
			m_ODHgvIsland.TrimRight();

			if(m_ExptIsland.GetLength()>0){//Must have expt for this zone then have OD
				exptIDList=m_ExptIsland;
				zoneList.Format("%d",z);
				if(m_ODCarIsland.GetLength()>0) tmpCarOD=m_ODCarIsland;
				else tmpCarOD.Format("%d",CSimPty::NA_ODID);
				if(m_ODLgvIsland.GetLength()>0) tmpLgvOD=m_ODLgvIsland;
				else  tmpLgvOD.Format("%d",CSimPty::NA_ODID);
				if(m_ODHgvIsland.GetLength()>0) tmpHgvOD=m_ODHgvIsland;
				else tmpHgvOD.Format("%d",CSimPty::NA_ODID);
				OdList.Format("%s,%s,%s",tmpCarOD,tmpLgvOD,tmpHgvOD);
			}
			else{
				exptIDList.Format("%d",CSimPty::NA_EXPID);
				zoneList.Format("%d",CSimPty::NA_ZONEID);
				OdList.Format("%d,%d,%d",CSimPty::NA_ODID,CSimPty::NA_ODID,CSimPty::NA_ODID);
			}
		}//end Island
		else{//Z1 to Z5
			if(z==1){
				tmpExpt=m_ExptZ1;
				tmpCarOD=m_ODCarZ1;
				tmpLgvOD=m_ODLgvZ1;
				tmpHgvOD=m_ODHgvZ1;
			}
			else if(z==2){
				tmpExpt=m_ExptZ2;
				tmpCarOD=m_ODCarZ2;
				tmpLgvOD=m_ODLgvZ2;
				tmpHgvOD=m_ODHgvZ2;
			}
			else if(z==3){
				tmpExpt=m_ExptZ3;
				tmpCarOD=m_ODCarZ3;
				tmpLgvOD=m_ODLgvZ3;
				tmpHgvOD=m_ODHgvZ3;
			}
			else if(z==4){
				tmpExpt=m_ExptZ4;
				tmpCarOD=m_ODCarZ4;
				tmpLgvOD=m_ODLgvZ4;
				tmpHgvOD=m_ODHgvZ4;
			}
			else if(z==5){
				tmpExpt=m_ExptZ5;
				tmpCarOD=m_ODCarZ5;
				tmpLgvOD=m_ODLgvZ5;
				tmpHgvOD=m_ODHgvZ5;
			}
			tmpExpt.TrimRight();
			tmpCarOD.TrimRight();
			tmpLgvOD.TrimRight();
			tmpHgvOD.TrimRight();

			if(tmpExpt.GetLength()>0){
				tmpExpt=","+tmpExpt;
				tmpZone.Format(",%d",z); //Valid Zone ID

				if(tmpCarOD.GetLength()>0) tmpCarOD="|"+tmpCarOD;
				else tmpCarOD.Format("|%d",CSimPty::NA_ODID);
				if(tmpLgvOD.GetLength()>0) tmpLgvOD=","+tmpLgvOD;
				else tmpLgvOD.Format(",%d",CSimPty::NA_ODID);
				if(tmpHgvOD.GetLength()>0) tmpHgvOD=","+tmpHgvOD;
				else tmpHgvOD.Format(",%d",CSimPty::NA_ODID);
			}
			else{
				tmpExpt.Format(",%d",CSimPty::NA_EXPID);
				tmpZone.Format(",%d",CSimPty::NA_ZONEID);
				tmpCarOD.Format("|%d",CSimPty::NA_ODID);
				tmpLgvOD.Format(",%d",CSimPty::NA_ODID);
				tmpHgvOD.Format(",%d",CSimPty::NA_ODID);
			}
			exptIDList=exptIDList+tmpExpt;
			zoneList=zoneList+tmpZone;
			OdList=OdList+tmpCarOD+tmpLgvOD+tmpHgvOD;
		}//Z2 to Z5
	}//finish formatting Expt and OD list

	//Print to check on GUI
/*	char *printStr=(char *)malloc(1000*sizeof(char));	
	strcpy(printStr,"ODFile=");	
	int pos=sprintf(printStr,"%s\n",m_ODFile);	
	pos+=sprintf(printStr+pos,"%s","RealRepID=");	
	pos+=sprintf(printStr+pos,"%s\n",m_RealRepID);	
	pos+=sprintf(printStr+pos,"%s","SimRepID=");	
	pos+=sprintf(printStr+pos,"%s\n",m_SimRepID);	
	pos+=sprintf(printStr+pos,"%s","ExpID=");	
	pos+=sprintf(printStr+pos,"%d\n",m_ExpID);
	pos+=sprintf(printStr+pos,"%s","StartTime=");	
	pos+=sprintf(printStr+pos,"%s\n",m_StartDateTime);
	pos+=sprintf(printStr+pos,"%s","Duration=");	
	pos+=sprintf(printStr+pos,"%d\n",m_Duration);	
	pos+=sprintf(printStr+pos,"%s","Range=");	
	pos+=sprintf(printStr+pos,"%d\n",m_Range);	
	pos+=sprintf(printStr+pos,"%s","PathDataInt=");	
	pos+=sprintf(printStr+pos,"%d\n",m_PathDataInt);
	int ret=AfxMessageBox(printStr,MB_ICONQUESTION|MB_OK);	
	free(printStr);*/

	//[2] Print for Testing
	//Defines the most popular 30 OD pairs(EMME2 ID and AIMSUN ID)
	msg.Format("DetMappingFile=%s",m_ODFile);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("SimStartTime=%s",ct_StartTime.Format("%d/%m/%Y %I:%M:%S"));
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("ExperimentID=%s",exptIDList);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("SimRepID=%s SimResultID=%d",m_SimRepID,m_SimResultID);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("RealRepID=%s RealResultID=%d",m_RealRepID,m_RealResultID);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	//pathDataInt In seconds. This is the data freq stored in PATHSTA. Synch with route choice cycle
//	msg.Format("PathDataInt=%d",m_PathDataInt);
//	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("Dur=%d",m_Duration);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("Range=%d",m_Range2);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("DetDataInt=%d",m_DetDataInt);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("SectDataInt=%d",m_SectDataInt);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("ODList=%s",OdList);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);
	msg.Format("ZoneList=%s",zoneList);
	CLogger::writeLog(CLogger::DBG,"CCalibration","OnOK",msg);

	//[3] Call Main App
	//Method 1: Path Based
//	((CSimulationApp*)AfxGetApp())->launchSDEForCalibPathBased(m_ODFile,m_RealRepID,m_SimRepID,m_ExpID,ct_StartTime,m_Duration,m_Range,m_PathDataInt,m_RealResultID,m_SimResultID);

	//Method 2 Link Based
	((CSimulationApp*)AfxGetApp())->launchSDEForCalibLinkBased(m_ODFile,m_RealRepID,m_SimRepID,exptIDList,ct_StartTime,m_Duration,m_Range2,m_DetDataInt,m_SectDataInt,m_RealResultID,m_SimResultID,OdList,zoneList);
	
	//CDialog::OnOK();
}//OnOK

