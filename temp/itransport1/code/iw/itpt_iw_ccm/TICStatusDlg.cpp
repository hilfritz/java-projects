// TICStatusDlg.cpp: implementation of the CTICStatusDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TICStatusDlg.h"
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
// CTICStatus dialog

CTICStatusDlg::CTICStatusDlg(CWnd* pParent /*=NULL*/)
	: CVMSDialog(CTICStatusDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTICStatus)
	//}}AFX_DATA_INIT
}

CTICStatusDlg::~CTICStatusDlg()
{

}

void CTICStatusDlg::InitDialog()
{
	iBlankTemplateId = 900;
	iImageTemplateId = 901;
	iCurPageIndex = 0;
	InitIcon();
	SetButtonToggleUp();
	SetButtonToggleDown();
	SetButtonToggle();
}

void CTICStatusDlg::InitIcon()
{
	m_vmsIcon.SetWindowText(GetPctgmName(m_stTic.pages[iCurPageIndex].iPicCode1));
}

void CTICStatusDlg::ResetIcon()
{
	m_vmsIcon.SetWindowText("");
}

void CTICStatusDlg::DoAction(CString sType, CString sCommand)
{
	if (sType == "EquipSingleSelection") {
		m_EquipId = sCommand;
		if (GetCurrentStatus())
			ShowCurrentStatus();
		else
			ShowCurrentNoStatus();
	}
}

bool CTICStatusDlg::GetCurrentStatus()
{
	return GetCurrentStatus(true);
}

bool CTICStatusDlg::GetCurrentStatus(bool showMsgbox)
{
	bool res = pApp->pITSEquipCtrl->GetEquipStatus_EMAS(m_EquipId, (void *)(&m_stTic), showMsgbox);
	return res;
}

void CTICStatusDlg::ShowCurrDim()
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

void CTICStatusDlg::ShowCurrToggleMode()
{
	m_currToggle.SetWindowText(vms::getEmasToggleModeName(GetCurrToggleMode()));
}

void CTICStatusDlg::UpdateVmsPage()
{
	m_page.SetWindowText(MapPageNo(iCurPageIndex));
	if (m_stTic.pages[iCurPageIndex].enabled) {
		m_enable.SetCheck(BST_CHECKED);
		if (m_stTic.pages[iCurPageIndex].iPageMode == NON_FLASHING)
		{
			m_flash.SetCheck(BST_UNCHECKED);
		}
		else
		{
			m_flash.SetCheck(BST_CHECKED);
		}

		if (m_stTic.pages[iCurPageIndex].iTemplateId == iBlankTemplateId)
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

CString CTICStatusDlg::GetPctgmName(unsigned short rCode)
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

void CTICStatusDlg::ShowCurrentStatus()
{
	m_opeStatus.SetWindowText(pFrame->m_Globe.OPE_STATE[m_stTic.iVmsStat]);
	ShowCurrToggleMode();
	ShowCurrDim();
	UpdateVmsPage();
}

void CTICStatusDlg::ShowCurrentNoStatus()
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

void CTICStatusDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTICStatus)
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

CString CTICStatusDlg::MapPageNo(int index)
{
	CString pageName;
	pageName.Format("Page %d", index + 1);
	return pageName;
}

BEGIN_MESSAGE_MAP(CTICStatusDlg, CDialog)
	//{{AFX_MSG_MAP(CTICStatus)
	ON_BN_CLICKED(IDC_TGGL_UP, OnPageTgglUp)
	ON_BN_CLICKED(IDC_TGGL_DOWN, OnPageTgglDown)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTICStatusDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	InitDialog();
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

void CTICStatusDlg::OnPageTgglUp()
{
	if (iCurPageIndex > 0)
	{
		iCurPageIndex--;
		UpdateVmsPage();
	}

	SetButtonToggle();
}

void CTICStatusDlg::OnPageTgglDown()
{
	if (iCurPageIndex < 2)
	{
		iCurPageIndex++;
		UpdateVmsPage();
	}

	SetButtonToggle();
}

CString CTICStatusDlg::GetDefaultVms()
{
	return vms::getDefaultTIC();
}

void CTICStatusDlg::SetButtonToggleUp()
{
	m_toggleUp.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTICStatusDlg::SetButtonToggleDown()
{
	m_toggleDown.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

void CTICStatusDlg::SetButtonToggle()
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
