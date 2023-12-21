// EaOpeFilterDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "EaOpeFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CEaOpeFilterDlg dialog


CEaOpeFilterDlg::CEaOpeFilterDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CEaOpeFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CEaOpeFilterDlg)
	m_bAircon = FALSE;
	m_bCMS = FALSE;
	m_bCVMS = FALSE;
	m_bDCAM = FALSE;
	m_bDET = FALSE;
	m_bLDT = FALSE;
	m_bLink = FALSE;
	m_bRVMS = FALSE;
	m_bVMS1 = FALSE;
	m_bVMS2 = FALSE;
	m_bSwitch = FALSE;
	m_bAll = FALSE;
	//}}AFX_DATA_INIT
}


void CEaOpeFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CEaOpeFilterDlg)
	DDX_Check(pDX, IDC_AIRCON, m_bAircon);
	DDX_Check(pDX, IDC_CMS, m_bCMS);
	DDX_Check(pDX, IDC_CVMS, m_bCVMS);
	DDX_Check(pDX, IDC_DCAM, m_bDCAM);
	DDX_Check(pDX, IDC_DET, m_bDET);
	DDX_Check(pDX, IDC_LDT, m_bLDT);
	DDX_Check(pDX, IDC_LINK, m_bLink);
	DDX_Check(pDX, IDC_RVMS, m_bRVMS);
	DDX_Check(pDX, IDC_VMS1, m_bVMS1);
	DDX_Check(pDX, IDC_VMS2, m_bVMS2);
	DDX_Check(pDX, IDC_SW, m_bSwitch);
	DDX_Check(pDX, IDC_ALL, m_bAll);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CEaOpeFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CEaOpeFilterDlg)
	ON_BN_CLICKED(IDC_ALL, OnAll)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CEaOpeFilterDlg message handlers

void CEaOpeFilterDlg::OnOK() 
{
	SaveFilterSetting();
	CDialog::OnOK();
}

void CEaOpeFilterDlg::OnCancel() 
{
	CDialog::OnCancel();
}

void CEaOpeFilterDlg::OnAll() 
{
	UpdateData(TRUE);

	GetDlgItem(IDC_RVMS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CVMS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_DCAM)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_DET)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_AIRCON)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_SW)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_LINK)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_VMS1)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_VMS2)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_CMS)->EnableWindow(!m_bAll);
	GetDlgItem(IDC_LDT)->EnableWindow(!m_bAll);

	((CButton*)	GetDlgItem(IDC_RVMS))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_CVMS))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_DCAM))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_DET))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_AIRCON))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_SW))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_LINK))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_VMS1))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_VMS2))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_CMS))->SetCheck(m_bAll);
	((CButton*)	GetDlgItem(IDC_LDT))->SetCheck(m_bAll);
}

BOOL CEaOpeFilterDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	OnAll();
	UpdateData(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

static BOOL ConvertBool1(bool b) 
{
	return b?TRUE:FALSE;
}

static bool ConvertBool2(BOOL b) 
{
	return (b == TRUE);
}

void CEaOpeFilterDlg::SetFilter(OPE_STATUS_Filter_EA m_filter)
{
	if (m_filter.all)
	{
		m_bAircon = TRUE;
		m_bCMS = TRUE;
		m_bCVMS = TRUE;
		m_bDCAM = TRUE;
		m_bDET = TRUE;
		m_bLDT = TRUE;
		m_bLink = TRUE;
		m_bRVMS = TRUE;
		m_bVMS1 = TRUE;
		m_bVMS2 = TRUE;
		m_bSwitch = TRUE;
		m_bAll = TRUE;
	}
	else
	{
		m_bAircon = ConvertBool1(m_filter.aircon);
		m_bCMS = ConvertBool1(m_filter.cms);
		m_bCVMS = ConvertBool1(m_filter.cvms);
		m_bDCAM = ConvertBool1(m_filter.dcam);
		m_bDET = ConvertBool1(m_filter.det);
		m_bLDT = ConvertBool1(m_filter.ldt);
		m_bLink = ConvertBool1(m_filter.link);
		m_bRVMS = ConvertBool1(m_filter.rvms);
		m_bVMS1 = ConvertBool1(m_filter.vms1);
		m_bVMS2 = ConvertBool1(m_filter.vms1);
		m_bSwitch = ConvertBool1(m_filter.sw);
		m_bAll = FALSE;
	}
}

void CEaOpeFilterDlg::SaveFilterSetting()
{
	UpdateData(TRUE);
	if (m_bAll)
	{
		m_Filter.all = true;
		m_Filter.rvms  = true;
		m_Filter.cvms  = true;
		m_Filter.dcam  = true;
		m_Filter.det  = true;
		m_Filter.aircon  = true;
		m_Filter.sw  = true;
		m_Filter.link  = true;
		m_Filter.vms1  = true;
		m_Filter.vms2  = true;
		m_Filter.cms  = true;
		m_Filter.ldt  = true;
	}
	else
	{
		m_Filter.all = false;
		m_Filter.rvms  = ConvertBool2(m_bRVMS);
		m_Filter.cvms  = ConvertBool2(m_bCVMS);
		m_Filter.dcam  = ConvertBool2(m_bDCAM);
		m_Filter.det  = ConvertBool2(m_bDET);
		m_Filter.aircon  = ConvertBool2(m_bAircon);
		m_Filter.sw  = ConvertBool2(m_bSwitch);
		m_Filter.link  = ConvertBool2(m_bLink);
		m_Filter.vms1  = ConvertBool2(m_bVMS1);
		m_Filter.vms2  = ConvertBool2(m_bVMS2);
		m_Filter.cms  = ConvertBool2(m_bCMS);
		m_Filter.ldt  = ConvertBool2(m_bLDT);
	}
}
