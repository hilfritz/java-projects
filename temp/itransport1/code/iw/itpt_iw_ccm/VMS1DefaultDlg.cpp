// VMS1DefaultDlg.cpp: implementation of the CVMS1DefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMS1DefaultDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "VmsDefaultDlg.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CVMS1DefaultDlg::CVMS1DefaultDlg(CWnd* pParent /*=NULL*/)
	: CPgsVMSDefaultDlg(CVMS1DefaultDlg::IDD, pParent)
{
}

CVMS1DefaultDlg::~CVMS1DefaultDlg()
{

}

void CVMS1DefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CPgsVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CVMS1DefaultDlg, CPgsVMSDefaultDlg)
	//{{AFX_MSG_MAP(CVMS1DefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CVMS1DefaultDlg::OnInitDialog() 
{
	CPgsVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CVMS1DefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultVMS1(); 
}

