// DlgSetSignalCP.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DlgSetSignalCP.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgSetSignalCP dialog


CDlgSetSignalCP::CDlgSetSignalCP(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSetSignalCP::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSetSignalCP)
	m_SPFilename = _T("");
	m_CPID_Am = _T("");
	m_CPID_Inter = _T("");
	m_CPID_Night = _T("");
	m_CPID_Pm = _T("");
	m_NewNetworkName = _T("");
	//}}AFX_DATA_INIT
}


void CDlgSetSignalCP::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSetSignalCP)
	DDX_Text(pDX, IDC_SP_FILE, m_SPFilename);
	DDX_CBString(pDX, IDC_COMBO_CPID_AM, m_CPID_Am);
	DDX_CBString(pDX, IDC_COMBO_CPID_INTER, m_CPID_Inter);
	DDX_CBString(pDX, IDC_COMBO_CPID_NIGHT, m_CPID_Night);
	DDX_CBString(pDX, IDC_COMBO_CPID_PM, m_CPID_Pm);
	DDX_Text(pDX, IDC_NEWNETWORK_FILE, m_NewNetworkName);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSetSignalCP, CDialog)
	//{{AFX_MSG_MAP(CDlgSetSignalCP)
	ON_BN_CLICKED(IDC_SP_BROWSER, OnSpBrowser)
	ON_BN_CLICKED(IDC_NEWNETWORK_FILE_BROWSER, OnNewnetworkFileBrowser)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgSetSignalCP message handlers

BOOL CDlgSetSignalCP::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	//Init Variables
	m_NewNetworkName=_T("C:\\tt0103\\AIMSUNNetwork\\S21_FF_35.ang");
	m_SPFilename=_T(".\\Signal\\SP_Weekday.csv");
	m_CPID_Am="760828";
	m_CPID_Inter="1507566";
	m_CPID_Pm="1507568";
	m_CPID_Night="10545178";

/*	m_SPFilename=_T(".\\Signal\\SP_Saturday.csv");
	m_CPID_Am=10545180;
	m_CPID_Inter=10545182;
	m_CPID_Pm=10545184;
	m_CPID_Night=10545186;

	m_SPFilename=_T(".\\Signal\\SP_Sunday.csv");
	m_CPID_Am=10545188;
	m_CPID_Inter=10545190;
	m_CPID_Pm=10545192;
	m_CPID_Night=10545194;*/

	UpdateData(false); //Refresh & display values in fields
	//No need already set	
//	CComboBox* pComboAm = (CComboBox*) GetDlgItem(IDC_COMBO_CPID_AM);
//	pComboAm->SetCurSel(0);
//	pComboAm->AddString("SDS");

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CDlgSetSignalCP::OnSpBrowser() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "Csv files (*.csv)|*.csv|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_SPFilename = ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_SPFilename,MB_OK);
	};
}//OnSpBrowser

void CDlgSetSignalCP::OnOK() 
{
	CString msg;
	UpdateData(true);

	//[2] Print for Testing
	msg.Format("m_NewNetworkName=%s",m_NewNetworkName);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_SPFilename=%s",m_SPFilename);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_CPID_Am=%s",m_CPID_Am);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_CPID_Inter=%s",m_CPID_Inter);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_CPID_Pm=%s",m_CPID_Pm);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_CPID_Night=%s",m_CPID_Night);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);

	//[3] Call Main App
	((CSimulationApp*)AfxGetApp())->setSignalControlPlanToAIMSUN(m_NewNetworkName,m_SPFilename,m_CPID_Am,m_CPID_Inter,m_CPID_Pm,m_CPID_Night);
	CDialog::OnOK();
}//OnOK

void CDlgSetSignalCP::OnNewnetworkFileBrowser() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "ANG files (*.ang)|*.csv|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_NewNetworkName = ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_NewNetworkName,MB_OK);
	};
}
