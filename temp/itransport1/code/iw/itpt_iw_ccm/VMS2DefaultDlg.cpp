// VMS2DefaultDlg.cpp: implementation of the CVMS2DefaultDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMS2DefaultDlg.h"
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

CVMS2DefaultDlg::CVMS2DefaultDlg(CWnd* pParent /*=NULL*/)
	: CPgsVMSDefaultDlg(CVMS2DefaultDlg::IDD, pParent)
{
}

CVMS2DefaultDlg::~CVMS2DefaultDlg()
{

}

void CVMS2DefaultDlg::DoDataExchange(CDataExchange* pDX)
{
	CPgsVMSDefaultDlg::DoDataExchange(pDX);
}

BEGIN_MESSAGE_MAP(CVMS2DefaultDlg, CPgsVMSDefaultDlg)
	//{{AFX_MSG_MAP(CVMS2DefaultDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CVMS2DefaultDlg::OnInitDialog() 
{
	CPgsVMSDefaultDlg::OnInitDialog();

	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

CString CVMS2DefaultDlg::GetDefaultVms() const
{
	return vms::getDefaultVMS2(); 
}

