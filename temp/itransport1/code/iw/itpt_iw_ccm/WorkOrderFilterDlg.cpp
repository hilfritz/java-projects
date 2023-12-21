// WorkOrderFilterDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "WorkOrderFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderFilterDlg dialog


CWorkOrderFilterDlg::CWorkOrderFilterDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CWorkOrderFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CWorkOrderFilterDlg)
	m_bALL = FALSE;
	m_bCALLIN = FALSE;
	m_bEMAS = FALSE;
	m_bEA = FALSE;
	m_bGLIDE = FALSE;
	m_bJEYE = FALSE;
	m_bTRAFFICSCAN = FALSE;
	m_bUMH = FALSE;
	m_bST = FALSE;
	//}}AFX_DATA_INIT
}


void CWorkOrderFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CWorkOrderFilterDlg)
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_ALL, m_bALL);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_CALLIN, m_bCALLIN);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_EMAS, m_bEMAS);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_EA, m_bEA);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_GLIDE, m_bGLIDE);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_JEYE, m_bJEYE);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_TRAFFICSCAN, m_bTRAFFICSCAN);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_UMH, m_bUMH);
	DDX_Check(pDX, IDC_CHECK_WO_FILTER_FCT, m_bST);

	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CWorkOrderFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CWorkOrderFilterDlg)
	ON_BN_CLICKED(IDC_BUTTON_WO_FILTER, OnButtonWoFilter)
	ON_BN_CLICKED(IDC_CHECK_WO_FILTER_ALL, OnCheckWoFilterAll)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CWorkOrderFilterDlg message handlers

void CWorkOrderFilterDlg::OnButtonWoFilter() 
{
	SaveFilterSetting();
	CDialog::OnOK();
}

BOOL CWorkOrderFilterDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	OnCheckWoFilterAll();

	UpdateData(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CWorkOrderFilterDlg::SetFilter(WORK_ORDER_Filter_struct m_filter)
{
	if (m_filter.all == true)
	{
		m_bALL = TRUE; 
		m_bCALLIN = TRUE;
		m_bEMAS = TRUE;
		m_bEA = TRUE;
		m_bGLIDE = TRUE;
		m_bJEYE = TRUE;
		m_bTRAFFICSCAN = TRUE;
		m_bUMH = TRUE;
		m_bST= TRUE;
	}

	else
	{
		m_bALL = FALSE;

		if (m_filter.call_in == true)
		{
			m_bCALLIN = TRUE;
		}
		else
		{
			m_bCALLIN = FALSE;
		}

		if (m_filter.emas == true)
		{
			m_bEMAS = TRUE;
		}
		else
		{
			m_bEMAS = FALSE;
		}

		if (m_filter.ea == true)
		{
			m_bEA = TRUE;
		}
		else
		{
			m_bEA = FALSE;
		}

		if (m_filter.glide == true)
		{
			m_bGLIDE = TRUE;
		}
		else
		{
			m_bGLIDE = FALSE;
		}

		if (m_filter.jeye == true)
		{
			m_bJEYE = TRUE;
		}
		else
		{
			m_bJEYE = FALSE;
		}

		if (m_filter.trafficscan == true)
		{
			m_bTRAFFICSCAN = TRUE;
		}
		else
		{
			m_bTRAFFICSCAN = FALSE;
		}

		if (m_filter.umh == true)
		{
			m_bUMH = TRUE;
		}
		else
		{
			m_bUMH = FALSE;
		}

        if (m_filter.fct == true)
		{
			m_bST = TRUE;
		}
		else
		{
			m_bST = FALSE;
		}
	}
}

void CWorkOrderFilterDlg::SaveFilterSetting()
{
	UpdateData(TRUE);
	if (m_bALL == TRUE)
	{
		m_Filter.call_in = true;
		m_Filter.emas = true;
		m_Filter.ea = true;
		m_Filter.glide = true;
		m_Filter.jeye = true;
		m_Filter.trafficscan = true;
		m_Filter.umh = true;
        m_Filter.fct = true; 
		m_Filter.all = true; 
	}
	else
	{
		m_Filter.all = false; 
		if (m_bCALLIN == TRUE)
		{
			m_Filter.call_in = true;
		}
		else
		{
			m_Filter.call_in = false;
		}

		if (m_bEMAS == TRUE)
		{
			m_Filter.emas = true;
		}
		else
		{
			m_Filter.emas = false;
		}
		
		if (m_bEA == TRUE)
		{
			m_Filter.ea = true;
		}
		else
		{
			m_Filter.ea = false;
		}

		if (m_bGLIDE == TRUE)
		{
			m_Filter.glide = true;
		}
		else
		{
			m_Filter.glide = false;
		}

		if (m_bJEYE ==  TRUE)
		{
			m_Filter.jeye = true;
		}
		else
		{
			m_Filter.jeye = false;
		}

		if (m_bTRAFFICSCAN ==  TRUE)
		{
			m_Filter.trafficscan = true;
		}
		else
		{
			m_Filter.trafficscan = false;
		}

		if (m_bUMH ==  TRUE)
		{
			m_Filter.umh = true;
		}
		else
		{
			m_Filter.umh = false;
		}
        
		if (m_bST ==  TRUE)
		{
			m_Filter.fct = true;
		}
		else
		{
			m_Filter.fct = false;
		}
	}
}

void CWorkOrderFilterDlg::OnCheckWoFilterAll() 
{
	UpdateData(TRUE);

	GetDlgItem(IDC_CHECK_WO_FILTER_EMAS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_EA)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_GLIDE)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_JEYE)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_TRAFFICSCAN)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_CALLIN)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_WO_FILTER_UMH)->EnableWindow(!m_bALL);
    GetDlgItem(IDC_CHECK_WO_FILTER_FCT)->EnableWindow(!m_bALL);

	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_EMAS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_EA))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_GLIDE))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_JEYE))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_TRAFFICSCAN))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_CALLIN))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_UMH))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_WO_FILTER_FCT))->SetCheck(m_bALL);
}
