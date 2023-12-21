// TEPLibDlg.cpp: implementation of the CTEPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TEPLibDlg.h"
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
// CTEPLibDlg dialog

CTEPLibDlg::CTEPLibDlg(CWnd* pParent /*=NULL*/)
: CEMASVMSLibDlg(CTEPLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTEPLibDlg)
	//}}AFX_DATA_INIT
}

void CTEPLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTEPLibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTEPLibDlg, CEMASVMSLibDlg)
	//{{AFX_MSG_MAP(CTEPLibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTEPLibDlg::OnInitDialog()
{
	CIWErrorLog Log;
	Log.Trace("CTEPLibDlg::OnInitDialog() starts", "");
	CEMASVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromStringEmas(vms::getDefaultTEP(), vms::getDefaultTEPPage());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromStringEmas(vms::getDefaultTEP(), vms::getDefaultTEPPage());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);
	Log.Trace("CTEPLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/**
 * @brief Generate a TEP struct from current panel
 *
 * @depend current expressway code
 * @depend current category code
 * @depend m_currVmsCtrl
 * @depend m_rFlashing
 *
 * @pre SetCurrentVms() must be called before this
 *
 * @return a TEP struct that contains the data of current TEP panel
 */
CGlobeVar::ST_T_TEP CTEPLibDlg::PrepareData() const
{
	CIWErrorLog log;
	log.Trace("CTEPLibDlg::PrepareData", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_TEP stTEP;
	stTEP.lEacCode = pParentWnd->lCurrentSelExpressway;
	stTEP.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	if (stTEP.lCategoryLabel == -1)
	{
		log.Warning("CTEPLibDlg::PrepareData()", "category label = -1");
	}

	stTEP.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stTEP);
	stTEP.lSeq_No = 0;
	stTEP.rFlashing = m_rFlashing;
	stTEP.DisplayMode = 0;
	stTEP.ToggleMode = 0;

	log.TraceFormat("CTEPLibDlg::PrepareData", "end. Flash mode - [%d]", m_rFlashing);
	return stTEP;
}

int CTEPLibDlg::AddToParentList() const
{
	CIWErrorLog log;
	log.Trace("CTEPLibDlg::AddToParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListTEP.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", "");

	log.TraceFormat("CTEPLibDlg::AddToParentList", "end. TIP list count - [%d], SelId - [%d]", pParentWnd->aListTEP.GetSize(), selId);
	return selId;
}

void CTEPLibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTEP[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", "");
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID));
}

void CTEPLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTEP.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", "");
}

CString CTEPLibDlg::GetFromParentList()
{
	CIWErrorLog log;
	log.Trace("CTEPLibDlg::GetFromParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;

	log.TraceFormat("CTEPLibDlg::GetFromParentList", "Base index - [%d], SelId - [%d], list count - [%d]", iIndex_Bas, m_lListSelID, pParentWnd->aListTEP.GetSize());
	CGlobeVar::ST_T_TEP stTEP = pParentWnd->aListTEP[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = stTEP.rFlashing;

	CString result = vms::toString(stTEP);
	log.TraceFormat("CTEPLibDlg::GetFromParentList", "end. Result string:%s", result);
	return result;
}

CString CTEPLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultTEPTemplateId();
}

CString CTEPLibDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTEPPage();
}

short CTEPLibDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TEP");
}

CString CTEPLibDlg::GetEqtType()
{
	return _T("TEP");
}
