// EMasOPEFilterDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EMasOPEFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEMasOPEFilterDlg dialog


CEMasOPEFilterDlg::CEMasOPEFilterDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEMasOPEFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEMasOPEFilterDlg)
	m_bAll = FALSE;
	m_bFire = FALSE;
	m_bLUS = FALSE;
	m_bPMCS = FALSE;
// 	m_bTED = FALSE;
// 	m_bTID = FALSE;
// 	m_bTMD = FALSE;
	m_bTRAFFIC = FALSE;
// 	m_bTSD = FALSE;
// 	m_bTTD = FALSE;
	m_bVIDEO = FALSE;
	m_bWEB = FALSE;
	m_bEMAS_UPS = FALSE;
	m_bNMS = FALSE;
	m_bTIP = FALSE;
	m_bTEP = FALSE;
	m_bTTP = FALSE;
	m_bTSP = FALSE;
	m_bTIC = FALSE;
	m_bFE = FALSE;
	m_bSCSSWCSS = FALSE;
	m_bCTETunnelsFO = FALSE;
	//}}AFX_DATA_INIT
}

void CEMasOPEFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEMasOPEFilterDlg)
	DDX_Check(pDX, IDC_CHECK_EMASOPE_ALL, m_bAll);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_FIRE, m_bFire);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_LUS, m_bLUS);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_PMCS, m_bPMCS);
// 	DDX_Check(pDX, IDC_CHECK_EMASOPE_TED, m_bTED);
// 	DDX_Check(pDX, IDC_CHECK_EMASOPE_TID, m_bTID);
// 	DDX_Check(pDX, IDC_CHECK_EMASOPE_TMD, m_bTMD);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TRAFFIC, m_bTRAFFIC);
// 	DDX_Check(pDX, IDC_CHECK_EMASOPE_TSD, m_bTSD);
// 	DDX_Check(pDX, IDC_CHECK_EMASOPE_TTD, m_bTTD);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_VIDEO, m_bVIDEO);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_WEB, m_bWEB);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_EMAS_UPS, m_bEMAS_UPS);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_NMS, m_bNMS);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TIP, m_bTIP);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TEP, m_bTEP);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TTP, m_bTTP);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TSP, m_bTSP);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_TIC, m_bTIC);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_FE, m_bFE);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_SCSSWCSS, m_bSCSSWCSS);
	DDX_Check(pDX, IDC_CHECK_EMASOPE_CTETUNNELSFO, m_bCTETunnelsFO);
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CEMasOPEFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CEMasOPEFilterDlg)
	ON_BN_CLICKED(IDC_BUTTON_EMASOPE_FILTER, OnButtonEmasopeFilter)
	ON_BN_CLICKED(IDC_CHECK_EMASOPE_ALL, OnCheckEmasopeAll)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEMasOPEFilterDlg message handlers

void CEMasOPEFilterDlg::OnButtonEmasopeFilter() 
{
	SaveFilterSetting();
	CDialog::OnOK();
}

void CEMasOPEFilterDlg::OnCheckEmasopeAll() 
{
	UpdateData(TRUE);

// 	GetDlgItem(IDC_CHECK_EMASOPE_TID)->EnableWindow(!m_bAll);
// 	GetDlgItem(IDC_CHECK_EMASOPE_TED)->EnableWindow(!m_bAll);
// 	GetDlgItem(IDC_CHECK_EMASOPE_TMD)->EnableWindow(!m_bAll);
// 	GetDlgItem(IDC_CHECK_EMASOPE_TSD)->EnableWindow(!m_bAll);
// 	GetDlgItem(IDC_CHECK_EMASOPE_TTD)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_LUS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TRAFFIC)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_VIDEO)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_PMCS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_FIRE)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_WEB)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_EMAS_UPS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_NMS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TIP)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TEP)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TTP)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TSP)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_TIC)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_FE)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_SCSSWCSS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CHECK_EMASOPE_CTETUNNELSFO)->EnableWindow(!m_bAll);

// 	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TID))->SetCheck(m_bAll);
// 	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TED))->SetCheck(m_bAll);
// 	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TMD))->SetCheck(m_bAll);
// 	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TSD))->SetCheck(m_bAll);
// 	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TTD))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_LUS))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TRAFFIC))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_VIDEO))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_PMCS))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_FIRE))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_WEB))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_EMAS_UPS))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_NMS))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TIP))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TEP))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TTP))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TSP))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_TIC))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_FE))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_SCSSWCSS))->SetCheck(m_bAll);
	((CButton*)GetDlgItem(IDC_CHECK_EMASOPE_CTETUNNELSFO))->SetCheck(m_bAll);
}

