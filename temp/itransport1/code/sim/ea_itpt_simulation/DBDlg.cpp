// DBDlg.cpp : implementation file
//

#include "stdafx.h"
#include "Simulation.h"
#include "DBDlg.h"
#include "DBConnect.h"
#include "Logger.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDBDlg dialog


CDBDlg::CDBDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CDBDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDBDlg)
		// NOTE: the ClassWizard will add member initialization here
	//}}AFX_DATA_INIT
}


void CDBDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDBDlg)
	DDX_Control(pDX, IDC_LIST1, m_ListCtrl);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDBDlg, CDialog)
	//{{AFX_MSG_MAP(CDBDlg)
	ON_BN_CLICKED(IDC_READ_DB, OnReadDb)
	ON_BN_CLICKED(IDC_WRITE_LOG, OnWriteLog)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDBDlg message handlers

void CDBDlg::OnReadDb() 
{
	// TODO: Add your control notification handler code here
	ReadDB();
}


void CDBDlg::ReadDB()
{
	
	char strSQL[1024];

	//char strSQL1[1024];

	sprintf(strSQL,"select * from test1");

	//sprintf(strSQL1,"test_x");

	_ConnectionPtr m_pConnection=CDBConnect::getLiveConnect(); 

	_RecordsetPtr m_pRecordset;
	
	if (m_pConnection==NULL)
		return;
	
	try{
		m_pRecordset.CreateInstance(__uuidof(Recordset)); 
	
		//m_pConnection->Execute(strSQL1,NULL,adExecuteNoRecords);
		
		m_pConnection->Execute(strSQL,NULL,adExecuteNoRecords);

		m_pRecordset->Open(strSQL,(IDispatch*)m_pConnection, 
			adOpenDynamic,
			adLockPessimistic,
			adCmdText);

		//WritePrivateProfileString("INITSTATUS","AUTOCROP_STATUS","NO","initAutoCrop.ini");
		_bstr_t sCol1,sCol2;
		
		CString strC1, strC2;
		int nIndex(0);
		while(!m_pRecordset->adoEOF)
		{
			sCol1 = m_pRecordset->Fields->GetItem("A")->Value ;
			sCol2 = m_pRecordset->Fields->GetItem("B")->Value ;
			
			strC1  = (LPCSTR)sCol1;
			strC2 = (LPCSTR)sCol2;

			m_ListCtrl.InsertItem(nIndex,RGB(255,0,0), strC1, strC2);
			
			m_pRecordset->MoveNext();
			nIndex++;
			
		}

		m_pRecordset->Close();
		CDBConnect::endLiveConnect(m_pConnection);
	}

	catch(_com_error e)
	{
		AfxMessageBox(e.Description ());
		
	}
}

BOOL CDBDlg::OnInitDialog() 
{
	
	CDialog::OnInitDialog();

	m_ListCtrl.SetGridLines(TRUE);
	m_ListCtrl.SetHeadings("Column1, 80; Column2, 80");
	
	// TODO: Add extra initialization here
	
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CDBDlg::OnWriteLog() 
{
	// TODO: Add your control notification handler code here
	CLogger::writeLog(CLogger::DBG,"Dialog","CDBDlg","OnWriteLog() called...");

}
