// DlgUpdateNetwork.cpp : implementation file
//

#include "stdafx.h"
#include "simulation.h"
#include "DlgUpdateNetwork.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgUpdateNetwork dialog


CDlgUpdateNetwork::CDlgUpdateNetwork(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgUpdateNetwork::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgUpdateNetwork)
	m_ListZoneAtt = _T("");
	m_CPID = _T("");
	m_NewNetworkName = _T("");
	//}}AFX_DATA_INIT
}


void CDlgUpdateNetwork::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgUpdateNetwork)
	DDX_Text(pDX, IDC_ZONE_ATT_NAMES, m_ListZoneAtt);
	DDX_CBString(pDX, IDC_COMBO_CPID, m_CPID);
	DDX_Text(pDX, IDC_NEWNETWORK_FILE, m_NewNetworkName);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgUpdateNetwork, CDialog)
	//{{AFX_MSG_MAP(CDlgUpdateNetwork)
	ON_BN_CLICKED(IDC_NEWNETWORK_FILE_BROWSER, OnNewnetworkFileBrowser)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgUpdateNetwork message handlers

BOOL CDlgUpdateNetwork::OnInitDialog() 
{
	CDialog::OnInitDialog();
	//Init Variables
	m_NewNetworkName=_T("C:\\tt0103\\AIMSUNNetwork\\S21_FF_35.ang");
	m_CPID=_T("760828");
	m_ListZoneAtt=_T("GKSection::ZONE_ID,Section::ZONE_ID,section::ZONE_ID");

	UpdateData(false); //Refresh & display values in fields

	//Actually taken care at SimulationApp, just leave behind code
	if(CSimPty::getCurrentSimEnv()==CSimPty::ENV_OPE ){
		if(CSimPty::getStartingPort()==CSimPty::SOCK_PRIPORT){ //SSS
			//No need fields, just disable
			CEdit*  pEditNetworkName = (CEdit*) GetDlgItem(IDC_NEWNETWORK_FILE);
			CComboBox* pComboCPID= (CComboBox*) GetDlgItem(IDC_COMBO_CPID);
			CEdit* pEditListZoneAtt = (CEdit*) GetDlgItem(IDC_ZONE_ATT_NAMES);
			
			pEditNetworkName->EnableWindow(FALSE);
			pComboCPID->EnableWindow(FALSE);
			pEditListZoneAtt->EnableWindow(FALSE);
		}
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}//OnInitDialog

void CDlgUpdateNetwork::OnOK() 
{
	CString msg;
	UpdateData(true);

	//[2] Print for Testing
	msg.Format("m_NewNetworkName=%s",m_NewNetworkName);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_CPID=%s",m_CPID);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);
	msg.Format("m_ListZoneAtt=%s",m_ListZoneAtt);
	CLogger::writeLog(CLogger::DBG,"CDataForCalib","OnOK",msg);


	//[3] Call Main App
	((CSimulationApp*)AfxGetApp())->updateSimNetwork(m_NewNetworkName,m_CPID,m_ListZoneAtt);
	CDialog::OnOK();
}//OnOK();

void CDlgUpdateNetwork::OnNewnetworkFileBrowser() 
{
	// TODO: Add your control notification handler code here
	static char BASED_CODE szFilter[] = "ANG files (*.ang)|*.ang|All files (*.*)|*.*||"; 

	CFileDialog ofd(true,NULL,NULL,OFN_OVERWRITEPROMPT,szFilter,NULL);
	
	if (ofd.DoModal())
	{
		m_NewNetworkName=ofd.GetPathName();
		UpdateData(false);

		//MessageBox("OK",m_LPOutputFolder,MB_OK);
	};
}