BOOL CEMasOPEFilterDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	OnCheckEmasopeAll();
	
	UpdateData(FALSE);
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CEMasOPEFilterDlg::SetFilter(OPE_STATUS_Filter_struct m_filter)
{
	if (m_filter.all == true)
	{
		m_bAll = TRUE; 
		m_bFire = TRUE;
		m_bLUS = TRUE;
		m_bPMCS = TRUE;
// 		m_bTED = TRUE;
// 		m_bTID = TRUE;
// 		m_bTMD = TRUE;
		m_bTRAFFIC = TRUE;
// 		m_bTSD = TRUE;
// 		m_bTTD = TRUE; 
		m_bVIDEO = TRUE;
		m_bWEB = TRUE;
		m_bEMAS_UPS = TRUE;
		m_bNMS = TRUE;
		m_bTIP = TRUE;
		m_bTEP = TRUE;
		m_bTTP = TRUE;
		m_bTSP = TRUE;
		m_bTIC = TRUE;
		m_bFE = TRUE;
		m_bSCSSWCSS = TRUE;
		m_bCTETunnelsFO = TRUE;
	}

	else
	{
		m_bAll = FALSE;

		if (m_filter.fire == true)
		{
			m_bFire = TRUE;
		}
		else
		{
			m_bFire = FALSE;
		}

		if (m_filter.lus == true)
		{
			m_bLUS = TRUE;
		}
		else
		{
			m_bLUS = FALSE;
		}

		if (m_filter.pmcs == true)
		{
			m_bPMCS = TRUE;
		}
		else
		{
			m_bPMCS = FALSE;
		}

// 		if (m_filter.ted == true)
// 		{
// 			m_bTED = TRUE;
// 		}
// 		else
// 		{
// 			m_bTED = FALSE;
// 		}
// 
// 		if (m_filter.tid == true)
// 		{
// 			m_bTID = TRUE;
// 		}
// 		else
// 		{
// 			m_bTID = FALSE;
// 		}
// 
// 		if (m_filter.tmd == true)
// 		{
// 			m_bTMD = TRUE;
// 		}
// 		else
// 		{
// 			m_bTMD = FALSE;
// 		}

		if (m_filter.traffic == true)
		{
			m_bTRAFFIC = TRUE;
		}
		else
		{
			m_bTRAFFIC = FALSE;
		}

// 		if (m_filter.tsd == true)
// 		{
// 			m_bTSD = TRUE;
// 		}
// 		else
// 		{
// 			m_bTSD = FALSE;
// 		}
// 
// 		if (m_filter.ttd == true)
// 		{
// 			m_bTTD = TRUE;
// 		}
// 		else
// 		{
// 			m_bTTD = FALSE;
// 		}

		if (m_filter.video == true)
		{
			m_bVIDEO = TRUE;
		}
		else
		{
			m_bVIDEO = FALSE;
		}

		if (m_filter.web == true)
		{
			m_bWEB = TRUE;
		}
		else
		{
			m_bWEB = FALSE;
		}

		if (m_filter.emas_ups == true)
		{
			m_bEMAS_UPS = TRUE;
		}
		else
		{
			m_bEMAS_UPS = FALSE;
		}

		if (m_filter.nms == true)
		{
			m_bNMS = TRUE;
		}
		else
		{
			m_bNMS = FALSE;
		}

		if (m_filter.tip == true)
		{
			m_bTIP = TRUE;
		}
		else
		{
			m_bTIP = FALSE;
		}

		if (m_filter.tep == true)
		{
			m_bTEP = TRUE;
		}
		else
		{
			m_bTEP = FALSE;
		}

		if (m_filter.ttp == true)
		{
			m_bTTP = TRUE;
		}
		else
		{
			m_bTTP = FALSE;
		}

		if (m_filter.tsp == true)
		{
			m_bTSP = TRUE;
		}
		else
		{
			m_bTSP = FALSE;
		}

		if (m_filter.tic == true)
		{
			m_bTIC = TRUE;
		}
		else
		{
			m_bTIC = FALSE;
		}

		if (m_filter.fe == true)
		{
			m_bFE = TRUE;
		}
		else
		{
			m_bFE = FALSE;
		}

		if (m_filter.scss_wcss == true)
		{
			m_bSCSSWCSS = TRUE;
		}
		else
		{
			m_bSCSSWCSS = FALSE;
		}

		if (m_filter.cte_tunnel_fo == true)
		{
			m_bCTETunnelsFO = TRUE;
		}
		else
		{
			m_bCTETunnelsFO = FALSE;
		}
	}
}

