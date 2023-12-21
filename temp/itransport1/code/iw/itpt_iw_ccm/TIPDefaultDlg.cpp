// TIPDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TIPDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTIPDefaultDlg dialog

CTIPDefaultDlg::CTIPDefaultDlg(CWnd* pParent /*=NULL*/)
	: CEMASVMSDefaultDlg(CTIPDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIPDefaultDlg)
	//}}AFX_DATA_INIT
}

void CTIPDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CTIPDefaultDlg, CEMASVMSDefaultDlg)
	//{{AFX_MSG_MAP(CTIPDefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTIPDefaultDlg::OnInitDialog() 
{
	blankTemplate = "600";
	hybridTravelTimeTemplate.clear();

	CEMASVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CTIPDefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultTIP();
}

CString CTIPDefaultDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTIPPage();
}

void CTIPDefaultDlg::GetTemplateIdList(CStringArray& alist)
{
	vms::getTemplateIdList("TIP", alist);
}

void CTIPDefaultDlg::GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist)
{
	vms::getTemplateList("TIP", templateIdList, alist);
}

void CTIPDefaultDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTIPDefaultDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

CString CTIPDefaultDlg::GetBlankTemplateName()
{
	return vms::getBlankTemplateName("TIP");
}

CString CTIPDefaultDlg::GetDefaultTemplateId(bool hybrid)
{
	return vms::getDefaultTIPTemplateId(hybrid);
}

short CTIPDefaultDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TIP");
}

CString CTIPDefaultDlg::GetEqtType()
{
	return _T("TIP");
}

bool CTIPDefaultDlg::SupportHybrid()
{
	return false;
}
