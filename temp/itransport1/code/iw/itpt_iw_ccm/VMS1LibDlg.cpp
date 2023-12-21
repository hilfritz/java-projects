// VMS1LibDlg.cpp: implementation of the CVMS1LibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMS1LibDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CVMS1LibDlg::CVMS1LibDlg(CWnd* pParent /*=NULL*/)
: CPgsVMSLibDlg(CVMS1LibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVMS1LibDlg)
	//}}AFX_DATA_INIT
}


void CVMS1LibDlg::DoDataExchange(CDataExchange* pDX)
{
	CPgsVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVMS1LibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CVMS1LibDlg, CPgsVMSLibDlg)
	//{{AFX_MSG_MAP(CVMS1LibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CVMS1LibDlg::OnInitDialog() 
{
	CPgsVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromString(vms::getDefaultVMS1());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromString(vms::getDefaultVMS1());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	Reset(m_mode);
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

int CVMS1LibDlg::AddToParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListVMS1.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", ""); 
	return selId;return 0;
}

void CVMS1LibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListVMS1[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Edit", ""); 
}

void CVMS1LibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListVMS1.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", ""); 
}

CString CVMS1LibDlg::GetFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	CGlobeVar::ST_T_VMS1 stVMS1 = pParentWnd->aListVMS1[iIndex_Bas + m_lListSelID - 1];
	return vms::toString(stVMS1);
}

CGlobeVar::ST_T_VMS1 CVMS1LibDlg::PrepareData() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_VMS1 stVMS1;
	stVMS1.lAreaCode = pParentWnd->lCurrentSelExpressway;
	stVMS1.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	stVMS1.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stVMS1);
	stVMS1.lSeq_No = 0;
	return stVMS1;
}

