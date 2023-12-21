// GetOffset.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "GetOffset.h"
#include "DirDialog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CGetOffset dialog


CGetOffset::CGetOffset(CWnd* pParent /*=NULL*/)
	: CDialog(CGetOffset::IDD, pParent)
{
	//{{AFX_DATA_INIT(CGetOffset)
	m_LPDataFolder = _T("");
	m_LPDates = _T("");
	m_LPOutputFolder = _T("");
	m_LPCat = _T("");
	m_RCList = _T("");
	m_LblLPData = _T("");
	//}}AFX_DATA_INIT
}


void CGetOffset::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CGetOffset)
	DDX_Text(pDX, IDC_LP_DATA_FOLDER, m_LPDataFolder);
	DDX_Text(pDX, IDC_LPDATES, m_LPDates);
	DDX_Text(pDX, IDC_LP_OUTPUTFOLDER, m_LPOutputFolder);
	DDX_CBString(pDX, IDC_COMBO_LPCAT, m_LPCat);
	DDX_Text(pDX, IDC_REGIONLIST, m_RCList);
	DDX_Text(pDX, IDC_LBL_LPDATA, m_LblLPData);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CGetOffset, CDialog)
	//{{AFX_MSG_MAP(CGetOffset)
	ON_BN_CLICKED(IDC_LP_BROWSER, OnLpBrowser)
	ON_BN_CLICKED(IDC_LPOUTPUT_BROWSER, OnLpoutputBrowser)
	ON_CBN_SELCHANGE(IDC_COMBO_LPCAT, OnSelchangeComboLpcat)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CGetOffset message handlers


void CGetOffset::OnOK() 
{
	// TODO: Add extra validation here
//	CDialog::OnOK(); //Contains default behaviour, e.g. close window after use

	CString msg;
	UpdateData(true);

	//[2] Print for Testing
	//Defines the most popular 30 OD pairs(EMME2 ID and AIMSUN ID)
	msg.Format("m_LPDataFolder=%s",m_LPDataFolder);
	CLogger::writeLog(CLogger::DBG,"CGetOffset","OnOK",msg);
	msg.Format("m_LPDates=%s",m_LPDates);
	CLogger::writeLog(CLogger::DBG,"CGetOffset","OnOK",msg);
	msg.Format("m_LPOutputFolder=%s",m_LPOutputFolder);
	CLogger::writeLog(CLogger::DBG,"CGetOffset","OnOK",msg);
	msg.Format("m_LPCat=%s",m_LPCat);
	CLogger::writeLog(CLogger::DBG,"CGetOffset","OnOK",msg);
	msg.Format("m_RCList=%s",m_RCList);
	CLogger::writeLog(CLogger::DBG,"CGetOffset","OnOK",msg);

	((CSimulationApp*)AfxGetApp())->computeOffsetFromDB(m_LPDataFolder,m_LPDates,m_LPCat,m_LPOutputFolder,m_RCList);
}//OnOK

void CGetOffset::OnCancel() 
{
	// TODO: Add extra cleanup here	
	CDialog::OnCancel();
}//OnCancel

BOOL CGetOffset::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	//Set Default Values to help user
	if(isDataFromDB_==true){
//		m_LPDataFolder=_T("E:\\A Simulation\\1 NetworkModelling\\SignalModelling\\LPSelection\\LP_");
		m_LPDataFolder=_T(".\\Signal\\LP_Weekday.csv");  //Most frequent LP has already been processed
		m_LPCat="Weekday";
		m_LPDates=_T("");
	//	m_LPOutputFolder=_T("E:\\A Simulation\\1 NetworkModelling\\SignalModelling\\LPSelection\\");
		m_LPOutputFolder=_T(".\\Signal\\");		
		m_RCList=_T("RC1,RC2,RC3,RC4,RC5,RC6,RC7,RC8,RC9,RC10,RC11,RC12,RC13,RC14,RC15,RC16,RC17");
		m_LblLPData=_T("LP Data File");
		CEdit* pLPDates= (CEdit*) GetDlgItem(IDC_LPDATES);
		pLPDates->EnableWindow(FALSE);
	}
	else{
		m_LPDataFolder=_T(".\\Signal\\LPHistData\\LP_");
		m_LPCat="Weekday";
		m_LPDates=_T("20041031,20041121");
		m_LPOutputFolder=_T(".\\Signal\\");		
		m_RCList=_T("RC1,RC2,RC3,RC4,RC5,RC6,RC7,RC8,RC9,RC10,RC11,RC12,RC13,RC14,RC15,RC16,RC17");
		m_LblLPData=_T("LP Data Folder");
		CEdit* pLPDates= (CEdit*) GetDlgItem(IDC_LPDATES);
		pLPDates->EnableWindow(TRUE);
	}

	UpdateData(false);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CGetOffset::OnLpBrowser() 
{

	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "CSV files (*.csv)|*.csv|Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_LPDataFolder=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LPDataFolder,MB_OK);
	};

}//OnLpBrowser

void CGetOffset::OnLpoutputBrowser() 
{
	// TODO: Add your control notification handler code here
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "Text files (*.txt)|*.txt|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_LPOutputFolder=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LPOutputFolder,MB_OK);
	};

}//OnLpoutputBrowser

void CGetOffset::OnSelchangeComboLpcat() 
{
	// TODO: Add your control notification handler code here
//	MessageBox("OK",m_LPCat,MB_OK);
}

void CGetOffset::setIsDataFromDB(bool isDataFromDB){
	isDataFromDB_=isDataFromDB;
}

