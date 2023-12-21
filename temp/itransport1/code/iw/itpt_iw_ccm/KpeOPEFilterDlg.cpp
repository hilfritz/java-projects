// KpeOPEFilterDlg.cpp : implementation file
//
// ------------------------------------------------------------------------- //
// File: KPEOPEStatuView.cpp
//
// Objective: This class implements Filter Function of the KPE Equipment List (Configuration and 
//			  Implementation) Dialog
// Author	: Yang xiaobo
// Created	: September 2005
// Modified : 01/10/2005
//
// Remarks	: Note that Class will not implement until the KPE project go LIVE.
// ------------------------------------------------------------------------- //

#include "stdafx.h"
#include "iw.h"
#include "KpeOPEFilterDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CKpeOPEFilterDlg dialog


CKpeOPEFilterDlg::CKpeOPEFilterDlg(CWnd* pParent /*=NULL*/)
	: CDialog(CKpeOPEFilterDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CKpeOPEFilterDlg)
	m_bALL = FALSE;
	m_bBAR = FALSE;
	m_bAVMS = FALSE;
	m_bEVMS = FALSE;
	m_bLUS = FALSE;
	m_bTFS = FALSE;
	m_bTID = FALSE;
	m_bTLED = FALSE;
	m_bTVMS = FALSE;
	m_bVSL = FALSE;
	m_bCCTC = FALSE;
	m_bAIDC = FALSE;
	m_bAVMM = FALSE;
	m_bMIDC = FALSE;
	m_bMVMS = FALSE;
	m_bTCLM = FALSE;
	m_bTFSM = FALSE;
	m_bVSLM = FALSE;
	m_bEVMM = FALSE;
	//}}AFX_DATA_INIT
}


void CKpeOPEFilterDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CKpeOPEFilterDlg)
	DDX_Check(pDX, IDC_CHECK_KPEOPE_ALL, m_bALL);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_BAR, m_bBAR);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_AVMS, m_bAVMS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_EVMS, m_bEVMS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_LUS, m_bLUS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TFS, m_bTFS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TID, m_bTID);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TLED, m_bTLED);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TVMS, m_bTVMS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_VSL, m_bVSL);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_CCTC, m_bCCTC);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_AIDC, m_bAIDC);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_AVMM, m_bAVMM);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_MIDC, m_bMIDC);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_MVMS, m_bMVMS);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TCLM, m_bTCLM);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_TFSM, m_bTFSM);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_VSLM, m_bVSLM);
	DDX_Check(pDX, IDC_CHECK_KPEOPE_EVMM, m_bEVMM);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CKpeOPEFilterDlg, CDialog)
	//{{AFX_MSG_MAP(CKpeOPEFilterDlg)
	ON_BN_CLICKED(IDC_BUTTON_KPEOPE_FILTER, OnButtonKpeopeFilter)
	ON_BN_CLICKED(IDC_CHECK_KPEOPE_ALL, OnCheckKpeopeAll)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CKpeOPEFilterDlg message handlers

void CKpeOPEFilterDlg::OnButtonKpeopeFilter() 
{
	// TODO: Add your control notification handler code here
	SaveFilterSetting();
	CDialog::OnOK();
}

void CKpeOPEFilterDlg::OnCheckKpeopeAll() 
{
	// TODO: Add your control notification handler code here
		UpdateData(TRUE);

	GetDlgItem(IDC_CHECK_KPEOPE_TID)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_LUS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_TFS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_AVMS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_EVMS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_TVMS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_TLED)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_VSL)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_CCTC)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_BAR)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_AIDC)->EnableWindow(!m_bALL);
	//WangDa added for MCE version
	GetDlgItem(IDC_CHECK_KPEOPE_MIDC)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_AVMM)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_EVMM)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_MVMS)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_VSLM)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_TCLM)->EnableWindow(!m_bALL);
	GetDlgItem(IDC_CHECK_KPEOPE_TFSM)->EnableWindow(!m_bALL);

	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TID))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_LUS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TFS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_AVMS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_EVMS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TVMS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TLED))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_VSL))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_CCTC))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_BAR))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_AIDC))->SetCheck(m_bALL);
	//WangDa added for MCE version
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_MIDC))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_AVMM))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_EVMM))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_MVMS))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_VSLM))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TCLM))->SetCheck(m_bALL);
	((CButton*)GetDlgItem(IDC_CHECK_KPEOPE_TFSM))->SetCheck(m_bALL);
}

