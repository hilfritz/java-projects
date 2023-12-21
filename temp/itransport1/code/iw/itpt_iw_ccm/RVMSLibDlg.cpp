// RVMSLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "RVMSLibDlg.h"
#include "VmsLibDlg.h"
#include "VmsUtil.h"
#include "VmsException.h"
#include "StringUtil.h"
#include "IWErrorLog.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CRVMSLibDlg dialog


CRVMSLibDlg::CRVMSLibDlg(CWnd* pParent /*=NULL*/)
: CEAVMSLibDlg(CRVMSLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CRVMSLibDlg)
	//}}AFX_DATA_INIT
}

void CRVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CEAVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CRVMSLibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CRVMSLibDlg, CEAVMSLibDlg)
	//{{AFX_MSG_MAP(CRVMSLibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CRVMSLibDlg::OnInitDialog() 
{
	CIWErrorLog Log;
	Log.Trace("CRVMSLibDlg::OnInitDialog() starts", "");
	CEAVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromString(vms::getDefaultRVMS());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromString(vms::getDefaultRVMS());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);
	Log.Trace("CRVMSLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/** 
 * @brief Generate a RVMS struct from current panel 
 *
 * @depend current expressway code
 * @depend current category code
 * @depend m_currVmsCtrl
 * @depend m_rFlashing
 *
 * @pre SetCurrentVms() must be called before this
 * 
 * @return a RVMS struct that contains the data of current RVMS panel
 */
CGlobeVar::ST_T_RVMS CRVMSLibDlg::PrepareData() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_RVMS stRVMS;
	stRVMS.lEacCode = pParentWnd->lCurrentSelExpressway;
	stRVMS.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	CIWErrorLog log;
	if (stRVMS.lCategoryLabel == -1)
		log.Warning("CRVMSLibDlg::PrepareData()", "category label = -1");
	stRVMS.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stRVMS);
	stRVMS.lSeq_No = 0;
	stRVMS.rFlashing = m_rFlashing;
	stRVMS.DisplayMode = 0;
	stRVMS.ToggleMode = 0;
	log.Trace("CRVMSLibDlg::PrepareData()", "flash mode = " + StringUtil::toString(m_rFlashing));
	return stRVMS;
}

int CRVMSLibDlg::AddToParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListRVMS.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", ""); 
	return selId;
}

void CRVMSLibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListRVMS[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", ""); 
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID)); 
}

void CRVMSLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListRVMS.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", ""); 
}

CString CRVMSLibDlg::GetFromParentList()
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	CGlobeVar::ST_T_RVMS stRVMS = pParentWnd->aListRVMS[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = stRVMS.rFlashing;
	return vms::toString(stRVMS);
}

CString CRVMSLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultRVMSTemplateId();
}

