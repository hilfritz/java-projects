// CVMSLibDlg.cpp : implementation file
//

#include "stdafx.h"
#include "iw.h"
#include "CVMSLibDlg.h"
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
// CCVMSLibDlg dialog

CCVMSLibDlg::CCVMSLibDlg(CWnd* pParent /*=NULL*/)
: CEAVMSLibDlg(CCVMSLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CCVMSLibDlg)
	//}}AFX_DATA_INIT
}

void CCVMSLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CEAVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CCVMSLibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CCVMSLibDlg, CEAVMSLibDlg)
	//{{AFX_MSG_MAP(CCVMSLibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CCVMSLibDlg::OnInitDialog()
{
	CIWErrorLog Log;
	Log.Trace("CCVMSLibDlg::OnInitDialog() starts", "");
	CEAVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromString(vms::getDefaultCVMS());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromString(vms::getDefaultCVMS());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);
	Log.Trace("CCVMSLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/**
 * @brief Generate a CVMS struct from current panel
 *
 * @depend current expressway code
 * @depend current category code
 * @depend m_currVmsCtrl
 * @depend m_rFlashing
 *
 * @pre SetCurrentVms() must be called before this
 *
 * @return a CVMS struct that contains the data of current CVMS panel
 */
CGlobeVar::ST_T_CVMS CCVMSLibDlg::PrepareData() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_CVMS stCVMS;
	stCVMS.lEacCode = pParentWnd->lCurrentSelExpressway;
	stCVMS.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	CIWErrorLog log;
	if (stCVMS.lCategoryLabel == -1)
		log.Warning("CCVMSLibDlg::PrepareData()", "category label = -1");
	stCVMS.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stCVMS);
	stCVMS.lSeq_No = 0;
	stCVMS.rFlashing = m_rFlashing;
	stCVMS.DisplayMode = 0;
	stCVMS.ToggleMode = 0;
	return stCVMS;
}

int CCVMSLibDlg::AddToParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListCVMS.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", "");
	return selId;
}

void CCVMSLibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListCVMS[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", "");
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID));
}

void CCVMSLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListCVMS.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", "");
}

CString CCVMSLibDlg::GetFromParentList()
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	CGlobeVar::ST_T_CVMS stCVMS = pParentWnd->aListCVMS[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = stCVMS.rFlashing;
	return vms::toString(stCVMS);
}

CString CCVMSLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultCVMSTemplateId();
}
