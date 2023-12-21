// TSPStatusDlg.cpp: implementation of the CTSPStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TSPStatusDlg.h"
#include "VmsUtil.h"
#include "MainFrm.h"
#include "ITSEquipCtrl.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

const int NON_FLASHING = 0;
const int GRAPHIC_FLASHING = 3;

/////////////////////////////////////////////////////////////////////////////
// CTSPStatus dialog

CTSPStatusDlg::CTSPStatusDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTSPStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTSPStatus)
	//}}AFX_DATA_INIT
}

CTSPStatusDlg::~CTSPStatusDlg()
{

}

void CTSPStatusDlg::InitDialog()
{
	iBlankTemplateId = 900;
	iImageTemplateId = 901;
	iCurPageIndex = 0;
	InitIcon();
	SetButtonToggleUp();
	SetButtonToggleDown();
	SetButtonToggle();
}

void CTSPStatusDlg::InitIcon()
{
	m_vmsIcon.SetWindowText(GetPctgmName(m_stTsp.pages[iCurPageIndex].iPicCode1));
}

void CTSPStatusDlg::ResetIcon()
{
	m_vmsIcon.SetWindowText("");
}

void CTSPStatusDlg::DoAction(CString sType, CString sCommand)
{
	if (sType == "EquipSingleSelection") {
		m_EquipId = sCommand;
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
	}
}

bool CTSPStatusDlg::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CTSPStatusDlg::GetCurrentStatus(bool showMsgbox)
{
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(m_EquipId, (void *)(&m_stTsp), showMsgbox);
	return res;
}

void CTSPStatusDlg::ShowCurrDim()
{
	m_currDimMode.SetWindowText(vms::getEmasDimModeName(GetCurrDimMode()));

	if (GetCurrDimMode() == 0) // Manual dimming mode
	{
		CString dimLvl;
		dimLvl.Format("Level %d", GetCurrDimLvl());
		m_currDimLvl.SetWindowText(dimLvl);
	}
	else
	{
		m_currDimLvl.SetWindowText("");
	}
}

void CTSPStatusDlg::ShowCurrToggleMode()
{
	m_currToggle.SetWindowText(vms::getEmasToggleModeName(GetCurrToggleMode()));
}

void CTSPStatusDlg::UpdateVmsPage()
{
	m_page.SetWindowText(MapPageNo(iCurPageIndex));
	if (m_stTsp.pages[iCurPageIndex].enabled) {
		m_enable.SetCheck(BST_CHECKED);
		if (m_stTsp.pages[iCurPageIndex].iPageMode == NON_FLASHING)
		{
			m_flash.SetCheck(BST_UNCHECKED);
		}
		else
		{
			m_flash.SetCheck(BST_CHECKED);
		}

		if (m_stTsp.pages[iCurPageIndex].iTemplateId == iBlankTemplateId)
		{
			m_blank.SetCheck(BST_CHECKED);
		}
		else
		{
			m_blank.SetCheck(BST_UNCHECKED);
		}

		InitIcon();
		m_vmsIcon.ShowWindow(TRUE);
	}
	else {
		m_enable.SetCheck(BST_UNCHECKED);
		m_flash.SetCheck(BST_UNCHECKED);
		m_blank.SetCheck(BST_UNCHECKED);
		ResetIcon();
		m_vmsIcon.ShowWindow(FALSE);
	}
}

CString CTSPStatusDlg::GetPctgmName(unsigned short rCode)
{
	CString sResult = "";
	int i, iSize = pFrame->m_Globe.aPictogramFGData.GetSize();
	for (i = 0; i < iSize; i++) {
		if (rCode == pFrame->m_Globe.aPictogramFGData[i].rID)
		{
			sResult = pFrame->m_Globe.aPictogramFGData[i].sPath;
			break;
		}
	}
	return sResult;
}

void CTSPStatusDlg::ShowCurrentStatus()
{
	m_opeStatus.SetWindowText(pFrame->m_Globe.OPE_STATE[m_stTsp.iVmsStat]);
	ShowCurrToggleMode();
	ShowCurrDim();
	UpdateVmsPage();
}

void CTSPStatusDlg::ShowCurrentNoStatus()
{
	m_currToggle.SetWindowText("");
	m_currDimLvl.SetWindowText("");
	m_currDimMode.SetWindowText("");
	m_opeStatus.SetWindowText("");
	m_enable.ShowWindow(FALSE);
	m_blank.ShowWindow(FALSE);
	m_flash.ShowWindow(FALSE);
	m_vmsIcon.ShowWindow(FALSE);
}

void CTSPStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTSPStatus)
	DDX_Control(pDX, IDC_CUR_TOGGLE, m_currToggle);
	DDX_Control(pDX, IDC_CUR_DIMLV, m_currDimLvl);
	DDX_Control(pDX, IDC_CUR_DIMMD, m_currDimMode);
	DDX_Control(pDX, IDC_OPE_STATUS, m_opeStatus);
	DDX_Control(pDX, IDC_PAGE, m_page);
	DDX_Control(pDX, IDC_ENABLE, m_enable);
	DDX_Control(pDX, IDC_BLANK, m_blank);
	DDX_Control(pDX, IDC_FLASH, m_flash);
	DDX_Control(pDX, IDC_TGGL_UP, m_toggleUp);
	DDX_Control(pDX, IDC_TGGL_DOWN, m_toggleDown);
	DDX_Control(pDX, IDC_CUR_ICON, m_vmsIcon);
	//}}AFX_DATA_MAP
}

CString CTSPStatusDlg::MapPageNo(int index)
{
	CString pageName;
	pageName.Format("Page %d", index + 1);
	return pageName;
}

BEGIN_MESSAGE_MAP(CTSPStatusDlg, CDialog)
	//{{AFX_MSG_MAP(CTSPStatus)
	ON_BN_CLICKED(IDC_TGGL_UP, OnPageTgglUp)
	ON_BN_CLICKED(IDC_TGGL_DOWN, OnPageTgglDown)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTSPStatusDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	InitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CTSPStatusDlg::OnPageTgglUp()
{
	if (iCurPageIndex > 0)
	{
		iCurPageIndex--;
		UpdateVmsPage();
	}

	SetButtonToggle();
}

void CTSPStatusDlg::OnPageTgglDown()
{
	if (iCurPageIndex < 2)
	{
		iCurPageIndex++;
		UpdateVmsPage();
	}
	
	SetButtonToggle();
}

CString CTSPStatusDlg::GetDefaultVms()
{
	return vms::getDefaultTSP();
}

void CTSPStatusDlg::SetButtonToggleUp()
{
	m_toggleUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTSPStatusDlg::SetButtonToggleDown()
{
	m_toggleDown.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

void CTSPStatusDlg::SetButtonToggle()
{
	if (iCurPageIndex <= 0)
	{
		m_toggleUp.EnableWindow(FALSE);
		m_toggleDown.EnableWindow(TRUE);
		iCurPageIndex = 0;
	}
	else if (iCurPageIndex >= 2)
	{
		m_toggleUp.EnableWindow(TRUE);
		m_toggleDown.EnableWindow(FALSE);
		iCurPageIndex = 2;
	}
	else
	{
		m_toggleUp.EnableWindow(TRUE);
		m_toggleDown.EnableWindow(TRUE);
	}
}