void CEMasOPEFilterDlg::SaveFilterSetting()
{
	UpdateData(TRUE);
	if (m_bAll == TRUE)
	{
//		m_Filter.tid = true;
		m_Filter.nms = true;
// 		m_Filter.ted = true;
// 		m_Filter.tmd = true;
// 		m_Filter.ttd = true;
// 		m_Filter.tsd = true;
		m_Filter.lus = true;
		m_Filter.traffic = true;
		m_Filter.video = true;
		m_Filter.pmcs = true;
		m_Filter.fire = true;
		m_Filter.web = true;
		m_Filter.emas_ups = true;
		m_Filter.tip = true;
		m_Filter.tep = true;
		m_Filter.ttp = true;
		m_Filter.tsp = true;
		m_Filter.tic = true;
		m_Filter.fe = true;
		m_Filter.scss_wcss = true;
		m_Filter.cte_tunnel_fo = true;
		m_Filter.all = true;
	}
	else
	{
		if (m_bFire == TRUE)
		{
			m_Filter.fire = true;
		}
		else
		{
			m_Filter.fire = false;
		}

		if (m_bNMS == TRUE)
		{
			m_Filter.nms = true;
		}
		else
		{
			m_Filter.nms = false;
		}

		if (m_bLUS == TRUE)
		{
			m_Filter.lus = true;
		}
		else
		{
			m_Filter.lus = false;
		}
		
		if (m_bPMCS == TRUE)
		{
			m_Filter.pmcs = true;
		}
		else
		{
			m_Filter.pmcs = false;
		}

// 		if (m_bTED ==  TRUE)
// 		{
// 			m_Filter.ted = true;
// 		}
// 		else
// 		{
// 			m_Filter.ted = false;
// 		}
// 
// 		if (m_bTID ==  TRUE)
// 		{
// 			m_Filter.tid = true;
// 		}
// 		else
// 		{
// 			m_Filter.tid = false;
// 		}
// 
// 		if (m_bTMD ==  TRUE)
// 		{
// 			m_Filter.tmd = true;
// 		}
// 		else
// 		{
// 			m_Filter.tmd = false;
// 		}

		if (m_bTRAFFIC ==  TRUE)
		{
			m_Filter.traffic = true;
		}
		else
		{
			m_Filter.traffic = false;
		}

// 		if (m_bTSD ==  TRUE)
// 		{
// 			m_Filter.tsd = true;
// 		}
// 		else
// 		{
// 			m_Filter.tsd = false;
// 		}
// 
// 		if (m_bTTD ==  TRUE)
// 		{
// 			m_Filter.ttd = true;
// 		}
// 		else
// 		{
// 			m_Filter.ttd = false;
// 		}

		if(m_bVIDEO == TRUE)
		{
			m_Filter.video = true;
		}
		else
		{
			m_Filter.video = false;
		}

		if(m_bWEB == TRUE)
		{
			m_Filter.web = true;
		}
		else
		{
			m_Filter.web = false;
		}

		if(m_bEMAS_UPS == TRUE)
		{
			m_Filter.emas_ups = true;
		}
		else
		{
			m_Filter.emas_ups = false;
		}

		if(m_bTIP == TRUE)
		{
			m_Filter.tip = true;
		}
		else
		{
			m_Filter.tip = false;
		}

		if(m_bTEP == TRUE)
		{
			m_Filter.tep = true;
		}
		else
		{
			m_Filter.tep = false;
		}

		if(m_bTTP == TRUE)
		{
			m_Filter.ttp = true;
		}
		else
		{
			m_Filter.ttp = false;
		}

		if(m_bTSP == TRUE)
		{
			m_Filter.tsp = true;
		}
		else
		{
			m_Filter.tsp = false;
		}

		if(m_bTIC == TRUE)
		{
			m_Filter.tic = true;
		}
		else
		{
			m_Filter.tic = false;
		}

		if (m_bFE == TRUE)
		{
			m_Filter.fe = true;
		}
		else
		{
			m_Filter.fe = false;
		}

		if (m_bSCSSWCSS == TRUE)
		{
			m_Filter.scss_wcss = true;
		}
		else
		{
			m_Filter.scss_wcss = false;
		}

		if (m_bCTETunnelsFO == TRUE)
		{
			m_Filter.cte_tunnel_fo = true;
		}
		else
		{
			m_Filter.cte_tunnel_fo = false;
		}
	}
}
