// TTPDefaultDlg.cpp: implementation of the CTTPDefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TTPDefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CTTPDefaultDlg dialog

CTTPDefaultDlg::CTTPDefaultDlg(CWnd* pParent /*=NULL*/)
	: CEMASVMSDefaultDlg(CTTPDefaultDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTTPDefaultDlg)
	//}}AFX_DATA_INIT
}

void CTTPDefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CTTPDefaultDlg, CEMASVMSDefaultDlg)
	//{{AFX_MSG_MAP(CTTPDefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTTPDefaultDlg::OnInitDialog() 
{
	blankTemplate = "100";
	hybridTravelTimeTemplate.clear();
	hybridTravelTimeTemplate.push_back("102");

	CEMASVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CTTPDefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultTTP(); 
}

CString CTTPDefaultDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTTPPage(); 
}

void CTTPDefaultDlg::GetTemplateIdList(CStringArray& alist)
{
	vms::getTemplateIdList("TTP", alist);
}

void CTTPDefaultDlg::GetTemplateList(std::vector<CString> templateIdList, CStringArray& alist)
{
	vms::getTemplateList("TTP", templateIdList, alist);
}

CString CTTPDefaultDlg::GetBlankTemplateName()
{
	return vms::getBlankTemplateName("TTP");
}

CString CTTPDefaultDlg::GetDefaultTemplateId(bool hybrid)
{
	return vms::getDefaultTTPTemplateId(hybrid);
}

short CTTPDefaultDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TTP");
}

CString CTTPDefaultDlg::GetEqtType()
{
	return _T("TTP");
}

bool CTTPDefaultDlg::SupportHybrid()
{
	return true;
}
