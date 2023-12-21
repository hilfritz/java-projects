// DlgFilterCentroids.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DlgFilterCentroids.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgFilterCentroids dialog


CDlgFilterCentroids::CDlgFilterCentroids(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgFilterCentroids::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgFilterCentroids)
	m_DetPeriod = _T("");
	m_FilePlanningCentroids = _T("");
	m_FileUraMapLta = _T("");
	m_OutputFolder = _T("");
	m_PlanningMatrixFolder = _T("");
	m_MinPcuAgg = 0.0f;
	m_MinPcuDelete = 0.0f;
	//}}AFX_DATA_INIT
}


void CDlgFilterCentroids::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgFilterCentroids)
	DDX_CBString(pDX, IDC_COMBO_DETPERIOD, m_DetPeriod);
	DDX_Text(pDX, IDC_FILE_PLANCENTROIDS, m_FilePlanningCentroids);
	DDX_Text(pDX, IDC_FILE_URAMAPLTA, m_FileUraMapLta);
	DDX_Text(pDX, IDC_FOLDER_OUTPUT, m_OutputFolder);
	DDX_Text(pDX, IDC_FOLDER_PLANMATRIX, m_PlanningMatrixFolder);
	DDX_Text(pDX, IDC_MINPCUAGG, m_MinPcuAgg);
	DDX_Text(pDX, IDC_MINPCUDELETE, m_MinPcuDelete);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgFilterCentroids, CDialog)
	//{{AFX_MSG_MAP(CDlgFilterCentroids)
	ON_WM_CLOSE()
	ON_BN_CLICKED(IDC_BROWSER_OUTPUT, OnBrowserOutput)
	ON_BN_CLICKED(IDC_BROWSER_PLANCENTROID, OnBrowserPlancentroid)
	ON_BN_CLICKED(IDC_BROWSER_PLANMATRIX, OnBrowserPlanmatrix)
	ON_BN_CLICKED(IDC_BROWSER_URAZONE, OnBrowserUrazone)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgFilterCentroids message handlers

BOOL CDlgFilterCentroids::OnInitDialog() 
{
	CDialog::OnInitDialog();

	//Set Default Values to help user
	m_FilePlanningCentroids=_T("F:\\VCProg\\Simulation\\TrafficDemand\\DataFromPlanning\\Planning_AllCentroids.csv");
	m_FileUraMapLta=_T("F:\\VCProg\\Simulation\\TrafficDemand\\DataFromPlanning\\URA_and_LTA_zones.csv");
	m_PlanningMatrixFolder=_T("F:\\VCProg\\Simulation\\TrafficDemand\\DataFromPlanning\\");
	m_DetPeriod=_T("am");
	m_OutputFolder=_T("F:\\VCProg\\Simulation\\TrafficDemand\\FilteredResults\\");
	m_MinPcuDelete=1.0;
	m_MinPcuAgg=1000.0;

	UpdateData(false);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CDlgFilterCentroids::OnClose() 
{
	// TODO: Add your message handler code here and/or call default
	
	CDialog::OnClose();
}

void CDlgFilterCentroids::OnOK() 
{
	// TODO: Add extra validation here
//	CDialog::OnOK(); //Contains default behaviour, e.g. close window after use
	CString msg;
	UpdateData(true);

	//[2] Print for Testing
	msg.Format("m_FilePlanningCentroids=%s",m_FilePlanningCentroids);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_FileUraMapLta=%s",m_FileUraMapLta);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_PlanningMatrixFolder=%s",m_PlanningMatrixFolder);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_PlanningMatrixFolder=%s",m_PlanningMatrixFolder);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_DetPeriod=%s",m_DetPeriod);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_OutputFolder=%s",m_OutputFolder);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_MinPcuDelete=%g",m_MinPcuDelete);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);
	msg.Format("m_MinPcuAgg=%g",m_MinPcuAgg);
	CLogger::writeLog(CLogger::DBG,"CDlgFilterCentroids","OnOK",msg);

	((CSimulationApp*)AfxGetApp())->filterCentroidAndMatrices(m_FilePlanningCentroids,m_FileUraMapLta,m_PlanningMatrixFolder,m_DetPeriod,m_MinPcuDelete,m_MinPcuAgg,m_OutputFolder);
//	CDialog::OnOK(); //prob will do another set
}

void CDlgFilterCentroids::OnCancel() 
{
	// TODO: Add extra cleanup here
	
	CDialog::OnCancel();
}

void CDlgFilterCentroids::OnBrowserOutput() 
{
	// TODO: Add your control notification handler code here
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_OutputFolder=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LPOutputFolder,MB_OK);
	};
}

void CDlgFilterCentroids::OnBrowserPlancentroid() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "CSV files (*.csv)|*.csv|Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_FilePlanningCentroids=ofd.GetPathName();
		UpdateData(false);
		//MessageBox("OK",m_FilePlanningCentroids,MB_OK);
	};
}

void CDlgFilterCentroids::OnBrowserPlanmatrix() 
{
	// TODO: Add your control notification handler code here
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_PlanningMatrixFolder=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LPOutputFolder,MB_OK);
	};
}

void CDlgFilterCentroids::OnBrowserUrazone() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "CSV files (*.csv)|*.csv|Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_FileUraMapLta=ofd.GetPathName();
		UpdateData(false);
		//MessageBox("OK",m_FilePlanningCentroids,MB_OK);
	};
}
