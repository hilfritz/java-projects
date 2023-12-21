// VMS2LibDlg.cpp: implementation of the CVMS2LibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "VMS2LibDlg.h"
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

CVMS2LibDlg::CVMS2LibDlg(CWnd* pParent /*=NULL*/)
: CPgsVMSLibDlg(CVMS2LibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CVMS2LibDlg)
	//}}AFX_DATA_INIT
}


void CVMS2LibDlg::DoDataExchange(CDataExchange* pDX)
{
	CPgsVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CVMS2LibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CVMS2LibDlg, CPgsVMSLibDlg)
	//{{AFX_MSG_MAP(CVMS2LibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CVMS2LibDlg::OnInitDialog() 
{
	CPgsVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromString(vms::getDefaultVMS2());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromString(vms::getDefaultVMS2());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	Reset(m_mode);
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

int CVMS2LibDlg::AddToParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListVMS2.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", ""); 
	return selId;return 0;
}

void CVMS2LibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListVMS2[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Edit", ""); 
}

void CVMS2LibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListVMS2.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", ""); 
}

CString CVMS2LibDlg::GetFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	CGlobeVar::ST_T_VMS2 stVMS2 = pParentWnd->aListVMS2[iIndex_Bas + m_lListSelID - 1];
	return vms::toString(stVMS2);
}

CGlobeVar::ST_T_VMS2 CVMS2LibDlg::PrepareData() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_VMS2 stVMS2;
	stVMS2.lAreaCode = pParentWnd->lCurrentSelExpressway;
	stVMS2.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	stVMS2.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stVMS2);
	stVMS2.lSeq_No = 0;
	return stVMS2;
}