BOOL CKpeOPEFilterDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	// TODO: Add extra initialization here
	OnCheckKpeopeAll();
	
	UpdateData(FALSE);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CKpeOPEFilterDlg::SaveFilterSetting()
{
	UpdateData(TRUE);
	if (m_bALL == TRUE)
	{
		
		m_Filter.tid = true;
		m_Filter.lus = true;
		m_Filter.avms = true;
		m_Filter.evms = true;
		m_Filter.tvms = true;
		m_Filter.tled = true;
		m_Filter.tfs = true;
		m_Filter.vsl = true;
		m_Filter.cctc = true;
		m_Filter.bar = true;
       	m_Filter.aidc  = true;
		m_Filter.all = true;
		//WangDa added for MCE version
		m_Filter.midc = true;
		m_Filter.avmm = true;
		m_Filter.evmm = true;
		m_Filter.mvms = true;
		m_Filter.vslm = true;
		m_Filter.tclm = true;
		m_Filter.tfsm = true;
	}
	else
	{
		if (m_bAVMS == TRUE)
		{
			m_Filter.avms = true;
		}
		else
		{
			m_Filter.avms = false;
		}

		if (m_bBAR == TRUE)
		{
			m_Filter.bar = true;
		}
		else
		{
			m_Filter.bar = false;
		}
		
		if (m_bEVMS == TRUE)
		{
			m_Filter.evms = true;
		}
		else
		{
			m_Filter.evms = false;
		}

		if (m_bCCTC ==  TRUE)
		{
			m_Filter.cctc = true;
		}
		else
		{
			m_Filter.cctc = false;
		}

		if (m_bLUS ==  TRUE)
		{
			m_Filter.lus = true;
		}
		else
		{
			m_Filter.lus = false;
		}

		if (m_bTFS ==  TRUE)
		{
			m_Filter.tfs = true;
		}
		else
		{
			m_Filter.tfs = false;
		}

		if (m_bTID ==  TRUE)
		{
			m_Filter.tid = true;
		}
		else
		{
			m_Filter.tid = false;
		}

		if (m_bTLED ==  TRUE)
		{
			m_Filter.tled = true;
		}
		else
		{
			m_Filter.tled = false;
		}



		if (m_bTVMS ==  TRUE)
		{
			m_Filter.tvms = true;
		}
		else
		{
			m_Filter.tvms = false;
		}

		if(m_bVSL == TRUE)
		{
			m_Filter.vsl = true;
		}
		else
		{
			m_Filter.vsl = false;
		}

		if(m_bAIDC == TRUE)
		{
			m_Filter.aidc  = true;
		}
		else
		{
			m_Filter.aidc  = false;
		}
		
		//WangDa added for MCE version

		if(m_bMIDC == TRUE)
		{
			m_Filter.midc  = true;
		}
		else
		{
			m_Filter.midc  = false;
		}

		if(m_bAVMM == TRUE)
		{
			m_Filter.avmm  = true;
		}
		else
		{
			m_Filter.avmm  = false;
		}

		if(m_bEVMM == TRUE)
		{
			m_Filter.evmm  = true;
		}
		else
		{
			m_Filter.evmm  = false;
		}

		if(m_bMVMS == TRUE)
		{
			m_Filter.mvms  = true;
		}
		else
		{
			m_Filter.mvms  = false;
		}

		if(m_bVSLM == TRUE)
		{
			m_Filter.vslm  = true;
		}
		else
		{
			m_Filter.vslm  = false;
		}

		if(m_bTCLM == TRUE)
		{
			m_Filter.tclm  = true;
		}
		else
		{
			m_Filter.tclm  = false;
		}

		if(m_bTFSM == TRUE)
		{
			m_Filter.tfsm  = true;
		}
		else
		{
			m_Filter.tfsm  = false;
		}
	}

}



