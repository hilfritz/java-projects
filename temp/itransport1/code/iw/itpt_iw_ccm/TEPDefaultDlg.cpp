// TEPDefaultDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "TEPDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTEPDefaultDlg dialog

CTEPDefaultDlg::CTEPDefaultDlg(CWnd* pParent /*=NULL*/)
	: CEMASVMSDefaultDlg(CTEPDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIPDefaultDlg)
	//}}AFX_DATA_INIT
}

void CTEPDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CTEPDefaultDlg, CEMASVMSDefaultDlg)
	//{{AFX_MSG_MAP(CTIPDefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTEPDefaultDlg::OnInitDialog() 
{
	blankTemplate = "800";
	hybridTravelTimeTemplate.clear();

	CEMASVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CTEPDefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultTEP();
}

CString CTEPDefaultDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTEPPage();
}

void CTEPDefaultDlg::GetTemplateIdList(CStringArray& alist)
{
	vms::getTemplateIdList("TEP", alist);
}

void CTEPDefaultDlg::GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist)
{
	vms::getTemplateList("TEP", templateIdList, alist);
}

void CTEPDefaultDlg::SetButtonToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_UP_ARROW));
}

void CTEPDefaultDlg::SetButtonUnToggled()
{
	m_currPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
	m_newPageTggl.SetIcon(AfxGetApp()->LoadIcon(IDI_DOWN_ARROW));
}

CString CTEPDefaultDlg::GetBlankTemplateName()
{
	return vms::getBlankTemplateName("TEP");
}

CString CTEPDefaultDlg::GetDefaultTemplateId(bool hybrid)
{
	return vms::getDefaultTEPTemplateId(hybrid);
}

short CTEPDefaultDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TEP");
}

CString CTEPDefaultDlg::GetEqtType()
{
	return _T("TEP");
}

bool CTEPDefaultDlg::SupportHybrid()
{
	return false;
}
