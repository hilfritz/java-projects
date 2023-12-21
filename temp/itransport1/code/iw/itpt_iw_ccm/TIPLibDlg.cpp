// TIPLibDlg.cpp: implementation of the CTIPLibDlg class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "iw.h"
#include "TIPLibDlg.h"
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
// CTIPLibDlg dialog

CTIPLibDlg::CTIPLibDlg(CWnd* pParent /*=NULL*/)
: CEMASVMSLibDlg(CTIPLibDlg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CTIPLibDlg)
	//}}AFX_DATA_INIT
}

void CTIPLibDlg::DoDataExchange(CDataExchange* pDX)
{
	CEMASVMSLibDlg::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CTIPLibDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CTIPLibDlg, CEMASVMSLibDlg)
	//{{AFX_MSG_MAP(CTIPLibDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

BOOL CTIPLibDlg::OnInitDialog()
{
	CIWErrorLog Log;
	Log.Trace("CTIPLibDlg::OnInitDialog() starts", "");
	CEMASVMSLibDlg::OnInitDialog();

	try {
		m_currVmsCtrl.setContentFromStringEmas(vms::getDefaultTIP(), vms::getDefaultTIPPage());
		m_currVmsCtrl.ShowWindow(TRUE);
		m_propVmsCtrl.setContentFromStringEmas(vms::getDefaultTIP(), vms::getDefaultTIPPage());
		m_propVmsCtrl.ShowWindow(TRUE);
	}
	catch (vms::VmsException& ex) {
		AfxMessageBox(ex.getMessage());
	}

	InitFlash();
	Reset(m_mode);
	Log.Trace("CTIPLibDlg::OnInitDialog() ends", "");
	return TRUE;  // return TRUE unless you set the focus to a control
	// EXCEPTION: OCX Property Pages should return FALSE
}

/**
 * @brief Generate a TIP struct from current panel
 *
 * @depend current expressway code
 * @depend current category code
 * @depend m_currVmsCtrl
 * @depend m_rFlashing
 *
 * @pre SetCurrentVms() must be called before this
 *
 * @return a TIP struct that contains the data of current TIP panel
 */
CGlobeVar::ST_T_TIP CTIPLibDlg::PrepareData() const
{
	CIWErrorLog log;
	log.Trace("CTIPLibDlg::PrepareData", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	CGlobeVar::ST_T_TIP stTIP;
	stTIP.lEacCode = pParentWnd->lCurrentSelExpressway;
	stTIP.lCategoryLabel = pParentWnd->lCurrentSelCategory;
	if (stTIP.lCategoryLabel == -1)
	{
		log.Warning("CTIPLibDlg::PrepareData()", "category label = -1");
	}

	stTIP.lInhibition = 0;
	m_currVmsCtrl.exportCurrentPage(stTIP);
	stTIP.lSeq_No = 0;
	stTIP.rFlashing = m_rFlashing;
	stTIP.DisplayMode = 0;
	stTIP.ToggleMode = 0;

	log.TraceFormat("CTIPLibDlg::PrepareData", "end. Flash mode - [%d]", m_rFlashing);
	return stTIP;
}

int CTIPLibDlg::AddToParentList() const
{
	CIWErrorLog log;
	log.Trace("CTIPLibDlg::AddToParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int selId = pParentWnd->aListTIP.Add(PrepareData()) + 1;
	pParentWnd->DoAction("Edit", "");

	log.TraceFormat("CTIPLibDlg::AddToParentList", "end. TIP list count - [%d], SelId - [%d]", pParentWnd->aListTIP.GetSize(), selId);
	return selId;
}

void CTIPLibDlg::ModifyParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTIP[iIndex_Bas + m_lListSelID - 1] = PrepareData();
	pParentWnd->DoAction("Unlock", "");
	pParentWnd->DoAction("Edit", StringUtil::toString(m_lListSelID));
}

void CTIPLibDlg::DeleteFromParentList() const
{
	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;
	pParentWnd->aListTIP.RemoveAt(iIndex_Bas + m_lListSelID - 1);
	pParentWnd->DoAction("Edit", "");
}

CString CTIPLibDlg::GetFromParentList()
{
	CIWErrorLog log;
	log.Trace("CTIPLibDlg::GetFromParentList", "start.");

	CVmsLibDlg *pParentWnd = (CVmsLibDlg*)this->GetParent();
	int iIndex_Bas = pParentWnd->iIndex_Bas;

	log.TraceFormat("CTIPLibDlg::GetFromParentList", "Base index - [%d], SelId - [%d], list count - [%d]", iIndex_Bas, m_lListSelID, pParentWnd->aListTIP.GetSize());
	CGlobeVar::ST_T_TIP stTIP = pParentWnd->aListTIP[iIndex_Bas + m_lListSelID - 1];
	m_rFlashing = stTIP.rFlashing;

	CString result = vms::toString(stTIP);
	log.TraceFormat("CTIPLibDlg::GetFromParentList", "end. Result string:%s", result);
	return result;
}

CString CTIPLibDlg::GetDefaultTemplateId() const
{
	return vms::getDefaultTIPTemplateId();
}

CString CTIPLibDlg::GetDefaultVmsPage() const
{
	return vms::getDefaultTIPPage();
}

short CTIPLibDlg::GetToggleDuration()
{
	return GetToggleDurationByType("TIP");
}

CString CTIPLibDlg::GetEqtType()
{
	return _T("TIP");
}