void CKpeOPEFilterDlg::SetFilter(OPE_STAUTS_Filter_struct_KPE m_filter)
{

	if (m_filter.all == true)
	{
	m_bALL = TRUE;
	m_bBAR = TRUE;
	m_bAVMS = TRUE;
	m_bEVMS = TRUE;
	m_bLUS = TRUE;
	m_bTFS = TRUE;
	m_bTID = TRUE;
	m_bTLED = TRUE;
	m_bTVMS = TRUE;
	m_bCCTC = TRUE;
	m_bVSL = TRUE;
	m_bAIDC=TRUE;
	//WangDa added for MCE version
	m_bMIDC = TRUE;
	m_bAVMM = TRUE;
	m_bEVMM = TRUE;
	m_bMVMS = TRUE;
	m_bVSLM = TRUE;
	m_bTCLM = TRUE;
	m_bTFSM = TRUE;
	}

	else
	{
		m_bALL = FALSE;

		if (m_filter.avms == true)
		{
			m_bAVMS = TRUE;
		}
		else
		{
			m_bAVMS = FALSE;
		}

		if (m_filter.bar == true)
		{
			m_bBAR = TRUE;
		}
		else
		{
			m_bBAR = FALSE;
		}

		if (m_filter.cctc == true)
		{
			m_bCCTC = TRUE;
		}
		else
		{
			m_bCCTC = FALSE;
		}

		if (m_filter.evms == true)
		{
			m_bEVMS = TRUE;
		}
		else
		{
			m_bEVMS = FALSE;
		}

		if (m_filter.lus == true)
		{
			m_bLUS = TRUE;
		}
		else
		{
			m_bLUS = FALSE;
		}

		if (m_filter.tfs == true)
		{
			m_bTFS = TRUE;
		}
		else
		{
			m_bTFS = FALSE;
		}

		if (m_filter.tid == true)
		{
			m_bTID = TRUE;
		}
		else
		{
			m_bTID = FALSE;
		}

		if (m_filter.tled == true)
		{
			m_bTLED = TRUE;
		}
		else
		{
			m_bTLED = FALSE;
		}
        
		if (m_filter.tvms == true)
		{
			m_bTVMS = TRUE;
		}
		else
		{
			m_bTVMS = FALSE;
		}

		if (m_filter.vsl == true)
		{
			m_bVSL = TRUE;
		}
		else
		{
			m_bVSL = FALSE;
		}
       
		if (m_filter.aidc == true)
		{
			m_bAIDC = TRUE;
		}
		else
		{
			m_bAIDC = FALSE;
		}
		
		//WangDa added for MCE version

		if (m_filter.midc == true)
		{
			m_bMIDC = TRUE;
		}
		else
		{
			m_bMIDC = FALSE;
		}

		if (m_filter.avmm == true)
		{
			m_bAVMM = TRUE;
		}
		else
		{
			m_bAVMM = FALSE;
		}

		if (m_filter.evmm == true)
		{
			m_bEVMM = TRUE;
		}
		else
		{
			m_bEVMM = FALSE;
		}

		if (m_filter.mvms == true)
		{
			m_bMVMS = TRUE;
		}
		else
		{
			m_bMVMS= FALSE;
		}

		if (m_filter.vslm == true)
		{
			m_bVSLM = TRUE;
		}
		else
		{
			m_bVSLM = FALSE;
		}

		if (m_filter.tclm == true)
		{
			m_bTCLM = TRUE;
		}
		else
		{
			m_bTCLM = FALSE;
		}

		if (m_filter.tfsm == true)
		{
			m_bTFSM = TRUE;
		}
		else
		{
			m_bTFSM = FALSE;
		}
	}

}
